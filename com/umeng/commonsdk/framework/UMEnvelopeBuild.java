package com.umeng.commonsdk.framework;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.am;
import com.umeng.analytics.pro.i;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.b;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

public class UMEnvelopeBuild {
   public static boolean transmissionSendFlag;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static JSONObject add2CacheTable(Context var0, JSONObject var1, JSONObject var2, String var3, String var4, String var5) {
      if (var1 != null && var2 != null) {
         i var8 = i.a(var0);
         long var6 = System.currentTimeMillis();
         UUID var9 = UUID.randomUUID();
         ContentValues var10 = new ContentValues();
         var10.put("_tp", var4);
         var10.put("_hd", var8.c(var1.toString()));
         var10.put("_bd", var8.c(var2.toString()));
         var10.put("_ts", String.valueOf(var6));
         var10.put("_uuid", var9.toString());
         var10.put("_re1", var3);
         var10.put("_re2", var5);
         am.a(var0).a("stf", var10);
         if ("i".equalsIgnoreCase(var4)) {
            UMRTLog.e("MobclickRT", "--->>> [有状态]inner业务，返回空 JSONObject。");
         } else if ("s".equalsIgnoreCase(var4)) {
            UMRTLog.e("MobclickRT", "--->>> [有状态]分享业务 返回body。");
            JSONObject var14 = new JSONObject();

            try {
               var1 = new JSONObject();
               var14.put("header", var1);
               var14.put("share", var2.getJSONObject("share"));
               return var14;
            } catch (JSONException var13) {
            }
         } else if (!"p".equalsIgnoreCase(var4)) {
            if ("st".equalsIgnoreCase(var4)) {
               UMRTLog.e("MobclickRT", "--->>> [有状态]统计业务 半开报文，返回body。");
               var1 = new JSONObject();

               try {
                  JSONObject var15 = new JSONObject();
                  var1.put("header", var15);
                  var1.put("analytics", var2.getJSONObject("analytics"));
                  return var1;
               } catch (JSONException var11) {
                  boolean var10001 = false;
               }
            } else {
               UMRTLog.e("MobclickRT", "--->>> [有状态]统计业务 闭合报文，返回body。");
               var1 = new JSONObject();

               try {
                  JSONObject var16 = new JSONObject();
                  var1.put("header", var16);
                  var1.put("analytics", var2.getJSONObject("analytics"));
                  return var1;
               } catch (JSONException var12) {
                  boolean var20 = false;
               }
            }

            return var2;
         }

         return new JSONObject();
      } else {
         UMRTLog.e("MobclickRT", "--->>> [有状态]构建信封传入 header 或 body 字段为空，直接返回");
         return null;
      }
   }

   public static JSONObject buildEnvelopeWithExtHeader(Context var0, JSONObject var1, JSONObject var2) {
      String var3;
      if (var1.has("st")) {
         var3 = "t";
      } else if (var2.has("inner")) {
         var3 = "i";
      } else {
         var3 = "a";
      }

      return buildEnvelopeWithExtHeader(var0, var1, var2, UMServerURL.PATH_ANALYTICS, var3, "9.4.2");
   }

   public static JSONObject buildEnvelopeWithExtHeader(Context var0, JSONObject var1, JSONObject var2, String var3, String var4, String var5) {
      UMRTLog.e("MobclickRT", "--->>> [有状态]业务发起构建普通有状态信封请求。");
      boolean var6 = TextUtils.isEmpty(var3);
      Object var7 = null;
      Object var8 = null;
      if (var6) {
         try {
            var14 = new JSONObject();
         } catch (JSONException var11) {
            return (JSONObject)var8;
         }

         try {
            var14.put("exception", 121);
         } catch (JSONException var9) {
         }

         return var14;
      } else if (!UMUtils.isMainProgress(var0)) {
         try {
            var13 = new JSONObject();
         } catch (JSONException var12) {
            return (JSONObject)var7;
         }

         try {
            var13.put("exception", 120);
         } catch (JSONException var10) {
         }

         return var13;
      } else if (UMConfigure.needSendZcfgEnv(var0)) {
         UMRTLog.e("MobclickRT", "--->>> [有状态]零号报文应答数据 未获取到，写入二级缓存");
         return add2CacheTable(var0, var1, var2, var3, var4, var5);
      } else {
         UMRTLog.e("MobclickRT", "--->>> [有状态]零号报文应答数据 已获取到，判断二级缓存是否为空");
         if (am.a(var0).c()) {
            UMRTLog.e("MobclickRT", "--->>> [有状态]二级缓存为空，直接打信封");
            return new b().a(var0.getApplicationContext(), var1, var2, var3, var4, var5);
         } else {
            UMRTLog.e("MobclickRT", "--->>> [有状态]二级缓存不为空，写入二级缓存");
            var1 = add2CacheTable(var0, var1, var2, var3, var4, var5);
            if (!UMWorkDispatch.eventHasExist(32785)) {
               UMWorkDispatch.sendEvent(var0, 32785, com.umeng.commonsdk.internal.b.a(var0).a(), null);
            }

            return var1;
         }
      }
   }

   public static JSONObject buildZeroEnvelopeWithExtHeader(Context var0, JSONObject var1, JSONObject var2, String var3) {
      if (!UMUtils.isMainProgress(var0)) {
         var1 = null;

         try {
            var6 = new JSONObject();
         } catch (JSONException var5) {
            return var1;
         }

         try {
            var6.put("exception", 120);
         } catch (JSONException var4) {
         }

         return var6;
      } else {
         return new b().a(var0.getApplicationContext(), var1, var2, var3);
      }
   }

   public static long getLastInstantBuildTime(Context var0) {
      return var0 == null ? 0L : UMFrUtils.getLastInstantBuildTime(var0.getApplicationContext());
   }

   public static long getLastSuccessfulBuildTime(Context var0) {
      return var0 == null ? 0L : UMFrUtils.getLastSuccessfulBuildTime(var0.getApplicationContext());
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean getTransmissionSendFlag() {
      Class<UMEnvelopeBuild> var1 = UMEnvelopeBuild.class;
      synchronized (var1){} // $VF: monitorenter 

      boolean var0;
      try {
         var0 = transmissionSendFlag;
      } finally {
         // $VF: monitorexit
      }

      return var0;
   }

   public static String imprintProperty(Context var0, String var1, String var2) {
      return var0 == null ? var2 : ImprintHandler.getImprintService(var0.getApplicationContext()).c().a(var1, var2);
   }

   public static boolean isOnline(Context var0) {
      boolean var2 = UMConfigure.needSendZcfgEnv(var0);
      boolean var1 = true;
      if (!UMFrUtils.isOnline(var0) || !(var2 ^ true)) {
         var1 = false;
      }

      return var1;
   }

   public static boolean isReadyBuild(Context var0, UMLogDataProtocol.UMBusinessType var1) {
      return isRet(var0, var1, false);
   }

   public static boolean isReadyBuildNew(Context var0, UMLogDataProtocol.UMBusinessType var1) {
      return !getTransmissionSendFlag() ? false : isRet(var0, var1, false);
   }

   public static boolean isReadyBuildStateless() {
      return getTransmissionSendFlag();
   }

   private static boolean isRet(Context var0, UMLogDataProtocol.UMBusinessType var1, boolean var2) {
      boolean var4 = var2;
      if (var0 != null) {
         int var3;
         boolean var5;
         Context var6 = var0.getApplicationContext();
         var5 = UMFrUtils.isOnline(var6);
         var3 = UMFrUtils.envelopeFileNumber(var6);
         label23:
         if (var5) {
            label31: {
               if (var1 == UMLogDataProtocol.UMBusinessType.U_INTERNAL) {
                  if (!UMFrUtils.hasEnvelopeFile(var6, var1)) {
                     break label31;
                  }
               } else if (a.a()) {
                  UMWorkDispatch.sendDelayProcessMsg((long)a.b());
               } else if (!UMFrUtils.hasEnvelopeFile(var6, var1) && !UMConfigure.needSendZcfgEnv(var0)) {
                  break label31;
               }

               var2 = false;
               break label23;
            }

            var2 = true;
         }

         var4 = var2;
         if (var5) {
            var4 = var2;
            if (var3 > 0) {
               a.d();
               var4 = var2;
            }
         }
      }

      return var4;
   }

   public static long maxDataSpace(Context var0) {
      return var0 == null ? 0L : b.a(var0.getApplicationContext());
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setTransmissionSendFlag(boolean var0) {
      Class<UMEnvelopeBuild> var1 = UMEnvelopeBuild.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         transmissionSendFlag = var0;
      } finally {
         // $VF: monitorexit
      }
   }
}
