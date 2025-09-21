package com.umeng.commonsdk.internal;

import android.app.ActivityManager.MemoryInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.i;
import com.umeng.commonsdk.internal.utils.j;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class d {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static JSONObject a() {
      JSONObject var2 = new JSONObject();

      try {
         var2.put("a_pr", Build.PRODUCT);
         var2.put("a_bl", Build.BOOTLOADER);
         if (VERSION.SDK_INT >= 14) {
            var2.put("a_rv", Build.getRadioVersion());
         }
      } catch (Exception var16) {
         boolean var10001 = false;
         return var2;
      }

      int var0;
      try {
         var2.put("a_fp", Build.FINGERPRINT);
         var2.put("a_hw", Build.HARDWARE);
         var2.put("a_host", Build.HOST);
         var0 = VERSION.SDK_INT;
      } catch (Exception var15) {
         boolean var22 = false;
         return var2;
      }

      byte var1 = 0;
      if (var0 >= 21) {
         JSONArray var3;
         try {
            var3 = new JSONArray();
         } catch (Exception var13) {
            boolean var23 = false;
            return var2;
         }

         var0 = 0;

         while (true) {
            try {
               if (var0 >= Build.SUPPORTED_32_BIT_ABIS.length) {
                  break;
               }

               var3.put(Build.SUPPORTED_32_BIT_ABIS[var0]);
            } catch (Exception var14) {
               boolean var24 = false;
               return var2;
            }

            var0++;
         }

         try {
            if (var3.length() > 0) {
               var2.put("a_s32", var3);
            }
         } catch (Exception var12) {
            boolean var25 = false;
            return var2;
         }
      }

      label137: {
         JSONArray var20;
         try {
            if (VERSION.SDK_INT < 21) {
               break label137;
            }

            var20 = new JSONArray();
         } catch (Exception var11) {
            boolean var26 = false;
            return var2;
         }

         var0 = 0;

         while (true) {
            try {
               if (var0 >= Build.SUPPORTED_64_BIT_ABIS.length) {
                  break;
               }

               var20.put(Build.SUPPORTED_64_BIT_ABIS[var0]);
            } catch (Exception var10) {
               boolean var27 = false;
               return var2;
            }

            var0++;
         }

         try {
            if (var20.length() > 0) {
               var2.put("a_s64", var20);
            }
         } catch (Exception var9) {
            boolean var28 = false;
            return var2;
         }
      }

      label138: {
         JSONArray var21;
         try {
            if (VERSION.SDK_INT < 21) {
               break label138;
            }

            var21 = new JSONArray();
         } catch (Exception var8) {
            boolean var29 = false;
            return var2;
         }

         var0 = var1;

         while (true) {
            try {
               if (var0 >= Build.SUPPORTED_ABIS.length) {
                  break;
               }

               var21.put(Build.SUPPORTED_ABIS[var0]);
            } catch (Exception var7) {
               boolean var30 = false;
               return var2;
            }

            var0++;
         }

         try {
            if (var21.length() > 0) {
               var2.put("a_sa", var21);
            }
         } catch (Exception var6) {
            boolean var31 = false;
            return var2;
         }
      }

      try {
         var2.put("a_ta", Build.TAGS);
         var2.put("a_uk", "unknown");
         var2.put("a_user", Build.USER);
         var2.put("a_cpu1", Build.CPU_ABI);
         var2.put("a_cpu2", Build.CPU_ABI2);
         var2.put("a_ra", Build.RADIO);
         if (VERSION.SDK_INT >= 23) {
            var2.put("a_bos", VERSION.BASE_OS);
            var2.put("a_pre", VERSION.PREVIEW_SDK_INT);
            var2.put("a_sp", VERSION.SECURITY_PATCH);
         }
      } catch (Exception var5) {
         boolean var32 = false;
         return var2;
      }

      try {
         var2.put("a_cn", VERSION.CODENAME);
         var2.put("a_intl", VERSION.INCREMENTAL);
      } catch (Exception var4) {
         boolean var33 = false;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void a(Context var0) {
      Exception var10000;
      label27: {
         JSONObject var4;
         try {
            ULog.i("walle", "[internal] workEvent send envelope");
            var4 = new JSONObject();
            var4.put("i_sdk_v", "1.2.0");
            var4 = UMEnvelopeBuild.buildEnvelopeWithExtHeader(var0, var4, d(var0), UMServerURL.PATH_ANALYTICS, "i", "1.2.0");
         } catch (Exception var3) {
            var10000 = var3;
            boolean var10001 = false;
            break label27;
         }

         if (var4 == null) {
            return;
         }

         try {
            if (!var4.has("exception")) {
               ULog.i("walle", "[internal] workEvent send envelope back, result is ok");
            }

            return;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var6 = false;
         }
      }

      Exception var5 = var10000;
      UMCrashManager.reportCrash(var0, var5);
   }

   private static void a(Context var0, JSONObject var1) {
      if (var0 != null) {
         PackageManager var2 = var0.getApplicationContext().getPackageManager();
         if (var2 != null) {
            JSONObject var3 = var1;
            if (var1 == null) {
               var3 = new JSONObject();
            }

            a(var3, "gp", var2.hasSystemFeature("android.hardware.location.gps"));
            a(var3, "to", var2.hasSystemFeature("android.hardware.touchscreen"));
            a(var3, "mo", var2.hasSystemFeature("android.hardware.telephony"));
            a(var3, "ca", var2.hasSystemFeature("android.hardware.camera"));
            a(var3, "fl", var2.hasSystemFeature("android.hardware.camera.flash"));
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void a(JSONObject var0, String var1, boolean var2) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         if (var2) {
            try {
               var0.put(var1, 1);
            } catch (Exception var3) {
               boolean var10001 = false;
            }
         } else {
            try {
               var0.put(var1, 0);
            } catch (Exception var4) {
               boolean var5 = false;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static JSONObject b() {
      Object var1 = null;

      com.umeng.commonsdk.internal.utils.c.a var2;
      try {
         var2 = com.umeng.commonsdk.internal.utils.c.a();
      } catch (Exception var5) {
         boolean var10001 = false;
         return (JSONObject)var1;
      }

      if (var2 == null) {
         return (JSONObject)var1;
      } else {
         JSONObject var0;
         try {
            var0 = new JSONObject();
         } catch (Exception var4) {
            boolean var6 = false;
            return (JSONObject)var1;
         }

         try {
            var0.put("pro", var2.a);
            var0.put("pla", var2.b);
            var0.put("cpus", var2.c);
            var0.put("fea", var2.d);
            var0.put("imp", var2.e);
            var0.put("arc", var2.f);
            var0.put("var", var2.g);
            var0.put("par", var2.h);
            var0.put("rev", var2.i);
            var0.put("har", var2.j);
            var0.put("rev", var2.k);
            var0.put("ser", var2.l);
            var0.put("cur_cpu", com.umeng.commonsdk.internal.utils.c.d());
            var0.put("max_cpu", com.umeng.commonsdk.internal.utils.c.b());
            var0.put("min_cpu", com.umeng.commonsdk.internal.utils.c.c());
            var0.put("ts", System.currentTimeMillis());
         } catch (Exception var3) {
         }

         return var0;
      }
   }

   public static void b(Context var0) {
      ULog.i("walle", "[internal] begin by stateful--->>>");
      if (var0 != null) {
         j(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void b(Context var0, JSONObject var1) {
      if (var0 != null) {
         String var8 = j.a(var0);
         if (!TextUtils.isEmpty(var8)) {
            JSONObject var2;
            try {
               var2 = new JSONObject(var8);
            } catch (Exception var7) {
               boolean var10001 = false;
               return;
            }

            JSONObject var9 = var1;
            if (var1 == null) {
               try {
                  var9 = new JSONObject();
               } catch (Exception var6) {
                  boolean var10 = false;
                  return;
               }
            }

            try {
               if (var2.has("_gdf_r")) {
                  var9.put("_gdf_r", var2.opt("_gdf_r"));
               }
            } catch (Exception var5) {
               boolean var11 = false;
               return;
            }

            try {
               if (var2.has("_thm_z")) {
                  var9.put("_thm_z", var2.opt("_thm_z"));
               }
            } catch (Exception var4) {
               boolean var12 = false;
               return;
            }

            try {
               if (var2.has("_dsk_s")) {
                  var9.put("_dsk_s", var2.opt("_dsk_s"));
               }
            } catch (Exception var3) {
               boolean var13 = false;
            }
         }
      }
   }

   public static void c(Context var0) {
      ULog.i("walle", "[internal] begin by stateful--->>>");
      if (var0 != null) {
         if (!UMEnvelopeBuild.getTransmissionSendFlag()) {
            return;
         }

         j(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static JSONObject d(Context var0) {
      JSONObject var1 = new JSONObject();
      JSONObject var2 = new JSONObject();
      if (var0 != null) {
         var0 = var0.getApplicationContext();

         label217: {
            Exception var10000;
            label223: {
               JSONArray var3;
               try {
                  if (!FieldManager.allow("inner_rs")) {
                     break label217;
                  }

                  var3 = k(var0);
               } catch (Exception var24) {
                  var10000 = var24;
                  boolean var10001 = false;
                  break label223;
               }

               if (var3 == null) {
                  break label217;
               }

               try {
                  if (var3.length() > 0) {
                     var2.put("rs", var3);
                  }
                  break label217;
               } catch (Exception var23) {
                  var10000 = var23;
                  boolean var49 = false;
               }
            }

            Exception var26 = var10000;
            UMCrashManager.reportCrash(var0, var26);
         }

         label205: {
            Exception var42;
            label224: {
               JSONArray var27;
               try {
                  var27 = l(var0);
               } catch (Exception var22) {
                  var42 = var22;
                  boolean var50 = false;
                  break label224;
               }

               if (var27 == null) {
                  break label205;
               }

               try {
                  if (var27.length() > 0) {
                     var2.put("by", var27);
                  }
                  break label205;
               } catch (Exception var21) {
                  var42 = var21;
                  boolean var51 = false;
               }
            }

            Exception var28 = var42;
            UMCrashManager.reportCrash(var0, var28);
         }

         try {
            a(var0, var2);
         } catch (Exception var6) {
            UMCrashManager.reportCrash(var0, var6);
         }

         try {
            b(var0, var2);
         } catch (Exception var5) {
            UMCrashManager.reportCrash(var0, var5);
         }

         label194: {
            Exception var43;
            label225: {
               JSONObject var29;
               try {
                  var29 = a();
               } catch (Exception var20) {
                  var43 = var20;
                  boolean var52 = false;
                  break label225;
               }

               if (var29 == null) {
                  break label194;
               }

               try {
                  if (var29.length() > 0) {
                     var2.put("build", var29);
                  }
                  break label194;
               } catch (Exception var19) {
                  var43 = var19;
                  boolean var53 = false;
               }
            }

            Exception var30 = var43;
            UMCrashManager.reportCrash(var0, var30);
         }

         label184: {
            Exception var44;
            label226: {
               JSONObject var31;
               try {
                  var31 = e(var0);
               } catch (Exception var18) {
                  var44 = var18;
                  boolean var54 = false;
                  break label226;
               }

               if (var31 == null) {
                  break label184;
               }

               try {
                  if (var31.length() > 0) {
                     var2.put("scr", var31);
                  }
                  break label184;
               } catch (Exception var17) {
                  var44 = var17;
                  boolean var55 = false;
               }
            }

            Exception var32 = var44;
            UMCrashManager.reportCrash(var0, var32);
         }

         label174: {
            Exception var45;
            label227: {
               JSONObject var33;
               try {
                  var33 = f(var0);
               } catch (Exception var16) {
                  var45 = var16;
                  boolean var56 = false;
                  break label227;
               }

               if (var33 == null) {
                  break label174;
               }

               try {
                  if (var33.length() > 0) {
                     var2.put("sinfo", var33);
                  }
                  break label174;
               } catch (Exception var15) {
                  var45 = var15;
                  boolean var57 = false;
               }
            }

            Exception var34 = var45;
            UMCrashManager.reportCrash(var0, var34);
         }

         label164: {
            Exception var46;
            label228: {
               JSONArray var35;
               try {
                  var35 = g(var0);
               } catch (Exception var14) {
                  var46 = var14;
                  boolean var58 = false;
                  break label228;
               }

               if (var35 == null) {
                  break label164;
               }

               try {
                  if (var35.length() > 0) {
                     var2.put("input", var35);
                  }
                  break label164;
               } catch (Exception var13) {
                  var46 = var13;
                  boolean var59 = false;
               }
            }

            Exception var36 = var46;
            UMCrashManager.reportCrash(var0, var36);
         }

         label154: {
            Exception var47;
            label229: {
               JSONArray var37;
               try {
                  if (!FieldManager.allow("inner_appls")) {
                     break label154;
                  }

                  var37 = h(var0);
               } catch (Exception var12) {
                  var47 = var12;
                  boolean var60 = false;
                  break label229;
               }

               if (var37 == null) {
                  break label154;
               }

               try {
                  if (var37.length() > 0) {
                     var2.put("appls", var37);
                  }
                  break label154;
               } catch (Exception var11) {
                  var47 = var11;
                  boolean var61 = false;
               }
            }

            Exception var38 = var47;
            UMCrashManager.reportCrash(var0, var38);
         }

         label142: {
            Exception var48;
            label230: {
               JSONObject var39;
               try {
                  var39 = i(var0);
               } catch (Exception var10) {
                  var48 = var10;
                  boolean var62 = false;
                  break label230;
               }

               if (var39 == null) {
                  break label142;
               }

               try {
                  if (var39.length() > 0) {
                     var2.put("mem", var39);
                  }
                  break label142;
               } catch (Exception var9) {
                  var48 = var9;
                  boolean var63 = false;
               }
            }

            Exception var40 = var48;
            UMCrashManager.reportCrash(var0, var40);
         }

         label231: {
            JSONObject var41;
            try {
               var41 = b();
            } catch (Exception var8) {
               boolean var64 = false;
               break label231;
            }

            if (var41 != null) {
               try {
                  if (var41.length() > 0) {
                     var2.put("cpu", var41);
                  }
               } catch (Exception var7) {
                  boolean var65 = false;
               }
            }
         }

         try {
            var1.put("inner", var2);
         } catch (JSONException var4) {
            UMCrashManager.reportCrash(var0, var4);
         }
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static JSONObject e(Context var0) {
      JSONObject var1 = new JSONObject();
      if (var0 != null) {
         Exception var10000;
         label30: {
            DisplayMetrics var2;
            try {
               var1.put("a_st_h", com.umeng.commonsdk.internal.utils.a.c(var0));
               var1.put("a_nav_h", com.umeng.commonsdk.internal.utils.a.d(var0));
               if (var0.getResources() == null) {
                  return var1;
               }

               var2 = var0.getResources().getDisplayMetrics();
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label30;
            }

            if (var2 == null) {
               return var1;
            }

            try {
               var1.put("a_den", (double)var2.density);
               var1.put("a_dpi", var2.densityDpi);
               return var1;
            } catch (Exception var3) {
               var10000 = var3;
               boolean var6 = false;
            }
         }

         Exception var5 = var10000;
         UMCrashManager.reportCrash(var0, var5);
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static JSONObject f(Context var0) {
      JSONObject var2 = new JSONObject();
      if (var0 != null) {
         var0 = var0.getApplicationContext();
         String var3 = var0.getPackageName();

         Exception var10000;
         label72: {
            boolean var1;
            try {
               var2.put("a_fit", com.umeng.commonsdk.internal.utils.a.a(var0, var3));
               var2.put("a_alut", com.umeng.commonsdk.internal.utils.a.b(var0, var3));
               var2.put("a_c", com.umeng.commonsdk.internal.utils.a.c(var0, var3));
               var2.put("a_uid", com.umeng.commonsdk.internal.utils.a.d(var0, var3));
               var1 = com.umeng.commonsdk.internal.utils.a.a();
            } catch (Exception var11) {
               var10000 = var11;
               boolean var10001 = false;
               break label72;
            }

            if (var1) {
               try {
                  var2.put("a_root", 1);
               } catch (Exception var10) {
                  var10000 = var10;
                  boolean var18 = false;
                  break label72;
               }
            } else {
               try {
                  var2.put("a_root", 0);
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var19 = false;
                  break label72;
               }
            }

            try {
               var2.put("tf", com.umeng.commonsdk.internal.utils.a.b());
               var2.put("s_fs", (double)com.umeng.commonsdk.internal.utils.a.a(var0));
               var2.put("a_meid", DeviceConfig.getMeid(var0));
               var2.put("a_imsi", DeviceConfig.getImsi(var0));
               var2.put("st", com.umeng.commonsdk.internal.utils.a.d());
               var3 = DeviceConfig.getSimICCID(var0);
               var1 = TextUtils.isEmpty(var3);
            } catch (Exception var8) {
               var10000 = var8;
               boolean var20 = false;
               break label72;
            }

            if (!var1) {
               try {
                  var2.put("a_iccid", var3);
               } catch (Exception var5) {
               }
            }

            try {
               var3 = DeviceConfig.getSecondSimIMEi(var0);
               var1 = TextUtils.isEmpty(var3);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var21 = false;
               break label72;
            }

            if (!var1) {
               try {
                  var2.put("a_simei", var3);
               } catch (Exception var4) {
               }
            }

            try {
               var2.put("hn", com.umeng.commonsdk.internal.utils.a.e());
               var2.put("ts", System.currentTimeMillis());
               return var2;
            } catch (Exception var6) {
               var10000 = var6;
               boolean var22 = false;
            }
         }

         Exception var17 = var10000;
         UMCrashManager.reportCrash(var0, var17);
      }

      return var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static JSONArray g(Context var0) {
      JSONArray var1 = new JSONArray();
      if (var0 != null) {
         var0 = var0.getApplicationContext();
         List var2 = com.umeng.commonsdk.internal.utils.a.f(var0);
         if (var2 != null) {
            for (InputMethodInfo var4 : var2) {
               try {
                  JSONObject var3 = new JSONObject();
                  var3.put("a_id", var4.getId());
                  var3.put("a_pn", var4.getPackageName());
                  var3.put("ts", System.currentTimeMillis());
                  var1.put(var3);
               } catch (Throwable var6) {
                  UMCrashManager.reportCrash(var0, var6);
                  continue;
               }
            }
         }
      }

      return var1;
   }

   public static JSONArray h(Context var0) {
      JSONArray var1 = new JSONArray();
      if (var0 != null) {
         var0 = var0.getApplicationContext();
         List var2 = com.umeng.commonsdk.internal.utils.a.g(var0);
         if (var2 != null && !var2.isEmpty()) {
            for (com.umeng.commonsdk.internal.utils.a.a var4 : var2) {
               if (var4 != null) {
                  try {
                     JSONObject var3 = new JSONObject();
                     var3.put("a_pn", var4.a);
                     var3.put("a_la", var4.b);
                     var3.put("ts", System.currentTimeMillis());
                     var1.put(var3);
                  } catch (Exception var5) {
                     UMCrashManager.reportCrash(var0, var5);
                  }
               }
            }
         }
      }

      return var1;
   }

   public static JSONObject i(Context var0) {
      JSONObject var1 = new JSONObject();
      if (var0 != null) {
         var0 = var0.getApplicationContext();
         MemoryInfo var2 = com.umeng.commonsdk.internal.utils.a.h(var0);
         if (var2 != null) {
            try {
               if (VERSION.SDK_INT >= 16) {
                  var1.put("t", var2.totalMem);
               }

               var1.put("f", var2.availMem);
               var1.put("ts", System.currentTimeMillis());
            } catch (Exception var3) {
               UMCrashManager.reportCrash(var0, var3);
            }
         }
      }

      return var1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void j(Context var0) {
      try {
         if (UMEnvelopeBuild.isReadyBuild(var0, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
            UMWorkDispatch.sendEvent(var0, 32769, b.a(var0).a(), null);
         }

         UMRTLog.e("MobclickRT", "--->>> 冷启动：5秒后触发2号数据仓遗留信封检查动作。");
         UMWorkDispatch.sendEvent(var0, 32787, b.a(var0).a(), null, 5000L);
      } catch (Throwable var3) {
         UMCrashManager.reportCrash(var0, var3);
         return;
      }
   }

   private static JSONArray k(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 5
      // 003: aconst_null
      // 004: astore 2
      // 005: aconst_null
      // 006: astore 6
      // 008: aload 2
      // 009: astore 3
      // 00a: aload 0
      // 00b: ifnull 1bd
      // 00e: aload 5
      // 010: astore 4
      // 012: aload 0
      // 013: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 016: ldc_w "activity"
      // 019: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 01c: checkcast android/app/ActivityManager
      // 01f: astore 7
      // 021: aload 2
      // 022: astore 3
      // 023: aload 7
      // 025: ifnull 1bd
      // 028: aload 5
      // 02a: astore 4
      // 02c: aload 7
      // 02e: ldc_w 2147483647
      // 031: invokevirtual android/app/ActivityManager.getRunningServices (I)Ljava/util/List;
      // 034: astore 7
      // 036: aload 2
      // 037: astore 3
      // 038: aload 7
      // 03a: ifnull 1bd
      // 03d: aload 5
      // 03f: astore 4
      // 041: aload 2
      // 042: astore 3
      // 043: aload 7
      // 045: invokeinterface java/util/List.isEmpty ()Z 1
      // 04a: ifne 1bd
      // 04d: bipush 0
      // 04e: istore 1
      // 04f: aload 6
      // 051: astore 2
      // 052: aload 2
      // 053: astore 4
      // 055: iload 1
      // 056: aload 7
      // 058: invokeinterface java/util/List.size ()I 1
      // 05d: if_icmpge 147
      // 060: aload 2
      // 061: astore 3
      // 062: aload 2
      // 063: astore 4
      // 065: aload 7
      // 067: iload 1
      // 068: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 06d: ifnull 13f
      // 070: aload 2
      // 071: astore 3
      // 072: aload 2
      // 073: astore 4
      // 075: aload 7
      // 077: iload 1
      // 078: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 07d: checkcast android/app/ActivityManager$RunningServiceInfo
      // 080: getfield android/app/ActivityManager$RunningServiceInfo.service Landroid/content/ComponentName;
      // 083: ifnull 13f
      // 086: aload 2
      // 087: astore 3
      // 088: aload 2
      // 089: astore 4
      // 08b: aload 7
      // 08d: iload 1
      // 08e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 093: checkcast android/app/ActivityManager$RunningServiceInfo
      // 096: getfield android/app/ActivityManager$RunningServiceInfo.service Landroid/content/ComponentName;
      // 099: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
      // 09c: ifnull 13f
      // 09f: aload 2
      // 0a0: astore 4
      // 0a2: aload 7
      // 0a4: iload 1
      // 0a5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0aa: checkcast android/app/ActivityManager$RunningServiceInfo
      // 0ad: getfield android/app/ActivityManager$RunningServiceInfo.service Landroid/content/ComponentName;
      // 0b0: invokevirtual android/content/ComponentName.getPackageName ()Ljava/lang/String;
      // 0b3: astore 5
      // 0b5: aload 2
      // 0b6: astore 3
      // 0b7: aload 5
      // 0b9: ifnull 13f
      // 0bc: aload 2
      // 0bd: astore 4
      // 0bf: aload 2
      // 0c0: astore 5
      // 0c2: new org/json/JSONObject
      // 0c5: astore 6
      // 0c7: aload 2
      // 0c8: astore 4
      // 0ca: aload 2
      // 0cb: astore 5
      // 0cd: aload 6
      // 0cf: invokespecial org/json/JSONObject.<init> ()V
      // 0d2: aload 2
      // 0d3: astore 4
      // 0d5: aload 2
      // 0d6: astore 5
      // 0d8: aload 6
      // 0da: ldc_w "sn"
      // 0dd: aload 7
      // 0df: iload 1
      // 0e0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0e5: checkcast android/app/ActivityManager$RunningServiceInfo
      // 0e8: getfield android/app/ActivityManager$RunningServiceInfo.service Landroid/content/ComponentName;
      // 0eb: invokevirtual android/content/ComponentName.getClassName ()Ljava/lang/String;
      // 0ee: invokevirtual java/lang/String.toString ()Ljava/lang/String;
      // 0f1: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0f4: pop
      // 0f5: aload 2
      // 0f6: astore 4
      // 0f8: aload 2
      // 0f9: astore 5
      // 0fb: aload 6
      // 0fd: ldc_w "pn"
      // 100: aload 7
      // 102: iload 1
      // 103: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 108: checkcast android/app/ActivityManager$RunningServiceInfo
      // 10b: getfield android/app/ActivityManager$RunningServiceInfo.service Landroid/content/ComponentName;
      // 10e: invokevirtual android/content/ComponentName.getPackageName ()Ljava/lang/String;
      // 111: invokevirtual java/lang/String.toString ()Ljava/lang/String;
      // 114: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 117: pop
      // 118: aload 2
      // 119: astore 3
      // 11a: aload 2
      // 11b: ifnonnull 132
      // 11e: aload 2
      // 11f: astore 4
      // 121: aload 2
      // 122: astore 5
      // 124: new org/json/JSONArray
      // 127: astore 3
      // 128: aload 2
      // 129: astore 4
      // 12b: aload 2
      // 12c: astore 5
      // 12e: aload 3
      // 12f: invokespecial org/json/JSONArray.<init> ()V
      // 132: aload 3
      // 133: astore 4
      // 135: aload 3
      // 136: astore 5
      // 138: aload 3
      // 139: aload 6
      // 13b: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 13e: pop
      // 13f: iinc 1 1
      // 142: aload 3
      // 143: astore 2
      // 144: goto 052
      // 147: aload 2
      // 148: astore 3
      // 149: aload 2
      // 14a: ifnull 1bd
      // 14d: aload 2
      // 14e: astore 4
      // 150: new org/json/JSONObject
      // 153: astore 5
      // 155: aload 2
      // 156: astore 4
      // 158: aload 5
      // 15a: invokespecial org/json/JSONObject.<init> ()V
      // 15d: aload 2
      // 15e: astore 4
      // 160: aload 5
      // 162: ldc_w "ts"
      // 165: invokestatic java/lang/System.currentTimeMillis ()J
      // 168: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 16b: pop
      // 16c: aload 2
      // 16d: astore 4
      // 16f: aload 5
      // 171: ldc_w "ls"
      // 174: aload 2
      // 175: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 178: pop
      // 179: aload 2
      // 17a: astore 4
      // 17c: new org/json/JSONObject
      // 17f: astore 3
      // 180: aload 2
      // 181: astore 4
      // 183: aload 3
      // 184: invokespecial org/json/JSONObject.<init> ()V
      // 187: aload 2
      // 188: astore 4
      // 18a: aload 3
      // 18b: ldc_w "sers"
      // 18e: aload 5
      // 190: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 193: pop
      // 194: aload 2
      // 195: astore 4
      // 197: new org/json/JSONArray
      // 19a: dup
      // 19b: invokespecial org/json/JSONArray.<init> ()V
      // 19e: astore 2
      // 19f: aload 2
      // 1a0: aload 3
      // 1a1: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 1a4: pop
      // 1a5: aload 2
      // 1a6: astore 3
      // 1a7: goto 1bd
      // 1aa: astore 4
      // 1ac: aload 2
      // 1ad: astore 3
      // 1ae: aload 4
      // 1b0: astore 2
      // 1b1: goto 1b8
      // 1b4: astore 2
      // 1b5: aload 4
      // 1b7: astore 3
      // 1b8: aload 0
      // 1b9: aload 2
      // 1ba: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 1bd: aload 3
      // 1be: areturn
      // 1bf: astore 2
      // 1c0: aload 5
      // 1c2: astore 3
      // 1c3: goto 13f
      // 1c6: astore 3
      // 1c7: goto 179
      // 1ca: astore 4
      // 1cc: goto 194
   }

   private static JSONArray l(Context var0) {
      JSONArray var1 = new JSONArray();
      String var2 = i.a(var0);
      if (!TextUtils.isEmpty(var2)) {
         try {
            JSONObject var4 = new JSONObject(var2);
            var1.put(var4);
         } catch (Exception var3) {
         }
      }

      return var1;
   }
}
