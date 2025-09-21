package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

public final class ai {
   private static ai b;
   public ah a;
   private final w c;
   private final Context d;
   private Map<Integer, Long> e = new HashMap<>();
   private long f;
   private long g;
   private LinkedBlockingQueue<Runnable> h = new LinkedBlockingQueue<>();
   private LinkedBlockingQueue<Runnable> i = new LinkedBlockingQueue<>();
   private final Object j = new Object();
   private long k = 0L;
   private int l = 0;

   private ai(Context var1) {
      this.d = var1;
      this.c = w.a();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ai a() {
      Class<ai> var0 = ai.class;
      synchronized (var0){} // $VF: monitorenter 

      ai var1;
      try {
         var1 = b;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ai a(Context var0) {
      Class<ai> var1 = ai.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (b == null) {
            ai var2 = new ai(var0);
            b = var2;
         }

         var5 = b;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   private void a(int var1, int var2, byte[] var3, String var4, String var5, ah var6, boolean var7) {
      label45: {
         aj var8;
         try {
            var8 = new aj;
         } finally {
            break label45;
         }

         label42:
         try {
            var8./* $VF: Unable to resugar constructor */<init>(this.d, var1, var2, var3, var4, var5, var6, 0, 0, false);
            this.a(var8, var7, false, 0L);
            return;
         } finally {
            break label42;
         }
      }

      if (!al.a(var3)) {
         var3.printStackTrace();
      }
   }

   private void a(int param1, LinkedBlockingQueue<Runnable> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic com/tencent/bugly/proguard/ak.a ()Lcom/tencent/bugly/proguard/ak;
      // 03: astore 5
      // 05: iload 1
      // 06: ifle 2c
      // 09: ldc "[UploadManager] Execute urgent upload tasks of queue which has %d tasks (pid=%d | tid=%d)"
      // 0b: bipush 3
      // 0c: anewarray 4
      // 0f: dup
      // 10: bipush 0
      // 11: iload 1
      // 12: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15: aastore
      // 16: dup
      // 17: bipush 1
      // 18: invokestatic android/os/Process.myPid ()I
      // 1b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e: aastore
      // 1f: dup
      // 20: bipush 2
      // 21: invokestatic android/os/Process.myTid ()I
      // 24: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27: aastore
      // 28: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2b: pop
      // 2c: bipush 0
      // 2d: istore 3
      // 2e: iload 3
      // 2f: iload 1
      // 30: if_icmpge c6
      // 33: aload 2
      // 34: invokevirtual java/util/concurrent/LinkedBlockingQueue.poll ()Ljava/lang/Object;
      // 37: checkcast java/lang/Runnable
      // 3a: astore 6
      // 3c: aload 6
      // 3e: ifnull c6
      // 41: aload 0
      // 42: getfield com/tencent/bugly/proguard/ai.j Ljava/lang/Object;
      // 45: astore 4
      // 47: aload 4
      // 49: monitorenter
      // 4a: aload 0
      // 4b: getfield com/tencent/bugly/proguard/ai.l I
      // 4e: bipush 2
      // 4f: if_icmplt 65
      // 52: aload 5
      // 54: ifnull 65
      // 57: aload 5
      // 59: aload 6
      // 5b: invokevirtual com/tencent/bugly/proguard/ak.a (Ljava/lang/Runnable;)Z
      // 5e: pop
      // 5f: aload 4
      // 61: monitorexit
      // 62: goto ba
      // 65: aload 4
      // 67: monitorexit
      // 68: ldc "[UploadManager] Create and start a new thread to execute a upload task: %s"
      // 6a: bipush 1
      // 6b: anewarray 4
      // 6e: dup
      // 6f: bipush 0
      // 70: ldc "BUGLY_ASYNC_UPLOAD"
      // 72: aastore
      // 73: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 76: pop
      // 77: new com/tencent/bugly/proguard/ai$1
      // 7a: dup
      // 7b: aload 0
      // 7c: aload 6
      // 7e: invokespecial com/tencent/bugly/proguard/ai$1.<init> (Lcom/tencent/bugly/proguard/ai;Ljava/lang/Runnable;)V
      // 81: ldc "BUGLY_ASYNC_UPLOAD"
      // 83: invokestatic com/tencent/bugly/proguard/ap.a (Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Thread;
      // 86: ifnull a8
      // 89: aload 0
      // 8a: getfield com/tencent/bugly/proguard/ai.j Ljava/lang/Object;
      // 8d: astore 4
      // 8f: aload 4
      // 91: monitorenter
      // 92: aload 0
      // 93: aload 0
      // 94: getfield com/tencent/bugly/proguard/ai.l I
      // 97: bipush 1
      // 98: iadd
      // 99: putfield com/tencent/bugly/proguard/ai.l I
      // 9c: aload 4
      // 9e: monitorexit
      // 9f: goto ba
      // a2: astore 2
      // a3: aload 4
      // a5: monitorexit
      // a6: aload 2
      // a7: athrow
      // a8: ldc "[UploadManager] Failed to start a thread to execute asynchronous upload task,will try again next time."
      // aa: bipush 0
      // ab: anewarray 4
      // ae: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // b1: pop
      // b2: aload 0
      // b3: aload 6
      // b5: bipush 1
      // b6: invokespecial com/tencent/bugly/proguard/ai.a (Ljava/lang/Runnable;Z)Z
      // b9: pop
      // ba: iinc 3 1
      // bd: goto 2e
      // c0: astore 2
      // c1: aload 4
      // c3: monitorexit
      // c4: aload 2
      // c5: athrow
      // c6: return
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(Runnable var1, long var2) {
      if (var1 == null) {
         al.d("[UploadManager] Upload task should not be null");
      } else {
         al.c("[UploadManager] Execute synchronized upload task (pid=%d | tid=%d)", Process.myPid(), Process.myTid());
         Thread var4 = ap.a(var1, "BUGLY_SYNC_UPLOAD");
         if (var4 == null) {
            al.e("[UploadManager] Failed to start a thread to execute synchronized upload task, add it to queue.");
            this.a(var1, true);
         } else {
            try {
               var4.join(var2);
            } catch (Throwable var6) {
               al.e("[UploadManager] Failed to join upload synchronized task with message: %s. Add it to queue.", var6.getMessage());
               this.a(var1, true);
               this.b();
               return;
            }
         }
      }
   }

   private void a(Runnable var1, boolean var2, boolean var3, long var4) {
      al.c("[UploadManager] Add upload task (pid=%d | tid=%d)", Process.myPid(), Process.myTid());
      if (var3) {
         this.a(var1, var4);
      } else {
         this.a(var1, var2);
         this.b();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(LinkedBlockingQueue<Runnable> var0, LinkedBlockingQueue<Runnable> var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         Runnable var4 = (Runnable)var0.peek();
         if (var4 == null) {
            break;
         }

         try {
            var1.put(var4);
            var0.poll();
         } catch (Throwable var6) {
            al.e("[UploadManager] Failed to add upload task to temp urgent queue: %s", var6.getMessage());
            continue;
         }
      }
   }

   private boolean a(Runnable param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnonnull 10
      // 04: ldc "[UploadManager] Upload task should not be null"
      // 06: bipush 0
      // 07: anewarray 4
      // 0a: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0d: pop
      // 0e: bipush 0
      // 0f: ireturn
      // 10: ldc "[UploadManager] Add upload task to queue (pid=%d | tid=%d)"
      // 12: bipush 2
      // 13: anewarray 4
      // 16: dup
      // 17: bipush 0
      // 18: invokestatic android/os/Process.myPid ()I
      // 1b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e: aastore
      // 1f: dup
      // 20: bipush 1
      // 21: invokestatic android/os/Process.myTid ()I
      // 24: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27: aastore
      // 28: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2b: pop
      // 2c: aload 0
      // 2d: getfield com/tencent/bugly/proguard/ai.j Ljava/lang/Object;
      // 30: astore 3
      // 31: aload 3
      // 32: monitorenter
      // 33: iload 2
      // 34: ifeq 42
      // 37: aload 0
      // 38: getfield com/tencent/bugly/proguard/ai.h Ljava/util/concurrent/LinkedBlockingQueue;
      // 3b: aload 1
      // 3c: invokevirtual java/util/concurrent/LinkedBlockingQueue.put (Ljava/lang/Object;)V
      // 3f: goto 4a
      // 42: aload 0
      // 43: getfield com/tencent/bugly/proguard/ai.i Ljava/util/concurrent/LinkedBlockingQueue;
      // 46: aload 1
      // 47: invokevirtual java/util/concurrent/LinkedBlockingQueue.put (Ljava/lang/Object;)V
      // 4a: aload 3
      // 4b: monitorexit
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: astore 1
      // 4f: aload 3
      // 50: monitorexit
      // 51: aload 1
      // 52: athrow
      // 53: astore 1
      // 54: ldc "[UploadManager] Failed to add upload task to queue: %s"
      // 56: bipush 1
      // 57: anewarray 4
      // 5a: dup
      // 5b: bipush 0
      // 5c: aload 1
      // 5d: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 60: aastore
      // 61: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 64: pop
      // 65: bipush 0
      // 66: ireturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b() {
      ak var6 = ak.a();
      LinkedBlockingQueue var5 = new LinkedBlockingQueue();
      LinkedBlockingQueue var4 = new LinkedBlockingQueue();
      ak var3 = (ak)this.j;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label245: {
         int var1;
         int var2;
         try {
            al.c("[UploadManager] Try to poll all upload task need and put them into temp queue (pid=%d | tid=%d)", Process.myPid(), Process.myTid());
            var2 = this.h.size();
            var1 = this.i.size();
         } catch (Throwable var36) {
            var10000 = var36;
            boolean var10001 = false;
            break label245;
         }

         if (var2 == 0 && var1 == 0) {
            label224:
            try {
               al.c("[UploadManager] There is no upload task in queue.");
               // $VF: monitorexit
               return;
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var41 = false;
               break label224;
            }
         } else {
            label246: {
               label233: {
                  if (var6 != null) {
                     try {
                        if (var6.c()) {
                           break label233;
                        }
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var39 = false;
                        break label246;
                     }
                  }

                  var1 = 0;
               }

               try {
                  a(this.h, var5, var2);
                  a(this.i, var4, var1);
                  // $VF: monitorexit
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var40 = false;
                  break label246;
               }

               this.a(var2, var5);
               if (var1 > 0) {
                  al.c("[UploadManager] Execute upload tasks of queue which has %d tasks (pid=%d | tid=%d)", var1, Process.myPid(), Process.myTid());
               }

               var3 = ak.a();
               if (var3 != null) {
                  var3.a(new Runnable(this, var1, var4) {
                     final int a;
                     final LinkedBlockingQueue b;
                     final ai c;

                     {
                        this.c = var1;
                        this.a = var2;
                        this.b = var3;
                     }

                     @Override
                     public final void run() {
                        for (int var1 = 0; var1 < this.a; var1++) {
                           Runnable var2 = (Runnable)this.b.poll();
                           if (var2 == null) {
                              break;
                           }

                           var2.run();
                        }
                     }
                  });
               }

               return;
            }
         }
      }

      while (true) {
         Throwable var38 = var10000;

         try {
            // $VF: monitorexit
            throw var38;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var42 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final long a(int var1) {
      label85: {
         Throwable var10000;
         synchronized (this){} // $VF: monitorenter 
         label84:
         if (var1 >= 0) {
            Long var4;
            try {
               var4 = this.e.get(var1);
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label84;
            }

            if (var4 == null) {
               break label85;
            }

            long var2;
            try {
               var2 = var4;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label84;
            }

            // $VF: monitorexit
            return var2;
         } else {
            label83:
            try {
               al.e("[UploadManager] Unknown upload ID: %d", var1);
               break label85;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var19 = false;
               break label83;
            }
         }

         Throwable var17 = var10000;
         // $VF: monitorexit
         throw var17;
      }

      // $VF: monitorexit
      return 0L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final long a(boolean var1) {
      long var9 = ap.b();
      byte var2;
      if (var1) {
         var2 = 5;
      } else {
         var2 = 3;
      }

      List var11 = this.c.a(var2);
      long var5;
      if (var11 != null && var11.size() > 0) {
         long var7 = 0L;
         var5 = var7;

         long var55;
         label330: {
            Throwable var10000;
            label342: {
               y var12;
               try {
                  var12 = (y)var11.get(0);
               } catch (Throwable var54) {
                  var10000 = var54;
                  boolean var10001 = false;
                  break label342;
               }

               var5 = var7;
               var55 = var7;

               try {
                  if (var12.e < var9) {
                     break label330;
                  }
               } catch (Throwable var53) {
                  var10000 = var53;
                  boolean var58 = false;
                  break label342;
               }

               var5 = var7;

               try {
                  var55 = ap.d(var12.g);
               } catch (Throwable var52) {
                  var10000 = var52;
                  boolean var59 = false;
                  break label342;
               }

               if (var2 == 3) {
                  var5 = var55;

                  try {
                     this.f = var55;
                  } catch (Throwable var51) {
                     var10000 = var51;
                     boolean var60 = false;
                     break label342;
                  }
               } else {
                  var5 = var55;

                  try {
                     this.g = var55;
                  } catch (Throwable var50) {
                     var10000 = var50;
                     boolean var61 = false;
                     break label342;
                  }
               }

               var5 = var55;

               label310:
               try {
                  var11.remove(var12);
                  break label330;
               } catch (Throwable var49) {
                  var10000 = var49;
                  boolean var62 = false;
                  break label310;
               }
            }

            Throwable var57 = var10000;
            al.a(var57);
            var55 = var5;
         }

         var5 = var55;
         if (var11.size() > 0) {
            this.c.a(var11);
            var5 = var55;
         }
      } else {
         long var3;
         if (var1) {
            var3 = this.g;
         } else {
            var3 = this.f;
         }

         var5 = var3;
      }

      al.c("[UploadManager] Local network consume: %d KB", var5 / 1024L);
      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(int var1, long var2) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label43:
      if (var1 >= 0) {
         try {
            this.e.put(var1, var2);
            y var4 = new y();
            var4.b = var1;
            var4.e = var2;
            var4.c = "";
            var4.d = "";
            var4.g = new byte[0];
            this.c.b(var1);
            this.c.a(var4);
            al.c("[UploadManager] Uploading(ID:%d) time: %s", var1, ap.a(var2));
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label43;
         }

         // $VF: monitorexit
         return;
      } else {
         label42: {
            try {
               al.e("[UploadManager] Unknown uploading ID: %d", var1);
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var12 = false;
               break label42;
            }

            // $VF: monitorexit
            return;
         }
      }

      Throwable var11 = var10000;
      // $VF: monitorexit
      throw var11;
   }

   public final void a(int var1, bq var2, String var3, String var4, ah var5, long var6, boolean var8) {
      int var9 = ((bq)var2).g;
      byte[] var10 = ae.a(var2);

      label51: {
         try {
            var2 = new aj;
         } finally {
            break label51;
         }

         label48:
         try {
            var2./* $VF: Unable to resugar constructor */<init>(this.d, var1, var9, var10, var3, var4, var5, var8);
            this.a((Runnable)var2, true, true, var6);
            return;
         } finally {
            break label48;
         }
      }

      if (!al.a((Throwable)var2)) {
         var2.printStackTrace();
      }
   }

   public final void a(int var1, bq var2, String var3, String var4, ah var5, boolean var6) {
      this.a(var1, var2.g, ae.a((Object)var2), var3, var4, var5, var6);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected final void a(long var1, boolean var3) {
      synchronized (this){} // $VF: monitorenter 
      byte var4;
      if (var3) {
         var4 = 5;
      } else {
         var4 = 3;
      }

      label121: {
         Throwable var10000;
         label125: {
            try {
               y var5 = new y();
               var5.b = var4;
               var5.e = ap.b();
               var5.c = "";
               var5.d = "";
               var5.g = ap.c(var1);
               this.c.b(var4);
               this.c.a(var5);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var10001 = false;
               break label125;
            }

            if (var3) {
               try {
                  this.g = var1;
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var27 = false;
                  break label125;
               }
            } else {
               try {
                  this.f = var1;
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var28 = false;
                  break label125;
               }
            }

            label111:
            try {
               al.c("[UploadManager] Network total consume: %d KB", var1 / 1024L);
               break label121;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label111;
            }
         }

         Throwable var26 = var10000;
         // $VF: monitorexit
         throw var26;
      }

      // $VF: monitorexit
   }

   public final boolean b(int var1) {
      if (p.c) {
         al.c("Uploading frequency will not be checked if SDK is in debug mode.");
         return true;
      } else {
         long var2 = System.currentTimeMillis() - this.a(var1);
         al.c("[UploadManager] Time interval is %d seconds since last uploading(ID: %d).", var2 / 1000L, var1);
         if (var2 < 30000L) {
            al.a("[UploadManager] Data only be uploaded once in %d seconds.", 30L);
            return false;
         } else {
            return true;
         }
      }
   }
}
