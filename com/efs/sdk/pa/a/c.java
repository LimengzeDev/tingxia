package com.efs.sdk.pa.a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.pa.PA;
import com.efs.sdk.pa.PAANRListener;
import com.efs.sdk.pa.PAMsgListener;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

public final class c implements PA {
   private boolean a;
   private Looper b = Looper.myLooper();
   private e c;
   private f d;
   private a e;
   private b f = new b();
   private g g = new g();
   private boolean h;
   private boolean i;

   public c(boolean var1) {
      this.i = var1;
   }

   @Override
   public final void enableDumpToFile(String var1) {
      f var4 = this.d;
      if (var4 != null && var1 != null && var1.trim().length() != 0) {
         var4.c = var1;
         if (var4.d == null) {
            Object var3 = null;

            label30: {
               FileOutputStream var2;
               try {
                  var2 = new FileOutputStream(var1);
               } catch (Exception var7) {
                  var8 = (FileOutputStream)var3;
                  break label30;
               }

               try {
                  BufferedOutputStream var9 = new BufferedOutputStream(var2);
                  var4.d = var9;
                  return;
               } catch (Exception var6) {
                  var8 = var2;
               }
            }

            if (var8 != null) {
               try {
                  var8.close();
               } catch (Exception var5) {
               }
            }
         }
      }
   }

   @Override
   public final void enableLog(boolean var1) {
      this.a = var1;
      this.f.b = var1;
      this.g.b = var1;
      f var2 = this.d;
      if (var2 != null) {
         var2.b = var1;
      }
   }

   @Override
   public final int endCalFPS(String var1) {
      if (!this.h) {
         return -1;
      } else {
         b var6 = this.f;
         byte var5 = 0;
         int var3 = 0;
         int var4 = var5;
         if (var1 != null) {
            if (var1.trim().length() == 0) {
               var4 = var5;
            } else {
               b.a var7 = var6.a.get(var1);
               if (var7 == null) {
                  return 0;
               }

               if (var7.d != null && var7.c != null) {
                  var7.d.getViewTreeObserver().removeOnPreDrawListener(var7.c);
               }

               var6.a.remove(var1);
               float var2 = (float)(System.currentTimeMillis() - var7.a) / 1000.0F;
               var4 = (int)((float)var7.b / var2);
               if (var4 > 0) {
                  var3 = var4;
               }

               var4 = var3;
               if (var6.b) {
                  StringBuilder var9 = new StringBuilder("key=");
                  var9.append(var1);
                  var9.append(",fps=");
                  var9.append(var3);
                  Log.e("PerformanceAnalyze", var9.toString());
                  var4 = var3;
               }
            }
         }

         return var4;
      }
   }

   @Override
   public final long endCalTime(String var1) {
      if (!this.h) {
         return -1L;
      } else {
         g var6 = this.g;
         long var4 = 0L;
         long var2 = var4;
         if (var1 != null) {
            if (var1.trim().length() == 0) {
               var2 = var4;
            } else {
               g.a var7 = var6.a.get(var1);
               if (var7 == null) {
                  return 0L;
               }

               var6.a.remove(var1);
               var4 = System.currentTimeMillis() - var7.a;
               var2 = var4;
               if (var6.b) {
                  StringBuilder var9 = new StringBuilder("key=");
                  var9.append(var1);
                  var9.append(",consumeTime=");
                  var9.append(var4);
                  Log.e("PerformanceAnalyze", var9.toString());
                  var2 = var4;
               }
            }
         }

         return var2;
      }
   }

   @Override
   public final void registerPAANRListener(Context var1, PAANRListener var2) {
      this.registerPAANRListener(var1, var2, 2000L);
   }

   @Override
   public final void registerPAANRListener(Context var1, PAANRListener var2, long var3) {
      this.registerPAANRListener(var1, var2, var3, Looper.getMainLooper().getThread());
   }

   @Override
   public final void registerPAANRListener(Context var1, PAANRListener var2, long var3, Thread var5) {
      if (this.e == null) {
         if (var5 != null) {
            this.e = new a((Application)var1.getApplicationContext(), var3);
         } else {
            this.e = new a((Application)var1.getApplicationContext(), var3, false);
         }
      }

      this.e.h = var2;
   }

   @Override
   public final void registerPAMsgListener(PAMsgListener var1) {
      if (this.c == null) {
         this.c = new e();
      }

      this.b.setMessageLogging(this.c);
      if (this.d == null) {
         this.d = new f();
      }

      this.d.b = this.a;
      this.d.a = var1;
      e var3 = this.c;
      f var2 = this.d;
      var3.a.add(var2);
   }

   @Override
   public final void start() {
      if (this.i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
         this.h = true;
         e var1 = this.c;
         if (var1 != null) {
            this.b.setMessageLogging(var1);
         }

         a var2 = this.e;
         if (var2 != null && var2.f) {
            var2.f = false;
            var2.g.post(var2.m);
            var2.j = SystemClock.uptimeMillis();
         }
      }
   }

   @Override
   public final void startCalFPS(String var1, View var2) {
      if (this.h) {
         b var4 = this.f;
         if (var1 != null && var1.trim().length() != 0 && var2 != null && var4.a.get(var1) == null) {
            b.a var3 = new b.a((byte)0);
            if (var2 != null) {
               var3.d = var2;
               OnPreDrawListener var5 = new OnPreDrawListener(var3) {
                  final b.a a;

                  {
                     this.a = var1;
                  }

                  public final boolean onPreDraw() {
                     b.a var1 = this.a;
                     var1.b++;
                     return true;
                  }
               };
               var3.c = var5;
               var3.d.getViewTreeObserver().addOnPreDrawListener(var5);
               var3.a = System.currentTimeMillis();
            }

            var4.a.put(var1, var3);
         }
      }
   }

   @Override
   public final void startCalTime(String var1) {
      if (this.h) {
         g var3 = this.g;
         if (var1 != null && var1.trim().length() != 0 && var3.a.get(var1) == null) {
            g.a var2 = new g.a((byte)0);
            var2.a = System.currentTimeMillis();
            var3.a.put(var1, var2);
         }
      }
   }

   @Override
   public final void stop() {
      this.h = false;
      this.b.setMessageLogging(null);
      a var1 = this.e;
      if (var1 != null) {
         var1.f = true;
         var1.g.removeCallbacksAndMessages(null);
         var1.a = true;
      }
   }

   @Override
   public final void unRegisterPAMsgListener() {
      f var1 = this.d;
      if (var1 != null) {
         var1.a = null;
      }

      e var3 = this.c;
      if (var3 != null) {
         f var2 = this.d;
         var3.a.remove(var2);
      }
   }

   @Override
   public final void unregisterPAANRListener() {
   }
}
