package com.umeng.analytics.process;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.o;
import com.umeng.analytics.pro.r;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class UMProcessDBDatasSender implements UMLogDataProtocol {
   public static final int UM_PROCESS_CONSTRUCTMESSAGE = 36946;
   public static final int UM_PROCESS_EVENT_KEY = 36945;
   private static ScheduledThreadPoolExecutor executor = new ScheduledThreadPoolExecutor(1);
   private static UMProcessDBDatasSender mInstance;
   private Context mContext;
   private List<Integer> mGeneralBodyIds;
   private FileLockUtil mLockUtil = new FileLockUtil();
   private o.c mPolicySelector;

   private UMProcessDBDatasSender() {
   }

   private void constructMessage() {
      if (this.defconProcesserHandler() == 0) {
         this.mLockUtil.doFileOperateion(b.b(this.mContext, ""), new UMProcessDBDatasSender.ConstructMessageCallback(this));
      }
   }

   private int defconProcesserHandler() {
      int var1 = r.a().a(this.mContext);
      if (var1 != 0) {
         try {
            String var3 = b.a(this.mContext);
            UMProcessDBDatasSender.ReplaceCallback var2 = new UMProcessDBDatasSender.ReplaceCallback(this);
            DBFileTraversalUtil.traverseDBFiles(var3, var2, null);
         } catch (Exception var4) {
         }

         UMProcessDBHelper.getInstance(this.mContext).deleteEventDatas("_main_", null, null);
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private JSONObject generalBody() {
      JSONObject var2 = null;

      label2616: {
         try {
            if (this.mGeneralBodyIds != null) {
               break label2616;
            }
         } catch (Throwable var556) {
            boolean var10001 = false;
            return var2;
         }

         ArrayList var3;
         try {
            var3 = new ArrayList;
         } catch (Throwable var555) {
            boolean var563 = false;
            return var2;
         }

         try {
            var3./* $VF: Unable to resugar constructor */<init>();
         } catch (Throwable var554) {
            boolean var564 = false;
            return var2;
         }

         try {
            this.mGeneralBodyIds = var3;
         } catch (Throwable var553) {
            boolean var565 = false;
            return var2;
         }
      }

      try {
         var2 = UMProcessDBHelper.getInstance(this.mContext).readMainEvents(UMEnvelopeBuild.maxDataSpace(this.mContext) - 2000L, this.mGeneralBodyIds);
      } catch (Throwable var552) {
         boolean var566 = false;
         return var2;
      }

      SharedPreferences var558;
      try {
         var558 = PreferenceWrapper.getDefault(this.mContext);
      } catch (Throwable var551) {
         boolean var567 = false;
         return var2;
      }

      label2586:
      if (var558 != null) {
         try {
            var559 = var558.getString("userlevel", "");
         } catch (Throwable var549) {
            boolean var568 = false;
            return var2;
         }

         try {
            if (TextUtils.isEmpty(var559)) {
               break label2586;
            }
         } catch (Throwable var550) {
            boolean var569 = false;
            return var2;
         }

         try {
            var2.put("userlevel", var559);
         } catch (Throwable var548) {
            boolean var570 = false;
            return var2;
         }
      }

      String[] var4;
      try {
         var4 = com.umeng.analytics.c.a(this.mContext);
      } catch (Throwable var547) {
         boolean var571 = false;
         return var2;
      }

      label2569:
      if (var4 != null) {
         try {
            if (TextUtils.isEmpty(var4[0])) {
               break label2569;
            }
         } catch (Throwable var546) {
            boolean var572 = false;
            return var2;
         }

         try {
            if (TextUtils.isEmpty(var4[1])) {
               break label2569;
            }
         } catch (Throwable var545) {
            boolean var573 = false;
            return var2;
         }

         try {
            var560 = new JSONObject;
         } catch (Throwable var543) {
            boolean var574 = false;
            return var2;
         }

         try {
            var560./* $VF: Unable to resugar constructor */<init>();
         } catch (Throwable var542) {
            boolean var575 = false;
            return var2;
         }

         try {
            var560.put("provider", var4[0]);
         } catch (Throwable var541) {
            boolean var576 = false;
            return var2;
         }

         try {
            var560.put("puid", var4[1]);
         } catch (Throwable var540) {
            boolean var577 = false;
            return var2;
         }

         try {
            if (var560.length() <= 0) {
               break label2569;
            }
         } catch (Throwable var544) {
            boolean var578 = false;
            return var2;
         }

         try {
            var2.put("active_user", var560);
         } catch (Throwable var539) {
            boolean var579 = false;
            return var2;
         }
      }

      JSONObject var561 = var2;

      try {
         if (!ABTest.getService(this.mContext).isInTest()) {
            return var561;
         }
      } catch (Throwable var538) {
         boolean var580 = false;
         return var2;
      }

      try {
         var562 = new JSONObject;
      } catch (Throwable var537) {
         boolean var581 = false;
         return var2;
      }

      try {
         var562./* $VF: Unable to resugar constructor */<init>();
      } catch (Throwable var536) {
         boolean var582 = false;
         return var2;
      }

      try {
         var562.put(ABTest.getService(this.mContext).getTestName(), ABTest.getService(this.mContext).getGroupInfo());
      } catch (Throwable var535) {
         boolean var583 = false;
         return var2;
      }

      try {
         var2.put("group_info", var562);
         return var2;
      } catch (Throwable var534) {
         boolean var584 = false;
         return var2;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private JSONObject generalHeader() {
      JSONObject var5 = new JSONObject();

      Throwable var10000;
      label1309: {
         try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
               var5.put("wrapper_version", AnalyticsConfig.mWrapperVersion);
               var5.put("wrapper_type", AnalyticsConfig.mWrapperType);
            }
         } catch (Throwable var278) {
            var10000 = var278;
            boolean var10001 = false;
            break label1309;
         }

         int var1;
         try {
            var5.put("vertical_type", AnalyticsConfig.getVerticalType(this.mContext));
            var1 = AnalyticsConfig.getVerticalType(this.mContext);
         } catch (Throwable var277) {
            var10000 = var277;
            boolean var289 = false;
            break label1309;
         }

         String var3 = "9.4.2";
         if (var1 == 1) {
            label1294: {
               String var4;
               try {
                  var4 = AnalyticsConfig.getGameSdkVersion(this.mContext);
                  if (TextUtils.isEmpty(var4)) {
                     break label1294;
                  }
               } catch (Throwable var276) {
                  var10000 = var276;
                  boolean var290 = false;
                  break label1309;
               }

               var3 = var4;
            }

            try {
               var5.put("sdk_version", var3);
            } catch (Throwable var275) {
               var10000 = var275;
               boolean var291 = false;
               break label1309;
            }
         } else {
            try {
               var5.put("sdk_version", "9.4.2");
            } catch (Throwable var274) {
               var10000 = var274;
               boolean var292 = false;
               break label1309;
            }
         }

         try {
            var1 = this.mGeneralBodyIds.size();
         } catch (Throwable var273) {
            var10000 = var273;
            boolean var293 = false;
            break label1309;
         }

         String var286;
         label1281: {
            var286 = "";
            if (var1 > 0) {
               try {
                  var281 = UMProcessDBHelper.getInstance(this.mContext).readVersionInfoFromColumId(this.mGeneralBodyIds.get(0));
               } catch (Throwable var272) {
                  var10000 = var272;
                  boolean var294 = false;
                  break label1309;
               }

               if (var281 != null) {
                  try {
                     var286 = var281.optString("__av");
                     var3 = var281.optString("__vc");
                     break label1281;
                  } catch (Throwable var271) {
                     var10000 = var271;
                     boolean var295 = false;
                     break label1309;
                  }
               }
            }

            var3 = "";
         }

         boolean var2;
         try {
            var2 = TextUtils.isEmpty(var286);
         } catch (Throwable var270) {
            var10000 = var270;
            boolean var296 = false;
            break label1309;
         }

         if (var2) {
            try {
               var5.put("app_version", UMUtils.getAppVersionName(this.mContext));
            } catch (Throwable var269) {
               var10000 = var269;
               boolean var297 = false;
               break label1309;
            }
         } else {
            try {
               var5.put("app_version", var286);
            } catch (Throwable var268) {
               var10000 = var268;
               boolean var298 = false;
               break label1309;
            }
         }

         try {
            var2 = TextUtils.isEmpty(var3);
         } catch (Throwable var267) {
            var10000 = var267;
            boolean var299 = false;
            break label1309;
         }

         if (var2) {
            try {
               var5.put("version_code", UMUtils.getAppVersionCode(this.mContext));
            } catch (Throwable var266) {
               var10000 = var266;
               boolean var300 = false;
               break label1309;
            }
         } else {
            try {
               var5.put("version_code", var3);
            } catch (Throwable var265) {
               var10000 = var265;
               boolean var301 = false;
               break label1309;
            }
         }

         try {
            var3 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(this.mContext));
            if (!TextUtils.isEmpty(var3)) {
               var5.put("secret", var3);
            }
         } catch (Throwable var264) {
            var10000 = var264;
            boolean var302 = false;
            break label1309;
         }

         label1251:
         try {
            var286 = UMEnvelopeBuild.imprintProperty(this.mContext, "pr_ve", null);
            SharedPreferences var285 = PreferenceWrapper.getDefault(this.mContext);
            var5.put("$pr_ve", UMEnvelopeBuild.imprintProperty(this.mContext, "pr_ve", null));
            var5.put("$ud_da", UMEnvelopeBuild.imprintProperty(this.mContext, "ud_da", null));
            var5.put("pro_ver", "1.0.0");
            if (TextUtils.isEmpty(var286)) {
               var5.put("$pr_ve", var285.getString("vers_pre_version", "0"));
               SimpleDateFormat var6 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
               Date var288 = new Date(System.currentTimeMillis());
               var5.put("$ud_da", var285.getString("vers_date", var6.format(var288)));
            }

            return var5;
         } catch (Throwable var263) {
            var10000 = var263;
            boolean var303 = false;
            break label1251;
         }
      }

      Throwable var284 = var10000;
      var284.printStackTrace();
      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static UMProcessDBDatasSender getInstance(Context var0) {
      label99:
      if (mInstance == null) {
         Class<UMProcessDBDatasSender> var1 = UMProcessDBDatasSender.class;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (mInstance == null) {
                  UMProcessDBDatasSender var2 = new UMProcessDBDatasSender();
                  mInstance = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               break label99;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }

      UMProcessDBDatasSender var16 = mInstance;
      var16.mContext = var0;
      return var16;
   }

   @Override
   public void removeCacheData(Object var1) {
      if (var1 != null) {
         List var2 = this.mGeneralBodyIds;
         if (var2 != null && var2.size() != 0) {
            var1 = var1;
            if (var1.has("analytics")) {
               var1 = var1.optJSONObject("analytics");
               if (var1 != null && var1.length() > 0 && var1.has("ekv")) {
                  UMProcessDBHelper.getInstance(this.mContext).deleteMainProcessEventDatasByIds(this.mGeneralBodyIds);
                  this.mGeneralBodyIds.clear();
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public JSONObject setupReportData(long var1) {
      int var3 = r.a().a(this.mContext);
      JSONObject var7 = this.generalBody();
      if (var7.length() <= 0) {
         return null;
      } else {
         JSONObject var6 = this.generalHeader();
         JSONObject var4 = new JSONObject();

         JSONObject var5;
         try {
            var5 = new JSONObject();
         } catch (Throwable var95) {
            boolean var10001 = false;
            return var4;
         }

         if (var3 == 3) {
            try {
               var7 = new JSONObject();
               var5.put("analytics", var7);
            } catch (Throwable var94) {
               boolean var101 = false;
               return var4;
            }
         } else if (var7 != null) {
            try {
               if (var7.length() > 0) {
                  var5.put("analytics", var7);
               }
            } catch (Throwable var93) {
               boolean var102 = false;
               return var4;
            }
         }

         if (var6 != null) {
            try {
               if (var6.length() > 0) {
                  var4.put("header", var6);
               }
            } catch (Throwable var92) {
               boolean var103 = false;
               return var4;
            }
         }

         label610: {
            try {
               if (var5.length() <= 0) {
                  return var4;
               }

               if (!var5.has("analytics")) {
                  break label610;
               }

               var6 = var5.optJSONObject("analytics");
               var3 = var6.length();
            } catch (Throwable var96) {
               boolean var104 = false;
               return var4;
            }

            if (var3 == 1) {
               try {
                  if (var6.optJSONObject("active_user") != null) {
                     return null;
                  }
               } catch (Throwable var97) {
                  boolean var105 = false;
                  return var4;
               }

               try {
                  if (!TextUtils.isEmpty(var6.optString("userlevel"))) {
                     return null;
                  }
               } catch (Throwable var91) {
                  boolean var106 = false;
                  return var4;
               }
            }

            try {
               if (var6.length() == 2 && var6.optJSONObject("active_user") != null && !TextUtils.isEmpty(var6.optString("userlevel"))) {
                  return null;
               }
            } catch (Throwable var90) {
               boolean var107 = false;
               return var4;
            }
         }

         try {
            var4.put("content", var5);
         } catch (Throwable var89) {
            boolean var108 = false;
            return var4;
         }

         return var4;
      }
   }

   @Override
   public void workEvent(Object var1, int var2) {
      if (UMUtils.isMainProgress(this.mContext)) {
         switch (var2) {
            case 36945:
               executor.schedule(new Runnable(this) {
                  final UMProcessDBDatasSender a;

                  {
                     this.a = var1;
                  }

                  @Override
                  public void run() {
                     UMRTLog.i("MobclickRT", "--->>> call processDBToMain start.");
                     UMProcessDBHelper.getInstance(this.a.mContext).processDBToMain();
                  }
               }, 5L, TimeUnit.SECONDS);
               break;
            case 36946:
               UMRTLog.i("MobclickRT", "--->>> recv UM_PROCESS_CONSTRUCTMESSAGE msg.");
               this.constructMessage();
         }
      }
   }

   private class ConstructMessageCallback implements FileLockCallback {
      final UMProcessDBDatasSender a;

      private ConstructMessageCallback(UMProcessDBDatasSender var1) {
         this.a = var1;
      }

      @Override
      public boolean onFileLock(File var1, int var2) {
         return false;
      }

      @Override
      public boolean onFileLock(String var1) {
         UMProcessDBDatasSender var3 = this.a;
         JSONObject var2 = var3.setupReportData(UMEnvelopeBuild.maxDataSpace(var3.mContext));
         if (var2 != null && var2.length() >= 1) {
            JSONObject var4 = (JSONObject)var2.opt("header");
            var2 = (JSONObject)var2.opt("content");
            if (this.a.mContext != null && var4 != null && var2 != null) {
               JSONObject var5 = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.a.mContext, var4, var2);
               if (var5 != null) {
                  this.a.removeCacheData(var5);
               }
            }
         }

         return true;
      }

      @Override
      public boolean onFileLock(String var1, Object var2) {
         return false;
      }
   }

   private class ReplaceCallback implements FileLockCallback {
      final UMProcessDBDatasSender a;

      private ReplaceCallback(UMProcessDBDatasSender var1) {
         this.a = var1;
      }

      @Override
      public boolean onFileLock(File var1, int var2) {
         return false;
      }

      @Override
      public boolean onFileLock(String var1) {
         if (TextUtils.isEmpty(var1)) {
            return true;
         } else {
            String var2 = var1;
            if (var1.startsWith("ua_")) {
               var2 = var1.replaceFirst("ua_", "");
            }

            var1 = var2.replace(".db", "");
            UMProcessDBHelper.getInstance(this.a.mContext).deleteEventDatas(var1, null, null);
            return true;
         }
      }

      @Override
      public boolean onFileLock(String var1, Object var2) {
         return false;
      }
   }
}
