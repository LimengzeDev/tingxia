package com.efs.sdk.launch;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.observer.IConfigCallback;
import java.util.Map;
import java.util.Random;

public class LaunchConfigManager {
   private final String a = "LaunchConfigManager";
   private final int b = 0;
   private EfsReporter c;
   private int d = 100;
   private int e;
   private boolean f = false;
   private Context g;

   public LaunchConfigManager(Context var1, EfsReporter var2) {
      var1 = var1.getApplicationContext();
      this.g = var1;
      this.c = var2;
      SharedPreferences var12 = var1.getSharedPreferences("efs_launch", 0);
      if (var12 != null) {
         this.e = var12.getInt("apm_startperf_sampling_rate_last", 0);
      }

      SharedPreferences var13 = this.g.getSharedPreferences("efs_launch", 0);
      int var3;
      if (var13 != null) {
         var3 = var13.getInt("apm_startperf_sampling_rate", -1);
      } else {
         var3 = -1;
      }

      var2 = this.c;
      IConfigCallback var14 = new IConfigCallback(this) {
         final LaunchConfigManager a;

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
                  var23 = var1.get("apm_startperf_sampling_rate");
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
                  var2 = this.a.g.getSharedPreferences("efs_launch", 0);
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
                  var25.putInt("apm_startperf_sampling_rate", Integer.parseInt(var23.toString()));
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
      var2.getAllSdkConfig(new String[]{"apm_startperf_sampling_rate"}, var14);
      if (var3 != -1) {
         this.d = var3;
      }

      SharedPreferences var21 = this.g.getSharedPreferences("efs_launch", 0);
      long var5;
      if (var21 != null) {
         var5 = var21.getLong("03f870871950c148387b251894ed3e88", 0L);
      } else {
         var5 = 0L;
      }

      boolean var7;
      if (var21 != null) {
         var7 = var21.getBoolean("8f2f54c08600aa25915617fa1371441b", false);
      } else {
         var7 = false;
      }

      label121: {
         var3 = this.d;
         boolean var8 = true;
         boolean var9 = true;
         if (var3 == 0) {
            if (var7 && var21 != null) {
               Editor var16 = var21.edit();
               if (var16 != null) {
                  var16.putBoolean("8f2f54c08600aa25915617fa1371441b", false);
                  var16.commit();
               }
            }

            if (var5 != 0L && var21 != null) {
               Editor var17 = var21.edit();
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
            Long var15 = System.currentTimeMillis();
            Long var22 = var15 - Long.valueOf(var5);
            if (var7 && var22 < 86400000L && !var26) {
               var7 = var8;
               if (LaunchManager.isDebug) {
                  Log.d("LaunchConfigManager", " check in allready");
                  var7 = var8;
               }
               break label121;
            }

            if (var22 >= 86400000L || var26) {
               if (var4 == 0 || var4 != 100 && new Random().nextInt(100) > var4) {
                  var26 = false;
               } else {
                  var26 = true;
               }

               if (var26) {
                  var8 = var9;
                  if (LaunchManager.isDebug) {
                     Log.d("LaunchConfigManager", "random check in");
                     var8 = var9;
                  }
               } else {
                  if (LaunchManager.isDebug) {
                     Log.d("LaunchConfigManager", "random not check in!");
                  }

                  var8 = false;
               }

               SharedPreferences var10 = this.g.getSharedPreferences("efs_launch", 0);
               if (var10 != null) {
                  Editor var23 = var10.edit();
                  if (var23 != null) {
                     var23.putBoolean("8f2f54c08600aa25915617fa1371441b", var8);
                     var23.commit();
                  }
               }

               var7 = var8;
               if (var10 != null) {
                  Editor var24 = var10.edit();
                  var7 = var8;
                  if (var24 != null) {
                     var24.putLong("03f870871950c148387b251894ed3e88", var15);
                     var24.commit();
                     var7 = var8;
                  }
               }
               break label121;
            }

            if (LaunchManager.isDebug) {
               Log.d("LaunchConfigManager", "un repeat check in 24 hour!");
            }
         }

         var7 = false;
      }

      this.f = var7;
      SharedPreferences var18 = this.g.getSharedPreferences("efs_launch", 0);
      if (var18 != null) {
         Editor var19 = var18.edit();
         if (var19 != null) {
            var19.putInt("apm_startperf_sampling_rate_last", this.d);
            var19.commit();
         }
      }
   }

   public boolean enableTracer() {
      return this.f;
   }
}
