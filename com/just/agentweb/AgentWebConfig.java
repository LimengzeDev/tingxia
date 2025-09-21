package com.just.agentweb;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.io.File;

public class AgentWebConfig {
   static final String AGENTWEB_CACHE_PATCH;
   static String AGENTWEB_FILE_PATH;
   public static final String AGENTWEB_NAME = "AgentWeb";
   public static final String AGENTWEB_VERSION = "AgentWeb/5.0.0";
   public static boolean DEBUG = false;
   static final String FILE_CACHE_PATH = "agentweb-cache";
   private static volatile boolean IS_INITIALIZED;
   static final boolean IS_KITKAT_OR_BELOW_KITKAT;
   public static int MAX_FILE_LENGTH;
   private static final String TAG;
   public static final int WEBVIEW_AGENTWEB_SAFE_TYPE = 2;
   public static final int WEBVIEW_CUSTOM_TYPE = 3;
   public static final int WEBVIEW_DEFAULT_TYPE = 1;

   static {
      StringBuilder var1 = new StringBuilder();
      var1.append(File.separator);
      var1.append("agentweb-cache");
      AGENTWEB_CACHE_PATCH = var1.toString();
      boolean var0;
      if (VERSION.SDK_INT <= 19) {
         var0 = true;
      } else {
         var0 = false;
      }

      IS_KITKAT_OR_BELOW_KITKAT = var0;
      IS_INITIALIZED = false;
      TAG = "AgentWebConfig";
      MAX_FILE_LENGTH = 5242880;
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void clearDiskCache(Context var0) {
      Class<AgentWebConfig> var1 = AgentWebConfig.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         File var2 = new File(getCachePath(var0));
         AgentWebUtils.clearCacheFolder(var2, 0);
         String var10 = getExternalCachePath(var0);
         if (!TextUtils.isEmpty(var10)) {
            var2 = new File(var10);
            AgentWebUtils.clearCacheFolder(var2, 0);
         }
      } catch (Throwable var8) {
         Throwable var9 = var8;

         label41:
         try {
            if (LogUtils.isDebug()) {
               var9.printStackTrace();
            }
            break label41;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   private static void createCookiesSyncInstance(Context var0) {
      if (VERSION.SDK_INT < 21) {
         CookieSyncManager.createInstance(var0);
      }
   }

   public static void debug() {
      DEBUG = true;
      if (VERSION.SDK_INT >= 19) {
         WebView.setWebContentsDebuggingEnabled(true);
      }
   }

   public static String getCachePath(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getCacheDir().getAbsolutePath());
      var1.append(AGENTWEB_CACHE_PATCH);
      return var1.toString();
   }

   public static String getCookiesByUrl(String var0) {
      if (CookieManager.getInstance() == null) {
         var0 = null;
      } else {
         var0 = CookieManager.getInstance().getCookie(var0);
      }

      return var0;
   }

   static String getDatabasesCachePath(Context var0) {
      return var0.getApplicationContext().getDir("database", 0).getPath();
   }

   private static ValueCallback<Boolean> getDefaultIgnoreCallback() {
      return new ValueCallback<Boolean>() {
         public void onReceiveValue(Boolean var1) {
            String var3 = AgentWebConfig.TAG;
            StringBuilder var2 = new StringBuilder();
            var2.append("removeExpiredCookies:");
            var2.append(var1);
            LogUtils.i(var3, var2.toString());
         }
      };
   }

   public static String getExternalCachePath(Context var0) {
      return AgentWebUtils.getAgentWebFilePath(var0);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void initCookiesManager(Context var0) {
      Class<AgentWebConfig> var1 = AgentWebConfig.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (!IS_INITIALIZED) {
            createCookiesSyncInstance(var0);
            IS_INITIALIZED = true;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   public static void removeAllCookies() {
      removeAllCookies(null);
   }

   public static void removeAllCookies(ValueCallback<Boolean> var0) {
      ValueCallback var1 = var0;
      if (var0 == null) {
         var1 = getDefaultIgnoreCallback();
      }

      if (VERSION.SDK_INT < 21) {
         CookieManager.getInstance().removeAllCookie();
         toSyncCookies();
         var1.onReceiveValue(CookieManager.getInstance().hasCookies() ^ true);
      } else {
         CookieManager.getInstance().removeAllCookies(var1);
         toSyncCookies();
      }
   }

   public static void removeExpiredCookies() {
      CookieManager var0 = CookieManager.getInstance();
      if (var0 != null) {
         var0.removeExpiredCookie();
         toSyncCookies();
      }
   }

   public static void removeSessionCookies() {
      removeSessionCookies(null);
   }

   public static void removeSessionCookies(ValueCallback<Boolean> var0) {
      ValueCallback var1 = var0;
      if (var0 == null) {
         var1 = getDefaultIgnoreCallback();
      }

      if (CookieManager.getInstance() == null) {
         var1.onReceiveValue(new Boolean(false));
      } else if (VERSION.SDK_INT < 21) {
         CookieManager.getInstance().removeSessionCookie();
         toSyncCookies();
         var1.onReceiveValue(new Boolean(true));
      } else {
         CookieManager.getInstance().removeSessionCookies(var1);
         toSyncCookies();
      }
   }

   public static void syncCookie(String var0, String var1) {
      CookieManager var2 = CookieManager.getInstance();
      if (var2 != null) {
         var2.setCookie(var0, var1);
         toSyncCookies();
      }
   }

   private static void toSyncCookies() {
      if (VERSION.SDK_INT < 21) {
         CookieSyncManager.getInstance().sync();
      } else {
         AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() {
            @Override
            public void run() {
               CookieManager.getInstance().flush();
            }
         });
      }
   }
}
