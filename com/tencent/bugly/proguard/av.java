package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.HashMap;

public final class av implements UncaughtExceptionHandler {
   private static String h;
   private static final Object i = new Object();
   protected final Context a;
   protected final as b;
   protected final ac c;
   protected final aa d;
   protected UncaughtExceptionHandler e;
   protected UncaughtExceptionHandler f;
   protected boolean g = false;
   private int j;

   public av(Context var1, as var2, ac var3, aa var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   private static String a(Throwable var0) {
      String var1 = var0.getMessage();
      if (var1 == null) {
         return "";
      } else if (var1.length() <= 1000) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.substring(0, 1000));
         var2.append("\n[Message over limit size:1000, has been cutted!]");
         return var2.toString();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String a(Throwable var0, int var1) {
      if (var0 == null) {
         return null;
      } else {
         StringBuilder var4 = new StringBuilder();

         Throwable var10000;
         label132: {
            int var3;
            StackTraceElement[] var5;
            try {
               if (var0.getStackTrace() == null) {
                  return var4.toString();
               }

               var5 = var0.getStackTrace();
               var3 = var5.length;
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label132;
            }

            int var2 = 0;

            while (true) {
               if (var2 >= var3) {
                  return var4.toString();
               }

               StackTraceElement var18 = var5[var2];
               if (var1 > 0) {
                  try {
                     if (var4.length() >= var1) {
                        StringBuilder var20 = new StringBuilder("\n[Stack over limit size :");
                        var20.append(var1);
                        var20.append(" , has been cutted !]");
                        var4.append(var20.toString());
                        return var4.toString();
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var21 = false;
                     break;
                  }
               }

               try {
                  var4.append(var18.toString());
                  var4.append("\n");
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var22 = false;
                  break;
               }

               var2++;
            }
         }

         var0 = var10000;
         al.e("gen stack error %s", var0.toString());
         return var4.toString();
      }
   }

   private static void a(CrashDetailBean var0, Throwable var1, boolean var2) {
      String var9 = var1.getClass().getName();
      String var8 = a(var1);
      int var3 = var1.getStackTrace().length;
      boolean var4;
      if (var1.getCause() != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      al.e("stack frame :%d, has cause %b", var3, var4);
      var3 = var1.getStackTrace().length;
      String var7 = "";
      String var5;
      if (var3 > 0) {
         var5 = var1.getStackTrace()[0].toString();
      } else {
         var5 = "";
      }

      Throwable var6 = var1;

      while (var6 != null && var6.getCause() != null) {
         var6 = var6.getCause();
      }

      String var10;
      if (var6 != null && var6 != var1) {
         var0.n = var6.getClass().getName();
         var0.o = a(var6);
         if (var6.getStackTrace().length > 0) {
            var0.p = var6.getStackTrace()[0].toString();
         }

         StringBuilder var14 = new StringBuilder();
         var14.append(var9);
         var14.append(":");
         var14.append(var8);
         var14.append("\n");
         var14.append(var5);
         var14.append("\n......");
         var14.append("\nCaused by:\n");
         var14.append(var0.n);
         var14.append(":");
         var14.append(var0.o);
         var14.append("\n");
         var10 = a(var6, at.h);
         var14.append(var10);
         var0.q = var14.toString();
      } else {
         var0.n = var9;
         String var12 = var7;
         if (at.a().i()) {
            var12 = var7;
            if (var2) {
               al.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!");
               var12 = " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]";
            }
         }

         StringBuilder var13 = new StringBuilder();
         var13.append(var8);
         var13.append(var12);
         var0.o = var13.toString();
         var0.p = var5;
         var10 = a(var1, at.h);
         var0.q = var10;
      }

      var0.u = ap.c(var0.q.getBytes());
      var0.z.put(var0.B, var10);
   }

   private static boolean a(UncaughtExceptionHandler var0) {
      if (var0 == null) {
         return true;
      } else {
         String var3 = var0.getClass().getName();

         for (StackTraceElement var5 : Thread.currentThread().getStackTrace()) {
            String var6 = var5.getClassName();
            String var7 = var5.getMethodName();
            if (var3.equals(var6) && "uncaughtException".equals(var7)) {
               return false;
            }
         }

         return true;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(Thread var0) {
      Object var1 = i;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label203: {
         label208: {
            try {
               if (h != null && var0.getName().equals(h)) {
                  break label208;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var10001 = false;
               break label203;
            }

            try {
               h = var0.getName();
               // $VF: monitorexit
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var33 = false;
               break label203;
            }

            try {
               return false;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var34 = false;
               break label203;
            }
         }

         label188:
         try {
            // $VF: monitorexit
            return true;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var35 = false;
            break label188;
         }
      }

      while (true) {
         Throwable var32 = var10000;

         try {
            // $VF: monitorexit
            throw var32;
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var36 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private CrashDetailBean b(Thread var1, Throwable var2, boolean var3, String var4, byte[] var5, boolean var6) {
      if (var2 == null) {
         al.d("We can do nothing with a null throwable.");
         return null;
      } else {
         CrashDetailBean var9 = new CrashDetailBean();
         var9.r = System.currentTimeMillis();
         var9.C = ab.j();
         var9.D = ab.f();
         var9.E = ab.l();
         var9.F = this.d.k();
         var9.G = this.d.j();
         var9.H = this.d.l();
         if (!var3 && aa.B() >= 31) {
            var9.I = 0L;
         } else {
            var9.I = ab.b(this.a);
         }

         var9.J = ab.g();
         var9.K = ab.h();
         var9.y = ao.a();
         int var7;
         if (var9.y == null) {
            var7 = 0;
         } else {
            var7 = var9.y.length;
         }

         al.a("user log size:%d", var7);
         byte var43;
         if (var3) {
            var43 = 0;
         } else {
            var43 = 2;
         }

         Throwable var10000;
         label331: {
            var9.b = var43;
            var9.e = this.d.g();
            var9.f = this.d.o;
            var9.g = this.d.q();
            var9.m = this.d.f();
            var9.z = ap.a(var6, at.h);
            var9.A = this.d.d;
            StringBuilder var10 = new StringBuilder();
            var10.append(var1.getName());
            var10.append("(");
            var10.append(var1.getId());
            var10.append(")");
            var9.B = var10.toString();
            var9.L = this.d.s();
            var9.h = this.d.p();
            var9.i = this.d.A();
            var9.Q = this.d.a;
            var9.R = this.d.a();
            a(var9, var2, var3);
            if (!var3) {
               label314: {
                  label313: {
                     if (var4 != null) {
                        try {
                           if (var4.length() > 0) {
                              break label313;
                           }
                        } catch (Throwable var40) {
                           var10000 = var40;
                           boolean var10001 = false;
                           break label331;
                        }
                     }

                     var44 = false;
                     break label314;
                  }

                  var44 = true;
               }

               boolean var8;
               label306: {
                  label305: {
                     if (var5 != null) {
                        try {
                           if (var5.length > 0) {
                              break label305;
                           }
                        } catch (Throwable var39) {
                           var10000 = var39;
                           boolean var45 = false;
                           break label331;
                        }
                     }

                     var8 = false;
                     break label306;
                  }

                  var8 = true;
               }

               if (var44) {
                  try {
                     HashMap var41 = new HashMap(1);
                     var9.S = var41;
                     var9.S.put("UserData", var4);
                  } catch (Throwable var38) {
                     var10000 = var38;
                     boolean var46 = false;
                     break label331;
                  }
               }

               if (var8) {
                  try {
                     var9.Y = var5;
                  } catch (Throwable var37) {
                     var10000 = var37;
                     boolean var47 = false;
                     break label331;
                  }
               }
            }

            label290:
            try {
               var9.U = this.d.z();
               var9.V = this.d.x;
               var9.W = this.d.t();
               var9.X = this.d.y();
               return var9;
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var48 = false;
               break label290;
            }
         }

         Throwable var42 = var10000;
         al.e("handle crash error %s", var42.toString());
         return var9;
      }
   }

   private static void c() {
      al.e("current process die");
      Process.killProcess(Process.myPid());
      System.exit(1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a() {
      synchronized (this){} // $VF: monitorenter 

      label297: {
         Throwable var10000;
         label301: {
            try {
               if (this.j >= 10) {
                  al.a("java crash handler over %d, no need set.", 10);
                  break label297;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label301;
            }

            UncaughtExceptionHandler var2;
            try {
               this.g = true;
               var2 = Thread.getDefaultUncaughtExceptionHandler();
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var46 = false;
               break label301;
            }

            label285:
            if (var2 != null) {
               boolean var1;
               try {
                  var1 = this.getClass().getName().equals(var2.getClass().getName());
               } catch (Throwable var41) {
                  var10000 = var41;
                  boolean var47 = false;
                  break label301;
               }

               if (var1) {
                  // $VF: monitorexit
                  return;
               }

               try {
                  if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(var2.getClass().getName())) {
                     al.a("backup system java handler: %s", var2.toString());
                     this.f = var2;
                     this.e = var2;
                     break label285;
                  }
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var48 = false;
                  break label301;
               }

               try {
                  al.a("backup java handler: %s", var2.toString());
                  this.e = var2;
               } catch (Throwable var40) {
                  var10000 = var40;
                  boolean var49 = false;
                  break label301;
               }
            }

            try {
               Thread.setDefaultUncaughtExceptionHandler(this);
               this.j++;
               al.a("registered java monitor: %s", this.toString());
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var50 = false;
               break label301;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var45 = var10000;
         // $VF: monitorexit
         throw var45;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(StrategyBean var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 != null) {
         try {
            if (var1.f == this.g) {
               return;
            }

            al.a("java changed to %b", var1.f);
            if (!var1.f) {
               this.b();
               return;
            }

            this.a();
         } finally {
            // $VF: monitorexit
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(Thread var1, Throwable var2, boolean var3, String var4, byte[] var5, boolean var6) {
      if (var3) {
         al.e("Java Crash Happen cause by %s(%d)", var1.getName(), var1.getId());
         if (a(var1)) {
            al.a("this class has handled this exception");
            if (this.f != null) {
               al.a("call system handler");
               this.f.uncaughtException(var1, var2);
            } else {
               c();
            }
         }
      } else {
         al.e("Java Catch Happen");
      }

      label1308: {
         Throwable var10000;
         label1292: {
            try {
               if (!this.g) {
                  al.c("Java crash handler is disable. Just return.");
                  break label1308;
               }
            } catch (Throwable var117) {
               var10000 = var117;
               boolean var10001 = false;
               break label1292;
            }

            try {
               if (!this.c.b()) {
                  al.d("no remote but still store!");
               }
            } catch (Throwable var119) {
               var10000 = var119;
               boolean var133 = false;
               break label1292;
            }

            boolean var7;
            try {
               var7 = this.c.c().f;
            } catch (Throwable var116) {
               var10000 = var116;
               boolean var134 = false;
               break label1292;
            }

            label1309: {
               String var8 = "JAVA_CRASH";
               if (!var7) {
                  try {
                     if (this.c.b()) {
                        al.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!");
                        break label1309;
                     }
                  } catch (Throwable var118) {
                     var10000 = var118;
                     boolean var135 = false;
                     break label1292;
                  }
               }

               try {
                  var129 = this.b(var1, var2, var3, var4, var5, var6);
               } catch (Throwable var115) {
                  var10000 = var115;
                  boolean var136 = false;
                  break label1292;
               }

               if (var129 == null) {
                  try {
                     al.e("pkg crash datas fail!");
                  } catch (Throwable var112) {
                     var10000 = var112;
                     boolean var139 = false;
                     break label1292;
                  }

                  if (var3) {
                     UncaughtExceptionHandler var122 = this.e;
                     if (var122 != null && a(var122)) {
                        al.e("sys default last handle start!");
                        this.e.uncaughtException(var1, var2);
                        al.e("sys default last handle end!");
                        return;
                     }

                     if (this.f != null) {
                        al.e("system handle start!");
                        this.f.uncaughtException(var1, var2);
                        al.e("system handle end!");
                        return;
                     }

                     al.e("crashreport last handle start!");
                     c();
                     al.e("crashreport last handle end!");
                  }

                  return;
               }

               if (var3) {
                  var4 = var8;
               } else {
                  var4 = "JAVA_CATCH";
               }

               try {
                  as.a(var4, ap.a(), this.d.d, var1.getName(), ap.a(var2), var129);
                  if (!this.b.a(var129, var3)) {
                     this.b.b(var129, var3);
                  }
               } catch (Throwable var114) {
                  var10000 = var114;
                  boolean var137 = false;
                  break label1292;
               }

               if (var3) {
                  try {
                     this.b.a(var129);
                  } catch (Throwable var113) {
                     var10000 = var113;
                     boolean var138 = false;
                     break label1292;
                  }
               }

               if (var3) {
                  UncaughtExceptionHandler var121 = this.e;
                  if (var121 != null && a(var121)) {
                     al.e("sys default last handle start!");
                     this.e.uncaughtException(var1, var2);
                     al.e("sys default last handle end!");
                     return;
                  }

                  if (this.f != null) {
                     al.e("system handle start!");
                     this.f.uncaughtException(var1, var2);
                     al.e("system handle end!");
                     return;
                  }

                  al.e("crashreport last handle start!");
                  c();
                  al.e("crashreport last handle end!");
                  return;
               }

               return;
            }

            if (var3) {
               var4 = "JAVA_CRASH";
            } else {
               var4 = "JAVA_CATCH";
            }

            try {
               as.a(var4, ap.a(), this.d.d, var1.getName(), ap.a(var2), null);
            } catch (Throwable var111) {
               var10000 = var111;
               boolean var140 = false;
               break label1292;
            }

            if (var3) {
               UncaughtExceptionHandler var127 = this.e;
               if (var127 != null && a(var127)) {
                  al.e("sys default last handle start!");
                  this.e.uncaughtException(var1, var2);
                  al.e("sys default last handle end!");
                  return;
               }

               if (this.f != null) {
                  al.e("system handle start!");
                  this.f.uncaughtException(var1, var2);
                  al.e("system handle end!");
                  return;
               }

               al.e("crashreport last handle start!");
               c();
               al.e("crashreport last handle end!");
            }

            return;
         }

         Throwable var124 = var10000;
         boolean var19 = false /* VF: Semaphore variable */;

         try {
            var19 = true;
            if (!al.a(var124)) {
               var124.printStackTrace();
               var19 = false;
            } else {
               var19 = false;
            }
         } finally {
            if (var19) {
               if (var3) {
                  UncaughtExceptionHandler var125 = this.e;
                  if (var125 != null && a(var125)) {
                     al.e("sys default last handle start!");
                     this.e.uncaughtException(var1, var2);
                     al.e("sys default last handle end!");
                  } else if (this.f != null) {
                     al.e("system handle start!");
                     this.f.uncaughtException(var1, var2);
                     al.e("system handle end!");
                  } else {
                     al.e("crashreport last handle start!");
                     c();
                     al.e("crashreport last handle end!");
                  }
               }
            }
         }

         if (var3) {
            UncaughtExceptionHandler var126 = this.e;
            if (var126 != null && a(var126)) {
               al.e("sys default last handle start!");
               this.e.uncaughtException(var1, var2);
               al.e("sys default last handle end!");
               return;
            }

            if (this.f != null) {
               al.e("system handle start!");
               this.f.uncaughtException(var1, var2);
               al.e("system handle end!");
               return;
            }

            al.e("crashreport last handle start!");
            c();
            al.e("crashreport last handle end!");
         }

         return;
      }

      if (var3) {
         UncaughtExceptionHandler var128 = this.e;
         if (var128 != null && a(var128)) {
            al.e("sys default last handle start!");
            this.e.uncaughtException(var1, var2);
            al.e("sys default last handle end!");
            return;
         }

         if (this.f != null) {
            al.e("system handle start!");
            this.f.uncaughtException(var1, var2);
            al.e("system handle end!");
            return;
         }

         al.e("crashreport last handle start!");
         c();
         al.e("crashreport last handle end!");
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.g = false;
         al.a("close java monitor!");
         if ("bugly".equals(Thread.getDefaultUncaughtExceptionHandler().getClass().getName())) {
            al.a("Java monitor to unregister: %s", this.toString());
            Thread.setDefaultUncaughtExceptionHandler(this.e);
            this.j--;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public final void uncaughtException(Thread param1, Throwable param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/tencent/bugly/proguard/av.i Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: aload 1
      // 08: aload 2
      // 09: bipush 1
      // 0a: aconst_null
      // 0b: aconst_null
      // 0c: aload 0
      // 0d: getfield com/tencent/bugly/proguard/av.d Lcom/tencent/bugly/proguard/aa;
      // 10: getfield com/tencent/bugly/proguard/aa.Q Z
      // 13: invokevirtual com/tencent/bugly/proguard/av.a (Ljava/lang/Thread;Ljava/lang/Throwable;ZLjava/lang/String;[BZ)V
      // 16: aload 3
      // 17: monitorexit
      // 18: return
      // 19: astore 1
      // 1a: aload 3
      // 1b: monitorexit
      // 1c: aload 1
      // 1d: athrow
   }
}
