package com.efs.sdk.net;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.net.a.a;
import com.efs.sdk.net.a.b;
import com.efs.sdk.net.a.c;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.EventListener.Factory;

public class OkHttpListener extends EventListener {
   private static AtomicInteger a = new AtomicInteger(0);
   private String b;
   private boolean c;
   private List d = new ArrayList();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a() {
      Throwable var10000;
      label52: {
         c var2;
         try {
            var2 = com.efs.sdk.net.a.a.a().c(this.b);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label52;
         }

         if (var2 == null) {
            return;
         }

         label45:
         try {
            Map var9 = var2.D;
            Map var10 = var2.E;
            var10.put(com.efs.sdk.net.a.c.s, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.a, com.efs.sdk.net.a.c.b));
            var10.put(com.efs.sdk.net.a.c.t, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.d, com.efs.sdk.net.a.c.e));
            var10.put(com.efs.sdk.net.a.c.u, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.g, com.efs.sdk.net.a.c.h));
            var10.put(com.efs.sdk.net.a.c.v, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.f, com.efs.sdk.net.a.c.i));
            var10.put(com.efs.sdk.net.a.c.w, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.k, com.efs.sdk.net.a.c.l));
            var10.put(com.efs.sdk.net.a.c.x, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.m, com.efs.sdk.net.a.c.n));
            var10.put(com.efs.sdk.net.a.c.y, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.o, com.efs.sdk.net.a.c.p));
            var10.put(com.efs.sdk.net.a.c.z, com.efs.sdk.net.b.a.a(var9, com.efs.sdk.net.a.c.q, com.efs.sdk.net.a.c.r));
            this.b();
            return;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var11 = false;
            break label45;
         }
      }

      Throwable var1 = var10000;
      var1.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1) {
      Throwable var10000;
      label90: {
         c var2;
         try {
            var2 = com.efs.sdk.net.a.a.a().c(this.b);
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label90;
         }

         if (var2 == null) {
            return;
         }

         try {
            var16 = var2.D;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label90;
         }

         if (var16 == null) {
            return;
         }

         label79:
         try {
            var16.put(var1, System.currentTimeMillis());
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            break label79;
         }
      }

      Throwable var15 = var10000;
      var15.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b() {
      Throwable var10000;
      label5687: {
         c var4;
         b var6;
         try {
            var4 = com.efs.sdk.net.a.a.a().c(this.b);
            var6 = com.efs.sdk.net.a.a.a().a(this.b);
         } catch (Throwable var937) {
            var10000 = var937;
            boolean var10001 = false;
            break label5687;
         }

         if (var4 == null || var6 == null) {
            return;
         }

         EfsJSONLog var2;
         Map var3;
         Map var5;
         label5669: {
            try {
               var3 = var4.D;
               var5 = var4.E;
               Log.i("NetTrace-Listener", var6.toString());
               if (!TextUtils.isEmpty(var4.B)) {
                  var2 = new EfsJSONLog("netperf");
                  if (var3.containsKey(com.efs.sdk.net.a.c.d)) {
                     var2.put("wd_dns", var3.get(com.efs.sdk.net.a.c.d));
                  }
                  break label5669;
               }
            } catch (Throwable var936) {
               var10000 = var936;
               boolean var941 = false;
               break label5687;
            }

            try {
               Log.d("NetTrace-Listener", "url is null.");
               return;
            } catch (Throwable var935) {
               var10000 = var935;
               boolean var942 = false;
               break label5687;
            }
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.e)) {
               var2.put("wd_dnstm", var3.get(com.efs.sdk.net.a.c.e));
            }
         } catch (Throwable var934) {
            var10000 = var934;
            boolean var943 = false;
            break label5687;
         }

         try {
            if (var5.containsKey(com.efs.sdk.net.a.c.t)) {
               var2.put("wl_dns", var5.get(com.efs.sdk.net.a.c.t));
            }
         } catch (Throwable var933) {
            var10000 = var933;
            boolean var944 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.f)) {
               var2.put("wd_tcp", var3.get(com.efs.sdk.net.a.c.f));
            }
         } catch (Throwable var932) {
            var10000 = var932;
            boolean var945 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.i)) {
               var2.put("wd_tcptm", var3.get(com.efs.sdk.net.a.c.i));
            }
         } catch (Throwable var931) {
            var10000 = var931;
            boolean var946 = false;
            break label5687;
         }

         try {
            if (var5.containsKey(com.efs.sdk.net.a.c.v)) {
               var2.put("wl_tcp", var5.get(com.efs.sdk.net.a.c.v));
            }
         } catch (Throwable var930) {
            var10000 = var930;
            boolean var947 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.g)) {
               var2.put("wd_ssl", var3.get(com.efs.sdk.net.a.c.g));
            }
         } catch (Throwable var929) {
            var10000 = var929;
            boolean var948 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.h)) {
               var2.put("wd_ssltm", var3.get(com.efs.sdk.net.a.c.h));
            }
         } catch (Throwable var928) {
            var10000 = var928;
            boolean var949 = false;
            break label5687;
         }

         try {
            if (var5.containsKey(com.efs.sdk.net.a.c.u)) {
               var2.put("wl_ssl", var5.get(com.efs.sdk.net.a.c.u));
            }
         } catch (Throwable var927) {
            var10000 = var927;
            boolean var950 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.k)) {
               var2.put("wd_ds", var3.get(com.efs.sdk.net.a.c.k));
            }
         } catch (Throwable var926) {
            var10000 = var926;
            boolean var951 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.n)) {
               var2.put("wd_dstm", var3.get(com.efs.sdk.net.a.c.n));
            }
         } catch (Throwable var925) {
            var10000 = var925;
            boolean var952 = false;
            break label5687;
         }

         try {
            if (var5.containsKey(com.efs.sdk.net.a.c.w) && var5.containsKey(com.efs.sdk.net.a.c.x)) {
               var2.put("wl_ds", Long.valueOf((Long)var5.get(com.efs.sdk.net.a.c.w) + (Long)var5.get(com.efs.sdk.net.a.c.x)));
            }
         } catch (Throwable var924) {
            var10000 = var924;
            boolean var953 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.o)) {
               var2.put("wd_srt", var3.get(com.efs.sdk.net.a.c.o));
            }
         } catch (Throwable var923) {
            var10000 = var923;
            boolean var954 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.r)) {
               var2.put("wd_srttm", var3.get(com.efs.sdk.net.a.c.r));
            }
         } catch (Throwable var922) {
            var10000 = var922;
            boolean var955 = false;
            break label5687;
         }

         try {
            if (var5.containsKey(com.efs.sdk.net.a.c.y) && var5.containsKey(com.efs.sdk.net.a.c.z)) {
               var2.put("wl_srt", Long.valueOf((Long)var5.get(com.efs.sdk.net.a.c.y) + (Long)var5.get(com.efs.sdk.net.a.c.z)));
            }
         } catch (Throwable var921) {
            var10000 = var921;
            boolean var956 = false;
            break label5687;
         }

         String var1 = null;

         String[] var7;
         try {
            var7 = var4.B.split("\\?");
         } catch (Throwable var920) {
            var10000 = var920;
            boolean var957 = false;
            break label5687;
         }

         if (var7 != null) {
            var1 = var7[0];
         }

         try {
            var940 = this.d;
         } catch (Throwable var919) {
            var10000 = var919;
            boolean var958 = false;
            break label5687;
         }

         label5688: {
            label5592:
            if (var940 != null && var1 != null) {
               label5601: {
                  try {
                     if (var940.contains(var1)) {
                        break label5592;
                     }

                     this.d.add(var1);
                     if (var3.containsKey(com.efs.sdk.net.a.c.n)) {
                        var2.put("wd_ttfb", var3.get(com.efs.sdk.net.a.c.n));
                        break label5601;
                     }
                  } catch (Throwable var918) {
                     var10000 = var918;
                     boolean var959 = false;
                     break label5687;
                  }

                  try {
                     if (var3.containsKey(com.efs.sdk.net.a.c.l)) {
                        var2.put("wd_ttfb", var3.get(com.efs.sdk.net.a.c.l));
                     }
                  } catch (Throwable var915) {
                     var10000 = var915;
                     boolean var960 = false;
                     break label5687;
                  }
               }

               try {
                  if (var3.containsKey(com.efs.sdk.net.a.c.o)) {
                     var2.put("wd_ttfbtm", var3.get(com.efs.sdk.net.a.c.o));
                  }
               } catch (Throwable var914) {
                  var10000 = var914;
                  boolean var961 = false;
                  break label5687;
               }

               try {
                  if (!var3.containsKey(com.efs.sdk.net.a.c.o)) {
                     break label5688;
                  }

                  if (var3.containsKey(com.efs.sdk.net.a.c.n)) {
                     var2.put("wl_ttfb", Long.valueOf((Long)var3.get(com.efs.sdk.net.a.c.o) - (Long)var3.get(com.efs.sdk.net.a.c.n)));
                     break label5688;
                  }
               } catch (Throwable var917) {
                  var10000 = var917;
                  boolean var962 = false;
                  break label5687;
               }

               try {
                  if (var3.containsKey(com.efs.sdk.net.a.c.l)) {
                     var2.put("wl_ttfb", Long.valueOf((Long)var3.get(com.efs.sdk.net.a.c.o) - (Long)var3.get(com.efs.sdk.net.a.c.l)));
                  }
                  break label5688;
               } catch (Throwable var916) {
                  var10000 = var916;
                  boolean var963 = false;
                  break label5687;
               }
            }

            try {
               var2.put("wd_ttfb", Integer.valueOf(0));
               var2.put("wd_ttfbtm", Integer.valueOf(0));
               var2.put("wl_ttfb", Integer.valueOf(0));
            } catch (Throwable var913) {
               var10000 = var913;
               boolean var964 = false;
               break label5687;
            }
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.a)) {
               var2.put("wd_rt", var3.get(com.efs.sdk.net.a.c.a));
            }
         } catch (Throwable var912) {
            var10000 = var912;
            boolean var965 = false;
            break label5687;
         }

         try {
            if (var3.containsKey(com.efs.sdk.net.a.c.b)) {
               var2.put("wd_rttm", var3.get(com.efs.sdk.net.a.c.b));
            }
         } catch (Throwable var911) {
            var10000 = var911;
            boolean var966 = false;
            break label5687;
         }

         try {
            if (var5.containsKey(com.efs.sdk.net.a.c.s)) {
               var2.put("wl_rt", var5.get(com.efs.sdk.net.a.c.s));
            }
         } catch (Throwable var910) {
            var10000 = var910;
            boolean var967 = false;
            break label5687;
         }

         try {
            var2.put("wk_res", var4.B);
            var2.put("wk_method", var6.e);
            var2.put("wk_rc", Integer.valueOf(var6.g));
            var2.put("wl_up", Long.valueOf(var6.f));
            var2.put("wl_down", Long.valueOf(var6.i));
            var2.put("wl_total", Long.valueOf(var6.f + var6.i));
            var938 = NetManager.getReporter();
         } catch (Throwable var909) {
            var10000 = var909;
            boolean var968 = false;
            break label5687;
         }

         if (var938 != null) {
            try {
               var938.send(var2);
               com.efs.sdk.net.a.a.a().d(this.b);
               com.efs.sdk.net.a.a.a().b(this.b);
            } catch (Throwable var908) {
               var10000 = var908;
               boolean var969 = false;
               break label5687;
            }
         }

         return;
      }

      Throwable var939 = var10000;
      var939.printStackTrace();
   }

   public static Factory get() {
      return new Factory() {
         public final EventListener create(Call var1) {
            return new OkHttpListener();
         }
      };
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void callEnd(Call var1) {
      super.callEnd(var1);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "callEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.b);
               this.a();
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "callEnd net enable false.");
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label85;
         }
      }

      Throwable var14 = var10000;
      var14.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void callFailed(Call var1, IOException var2) {
      super.callFailed(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "callFailed");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.c);
               this.a();
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "callFailed net enable false.");
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            break label85;
         }
      }

      Throwable var15 = var10000;
      var15.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void callStart(Call var1) {
      super.callStart(var1);

      Throwable var10000;
      label367: {
         try {
            Log.d("NetTrace-Listener", "callStart");
            if (NetManager.getNetConfigManager() != null && NetManager.getNetConfigManager().enableTracer()) {
               this.c = true;
            }
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var10001 = false;
            break label367;
         }

         label370: {
            try {
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label370;
               }
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var64 = false;
               break label367;
            }

            try {
               this.b = String.valueOf(a.getAndIncrement());
               StringBuilder var2 = new StringBuilder("requestId is");
               var2.append(this.b);
               Log.i("NetTrace-Listener", var2.toString());
               this.a(com.efs.sdk.net.a.c.a);
               var59 = var1.request().url().toString();
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var65 = false;
               break label367;
            }

            label369: {
               c var62;
               try {
                  var62 = com.efs.sdk.net.a.a.a().c(this.b);
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var66 = false;
                  break label369;
               }

               if (var62 != null) {
                  try {
                     var62.B = var59;
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var67 = false;
                     break label369;
                  }
               }

               return;
            }

            Throwable var60 = var10000;

            try {
               var60.printStackTrace();
               return;
            } catch (Throwable var52) {
               var10000 = var52;
               boolean var68 = false;
               break label367;
            }
         }

         label338:
         try {
            Log.d("NetTrace-Listener", "callStart net enable false.");
            return;
         } catch (Throwable var53) {
            var10000 = var53;
            boolean var69 = false;
            break label338;
         }
      }

      Throwable var61 = var10000;
      var61.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void connectEnd(Call var1, InetSocketAddress var2, Proxy var3, Protocol var4) {
      super.connectEnd(var1, var2, var3, var4);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "connectEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.i);
               return;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "connectEnd net enable false.");
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var19 = false;
            break label85;
         }
      }

      Throwable var17 = var10000;
      var17.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void connectFailed(Call var1, InetSocketAddress var2, Proxy var3, Protocol var4, IOException var5) {
      super.connectFailed(var1, var2, var3, var4, var5);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "connectFailed");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.j);
               this.a();
               return;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var19 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "connectFailed net enable false.");
            return;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var20 = false;
            break label85;
         }
      }

      Throwable var18 = var10000;
      var18.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void connectStart(Call var1, InetSocketAddress var2, Proxy var3) {
      super.connectStart(var1, var2, var3);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "connectStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.f);
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "connectStart net enable false.");
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            break label85;
         }
      }

      Throwable var16 = var10000;
      var16.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void dnsEnd(Call var1, String var2, List<InetAddress> var3) {
      super.dnsEnd(var1, var2, var3);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "dnsEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.e);
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "dnsEnd net enable false.");
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            break label85;
         }
      }

      Throwable var16 = var10000;
      var16.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void dnsStart(Call var1, String var2) {
      super.dnsStart(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "dnsStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.d);
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "dnsStart net enable false.");
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            break label85;
         }
      }

      Throwable var15 = var10000;
      var15.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void requestBodyEnd(Call var1, long var2) {
      super.requestBodyEnd(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "requestBodyEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.n);
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "requestBodyEnd net enable false.");
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            break label85;
         }
      }

      Throwable var16 = var10000;
      var16.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void requestBodyStart(Call var1) {
      super.requestBodyStart(var1);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "requestBodyStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.m);
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "requestBodyStart net enable false.");
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label85;
         }
      }

      Throwable var14 = var10000;
      var14.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void requestHeadersEnd(Call var1, Request var2) {
      super.requestHeadersEnd(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "requestHeadersEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.l);
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "requestHeadersEnd net enable false.");
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            break label85;
         }
      }

      Throwable var15 = var10000;
      var15.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void requestHeadersStart(Call var1) {
      super.requestHeadersStart(var1);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "requestHeadersStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.k);
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "requestHeadersStart net enable false.");
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label85;
         }
      }

      Throwable var14 = var10000;
      var14.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void responseBodyEnd(Call var1, long var2) {
      super.responseBodyEnd(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "responseBodyEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.r);
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "responseBodyEnd net enable false.");
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            break label85;
         }
      }

      Throwable var16 = var10000;
      var16.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void responseBodyStart(Call var1) {
      super.responseBodyStart(var1);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "responseBodyStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.q);
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "responseBodyStart net enable false.");
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label85;
         }
      }

      Throwable var14 = var10000;
      var14.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void responseHeadersEnd(Call var1, Response var2) {
      super.responseHeadersEnd(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "responseHeadersEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.p);
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "responseHeadersEnd net enable false.");
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            break label85;
         }
      }

      Throwable var15 = var10000;
      var15.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void responseHeadersStart(Call var1) {
      super.responseHeadersStart(var1);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "responseHeadersStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.o);
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "responseHeadersStart net enable false.");
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label85;
         }
      }

      Throwable var14 = var10000;
      var14.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void secureConnectEnd(Call var1, Handshake var2) {
      super.secureConnectEnd(var1, var2);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "secureConnectEnd");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.h);
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "secureConnectEnd net enable false.");
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            break label85;
         }
      }

      Throwable var15 = var10000;
      var15.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void secureConnectStart(Call var1) {
      super.secureConnectStart(var1);

      Throwable var10000;
      label97: {
         label101: {
            try {
               Log.d("NetTrace-Listener", "secureConnectStart");
               if (!this.c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  break label101;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label97;
            }

            try {
               this.a(com.efs.sdk.net.a.c.g);
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label97;
            }
         }

         label85:
         try {
            Log.d("NetTrace-Listener", "secureConnectStart net enable false.");
            return;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label85;
         }
      }

      Throwable var14 = var10000;
      var14.printStackTrace();
   }
}
