package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.aw;
import com.umeng.analytics.pro.bl;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.idtracking.e;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.internal.d;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

public class c {
   private static final int b = 1;
   private static final int c = 2;
   private static final int d = 3;
   private static final String o = "thtstart";
   private static final String p = "gkvc";
   private static final String q = "ekvc";
   String a;
   private final int e = 1;
   private com.umeng.commonsdk.statistics.internal.c f;
   private ImprintHandler g;
   private e h = null;
   private ImprintHandler.a i = null;
   private ABTest j = null;
   private Defcon k = null;
   private long l = 0L;
   private int m = 0;
   private int n = 0;
   private Context r;

   public c(Context var1) {
      this.a = null;
      this.r = var1;
      this.i = ImprintHandler.getImprintService(var1).c();
      this.k = Defcon.getService(this.r);
      SharedPreferences var2 = PreferenceWrapper.getDefault(this.r);
      this.l = var2.getLong("thtstart", 0L);
      this.m = var2.getInt("gkvc", 0);
      this.n = var2.getInt("ekvc", 0);
      this.a = UMEnvelopeBuild.imprintProperty(this.r, "track_list", null);
      ImprintHandler var3 = ImprintHandler.getImprintService(this.r);
      this.g = var3;
      var3.a(new d(this) {
         final c a;

         {
            this.a = var1;
         }

         @Override
         public void onImprintChanged(ImprintHandler.a var1) {
            this.a.k.onImprintChanged(var1);
            c var2 = this.a;
            var2.a = UMEnvelopeBuild.imprintProperty(var2.r, "track_list", null);
         }
      });
      if (!UMConfigure.needSendZcfgEnv(this.r)) {
         this.h = com.umeng.commonsdk.statistics.idtracking.e.a(this.r);
      }

      com.umeng.commonsdk.statistics.internal.c var4 = new com.umeng.commonsdk.statistics.internal.c(this.r);
      this.f = var4;
      var4.a(StatTracer.getInstance(this.r));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int a(byte[] var1) {
      Response var2 = new Response();
      aw var3 = new aw(new bl.a());

      try {
         var3.a(var2, var1);
         if (var2.resp_code == 1) {
            this.g.b(var2.getImprint());
            this.g.d();
         }
      } catch (Throwable var5) {
         UMCrashManager.reportCrash(this.r, var5);
         return var2.resp_code == 1 ? 2 : 3;
      }

      return var2.resp_code == 1 ? 2 : 3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean a(File var1) {
      if (var1 == null) {
         return false;
      } else {
         Throwable var10000;
         label1434: {
            byte[] var7;
            try {
               var7 = UMFrUtils.toByteArray(var1.getPath());
            } catch (Throwable var313) {
               var10000 = var313;
               boolean var10001 = false;
               break label1434;
            }

            if (var7 == null) {
               return false;
            }

            String var8;
            try {
               var8 = var1.getName();
               if (TextUtils.isEmpty(var8)) {
                  return false;
               }
            } catch (Throwable var312) {
               var10000 = var312;
               boolean var322 = false;
               break label1434;
            }

            boolean var3;
            boolean var4;
            boolean var6;
            label1422: {
               try {
                  com.umeng.commonsdk.statistics.internal.a var315 = com.umeng.commonsdk.statistics.internal.a.a(this.r);
                  var315.d(var8);
                  var4 = var315.a(var8);
                  var3 = var315.b(var8);
                  var6 = var315.c(var8);
                  String var316 = com.umeng.commonsdk.stateless.d.d(var8);
                  if (!TextUtils.isEmpty(var316)) {
                     var317 = com.umeng.commonsdk.stateless.d.c(var316);
                     break label1422;
                  }
               } catch (Throwable var314) {
                  var10000 = var314;
                  boolean var323 = false;
                  break label1434;
               }

               if (var6) {
                  try {
                     var317 = UMServerURL.ZCFG_PATH;
                  } catch (Throwable var311) {
                     var10000 = var311;
                     boolean var324 = false;
                     break label1434;
                  }
               } else {
                  try {
                     var317 = UMServerURL.PATH_ANALYTICS;
                  } catch (Throwable var310) {
                     var10000 = var310;
                     boolean var325 = false;
                     break label1434;
                  }
               }
            }

            try {
               var318 = this.f.a(var7, var4, var6, var317);
            } catch (Throwable var309) {
               var10000 = var309;
               boolean var326 = false;
               break label1434;
            }

            int var2;
            if (var318 == null) {
               var2 = 1;
            } else {
               try {
                  var2 = this.a(var318);
               } catch (Throwable var308) {
                  var10000 = var308;
                  boolean var327 = false;
                  break label1434;
               }
            }

            boolean var5;
            try {
               var5 = UMConfigure.isDebugLog();
            } catch (Throwable var307) {
               var10000 = var307;
               boolean var328 = false;
               break label1434;
            }

            if (var5) {
               if (var6 && var2 == 2) {
                  try {
                     UMRTLog.i("MobclickRT", "Zero req: succeed.");
                  } catch (Throwable var306) {
                     var10000 = var306;
                     boolean var332 = false;
                     break label1434;
                  }
               } else if (var3 && var2 == 2) {
                  try {
                     MLog.d("本次启动数据: 发送成功!");
                     UMRTLog.i("MobclickRT", "Send instant data: succeed.");
                  } catch (Throwable var305) {
                     var10000 = var305;
                     boolean var331 = false;
                     break label1434;
                  }
               } else if (var4 && var2 == 2) {
                  try {
                     MLog.d("普通统计数据: 发送成功!");
                     UMRTLog.i("MobclickRT", "Send analytics data: succeed.");
                  } catch (Throwable var304) {
                     var10000 = var304;
                     boolean var330 = false;
                     break label1434;
                  }
               } else {
                  try {
                     UMRTLog.i("MobclickRT", "Inner req: succeed.");
                  } catch (Throwable var303) {
                     var10000 = var303;
                     boolean var329 = false;
                     break label1434;
                  }
               }
            }

            if (var2 != 2) {
               if (var2 == 3) {
                  try {
                     StatTracer.getInstance(this.r).saveSate();
                  } catch (Throwable var302) {
                     var10000 = var302;
                     boolean var333 = false;
                     break label1434;
                  }

                  if (var6) {
                     try {
                        FieldManager.a().a(this.r);
                        UMRTLog.e("MobclickRT", "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                        Context var319 = this.r;
                        UMWorkDispatch.sendEvent(var319, 32784, com.umeng.commonsdk.internal.b.a(var319).a(), null);
                        return true;
                     } catch (Throwable var298) {
                        var10000 = var298;
                        boolean var334 = false;
                        break label1434;
                     }
                  }
               }
            } else {
               try {
                  var320 = this.h;
               } catch (Throwable var301) {
                  var10000 = var301;
                  boolean var335 = false;
                  break label1434;
               }

               if (var320 != null) {
                  try {
                     var320.e();
                  } catch (Throwable var300) {
                     var10000 = var300;
                     boolean var336 = false;
                     break label1434;
                  }
               }

               try {
                  StatTracer.getInstance(this.r).saveSate();
               } catch (Throwable var299) {
                  var10000 = var299;
                  boolean var337 = false;
                  break label1434;
               }
            }

            if (var2 == 2) {
               return true;
            }

            return false;
         }

         Throwable var321 = var10000;
         UMCrashManager.reportCrash(this.r, var321);
         return false;
      }
   }
}
