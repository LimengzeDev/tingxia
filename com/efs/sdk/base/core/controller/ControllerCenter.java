package com.efs.sdk.base.core.controller;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.b;
import com.efs.sdk.base.core.config.a.c;
import com.efs.sdk.base.core.controller.a.a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.e;
import com.efs.sdk.base.core.util.a.d;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;
import java.util.Locale;
import java.util.TimeZone;

public class ControllerCenter implements Callback {
   private static GlobalEnvStruct h;
   private int a = 0;
   private final int b = 0;
   private final int c = 1;
   private final int d = 2;
   private final int e = 3;
   private volatile boolean f = false;
   private a g;
   private Handler i;

   public ControllerCenter(EfsReporter.Builder var1) {
      h = var1.getGlobalEnvStruct();
      Handler var2 = new Handler(com.efs.sdk.base.core.util.a.a.a.getLooper(), this);
      this.i = var2;
      var2.sendEmptyMessage(0);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a() {
      if (this.g == null) {
         this.g = new a();
      }

      try {
         IntentFilter var2 = new IntentFilter();
         var2.addAction("android.net.conn.CONNECTIVITY_CHANGE");
         h.mAppContext.registerReceiver(this.g, var2);
      } catch (Throwable var4) {
         Log.w("efs.base", "register network change receiver error", var4);
         int var1 = this.a + 1;
         this.a = var1;
         if (var1 < 3) {
            this.i.sendEmptyMessageDelayed(3, 6000L);
         }

         return;
      }
   }

   private void b(ILogProtocol var1) {
      if (var1 != null) {
         com.efs.sdk.base.core.util.a.d.a(
            new Runnable(this, var1) {
               final ILogProtocol a;
               final ControllerCenter b;

               {
                  this.b = var1;
                  this.a = var2;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void run() {
                  try {
                     this.a.insertGlobal(b.a.a().a);
                     if (!"wa".equalsIgnoreCase(this.a.getLogType())) {
                        ControllerCenter.a(this.a);
                     }

                     if (ControllerCenter.getGlobalEnvStruct().isEnableSendLog()) {
                        com.efs.sdk.base.core.d.b var3 = com.efs.sdk.base.core.d.b.a(this.a);
                        com.efs.sdk.base.core.e.d var2 = com.efs.sdk.base.core.e.d.a.a();
                        Runnable var1 = new Runnable(var2, var3) {
                           final com.efs.sdk.base.core.d.b a;
                           final com.efs.sdk.base.core.e.d b;

                           {
                              this.b = var1;
                              this.a = var2;
                           }

                           @Override
                           public final void run() {
                              this.b.a.a(this.a);
                           }
                        };
                        com.efs.sdk.base.core.util.a.d.a(var1);
                     }
                  } catch (Throwable var5) {
                     Log.e("efs.base", "log send error", var5);
                     return;
                  }
               }
            }
         );
      }
   }

   public static GlobalEnvStruct getGlobalEnvStruct() {
      return h;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 3) {
               this.a();
            }
         } else {
            Object var48 = var1.obj;
            if (var48 != null && var48 instanceof ILogProtocol) {
               this.b((ILogProtocol)var48);
            }
         }
      } else {
         b var4 = b.a.a();
         var4.a = new com.efs.sdk.base.core.config.a();
         var4.a.a("appid", getGlobalEnvStruct().getAppid());
         var2 = com.efs.sdk.base.core.util.d.a();
         var4.a.a("pid", var2);
         var4.a.a("ps", com.efs.sdk.base.core.util.d.a(var2));
         String var49 = com.efs.sdk.base.core.util.e.a(var4.b);
         var4.a.a("wid", var49);
         if (TextUtils.isEmpty(getGlobalEnvStruct().getUid())) {
            var4.a.a("uid", var49);
         } else {
            var4.a.a("uid", getGlobalEnvStruct().getUid());
         }

         com.efs.sdk.base.core.config.a var50 = var4.a;
         com.efs.sdk.base.core.a.a.a();
         var50.a("stime", com.efs.sdk.base.core.a.a.b() - Process.getElapsedCpuTime());
         var4.a.a("pkg", PackageUtil.getPackageName(var4.b));
         var4.a.a("ver", PackageUtil.getAppVersionName(var4.b));
         var4.a.a("vcode", PackageUtil.getAppVersionCode(var4.b));
         var4.a.a("sdk_ver", "1.3.9.umeng");
         var4.a.a("brand", Build.BRAND.toLowerCase());
         com.efs.sdk.base.core.config.a var5 = var4.a;
         String var51;
         if (Build.MODEL == null) {
            var51 = "unknown";
         } else {
            var51 = Build.MODEL.replace(" ", "-").replace("_", "-").toLowerCase();
         }

         var5.a("model", var51);
         var4.a.a("build_model", Build.MODEL);
         DisplayMetrics var52 = var4.b.getResources().getDisplayMetrics();
         var4.a.a("dsp_w", var52.widthPixels);
         var4.a.a("dsp_h", var52.heightPixels);
         var4.a.a("fr", "android");
         var4.a.a("rom", VERSION.RELEASE);
         var4.a.a("sdk", VERSION.SDK_INT);
         var4.a.a("lang", Locale.getDefault().getLanguage());
         var4.a.a("tzone", TimeZone.getDefault().getID());
         var4.a.a("net", NetworkUtil.getNetworkType(var4.b));

         label379: {
            Throwable var10000;
            label385: {
               boolean var3;
               try {
                  var53 = NetworkUtil.getNetworkAccessMode(var4.b);
                  var3 = "Wi-Fi".equals(var53[0]);
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var10001 = false;
                  break label385;
               }

               if (var3) {
                  try {
                     var4.a.a("um_access", "wifi");
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var61 = false;
                     break label385;
                  }
               } else {
                  label372: {
                     try {
                        if ("2G/3G".equals(var53[0])) {
                           var4.a.a("um_access", "2G/3G");
                           break label372;
                        }
                     } catch (Throwable var46) {
                        var10000 = var46;
                        boolean var62 = false;
                        break label385;
                     }

                     try {
                        var4.a.a("um_access", "unknow");
                     } catch (Throwable var44) {
                        var10000 = var44;
                        boolean var63 = false;
                        break label385;
                     }
                  }
               }

               try {
                  if (!"".equals(var53[1])) {
                     var4.a.a("um_access_subtype", var53[1]);
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var64 = false;
                  break label385;
               }

               label358:
               try {
                  var4.a.a("um_network_type", NetworkUtil.getNetworkTypeUmeng(var4.b));
                  break label379;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var65 = false;
                  break label358;
               }
            }

            Throwable var54 = var10000;
            var54.printStackTrace();
         }

         f.a.a();
         com.efs.sdk.base.core.config.a.c.a().b();
         this.a();
         com.efs.sdk.base.core.f.f var59 = com.efs.sdk.base.core.f.f.a.a();
         boolean var58 = h.isIntl();
         com.efs.sdk.base.core.f.c var55 = var59.a;
         if (var58) {
            var55.a = "https://errlogos.umeng.com/api/crashsdk/logcollect";
            var55.b = "4ea4e41a3993";
         } else {
            var55.a = "https://errlog.umeng.com/api/crashsdk/logcollect";
            var55.b = "28ef1713347d";
         }

         var59.b = this;
         var59.c.a = var59.b;
         var59.d.a = var59.b;
         this.f = true;
         com.efs.sdk.base.core.c.d.a().sendEmptyMessageDelayed(0, h.getLogSendDelayMills());
         com.efs.sdk.base.core.f.f var56 = com.efs.sdk.base.core.f.f.a.a();
         if (var56.b != null && getGlobalEnvStruct().isEnableWaStat()) {
            com.efs.sdk.base.core.f.b var60 = new com.efs.sdk.base.core.f.b("efs_core", "pvuv", var56.a.c);
            var56.b.send(var60);
         }
      }

      return true;
   }

   public void send(ILogProtocol var1) {
      if (!this.f) {
         Message var2 = Message.obtain();
         var2.what = 1;
         var2.obj = var1;
         this.i.sendMessage(var2);
      } else {
         this.b(var1);
      }
   }

   public HttpResponse sendSyncImmediately(String var1, int var2, String var3, boolean var4, File var5) {
      com.efs.sdk.base.core.d.b var6 = new com.efs.sdk.base.core.d.b(var1, (byte)2);
      var6.b(1);
      var6.d = var5;
      var6.a(var3);
      var6.a(var2);
      var6.b.b = var4;
      var6.c();
      com.efs.sdk.base.core.e.d.a.a().a.a(var6);
      return var6.b.c;
   }
}
