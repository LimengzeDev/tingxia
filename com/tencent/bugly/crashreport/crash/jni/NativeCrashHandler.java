package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.ab;
import com.tencent.bugly.proguard.ac;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.as;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.bd;
import com.tencent.bugly.proguard.be;
import com.tencent.bugly.proguard.q;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class NativeCrashHandler implements q {
   static String a;
   private static NativeCrashHandler b;
   private static int c;
   private static boolean n;
   private final Context d;
   private final aa e;
   private final ak f;
   private NativeExceptionHandler g;
   private final boolean h;
   private boolean i = false;
   private boolean j = false;
   private boolean k = false;
   private boolean l = false;
   private as m;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private NativeCrashHandler(Context var1, aa var2, as var3, ak var4, boolean var5, String var6) {
      this.d = ap.a(var1);
      if (ap.b(a)) {
         String var7 = var6;
         boolean var9 = false /* VF: Semaphore variable */;

         label27:
         try {
            var9 = true;
            if (ap.b(var6)) {
               var7 = var1.getDir("bugly", 0).getAbsolutePath();
               var9 = false;
            } else {
               var9 = false;
            }
         } finally {
            if (var9) {
               var6 = aa.a(var1).c;
               StringBuilder var12 = new StringBuilder("/data/data/");
               var12.append(var6);
               var12.append("/app_bugly");
               var7 = var12.toString();
               break label27;
            }
         }

         a = var7;
      }

      this.m = var3;
      this.e = var2;
      this.f = var4;
      this.h = var5;
      this.g = new bd(var1, var2, var3, ac.a());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      label1163: {
         Throwable var10000;
         label1167: {
            try {
               if (this.k) {
                  al.d("[Native] Native crash report has already registered.");
                  break label1163;
               }
            } catch (Throwable var190) {
               var10000 = var190;
               boolean var10001 = false;
               break label1167;
            }

            boolean var4;
            try {
               var4 = this.j;
            } catch (Throwable var189) {
               var10000 = var189;
               boolean var207 = false;
               break label1167;
            }

            label1151:
            if (var4) {
               label1169: {
                  String var5;
                  try {
                     var5 = this.regist(a, var1, c);
                  } catch (Throwable var188) {
                     boolean var208 = false;
                     break label1169;
                  }

                  if (var5 == null) {
                     break label1151;
                  }

                  try {
                     al.a("[Native] Native Crash Report enable.");
                     this.e.u = var5;
                     var5 = "-".concat(this.e.u);
                     if (!at.b && !this.e.h.contains(var5)) {
                        aa var195 = this.e;
                        var195.h = var195.h.concat("-").concat(this.e.u);
                     }
                  } catch (Throwable var187) {
                     boolean var209 = false;
                     break label1169;
                  }

                  try {
                     al.a("comInfo.sdkVersion %s", this.e.h);
                     this.k = true;
                     var5 = this.getRunningCpuAbi();
                     if (!TextUtils.isEmpty(var5)) {
                        this.e.e(var5);
                     }
                  } catch (Throwable var180) {
                     boolean var210 = false;
                     break label1169;
                  }

                  // $VF: monitorexit
                  return;
               }

               try {
                  al.c("[Native] Failed to load Bugly SO file.");
               } catch (Throwable var182) {
                  var10000 = var182;
                  boolean var211 = false;
                  break label1167;
               }
            } else {
               try {
                  var4 = this.i;
               } catch (Throwable var181) {
                  var10000 = var181;
                  boolean var212 = false;
                  break label1167;
               }

               label1139:
               if (var4) {
                  Class var6;
                  Class var7;
                  String var8;
                  String var197;
                  try {
                     var7 = int.class;
                     var6 = int.class;
                     var197 = a;
                     var8 = ab.d();
                  } catch (Throwable var186) {
                     boolean var213 = false;
                     break label1139;
                  }

                  byte var3 = 5;
                  byte var2;
                  if (var1) {
                     var2 = 1;
                  } else {
                     var2 = 5;
                  }

                  try {
                     var203 = (String)ap.a(
                        "com.tencent.feedback.eup.jni.NativeExceptionUpload",
                        "registNativeExceptionHandler2",
                        new Class[]{String.class, String.class, var7, var6},
                        new Object[]{var197, var8, var2, 1}
                     );
                  } catch (Throwable var185) {
                     boolean var214 = false;
                     break label1139;
                  }

                  var197 = var203;
                  if (var203 == null) {
                     try {
                        var7 = int.class;
                        String var204 = a;
                        var197 = ab.d();
                        aa.b();
                        var2 = aa.B();
                        var197 = (String)ap.a(
                           "com.tencent.feedback.eup.jni.NativeExceptionUpload",
                           "registNativeExceptionHandler",
                           new Class[]{String.class, String.class, var7},
                           new Object[]{var204, var197, var2}
                        );
                     } catch (Throwable var184) {
                        boolean var215 = false;
                        break label1139;
                     }
                  }

                  label1122:
                  if (var197 != null) {
                     try {
                        this.k = true;
                        this.e.u = var197;
                        var6 = boolean.class;
                        Boolean var200 = Boolean.TRUE;
                        ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", new Class[]{var6}, new Object[]{var200});
                     } catch (Throwable var183) {
                        boolean var216 = false;
                        break label1122;
                     }

                     byte var192 = var3;
                     if (var1) {
                        var192 = 1;
                     }

                     try {
                        ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "setLogMode", new Class[]{int.class}, new Object[]{Integer.valueOf(var192)});
                        var197 = this.getRunningCpuAbi();
                        if (!TextUtils.isEmpty(var197)) {
                           this.e.e(var197);
                        }
                     } catch (Throwable var179) {
                        boolean var217 = false;
                        break label1122;
                     }

                     // $VF: monitorexit
                     return;
                  }
               }
            }

            try {
               this.j = false;
               this.i = false;
            } catch (Throwable var178) {
               var10000 = var178;
               boolean var218 = false;
               break label1167;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var201 = var10000;
         // $VF: monitorexit
         throw var201;
      }

      // $VF: monitorexit
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(int var1, String var2) {
      if (!this.j) {
         return false;
      } else {
         label37:
         try {
            try {
               this.setNativeInfo(var1, var2);
               return true;
            } catch (UnsatisfiedLinkError var5) {
            }
         } catch (Throwable var6) {
            if (!al.a(var6)) {
               var6.printStackTrace();
            }
            break label37;
         }

         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(String var0, boolean var1) {
      boolean var2 = true;

      label140: {
         Throwable var10000;
         label129: {
            try {
               al.a("[Native] Trying to load so: %s", var0);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label129;
            }

            if (var1) {
               label123:
               try {
                  System.load(var0);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label123;
               }
            } else {
               label125:
               try {
                  System.loadLibrary(var0);
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var26 = false;
                  break label125;
               }
            }
            break label140;
         }

         Throwable var3 = var10000;
         var1 = false;
         al.d(var3.getMessage());
         al.d("[Native] Failed to load so: %s", var0);
         return var1;
      }

      try {
         al.a("[Native] Successfully loaded SO: %s", var0);
      } finally {
         ;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b(boolean var1) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label43:
      if (var1) {
         try {
            this.startNativeMonitor();
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label43;
         }

         // $VF: monitorexit
         return;
      } else {
         label42: {
            try {
               this.c();
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var9 = false;
               break label42;
            }

            // $VF: monitorexit
            return;
         }
      }

      Throwable var2 = var10000;
      // $VF: monitorexit
      throw var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c() {
      synchronized (this){} // $VF: monitorenter 

      label217: {
         label216: {
            Throwable var10000;
            label221: {
               try {
                  if (!this.k) {
                     al.d("[Native] Native crash report has already unregistered.");
                     break label217;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label221;
               }

               boolean var24 = false /* VF: Semaphore variable */;

               try {
                  var24 = true;
                  if (this.unregist() != null) {
                     al.a("[Native] Successfully closed native crash report.");
                     this.k = false;
                     var24 = false;
                     break label216;
                  }

                  var24 = false;
               } finally {
                  if (var24) {
                     label204:
                     try {
                        al.c("[Native] Failed to close native crash report.");
                        break label204;
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var41 = false;
                        break label221;
                     }
                  }
               }

               boolean var13 = false /* VF: Semaphore variable */;

               try {
                  var13 = true;
                  Class var2 = boolean.class;
                  Boolean var35 = Boolean.FALSE;
                  ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", new Class[]{var2}, new Object[]{var35});
                  this.k = false;
                  al.a("[Native] Successfully closed native crash report.");
                  var13 = false;
               } finally {
                  if (var13) {
                     try {
                        al.c("[Native] Failed to close native crash report.");
                        this.j = false;
                        this.i = false;
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var42 = false;
                        break label221;
                     }

                     // $VF: monitorexit
                     return;
                  }
               }

               // $VF: monitorexit
               return;
            }

            Throwable var1 = var10000;
            // $VF: monitorexit
            throw var1;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.l != var1) {
            al.a("user change native %b", var1);
            this.l = var1;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getDumpFilePath() {
      Class<NativeCrashHandler> var0 = NativeCrashHandler.class;
      synchronized (var0){} // $VF: monitorenter 

      String var1;
      try {
         var1 = a;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static NativeCrashHandler getInstance() {
      Class<NativeCrashHandler> var0 = NativeCrashHandler.class;
      synchronized (var0){} // $VF: monitorenter 

      NativeCrashHandler var1;
      try {
         var1 = b;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static NativeCrashHandler getInstance(Context var0, aa var1, as var2, ac var3, ak var4, boolean var5, String var6) {
      Class<NativeCrashHandler> var11 = NativeCrashHandler.class;
      synchronized (var11){} // $VF: monitorenter 

      try {
         if (b == null) {
            NativeCrashHandler var7 = new NativeCrashHandler(var0, var1, var2, var4, var5, var6);
            b = var7;
         }

         var10 = b;
      } finally {
         // $VF: monitorexit
      }

      return var10;
   }

   private native String getProperties(String var1);

   private native String getSoCpuAbi();

   public static boolean isShouldHandleInJava() {
      return n;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setDumpFilePath(String var0) {
      Class<NativeCrashHandler> var1 = NativeCrashHandler.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         a = var0;
      } finally {
         // $VF: monitorexit
      }
   }

   public static void setShouldHandleInJava(boolean var0) {
      n = var0;
      NativeCrashHandler var1 = b;
      if (var1 != null) {
         var1.a(999, String.valueOf(var0));
      }
   }

   @Override
   public boolean appendLogToNative(String param1, String param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.i Z
      // 04: ifne 10
      // 07: aload 0
      // 08: getfield com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.j Z
      // 0b: ifne 10
      // 0e: bipush 0
      // 0f: ireturn
      // 10: aload 1
      // 11: ifnull 78
      // 14: aload 2
      // 15: ifnull 78
      // 18: aload 3
      // 19: ifnonnull 1f
      // 1c: goto 78
      // 1f: aload 0
      // 20: getfield com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.j Z
      // 23: ifeq 2e
      // 26: aload 0
      // 27: aload 1
      // 28: aload 2
      // 29: aload 3
      // 2a: invokevirtual com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.appendNativeLog (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
      // 2d: ireturn
      // 2e: ldc "com.tencent.feedback.eup.jni.NativeExceptionUpload"
      // 30: ldc_w "appendNativeLog"
      // 33: bipush 3
      // 34: anewarray 190
      // 37: dup
      // 38: bipush 0
      // 39: ldc java/lang/String
      // 3b: aastore
      // 3c: dup
      // 3d: bipush 1
      // 3e: ldc java/lang/String
      // 40: aastore
      // 41: dup
      // 42: bipush 2
      // 43: ldc java/lang/String
      // 45: aastore
      // 46: bipush 3
      // 47: anewarray 4
      // 4a: dup
      // 4b: bipush 0
      // 4c: aload 1
      // 4d: aastore
      // 4e: dup
      // 4f: bipush 1
      // 50: aload 2
      // 51: aastore
      // 52: dup
      // 53: bipush 2
      // 54: aload 3
      // 55: aastore
      // 56: invokestatic com/tencent/bugly/proguard/ap.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 59: checkcast java/lang/Boolean
      // 5c: astore 1
      // 5d: aload 1
      // 5e: ifnull 6a
      // 61: aload 1
      // 62: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 65: istore 4
      // 67: iload 4
      // 69: ireturn
      // 6a: bipush 0
      // 6b: ireturn
      // 6c: astore 1
      // 6d: aload 1
      // 6e: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 71: ifne 78
      // 74: aload 1
      // 75: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 78: bipush 0
      // 79: ireturn
      // 7a: astore 1
      // 7b: goto 78
   }

   protected native boolean appendNativeLog(String var1, String var2, String var3);

   protected native boolean appendWholeNativeLog(String var1);

   public void checkUploadRecordCrash() {
      this.f
         .a(
            new Runnable(this) {
               final NativeCrashHandler a;

               {
                  this.a = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void run() {
                  if (!ap.a(this.a.d, "native_record_lock")) {
                     al.a("[Native] Failed to lock file for handling native crash record.");
                  } else {
                     if (!NativeCrashHandler.n) {
                        NativeCrashHandler.a(this.a, "false");
                     }

                     CrashDetailBean var17 = be.a(this.a.d, NativeCrashHandler.a, this.a.g);
                     if (var17 != null) {
                        al.a("[Native] Get crash from native record.");
                        if (!this.a.m.a(var17, true)) {
                           this.a.m.b(var17, false);
                        }

                        be.a(false, NativeCrashHandler.a);
                     }

                     NativeCrashHandler var18 = this.a;
                     long var9 = ap.b();
                     long var13 = at.j;
                     long var11 = ap.b();
                     File var110 = new File(NativeCrashHandler.a);
                     label695:
                     if (var110.exists() && var110.isDirectory()) {
                        Throwable var10000;
                        label702: {
                           try {
                              var111 = var110.listFiles();
                           } catch (Throwable var109) {
                              var10000 = var109;
                              boolean var10001 = false;
                              break label702;
                           }

                           if (var111 == null) {
                              break label695;
                           }

                           try {
                              if (var111.length == 0) {
                                 break label695;
                              }
                           } catch (Throwable var108) {
                              var10000 = var108;
                              boolean var114 = false;
                              break label702;
                           }

                           try {
                              Comparator var19 = new Comparator<File>(var18) {
                                 final NativeCrashHandler a;

                                 {
                                    this.a = var1;
                                 }
                              };
                              Arrays.sort(var111, var19);
                           } catch (Throwable var107) {
                              var10000 = var107;
                              boolean var115 = false;
                              break label702;
                           }

                           long var7 = 0L;

                           int var2;
                           try {
                              var2 = var111.length;
                           } catch (Throwable var106) {
                              var10000 = var106;
                              boolean var116 = false;
                              break label702;
                           }

                           int var4 = 0;
                           int var5 = 0;
                           int var1 = 0;

                           while (var4 < var2) {
                              File var113 = var111[var4];

                              long var15;
                              try {
                                 var15 = var113.lastModified();
                                 var7 += var113.length();
                              } catch (Throwable var103) {
                                 var10000 = var103;
                                 boolean var117 = false;
                                 break label702;
                              }

                              int var3;
                              label673: {
                                 label704: {
                                    if (var15 >= var9 - var13 && var15 < var11 + 86400000L) {
                                       try {
                                          if (var7 < at.i) {
                                             break label704;
                                          }
                                       } catch (Throwable var105) {
                                          var10000 = var105;
                                          boolean var118 = false;
                                          break label702;
                                       }
                                    }

                                    try {
                                       al.a("[Native] Delete record file: %s", var113.getAbsolutePath());
                                    } catch (Throwable var102) {
                                       var10000 = var102;
                                       boolean var119 = false;
                                       break label702;
                                    }

                                    int var6 = var5 + 1;
                                    var5 = var6;
                                    var3 = var1;

                                    try {
                                       if (!var113.delete()) {
                                          break label673;
                                       }
                                    } catch (Throwable var104) {
                                       var10000 = var104;
                                       boolean var120 = false;
                                       break label702;
                                    }

                                    var3 = var1 + 1;
                                    var5 = var6;
                                    break label673;
                                 }

                                 var3 = var1;
                              }

                              var4++;
                              var1 = var3;
                           }

                           label651:
                           try {
                              al.c("[Native] Number of record files overdue: %d, has deleted: %d", var5, var1);
                              break label695;
                           } catch (Throwable var101) {
                              var10000 = var101;
                              boolean var121 = false;
                              break label651;
                           }
                        }

                        Throwable var112 = var10000;
                        al.a(var112);
                     }

                     ap.b(this.a.d, "native_record_lock");
                  }
               }
            }
         );
   }

   public void disableCatchAnrTrace() {
      if (VERSION.SDK_INT > 19) {
         c = 1;
      }
   }

   public void dumpAnrNativeStack() {
      this.a(19, "1");
   }

   public void enableCatchAnrTrace() {
      if (VERSION.SDK_INT > 19) {
         c |= 2;
      }
   }

   public boolean filterSigabrtSysLog() {
      return this.a(998, "true");
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String getLogFromNative() {
      if (!this.i && !this.j) {
         return null;
      } else {
         label48:
         try {
            try {
               if (this.j) {
                  return this.getNativeLog();
               }

               return (String)ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "getNativeLog", null, null);
            } catch (UnsatisfiedLinkError var4) {
            }
         } catch (Throwable var5) {
            if (!al.a(var5)) {
               var5.printStackTrace();
            }
            break label48;
         }

         return null;
      }
   }

   public NativeExceptionHandler getNativeExceptionHandler() {
      return this.g;
   }

   protected native String getNativeKeyValueList();

   protected native String getNativeLog();

   public String getRunningCpuAbi() {
      try {
         return this.getSoCpuAbi();
      } finally {
         al.d("get so cpu abi failed，please upgrade bugly so version");
         return "";
      }
   }

   public String getSystemProperty(String var1) {
      return !this.j && !this.i ? "fail" : this.getProperties(var1);
   }

   public boolean isEnableCatchAnrTrace() {
      return (c & 2) == 2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isUserOpened() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.l;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onStrategyChanged(StrategyBean var1) {
      label128: {
         Throwable var10000;
         label130: {
            synchronized (this){} // $VF: monitorenter 
            if (var1 != null) {
               try {
                  if (var1.f != this.k) {
                     al.d("server native changed to %b", var1.f);
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label130;
               }
            }

            boolean var2;
            label122: {
               label121: {
                  try {
                     if (ac.a().c().f && this.l) {
                        break label121;
                     }
                  } catch (Throwable var13) {
                     var10000 = var13;
                     boolean var16 = false;
                     break label130;
                  }

                  var2 = false;
                  break label122;
               }

               var2 = true;
            }

            label112:
            try {
               if (var2 != this.k) {
                  al.a("native changed to %b", var2);
                  this.b(var2);
               }
               break label128;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label112;
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
   }

   public boolean putKeyValueToNative(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.i Z
      // 04: ifne 10
      // 07: aload 0
      // 08: getfield com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.j Z
      // 0b: ifne 10
      // 0e: bipush 0
      // 0f: ireturn
      // 10: aload 1
      // 11: ifnull 68
      // 14: aload 2
      // 15: ifnonnull 1b
      // 18: goto 68
      // 1b: aload 0
      // 1c: getfield com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.j Z
      // 1f: ifeq 29
      // 22: aload 0
      // 23: aload 1
      // 24: aload 2
      // 25: invokevirtual com/tencent/bugly/crashreport/crash/jni/NativeCrashHandler.putNativeKeyValue (Ljava/lang/String;Ljava/lang/String;)Z
      // 28: ireturn
      // 29: ldc "com.tencent.feedback.eup.jni.NativeExceptionUpload"
      // 2b: ldc_w "putNativeKeyValue"
      // 2e: bipush 2
      // 2f: anewarray 190
      // 32: dup
      // 33: bipush 0
      // 34: ldc java/lang/String
      // 36: aastore
      // 37: dup
      // 38: bipush 1
      // 39: ldc java/lang/String
      // 3b: aastore
      // 3c: bipush 2
      // 3d: anewarray 4
      // 40: dup
      // 41: bipush 0
      // 42: aload 1
      // 43: aastore
      // 44: dup
      // 45: bipush 1
      // 46: aload 2
      // 47: aastore
      // 48: invokestatic com/tencent/bugly/proguard/ap.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 4b: checkcast java/lang/Boolean
      // 4e: astore 1
      // 4f: aload 1
      // 50: ifnull 5a
      // 53: aload 1
      // 54: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 57: istore 3
      // 58: iload 3
      // 59: ireturn
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: astore 1
      // 5d: aload 1
      // 5e: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 61: ifne 68
      // 64: aload 1
      // 65: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 68: bipush 0
      // 69: ireturn
      // 6a: astore 1
      // 6b: goto 68
   }

   protected native boolean putNativeKeyValue(String var1, String var2);

   protected native String regist(String var1, boolean var2, int var3);

   public void removeEmptyNativeRecordFiles() {
      be.c(a);
   }

   protected native String removeNativeKeyValue(String var1);

   public void resendSigquit() {
      this.a(20, "");
   }

   public boolean setNativeAppChannel(String var1) {
      return this.a(12, var1);
   }

   public boolean setNativeAppPackage(String var1) {
      return this.a(13, var1);
   }

   public boolean setNativeAppVersion(String var1) {
      return this.a(10, var1);
   }

   protected native void setNativeInfo(int var1, String var2);

   @Override
   public boolean setNativeIsAppForeground(boolean var1) {
      String var2;
      if (var1) {
         var2 = "true";
      } else {
         var2 = "false";
      }

      return this.a(14, var2);
   }

   public boolean setNativeLaunchTime(long var1) {
      try {
         return this.a(15, String.valueOf(var1));
      } catch (NumberFormatException var5) {
         if (!al.a(var5)) {
            var5.printStackTrace();
         }

         return false;
      }
   }

   public boolean setNativeUserId(String var1) {
      return this.a(11, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setUserOpened(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      label122: {
         Throwable var10000;
         label126: {
            boolean var2;
            ac var3;
            try {
               this.c(var1);
               var2 = this.isUserOpened();
               var3 = ac.a();
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label126;
            }

            var1 = var2;
            label117:
            if (var3 != null) {
               label115: {
                  if (var2) {
                     try {
                        if (var3.c().f) {
                           break label115;
                        }
                     } catch (Throwable var14) {
                        var10000 = var14;
                        boolean var18 = false;
                        break label126;
                     }
                  }

                  var1 = false;
                  break label117;
               }

               var1 = true;
            }

            label108:
            try {
               if (var1 != this.k) {
                  al.a("native changed to %b", var1);
                  this.b(var1);
               }
               break label122;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break label108;
            }
         }

         Throwable var17 = var10000;
         // $VF: monitorexit
         throw var17;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void startNativeMonitor() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label937: {
         label941: {
            try {
               if (!this.j && !this.i) {
                  break label941;
               }
            } catch (Throwable var160) {
               var10000 = var160;
               boolean var10001 = false;
               break label937;
            }

            try {
               this.a(this.h);
            } catch (Throwable var159) {
               var10000 = var159;
               boolean var164 = false;
               break label937;
            }

            // $VF: monitorexit
            return;
         }

         boolean var1;
         label919: {
            label918: {
               try {
                  if (!ap.b(this.e.t)) {
                     break label918;
                  }
               } catch (Throwable var158) {
                  var10000 = var158;
                  boolean var165 = false;
                  break label937;
               }

               var1 = false;
               break label919;
            }

            var1 = true;
         }

         label939: {
            label940: {
               try {
                  if (!at.b) {
                     break label940;
                  }
               } catch (Throwable var157) {
                  var10000 = var157;
                  boolean var166 = false;
                  break label937;
               }

               String var3 = "Bugly_Native";
               if (var1) {
                  try {
                     var3 = this.e.t;
                  } catch (Throwable var156) {
                     var10000 = var156;
                     boolean var167 = false;
                     break label937;
                  }
               }

               boolean var2;
               try {
                  var2 = a(var3, var1);
                  this.j = var2;
               } catch (Throwable var155) {
                  var10000 = var155;
                  boolean var168 = false;
                  break label937;
               }

               if (!var2 && !var1) {
                  try {
                     this.i = a("NativeRQD", false);
                  } catch (Throwable var154) {
                     var10000 = var154;
                     boolean var169 = false;
                     break label937;
                  }
               }
               break label939;
            }

            String var162 = "Bugly_Native";

            String var4;
            try {
               var4 = this.e.t;
            } catch (Throwable var153) {
               var10000 = var153;
               boolean var170 = false;
               break label937;
            }

            if (!var1) {
               try {
                  this.e.getClass();
               } catch (Throwable var152) {
                  var10000 = var152;
                  boolean var171 = false;
                  break label937;
               }
            } else {
               var162 = var4;
            }

            try {
               this.j = a(var162, var1);
            } catch (Throwable var151) {
               var10000 = var151;
               boolean var172 = false;
               break label937;
            }
         }

         label886: {
            try {
               if (this.j) {
                  break label886;
               }

               var1 = this.i;
            } catch (Throwable var150) {
               var10000 = var150;
               boolean var173 = false;
               break label937;
            }

            if (!var1) {
               // $VF: monitorexit
               return;
            }
         }

         try {
            this.a(this.h);
            this.setNativeAppVersion(this.e.o);
            this.setNativeAppChannel(this.e.s);
            this.setNativeAppPackage(this.e.c);
            this.setNativeUserId(this.e.f());
            this.setNativeIsAppForeground(this.e.a());
            this.setNativeLaunchTime(this.e.a);
         } catch (Throwable var149) {
            var10000 = var149;
            boolean var174 = false;
            break label937;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var163 = var10000;
      // $VF: monitorexit
      throw var163;
   }

   protected native void testCrash();

   public void testNativeCrash() {
      if (!this.j) {
         al.d("[Native] Bugly SO file has not been load.");
      } else {
         this.testCrash();
      }
   }

   public void testNativeCrash(boolean var1, boolean var2, boolean var3) {
      this.a(16, String.valueOf(var1));
      this.a(17, String.valueOf(var2));
      this.a(18, String.valueOf(var3));
      this.testNativeCrash();
   }

   public void unBlockSigquit(boolean var1) {
      if (var1) {
         this.a(21, "true");
      } else {
         this.a(21, "false");
      }
   }

   protected native String unregist();
}
