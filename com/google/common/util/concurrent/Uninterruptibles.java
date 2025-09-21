package com.google.common.util.concurrent;

import com.google.common.base.Verify;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

@ElementTypesAreNonnullByDefault
public final class Uninterruptibles {
   private Uninterruptibles() {
   }

   public static void awaitTerminationUninterruptibly(ExecutorService var0) {
      Verify.verify(awaitTerminationUninterruptibly(var0, Long.MAX_VALUE, TimeUnit.NANOSECONDS));
   }

   public static boolean awaitTerminationUninterruptibly(ExecutorService param0, long param1, TimeUnit param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 6
      // 03: bipush 0
      // 04: istore 5
      // 06: iload 6
      // 08: istore 4
      // 0a: aload 3
      // 0b: lload 1
      // 0c: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 0f: lstore 7
      // 11: iload 6
      // 13: istore 4
      // 15: invokestatic java/lang/System.nanoTime ()J
      // 18: lstore 9
      // 1a: lload 7
      // 1c: lstore 1
      // 1d: iload 5
      // 1f: istore 4
      // 21: aload 0
      // 22: lload 1
      // 23: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 26: invokeinterface java/util/concurrent/ExecutorService.awaitTermination (JLjava/util/concurrent/TimeUnit;)Z 4
      // 2b: istore 11
      // 2d: iload 5
      // 2f: ifeq 38
      // 32: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 35: invokevirtual java/lang/Thread.interrupt ()V
      // 38: iload 11
      // 3a: ireturn
      // 3b: astore 3
      // 3c: bipush 1
      // 3d: istore 4
      // 3f: bipush 1
      // 40: istore 5
      // 42: invokestatic java/lang/System.nanoTime ()J
      // 45: lstore 1
      // 46: lload 9
      // 48: lload 7
      // 4a: ladd
      // 4b: lload 1
      // 4c: lsub
      // 4d: lstore 1
      // 4e: goto 1d
      // 51: astore 0
      // 52: iload 4
      // 54: ifeq 5d
      // 57: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5a: invokevirtual java/lang/Thread.interrupt ()V
      // 5d: aload 0
      // 5e: athrow
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void awaitUninterruptibly(CountDownLatch var0) {
      boolean var1 = false;

      while (true) {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var0.await();
            var5 = false;
            break;
         } catch (InterruptedException var6) {
            var5 = false;
         } finally {
            if (var5) {
               if (var1) {
                  Thread.currentThread().interrupt();
               }
            }
         }

         var1 = true;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }
   }

   public static boolean awaitUninterruptibly(CountDownLatch param0, long param1, TimeUnit param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 5
      // 03: bipush 0
      // 04: istore 6
      // 06: iload 5
      // 08: istore 4
      // 0a: aload 3
      // 0b: lload 1
      // 0c: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 0f: lstore 7
      // 11: iload 5
      // 13: istore 4
      // 15: invokestatic java/lang/System.nanoTime ()J
      // 18: lstore 9
      // 1a: lload 7
      // 1c: lstore 1
      // 1d: iload 6
      // 1f: istore 5
      // 21: iload 5
      // 23: istore 4
      // 25: aload 0
      // 26: lload 1
      // 27: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 2a: invokevirtual java/util/concurrent/CountDownLatch.await (JLjava/util/concurrent/TimeUnit;)Z
      // 2d: istore 11
      // 2f: iload 5
      // 31: ifeq 3a
      // 34: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 37: invokevirtual java/lang/Thread.interrupt ()V
      // 3a: iload 11
      // 3c: ireturn
      // 3d: astore 3
      // 3e: bipush 1
      // 3f: istore 4
      // 41: bipush 1
      // 42: istore 5
      // 44: invokestatic java/lang/System.nanoTime ()J
      // 47: lstore 1
      // 48: lload 9
      // 4a: lload 7
      // 4c: ladd
      // 4d: lload 1
      // 4e: lsub
      // 4f: lstore 1
      // 50: goto 21
      // 53: astore 0
      // 54: iload 4
      // 56: ifeq 5f
      // 59: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5c: invokevirtual java/lang/Thread.interrupt ()V
      // 5f: aload 0
      // 60: athrow
   }

   public static boolean awaitUninterruptibly(Condition param0, long param1, TimeUnit param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 6
      // 03: bipush 0
      // 04: istore 5
      // 06: iload 6
      // 08: istore 4
      // 0a: aload 3
      // 0b: lload 1
      // 0c: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 0f: lstore 7
      // 11: iload 6
      // 13: istore 4
      // 15: invokestatic java/lang/System.nanoTime ()J
      // 18: lstore 9
      // 1a: lload 7
      // 1c: lstore 1
      // 1d: iload 5
      // 1f: istore 4
      // 21: aload 0
      // 22: lload 1
      // 23: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 26: invokeinterface java/util/concurrent/locks/Condition.await (JLjava/util/concurrent/TimeUnit;)Z 4
      // 2b: istore 11
      // 2d: iload 5
      // 2f: ifeq 38
      // 32: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 35: invokevirtual java/lang/Thread.interrupt ()V
      // 38: iload 11
      // 3a: ireturn
      // 3b: astore 3
      // 3c: bipush 1
      // 3d: istore 4
      // 3f: bipush 1
      // 40: istore 5
      // 42: invokestatic java/lang/System.nanoTime ()J
      // 45: lstore 1
      // 46: lload 9
      // 48: lload 7
      // 4a: ladd
      // 4b: lload 1
      // 4c: lsub
      // 4d: lstore 1
      // 4e: goto 1d
      // 51: astore 0
      // 52: iload 4
      // 54: ifeq 5d
      // 57: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5a: invokevirtual java/lang/Thread.interrupt ()V
      // 5d: aload 0
      // 5e: athrow
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @ParametricNullness
   public static <V> V getUninterruptibly(Future<V> var0) throws ExecutionException {
      boolean var1 = false;

      Object var2;
      while (true) {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var2 = var0.get();
            var5 = false;
            break;
         } catch (InterruptedException var6) {
            var5 = false;
         } finally {
            if (var5) {
               if (var1) {
                  Thread.currentThread().interrupt();
               }
            }
         }

         var1 = true;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }

      return (V)var2;
   }

   @ParametricNullness
   public static <V> V getUninterruptibly(Future<V> param0, long param1, TimeUnit param3) throws ExecutionException, TimeoutException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 5
      // 03: bipush 0
      // 04: istore 6
      // 06: iload 5
      // 08: istore 4
      // 0a: aload 3
      // 0b: lload 1
      // 0c: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 0f: lstore 7
      // 11: iload 5
      // 13: istore 4
      // 15: invokestatic java/lang/System.nanoTime ()J
      // 18: lstore 9
      // 1a: lload 7
      // 1c: lstore 1
      // 1d: iload 6
      // 1f: istore 5
      // 21: iload 5
      // 23: istore 4
      // 25: aload 0
      // 26: lload 1
      // 27: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 2a: invokeinterface java/util/concurrent/Future.get (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; 4
      // 2f: astore 3
      // 30: iload 5
      // 32: ifeq 3b
      // 35: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 38: invokevirtual java/lang/Thread.interrupt ()V
      // 3b: aload 3
      // 3c: areturn
      // 3d: astore 3
      // 3e: bipush 1
      // 3f: istore 4
      // 41: bipush 1
      // 42: istore 5
      // 44: invokestatic java/lang/System.nanoTime ()J
      // 47: lstore 1
      // 48: lload 9
      // 4a: lload 7
      // 4c: ladd
      // 4d: lload 1
      // 4e: lsub
      // 4f: lstore 1
      // 50: goto 21
      // 53: astore 0
      // 54: iload 4
      // 56: ifeq 5f
      // 59: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5c: invokevirtual java/lang/Thread.interrupt ()V
      // 5f: aload 0
      // 60: athrow
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void joinUninterruptibly(Thread var0) {
      boolean var1 = false;

      while (true) {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var0.join();
            var5 = false;
            break;
         } catch (InterruptedException var6) {
            var5 = false;
         } finally {
            if (var5) {
               if (var1) {
                  Thread.currentThread().interrupt();
               }
            }
         }

         var1 = true;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }
   }

   public static void joinUninterruptibly(Thread param0, long param1, TimeUnit param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: bipush 0
      // 06: istore 6
      // 08: bipush 0
      // 09: istore 5
      // 0b: iload 6
      // 0d: istore 4
      // 0f: aload 3
      // 10: lload 1
      // 11: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 14: lstore 7
      // 16: iload 6
      // 18: istore 4
      // 1a: invokestatic java/lang/System.nanoTime ()J
      // 1d: lstore 9
      // 1f: lload 7
      // 21: lstore 1
      // 22: iload 5
      // 24: istore 4
      // 26: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 29: aload 0
      // 2a: lload 1
      // 2b: invokevirtual java/util/concurrent/TimeUnit.timedJoin (Ljava/lang/Thread;J)V
      // 2e: iload 5
      // 30: ifeq 39
      // 33: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 36: invokevirtual java/lang/Thread.interrupt ()V
      // 39: return
      // 3a: astore 3
      // 3b: bipush 1
      // 3c: istore 4
      // 3e: bipush 1
      // 3f: istore 5
      // 41: invokestatic java/lang/System.nanoTime ()J
      // 44: lstore 1
      // 45: lload 9
      // 47: lload 7
      // 49: ladd
      // 4a: lload 1
      // 4b: lsub
      // 4c: lstore 1
      // 4d: goto 22
      // 50: astore 0
      // 51: iload 4
      // 53: ifeq 5c
      // 56: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 59: invokevirtual java/lang/Thread.interrupt ()V
      // 5c: aload 0
      // 5d: athrow
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <E> void putUninterruptibly(BlockingQueue<E> var0, E var1) {
      boolean var2 = false;

      while (true) {
         boolean var6 = false /* VF: Semaphore variable */;

         try {
            var6 = true;
            var0.put(var1);
            var6 = false;
            break;
         } catch (InterruptedException var7) {
            var6 = false;
         } finally {
            if (var6) {
               if (var2) {
                  Thread.currentThread().interrupt();
               }
            }
         }

         var2 = true;
      }

      if (var2) {
         Thread.currentThread().interrupt();
      }
   }

   public static void sleepUninterruptibly(long param0, TimeUnit param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 4
      // 03: bipush 0
      // 04: istore 5
      // 06: iload 4
      // 08: istore 3
      // 09: aload 2
      // 0a: lload 0
      // 0b: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 0e: lstore 6
      // 10: iload 4
      // 12: istore 3
      // 13: invokestatic java/lang/System.nanoTime ()J
      // 16: lstore 8
      // 18: lload 6
      // 1a: lstore 0
      // 1b: iload 5
      // 1d: istore 4
      // 1f: iload 4
      // 21: istore 3
      // 22: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 25: lload 0
      // 26: invokevirtual java/util/concurrent/TimeUnit.sleep (J)V
      // 29: iload 4
      // 2b: ifeq 34
      // 2e: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 31: invokevirtual java/lang/Thread.interrupt ()V
      // 34: return
      // 35: astore 2
      // 36: bipush 1
      // 37: istore 3
      // 38: bipush 1
      // 39: istore 4
      // 3b: invokestatic java/lang/System.nanoTime ()J
      // 3e: lstore 0
      // 3f: lload 8
      // 41: lload 6
      // 43: ladd
      // 44: lload 0
      // 45: lsub
      // 46: lstore 0
      // 47: goto 1f
      // 4a: astore 2
      // 4b: iload 3
      // 4c: ifeq 55
      // 4f: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 52: invokevirtual java/lang/Thread.interrupt ()V
      // 55: aload 2
      // 56: athrow
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <E> E takeUninterruptibly(BlockingQueue<E> var0) {
      boolean var1 = false;

      Object var2;
      while (true) {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var2 = var0.take();
            var5 = false;
            break;
         } catch (InterruptedException var6) {
            var5 = false;
         } finally {
            if (var5) {
               if (var1) {
                  Thread.currentThread().interrupt();
               }
            }
         }

         var1 = true;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }

      return (E)var2;
   }

   public static boolean tryAcquireUninterruptibly(Semaphore param0, int param1, long param2, TimeUnit param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 7
      // 03: bipush 0
      // 04: istore 6
      // 06: iload 7
      // 08: istore 5
      // 0a: aload 4
      // 0c: lload 2
      // 0d: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 10: lstore 8
      // 12: iload 7
      // 14: istore 5
      // 16: invokestatic java/lang/System.nanoTime ()J
      // 19: lstore 10
      // 1b: lload 8
      // 1d: lstore 2
      // 1e: iload 6
      // 20: istore 5
      // 22: aload 0
      // 23: iload 1
      // 24: lload 2
      // 25: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 28: invokevirtual java/util/concurrent/Semaphore.tryAcquire (IJLjava/util/concurrent/TimeUnit;)Z
      // 2b: istore 12
      // 2d: iload 6
      // 2f: ifeq 38
      // 32: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 35: invokevirtual java/lang/Thread.interrupt ()V
      // 38: iload 12
      // 3a: ireturn
      // 3b: astore 4
      // 3d: bipush 1
      // 3e: istore 5
      // 40: bipush 1
      // 41: istore 6
      // 43: invokestatic java/lang/System.nanoTime ()J
      // 46: lstore 2
      // 47: lload 10
      // 49: lload 8
      // 4b: ladd
      // 4c: lload 2
      // 4d: lsub
      // 4e: lstore 2
      // 4f: goto 1e
      // 52: astore 0
      // 53: iload 5
      // 55: ifeq 5e
      // 58: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5b: invokevirtual java/lang/Thread.interrupt ()V
      // 5e: aload 0
      // 5f: athrow
   }

   public static boolean tryAcquireUninterruptibly(Semaphore var0, long var1, TimeUnit var3) {
      return tryAcquireUninterruptibly(var0, 1, var1, var3);
   }

   public static boolean tryLockUninterruptibly(Lock param0, long param1, TimeUnit param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 5
      // 03: bipush 0
      // 04: istore 6
      // 06: iload 5
      // 08: istore 4
      // 0a: aload 3
      // 0b: lload 1
      // 0c: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 0f: lstore 8
      // 11: iload 5
      // 13: istore 4
      // 15: invokestatic java/lang/System.nanoTime ()J
      // 18: lstore 10
      // 1a: lload 8
      // 1c: lstore 1
      // 1d: iload 6
      // 1f: istore 5
      // 21: iload 5
      // 23: istore 4
      // 25: aload 0
      // 26: lload 1
      // 27: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 2a: invokeinterface java/util/concurrent/locks/Lock.tryLock (JLjava/util/concurrent/TimeUnit;)Z 4
      // 2f: istore 7
      // 31: iload 5
      // 33: ifeq 3c
      // 36: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 39: invokevirtual java/lang/Thread.interrupt ()V
      // 3c: iload 7
      // 3e: ireturn
      // 3f: astore 3
      // 40: bipush 1
      // 41: istore 4
      // 43: bipush 1
      // 44: istore 5
      // 46: invokestatic java/lang/System.nanoTime ()J
      // 49: lstore 1
      // 4a: lload 10
      // 4c: lload 8
      // 4e: ladd
      // 4f: lload 1
      // 50: lsub
      // 51: lstore 1
      // 52: goto 21
      // 55: astore 0
      // 56: iload 4
      // 58: ifeq 61
      // 5b: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5e: invokevirtual java/lang/Thread.interrupt ()V
      // 61: aload 0
      // 62: athrow
   }
}
