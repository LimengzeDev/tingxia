package com.just.agentweb;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.provider.DocumentsContract;
import android.provider.MediaStore.Images.Media;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.OnClickListener;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebChromeClient.FileChooserParams;
import android.widget.Toast;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.os.EnvironmentCompat;
import androidx.loader.content.CursorLoader;
import com.google.android.material.snackbar.Snackbar;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AgentWebUtils {
   private static final String TAG = "AgentWebUtils";
   private static Handler mHandler;
   private static Toast mToast;
   private static WeakReference<Snackbar> snackbarWeakReference;

   private AgentWebUtils() {
      throw new UnsupportedOperationException("u can't init me");
   }

   public static boolean checkNetwork(Context var0) {
      ConnectivityManager var3 = (ConnectivityManager)var0.getSystemService("connectivity");
      boolean var2 = false;
      if (var3 == null) {
         return false;
      } else {
         NetworkInfo var4 = var3.getActiveNetworkInfo();
         boolean var1 = var2;
         if (var4 != null) {
            var1 = var2;
            if (var4.isConnected()) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public static int checkNetworkType(Context var0) {
      NetworkInfo var2 = ((ConnectivityManager)var0.getSystemService("connectivity")).getActiveNetworkInfo();
      if (var2 == null) {
         return 0;
      } else {
         int var1 = var2.getType();
         if (var1 != 0) {
            return var1 != 1 && var1 != 6 && var1 != 9 ? 0 : 1;
         } else {
            var1 = var2.getSubtype();
            switch (var1) {
               case 1:
               case 2:
                  return 4;
               default:
                  switch (var1) {
                     case 12:
                        break;
                     case 13:
                     case 14:
                     case 15:
                        return 2;
                     default:
                        return 0;
                  }
               case 3:
               case 4:
               case 5:
               case 6:
                  return 3;
            }
         }
      }
   }

   public static boolean checkWifi(Context var0) {
      ConnectivityManager var3 = (ConnectivityManager)var0.getSystemService("connectivity");
      boolean var2 = false;
      if (var3 == null) {
         return false;
      } else {
         NetworkInfo var4 = var3.getActiveNetworkInfo();
         boolean var1 = var2;
         if (var4 != null) {
            var1 = var2;
            if (var4.isConnected()) {
               var1 = var2;
               if (var4.getType() == 1) {
                  var1 = true;
               }
            }
         }

         return var1;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void clearAgentWebCache(Context var0) {
      label24:
      try {
         File var1 = new File(getAgentWebFilePath(var0));
         clearCacheFolder(var1, 0);
      } catch (Throwable var3) {
         if (LogUtils.isDebug()) {
            var3.printStackTrace();
         }
         break label24;
      }
   }

   static void clearCache(Context var0, int var1) {
      Log.i("Info", String.format("Starting cache prune, deleting files older than %d days", var1));
      Log.i("Info", String.format("Cache pruning completed, %d files deleted", clearCacheFolder(var0.getCacheDir(), var1)));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static int clearCacheFolder(File var0, int var1) {
      if (var0 != null) {
         StringBuilder var10 = new StringBuilder();
         var10.append("dir:");
         var10.append(var0.getAbsolutePath());
         Log.i("Info", var10.toString());
      }

      int var3 = 0;
      int var2 = var3;
      if (var0 != null) {
         var2 = var3;
         if (var0.isDirectory()) {
            label142: {
               label149: {
                  int var6;
                  File[] var32;
                  try {
                     var32 = var0.listFiles();
                     var6 = var32.length;
                  } catch (Exception var26) {
                     var27 = var26;
                     var3 = 0;
                     break label149;
                  }

                  int var5 = 0;
                  var2 = 0;

                  while (true) {
                     var3 = var2;
                     if (var5 >= var6) {
                        break label142;
                     }

                     var0 = var32[var5];
                     var3 = var2;
                     int var4 = var2;

                     label134: {
                        Exception var10000;
                        label151: {
                           label152: {
                              try {
                                 if (!var0.isDirectory()) {
                                    break label152;
                                 }
                              } catch (Exception var25) {
                                 var10000 = var25;
                                 boolean var10001 = false;
                                 break label151;
                              }

                              var4 = var2;

                              try {
                                 var3 = var2 + clearCacheFolder(var0, var1);
                              } catch (Exception var24) {
                                 var10000 = var24;
                                 boolean var34 = false;
                                 break label151;
                              }
                           }

                           var4 = var3;

                           long var8;
                           try {
                              var8 = var0.lastModified();
                           } catch (Exception var23) {
                              var10000 = var23;
                              boolean var35 = false;
                              break label151;
                           }

                           var4 = var3;

                           Date var11;
                           try {
                              var11 = new Date;
                           } catch (Exception var22) {
                              var10000 = var22;
                              boolean var36 = false;
                              break label151;
                           }

                           var4 = var3;

                           try {
                              var11./* $VF: Unable to resugar constructor */<init>();
                           } catch (Exception var21) {
                              var10000 = var21;
                              boolean var37 = false;
                              break label151;
                           }

                           var2 = var3;
                           var4 = var3;

                           try {
                              if (var8 >= var11.getTime() - (long)var1 * 86400000L) {
                                 break label134;
                              }
                           } catch (Exception var20) {
                              var10000 = var20;
                              boolean var38 = false;
                              break label151;
                           }

                           var4 = var3;

                           try {
                              var33 = TAG;
                           } catch (Exception var19) {
                              var10000 = var19;
                              boolean var39 = false;
                              break label151;
                           }

                           var4 = var3;

                           StringBuilder var12;
                           try {
                              var12 = new StringBuilder;
                           } catch (Exception var18) {
                              var10000 = var18;
                              boolean var40 = false;
                              break label151;
                           }

                           var4 = var3;

                           try {
                              var12./* $VF: Unable to resugar constructor */<init>();
                           } catch (Exception var17) {
                              var10000 = var17;
                              boolean var41 = false;
                              break label151;
                           }

                           var4 = var3;

                           try {
                              var12.append("file name:");
                           } catch (Exception var16) {
                              var10000 = var16;
                              boolean var42 = false;
                              break label151;
                           }

                           var4 = var3;

                           try {
                              var12.append(var0.getName());
                           } catch (Exception var15) {
                              var10000 = var15;
                              boolean var43 = false;
                              break label151;
                           }

                           var4 = var3;

                           try {
                              Log.i(var33, var12.toString());
                           } catch (Exception var14) {
                              var10000 = var14;
                              boolean var44 = false;
                              break label151;
                           }

                           var4 = var3;

                           boolean var7;
                           try {
                              var7 = var0.delete();
                           } catch (Exception var13) {
                              var10000 = var13;
                              boolean var45 = false;
                              break label151;
                           }

                           var2 = var3;
                           if (var7) {
                              var2 = var3 + 1;
                           }
                           break label134;
                        }

                        var27 = var10000;
                        var3 = var4;
                        break;
                     }

                     var5++;
                  }
               }

               Log.e("Info", String.format("Failed to clean the cache, result %s", var27.getMessage()));
            }

            var2 = var3;
         }
      }

      return var2;
   }

   static final void clearWebView(WebView var0) {
      if (var0 != null) {
         if (Looper.myLooper() == Looper.getMainLooper()) {
            var0.loadUrl("about:blank");
            var0.stopLoading();
            if (var0.getHandler() != null) {
               var0.getHandler().removeCallbacksAndMessages(null);
            }

            var0.removeAllViews();
            ViewGroup var1 = (ViewGroup)var0.getParent();
            if (var1 != null) {
               var1.removeView(var0);
            }

            var0.setWebChromeClient(null);
            var0.setWebViewClient(null);
            var0.setTag(null);
            var0.clearHistory();
            var0.destroy();
         }
      }
   }

   static void clearWebViewAllCache(Context var0) {
      try {
         LollipopFixedWebView var1 = new LollipopFixedWebView(var0.getApplicationContext());
         clearWebViewAllCache(var0, var1);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   static void clearWebViewAllCache(Context var0, WebView var1) {
      try {
         AgentWebConfig.removeAllCookies(null);
         var1.getSettings().setCacheMode(2);
         var0.deleteDatabase("webviewCache.db");
         var0.deleteDatabase("webview.db");
         var1.clearCache(true);
         var1.clearHistory();
         var1.clearFormData();
         File var3 = new File(AgentWebConfig.getCachePath(var0));
         clearCacheFolder(var3, 0);
      } catch (Exception var2) {
         if (AgentWebConfig.DEBUG) {
            var2.printStackTrace();
         }
      }
   }

   public static void closeIO(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
            var1.printStackTrace();
         }
      }
   }

   public static File createFileByName(Context var0, String var1, boolean var2) {
      String var3 = getAgentWebFilePath(var0);
      if (TextUtils.isEmpty(var3)) {
         return null;
      } else {
         File var4 = new File(var3, var1);
         if (var4.exists()) {
            if (!var2) {
               return var4;
            }

            var4.delete();
         }

         var4.createNewFile();
         return var4;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static File createImageFile(Context var0) {
      try {
         SimpleDateFormat var1 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
         Date var2 = new Date();
         var5 = createFileByName(var0, String.format("aw_%s.jpg", var1.format(var2)), true);
      } catch (Throwable var4) {
         var4.printStackTrace();
         return null;
      }

      return var5;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static File createVideoFile(Context var0) {
      try {
         SimpleDateFormat var1 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault());
         Date var2 = new Date();
         var5 = createFileByName(var0, String.format("aw_%s.mp4", var1.format(var2)), true);
      } catch (Throwable var4) {
         var4.printStackTrace();
         return null;
      }

      return var5;
   }

   static void dismiss() {
      WeakReference var0 = snackbarWeakReference;
      if (var0 != null && var0.get() != null) {
         snackbarWeakReference.get().dismiss();
         snackbarWeakReference = null;
      }
   }

   public static int dp2px(Context var0, float var1) {
      return (int)(var1 * var0.getResources().getDisplayMetrics().density + 0.5F);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAgentWebFilePath(Context var0) {
      if (!TextUtils.isEmpty(AgentWebConfig.AGENTWEB_FILE_PATH)) {
         return AgentWebConfig.AGENTWEB_FILE_PATH;
      } else {
         File var6 = new File(getDiskExternalCacheDir(var0), "agentweb-cache");
         boolean var4 = false /* VF: Semaphore variable */;

         label27:
         try {
            var4 = true;
            if (!var6.exists()) {
               var6.mkdirs();
               var4 = false;
            } else {
               var4 = false;
            }
         } finally {
            if (var4) {
               LogUtils.i(TAG, "create dir exception");
               break label27;
            }
         }

         String var1 = TAG;
         StringBuilder var2 = new StringBuilder();
         var2.append("path:");
         var2.append(var6.getAbsolutePath());
         var2.append("  path:");
         var2.append(var6.getPath());
         LogUtils.i(var1, var2.toString());
         String var7 = var6.getAbsolutePath();
         AgentWebConfig.AGENTWEB_FILE_PATH = var7;
         return var7;
      }
   }

   public static AbsAgentWebUIController getAgentWebUIControllerByWebView(WebView var0) {
      return getWebParentLayoutByWebView(var0).provide();
   }

   public static String getApplicationName(Context var0) {
      Object var1 = null;

      PackageManager var2;
      try {
         var2 = var0.getApplicationContext().getPackageManager();
      } catch (NameNotFoundException var4) {
         Object var5 = null;
         return (String)var5.getApplicationLabel((ApplicationInfo)var1);
      }

      try {
         var6 = var2.getApplicationInfo(var0.getPackageName(), 0);
      } catch (NameNotFoundException var3) {
         return (String)var2.getApplicationLabel((ApplicationInfo)var1);
      }

      return (String)var2.getApplicationLabel(var6);
   }

   public static long getAvailableStorage() {
      int var0;
      long var1;
      try {
         StatFs var3 = new StatFs(Environment.getExternalStorageDirectory().toString());
         if (VERSION.SDK_INT >= 18) {
            return var3.getAvailableBlocksLong() * var3.getBlockSizeLong();
         }

         var1 = (long)var3.getAvailableBlocks();
         var0 = var3.getBlockSize();
      } catch (RuntimeException var4) {
         return 0L;
      }

      return var1 * (long)var0;
   }

   public static Intent getCommonFileIntentCompat(Context var0, File var1) {
      Intent var2 = new Intent().setAction("android.intent.action.VIEW");
      setIntentDataAndType(var0, var2, getMIMEType(var1), var1, false);
      return var2;
   }

   static String getDataColumn(Context var0, Uri var1, String var2, String[] var3) {
      Object var4 = null;

      try {
         var11 = var0.getContentResolver().query(var1, new String[]{"_data"}, var2, var3, null);
      } finally {
         ;
      }

      label83: {
         if (var11 != null) {
            try {
               if (var11.moveToFirst()) {
                  var0 = var11.getString(var11.getColumnIndexOrThrow("_data"));
                  break label83;
               }
            } finally {
               if (var11 != null) {
                  var11.close();
               }

               throw var0;
            }
         }

         if (var11 != null) {
            var11.close();
         }

         return null;
      }

      var11.close();
      return (String)var0;
   }

   public static List<String> getDeniedPermissions(Activity var0, String[] var1) {
      if (var1 != null && var1.length != 0) {
         ArrayList var3 = new ArrayList(var1.length);

         for (int var2 = 0; var2 < var1.length; var2++) {
            if (!hasPermission(var0, var1[var2])) {
               var3.add(var1[var2]);
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   static String getDiskExternalCacheDir(Context var0) {
      File var1 = var0.getExternalCacheDir();
      return "mounted".equals(EnvironmentCompat.getStorageState(var1)) ? var1.getAbsolutePath() : null;
   }

   static String getFileAbsolutePath(Activity var0, Uri var1) {
      String var3 = null;
      if (var0 != null && var1 != null) {
         if (VERSION.SDK_INT < 19 || !DocumentsContract.isDocumentUri(var0, var1)) {
            var3 = var1.getAuthority();
            StringBuilder var13 = new StringBuilder();
            var13.append(var0.getPackageName());
            var13.append(".AgentWebFileProvider");
            if (var3.equalsIgnoreCase(var13.toString())) {
               var3 = var1.getPath();
               int var2 = var3.lastIndexOf("/");
               StringBuilder var10 = new StringBuilder();
               var10.append(getAgentWebFilePath(var0));
               var10.append(File.separator);
               var10.append(var3.substring(var2 + 1, var3.length()));
               return var10.toString();
            }

            if ("content".equalsIgnoreCase(var1.getScheme())) {
               if (isGooglePhotosUri(var1)) {
                  return var1.getLastPathSegment();
               }

               return getDataColumn(var0, var1, null, null);
            }

            if ("file".equalsIgnoreCase(var1.getScheme())) {
               return var1.getPath();
            }
         } else if (isExternalStorageDocument(var1)) {
            String[] var6 = DocumentsContract.getDocumentId(var1).split(":");
            if ("primary".equalsIgnoreCase(var6[0])) {
               StringBuilder var7 = new StringBuilder();
               var7.append(Environment.getExternalStorageDirectory());
               var7.append("/");
               var7.append(var6[1]);
               return var7.toString();
            }
         } else {
            if (isDownloadsDocument(var1)) {
               String var9 = DocumentsContract.getDocumentId(var1);
               return getDataColumn(var0, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(var9)), null, null);
            }

            if (isMediaDocument(var1)) {
               String[] var4 = DocumentsContract.getDocumentId(var1).split(":");
               String var5 = var4[0];
               if ("image".equals(var5)) {
                  var1 = Media.EXTERNAL_CONTENT_URI;
               } else if ("video".equals(var5)) {
                  var1 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
               } else {
                  var1 = var3;
                  if ("audio".equals(var5)) {
                     var1 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                  }
               }

               return getDataColumn(var0, var1, "_id=?", new String[]{var4[1]});
            }
         }
      }

      return null;
   }

   static Intent getInstallApkIntentCompat(Context var0, File var1) {
      Intent var2 = new Intent().setAction("android.intent.action.VIEW");
      setIntentDataAndType(var0, var2, "application/vnd.android.package-archive", var1, false);
      return var2;
   }

   static Intent getIntentCaptureCompat(Context var0, File var1) {
      Intent var2 = new Intent("android.media.action.IMAGE_CAPTURE");
      Uri var3 = getUriFromFile(var0, var1);
      var2.addCategory("android.intent.category.DEFAULT");
      var2.putExtra("output", var3);
      return var2;
   }

   static Intent getIntentVideoCompat(Context var0, File var1) {
      Intent var2 = new Intent("android.media.action.VIDEO_CAPTURE");
      Uri var3 = getUriFromFile(var0, var1);
      var2.addCategory("android.intent.category.DEFAULT");
      var2.putExtra("output", var3);
      return var2;
   }

   private static String getMIMEType(File var0) {
      String var1 = var0.getName();
      String var2 = var1.substring(var1.lastIndexOf(".") + 1, var1.length()).toLowerCase();
      String var3;
      if (var2.equals("pdf")) {
         var3 = "application/pdf";
      } else if (var2.equals("m4a") || var2.equals("mp3") || var2.equals("mid") || var2.equals("xmf") || var2.equals("ogg") || var2.equals("wav")) {
         var3 = "audio/*";
      } else if (var2.equals("3gp") || var2.equals("mp4")) {
         var3 = "video/*";
      } else if (var2.equals("jpg") || var2.equals("gif") || var2.equals("png") || var2.equals("jpeg") || var2.equals("bmp")) {
         var3 = "image/*";
      } else if (var2.equals("apk")) {
         var3 = "application/vnd.android.package-archive";
      } else if (var2.equals("pptx") || var2.equals("ppt")) {
         var3 = "application/vnd.ms-powerpoint";
      } else if (var2.equals("docx") || var2.equals("doc")) {
         var3 = "application/vnd.ms-word";
      } else if (!var2.equals("xlsx") && !var2.equals("xls")) {
         var3 = "*/*";
      } else {
         var3 = "application/vnd.ms-excel";
      }

      return var3;
   }

   private static String getRealPathBelowVersion(Context var0, Uri var1) {
      String var2 = TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append("method -> getRealPathBelowVersion ");
      var3.append(var1);
      var3.append("   path:");
      var3.append(var1.getPath());
      var3.append("    getAuthority:");
      var3.append(var1.getAuthority());
      LogUtils.i(var2, var3.toString());
      String[] var7 = new String[]{"_data"};
      Cursor var5 = new CursorLoader(var0, var1, var7, null, null, null).loadInBackground();
      String var4;
      if (var5 != null) {
         var5.moveToFirst();
         var4 = var5.getString(var5.getColumnIndex(var7[0]));
         var5.close();
      } else {
         var4 = null;
      }

      var2 = var4;
      if (var4 == null) {
         var2 = var1.getPath();
      }

      return var2;
   }

   @Deprecated
   static void getUIControllerAndShowMessage(Activity var0, String var1, String var2) {
      if (var0 != null && !var0.isFinishing()) {
         AbsAgentWebUIController var3 = ((WebParentLayout)var0.findViewById(R.id.web_parent_layout_id)).provide();
         if (var3 != null) {
            var3.onShowMessage(var1, var2);
         }
      }
   }

   public static Uri getUriFromFile(Context var0, File var1) {
      Uri var2;
      if (VERSION.SDK_INT >= 24) {
         var2 = getUriFromFileForN(var0, var1);
      } else {
         var2 = Uri.fromFile(var1);
      }

      return var2;
   }

   static Uri getUriFromFileForN(Context var0, File var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.getPackageName());
      var2.append(".AgentWebFileProvider");
      return FileProvider.getUriForFile(var0, var2.toString(), var1);
   }

   static WebParentLayout getWebParentLayoutByWebView(WebView var0) {
      if (!(var0.getParent() instanceof ViewGroup)) {
         throw new IllegalStateException("please check webcreator's create method was be called ?");
      } else {
         ViewParent var3 = var0.getParent();

         label26:
         while (true) {
            for (ViewGroup var4 = (ViewGroup)var3; var4 != null; var4 = null) {
               String var1 = TAG;
               StringBuilder var2 = new StringBuilder();
               var2.append("ViewGroup:");
               var2.append(var4);
               LogUtils.i(var1, var2.toString());
               if (var4.getId() == R.id.web_parent_layout_id) {
                  WebParentLayout var5 = (WebParentLayout)var4;
                  LogUtils.i(var1, "found WebParentLayout");
                  return var5;
               }

               var3 = var4.getParent();
               if (var3 instanceof ViewGroup) {
                  continue label26;
               }
            }

            throw new IllegalStateException("please check webcreator's create method was be called ?");
         }
      }
   }

   static void grantPermissions(Context var0, Intent var1, Uri var2, boolean var3) {
      byte var4;
      if (var3) {
         var4 = 3;
      } else {
         var4 = 1;
      }

      var1.addFlags(var4);
      Iterator var5 = var0.getPackageManager().queryIntentActivities(var1, 65536).iterator();

      while (var5.hasNext()) {
         var0.grantUriPermission(((ResolveInfo)var5.next()).activityInfo.packageName, var2, var4);
      }
   }

   public static boolean hasPermission(Context var0, List<String> var1) {
      if (VERSION.SDK_INT < 23) {
         return true;
      } else {
         for (String var2 : var1) {
            if (ContextCompat.checkSelfPermission(var0, var2) == -1) {
               return false;
            }

            var2 = AppOpsManagerCompat.permissionToOp(var2);
            if (!TextUtils.isEmpty(var2) && AppOpsManagerCompat.noteProxyOp(var0, var2, var0.getPackageName()) != 0) {
               return false;
            }
         }

         return true;
      }
   }

   public static boolean hasPermission(Context var0, String... var1) {
      return hasPermission(var0, Arrays.asList(var1));
   }

   static boolean isDownloadsDocument(Uri var0) {
      return "com.android.providers.downloads.documents".equals(var0.getAuthority());
   }

   static boolean isEmptyCollection(Collection var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static boolean isEmptyMap(Map var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static Method isExistMethod(Object var0, String var1, Class... var2) {
      if (var0 == null) {
         return null;
      } else {
         try {
            var0 = var0.getClass().getDeclaredMethod(var1, var2);
            var0.setAccessible(true);
            return var0;
         } finally {
            ;
         }
      }
   }

   static boolean isExternalStorageDocument(Uri var0) {
      return "com.android.externalstorage.documents".equals(var0.getAuthority());
   }

   static boolean isGooglePhotosUri(Uri var0) {
      return "com.google.android.apps.photos.content".equals(var0.getAuthority());
   }

   static boolean isJson(String var0) {
      boolean var2 = TextUtils.isEmpty(var0);
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         try {
            if (var0.startsWith("[")) {
               new JSONArray(var0);
            } else {
               new JSONObject(var0);
            }
         } catch (JSONException var3) {
            return var1;
         }

         return true;
      }
   }

   static boolean isMediaDocument(Uri var0) {
      return "com.android.providers.media.documents".equals(var0.getAuthority());
   }

   static boolean isOverriedMethod(Object var0, String var1, String var2, Class... var3) {
      String var6 = TAG;
      StringBuilder var7 = new StringBuilder();
      var7.append("  methodName:");
      var7.append(var1);
      var7.append("   method:");
      var7.append(var2);
      LogUtils.i(var6, var7.toString());
      boolean var5 = false;
      if (var0 == null) {
         return false;
      } else {
         boolean var4;
         label18: {
            try {
               var4 = var0.getClass().getMethod(var1, var3).toGenericString().contains(var2);
            } catch (Exception var8) {
               var4 = var5;
               if (LogUtils.isDebug()) {
                  var8.printStackTrace();
                  var4 = var5;
               }
               break label18;
            }

            var4 ^= true;
         }

         var1 = TAG;
         var0 = new StringBuilder();
         var0.append("isOverriedMethod:");
         var0.append(var4);
         LogUtils.i(var1, var0.toString());
         return var4;
      }
   }

   public static boolean isUIThread() {
      boolean var0;
      if (Looper.myLooper() == Looper.getMainLooper()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static String md5(String var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("MD5");
         var1.update(var0.getBytes());
         BigInteger var3 = new BigInteger(1, var1.digest());
         return var3.toString(16);
      } catch (Exception var2) {
         if (LogUtils.isDebug()) {
            var2.printStackTrace();
         }

         return "";
      }
   }

   public static void runInUiThread(Runnable var0) {
      if (mHandler == null) {
         mHandler = new Handler(Looper.getMainLooper());
      }

      mHandler.post(var0);
   }

   static void setIntentData(Context var0, Intent var1, File var2, boolean var3) {
      if (VERSION.SDK_INT >= 24) {
         var1.setData(getUriFromFile(var0, var2));
         var1.addFlags(1);
         if (var3) {
            var1.addFlags(2);
         }
      } else {
         var1.setData(Uri.fromFile(var2));
      }
   }

   static void setIntentDataAndType(Context var0, Intent var1, String var2, File var3, boolean var4) {
      if (VERSION.SDK_INT >= 24) {
         var1.setDataAndType(getUriFromFile(var0, var3), var2);
         var1.addFlags(1);
         if (var4) {
            var1.addFlags(2);
         }
      } else {
         var1.setDataAndType(Uri.fromFile(var3), var2);
      }
   }

   static void show(View var0, CharSequence var1, int var2, int var3, int var4, CharSequence var5, int var6, OnClickListener var7) {
      SpannableString var10 = new SpannableString(var1);
      var10.setSpan(new ForegroundColorSpan(var3), 0, var10.length(), 33);
      WeakReference var8 = new WeakReference<>(Snackbar.make(var0, var10, var2));
      snackbarWeakReference = var8;
      Snackbar var9 = (Snackbar)var8.get();
      var9.getView().setBackgroundColor(var4);
      if (var5 != null && var5.length() > 0 && var7 != null) {
         var9.setActionTextColor(var6);
         var9.setAction(var5, var7);
      }

      var9.show();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean showFileChooserCompat(
      Activity var0,
      WebView var1,
      ValueCallback<Uri[]> var2,
      FileChooserParams var3,
      PermissionInterceptor var4,
      ValueCallback var5,
      String var6,
      Callback var7
   ) {
      Throwable var10000;
      label357: {
         try {
            var65 = Class.forName("com.just.agentweb.filechooser.FileChooser")
               .getDeclaredMethod("newBuilder", Activity.class, WebView.class)
               .invoke(null, var0, var1);
            var68 = var65.getClass();
         } catch (Throwable var64) {
            var10000 = var64;
            boolean var10001 = false;
            break label357;
         }

         if (var2 != null) {
            try {
               Method var8 = var68.getDeclaredMethod("setUriValueCallbacks", ValueCallback.class);
               var8.setAccessible(true);
               var8.invoke(var65, var2);
            } catch (Throwable var63) {
               var10000 = var63;
               boolean var76 = false;
               break label357;
            }
         }

         if (var3 != null) {
            try {
               Method var75 = var68.getDeclaredMethod("setFileChooserParams", FileChooserParams.class);
               var75.setAccessible(true);
               var75.invoke(var65, var3);
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var77 = false;
               break label357;
            }
         }

         if (var5 != null) {
            try {
               Method var71 = var68.getDeclaredMethod("setUriValueCallback", ValueCallback.class);
               var71.setAccessible(true);
               var71.invoke(var65, var5);
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var78 = false;
               break label357;
            }
         }

         try {
            if (!TextUtils.isEmpty(var6)) {
               Method var72 = var68.getDeclaredMethod("setAcceptType", String.class);
               var72.setAccessible(true);
               var72.invoke(var65, var6);
            }
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var79 = false;
            break label357;
         }

         if (var7 != null) {
            try {
               Method var73 = var68.getDeclaredMethod("setJsChannelCallback", Callback.class);
               var73.setAccessible(true);
               var73.invoke(var65, var7);
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var80 = false;
               break label357;
            }
         }

         label331:
         try {
            Method var74 = var68.getDeclaredMethod("setPermissionInterceptor", PermissionInterceptor.class);
            var74.setAccessible(true);
            var74.invoke(var65, var4);
            Method var69 = var68.getDeclaredMethod("build");
            var69.setAccessible(true);
            Object var67 = var69.invoke(var65);
            Method var70 = var67.getClass().getDeclaredMethod("openFileChooser");
            var70.setAccessible(true);
            var70.invoke(var67);
            return true;
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var81 = false;
            break label331;
         }
      }

      Throwable var66 = var10000;
      if (LogUtils.isDebug()) {
         var66.printStackTrace();
      }

      if (var66 instanceof ClassNotFoundException) {
         LogUtils.e(TAG, "Please check whether compile'com.just.agentweb:filechooser:x.x.x' dependency was added.");
      }

      if (var2 != null) {
         LogUtils.i(TAG, "onReceiveValue empty");
         return false;
      } else {
         if (var5 != null) {
            var5.onReceiveValue(null);
         }

         return true;
      }
   }

   static void toastShowShort(Context var0, String var1) {
      Toast var2 = mToast;
      if (var2 == null) {
         mToast = Toast.makeText(var0.getApplicationContext(), var1, 0);
      } else {
         var2.setText(var1);
      }

      mToast.show();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] uriToPath(Activity var0, Uri[] var1) {
      if (var0 != null && var1 != null && var1.length != 0) {
         Throwable var10000;
         label147: {
            int var4;
            String[] var6;
            try {
               var6 = new String[var1.length];
               var4 = var1.length;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var10001 = false;
               break label147;
            }

            int var3 = 0;
            int var2 = 0;

            while (true) {
               if (var3 >= var4) {
                  return var6;
               }

               Uri var5 = var1[var3];

               label133: {
                  try {
                     if (VERSION.SDK_INT > 18) {
                        var20 = getFileAbsolutePath(var0, var5);
                        break label133;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var21 = false;
                     break;
                  }

                  try {
                     var20 = getRealPathBelowVersion(var0, var5);
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var22 = false;
                     break;
                  }
               }

               var6[var2] = var20;
               var3++;
               var2++;
            }
         }

         Throwable var19 = var10000;
         if (LogUtils.isDebug()) {
            var19.printStackTrace();
         }
      }

      return null;
   }
}
