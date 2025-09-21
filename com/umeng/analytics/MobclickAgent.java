package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.j;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONObject;

public class MobclickAgent {
   public static void clearPreProperties(Context var0) {
      getAgent().g(var0);
   }

   public static void disable() {
      AnalyticsConfig.enable = false;
   }

   private static void disableExceptionCatch() {
      b.a().a(false);
      AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
   }

   public static void enableEncrypt(boolean var0) {
   }

   public static b getAgent() {
      return b.a();
   }

   public static JSONObject getPreProperties(Context var0) {
      return getAgent().h(var0);
   }

   private static void init(Context var0) {
      b.a().a(var0);
   }

   public static void onEvent(Context var0, String var1) {
      b.a().a(var0, var1, null, -1L, 1);
   }

   public static void onEvent(Context var0, String var1, String var2) {
      if (TextUtils.isEmpty(var2)) {
         UMLog.aq(j.k, 0, "\\|");
      } else {
         b.a().a(var0, var1, var2, -1L, 1);
      }
   }

   public static void onEvent(Context var0, String var1, Map<String, String> var2) {
      if (var2 == null) {
         UMLog.aq(j.a, 0, "\\|");
      } else {
         b.a().a(var0, var1, new HashMap<>(var2), -1L);
      }
   }

   public static void onEventObject(Context var0, String var1, Map<String, Object> var2) {
      if (var2 == null) {
         UMLog.aq(j.a, 0, "\\|");
      } else {
         b.a().a(var0, var1, var2, -1L);
      }
   }

   public static void onEventValue(Context var0, String var1, Map<String, String> var2, int var3) {
      HashMap var4;
      if (var2 == null) {
         var4 = new HashMap();
      } else {
         var4 = new HashMap(var2);
      }

      var4.put("__ct__", var3);
      b.a().a(var0, var1, var4, -1L);
   }

   private static void onGKVEvent(Context var0, String var1, HashMap<String, Object> var2) {
      b.a().a(var0, var1, var2);
   }

   public static void onKillProcess(Context var0) {
      b.a().d(var0);
   }

   public static void onPageEnd(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         b.a().b(var0);
      } else {
         UMLog.aq(j.D, 0, "\\|");
      }
   }

   public static void onPageStart(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         b.a().a(var0);
      } else {
         UMLog.aq(j.C, 0, "\\|");
      }
   }

   public static void onPause(Context var0) {
      b.a().c(var0);
   }

   public static void onProfileSignIn(String var0) {
      onProfileSignIn("_adhoc", var0);
   }

   public static void onProfileSignIn(String var0, String var1) {
      if (TextUtils.isEmpty(var1)) {
         UMLog.aq(j.t, 0, "\\|");
      } else if (var1.length() > 64) {
         UMLog.aq(j.u, 0, "\\|");
      } else {
         if (TextUtils.isEmpty(var0)) {
            b.a().a("_adhoc", var1);
         } else {
            if (var0.length() > 32) {
               UMLog.aq(j.v, 0, "\\|");
               return;
            }

            b.a().a(var0, var1);
         }
      }
   }

   public static void onProfileSignOff() {
      b.a().j();
   }

   public static void onResume(Context var0) {
      if (var0 == null) {
         UMLog.aq(j.n, 0, "\\|");
      } else {
         b.a().b(var0);
      }
   }

   public static void registerPreProperties(Context var0, JSONObject var1) {
      getAgent().a(var0, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void reportError(Context var0, String var1) {
      Class var2;
      try {
         var2 = Class.forName("com.umeng.umcrash.UMCrash");
      } catch (Throwable var14) {
         boolean var10001 = false;
         return;
      }

      if (var2 != null) {
         try {
            var15 = var2.getDeclaredMethod("generateCustomLog", String.class, String.class);
         } catch (Throwable var13) {
            boolean var16 = false;
            return;
         }

         if (var15 != null) {
            try {
               var15.setAccessible(true);
               var15.invoke(var2, var1, "DEFAULT");
            } catch (Throwable var12) {
               boolean var17 = false;
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void reportError(Context var0, Throwable var1) {
      try {
         var15 = Class.forName("com.umeng.umcrash.UMCrash");
      } catch (Throwable var14) {
         boolean var10001 = false;
         return;
      }

      if (var15 != null) {
         Method var2;
         try {
            var2 = var15.getDeclaredMethod("generateCustomLog", Throwable.class, String.class);
         } catch (Throwable var13) {
            boolean var16 = false;
            return;
         }

         if (var2 != null) {
            try {
               var2.setAccessible(true);
               var2.invoke(var15, var1, "DEFAULT");
            } catch (Throwable var12) {
               boolean var17 = false;
               return;
            }
         }
      }
   }

   public static void setCatchUncaughtExceptions(boolean var0) {
      b.a().a(var0);
   }

   public static void setCheckDevice(boolean var0) {
   }

   public static void setDebugMode(boolean var0) {
   }

   public static void setFirstLaunchEvent(Context var0, List<String> var1) {
      getAgent().a(var0, var1);
   }

   private static void setGameScenarioType(Context var0) {
      b.a().a(var0, MobclickAgent.EScenarioType.E_UM_GAME);
   }

   public static void setLatencyWindow(long var0) {
   }

   public static void setLocation(double var0, double var2) {
      b.a().a(var0, var2);
   }

   public static void setOpenGLContext(GL10 var0) {
      b.a().a(var0);
   }

   public static void setPageCollectionMode(MobclickAgent.PageMode var0) {
      UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION = var0;
   }

   public static void setScenarioType(Context var0, MobclickAgent.EScenarioType var1) {
   }

   public static void setSecret(Context var0, String var1) {
      b.a().c(var0, var1);
   }

   public static void setSessionContinueMillis(long var0) {
      if (var0 <= 30000L) {
         var0 = 30000L;
      }

      b.a().a(var0);
   }

   private static void setSysListener(ISysListener var0) {
      b.a().a(var0);
   }

   public static void unregisterPreProperty(Context var0, String var1) {
      getAgent().f(var0, var1);
   }

   public static enum EScenarioType {
      E_UM_GAME,
      E_UM_NORMAL;

      private static final MobclickAgent.EScenarioType[] b;
      private int a;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MobclickAgent.EScenarioType var1 = new MobclickAgent.EScenarioType(0);
         E_UM_NORMAL = var1;
         MobclickAgent.EScenarioType var0 = new MobclickAgent.EScenarioType(1);
         E_UM_GAME = var0;
         b = new MobclickAgent.EScenarioType[]{var1, var0};
      }

      private EScenarioType(int var3) {
         this.a = var3;
      }

      public int toValue() {
         return this.a;
      }
   }

   public static enum PageMode {
      AUTO,
      LEGACY_AUTO,
      LEGACY_MANUAL,
      MANUAL;

      private static final MobclickAgent.PageMode[] a;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MobclickAgent.PageMode var0 = new MobclickAgent.PageMode();
         AUTO = var0;
         MobclickAgent.PageMode var3 = new MobclickAgent.PageMode();
         MANUAL = var3;
         MobclickAgent.PageMode var1 = new MobclickAgent.PageMode();
         LEGACY_AUTO = var1;
         MobclickAgent.PageMode var2 = new MobclickAgent.PageMode();
         LEGACY_MANUAL = var2;
         a = new MobclickAgent.PageMode[]{var0, var3, var1, var2};
      }
   }
}
