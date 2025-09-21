package com.efs.sdk.memoryinfo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.observer.IConfigCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

final class d implements UMMemoryMonitorApi {
   private boolean A;
   private boolean u;
   private boolean v = true;
   private b w;
   private WeakReference<Activity> x;
   private boolean y;
   private int z;

   @Override
   public final String getCurrentActivity() {
      WeakReference var1 = this.x;
      if (var1 == null) {
         return "";
      } else {
         Activity var2 = (Activity)var1.get();
         return var2 == null ? "" : var2.getClass().getName();
      }
   }

   @Override
   public final boolean isEnable() {
      if (!this.v) {
         return false;
      } else {
         b var1 = this.w;
         return var1 != null && var1.b;
      }
   }

   @Override
   public final boolean isForeground() {
      return this.y;
   }

   @Override
   public final void onActivityResumed(Activity var1) {
      if (this.v) {
         this.x = new WeakReference<>(var1);
      }
   }

   @Override
   public final void onActivityStarted(Activity var1) {
      if (this.v) {
         if (var1 != null) {
            if (this.A) {
               this.A = false;
            } else {
               int var2 = this.z + 1;
               this.z = var2;
               if (var2 == 1) {
                  this.y = true;
               }
            }
         }
      }
   }

   @Override
   public final void onActivityStopped(Activity var1) {
      if (this.v) {
         if (var1 != null) {
            if (var1.isChangingConfigurations()) {
               this.A = true;
            } else {
               int var2 = this.z - 1;
               this.z = var2;
               if (var2 == 0) {
                  this.y = false;
               }
            }
         }
      }
   }

   @Override
   public final void setEnable(boolean var1) {
      this.v = var1;
   }

   @Override
   public final void start(Context var1, EfsReporter var2) {
      if (this.v || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
         if (!this.u) {
            this.u = true;
            b var4 = new b(var1, var2);
            this.w = var4;
            EfsReporter var3 = var4.a;
            IConfigCallback var5 = new IConfigCallback(var4) {
               final b c;

               {
                  this.c = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void onChange(Map<String, Object> var1) {
                  Throwable var10000;
                  label464: {
                     try {
                        if (this.c.b) {
                           return;
                        }
                     } catch (Throwable var76) {
                        var10000 = var76;
                        boolean var10001 = false;
                        break label464;
                     }

                     Object var4;
                     try {
                        var4 = (HandlerThread)var1.get("apm_memperf_sampling_rate");
                     } catch (Throwable var75) {
                        var10000 = var75;
                        boolean var86 = false;
                        break label464;
                     }

                     if (var4 == null) {
                        return;
                     }

                     int var2;
                     try {
                        var2 = Integer.parseInt(var4.toString());
                     } catch (Throwable var74) {
                        var10000 = var74;
                        boolean var87 = false;
                        break label464;
                     }

                     label447: {
                        label446: {
                           if (var2 != 0) {
                              if (var2 == 100) {
                                 break label446;
                              }

                              try {
                                 var4 = new Random();
                                 if (var4.nextInt(100) <= var2) {
                                    break label446;
                                 }
                              } catch (Throwable var73) {
                                 var10000 = var73;
                                 boolean var88 = false;
                                 break label464;
                              }
                           }

                           var80 = false;
                           break label447;
                        }

                        var80 = true;
                     }

                     if (!var80) {
                        try {
                           if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                              return;
                           }
                        } catch (Throwable var72) {
                           var10000 = var72;
                           boolean var89 = false;
                           break label464;
                        }
                     }

                     try {
                        var4 = var1.get("apm_memperf_collect_interval");
                     } catch (Throwable var71) {
                        var10000 = var71;
                        boolean var90 = false;
                        break label464;
                     }

                     if (var4 == null) {
                        return;
                     }

                     try {
                        var77 = var1.get("apm_memperf_collect_max_period_sec");
                     } catch (Throwable var70) {
                        var10000 = var70;
                        boolean var91 = false;
                        break label464;
                     }

                     if (var77 == null) {
                        return;
                     }

                     label423:
                     try {
                        var2 = Integer.parseInt(var4.toString());
                        int var3 = Integer.parseInt(var77.toString());
                        var4 = new HandlerThread("mem-info");
                        var4.start();
                        Handler var79 = new Handler(this, var4.getLooper(), var4) {
                           final HandlerThread d;
                           final <unrepresentable> e;

                           {
                              super(var2);
                              this.e = var1;
                              this.d = var3;
                           }

                           public final void handleMessage(Message var1) {
                              super.handleMessage(var1);
                              if (var1.what == 1) {
                                 try {
                                    this.d.quit();
                                 } finally {
                                    return;
                                 }
                              }
                           }
                        };
                        Runnable var85 = new Runnable(this, var79, var2, var3) {
                           final <unrepresentable> e;
                           final Handler f;
                           final int g;
                           final int h;

                           {
                              this.e = var1;
                              this.f = var2;
                              this.g = var3;
                              this.h = var4;
                           }

                           @Override
                           public final void run() {
                              try {
                                 String var5 = UUID.randomUUID().toString();
                                 int var1 = Process.myPid();
                                 StringBuilder var6 = new StringBuilder();
                                 var6.append(var1);
                                 var6.append(var5);
                                 String var9 = UMUtils.MD5(var6.toString()).toLowerCase();
                                 b var14 = this.e.c;
                                 Handler var7 = this.f;
                                 var1 = this.g;
                                 int var2 = this.h;
                                 e var8 = new e(var14.mContext, var14.a);
                                 long var3 = SystemClock.elapsedRealtime();
                                 Runnable var13 = new Runnable(var14, var3, var2, var7, var8, var9, var1) {
                                    final b c;
                                    final Handler f;
                                    final long i;
                                    final int j;
                                    final e k;
                                    final String l;
                                    final int m;

                                    {
                                       this.c = var1;
                                       this.i = var2;
                                       this.j = var4;
                                       this.f = var5;
                                       this.k = var6;
                                       this.l = var7;
                                       this.m = var8;
                                    }

                                    // $VF: Could not inline inconsistent finally blocks
                                    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                                    @Override
                                    public final void run() {
                                       if (SystemClock.elapsedRealtime() - this.i > (long)(this.j * 1000)) {
                                          this.f.sendEmptyMessage(1);
                                       } else {
                                          label22:
                                          try {
                                             b.a(this.c, this.k, this.l);
                                          } catch (Throwable var3) {
                                             f.a("collect ", var3);
                                             break label22;
                                          }

                                          this.f.postDelayed(this, (long)(this.m * 1000));
                                       }
                                    }
                                 };
                                 var7.post(var13);
                              } finally {
                                 this.f.sendEmptyMessage(1);
                                 return;
                              }
                           }
                        };
                        var79.post(var85);
                        this.c.b = true;
                        return;
                     } catch (Throwable var69) {
                        var10000 = var69;
                        boolean var92 = false;
                        break label423;
                     }
                  }

                  Throwable var78 = var10000;
                  f.a("collect ", var78);
               }
            };
            var3.getAllSdkConfig(new String[]{"apm_memperf_sampling_rate", "apm_memperf_collect_interval", "apm_memperf_collect_max_period_sec"}, var5);
         }
      }
   }
}
