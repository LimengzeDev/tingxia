package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler;
import java.util.HashMap;
import java.util.Map;

public final class bd implements NativeExceptionHandler {
   private final Context a;
   private final as b;
   private final aa c;
   private final ac d;

   public bd(Context var1, aa var2, as var3, ac var4) {
      this.a = var1;
      this.b = var3;
      this.c = var2;
      this.d = var4;
   }

   private static Map<String, String> a(String[] var0) {
      int var1;
      if (var0 == null) {
         var1 = 1;
      } else {
         var1 = var0.length;
      }

      HashMap var2 = new HashMap(var1);
      if (var0 != null) {
         for (int var5 = 0; var5 < var0.length; var5++) {
            String var3 = var0[var5];
            if (var3 != null) {
               al.a("Extra message[%d]: %s", var5, var3);
               String[] var4 = var3.split("=");
               if (var4.length == 2) {
                  var2.put(var4[0], var4[1]);
               } else {
                  al.d("bad extraMsg %s", var3);
               }
            }
         }
      } else {
         al.c("not found extraMsg");
      }

      return var2;
   }

   @Override
   public final boolean getAndUpdateAnrState() {
      if (ay.a() == null) {
         return false;
      } else {
         ay var2 = ay.a();
         if (var2.a.get()) {
            al.c("anr is processing, return");
            return false;
         } else {
            ActivityManager var3 = var2.b;
            boolean var1;
            if (!z.a(var3) && az.a(var3, 0L) != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (!var1) {
               al.c("proc is not in anr, wait next check");
               return false;
            } else {
               return var2.a(System.currentTimeMillis()) ? false : var2.a(true);
            }
         }
      }
   }

   @Override
   public final void handleNativeException(
      int var1,
      int var2,
      long var3,
      long var5,
      String var7,
      String var8,
      String var9,
      String var10,
      int var11,
      String var12,
      int var13,
      int var14,
      int var15,
      String var16,
      String var17
   ) {
      al.a("Native Crash Happen v1");
      this.handleNativeException2(var1, var2, var3, var5, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void handleNativeException2(
      int var1,
      int var2,
      long var3,
      long var5,
      String var7,
      String var8,
      String var9,
      String var10,
      int var11,
      String var12,
      int var13,
      int var14,
      int var15,
      String var16,
      String var17,
      String[] var18
   ) {
      label3383: {
         boolean var19;
         String var22;
         String var23;
         String var24;
         String var647;
         label3379: {
            label3378: {
               Throwable var10000;
               label3389: {
                  al.a("Native Crash Happen v2");
                  if (var11 > 0) {
                     try {
                        StringBuilder var644 = new StringBuilder();
                        var644.append(var7);
                        var644.append("(");
                        var644.append(var12);
                        var644.append(")");
                        var16 = var644.toString();
                     } catch (Throwable var624) {
                        var10000 = var624;
                        boolean var10001 = false;
                        break label3389;
                     }
                  } else {
                     var16 = var7;
                  }

                  try {
                     var22 = be.a(var9);
                     var627 = a(var18);
                     var9 = (String)var627.get("HasPendingException");
                  } catch (Throwable var623) {
                     var10000 = var623;
                     boolean var651 = false;
                     break label3389;
                  }

                  label3368: {
                     label3367: {
                        if (var9 != null) {
                           try {
                              if (var9.equals("true")) {
                                 al.a("Native crash happened with a Java pending exception.");
                                 break label3367;
                              }
                           } catch (Throwable var622) {
                              var10000 = var622;
                              boolean var652 = false;
                              break label3389;
                           }
                        }

                        var19 = false;
                        break label3368;
                     }

                     var19 = true;
                  }

                  try {
                     var636 = this.c;
                     var18 = (String)var627.get("ExceptionProcessName");
                  } catch (Throwable var621) {
                     var10000 = var621;
                     boolean var653 = false;
                     break label3389;
                  }

                  label3393: {
                     label3348:
                     if (var18 != null) {
                        try {
                           if (var18.length() == 0) {
                              break label3348;
                           }
                        } catch (Throwable var620) {
                           var10000 = var620;
                           boolean var654 = false;
                           break label3389;
                        }

                        try {
                           al.c("Name of crash process: %s", var18);
                           break label3393;
                        } catch (Throwable var619) {
                           var10000 = var619;
                           boolean var655 = false;
                           break label3389;
                        }
                     }

                     try {
                        var18 = var636.d;
                     } catch (Throwable var618) {
                        var10000 = var618;
                        boolean var656 = false;
                        break label3389;
                     }
                  }

                  label3339: {
                     try {
                        var9 = (String)var627.get("ExceptionThreadName");
                        al.c("crash thread name:%s tid:%s", var9, var2);
                        if (TextUtils.isEmpty(var9)) {
                           Thread var638 = Thread.currentThread();
                           StringBuilder var648 = new StringBuilder();
                           var648.append(var638.getName());
                           var648.append("(");
                           var648.append(var2);
                           var648.append(")");
                           var647 = var648.toString();
                           break label3339;
                        }
                     } catch (Throwable var617) {
                        var10000 = var617;
                        boolean var657 = false;
                        break label3389;
                     }

                     try {
                        StringBuilder var21 = new StringBuilder();
                        var21.append(var9);
                        var21.append("(");
                        var21.append(var2);
                        var21.append(")");
                        var647 = var21.toString();
                     } catch (Throwable var616) {
                        var10000 = var616;
                        boolean var658 = false;
                        break label3389;
                     }
                  }

                  try {
                     var5 /= 1000L;
                     var23 = (String)var627.get("SysLogPath");
                     var24 = (String)var627.get("JniLogPath");
                     if (!this.d.b()) {
                        al.d("no remote but still store!");
                     }
                  } catch (Throwable var615) {
                     var10000 = var615;
                     boolean var659 = false;
                     break label3389;
                  }

                  boolean var20;
                  try {
                     var20 = this.d.c().f;
                  } catch (Throwable var614) {
                     var10000 = var614;
                     boolean var660 = false;
                     break label3389;
                  }

                  if (!var20) {
                     try {
                        if (this.d.b()) {
                           al.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!");
                           var7 = ap.a();
                           StringBuilder var642 = new StringBuilder();
                           var642.append(var16);
                           var642.append("\n");
                           var642.append(var8);
                           var642.append("\n");
                           var642.append(var22);
                           as.a("NATIVE_CRASH", var7, var18, var647, var642.toString(), null);
                           ap.c(var10);
                           return;
                        }
                     } catch (Throwable var613) {
                        var10000 = var613;
                        boolean var661 = false;
                        break label3389;
                     }
                  }

                  if (var11 > 0) {
                     var12 = "KERNEL";
                  }

                  var7 = "UNKNOWN";
                  var9 = var7;
                  if (var11 > 0) {
                     break label3378;
                  }

                  if (var13 > 0) {
                     try {
                        var7 = z.a(var13);
                     } catch (Throwable var612) {
                        var10000 = var612;
                        boolean var662 = false;
                        break label3389;
                     }
                  }

                  var9 = var7;

                  label3314:
                  try {
                     if (!var7.equals(String.valueOf(var13))) {
                        StringBuilder var640 = new StringBuilder();
                        var640.append(var7);
                        var640.append("(");
                        var640.append(var13);
                        var640.append(")");
                        var7 = var640.toString();
                        break label3379;
                     }
                     break label3378;
                  } catch (Throwable var611) {
                     var10000 = var611;
                     boolean var663 = false;
                     break label3314;
                  }
               }

               var629 = var10000;
               break label3383;
            }

            var7 = var9;
         }

         Throwable var649;
         label3305: {
            try {
               var641 = this.packageCrashDatas(
                  var18, var647, var5 + var3 * 1000L, var16, var8, var22, var12, var7, var10, var23, var24, var17, null, null, true, var19
               );
            } catch (Throwable var610) {
               var649 = var610;
               boolean var664 = false;
               break label3305;
            }

            if (var641 == null) {
               label3272:
               try {
                  al.e("pkg crash datas fail!");
                  return;
               } catch (Throwable var601) {
                  var649 = var601;
                  boolean var665 = false;
                  break label3272;
               }
            } else {
               label3387: {
                  try {
                     var10 = ap.a();
                     StringBuilder var631 = new StringBuilder();
                     var631.append(var16);
                     var631.append("\n");
                     var631.append(var8);
                     var631.append("\n");
                     var631.append(var22);
                     as.a("NATIVE_CRASH", var10, var18, var647, var631.toString(), var641);
                  } catch (Throwable var609) {
                     var649 = var609;
                     boolean var666 = false;
                     break label3387;
                  }

                  label3388: {
                     try {
                        var632 = this.b;
                     } catch (Throwable var607) {
                        var649 = var607;
                        boolean var667 = false;
                        break label3388;
                     }

                     if (var632 == null) {
                        label3274:
                        try {
                           al.d("crashHandler is null. Won't upload native crash.");
                           return;
                        } catch (Throwable var602) {
                           var649 = var602;
                           boolean var673 = false;
                           break label3274;
                        }
                     } else {
                        label3392: {
                           label3294: {
                              label3293: {
                                 try {
                                    if (!var632.a(var641, true)) {
                                       break label3293;
                                    }
                                 } catch (Throwable var608) {
                                    var649 = var608;
                                    boolean var668 = false;
                                    break label3392;
                                 }

                                 var625 = false;
                                 break label3294;
                              }

                              var625 = true;
                           }

                           var7 = null;

                           try {
                              if (NativeCrashHandler.getInstance() != null) {
                                 var7 = NativeCrashHandler.getDumpFilePath();
                              }
                           } catch (Throwable var606) {
                              var649 = var606;
                              boolean var669 = false;
                              break label3392;
                           }

                           try {
                              be.a(true, var7);
                           } catch (Throwable var605) {
                              var649 = var605;
                              boolean var670 = false;
                              break label3392;
                           }

                           if (var625) {
                              try {
                                 this.b.b(var641, true);
                              } catch (Throwable var604) {
                                 var649 = var604;
                                 boolean var671 = false;
                                 break label3392;
                              }
                           }

                           label3276:
                           try {
                              this.b.a(var641);
                              at.a().t.b();
                              return;
                           } catch (Throwable var603) {
                              var649 = var603;
                              boolean var672 = false;
                              break label3276;
                           }
                        }
                     }
                  }

                  var629 = var649;
                  break label3383;
               }
            }
         }

         var629 = var649;
      }

      if (!al.a(var629)) {
         var629.printStackTrace();
      }
   }

   @Override
   public final CrashDetailBean packageCrashDatas(
      String var1,
      String var2,
      long var3,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      byte[] var14,
      Map<String, String> var15,
      boolean var16,
      boolean var17
   ) {
      var17 = at.a().i();
      if (var17) {
         al.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!");
      }

      CrashDetailBean var21 = new CrashDetailBean();
      var21.b = 1;
      var21.e = this.c.g();
      var21.f = this.c.o;
      var21.g = this.c.q();
      var21.m = this.c.f();
      var21.n = var5;
      String var20 = "";
      if (var17) {
         var5 = " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]";
      } else {
         var5 = "";
      }

      var21.o = var5;
      var21.p = var6;
      if (var7 == null) {
         var7 = var20;
      }

      var21.q = var7;
      var21.r = var3;
      var21.u = ap.c(var21.q.getBytes());
      var21.A = var1;
      var21.B = var2;
      var21.L = this.c.s();
      var21.h = this.c.p();
      var21.i = this.c.A();
      var21.v = var10;
      if (NativeCrashHandler.getInstance() != null) {
         var2 = NativeCrashHandler.getDumpFilePath();
      } else {
         var2 = null;
      }

      var5 = be.a(var2, var10);
      if (!ap.b(var5)) {
         var21.Z = var5;
      }

      var21.aa = be.b(var2);
      var21.w = be.a(var11, at.f, at.k, at.p);
      var21.x = be.a(var12, at.f, null, true);
      var21.N = var9;
      var21.O = var8;
      var21.P = var13;
      var21.F = this.c.k();
      var21.G = this.c.j();
      var21.H = this.c.l();
      var21.I = ab.b(this.a);
      var21.J = ab.g();
      var21.K = ab.h();
      if (var16) {
         var21.C = ab.j();
         var21.D = ab.f();
         var21.E = ab.l();
         var21.y = ao.a();
         var21.Q = this.c.a;
         var21.R = this.c.a();
         var21.z = ap.a(this.c.Q, at.h);
         int var18 = var21.q.indexOf("java:\n");
         if (var18 > 0) {
            int var19 = var18 + 6;
            if (var19 < var21.q.length()) {
               var2 = var21.q;
               var5 = var2.substring(var19, var2.length() - 1);
               if (var5.length() > 0 && var21.z.containsKey(var21.B)) {
                  var2 = var21.z.get(var21.B);
                  var18 = var2.indexOf(var5);
                  if (var18 > 0) {
                     var5 = var2.substring(var18);
                     var21.z.put(var21.B, var5);
                     var21.q = var21.q.substring(0, var19);
                     StringBuilder var25 = new StringBuilder();
                     var25.append(var21.q);
                     var25.append(var5);
                     var21.q = var25.toString();
                  }
               }
            }
         }

         if (var1 == null) {
            var21.A = this.c.d;
         }

         var21.U = this.c.z();
         var21.V = this.c.x;
         var21.W = this.c.t();
         var21.X = this.c.y();
      } else {
         var21.C = -1L;
         var21.D = -1L;
         var21.E = -1L;
         if (var21.w == null) {
            var21.w = "This crash occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
         }

         var21.Q = -1L;
         var21.U = -1;
         var21.V = -1;
         var21.W = var15;
         var21.X = this.c.y();
         var21.z = null;
         if (var1 == null) {
            var21.A = "unknown(record)";
         }

         if (var14 != null) {
            var21.y = var14;
         }
      }

      return var21;
   }
}
