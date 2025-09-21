package com.just.agentweb.filechooser;

import android.app.Activity;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebChromeClient.FileChooserParams;
import com.just.agentweb.AbsAgentWebUIController;
import com.just.agentweb.Action;
import com.just.agentweb.AgentActionFragment;
import com.just.agentweb.AgentWebConfig;
import com.just.agentweb.AgentWebPermissions;
import com.just.agentweb.AgentWebUtils;
import com.just.agentweb.PermissionInterceptor;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONArray;
import org.json.JSONObject;

public class FileChooser {
   public static int MAX_WAIT_PHOTO_MS;
   public static final int REQUEST_CODE = 596;
   private static final String TAG = "FileChooser";
   private final int FROM_INTENTION_CODE;
   private String mAcceptType;
   private final Activity mActivity;
   private WeakReference<AbsAgentWebUIController> mAgentWebUIController;
   private boolean mCameraState;
   private final FileChooserParams mFileChooserParams;
   private boolean mJsChannel = false;
   private FileChooser.JsChannelCallback mJsChannelCallback;
   private final PermissionInterceptor mPermissionInterceptor;
   private AgentActionFragment.PermissionListener mPermissionListener;
   private ValueCallback<Uri> mUriValueCallback;
   private ValueCallback<Uri[]> mUriValueCallbacks;
   private boolean mVideoState;
   private final WebView mWebView;

   public FileChooser(FileChooser.Builder var1) {
      this.mCameraState = false;
      this.mVideoState = false;
      this.FROM_INTENTION_CODE = 21;
      this.mAgentWebUIController = null;
      this.mAcceptType = "*/*";
      this.mPermissionListener = new AgentActionFragment.PermissionListener(this) {
         final FileChooser this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onRequestPermissionsResult(String[] var1, int[] var2, Bundle var3) {
            boolean var4 = AgentWebUtils.hasPermission(this.this$0.mActivity, Arrays.asList(var1));
            this.this$0.permissionResult(var4, var3.getInt("KEY_FROM_INTENTION"));
         }
      };
      this.mActivity = var1.mActivity;
      this.mUriValueCallback = var1.mUriValueCallback;
      this.mUriValueCallbacks = var1.mUriValueCallbacks;
      this.mJsChannel = var1.mJsChannel;
      this.mFileChooserParams = var1.mFileChooserParams;
      if (this.mJsChannel) {
         this.mJsChannelCallback = FileChooser.JsChannelCallback.create(var1.mJsChannelCallback);
      }

      WebView var2 = var1.mWebView;
      this.mWebView = var2;
      this.mPermissionInterceptor = var1.mPermissionInterceptor;
      this.mAcceptType = var1.mAcceptType;
      this.mAgentWebUIController = new WeakReference<>(AgentWebUtils.getAgentWebUIControllerByWebView(var2));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void aboveLollipopCheckFilesAndCallback(Uri[] var1, boolean var2) {
      if (this.mUriValueCallbacks != null) {
         if (var1 != null && var1.length > 0 && VERSION.SDK_INT >= 19) {
            ContentResolver var5 = this.mActivity.getContentResolver();

            for (int var3 = 0; var3 < var1.length; var3++) {
               try {
                  var5.takePersistableUriPermission(var1[var3], 3);
               } catch (Throwable var7) {
                  if (AgentWebConfig.DEBUG) {
                     var7.printStackTrace();
                  }
                  continue;
               }
            }
         }

         if (!var2) {
            Uri[] var9 = var1;
            if (var1 == null) {
               var9 = new Uri[0];
            }

            fileCompressAndValuesCallback(var9, this.mUriValueCallbacks);
            this.mUriValueCallbacks = null;
         } else if (this.mAgentWebUIController.get() == null) {
            this.mUriValueCallbacks.onReceiveValue(null);
            this.mUriValueCallbacks = null;
         } else {
            String[] var4 = AgentWebUtils.uriToPath(this.mActivity, var1);
            if (var4 != null && var4.length != 0) {
               String var8 = var4[0];
               this.mAgentWebUIController.get().onLoading(this.mActivity.getString(R.string.agentweb_loading));
               AsyncTask.THREAD_POOL_EXECUTOR
                  .execute(new FileChooser.WaitPhotoRunnable(var8, new FileChooser.AboveLCallback(this.mUriValueCallbacks, var1, this.mAgentWebUIController)));
               this.mUriValueCallbacks = null;
            } else {
               this.mUriValueCallbacks.onReceiveValue(null);
               this.mUriValueCallbacks = null;
            }
         }
      }
   }

   private void belowLollipopUriCallback(Intent var1) {
      if (var1 == null) {
         ValueCallback var4 = this.mUriValueCallback;
         if (var4 != null) {
            var4.onReceiveValue(Uri.EMPTY);
            this.mUriValueCallback = null;
         }
      } else {
         Uri var3 = var1.getData();
         ValueCallback var2 = this.mUriValueCallback;
         if (var2 != null) {
            fileCompressAndValuesCallback(var3, var2);
            this.mUriValueCallback = null;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void cancel() {
      if (this.mJsChannel) {
         this.mJsChannelCallback.call(null);
      } else {
         ValueCallback var1 = this.mUriValueCallback;
         if (var1 != null) {
            label72:
            try {
               var1.onReceiveValue(null);
               this.mUriValueCallback = null;
            } catch (Throwable var7) {
               if (AgentWebConfig.DEBUG) {
                  var7.printStackTrace();
               }
               break label72;
            }
         }

         var1 = this.mUriValueCallbacks;
         if (var1 != null) {
            label65:
            try {
               var1.onReceiveValue(null);
               this.mUriValueCallbacks = null;
            } catch (Throwable var6) {
               if (AgentWebConfig.DEBUG) {
                  var6.printStackTrace();
               }
               break label65;
            }
         }
      }
   }

   private List<String> checkNeedPermission() {
      ArrayList var1 = new ArrayList();
      if (!AgentWebUtils.hasPermission(this.mActivity, AgentWebPermissions.CAMERA)) {
         var1.add(AgentWebPermissions.CAMERA[0]);
      }

      if (!AgentWebUtils.hasPermission(this.mActivity, AgentWebPermissions.STORAGE)) {
         var1.addAll(Arrays.asList(AgentWebPermissions.STORAGE));
      }

      return var1;
   }

   public static Queue<FileParcel> convertFile(String[] var0) throws Exception {
      if (var0 != null && var0.length != 0) {
         int var1 = Runtime.getRuntime().availableProcessors();
         int var2 = 1;
         if (var0.length <= ++var1) {
            var1 = var0.length;
         }

         ExecutorService var5 = Executors.newFixedThreadPool(var1);
         LinkedBlockingQueue var4 = new LinkedBlockingQueue();
         CountDownLatch var7 = new CountDownLatch(var0.length);

         for (String var6 : var0) {
            if (TextUtils.isEmpty(var6)) {
               var7.countDown();
            } else {
               var5.execute(new FileChooser.EncodeFileRunnable(var6, var4, var7, var2));
               var2++;
            }
         }

         var7.await();
         ThreadPoolExecutor var8 = (ThreadPoolExecutor)var5;
         if (!var8.isShutdown()) {
            var8.shutdownNow();
         }

         return var4;
      } else {
         return null;
      }
   }

   private void convertFileAndCallback(Uri[] var1) {
      if (var1 != null && var1.length != 0) {
         String[] var2 = AgentWebUtils.uriToPath(this.mActivity, var1);
         if (var2 != null && var2.length != 0) {
            FileCompressor.getInstance().fileCompress("customize", var1, new ValueCallback<Uri[]>(this) {
               final FileChooser this$0;

               {
                  this.this$0 = var1;
               }

               public void onReceiveValue(Uri[] var1) {
                  String[] var7 = AgentWebUtils.uriToPath(this.this$0.mActivity, var1);
                  if (var7 != null && var7.length != 0) {
                     int var4 = var7.length;
                     int var2 = 0;

                     int var3;
                     for (var3 = 0; var2 < var4; var2++) {
                        String var5 = var7[var2];
                        if (!TextUtils.isEmpty(var5)) {
                           File var10 = new File(var5);
                           if (var10.exists()) {
                              var3 = (int)((long)var3 + var10.length());
                           }
                        }
                     }

                     if (var3 > AgentWebConfig.MAX_FILE_LENGTH) {
                        if (this.this$0.mAgentWebUIController.get() != null) {
                           AbsAgentWebUIController var6 = this.this$0.mAgentWebUIController.get();
                           Activity var11 = this.this$0.mActivity;
                           var2 = R.string.agentweb_max_file_length_limit;
                           StringBuilder var8 = new StringBuilder();
                           var8.append(AgentWebConfig.MAX_FILE_LENGTH / 1024 / 1024);
                           var8.append("");
                           var6.onShowMessage(var11.getString(var2, new Object[]{var8.toString()}), "convertFileAndCallback");
                        }

                        this.this$0.mJsChannelCallback.call(null);
                     } else {
                        AsyncTask.THREAD_POOL_EXECUTOR.execute(new FileChooser.CovertFileThread(this.this$0.mJsChannelCallback, var7));
                     }
                  } else {
                     this.this$0.mJsChannelCallback.call(null);
                  }
               }
            });
            return;
         }
      }

      this.mJsChannelCallback.call(null);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String convertFileParcelObjectsToJson(Collection<FileParcel> var0) {
      if (var0 != null && var0.size() != 0) {
         Iterator var3 = var0.iterator();
         JSONArray var6 = new JSONArray();

         while (true) {
            try {
               if (!var3.hasNext()) {
                  break;
               }

               JSONObject var1 = new JSONObject();
               FileParcel var2 = (FileParcel)var3.next();
               var1.put("contentPath", var2.getContentPath());
               var1.put("fileBase64", var2.getFileBase64());
               var1.put("mId", var2.getId());
               var6.put(var1);
            } catch (Throwable var5) {
               var5.printStackTrace();
               break;
            }
         }

         StringBuilder var7 = new StringBuilder();
         var7.append(var6);
         var7.append("");
         return var7.toString();
      } else {
         return null;
      }
   }

   private void fileChooser() {
      if (AgentWebUtils.getDeniedPermissions(this.mActivity, AgentWebPermissions.STORAGE).isEmpty()) {
         this.touchOffFileChooserAction();
      } else {
         Action var1 = Action.createPermissionsAction(AgentWebPermissions.STORAGE);
         var1.setFromIntention(5);
         var1.setPermissionListener(this.mPermissionListener);
         AgentActionFragment.start(this.mActivity, var1);
      }
   }

   private static void fileCompressAndValuesCallback(Uri var0, ValueCallback<Uri> var1) {
      FileCompressor var2 = FileCompressor.getInstance();
      var1 = new ValueCallback<Uri[]>(var1) {
         final ValueCallback val$valueCallback;

         {
            this.val$valueCallback = var1;
         }

         public void onReceiveValue(Uri[] var1) {
            ValueCallback var2 = this.val$valueCallback;
            if (var2 != null) {
               if (var1 != null && var1.length > 0) {
                  var2.onReceiveValue(var1[0]);
               } else {
                  var2.onReceiveValue(Uri.EMPTY);
               }
            }
         }
      };
      var2.fileCompress("system", new Uri[]{var0}, var1);
   }

   private static void fileCompressAndValuesCallback(Uri[] var0, ValueCallback<Uri[]> var1) {
      FileCompressor.getInstance().fileCompress("system", var0, new ValueCallback<Uri[]>(var1) {
         final ValueCallback val$valueCallback;

         {
            this.val$valueCallback = var1;
         }

         public void onReceiveValue(Uri[] var1) {
            ValueCallback var2 = this.val$valueCallback;
            if (var2 != null) {
               var2.onReceiveValue(var1);
            }
         }
      });
   }

   private Callback getCallBack() {
      return new Callback(this) {
         final FileChooser this$0;

         {
            this.this$0 = var1;
         }

         public boolean handleMessage(Message var1) {
            int var2 = var1.what;
            if (var2 != 0) {
               if (var2 != 1) {
                  this.this$0.cancel();
               } else {
                  this.this$0.mCameraState = false;
                  this.this$0.fileChooser();
               }
            } else {
               this.this$0.mCameraState = true;
               this.this$0.onCameraAction();
            }

            return true;
         }
      };
   }

   private AgentActionFragment.ChooserListener getChooserListener() {
      return new AgentActionFragment.ChooserListener(this) {
         final FileChooser this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onChoiceResult(int var1, int var2, Intent var3) {
            this.this$0.onIntentResult(var1, var2, var3);
         }
      };
   }

   private Intent getFileChooserIntent() {
      if (VERSION.SDK_INT >= 21) {
         FileChooserParams var1 = this.mFileChooserParams;
         if (var1 != null) {
            Intent var2 = var1.createIntent();
            if (var2 != null) {
               if (this.mFileChooserParams.getMode() == 1) {
                  var2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
               }

               if (this.mFileChooserParams.getAcceptTypes() != null && this.mFileChooserParams.getAcceptTypes().length > 1) {
                  var2.putExtra("android.intent.extra.MIME_TYPES", this.mFileChooserParams.getAcceptTypes());
               }

               if (Objects.equals(var2.getAction(), "android.intent.action.GET_CONTENT")) {
                  var2.setAction("android.intent.action.OPEN_DOCUMENT");
               }

               return var2;
            }
         }
      }

      Intent var3 = new Intent();
      if (VERSION.SDK_INT >= 19) {
         var3.setAction("android.intent.action.OPEN_DOCUMENT");
      } else {
         var3.setAction("android.intent.action.GET_CONTENT");
      }

      var3.addCategory("android.intent.category.OPENABLE");
      if (TextUtils.isEmpty(this.mAcceptType)) {
         var3.setType("*/*");
      } else {
         var3.setType(this.mAcceptType);
      }

      var3.addFlags(1);
      return Intent.createChooser(var3, "");
   }

   public static FileChooser.Builder newBuilder(Activity var0, WebView var1) {
      return new FileChooser.Builder().setActivity(var0).setWebView(var1);
   }

   private void onCameraAction() {
      if (this.mActivity != null) {
         PermissionInterceptor var1 = this.mPermissionInterceptor;
         if (var1 != null && var1.intercept(this.mWebView.getUrl(), AgentWebPermissions.CAMERA, "camera")) {
            this.cancel();
         } else {
            Action var2 = new Action();
            if (VERSION.SDK_INT >= 23) {
               List var3 = this.checkNeedPermission();
               if (!var3.isEmpty()) {
                  var2.setAction(1);
                  var2.setPermissions(var3.toArray(new String[0]));
                  var2.setFromIntention(2);
                  var2.setPermissionListener(this.mPermissionListener);
                  AgentActionFragment.start(this.mActivity, var2);
                  return;
               }
            }

            this.openCameraAction();
         }
      }
   }

   private void openCameraAction() {
      Action var1 = new Action();
      if (this.mVideoState) {
         var1.setAction(4);
      } else {
         var1.setAction(3);
      }

      var1.setChooserListener(this.getChooserListener());
      AgentActionFragment.start(this.mActivity, var1);
   }

   private void openFileChooserInternal() {
      if (VERSION.SDK_INT >= 21) {
         FileChooserParams var5 = this.mFileChooserParams;
         if (var5 != null && var5.getAcceptTypes() != null) {
            String[] var6 = this.mFileChooserParams.getAcceptTypes();
            int var4 = var6.length;
            int var2 = 0;
            boolean var1 = false;

            boolean var3;
            while (true) {
               var3 = var1;
               if (var2 >= var4) {
                  break;
               }

               String var11 = var6[var2];
               if (!TextUtils.isEmpty(var11)) {
                  if (var11.contains("*/") || var11.contains("image/")) {
                     var3 = true;
                     break;
                  }

                  if (var11.contains("video/")) {
                     this.mVideoState = true;
                     var1 = true;
                  }
               }

               var2++;
            }

            if (!var3) {
               this.touchOffFileChooserAction();
               return;
            }
         }
      }

      if (!TextUtils.isEmpty(this.mAcceptType) && !this.mAcceptType.contains("*/") && !this.mAcceptType.contains("image/")) {
         this.touchOffFileChooserAction();
      } else {
         if (this.mAgentWebUIController.get() != null) {
            AbsAgentWebUIController var9 = this.mAgentWebUIController.get();
            WebView var12 = this.mWebView;
            String var7 = var12.getUrl();
            String var10 = this.mActivity.getString(R.string.agentweb_camera);
            String var13 = this.mActivity.getString(R.string.agentweb_file_chooser);
            Callback var8 = this.getCallBack();
            var9.onSelectItemsPrompt(var12, var7, new String[]{var10, var13}, var8);
         }
      }
   }

   private void permissionResult(boolean var1, int var2) {
      if (var2 == 5) {
         if (var1) {
            this.touchOffFileChooserAction();
         } else {
            this.cancel();
            if (this.mAgentWebUIController.get() != null) {
               this.mAgentWebUIController.get().onPermissionsDeny(AgentWebPermissions.STORAGE, "Storage", "Open file chooser");
            }
         }
      } else if (var2 == 2) {
         if (var1) {
            this.openCameraAction();
         } else {
            this.cancel();
            if (this.mAgentWebUIController.get() != null) {
               this.mAgentWebUIController.get().onPermissionsDeny(AgentWebPermissions.CAMERA, "Camera", "Take photo");
            }
         }
      }
   }

   private Uri[] processData(Intent var1) {
      Object var5 = null;
      if (var1 == null) {
         return null;
      } else {
         String var4 = var1.getDataString();
         boolean var3 = TextUtils.isEmpty(var4);
         int var2 = 0;
         if (!var3) {
            return new Uri[]{Uri.parse(var4)};
         } else {
            ClipData var7;
            if (VERSION.SDK_INT >= 16) {
               var7 = var1.getClipData();
            } else {
               var7 = null;
            }

            Uri[] var6 = (Uri[])var5;
            if (var7 != null) {
               var6 = (Uri[])var5;
               if (var7.getItemCount() > 0) {
                  var5 = new Uri[var7.getItemCount()];

                  while (true) {
                     var6 = (Uri[])var5;
                     if (var2 >= var7.getItemCount()) {
                        break;
                     }

                     ((Object[])var5)[var2] = var7.getItemAt(var2).getUri();
                     var2++;
                  }
               }
            }

            return var6;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void touchOffFileChooserAction() {
      Action var1 = new Action();
      var1.setAction(2);
      var1.setChooserListener(this.getChooserListener());

      label27:
      try {
         var1.setIntent(this.getFileChooserIntent());
         AgentActionFragment.start(this.mActivity, var1);
      } catch (Throwable var3) {
         if (AgentWebConfig.DEBUG) {
            var3.printStackTrace();
         }
         break label27;
      }
   }

   public void onIntentResult(int var1, int var2, Intent var3) {
      if (596 == var1) {
         if (var2 == 0 || var3 == null) {
            this.cancel();
         } else if (var2 != -1) {
            this.cancel();
         } else if (this.mJsChannel) {
            Uri[] var6;
            if (this.mCameraState) {
               Uri[] var7 = new Uri[]{(Uri)var3.getParcelableExtra("KEY_URI")};
               var6 = var7;
            } else {
               var6 = this.processData(var3);
            }

            this.convertFileAndCallback(var6);
         } else if (VERSION.SDK_INT >= 21) {
            Uri[] var5;
            if (this.mCameraState) {
               Uri[] var4 = new Uri[]{(Uri)var3.getParcelableExtra("KEY_URI")};
               var5 = var4;
            } else {
               var5 = this.processData(var3);
            }

            this.aboveLollipopCheckFilesAndCallback(var5, this.mCameraState);
         } else if (this.mUriValueCallback == null) {
            this.cancel();
         } else {
            if (this.mCameraState) {
               fileCompressAndValuesCallback((Uri)var3.getParcelableExtra("KEY_URI"), this.mUriValueCallback);
               this.mUriValueCallback = null;
            } else {
               this.belowLollipopUriCallback(var3);
            }
         }
      }
   }

   public void openFileChooser() {
      if (!AgentWebUtils.isUIThread()) {
         AgentWebUtils.runInUiThread(new Runnable(this) {
            final FileChooser this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.openFileChooser();
            }
         });
      } else {
         this.openFileChooserInternal();
      }
   }

   private static final class AboveLCallback implements Callback {
      private WeakReference<AbsAgentWebUIController> controller;
      private Uri[] mUris;
      private ValueCallback<Uri[]> mValueCallback;

      private AboveLCallback(ValueCallback<Uri[]> var1, Uri[] var2, WeakReference<AbsAgentWebUIController> var3) {
         this.mValueCallback = var1;
         this.mUris = var2;
         this.controller = var3;
      }

      private void safeHandleMessage(Message var1) {
         ValueCallback var2 = this.mValueCallback;
         if (var2 != null) {
            FileChooser.fileCompressAndValuesCallback(this.mUris, var2);
         }

         WeakReference var3 = this.controller;
         if (var3 != null && var3.get() != null) {
            this.controller.get().onCancelLoading();
         }
      }

      public boolean handleMessage(Message var1) {
         AgentWebUtils.runInUiThread(new Runnable(this, var1) {
            final FileChooser.AboveLCallback this$0;
            final Message val$msg;

            {
               this.this$0 = var1;
               this.val$msg = var2;
            }

            @Override
            public void run() {
               this.this$0.safeHandleMessage(this.val$msg);
            }
         });
         return false;
      }
   }

   public static final class Builder {
      private String mAcceptType;
      private Activity mActivity;
      private FileChooserParams mFileChooserParams;
      private boolean mJsChannel = false;
      private Callback mJsChannelCallback;
      private PermissionInterceptor mPermissionInterceptor;
      private ValueCallback<Uri> mUriValueCallback;
      private ValueCallback<Uri[]> mUriValueCallbacks;
      private WebView mWebView;

      public Builder() {
         this.mAcceptType = "*/*";
      }

      public FileChooser build() {
         return new FileChooser(this);
      }

      public FileChooser.Builder setAcceptType(String var1) {
         this.mAcceptType = var1;
         return this;
      }

      public FileChooser.Builder setActivity(Activity var1) {
         this.mActivity = var1;
         return this;
      }

      public FileChooser.Builder setFileChooserParams(FileChooserParams var1) {
         this.mFileChooserParams = var1;
         return this;
      }

      public FileChooser.Builder setJsChannelCallback(Callback var1) {
         this.mJsChannelCallback = var1;
         this.mJsChannel = true;
         this.mUriValueCallback = null;
         this.mUriValueCallbacks = null;
         return this;
      }

      public FileChooser.Builder setPermissionInterceptor(PermissionInterceptor var1) {
         this.mPermissionInterceptor = var1;
         return this;
      }

      public FileChooser.Builder setUriValueCallback(ValueCallback<Uri> var1) {
         this.mUriValueCallback = var1;
         this.mJsChannel = false;
         this.mUriValueCallbacks = null;
         return this;
      }

      public FileChooser.Builder setUriValueCallbacks(ValueCallback<Uri[]> var1) {
         this.mUriValueCallbacks = var1;
         this.mUriValueCallback = null;
         this.mJsChannel = false;
         return this;
      }

      public FileChooser.Builder setWebView(WebView var1) {
         this.mWebView = var1;
         return this;
      }
   }

   static class CovertFileThread implements Runnable {
      private WeakReference<FileChooser.JsChannelCallback> mJsChannelCallback;
      private String[] paths;

      private CovertFileThread(FileChooser.JsChannelCallback var1, String[] var2) {
         this.mJsChannelCallback = new WeakReference<>(var1);
         this.paths = var2;
      }

      @Override
      public void run() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 03: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
         // 06: astore 1
         // 07: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 0a: ldc "agentweb-thread"
         // 0c: invokevirtual java/lang/Thread.setName (Ljava/lang/String;)V
         // 0f: aload 0
         // 10: getfield com/just/agentweb/filechooser/FileChooser$CovertFileThread.paths [Ljava/lang/String;
         // 13: invokestatic com/just/agentweb/filechooser/FileChooser.convertFile ([Ljava/lang/String;)Ljava/util/Queue;
         // 16: invokestatic com/just/agentweb/filechooser/FileChooser.convertFileParcelObjectsToJson (Ljava/util/Collection;)Ljava/lang/String;
         // 19: astore 3
         // 1a: aload 0
         // 1b: getfield com/just/agentweb/filechooser/FileChooser$CovertFileThread.mJsChannelCallback Ljava/lang/ref/WeakReference;
         // 1e: astore 2
         // 1f: aload 2
         // 20: ifnull 44
         // 23: aload 2
         // 24: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
         // 27: ifnull 44
         // 2a: aload 0
         // 2b: getfield com/just/agentweb/filechooser/FileChooser$CovertFileThread.mJsChannelCallback Ljava/lang/ref/WeakReference;
         // 2e: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
         // 31: checkcast com/just/agentweb/filechooser/FileChooser$JsChannelCallback
         // 34: aload 3
         // 35: invokevirtual com/just/agentweb/filechooser/FileChooser$JsChannelCallback.call (Ljava/lang/String;)V
         // 38: goto 44
         // 3b: astore 2
         // 3c: goto 4c
         // 3f: astore 2
         // 40: aload 2
         // 41: invokevirtual java/lang/Exception.printStackTrace ()V
         // 44: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 47: aload 1
         // 48: invokevirtual java/lang/Thread.setName (Ljava/lang/String;)V
         // 4b: return
         // 4c: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 4f: aload 1
         // 50: invokevirtual java/lang/Thread.setName (Ljava/lang/String;)V
         // 53: aload 2
         // 54: athrow
      }
   }

   static class EncodeFileRunnable implements Runnable {
      private String filePath;
      private int id;
      private CountDownLatch mCountDownLatch;
      private Queue<FileParcel> mQueue;

      public EncodeFileRunnable(String var1, Queue<FileParcel> var2, CountDownLatch var3, int var4) {
         this.filePath = var1;
         this.mQueue = var2;
         this.mCountDownLatch = var3;
         this.id = var4;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void run() {
         FileInputStream var4 = null;

         InputStream var65;
         label362: {
            label361: {
               label366: {
                  Object var3;
                  File var5;
                  try {
                     var5 = new File(this.filePath);
                     String var2 = FileChooser.TAG;
                     var3 = new StringBuilder();
                     var3.append("encode file:");
                     var3.append(var5.length());
                     Log.e(var2, var3.toString());
                     if (!var5.exists()) {
                        break label366;
                     }

                     var65 = new FileInputStream(var5);
                  } finally {
                     ;
                  }

                  label367: {
                     label368: {
                        try {
                           var3 = new ByteArrayOutputStream();
                        } finally {
                           Object var69 = null;
                           var66 = var3;
                           var3 = var69;
                           break label368;
                        }

                        Throwable var10000;
                        label349: {
                           try {
                              var67 = new byte[1024];
                           } catch (Throwable var60) {
                              var10000 = var60;
                              boolean var10001 = false;
                              break label349;
                           }

                           while (true) {
                              int var1;
                              try {
                                 var1 = var65.read(var67, 0, 1024);
                              } catch (Throwable var59) {
                                 var10000 = var59;
                                 boolean var72 = false;
                                 break;
                              }

                              if (var1 == -1) {
                                 try {
                                    Queue var68 = this.mQueue;
                                    FileParcel var6 = new FileParcel(this.id, var5.getAbsolutePath(), Base64.encodeToString(var3.toByteArray(), 0));
                                    var68.offer(var6);
                                    break label367;
                                 } catch (Throwable var58) {
                                    var10000 = var58;
                                    boolean var74 = false;
                                    break;
                                 }
                              }

                              try {
                                 var3.write(var67, 0, var1);
                              } catch (Throwable var61) {
                                 var10000 = var61;
                                 boolean var73 = false;
                                 break;
                              }
                           }
                        }

                        var66 = var10000;
                     }

                     boolean var14 = false /* VF: Semaphore variable */;

                     try {
                        var14 = true;
                        var66.printStackTrace();
                        var14 = false;
                     } finally {
                        if (var14) {
                           AgentWebUtils.closeIO(var65);
                           AgentWebUtils.closeIO((Closeable)var3);
                           this.mCountDownLatch.countDown();
                        }
                     }

                     AgentWebUtils.closeIO(var65);
                     var65 = (InputStream)var3;
                     break label362;
                  }

                  var4 = var65;
                  var65 = (InputStream)var3;
                  break label361;
               }

               var65 = null;
            }

            AgentWebUtils.closeIO(var4);
         }

         AgentWebUtils.closeIO(var65);
         this.mCountDownLatch.countDown();
      }
   }

   static class JsChannelCallback {
      WeakReference<Callback> callback = null;

      JsChannelCallback(Callback var1) {
         this.callback = new WeakReference<>(var1);
      }

      public static FileChooser.JsChannelCallback create(Callback var0) {
         return new FileChooser.JsChannelCallback(var0);
      }

      void call(String var1) {
         WeakReference var2 = this.callback;
         if (var2 != null && var2.get() != null) {
            this.callback.get().handleMessage(Message.obtain(null, 2077613503, var1));
         }
      }
   }

   private static final class WaitPhotoRunnable implements Runnable {
      private Callback mCallback;
      private String path;

      private WaitPhotoRunnable(String var1, Callback var2) {
         this.path = var1;
         this.mCallback = var2;
      }

      @Override
      public void run() {
         if (!TextUtils.isEmpty(this.path) && new File(this.path).exists()) {
            int var1 = 0;

            int var2;
            while (true) {
               var2 = var1;
               if (var1 > FileChooser.MAX_WAIT_PHOTO_MS) {
                  break;
               }

               int var3 = var1 + 300;
               SystemClock.sleep(300L);
               var1 = var3;
               if (new File(this.path).length() > 0L) {
                  Callback var5 = this.mCallback;
                  var2 = var3;
                  if (var5 != null) {
                     var5.handleMessage(Message.obtain(null, 1));
                     this.mCallback = null;
                     var2 = var3;
                  }
                  break;
               }
            }

            if (var2 > FileChooser.MAX_WAIT_PHOTO_MS) {
               Callback var6 = this.mCallback;
               if (var6 != null) {
                  var6.handleMessage(Message.obtain(null, -1));
               }
            }

            this.mCallback = null;
            this.path = null;
         } else {
            Callback var4 = this.mCallback;
            if (var4 != null) {
               var4.handleMessage(Message.obtain(null, -1));
            }
         }
      }
   }
}
