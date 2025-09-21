package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class ao {
   public static boolean a;
   public static boolean b;
   private static SimpleDateFormat c;
   private static int d;
   private static StringBuilder e;
   private static StringBuilder f;
   private static boolean g;
   private static ao.a h;
   private static String i;
   private static String j;
   private static Context k;
   private static String l;
   private static boolean m;
   private static boolean n;
   private static ExecutorService o;
   private static int p;
   private static final Object q = new Object();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      try {
         SimpleDateFormat var0 = new SimpleDateFormat("MM-dd HH:mm:ss");
         c = var0;
      } catch (Throwable var2) {
         al.b(var2.getCause());
         return;
      }
   }

   private static String a(String var0, String var1, String var2, long var3) {
      e.setLength(0);
      String var5 = var2;
      if (var2.length() > 30720) {
         var5 = var2.substring(var2.length() - 30720, var2.length() - 1);
      }

      Date var7 = new Date();
      SimpleDateFormat var6 = c;
      if (var6 != null) {
         var2 = var6.format(var7);
      } else {
         var2 = var7.toString();
      }

      StringBuilder var9 = e;
      var9.append(var2);
      var9.append(" ");
      var9.append(p);
      var9.append(" ");
      var9.append(var3);
      var9.append(" ");
      var9.append(var0);
      var9.append(" ");
      var9.append(var1);
      var9.append(": ");
      var9.append(var5);
      var9.append("\u0001\r\n");
      return e.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(int var0) {
      Object var1 = q;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label173: {
         try {
            d = var0;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label173;
         }

         if (var0 < 0) {
            try {
               d = 0;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var33 = false;
               break label173;
            }
         } else if (var0 > 30720) {
            try {
               d = 30720;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var34 = false;
               break label173;
            }
         }

         label159:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var35 = false;
            break label159;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var36 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Context var0) {
      Class<ao> var2 = ao.class;
      synchronized (var2){} // $VF: monitorenter 

      label151: {
         Throwable var10000;
         label155: {
            try {
               if (m) {
                  break label151;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label155;
            }

            if (var0 == null) {
               break label151;
            }

            boolean var1;
            try {
               var1 = b;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var28 = false;
               break label155;
            }

            if (!var1) {
               break label151;
            }

            label133:
            try {
               o = Executors.newSingleThreadExecutor();
               StringBuilder var3 = new StringBuilder(0);
               f = var3;
               var3 = new StringBuilder(0);
               e = var3;
               k = var0;
               aa var24 = aa.a(var0);
               i = var24.d;
               j = "";
               StringBuilder var25 = new StringBuilder();
               var25.append(k.getFilesDir().getPath());
               var25.append("/buglylog_");
               var25.append(i);
               var25.append("_");
               var25.append(j);
               var25.append(".txt");
               l = var25.toString();
               p = Process.myPid();
            } finally {
               break label133;
            }

            try {
               m = true;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break label155;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var26 = var10000;
         // $VF: monitorexit
         throw var26;
      }

      // $VF: monitorexit
   }

   public static void a(String param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/tencent/bugly/proguard/ao
      // 02: astore 4
      // 04: aload 4
      // 06: monitorenter
      // 07: getstatic com/tencent/bugly/proguard/ao.m Z
      // 0a: ifeq 66
      // 0d: getstatic com/tencent/bugly/proguard/ao.b Z
      // 10: istore 3
      // 11: iload 3
      // 12: ifne 18
      // 15: goto 66
      // 18: getstatic com/tencent/bugly/proguard/ao.n Z
      // 1b: ifeq 3d
      // 1e: getstatic com/tencent/bugly/proguard/ao.o Ljava/util/concurrent/ExecutorService;
      // 21: astore 5
      // 23: new com/tencent/bugly/proguard/ao$1
      // 26: astore 6
      // 28: aload 6
      // 2a: aload 0
      // 2b: aload 1
      // 2c: aload 2
      // 2d: invokespecial com/tencent/bugly/proguard/ao$1.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 30: aload 5
      // 32: aload 6
      // 34: invokeinterface java/util/concurrent/ExecutorService.execute (Ljava/lang/Runnable;)V 2
      // 39: aload 4
      // 3b: monitorexit
      // 3c: return
      // 3d: getstatic com/tencent/bugly/proguard/ao.o Ljava/util/concurrent/ExecutorService;
      // 40: astore 5
      // 42: new com/tencent/bugly/proguard/ao$2
      // 45: astore 6
      // 47: aload 6
      // 49: aload 0
      // 4a: aload 1
      // 4b: aload 2
      // 4c: invokespecial com/tencent/bugly/proguard/ao$2.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 4f: aload 5
      // 51: aload 6
      // 53: invokeinterface java/util/concurrent/ExecutorService.execute (Ljava/lang/Runnable;)V 2
      // 58: aload 4
      // 5a: monitorexit
      // 5b: return
      // 5c: astore 0
      // 5d: aload 0
      // 5e: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/Throwable;)Z
      // 61: pop
      // 62: aload 4
      // 64: monitorexit
      // 65: return
      // 66: aload 4
      // 68: monitorexit
      // 69: return
      // 6a: astore 0
      // 6b: aload 4
      // 6d: monitorexit
      // 6e: aload 0
      // 6f: athrow
   }

   public static void a(String var0, String var1, Throwable var2) {
      if (var2 != null) {
         String var4 = var2.getMessage();
         String var3 = var4;
         if (var4 == null) {
            var3 = "";
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append('\n');
         var5.append(ap.b(var2));
         a(var0, var1, var5.toString());
      }
   }

   public static byte[] a() {
      if (a) {
         return !b ? null : ap.a(f.toString(), "BuglyLog.txt");
      } else {
         return c();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String b() {
      Throwable var10000;
      label61: {
         aa var0;
         try {
            var0 = aa.b();
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label61;
         }

         if (var0 == null) {
            return null;
         }

         label54:
         try {
            if (var0.N != null) {
               return var0.N.getLogFromNative();
            }

            return null;
         } catch (Throwable var5) {
            var10000 = var5;
            boolean var8 = false;
            break label54;
         }
      }

      Throwable var7 = var10000;
      if (!al.a(var7)) {
         var7.printStackTrace();
      }

      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] c() {
      if (!b) {
         return null;
      } else {
         if (n) {
            al.a("[LogUtil] Get user log from native.");
            String var0 = b();
            if (var0 != null) {
               al.a("[LogUtil] Got user log from native: %d bytes", var0.length());
               return ap.a(var0, "BuglyNativeLog.txt");
            }
         }

         StringBuilder var1 = new StringBuilder();
         Object var45 = q;
         synchronized (var45){} // $VF: monitorenter 

         Throwable var10000;
         label314: {
            ao.a var2;
            try {
               var2 = h;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label314;
            }

            if (var2 != null) {
               try {
                  if (var2.a && h.b != null && h.b.length() > 0L) {
                     var1.append(ap.a(h.b, 30720, true));
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var48 = false;
                  break label314;
               }
            }

            try {
               var47 = f;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var49 = false;
               break label314;
            }

            if (var47 != null) {
               try {
                  if (var47.length() > 0) {
                     var1.append(f.toString());
                  }
               } catch (Throwable var41) {
                  var10000 = var41;
                  boolean var50 = false;
                  break label314;
               }
            }

            label291:
            try {
               // $VF: monitorexit
               return ap.a(var1.toString(), "BuglyLog.txt");
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var51 = false;
               break label291;
            }
         }

         while (true) {
            Throwable var46 = var10000;

            try {
               // $VF: monitorexit
               throw var46;
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var52 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean d(String var0, String var1, String var2) {
      Throwable var10000;
      label61: {
         aa var4;
         try {
            var4 = aa.b();
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label61;
         }

         if (var4 == null) {
            return false;
         }

         label54:
         try {
            if (var4.N != null) {
               return var4.N.appendLogToNative(var0, var1, var2);
            }

            return false;
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var12 = false;
            break label54;
         }
      }

      Throwable var11 = var10000;
      if (!al.a(var11)) {
         var11.printStackTrace();
      }

      return false;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void e(String var0, String var1, String var2) {
      Class<ao> var3 = ao.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         if (!a) {
            g(var0, var1, var2);
            return;
         }

         f(var0, var1, var2);
      } finally {
         // $VF: monitorexit
      }
   }

   private static void f(String param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/tencent/bugly/proguard/ao
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: aload 0
      // 06: aload 1
      // 07: aload 2
      // 08: invokestatic android/os/Process.myTid ()I
      // 0b: i2l
      // 0c: invokestatic com/tencent/bugly/proguard/ao.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;
      // 0f: astore 1
      // 10: getstatic com/tencent/bugly/proguard/ao.q Ljava/lang/Object;
      // 13: astore 0
      // 14: aload 0
      // 15: monitorenter
      // 16: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 19: aload 1
      // 1a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d: pop
      // 1e: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 21: invokevirtual java/lang/StringBuilder.length ()I
      // 24: getstatic com/tencent/bugly/proguard/ao.d I
      // 27: if_icmplt 4d
      // 2a: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 2d: astore 1
      // 2e: aload 1
      // 2f: bipush 0
      // 30: aload 1
      // 31: ldc "\u0001\r\n"
      // 33: invokevirtual java/lang/StringBuilder.indexOf (Ljava/lang/String;)I
      // 36: bipush 1
      // 37: iadd
      // 38: invokevirtual java/lang/StringBuilder.delete (II)Ljava/lang/StringBuilder;
      // 3b: putstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 3e: goto 4d
      // 41: astore 1
      // 42: aload 1
      // 43: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/Throwable;)Z
      // 46: ifne 4d
      // 49: aload 1
      // 4a: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 4d: aload 0
      // 4e: monitorexit
      // 4f: aload 3
      // 50: monitorexit
      // 51: return
      // 52: astore 1
      // 53: aload 0
      // 54: monitorexit
      // 55: aload 1
      // 56: athrow
      // 57: astore 0
      // 58: aload 3
      // 59: monitorexit
      // 5a: aload 0
      // 5b: athrow
   }

   private static void g(String param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/tencent/bugly/proguard/ao
      // 02: astore 6
      // 04: aload 6
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: aload 2
      // 0a: invokestatic android/os/Process.myTid ()I
      // 0d: i2l
      // 0e: invokestatic com/tencent/bugly/proguard/ao.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;
      // 11: astore 1
      // 12: getstatic com/tencent/bugly/proguard/ao.q Ljava/lang/Object;
      // 15: astore 0
      // 16: aload 0
      // 17: monitorenter
      // 18: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 1b: aload 1
      // 1c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f: pop
      // 20: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 23: invokevirtual java/lang/StringBuilder.length ()I
      // 26: istore 3
      // 27: getstatic com/tencent/bugly/proguard/ao.d I
      // 2a: istore 4
      // 2c: iload 3
      // 2d: iload 4
      // 2f: if_icmpgt 38
      // 32: aload 0
      // 33: monitorexit
      // 34: aload 6
      // 36: monitorexit
      // 37: return
      // 38: getstatic com/tencent/bugly/proguard/ao.g Z
      // 3b: istore 5
      // 3d: iload 5
      // 3f: ifeq 48
      // 42: aload 0
      // 43: monitorexit
      // 44: aload 6
      // 46: monitorexit
      // 47: return
      // 48: bipush 1
      // 49: putstatic com/tencent/bugly/proguard/ao.g Z
      // 4c: getstatic com/tencent/bugly/proguard/ao.h Lcom/tencent/bugly/proguard/ao$a;
      // 4f: astore 1
      // 50: aload 1
      // 51: ifnonnull 66
      // 54: new com/tencent/bugly/proguard/ao$a
      // 57: astore 1
      // 58: aload 1
      // 59: getstatic com/tencent/bugly/proguard/ao.l Ljava/lang/String;
      // 5c: invokespecial com/tencent/bugly/proguard/ao$a.<init> (Ljava/lang/String;)V
      // 5f: aload 1
      // 60: putstatic com/tencent/bugly/proguard/ao.h Lcom/tencent/bugly/proguard/ao$a;
      // 63: goto 8f
      // 66: aload 1
      // 67: getfield com/tencent/bugly/proguard/ao$a.b Ljava/io/File;
      // 6a: ifnull 88
      // 6d: getstatic com/tencent/bugly/proguard/ao.h Lcom/tencent/bugly/proguard/ao$a;
      // 70: getfield com/tencent/bugly/proguard/ao$a.b Ljava/io/File;
      // 73: invokevirtual java/io/File.length ()J
      // 76: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 79: invokevirtual java/lang/StringBuilder.length ()I
      // 7c: i2l
      // 7d: ladd
      // 7e: getstatic com/tencent/bugly/proguard/ao.h Lcom/tencent/bugly/proguard/ao$a;
      // 81: getfield com/tencent/bugly/proguard/ao$a.c J
      // 84: lcmp
      // 85: ifle 8f
      // 88: getstatic com/tencent/bugly/proguard/ao.h Lcom/tencent/bugly/proguard/ao$a;
      // 8b: invokevirtual com/tencent/bugly/proguard/ao$a.a ()Z
      // 8e: pop
      // 8f: getstatic com/tencent/bugly/proguard/ao.h Lcom/tencent/bugly/proguard/ao$a;
      // 92: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // 95: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 98: invokevirtual com/tencent/bugly/proguard/ao$a.a (Ljava/lang/String;)Z
      // 9b: ifeq a9
      // 9e: getstatic com/tencent/bugly/proguard/ao.f Ljava/lang/StringBuilder;
      // a1: bipush 0
      // a2: invokevirtual java/lang/StringBuilder.setLength (I)V
      // a5: bipush 0
      // a6: putstatic com/tencent/bugly/proguard/ao.g Z
      // a9: aload 0
      // aa: monitorexit
      // ab: aload 6
      // ad: monitorexit
      // ae: return
      // af: astore 1
      // b0: aload 0
      // b1: monitorexit
      // b2: aload 1
      // b3: athrow
      // b4: astore 0
      // b5: aload 6
      // b7: monitorexit
      // b8: aload 0
      // b9: athrow
      // ba: astore 1
      // bb: goto a9
   }

   public static final class a {
      boolean a;
      File b;
      long c = 30720L;
      private String d;
      private long e;

      public a(String var1) {
         if (var1 != null && !var1.equals("")) {
            this.d = var1;
            this.a = this.a();
         }
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      final boolean a() {
         try {
            File var1 = new File(this.d);
            this.b = var1;
            if (var1.exists() && !this.b.delete()) {
               this.a = false;
               return false;
            } else if (!this.b.createNewFile()) {
               this.a = false;
               return false;
            } else {
               return true;
            }
         } catch (Throwable var3) {
            al.a(var3);
            this.a = false;
            return false;
         }
      }

      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public final boolean a(String var1) {
         if (!this.a) {
            return false;
         } else {
            Object var3 = null;

            FileOutputStream var4;
            try {
               var4 = new FileOutputStream(this.b, true);
            } catch (Throwable var25) {
               Throwable var2 = var25;
               Object var26 = var3;

               try {
                  al.a(var2);
                  this.a = false;
               } finally {
                  if (var3 != null) {
                     try {
                        var26.close();
                     } catch (IOException var21) {
                     }
                  }
               }

               return false;
            }

            try {
               byte[] var27 = var1.getBytes("UTF-8");
               var4.write(var27);
               var4.flush();
               var4.close();
               this.e += (long)var27.length;
               this.a = true;
            } finally {
               ;
            }

            try {
               var4.close();
            } catch (IOException var22) {
            }

            return true;
         }
      }
   }
}
