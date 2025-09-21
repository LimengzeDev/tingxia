package com.efs.sdk.net;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import java.util.Map;
import java.util.Random;

public class NetConfigManager {
   private final String a = "NetConfigManager";
   private final int b = 0;
   private EfsReporter c;
   private int d = 0;
   private int e;
   private boolean f = false;
   private Context g;

   public NetConfigManager(Context var1, EfsReporter var2) {
      var1 = var1.getApplicationContext();
      this.g = var1;
      this.c = var2;
      SharedPreferences var12 = var1.getSharedPreferences("net_launch", 0);
      if (var12 != null) {
         this.e = var12.getInt("apm_netperf_sampling_rate_last", 0);
      }

      SharedPreferences var13 = this.g.getSharedPreferences("net_launch", 0);
      int var3;
      if (var13 != null) {
         var3 = var13.getInt("apm_netperf_sampling_rate", -1);
      } else {
         var3 = -1;
      }

      var2 = this.c;
      IConfigCallback var14 = new IConfigCallback(this) {
         final NetConfigManager a;

         {
            this.a = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public final void onChange(Map<String, Object> var1) {
            Throwable var10000;
            label138: {
               try {
                  var23 = var1.get("apm_netperf_sampling_rate");
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label138;
               }

               if (var23 == null) {
                  return;
               }

               SharedPreferences var2;
               try {
                  var2 = this.a.g.getSharedPreferences("net_launch", 0);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label138;
               }

               if (var2 == null) {
                  return;
               }

               try {
                  var25 = var2.edit();
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var27 = false;
                  break label138;
               }

               if (var25 == null) {
                  return;
               }

               label123:
               try {
                  var25.putInt("apm_netperf_sampling_rate", Integer.parseInt(var23.toString()));
                  var25.commit();
                  return;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var28 = false;
                  break label123;
               }
            }

            Throwable var24 = var10000;
            var24.printStackTrace();
         }
      };
      var2.getAllSdkConfig(new String[]{"apm_netperf_sampling_rate"}, var14);
      if (var3 != -1) {
         this.d = var3;
      }

      SharedPreferences var15 = this.g.getSharedPreferences("net_launch", 0);
      long var5;
      if (var15 != null) {
         var5 = var15.getLong("03f870871950c148387b251894ed3e88", 0L);
      } else {
         var5 = 0L;
      }

      boolean var7;
      if (var15 != null) {
         var7 = var15.getBoolean("8f2f54c08600aa25915617fa1371441b", false);
      } else {
         var7 = false;
      }

      boolean var29;
      label111: {
         var3 = this.d;
         boolean var9 = true;
         var29 = true;
         if (var3 == 0) {
            if (var7 && var15 != null) {
               Editor var24 = var15.edit();
               if (var24 != null) {
                  var24.putBoolean("8f2f54c08600aa25915617fa1371441b", false);
                  var24.commit();
               }
            }

            if (var5 != 0L && var15 != null) {
               Editor var17 = var15.edit();
               if (var17 != null) {
                  var17.putLong("03f870871950c148387b251894ed3e88", 0L);
                  var17.commit();
               }
            }
         } else {
            boolean var26;
            if (var3 != this.e) {
               var26 = true;
            } else {
               var26 = false;
            }

            int var4 = this.d;
            Long var16 = System.currentTimeMillis();
            Long var21 = var16 - Long.valueOf(var5);
            if (var7 && var21 < 86400000L && !var26) {
               Log.d("NetConfigManager", " check in allready");
               var29 = var9;
               break label111;
            }

            if (var21 >= 86400000L || var26) {
               if (var4 == 0 || var4 != 100 && new Random().nextInt(100) > var4) {
                  var26 = false;
               } else {
                  var26 = true;
               }

               if (var26) {
                  Log.d("NetConfigManager", "random check in");
                  var7 = var29;
               } else {
                  Log.d("NetConfigManager", "random not check in!");
                  var7 = false;
               }

               SharedPreferences var22 = this.g.getSharedPreferences("net_launch", 0);
               if (var22 != null) {
                  Editor var10 = var22.edit();
                  if (var10 != null) {
                     var10.putBoolean("8f2f54c08600aa25915617fa1371441b", var7);
                     var10.commit();
                  }
               }

               var29 = var7;
               if (var22 != null) {
                  Editor var23 = var22.edit();
                  var29 = var7;
                  if (var23 != null) {
                     var23.putLong("03f870871950c148387b251894ed3e88", var16);
                     var23.commit();
                     var29 = var7;
                  }
               }
               break label111;
            }

            Log.d("NetConfigManager", "un repeat check in 24 hour!");
         }

         var29 = false;
      }

      this.f = var29;
      SharedPreferences var18 = this.g.getSharedPreferences("net_launch", 0);
      if (var18 != null) {
         Editor var19 = var18.edit();
         if (var19 != null) {
            var19.putInt("apm_netperf_sampling_rate_last", this.d);
            var19.commit();
         }
      }
   }

   public boolean enableTracer() {
      return this.f;
   }
}
