package com.tencent.bugly.crashreport;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.CrashModule;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.h5.H5JavaScriptInterface;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.ac;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.au;
import com.tencent.bugly.proguard.bc;
import com.tencent.bugly.proguard.p;
import com.tencent.bugly.proguard.s;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.y;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CrashReport {
   private static Context a;

   public static void closeBugly() {
      if (!p.a) {
         Log.w(al.b, "Can not close bugly because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.w(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else if (a != null) {
         aq var0 = aq.a();
         if (var0 != null) {
            var0.b(a);
         }

         closeCrashReport();
         s.a(a);
         ak var1 = ak.a();
         if (var1 != null) {
            var1.b();
         }
      }
   }

   public static void closeCrashReport() {
      if (!p.a) {
         Log.w(al.b, "Can not close crash report because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.w(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         at.a().c();
      }
   }

   public static void closeNativeReport() {
      if (!p.a) {
         Log.w(al.b, "Can not close native report because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         at.a().d();
      }
   }

   public static void enableBugly(boolean var0) {
      p.a = var0;
   }

   public static void enableObtainId(Context var0, boolean var1) {
      setCollectPrivacyInfo(var0, var1);
   }

   public static Set<String> getAllUserDataKeys(Context var0) {
      if (!p.a) {
         Log.w(al.b, "Can not get all keys of user data because bugly is disable.");
         return new HashSet<>();
      } else if (var0 == null) {
         Log.e(al.b, "getAllUserDataKeys args context should not be null");
         return new HashSet<>();
      } else {
         return aa.a(var0).w();
      }
   }

   public static String getAppChannel() {
      if (!p.a) {
         Log.w(al.b, "Can not get App channel because bugly is disable.");
         return "unknown";
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
         return "unknown";
      } else {
         return aa.a(a).s;
      }
   }

   public static String getAppID() {
      if (!p.a) {
         Log.w(al.b, "Can not get App ID because bugly is disable.");
         return "unknown";
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
         return "unknown";
      } else {
         return aa.a(a).e();
      }
   }

   public static String getAppVer() {
      if (!p.a) {
         Log.w(al.b, "Can not get app version because bugly is disable.");
         return "unknown";
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
         return "unknown";
      } else {
         return aa.a(a).o;
      }
   }

   public static String getBuglyVersion(Context var0) {
      if (var0 == null) {
         al.d("Please call with context.");
         return "unknown";
      } else {
         return aa.a(var0).h;
      }
   }

   public static Context getContext() {
      return a;
   }

   public static String getDeviceID(Context var0) {
      return aa.a(var0).g();
   }

   public static Proxy getHttpProxy() {
      return an.a;
   }

   public static Map<String, String> getSdkExtraData() {
      if (!p.a) {
         Log.w(al.b, "Can not get SDK extra data because bugly is disable.");
         return new HashMap<>();
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
         return null;
      } else {
         return aa.a(a).K;
      }
   }

   public static Map<String, String> getSdkExtraData(Context var0) {
      if (!p.a) {
         Log.w(al.b, "Can not get SDK extra data because bugly is disable.");
         return new HashMap<>();
      } else if (var0 == null) {
         al.d("Context should not be null.");
         return null;
      } else {
         return aa.a(var0).K;
      }
   }

   public static String getUserData(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not get user data because bugly is disable.");
         return "unknown";
      } else if (var0 == null) {
         Log.e(al.b, "getUserDataValue args context should not be null");
         return "unknown";
      } else {
         return ap.b(var1) ? null : aa.a(var0).g(var1);
      }
   }

   public static int getUserDatasSize(Context var0) {
      if (!p.a) {
         Log.w(al.b, "Can not get size of user data because bugly is disable.");
         return -1;
      } else if (var0 == null) {
         Log.e(al.b, "getUserDatasSize args context should not be null");
         return -1;
      } else {
         return aa.a(var0).v();
      }
   }

   public static String getUserId() {
      if (!p.a) {
         Log.w(al.b, "Can not get user ID because bugly is disable.");
         return "unknown";
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
         return "unknown";
      } else {
         return aa.a(a).f();
      }
   }

   public static int getUserSceneTagId(Context var0) {
      if (!p.a) {
         Log.w(al.b, "Can not get user scene tag because bugly is disable.");
         return -1;
      } else if (var0 == null) {
         Log.e(al.b, "getUserSceneTagId args context should not be null");
         return -1;
      } else {
         return aa.a(var0).z();
      }
   }

   public static void initCrashReport(Context var0) {
      if (var0 != null) {
         a = var0;
         p.a(CrashModule.getInstance());
         p.a(var0);
      }
   }

   public static void initCrashReport(Context var0, CrashReport.UserStrategy var1) {
      if (var0 != null) {
         a = var0;
         p.a(CrashModule.getInstance());
         p.a(var0, var1);
      }
   }

   public static void initCrashReport(Context var0, String var1, boolean var2) {
      initCrashReport(var0, var1, var2, null);
   }

   public static void initCrashReport(Context var0, String var1, boolean var2, CrashReport.UserStrategy var3) {
      if (var0 != null) {
         a = var0;
         p.a(CrashModule.getInstance());
         p.a(var0, var1, var2, var3);
      }
   }

   public static boolean isLastSessionCrash() {
      if (!p.a) {
         Log.w(al.b, "The info 'isLastSessionCrash' is not accurate because bugly is disable.");
         return false;
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
         return false;
      } else {
         at var0 = at.a();
         Boolean var1 = var0.A;
         if (var1 != null) {
            return var1;
         } else {
            String var5 = aa.b().d;
            List var3 = w.a().a(1);
            ArrayList var2 = new ArrayList();
            if (var3 != null && var3.size() > 0) {
               for (y var4 : var3) {
                  if (var5.equals(var4.c)) {
                     var0.A = Boolean.TRUE;
                     var2.add(var4);
                  }
               }

               if (var2.size() > 0) {
                  w.a().a(var2);
               }

               return true;
            } else {
               var0.A = Boolean.FALSE;
               return false;
            }
         }
      }
   }

   public static void postCatchedException(Throwable var0) {
      postCatchedException(var0, Thread.currentThread());
   }

   public static void postCatchedException(Throwable var0, Thread var1) {
      postCatchedException(var0, var1, false);
   }

   public static void postCatchedException(Throwable var0, Thread var1, boolean var2) {
      if (!p.a) {
         Log.w(al.b, "Can not post crash caught because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else if (var0 == null) {
         al.d("throwable is null, just return");
      } else {
         Thread var3 = var1;
         if (var1 == null) {
            var3 = Thread.currentThread();
         }

         at var4 = at.a();
         var4.w
            .a(
               new Runnable(var4, var3, var0, var2) {
                  final boolean a;
                  final Thread b;
                  final Throwable c;
                  final String d;
                  final byte[] e;
                  final boolean f;
                  final boolean g;
                  final at h;

                  {
                     this.h = var1;
                     this.a = false;
                     this.b = var2;
                     this.c = var3;
                     this.d = null;
                     this.e = null;
                     this.f = true;
                     this.g = var4;
                     super();
                  }

                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public final void run() {
                     try {
                        al.c("post a throwable %b", this.a);
                        at.a(this.h).a(this.b, this.c, false, this.d, this.e, this.f);
                        if (this.g) {
                           al.a("clear user datas");
                           aa.a(at.b(this.h)).u();
                        }
                     } catch (Throwable var3) {
                        if (!al.b(var3)) {
                           var3.printStackTrace();
                        }

                        al.e("java catch error: %s", this.c.toString());
                        return;
                     }
                  }
               }
            );
      }
   }

   public static void postException(int var0, String var1, String var2, String var3, Map<String, String> var4) {
      postException(Thread.currentThread(), var0, var1, var2, var3, var4);
   }

   public static void postException(Thread var0, int var1, String var2, String var3, String var4, Map<String, String> var5) {
      if (!p.a) {
         Log.w(al.b, "Can not post crash caught because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         au.a(var0, var1, var2, var3, var4, var5);
      }
   }

   private static void putSdkData(Context var0, String var1, String var2) {
      if (var0 != null && !ap.b(var1) && !ap.b(var2)) {
         String var3 = var1.replace("[a-zA-Z[0-9]]+", "");
         var1 = var3;
         if (var3.length() > 100) {
            Log.w(al.b, String.format("putSdkData key length over limit %d, will be cutted.", 50));
            var1 = var3.substring(0, 50);
         }

         var3 = var2;
         if (var2.length() > 500) {
            Log.w(al.b, String.format("putSdkData value length over limit %d, will be cutted!", 200));
            var3 = var2.substring(0, 200);
         }

         aa.a(var0).b(var1, var3);
         al.b(String.format("[param] putSdkData data: %s - %s", var1, var3));
      }
   }

   public static void putUserData(Context var0, String var1, String var2) {
      if (!p.a) {
         Log.w(al.b, "Can not put user data because bugly is disable.");
      } else if (var0 == null) {
         Log.w(al.b, "putUserData args context should not be null");
      } else if (var1 == null) {
         al.d("putUserData args key should not be null or empty");
      } else if (var2 == null) {
         al.d("putUserData args value should not be null");
      } else {
         String var3 = var2;
         if (var2.length() > 200) {
            al.d("user data value length over limit %d, it will be cutted!", 200);
            var3 = var2.substring(0, 200);
         }

         aa var5 = aa.a(var0);
         if (var5.w().contains(var1)) {
            NativeCrashHandler var7 = NativeCrashHandler.getInstance();
            if (var7 != null) {
               var7.putKeyValueToNative(var1, var3);
            }

            aa.a(var0).a(var1, var3);
            al.c("replace KV %s %s", var1, var3);
         } else if (var5.v() >= 50) {
            al.d("user data size is over limit %d, it will be cutted!", 50);
         } else {
            var2 = var1;
            if (var1.length() > 50) {
               al.d("user data key length over limit %d , will drop this new key %s", 50, var1);
               var2 = var1.substring(0, 50);
            }

            NativeCrashHandler var4 = NativeCrashHandler.getInstance();
            if (var4 != null) {
               var4.putKeyValueToNative(var2, var3);
            }

            aa.a(var0).a(var2, var3);
            al.b("[param] set user data: %s - %s", var2, var3);
         }
      }
   }

   public static String removeUserData(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not remove user data because bugly is disable.");
         return "unknown";
      } else if (var0 == null) {
         Log.e(al.b, "removeUserData args context should not be null");
         return "unknown";
      } else if (ap.b(var1)) {
         return null;
      } else {
         al.b("[param] remove user data: %s", var1);
         return aa.a(var0).f(var1);
      }
   }

   public static void setAllThreadStackEnable(Context var0, boolean var1, boolean var2) {
      aa var3 = aa.a(var0);
      var3.Q = var1;
      var3.R = var2;
   }

   public static void setAppChannel(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set App channel because Bugly is disable.");
      } else if (var0 == null) {
         Log.w(al.b, "setAppChannel args context should not be null");
      } else if (var1 == null) {
         Log.w(al.b, "App channel is null, will not set");
      } else {
         aa.a(var0).s = var1;
         NativeCrashHandler var2 = NativeCrashHandler.getInstance();
         if (var2 != null) {
            var2.setNativeAppChannel(var1);
         }
      }
   }

   public static void setAppPackage(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set App package because bugly is disable.");
      } else if (var0 == null) {
         Log.w(al.b, "setAppPackage args context should not be null");
      } else if (var1 == null) {
         Log.w(al.b, "App package is null, will not set");
      } else {
         aa.a(var0).c = var1;
         NativeCrashHandler var2 = NativeCrashHandler.getInstance();
         if (var2 != null) {
            var2.setNativeAppPackage(var1);
         }
      }
   }

   public static void setAppVersion(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set App version because bugly is disable.");
      } else if (var0 == null) {
         Log.w(al.b, "setAppVersion args context should not be null");
      } else if (var1 == null) {
         Log.w(al.b, "App version is null, will not set");
      } else {
         aa.a(var0).o = var1;
         NativeCrashHandler var2 = NativeCrashHandler.getInstance();
         if (var2 != null) {
            var2.setNativeAppVersion(var1);
         }
      }
   }

   public static void setBuglyDbName(String var0) {
      if (!p.a) {
         Log.w(al.b, "Can not set DB name because bugly is disable.");
      } else {
         Log.i(al.b, "Set Bugly DB name: ".concat(String.valueOf(var0)));
         x.a = var0;
      }
   }

   public static void setCollectPrivacyInfo(Context var0, boolean var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set collect privacy info enable because bugly is disable.");
      } else if (var0 == null) {
         Log.w(al.b, "setCollectPrivacyInfo args context should not be null");
      } else {
         Log.i(al.b, "setCollectPrivacyInfo: ".concat(String.valueOf(var1)));
         aa.a(var0).n = var1;
      }
   }

   public static void setContext(Context var0) {
      a = var0;
   }

   public static void setCrashFilter(String var0) {
      if (!p.a) {
         Log.w(al.b, "Can not set App package because bugly is disable.");
      } else {
         Log.i(al.b, "Set crash stack filter: ".concat(String.valueOf(var0)));
         at.q = var0;
      }
   }

   public static void setCrashRegularFilter(String var0) {
      if (!p.a) {
         Log.w(al.b, "Can not set App package because bugly is disable.");
      } else {
         Log.i(al.b, "Set crash stack filter: ".concat(String.valueOf(var0)));
         at.r = var0;
      }
   }

   public static void setDeviceId(Context var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         aa.a(var0).a(var1);
      }
   }

   public static void setDeviceModel(Context var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         aa.a(var0).b(var1);
      }
   }

   public static void setDumpFilePath(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set App version because bugly is disable.");
      } else if (var0 == null) {
         Log.w(al.b, "setTombPath args context should not be null");
      } else if (var1 == null) {
         Log.w(al.b, "tombstone path is null, will not set");
      } else {
         Log.i(al.b, "user set tombstone path: ".concat(String.valueOf(var1)));
         NativeCrashHandler.setDumpFilePath(var1);
      }
   }

   public static void setHandleNativeCrashInJava(boolean var0) {
      if (!p.a) {
         Log.w(al.b, "Can not set App package because bugly is disable.");
      } else {
         Log.i(al.b, "Should handle native crash in Java profile after handled in native profile: ".concat(String.valueOf(var0)));
         NativeCrashHandler.setShouldHandleInJava(var0);
      }
   }

   public static void setHttpProxy(String var0, int var1) {
      if (TextUtils.isEmpty(var0)) {
         an.a = null;
      } else {
         an.a = new Proxy(Type.HTTP, new InetSocketAddress(var0, var1));
      }
   }

   public static void setHttpProxy(InetAddress var0, int var1) {
      if (var0 == null) {
         an.a = null;
      } else {
         an.a = new Proxy(Type.HTTP, new InetSocketAddress(var0, var1));
      }
   }

   @Deprecated
   public static void setIsAppForeground(Context var0, boolean var1) {
      al.a("App fore and back status are no longer supported");
   }

   public static void setIsDevelopmentDevice(Context var0, boolean var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set 'isDevelopmentDevice' because bugly is disable.");
      } else if (var0 == null) {
         al.d("Context should not be null.");
      } else {
         if (var1) {
            al.c("This is a development device.");
         } else {
            al.c("This is not a development device.");
         }

         aa.a(var0).I = var1;
      }
   }

   public static boolean setJavascriptMonitor(WebView var0, boolean var1) {
      return setJavascriptMonitor(var0, var1, false);
   }

   public static boolean setJavascriptMonitor(WebView var0, boolean var1, boolean var2) {
      if (var0 == null) {
         Log.w(al.b, "WebView is null.");
         return false;
      } else {
         var0.getSettings().setSavePassword(false);
         var0.getSettings().setAllowFileAccess(false);
         return setJavascriptMonitor(new CrashReport.a(var0) {
            final WebView a;

            {
               this.a = var1;
            }

            @Override
            public final String a() {
               return this.a.getUrl();
            }

            @Override
            public final void a(H5JavaScriptInterface var1, String var2) {
               this.a.addJavascriptInterface(var1, var2);
            }

            @Override
            public final void a(String var1) {
               this.a.loadUrl(var1);
            }

            @Override
            public final void b() {
               WebSettings var1 = this.a.getSettings();
               if (!var1.getJavaScriptEnabled()) {
                  var1.setJavaScriptEnabled(true);
               }
            }

            @Override
            public final CharSequence c() {
               return this.a.getContentDescription();
            }
         }, var1, var2);
      }
   }

   public static boolean setJavascriptMonitor(CrashReport.a var0, boolean var1) {
      return setJavascriptMonitor(var0, var1, false);
   }

   public static boolean setJavascriptMonitor(CrashReport.a var0, boolean var1, boolean var2) {
      if (var0 == null) {
         Log.w(al.b, "WebViewInterface is null.");
         return false;
      } else if (!CrashModule.getInstance().hasInitialized()) {
         al.e("CrashReport has not been initialed! please to call method 'initCrashReport' first!");
         return false;
      } else {
         al.a("Set Javascript exception monitor of webview.");
         if (!p.a) {
            Log.w(al.b, "Can not set JavaScript monitor because bugly is disable.");
            return false;
         } else {
            al.c("URL of webview is %s", var0.a());
            if (!var2 && VERSION.SDK_INT < 19) {
               al.e("This interface is only available for Android 4.4 or later.");
               return false;
            } else {
               al.a("Enable the javascript needed by webview monitor.");
               var0.b();
               H5JavaScriptInterface var3 = H5JavaScriptInterface.getInstance(var0);
               if (var3 != null) {
                  al.a("Add a secure javascript interface to the webview.");
                  var0.a(var3, "exceptionUploader");
               }

               if (var1) {
                  al.a("Inject bugly.js(v%s) to the webview.", bc.b());
                  String var4 = bc.a();
                  if (var4 == null) {
                     al.e("Failed to inject Bugly.js.", bc.b());
                     return false;
                  }

                  var0.a("javascript:".concat(String.valueOf(var4)));
               }

               return true;
            }
         }
      }
   }

   public static void setSdkExtraData(Context param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/tencent/bugly/proguard/p.a Z
      // 03: ifne 11
      // 06: getstatic com/tencent/bugly/proguard/al.b Ljava/lang/String;
      // 09: ldc_w "Can not put SDK extra data because bugly is disable."
      // 0c: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 0f: pop
      // 10: return
      // 11: aload 0
      // 12: ifnull 4f
      // 15: aload 1
      // 16: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 19: ifne 4f
      // 1c: aload 2
      // 1d: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 20: ifeq 26
      // 23: goto 4f
      // 26: aload 0
      // 27: invokestatic com/tencent/bugly/proguard/aa.a (Landroid/content/Context;)Lcom/tencent/bugly/proguard/aa;
      // 2a: astore 3
      // 2b: aload 1
      // 2c: ifnull 4f
      // 2f: aload 2
      // 30: ifnonnull 36
      // 33: goto 4f
      // 36: aload 3
      // 37: getfield com/tencent/bugly/proguard/aa.T Ljava/lang/Object;
      // 3a: astore 0
      // 3b: aload 0
      // 3c: monitorenter
      // 3d: aload 3
      // 3e: getfield com/tencent/bugly/proguard/aa.K Ljava/util/HashMap;
      // 41: aload 1
      // 42: aload 2
      // 43: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 46: pop
      // 47: aload 0
      // 48: monitorexit
      // 49: return
      // 4a: astore 1
      // 4b: aload 0
      // 4c: monitorexit
      // 4d: aload 1
      // 4e: athrow
      // 4f: return
   }

   public static void setServerUrl(String var0) {
      if (!ap.b(var0) && ap.d(var0)) {
         ac.a(var0);
         StrategyBean.a = var0;
         StrategyBean.b = var0;
      } else {
         Log.i(al.b, "URL is invalid.");
      }
   }

   public static void setSessionIntervalMills(long var0) {
      if (!p.a) {
         Log.w(al.b, "Can not set 'SessionIntervalMills' because bugly is disable.");
      } else {
         s.a(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setUserId(Context var0, String var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set user ID because bugly is disable.");
      } else if (var0 == null) {
         Log.e(al.b, "Context should not be null when bugly has not been initialed!");
      } else if (TextUtils.isEmpty(var1)) {
         al.d("userId should not be null");
      } else {
         String var2 = var1;
         if (var1.length() > 100) {
            var2 = var1.substring(0, 100);
            al.d("userId %s length is over limit %d substring to %s", var1, 100, var2);
         }

         if (!var2.equals(aa.a(var0).f())) {
            aa var3 = aa.a(var0);
            Object var13 = var3.V;
            synchronized (var13){} // $VF: monitorenter 
            String var10;
            if (var2 == null) {
               var10 = "10000";
            } else {
               var10 = var2;
            }

            try {
               var3.l = String.valueOf(var10);
               // $VF: monitorexit
            } catch (Throwable var9) {
               Throwable var10000 = var9;
               boolean var10001 = false;

               while (true) {
                  Throwable var11 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var11;
                  } catch (Throwable var8) {
                     var10000 = var8;
                     var10001 = false;
                     continue;
                  }
               }
            }

            al.b("[user] set userId : %s", var2);
            NativeCrashHandler var12 = NativeCrashHandler.getInstance();
            if (var12 != null) {
               var12.setNativeUserId(var2);
            }

            if (CrashModule.getInstance().hasInitialized()) {
               s.a();
            }
         }
      }
   }

   public static void setUserId(String var0) {
      if (!p.a) {
         Log.w(al.b, "Can not set user ID because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         setUserId(a, var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setUserSceneTag(Context var0, int var1) {
      if (!p.a) {
         Log.w(al.b, "Can not set tag caught because bugly is disable.");
      } else if (var0 == null) {
         Log.e(al.b, "setTag args context should not be null");
      } else {
         if (var1 <= 0) {
            al.d("setTag args tagId should > 0");
         }

         aa var3 = aa.a(var0);
         Object var24 = var3.U;
         synchronized (var24){} // $VF: monitorenter 

         label173: {
            Throwable var10000;
            label174: {
               int var2;
               try {
                  var2 = var3.w;
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label174;
               }

               if (var2 != var1) {
                  try {
                     var3.w = var1;
                     al.a("user scene tag %d changed to tag %d", var2, var3.w);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var26 = false;
                     break label174;
                  }
               }

               label156:
               try {
                  // $VF: monitorexit
                  break label173;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var27 = false;
                  break label156;
               }
            }

            while (true) {
               Throwable var25 = var10000;

               try {
                  // $VF: monitorexit
                  throw var25;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var28 = false;
                  continue;
               }
            }
         }

         al.b("[param] set user scene tag: %d", var1);
      }
   }

   public static void startCrashReport() {
      if (!p.a) {
         Log.w(al.b, "Can not start crash report because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.w(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         at.a().b();
      }
   }

   public static void testANRCrash() {
      if (!p.a) {
         Log.w(al.b, "Can not test ANR crash because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         al.a("start to create a anr crash for test!");
         at.a().h();
      }
   }

   public static void testJavaCrash() {
      if (!p.a) {
         Log.w(al.b, "Can not test Java crash because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         aa var1 = aa.b();
         if (var1 != null) {
            int var0 = var1.x;
            if (var0 != 24096) {
               var1.x = 24096;
               al.a("server scene tag %d changed to tag %d", var0, var1.x);
            }
         }

         throw new RuntimeException("This Crash create for Test! You can go to Bugly see more detail!");
      }
   }

   public static void testNativeCrash() {
      testNativeCrash(true, true, false);
   }

   public static void testNativeCrash(boolean var0, boolean var1, boolean var2) {
      if (!p.a) {
         Log.w(al.b, "Can not test native crash because bugly is disable.");
      } else if (!CrashModule.getInstance().hasInitialized()) {
         Log.e(al.b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
      } else {
         al.a("start to create a native crash for test!");
         at.a().a(var0, var1, var2);
      }
   }

   public static void uploadUserInfo() {
      if (!p.a) {
         Log.w(al.b, "Can not upload user info because bugly is disable.");
      } else if (s.b == null) {
         Log.w(al.b, "Can not upload user info because bugly is not init.");
      } else {
         s.b.b();
      }
   }

   public static class CrashHandleCallback extends BuglyStrategy.a {
   }

   public static class UserStrategy extends BuglyStrategy {
      CrashReport.CrashHandleCallback c;

      public UserStrategy(Context var1) {
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public int getCallBackType() {
         synchronized (this){} // $VF: monitorenter 

         int var1;
         try {
            var1 = this.a;
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public boolean getCloseErrorCallback() {
         synchronized (this){} // $VF: monitorenter 

         boolean var1;
         try {
            var1 = this.b;
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public CrashReport.CrashHandleCallback getCrashHandleCallback() {
         synchronized (this){} // $VF: monitorenter 

         CrashReport.CrashHandleCallback var1;
         try {
            var1 = this.c;
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void setCallBackType(int var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.a = var1;
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void setCloseErrorCallback(boolean var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.b = var1;
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void setCrashHandleCallback(CrashReport.CrashHandleCallback var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.c = var1;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   public interface a {
      String a();

      void a(H5JavaScriptInterface var1, String var2);

      void a(String var1);

      void b();

      CharSequence c();
   }
}
