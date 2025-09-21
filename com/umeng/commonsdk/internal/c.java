package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.aa;
import com.umeng.analytics.pro.am;
import com.umeng.analytics.pro.an;
import com.umeng.analytics.pro.l;
import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.SelfChecker;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.Sender;
import java.io.File;
import java.lang.reflect.Method;
import org.json.JSONObject;

public class c implements UMLogDataProtocol {
   private static int b;
   private static final String c = "info";
   private static final String d = "stat";
   private static Class<?> e;
   private static Method f;
   private static Method g;
   private static Method h;
   private static boolean i;
   private Context a;

   static {
      c();
   }

   public c(Context var1) {
      if (var1 != null) {
         this.a = var1.getApplicationContext();
      }
   }

   private static Class<?> a(String var0) {
      try {
         var2 = Class.forName(var0);
      } catch (ClassNotFoundException var1) {
         var2 = null;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(Context var1) {
      try {
         JSONObject var2 = new JSONObject();
         var2.put("appkey", UMGlobalContext.getInstance(var1).getAppkey());
         var2.put("app_version", UMGlobalContext.getInstance(var1).getAppVersion());
         var2.put("os", "Android");
         var15 = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(var1, var2, null, UMServerURL.ZCFG_PATH);
      } catch (Throwable var14) {
         boolean var10001 = false;
         return;
      }

      if (var15 != null) {
         try {
            if (var15.has("exception")) {
               UMRTLog.e("MobclickRT", "--->>> 构建零号报文失败.");
               return;
            }
         } catch (Throwable var13) {
            boolean var16 = false;
            return;
         }
      }

      try {
         UMRTLog.e("MobclickRT", "--->>> 构建零号报文 成功!!!");
      } catch (Throwable var12) {
         boolean var17 = false;
         return;
      }
   }

   private static void a(Context var0, OnGetOaidListener var1) {
      if (var0 != null) {
         new Thread(new Runnable(var0.getApplicationContext(), var1) {
            final Context a;
            final OnGetOaidListener b;

            {
               this.a = var1;
               this.b = var2;
            }

            @Override
            public void run() {
               String var1 = aa.a(this.a);
               OnGetOaidListener var2 = this.b;
               if (var2 != null) {
                  var2.onGetOaid(var1);
               }
            }
         }).start();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String b() {
      Class var3 = e;
      String var1 = "";
      String var0 = var1;
      if (var3 != null) {
         Method var2 = f;
         var0 = var1;
         if (var2 != null) {
            var0 = var1;
            if (h != null) {
               label64: {
                  try {
                     var10 = var2.invoke(var3);
                  } catch (Throwable var9) {
                     boolean var10001 = false;
                     break label64;
                  }

                  if (var10 == null) {
                     return var1;
                  }

                  label54:
                  try {
                     var0 = (String)h.invoke(var10);
                     return var0;
                  } catch (Throwable var8) {
                     boolean var11 = false;
                     break label54;
                  }
               }

               var0 = var1;
            }
         }
      }

      return var0;
   }

   private static void b(Context var0) {
      new Thread(
            new Runnable(var0) {
               final Context a;

               {
                  this.a = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  String var5;
                  SharedPreferences var8;
                  label80: {
                     long var1;
                     long var3;
                     try {
                        var8 = this.a.getSharedPreferences("umeng_sp_oaid", 0);
                        var1 = System.currentTimeMillis();
                        var5 = aa.a(this.a);
                        var3 = System.currentTimeMillis();
                        if (TextUtils.isEmpty(var5)) {
                           break label80;
                        }
                     } catch (Exception var20) {
                        boolean var10001 = false;
                        return;
                     }

                     if (var8 != null) {
                        try {
                           Editor var7 = var8.edit();
                           StringBuilder var6 = new StringBuilder();
                           var6.append(var3 - var1);
                           var6.append("");
                           var7.putString("key_umeng_sp_oaid_required_time", var6.toString());
                           var7.commit();
                        } catch (Exception var19) {
                           boolean var22 = false;
                           return;
                        }
                     }
                  }

                  if (var8 != null) {
                     try {
                        Editor var21 = var8.edit();
                        var21.putString("key_umeng_sp_oaid", var5);
                        var21.commit();
                     } catch (Throwable var18) {
                        boolean var23 = false;
                        return;
                     }
                  }

                  try {
                     if (VERSION.SDK_INT > 28) {
                        UMConfigureImpl.removeInterruptFlag();
                     }
                  } catch (Throwable var17) {
                     boolean var24 = false;
                     return;
                  }
               }
            }
         )
         .start();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void c() {
      Class var0;
      try {
         var0 = Class.forName("com.umeng.umzid.ZIDManager");
      } catch (Throwable var56) {
         boolean var10001 = false;
         return;
      }

      if (var0 != null) {
         try {
            e = var0;
            var57 = var0.getDeclaredMethod("getInstance");
         } catch (Throwable var55) {
            boolean var60 = false;
            return;
         }

         if (var57 != null) {
            try {
               f = var57;
            } catch (Throwable var54) {
               boolean var61 = false;
               return;
            }
         }

         try {
            var58 = e.getDeclaredMethod("getZID", Context.class);
         } catch (Throwable var53) {
            boolean var62 = false;
            return;
         }

         if (var58 != null) {
            try {
               g = var58;
            } catch (Throwable var52) {
               boolean var63 = false;
               return;
            }
         }

         try {
            var59 = e.getDeclaredMethod("getSDKVersion");
         } catch (Throwable var51) {
            boolean var64 = false;
            return;
         }

         if (var59 != null) {
            try {
               h = var59;
            } catch (Throwable var50) {
               boolean var65 = false;
               return;
            }
         }
      }
   }

   private static void c(Context var0) {
      if (FieldManager.allow("header_device_oaid") && VERSION.SDK_INT > 28) {
         a(
            var0,
            new OnGetOaidListener(var0) {
               final Context a;

               {
                  this.a = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void onGetOaid(String var1) {
                  if (!TextUtils.isEmpty(var1)) {
                     SharedPreferences var2;
                     try {
                        var2 = this.a.getSharedPreferences("umeng_sp_oaid", 0);
                     } catch (Throwable var8) {
                        boolean var10001 = false;
                        return;
                     }

                     if (var2 != null) {
                        try {
                           if (!var2.getString("key_umeng_sp_oaid", "").equalsIgnoreCase(var1)) {
                              UMRTLog.e("MobclickRT", "--->>> 更新本地缓存OAID");
                              Editor var9 = var2.edit();
                              var9.putString("key_umeng_sp_oaid", var1);
                              var9.commit();
                           }
                        } catch (Throwable var7) {
                           boolean var10 = false;
                           return;
                        }
                     }
                  }
               }
            }
         );
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d() {
      am var1 = am.a(this.a);
      an var7 = var1.a("stf");
      if (var7 != null) {
         UMRTLog.e("MobclickRT", "--->>> [有状态]二级缓存记录构建成真正信封。");

         String var2;
         JSONObject var29;
         try {
            var2 = var7.a;
            String var3 = var7.b;
            JSONObject var6 = new JSONObject(var7.c);
            JSONObject var5 = new JSONObject(var7.d);
            String var4 = var7.e;
            String var30 = var7.f;
            com.umeng.commonsdk.statistics.b var8 = new com.umeng.commonsdk.statistics.b();
            var29 = var8.a(this.a.getApplicationContext(), var6, var5, var4, var3, var30);
         } catch (Throwable var28) {
            boolean var10001 = false;
            return;
         }

         label134: {
            if (var29 != null) {
               try {
                  if (var29.has("exception")) {
                     UMRTLog.e("MobclickRT", "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                     break label134;
                  }
               } catch (Throwable var27) {
                  boolean var31 = false;
                  return;
               }
            }

            try {
               UMRTLog.e("MobclickRT", "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。");
            } catch (Throwable var26) {
               boolean var32 = false;
               return;
            }
         }

         try {
            var1.a("stf", var2);
            var1.b();
         } catch (Throwable var25) {
            boolean var33 = false;
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d(Context var1) {
      Context var2 = var1.getApplicationContext();
      String var25 = UMUtils.getAppkey(var1);

      Class var3;
      Method var4;
      try {
         var3 = a("com.umeng.umzid.ZIDManager");
         var4 = var3.getDeclaredMethod("getInstance");
      } catch (Throwable var24) {
         boolean var10001 = false;
         return;
      }

      if (var4 != null) {
         try {
            var27 = var4.invoke(var3);
         } catch (Throwable var23) {
            boolean var28 = false;
            return;
         }

         if (var27 != null) {
            try {
               var26 = var3.getDeclaredMethod("init", Context.class, String.class, a("com.umeng.umzid.IZIDCompletionCallback"));
            } catch (Throwable var22) {
               boolean var29 = false;
               return;
            }

            if (var26 != null) {
               try {
                  var26.invoke(var27, var2, var25, null);
               } catch (Throwable var21) {
                  boolean var30 = false;
                  return;
               }
            }
         }
      }
   }

   private void e() {
      if (!i) {
         if (FieldManager.allow("header_device_oaid") && VERSION.SDK_INT > 28) {
            i = true;
            OnGetOaidListener var1 = new OnGetOaidListener(this) {
               final c a;

               {
                  this.a = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void onGetOaid(String var1) {
                  UMRTLog.e("MobclickRT", "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                  if (TextUtils.isEmpty(var1)) {
                     UMRTLog.e("MobclickRT", "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                  } else {
                     label63: {
                        SharedPreferences var2;
                        try {
                           var2 = this.a.a.getSharedPreferences("umeng_sp_oaid", 0);
                        } catch (Throwable var8) {
                           boolean var10001 = false;
                           break label63;
                        }

                        if (var2 != null) {
                           label53:
                           try {
                              Editor var9 = var2.edit();
                              var9.putString("key_umeng_sp_oaid", var1);
                              var9.commit();
                           } catch (Throwable var7) {
                              boolean var10 = false;
                              break label53;
                           }
                        }
                     }

                     UMWorkDispatch.sendEvent(this.a.a, 32788, com.umeng.commonsdk.internal.b.a(this.a.a).a(), null);
                  }
               }
            };
            a(this.a, var1);
         }
      } else if (!FieldManager.allow("header_device_oaid")) {
         i = false;
      }
   }

   private static void e(Context var0) {
      File var4 = var0.getFilesDir();
      StringBuilder var1 = new StringBuilder();
      var1.append(var4.getAbsolutePath());
      var1.append(File.separator);
      var1.append("umeng_zcfg_flag");
      File var5 = new File(var1.toString());
      if (!var5.exists()) {
         try {
            var5.createNewFile();
         } finally {
            return;
         }
      }
   }

   private void f() {
      if (FieldManager.allow("header_device_oaid") && VERSION.SDK_INT > 28) {
         i = true;
         UMConfigureImpl.registerInterruptFlag();
         UMConfigureImpl.init(this.a);
         b++;
         UMRTLog.e("MobclickRT", "--->>> 要读取 oaid，需等待读取结果.");
         UMConfigureImpl.registerMessageSendListener(new onMessageSendListener(this) {
            final c a;

            {
               this.a = var1;
            }

            @Override
            public void onMessageSend() {
               if (this.a.a != null) {
                  UMWorkDispatch.sendEvent(this.a.a, 32790, com.umeng.commonsdk.internal.b.a(this.a.a).a(), null);
               }

               UMConfigureImpl.removeMessageSendListener(this);
            }
         });
         b(this.a);
      }
   }

   private void g() {
      if (b <= 0) {
         this.h();
         this.d(this.a);
      }
   }

   private void h() {
      UMRTLog.e("MobclickRT", "--->>> 真实构建条件满足，开始构建业务信封。");
      if (UMUtils.isMainProgress(this.a)) {
         e(this.a);
         com.umeng.commonsdk.a.a(this.a);
         Context var1 = this.a;
         UMWorkDispatch.sendEvent(var1, 8208, CoreProtocol.getInstance(var1), null);
         var1 = this.a;
         UMWorkDispatch.sendEvent(var1, 32785, com.umeng.commonsdk.internal.b.a(var1).a(), null);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String a() {
      Class var4 = e;
      String var2 = "";
      String var1 = var2;
      if (var4 != null) {
         Method var3 = f;
         var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (g != null) {
               label64: {
                  try {
                     var11 = var3.invoke(var4);
                  } catch (Throwable var10) {
                     boolean var10001 = false;
                     break label64;
                  }

                  if (var11 == null) {
                     return var2;
                  }

                  label54:
                  try {
                     var1 = (String)g.invoke(var11, this.a);
                     return var1;
                  } catch (Throwable var9) {
                     boolean var12 = false;
                     break label54;
                  }
               }

               var1 = var2;
            }
         }
      }

      return var1;
   }

   @Override
   public void removeCacheData(Object var1) {
   }

   @Override
   public JSONObject setupReportData(long var1) {
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void workEvent(Object var1, int var2) {
      boolean var3 = true;
      boolean var4 = false;
      ULog.i("walle", "[internal] workEvent");
      switch (var2) {
         case 32769:
            try {
               ULog.i("walle", "[internal] workEvent send envelope");
            } catch (Exception var360) {
               boolean var403 = false;
               break;
            }

            try {
               var1 = Class.forName("com.umeng.commonsdk.internal.UMInternalManagerAgent");
            } catch (Throwable var359) {
               boolean var404 = false;
               break;
            }

            if (var1 != null) {
               try {
                  var1.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(var1, this.a);
               } catch (Throwable var358) {
                  boolean var405 = false;
                  break;
               }
            }
            break;
         case 32771:
            StringBuilder var382 = new StringBuilder();
            var382.append("[internal] workEvent cache battery, event is ");
            var382.append(var1.toString());
            ULog.i("walle", var382.toString());

            try {
               var383 = Class.forName("com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent");
            } catch (Throwable var357) {
               boolean var401 = false;
               break;
            }

            if (var383 != null) {
               try {
                  Method var386 = var383.getMethod("saveBattery", Context.class, String.class);
                  var1 = var1;
                  var386.invoke(var383, this.a, var1);
               } catch (Throwable var356) {
                  boolean var402 = false;
                  break;
               }
            }
            break;
         case 32774:
            try {
               var1 = Class.forName("com.umeng.commonsdk.internal.utils.ApplicationLayerUtilAgent");
            } catch (Throwable var355) {
               boolean var399 = false;
               break;
            }

            if (var1 != null) {
               try {
                  var1.getMethod("wifiChange", Context.class).invoke(var1, this.a);
               } catch (Throwable var354) {
                  boolean var400 = false;
                  break;
               }
            }
            break;
         case 32775:
            Class var381;
            try {
               var381 = Class.forName("com.umeng.commonsdk.internal.utils.InfoPreferenceAgent");
            } catch (Throwable var353) {
               boolean var397 = false;
               break;
            }

            if (var381 != null) {
               try {
                  Method var385 = var381.getMethod("saveUA", Context.class, String.class);
                  var1 = var1;
                  var385.invoke(var381, this.a, var1);
               } catch (Throwable var352) {
                  boolean var398 = false;
                  break;
               }
            }
            break;
         case 32776:
            SharedPreferences var380 = this.a.getApplicationContext().getSharedPreferences("info", 0);
            if (var380 != null) {
               var380.edit().putString("stat", var1).commit();
            }
            break;
         case 32777:
            try {
               ULog.i("walle", "[internal] workEvent send envelope");
               JSONObject var384 = new JSONObject();
               var384.put("i_sdk_v", "1.2.0");
               JSONObject var379 = new JSONObject();
               var1 = new JSONObject();
               var379.put("inner", var1);
               var1 = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.a, var384, var379);
            } catch (Exception var351) {
               boolean var395 = false;
               break;
            }

            if (var1 != null) {
               try {
                  if (!var1.has("exception")) {
                     ULog.i("walle", "[internal] workEvent send envelope back, result is ok");
                  }
               } catch (Exception var350) {
                  boolean var396 = false;
               }
            }
            break;
         case 32779:
            com.umeng.commonsdk.vchannel.b var370 = (com.umeng.commonsdk.vchannel.b)var1;
            Sender.handleEvent(this.a, var370);
            break;
         case 32781:
            if (!UMFrUtils.hasEnvelopeFile(this.a, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
               UMRTLog.e("MobclickRT", "--->>> 构建零号报文");
               this.a(this.a);
            } else {
               UMRTLog.e("MobclickRT", "--->>> 零号报文信封文件已存在，尝试发送之!");
            }
            break;
         case 32784:
            UMRTLog.e("MobclickRT", "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
            this.f();
            b--;
            this.g();
            break;
         case 32785:
            UMRTLog.e("MobclickRT", "--->>> [有状态]接收到消费二级缓存数据通知.");
            if (am.a(this.a).c()) {
               UMRTLog.e("MobclickRT", "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
               return;
            }

            this.d();
            if (!UMWorkDispatch.eventHasExist(32785)) {
               var1 = this.a;
               UMWorkDispatch.sendEvent(var1, 32785, com.umeng.commonsdk.internal.b.a(var1).a(), null);
            }
            break;
         case 32786:
            UMCrashManager.buildEnvelope(this.a, var1);
            break;
         case 32787:
            String var5;
            try {
               UMRTLog.e("MobclickRT", "--->>> 触发2号仓遗留信封检查动作。");
               var5 = com.umeng.commonsdk.stateless.d.a(this.a, false);
               var1 = com.umeng.commonsdk.stateless.d.a(this.a, true);
            } catch (Throwable var361) {
               boolean var387 = false;
               break;
            }

            boolean var377 = var4;

            label2322: {
               File var6;
               try {
                  if (TextUtils.isEmpty(var5)) {
                     break label2322;
                  }

                  var6 = new File(var5);
               } catch (Throwable var366) {
                  boolean var388 = false;
                  break;
               }

               var377 = var4;

               try {
                  if (!var6.exists()) {
                     break label2322;
                  }
               } catch (Throwable var365) {
                  boolean var389 = false;
                  break;
               }

               var377 = var4;

               try {
                  if (!var6.isDirectory()) {
                     break label2322;
                  }
               } catch (Throwable var364) {
                  boolean var390 = false;
                  break;
               }

               var377 = true;
            }

            label2283: {
               try {
                  if (TextUtils.isEmpty(var1)) {
                     break label2283;
                  }

                  File var378 = new File(var1);
                  if (!var378.exists() || !var378.isDirectory()) {
                     break label2283;
                  }
               } catch (Throwable var363) {
                  boolean var391 = false;
                  break;
               }

               var377 = var3;
            }

            if (!var377) {
               try {
                  UMRTLog.e("MobclickRT", "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
               } catch (Throwable var349) {
                  boolean var394 = false;
                  break;
               }
            } else {
               try {
                  if (!com.umeng.commonsdk.stateless.b.a()) {
                     new com.umeng.commonsdk.stateless.b(this.a);
                     com.umeng.commonsdk.stateless.b.b();
                     break;
                  }
               } catch (Throwable var362) {
                  boolean var392 = false;
                  break;
               }

               try {
                  UMRTLog.e("MobclickRT", "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。");
               } catch (Throwable var348) {
                  boolean var393 = false;
                  break;
               }
            }
            break;
         case 32788:
            UMRTLog.e("MobclickRT", "--->>> 云控下发参数更新，触发 伪冷启动。");
            com.umeng.commonsdk.statistics.b.a();
            this.e();
            if (FieldManager.allow("header_foreground_count") && !UMWorkDispatch.eventHasExist()) {
               UMRTLog.e("MobclickRT", "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
               var1 = this.a;
               UMWorkDispatch.sendEventEx(var1, 8213, CoreProtocol.getInstance(var1), null, 5000L);
            }

            if (FieldManager.allow("header_first_resume")) {
               UMRTLog.e("MobclickRT", "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
               l.a(this.a).b(this.a);
            }
            break;
         case 32790:
            UMRTLog.e("MobclickRT", "--->>> 成功接收到(OAID)读取结束通知。");
            b--;
            this.g();
            break;
         case 32791:
            UMRTLog.e("MobclickRT", "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
            c(this.a);
            com.umeng.commonsdk.a.a(this.a);
            this.d(this.a);
            break;
         case 32801:
            try {
               SelfChecker.doCheck(this.a);
            } catch (Throwable var347) {
               boolean var10001 = false;
               return;
            }
      }
   }
}
