package com.just.agentweb;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import com.download.library.DownloadImpl;
import com.download.library.DownloadListenerAdapter;
import com.download.library.Extra;
import com.download.library.ResourceRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class DefaultDownloadImpl implements DownloadListener {
   private static final String TAG = "DefaultDownloadImpl";
   private static Handler mHandler = new Handler(Looper.getMainLooper());
   private boolean isInstallDownloader;
   protected WeakReference<Activity> mActivityWeakReference;
   protected WeakReference<AbsAgentWebUIController> mAgentWebUIController;
   protected Context mContext;
   protected ConcurrentHashMap<String, ResourceRequest> mDownloadTasks = new ConcurrentHashMap<>();
   protected PermissionInterceptor mPermissionListener;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected DefaultDownloadImpl(Activity var1, WebView var2, PermissionInterceptor var3) {
      this.mActivityWeakReference = null;
      this.mPermissionListener = null;
      this.mContext = var1.getApplicationContext();
      this.mActivityWeakReference = new WeakReference<>(var1);
      this.mPermissionListener = var3;
      this.mAgentWebUIController = new WeakReference<>(AgentWebUtils.getAgentWebUIControllerByWebView(var2));

      try {
         DownloadImpl.getInstance(this.mContext);
         this.isInstallDownloader = true;
      } catch (Throwable var5) {
         LogUtils.e(TAG, "implementation 'com.download.library:Downloader:x.x.x'");
         if (LogUtils.isDebug()) {
            var5.printStackTrace();
         }

         this.isInstallDownloader = false;
         return;
      }
   }

   public static DefaultDownloadImpl create(Activity var0, WebView var1, PermissionInterceptor var2) {
      return new DefaultDownloadImpl(var0, var1, var2);
   }

   protected List<String> checkNeedPermission() {
      ArrayList var1 = new ArrayList();
      Context var3 = (Context)this.mActivityWeakReference.get();
      String[] var2 = AgentWebPermissions.STORAGE;
      if (!AgentWebUtils.hasPermission(var3, var2)) {
         var1.addAll(Arrays.asList(var2));
      }

      return var1;
   }

   protected Callback createCallback(String var1) {
      return new Callback(this, var1) {
         final DefaultDownloadImpl this$0;
         final String val$url;

         {
            this.this$0 = var1;
            this.val$url = var2;
         }

         public boolean handleMessage(Message var1) {
            this.this$0.forceDownload(this.val$url);
            return true;
         }
      };
   }

   protected ResourceRequest createResourceRequest(String var1) {
      return DownloadImpl.getInstance(this.mContext).with(var1).setEnableIndicator(true).autoOpenIgnoreMD5();
   }

   protected void forceDownload(String var1) {
      this.mDownloadTasks.get(var1).setForceDownload(true);
      this.performDownload(var1);
   }

   protected AgentActionFragment.PermissionListener getPermissionListener(String var1) {
      return new AgentActionFragment.PermissionListener(this, var1) {
         final DefaultDownloadImpl this$0;
         final String val$url;

         {
            this.this$0 = var1;
            this.val$url = var2;
         }

         @Override
         public void onRequestPermissionsResult(String[] var1, int[] var2, Bundle var3) {
            if (this.this$0.checkNeedPermission().isEmpty()) {
               this.this$0.preDownload(this.val$url);
            } else {
               if (this.this$0.mAgentWebUIController.get() != null) {
                  this.this$0.mAgentWebUIController.get().onPermissionsDeny(this.this$0.checkNeedPermission().toArray(new String[0]), "Storage", "Download");
               }

               LogUtils.e(DefaultDownloadImpl.TAG, "储存权限获取失败~");
            }
         }
      };
   }

   protected boolean isForceRequest(String var1) {
      ResourceRequest var2 = this.mDownloadTasks.get(var1);
      return var2 != null ? var2.getDownloadTask().isForceDownload() : false;
   }

   public void onDownloadStart(String var1, String var2, String var3, String var4, long var5) {
      if (!this.isInstallDownloader) {
         var2 = TAG;
         StringBuilder var8 = new StringBuilder();
         var8.append("unable start download ");
         var8.append(var1);
         var8.append("; implementation 'com.download.library:Downloader:x.x.x'");
         LogUtils.e(var2, var8.toString());
      } else {
         mHandler.post(new Runnable(this, var1, var2, var3, var4, var5) {
            final DefaultDownloadImpl this$0;
            final String val$contentDisposition;
            final long val$contentLength;
            final String val$mimetype;
            final String val$url;
            final String val$userAgent;

            {
               this.this$0 = var1;
               this.val$url = var2;
               this.val$userAgent = var3;
               this.val$contentDisposition = var4;
               this.val$mimetype = var5;
               this.val$contentLength = var6;
            }

            @Override
            public void run() {
               this.this$0.onDownloadStartInternal(this.val$url, this.val$userAgent, this.val$contentDisposition, this.val$mimetype, this.val$contentLength);
            }
         });
      }
   }

   protected void onDownloadStartInternal(String var1, String var2, String var3, String var4, long var5) {
      if (this.mActivityWeakReference.get() != null && !this.mActivityWeakReference.get().isFinishing()) {
         PermissionInterceptor var7 = this.mPermissionListener;
         if (var7 != null && var7.intercept(var1, AgentWebPermissions.STORAGE, "download")) {
            return;
         }

         ResourceRequest var8 = this.createResourceRequest(var1);
         this.mDownloadTasks.put(var1, var8);
         if (VERSION.SDK_INT >= 23) {
            List var9 = this.checkNeedPermission();
            if (!var9.isEmpty()) {
               Action var10 = Action.createPermissionsAction(var9.toArray(new String[0]));
               var10.setPermissionListener(this.getPermissionListener(var1));
               AgentActionFragment.start(this.mActivityWeakReference.get(), var10);
               return;
            }
         }

         this.preDownload(var1);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void performDownload(String var1) {
      label37:
      try {
         String var3 = TAG;
         StringBuilder var2 = new StringBuilder();
         var2.append("performDownload:");
         var2.append(var1);
         var2.append(" exist:");
         var2.append(DownloadImpl.getInstance(this.mContext).exist(var1));
         LogUtils.e(var3, var2.toString());
         if (DownloadImpl.getInstance(this.mContext).exist(var1)) {
            if (this.mAgentWebUIController.get() != null) {
               this.mAgentWebUIController
                  .get()
                  .onShowMessage(this.mActivityWeakReference.get().getString(R.string.agentweb_download_task_has_been_exist), "preDownload");
            }

            return;
         }

         ResourceRequest var6 = this.mDownloadTasks.get(var1);
         var6.addHeader("Cookie", AgentWebConfig.getCookiesByUrl(var1));
         this.taskEnqueue(var6);
      } catch (Throwable var5) {
         if (LogUtils.isDebug()) {
            var5.printStackTrace();
         }
         break label37;
      }
   }

   protected void preDownload(String var1) {
      if (!this.isForceRequest(var1) && AgentWebUtils.checkNetworkType(this.mContext) > 1) {
         this.showDialog(var1);
      } else {
         this.performDownload(var1);
      }
   }

   protected void showDialog(String var1) {
      Activity var2 = this.mActivityWeakReference.get();
      if (var2 != null && !var2.isFinishing()) {
         AbsAgentWebUIController var3 = this.mAgentWebUIController.get();
         if (var3 != null) {
            var3.onForceDownloadAlert(var1, this.createCallback(var1));
         }
      }
   }

   protected void taskEnqueue(ResourceRequest var1) {
      var1.enqueue(new DownloadListenerAdapter(this) {
         final DefaultDownloadImpl this$0;

         {
            this.this$0 = var1;
         }

         public boolean onResult(Throwable var1, Uri var2, String var3, Extra var4) {
            this.this$0.mDownloadTasks.remove(var3);
            return super.onResult(var1, var2, var3, var4);
         }
      });
   }
}
