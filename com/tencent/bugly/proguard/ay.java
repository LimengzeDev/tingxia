package com.tencent.bugly.proguard;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Build.VERSION;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ay {
   public static ay f;
   public final AtomicBoolean a = new AtomicBoolean(false);
   public final ActivityManager b;
   final aa c;
   final ak d;
   String e;
   private final Context g;
   private final ac h;
   private final as i;
   private final Object j = new Object();
   private FileObserver k;
   private boolean l = true;
   private bg m;
   private int n;
   private long o = 0L;

   public ay(Context var1, ac var2, aa var3, ak var4, as var5) {
      Context var6 = ap.a(var1);
      this.g = var6;
      this.b = (ActivityManager)var6.getSystemService("activity");
      if (ap.b(NativeCrashHandler.getDumpFilePath())) {
         this.e = var1.getDir("bugly", 0).getAbsolutePath();
      } else {
         this.e = NativeCrashHandler.getDumpFilePath();
      }

      this.c = var3;
      this.d = var4;
      this.h = var2;
      this.i = var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private CrashDetailBean a(ax var1) {
      CrashDetailBean var4 = new CrashDetailBean();

      Throwable var10000;
      label213: {
         try {
            var4.C = ab.j();
            var4.D = ab.f();
            var4.E = ab.l();
            var4.F = this.c.k();
            var4.G = this.c.j();
            var4.H = this.c.l();
            var4.I = ab.b(this.g);
            var4.J = ab.g();
            var4.K = ab.h();
            var4.b = 3;
            var4.e = this.c.g();
            var4.f = this.c.o;
            var4.g = this.c.q();
            var4.m = this.c.f();
            var4.n = "ANR_EXCEPTION";
            var4.o = var1.f;
            var4.q = var1.g;
            HashMap var3 = new HashMap();
            var4.T = var3;
            var4.T.put("BUGLY_CR_01", var1.e);
         } catch (Throwable var34) {
            var10000 = var34;
            boolean var10001 = false;
            break label213;
         }

         int var2 = -1;

         try {
            if (var4.q != null) {
               var2 = var4.q.indexOf("\n");
            }
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var37 = false;
            break label213;
         }

         String var36;
         if (var2 > 0) {
            try {
               var36 = var4.q.substring(0, var2);
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var38 = false;
               break label213;
            }
         } else {
            var36 = "GET_FAIL";
         }

         try {
            var4.p = var36;
            var4.r = var1.c;
            if (var4.q != null) {
               var4.u = ap.c(var4.q.getBytes());
            }
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var39 = false;
            break label213;
         }

         label193:
         try {
            var4.z = var1.b;
            var4.A = var1.a;
            var4.B = "main(1)";
            var4.L = this.c.s();
            var4.h = this.c.p();
            var4.i = this.c.A();
            var4.v = var1.d;
            var4.P = this.c.u;
            var4.Q = this.c.a;
            var4.R = this.c.a();
            var4.U = this.c.z();
            var4.V = this.c.x;
            var4.W = this.c.t();
            var4.X = this.c.y();
            var4.y = ao.a();
            return var4;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var40 = false;
            break label193;
         }
      }

      Throwable var35 = var10000;
      if (!al.a(var35)) {
         var35.printStackTrace();
      }

      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ay a() {
      Class<ay> var0 = ay.class;
      synchronized (var0){} // $VF: monitorenter 

      ay var1;
      try {
         var1 = f;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private static String a(List<ba> var0, long var1) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var7 = new StringBuilder(4096);
         var7.append("\n>>>>> 以下为anr过程中主线程堆栈记录，可根据堆栈出现次数推测在该堆栈阻塞的时间，出现次数越多对anr贡献越大，越可能是造成anr的原因 >>>>>\n");
         var7.append("\n>>>>> Thread Stack Traces Records Start >>>>>\n");

         for (int var3 = 0; var3 < var0.size(); var3++) {
            ba var8 = (ba)var0.get(var3);
            var7.append("Thread name:");
            var7.append(var8.a);
            var7.append("\n");
            long var4 = var8.b - var1;
            String var6;
            if (var4 <= 0L) {
               var6 = "before ";
            } else {
               var6 = "after ";
            }

            var7.append("Got ");
            var7.append(var6);
            var7.append("anr:");
            var7.append(Math.abs(var4));
            var7.append("ms\n");
            var7.append(var8.c);
            var7.append("\n");
            if (var7.length() * 2 >= 101376) {
               break;
            }
         }

         var7.append("\n<<<<< Thread Stack Traces Records End <<<<<\n");
         return var7.toString();
      } else {
         return "main thread stack not enable";
      }
   }

   private static boolean a(String var0, String var1, String var2) {
      TraceFileHelper.a var3 = TraceFileHelper.readTargetDumpInfo(var2, var0, true);
      if (var3 != null && var3.d != null && !var3.d.isEmpty()) {
         StringBuilder var4 = new StringBuilder(1024);
         String[] var5 = var3.d.get("main");
         if (var5 != null && var5.length >= 3) {
            var4.append("\"main\" tid=");
            var4.append(var5[2]);
            var4.append(" :\n");
            var4.append(var5[0]);
            var4.append("\n");
            var4.append(var5[1]);
            var4.append("\n\n");
         }

         for (Entry var6 : var3.d.entrySet()) {
            if (!((String)var6.getKey()).equals("main") && var6.getValue() != null && ((String[])var6.getValue()).length >= 3) {
               var4.append("\"");
               var4.append((String)var6.getKey());
               var4.append("\" tid=");
               var4.append(((String[])var6.getValue())[2]);
               var4.append(" :\n");
               var4.append(((String[])var6.getValue())[0]);
               var4.append("\n");
               var4.append(((String[])var6.getValue())[1]);
               var4.append("\n\n");
            }
         }

         return am.a(var1, var4.toString(), var4.length() * 2);
      } else {
         al.e("not found trace dump for %s", var2);
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c() {
      synchronized (this){} // $VF: monitorenter 

      label165: {
         Throwable var10000;
         label169: {
            try {
               if (this.e()) {
                  al.d("start when started!");
                  break label165;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label169;
            }

            FileObserver var1;
            try {
               var1 = new FileObserver(this, "/data/anr/") {
                  final ay a;

                  {
                     this.a = var1;
                  }

                  public final void onEvent(int var1, String var2) {
                     if (var2 != null) {
                        var2 = "/data/anr/".concat(String.valueOf(var2));
                        al.d("watching file %s", var2);
                        if (!var2.contains("trace")) {
                           al.d("not anr file %s", var2);
                        } else {
                           this.a
                              .d
                              .a(
                                 new Runnable(this, var2) {
                                    final String a;
                                    final <unrepresentable> b;

                                    {
                                       this.b = var1;
                                       this.a = var2;
                                    }

                                    // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                                    // $VF: Could not inline inconsistent finally blocks
                                    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                                    @Override
                                    public final void run() {
                                       ay var6 = this.b.a;
                                       String var5 = this.a;
                                       if (var6.a(true)) {
                                          Throwable var10000;
                                          label207: {
                                             TraceFileHelper.a var7;
                                             try {
                                                al.c("read trace first dump for create time!");
                                                var7 = TraceFileHelper.readFirstDumpInfo(var5, false);
                                             } catch (Throwable var36) {
                                                var10000 = var36;
                                                boolean var10001 = false;
                                                break label207;
                                             }

                                             long var1;
                                             if (var7 != null) {
                                                try {
                                                   var1 = var7.c;
                                                } catch (Throwable var35) {
                                                   var10000 = var35;
                                                   boolean var39 = false;
                                                   break label207;
                                                }
                                             } else {
                                                var1 = -1L;
                                             }

                                             long var3 = var1;
                                             if (var1 == -1L) {
                                                try {
                                                   al.d("trace dump fail could not get time!");
                                                   var3 = System.currentTimeMillis();
                                                } catch (Throwable var34) {
                                                   var10000 = var34;
                                                   boolean var40 = false;
                                                   break label207;
                                                }
                                             }

                                             try {
                                                if (var6.a(var3)) {
                                                   return;
                                                }
                                             } catch (Throwable var37) {
                                                var10000 = var37;
                                                boolean var41 = false;
                                                break label207;
                                             }

                                             label184:
                                             try {
                                                var6.a(var3, var5);
                                                return;
                                             } catch (Throwable var33) {
                                                var10000 = var33;
                                                boolean var42 = false;
                                                break label184;
                                             }
                                          }

                                          Throwable var38 = var10000;
                                          if (!al.a(var38)) {
                                             var38.printStackTrace();
                                          }

                                          al.e("handle anr error %s", var38.getClass().toString());
                                       }
                                    }
                                 }
                              );
                        }
                     }
                  }
               };
               this.k = var1;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label169;
            }

            try {
               var1.startWatching();
               al.a("start anr monitor!");
               ak var2 = this.d;
               Runnable var25 = new Runnable(this) {
                  final ay a;

                  {
                     this.a = var1;
                  }

                  @Override
                  public final void run() {
                     ay.a(this.a);
                  }
               };
               var2.a(var25);
            } catch (Throwable var20) {
               Throwable var23 = var20;

               try {
                  this.k = null;
                  al.d("start anr monitor failed!");
                  if (!al.a(var23)) {
                     var23.printStackTrace();
                  }
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var27 = false;
                  break label169;
               }

               // $VF: monitorexit
               return;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var24 = var10000;
         // $VF: monitorexit
         throw var24;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label183: {
         label182: {
            try {
               if (VERSION.SDK_INT <= 19) {
                  break label182;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label183;
            }

            if (var1) {
               try {
                  this.g();
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var33 = false;
                  break label183;
               }

               // $VF: monitorexit
               return;
            } else {
               try {
                  this.h();
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var34 = false;
                  break label183;
               }

               // $VF: monitorexit
               return;
            }
         }

         label170:
         if (var1) {
            try {
               this.c();
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var35 = false;
               break label170;
            }

            // $VF: monitorexit
            return;
         } else {
            label169: {
               try {
                  this.d();
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var36 = false;
                  break label169;
               }

               // $VF: monitorexit
               return;
            }
         }
      }

      Throwable var2 = var10000;
      // $VF: monitorexit
      throw var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d() {
      synchronized (this){} // $VF: monitorenter 

      label120: {
         Throwable var10000;
         label124: {
            try {
               if (!this.e()) {
                  al.d("close when closed!");
                  break label120;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label124;
            }

            try {
               this.k.stopWatching();
               this.k = null;
               al.d("close anr monitor!");
            } catch (Throwable var12) {
               Throwable var1 = var12;

               try {
                  al.d("stop anr monitor failed!");
                  if (!al.a(var1)) {
                     var1.printStackTrace();
                  }
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var15 = false;
                  break label124;
               }

               // $VF: monitorexit
               return;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.l != var1) {
            al.a("user change anr %b", var1);
            this.l = var1;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean e() {
      synchronized (this){} // $VF: monitorenter 
      boolean var4 = false /* VF: Semaphore variable */;

      FileObserver var2;
      try {
         var4 = true;
         var2 = this.k;
         var4 = false;
      } finally {
         if (var4) {
            // $VF: monitorexit
         }
      }

      boolean var1;
      if (var2 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean f() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.l;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private void g() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 0
      // 003: invokespecial com/tencent/bugly/proguard/ay.e ()Z
      // 006: ifeq 017
      // 009: ldc_w "start when started!"
      // 00c: bipush 0
      // 00d: anewarray 4
      // 010: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 013: pop
      // 014: aload 0
      // 015: monitorexit
      // 016: return
      // 017: aload 0
      // 018: getfield com/tencent/bugly/proguard/ay.e Ljava/lang/String;
      // 01b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 01e: istore 2
      // 01f: iload 2
      // 020: ifeq 026
      // 023: aload 0
      // 024: monitorexit
      // 025: return
      // 026: aload 0
      // 027: getfield com/tencent/bugly/proguard/ay.j Ljava/lang/Object;
      // 02a: astore 3
      // 02b: aload 3
      // 02c: monitorenter
      // 02d: aload 0
      // 02e: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 031: astore 4
      // 033: aload 4
      // 035: ifnull 040
      // 038: aload 4
      // 03a: invokevirtual com/tencent/bugly/proguard/bg.isAlive ()Z
      // 03d: ifne 0a8
      // 040: new com/tencent/bugly/proguard/bg
      // 043: astore 4
      // 045: aload 4
      // 047: invokespecial com/tencent/bugly/proguard/bg.<init> ()V
      // 04a: aload 0
      // 04b: aload 4
      // 04d: putfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 050: aload 0
      // 051: getfield com/tencent/bugly/proguard/ay.c Lcom/tencent/bugly/proguard/aa;
      // 054: getfield com/tencent/bugly/proguard/aa.S Z
      // 057: istore 2
      // 058: aload 4
      // 05a: iload 2
      // 05b: putfield com/tencent/bugly/proguard/bg.b Z
      // 05e: ldc_w "set record stack trace enable:"
      // 061: iload 2
      // 062: invokestatic java/lang/String.valueOf (Z)Ljava/lang/String;
      // 065: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 068: bipush 0
      // 069: anewarray 4
      // 06c: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 06f: pop
      // 070: aload 0
      // 071: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 074: astore 5
      // 076: new java/lang/StringBuilder
      // 079: astore 4
      // 07b: aload 4
      // 07d: ldc_w "Bugly-ThreadMonitor"
      // 080: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 083: aload 0
      // 084: getfield com/tencent/bugly/proguard/ay.n I
      // 087: istore 1
      // 088: aload 0
      // 089: iload 1
      // 08a: bipush 1
      // 08b: iadd
      // 08c: putfield com/tencent/bugly/proguard/ay.n I
      // 08f: aload 4
      // 091: iload 1
      // 092: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 095: pop
      // 096: aload 5
      // 098: aload 4
      // 09a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 09d: invokevirtual com/tencent/bugly/proguard/bg.setName (Ljava/lang/String;)V
      // 0a0: aload 0
      // 0a1: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 0a4: invokevirtual com/tencent/bugly/proguard/bg.b ()Z
      // 0a7: pop
      // 0a8: aload 3
      // 0a9: monitorexit
      // 0aa: new com/tencent/bugly/proguard/ay$3
      // 0ad: astore 3
      // 0ae: aload 3
      // 0af: aload 0
      // 0b0: aload 0
      // 0b1: getfield com/tencent/bugly/proguard/ay.e Ljava/lang/String;
      // 0b4: invokespecial com/tencent/bugly/proguard/ay$3.<init> (Lcom/tencent/bugly/proguard/ay;Ljava/lang/String;)V
      // 0b7: aload 0
      // 0b8: aload 3
      // 0b9: putfield com/tencent/bugly/proguard/ay.k Landroid/os/FileObserver;
      // 0bc: aload 3
      // 0bd: invokevirtual android/os/FileObserver.startWatching ()V
      // 0c0: ldc_w "startWatchingPrivateAnrDir! dumFilePath is %s"
      // 0c3: bipush 1
      // 0c4: anewarray 4
      // 0c7: dup
      // 0c8: bipush 0
      // 0c9: aload 0
      // 0ca: getfield com/tencent/bugly/proguard/ay.e Ljava/lang/String;
      // 0cd: aastore
      // 0ce: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0d1: pop
      // 0d2: aload 0
      // 0d3: getfield com/tencent/bugly/proguard/ay.d Lcom/tencent/bugly/proguard/ak;
      // 0d6: astore 4
      // 0d8: new com/tencent/bugly/proguard/ay$4
      // 0db: astore 3
      // 0dc: aload 3
      // 0dd: aload 0
      // 0de: invokespecial com/tencent/bugly/proguard/ay$4.<init> (Lcom/tencent/bugly/proguard/ay;)V
      // 0e1: aload 4
      // 0e3: aload 3
      // 0e4: invokevirtual com/tencent/bugly/proguard/ak.a (Ljava/lang/Runnable;)Z
      // 0e7: pop
      // 0e8: aload 0
      // 0e9: monitorexit
      // 0ea: return
      // 0eb: astore 3
      // 0ec: aload 0
      // 0ed: aconst_null
      // 0ee: putfield com/tencent/bugly/proguard/ay.k Landroid/os/FileObserver;
      // 0f1: ldc_w "startWatchingPrivateAnrDir failed!"
      // 0f4: bipush 0
      // 0f5: anewarray 4
      // 0f8: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0fb: pop
      // 0fc: aload 3
      // 0fd: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 100: ifne 107
      // 103: aload 3
      // 104: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 107: aload 0
      // 108: monitorexit
      // 109: return
      // 10a: astore 4
      // 10c: aload 3
      // 10d: monitorexit
      // 10e: aload 4
      // 110: athrow
      // 111: astore 3
      // 112: aload 0
      // 113: monitorexit
      // 114: aload 3
      // 115: athrow
   }

   private void h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokespecial com/tencent/bugly/proguard/ay.e ()Z
      // 06: ifne 17
      // 09: ldc_w "close when closed!"
      // 0c: bipush 0
      // 0d: anewarray 4
      // 10: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 13: pop
      // 14: aload 0
      // 15: monitorexit
      // 16: return
      // 17: aload 0
      // 18: getfield com/tencent/bugly/proguard/ay.j Ljava/lang/Object;
      // 1b: astore 1
      // 1c: aload 1
      // 1d: monitorenter
      // 1e: aload 0
      // 1f: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 22: astore 2
      // 23: aload 2
      // 24: ifnull 31
      // 27: aload 2
      // 28: invokevirtual com/tencent/bugly/proguard/bg.a ()Z
      // 2b: pop
      // 2c: aload 0
      // 2d: aconst_null
      // 2e: putfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 31: aload 1
      // 32: monitorexit
      // 33: ldc_w "stopWatchingPrivateAnrDir"
      // 36: bipush 0
      // 37: anewarray 4
      // 3a: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 3d: pop
      // 3e: aload 0
      // 3f: getfield com/tencent/bugly/proguard/ay.k Landroid/os/FileObserver;
      // 42: invokevirtual android/os/FileObserver.stopWatching ()V
      // 45: aload 0
      // 46: aconst_null
      // 47: putfield com/tencent/bugly/proguard/ay.k Landroid/os/FileObserver;
      // 4a: ldc_w "close anr monitor!"
      // 4d: bipush 0
      // 4e: anewarray 4
      // 51: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 54: pop
      // 55: aload 0
      // 56: monitorexit
      // 57: return
      // 58: astore 1
      // 59: ldc_w "stop anr monitor failed!"
      // 5c: bipush 0
      // 5d: anewarray 4
      // 60: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 63: pop
      // 64: aload 1
      // 65: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 68: ifne 6f
      // 6b: aload 1
      // 6c: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 6f: aload 0
      // 70: monitorexit
      // 71: return
      // 72: astore 2
      // 73: aload 1
      // 74: monitorexit
      // 75: aload 2
      // 76: athrow
      // 77: astore 1
      // 78: aload 0
      // 79: monitorexit
      // 7a: aload 1
      // 7b: athrow
   }

   final void a(long param1, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc_w "anr time:%s"
      // 003: bipush 1
      // 004: anewarray 4
      // 007: dup
      // 008: bipush 0
      // 009: lload 1
      // 00a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 00d: aastore
      // 00e: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 011: pop
      // 012: aload 0
      // 013: getfield com/tencent/bugly/proguard/ay.j Ljava/lang/Object;
      // 016: astore 8
      // 018: aload 8
      // 01a: monitorenter
      // 01b: aload 0
      // 01c: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 01f: ifnull 034
      // 022: ldc_w "Disable record main stack trace."
      // 025: bipush 0
      // 026: anewarray 4
      // 029: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 02c: pop
      // 02d: aload 0
      // 02e: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 031: invokevirtual com/tencent/bugly/proguard/bg.c ()V
      // 034: aload 8
      // 036: monitorexit
      // 037: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 03a: invokevirtual android/os/Looper.getThread ()Ljava/lang/Thread;
      // 03d: invokestatic com/tencent/bugly/proguard/ap.a (Ljava/lang/Thread;)Ljava/lang/String;
      // 040: astore 11
      // 042: aload 0
      // 043: getfield com/tencent/bugly/proguard/ay.c Lcom/tencent/bugly/proguard/aa;
      // 046: getfield com/tencent/bugly/proguard/aa.R Z
      // 049: getstatic com/tencent/bugly/proguard/at.h I
      // 04c: invokestatic com/tencent/bugly/proguard/ap.a (ZI)Ljava/util/Map;
      // 04f: astore 12
      // 051: aload 0
      // 052: getfield com/tencent/bugly/proguard/ay.c Lcom/tencent/bugly/proguard/aa;
      // 055: invokevirtual com/tencent/bugly/proguard/aa.a ()Z
      // 058: ifeq 09d
      // 05b: invokestatic com/tencent/bugly/proguard/ab.o ()Z
      // 05e: ifne 070
      // 061: invokestatic com/tencent/bugly/proguard/ab.p ()Z
      // 064: ifeq 06a
      // 067: goto 070
      // 06a: bipush 0
      // 06b: istore 5
      // 06d: goto 073
      // 070: bipush 1
      // 071: istore 5
      // 073: ldc_w "isAnrCrashDevice:%s"
      // 076: bipush 1
      // 077: anewarray 4
      // 07a: dup
      // 07b: bipush 0
      // 07c: iload 5
      // 07e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 081: aastore
      // 082: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 085: pop
      // 086: iload 5
      // 088: ifeq 08e
      // 08b: goto 09d
      // 08e: aload 0
      // 08f: getfield com/tencent/bugly/proguard/ay.b Landroid/app/ActivityManager;
      // 092: ldc2_w 21000
      // 095: invokestatic com/tencent/bugly/proguard/az.a (Landroid/app/ActivityManager;J)Landroid/app/ActivityManager$ProcessErrorStateInfo;
      // 098: astore 8
      // 09a: goto 0a7
      // 09d: aload 0
      // 09e: getfield com/tencent/bugly/proguard/ay.b Landroid/app/ActivityManager;
      // 0a1: lconst_0
      // 0a2: invokestatic com/tencent/bugly/proguard/az.a (Landroid/app/ActivityManager;J)Landroid/app/ActivityManager$ProcessErrorStateInfo;
      // 0a5: astore 8
      // 0a7: aload 8
      // 0a9: ifnonnull 0be
      // 0ac: ldc_w "proc state is invisible or not my proc!"
      // 0af: bipush 0
      // 0b0: anewarray 4
      // 0b3: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0b6: pop
      // 0b7: aload 0
      // 0b8: bipush 0
      // 0b9: invokevirtual com/tencent/bugly/proguard/ay.a (Z)Z
      // 0bc: pop
      // 0bd: return
      // 0be: new com/tencent/bugly/proguard/ax
      // 0c1: astore 10
      // 0c3: aload 10
      // 0c5: invokespecial com/tencent/bugly/proguard/ax.<init> ()V
      // 0c8: aload 10
      // 0ca: lload 1
      // 0cb: putfield com/tencent/bugly/proguard/ax.c J
      // 0ce: aload 8
      // 0d0: ifnull 0dd
      // 0d3: aload 8
      // 0d5: getfield android/app/ActivityManager$ProcessErrorStateInfo.processName Ljava/lang/String;
      // 0d8: astore 9
      // 0da: goto 0e5
      // 0dd: invokestatic android/os/Process.myPid ()I
      // 0e0: invokestatic com/tencent/bugly/proguard/z.a (I)Ljava/lang/String;
      // 0e3: astore 9
      // 0e5: aload 10
      // 0e7: aload 9
      // 0e9: putfield com/tencent/bugly/proguard/ax.a Ljava/lang/String;
      // 0ec: aload 8
      // 0ee: ifnull 0fb
      // 0f1: aload 8
      // 0f3: getfield android/app/ActivityManager$ProcessErrorStateInfo.shortMsg Ljava/lang/String;
      // 0f6: astore 9
      // 0f8: goto 100
      // 0fb: ldc_w ""
      // 0fe: astore 9
      // 100: aload 10
      // 102: aload 9
      // 104: putfield com/tencent/bugly/proguard/ax.f Ljava/lang/String;
      // 107: aload 8
      // 109: ifnull 116
      // 10c: aload 8
      // 10e: getfield android/app/ActivityManager$ProcessErrorStateInfo.longMsg Ljava/lang/String;
      // 111: astore 8
      // 113: goto 11b
      // 116: ldc_w ""
      // 119: astore 8
      // 11b: aload 10
      // 11d: aload 8
      // 11f: putfield com/tencent/bugly/proguard/ax.e Ljava/lang/String;
      // 122: aload 10
      // 124: aload 12
      // 126: putfield com/tencent/bugly/proguard/ax.b Ljava/util/Map;
      // 129: aload 10
      // 12b: aload 11
      // 12d: putfield com/tencent/bugly/proguard/ax.g Ljava/lang/String;
      // 130: aload 10
      // 132: getfield com/tencent/bugly/proguard/ax.g Ljava/lang/String;
      // 135: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 138: ifeq 143
      // 13b: aload 10
      // 13d: ldc_w "main stack is null , some error may be encountered."
      // 140: putfield com/tencent/bugly/proguard/ax.g Ljava/lang/String;
      // 143: aload 10
      // 145: getfield com/tencent/bugly/proguard/ax.c J
      // 148: lstore 6
      // 14a: aload 10
      // 14c: getfield com/tencent/bugly/proguard/ax.d Ljava/lang/String;
      // 14f: astore 12
      // 151: aload 10
      // 153: getfield com/tencent/bugly/proguard/ax.a Ljava/lang/String;
      // 156: astore 13
      // 158: aload 10
      // 15a: getfield com/tencent/bugly/proguard/ax.g Ljava/lang/String;
      // 15d: astore 11
      // 15f: aload 10
      // 161: getfield com/tencent/bugly/proguard/ax.f Ljava/lang/String;
      // 164: astore 9
      // 166: aload 10
      // 168: getfield com/tencent/bugly/proguard/ax.e Ljava/lang/String;
      // 16b: astore 8
      // 16d: aload 10
      // 16f: getfield com/tencent/bugly/proguard/ax.b Ljava/util/Map;
      // 172: ifnonnull 17b
      // 175: bipush 0
      // 176: istore 4
      // 178: goto 187
      // 17b: aload 10
      // 17d: getfield com/tencent/bugly/proguard/ax.b Ljava/util/Map;
      // 180: invokeinterface java/util/Map.size ()I 1
      // 185: istore 4
      // 187: ldc_w "anr time:%d\ntrace file:%s\nproc:%s\nmain stack:%s\nshort msg:%s\nlong msg:%s\n threads:%d"
      // 18a: bipush 7
      // 18c: anewarray 4
      // 18f: dup
      // 190: bipush 0
      // 191: lload 6
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: aastore
      // 197: dup
      // 198: bipush 1
      // 199: aload 12
      // 19b: aastore
      // 19c: dup
      // 19d: bipush 2
      // 19e: aload 13
      // 1a0: aastore
      // 1a1: dup
      // 1a2: bipush 3
      // 1a3: aload 11
      // 1a5: aastore
      // 1a6: dup
      // 1a7: bipush 4
      // 1a8: aload 9
      // 1aa: aastore
      // 1ab: dup
      // 1ac: bipush 5
      // 1ad: aload 8
      // 1af: aastore
      // 1b0: dup
      // 1b1: bipush 6
      // 1b3: iload 4
      // 1b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b8: aastore
      // 1b9: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 1bc: pop
      // 1bd: ldc_w "found visible anr , start to upload!"
      // 1c0: bipush 0
      // 1c1: anewarray 4
      // 1c4: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 1c7: pop
      // 1c8: ldc_w "trace file:%s"
      // 1cb: bipush 1
      // 1cc: anewarray 4
      // 1cf: dup
      // 1d0: bipush 0
      // 1d1: aload 3
      // 1d2: aastore
      // 1d3: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 1d6: pop
      // 1d7: aload 3
      // 1d8: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 1db: ifne 2d7
      // 1de: new java/io/File
      // 1e1: astore 8
      // 1e3: aload 8
      // 1e5: aload 3
      // 1e6: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 1e9: aload 8
      // 1eb: invokevirtual java/io/File.exists ()Z
      // 1ee: ifne 1f4
      // 1f1: goto 2d7
      // 1f4: new java/io/File
      // 1f7: astore 8
      // 1f9: aload 0
      // 1fa: getfield com/tencent/bugly/proguard/ay.e Ljava/lang/String;
      // 1fd: astore 9
      // 1ff: new java/lang/StringBuilder
      // 202: astore 11
      // 204: aload 11
      // 206: ldc_w "bugly_trace_"
      // 209: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 20c: aload 11
      // 20e: lload 1
      // 20f: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 212: pop
      // 213: aload 11
      // 215: ldc_w ".txt"
      // 218: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 21b: pop
      // 21c: aload 8
      // 21e: aload 9
      // 220: aload 11
      // 222: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 225: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 228: ldc_w "trace file exists"
      // 22b: bipush 0
      // 22c: anewarray 4
      // 22f: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 232: pop
      // 233: aload 3
      // 234: ldc_w "/data/anr/"
      // 237: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 23a: ifeq 25f
      // 23d: ldc_w "backup trace isOK:%s"
      // 240: bipush 1
      // 241: anewarray 4
      // 244: dup
      // 245: bipush 0
      // 246: aload 3
      // 247: aload 8
      // 249: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 24c: aload 10
      // 24e: getfield com/tencent/bugly/proguard/ax.a Ljava/lang/String;
      // 251: invokestatic com/tencent/bugly/proguard/ay.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
      // 254: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 257: aastore
      // 258: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 25b: pop
      // 25c: goto 282
      // 25f: new java/io/File
      // 262: astore 9
      // 264: aload 9
      // 266: aload 3
      // 267: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 26a: ldc_w "trace file rename :%s"
      // 26d: bipush 1
      // 26e: anewarray 4
      // 271: dup
      // 272: bipush 0
      // 273: aload 9
      // 275: aload 8
      // 277: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 27a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27d: aastore
      // 27e: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 281: pop
      // 282: aconst_null
      // 283: astore 3
      // 284: aload 0
      // 285: getfield com/tencent/bugly/proguard/ay.j Ljava/lang/Object;
      // 288: astore 9
      // 28a: aload 9
      // 28c: monitorenter
      // 28d: aload 0
      // 28e: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 291: astore 11
      // 293: aload 11
      // 295: ifnull 2a1
      // 298: aload 11
      // 29a: getfield com/tencent/bugly/proguard/bg.a Lcom/tencent/bugly/proguard/bf;
      // 29d: invokevirtual com/tencent/bugly/proguard/bf.c ()Ljava/util/List;
      // 2a0: astore 3
      // 2a1: aload 9
      // 2a3: monitorexit
      // 2a4: aload 3
      // 2a5: ifnull 2c4
      // 2a8: aload 3
      // 2a9: lload 1
      // 2aa: invokestatic com/tencent/bugly/proguard/ay.a (Ljava/util/List;J)Ljava/lang/String;
      // 2ad: astore 3
      // 2ae: ldc_w "save main stack trace"
      // 2b1: bipush 0
      // 2b2: anewarray 4
      // 2b5: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2b8: pop
      // 2b9: aload 8
      // 2bb: aload 3
      // 2bc: ldc2_w 2147483647
      // 2bf: bipush 1
      // 2c0: invokestatic com/tencent/bugly/proguard/am.a (Ljava/io/File;Ljava/lang/String;JZ)Z
      // 2c3: pop
      // 2c4: aload 10
      // 2c6: aload 8
      // 2c8: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 2cb: putfield com/tencent/bugly/proguard/ax.d Ljava/lang/String;
      // 2ce: goto 2e2
      // 2d1: astore 3
      // 2d2: aload 9
      // 2d4: monitorexit
      // 2d5: aload 3
      // 2d6: athrow
      // 2d7: ldc_w "trace file is null or not exists, just ignore"
      // 2da: bipush 0
      // 2db: anewarray 4
      // 2de: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2e1: pop
      // 2e2: aload 0
      // 2e3: aload 10
      // 2e5: invokespecial com/tencent/bugly/proguard/ay.a (Lcom/tencent/bugly/proguard/ax;)Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;
      // 2e8: astore 3
      // 2e9: invokestatic com/tencent/bugly/proguard/at.a ()Lcom/tencent/bugly/proguard/at;
      // 2ec: aload 3
      // 2ed: invokevirtual com/tencent/bugly/proguard/at.a (Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;)V
      // 2f0: aload 3
      // 2f1: getfield com/tencent/bugly/crashreport/crash/CrashDetailBean.a J
      // 2f4: lconst_0
      // 2f5: lcmp
      // 2f6: iflt 307
      // 2f9: ldc_w "backup anr record success!"
      // 2fc: bipush 0
      // 2fd: anewarray 4
      // 300: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 303: pop
      // 304: goto 312
      // 307: ldc_w "backup anr record fail!"
      // 30a: bipush 0
      // 30b: anewarray 4
      // 30e: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 311: pop
      // 312: ldc_w "ANR"
      // 315: lload 1
      // 316: invokestatic com/tencent/bugly/proguard/ap.a (J)Ljava/lang/String;
      // 319: aload 10
      // 31b: getfield com/tencent/bugly/proguard/ax.a Ljava/lang/String;
      // 31e: ldc_w "main"
      // 321: aload 10
      // 323: getfield com/tencent/bugly/proguard/ax.g Ljava/lang/String;
      // 326: aload 3
      // 327: invokestatic com/tencent/bugly/proguard/as.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;)V
      // 32a: aload 0
      // 32b: getfield com/tencent/bugly/proguard/ay.i Lcom/tencent/bugly/proguard/as;
      // 32e: astore 8
      // 330: invokestatic com/tencent/bugly/proguard/ab.r ()Z
      // 333: ifne 33c
      // 336: bipush 1
      // 337: istore 5
      // 339: goto 33f
      // 33c: bipush 0
      // 33d: istore 5
      // 33f: aload 8
      // 341: aload 3
      // 342: iload 5
      // 344: invokevirtual com/tencent/bugly/proguard/as.a (Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;Z)Z
      // 347: ifne 353
      // 34a: aload 0
      // 34b: getfield com/tencent/bugly/proguard/ay.i Lcom/tencent/bugly/proguard/as;
      // 34e: aload 3
      // 34f: bipush 1
      // 350: invokevirtual com/tencent/bugly/proguard/as.b (Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;Z)V
      // 353: aload 0
      // 354: getfield com/tencent/bugly/proguard/ay.i Lcom/tencent/bugly/proguard/as;
      // 357: aload 3
      // 358: invokevirtual com/tencent/bugly/proguard/as.a (Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;)V
      // 35b: aload 0
      // 35c: getfield com/tencent/bugly/proguard/ay.j Ljava/lang/Object;
      // 35f: astore 8
      // 361: aload 8
      // 363: monitorenter
      // 364: aload 0
      // 365: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 368: ifnull 37d
      // 36b: ldc_w "Finish anr process."
      // 36e: bipush 0
      // 36f: anewarray 4
      // 372: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 375: pop
      // 376: aload 0
      // 377: getfield com/tencent/bugly/proguard/ay.m Lcom/tencent/bugly/proguard/bg;
      // 37a: invokevirtual com/tencent/bugly/proguard/bg.d ()V
      // 37d: aload 8
      // 37f: monitorexit
      // 380: aload 0
      // 381: bipush 0
      // 382: invokevirtual com/tencent/bugly/proguard/ay.a (Z)Z
      // 385: pop
      // 386: return
      // 387: astore 3
      // 388: aload 8
      // 38a: monitorexit
      // 38b: aload 3
      // 38c: athrow
      // 38d: astore 3
      // 38e: aload 8
      // 390: monitorexit
      // 391: aload 3
      // 392: athrow
      // 393: astore 3
      // 394: aload 3
      // 395: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/Throwable;)Z
      // 398: pop
      // 399: aload 0
      // 39a: bipush 0
      // 39b: invokevirtual com/tencent/bugly/proguard/ay.a (Z)Z
      // 39e: pop
      // 39f: return
      // 3a0: astore 3
      // 3a1: aload 0
      // 3a2: bipush 0
      // 3a3: invokevirtual com/tencent/bugly/proguard/ay.a (Z)Z
      // 3a6: pop
      // 3a7: aload 3
      // 3a8: athrow
   }

   public final boolean a(long var1) {
      if (Math.abs(var1 - this.o) < 10000L) {
         al.d("should not process ANR too Fre in %dms", 10000);
         return true;
      } else {
         this.o = var1;
         return false;
      }
   }

   public final boolean a(boolean var1) {
      boolean var2 = this.a.compareAndSet(var1 ^ true, var1);
      al.c("tryChangeAnrState to %s, success:%s", var1, var2);
      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b() {
      synchronized (this){} // $VF: monitorenter 

      try {
         al.d("customer decides whether to open or close.");
      } finally {
         // $VF: monitorexit
      }
   }

   public final void b(boolean var1) {
      this.d(var1);
      boolean var2 = this.f();
      ac var3 = ac.a();
      var1 = var2;
      if (var3 != null) {
         if (var2 && var3.c().f) {
            var1 = true;
         } else {
            var1 = false;
         }
      }

      if (var1 != this.e()) {
         al.a("anr changed to %b", var1);
         this.c(var1);
      }
   }
}
