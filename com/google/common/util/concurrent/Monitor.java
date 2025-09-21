package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Longs;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Monitor {
   @CheckForNull
   private Monitor.Guard activeGuards = null;
   private final boolean fair;
   private final ReentrantLock lock;

   public Monitor() {
      this(false);
   }

   public Monitor(boolean var1) {
      this.fair = var1;
      this.lock = new ReentrantLock(var1);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void await(Monitor.Guard var1, boolean var2) throws InterruptedException {
      if (var2) {
         this.signalNextWaiter();
      }

      this.beginWaitingFor(var1);

      do {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var1.condition.await();
            var2 = var1.isSatisfied();
            var5 = false;
         } finally {
            if (var5) {
               this.endWaitingFor(var1);
            }
         }
      } while (!var2);

      this.endWaitingFor(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean awaitNanos(Monitor.Guard var1, long var2, boolean var4) throws InterruptedException {
      boolean var5 = true;

      while (var2 > 0L) {
         boolean var6;
         boolean var8;
         label225: {
            boolean var7;
            Throwable var10000;
            label226: {
               var6 = var5;
               if (var5) {
                  if (var4) {
                     var7 = var5;

                     try {
                        this.signalNextWaiter();
                     } catch (Throwable var29) {
                        var10000 = var29;
                        boolean var10001 = false;
                        break label226;
                     }
                  }

                  var7 = var5;

                  try {
                     this.beginWaitingFor(var1);
                  } catch (Throwable var28) {
                     var10000 = var28;
                     boolean var30 = false;
                     break label226;
                  }

                  var6 = false;
               }

               var7 = var6;

               try {
                  var2 = var1.condition.awaitNanos(var2);
               } catch (Throwable var27) {
                  var10000 = var27;
                  boolean var31 = false;
                  break label226;
               }

               var7 = var6;

               label203:
               try {
                  var8 = var1.isSatisfied();
                  break label225;
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var32 = false;
                  break label203;
               }
            }

            Throwable var9 = var10000;
            if (!var7) {
               this.endWaitingFor(var1);
            }

            throw var9;
         }

         var5 = var6;
         if (var8) {
            if (!var6) {
               this.endWaitingFor(var1);
            }

            return true;
         }
      }

      if (!var5) {
         this.endWaitingFor(var1);
      }

      return false;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void awaitUninterruptibly(Monitor.Guard var1, boolean var2) {
      if (var2) {
         this.signalNextWaiter();
      }

      this.beginWaitingFor(var1);

      do {
         boolean var5 = false /* VF: Semaphore variable */;

         try {
            var5 = true;
            var1.condition.awaitUninterruptibly();
            var2 = var1.isSatisfied();
            var5 = false;
         } finally {
            if (var5) {
               this.endWaitingFor(var1);
            }
         }
      } while (!var2);

      this.endWaitingFor(var1);
   }

   private void beginWaitingFor(Monitor.Guard var1) {
      int var2 = var1.waiterCount++;
      if (var2 == 0) {
         var1.next = this.activeGuards;
         this.activeGuards = var1;
      }
   }

   private void endWaitingFor(Monitor.Guard var1) {
      int var2 = var1.waiterCount - 1;
      var1.waiterCount = var2;
      if (var2 == 0) {
         Monitor.Guard var3 = this.activeGuards;
         Monitor.Guard var4 = null;

         while (var3 != var1) {
            Monitor.Guard var5 = var3.next;
            var4 = var3;
            var3 = var5;
         }

         if (var4 == null) {
            this.activeGuards = var3.next;
         } else {
            var4.next = var3.next;
         }

         var3.next = null;
      }
   }

   private static long initNanoTime(long var0) {
      if (var0 <= 0L) {
         return 0L;
      } else {
         long var2 = System.nanoTime();
         var0 = var2;
         if (var2 == 0L) {
            var0 = 1L;
         }

         return var0;
      }
   }

   private boolean isSatisfied(Monitor.Guard var1) {
      try {
         return var1.isSatisfied();
      } finally {
         this.signalAllWaiters();
      }
   }

   private static long remainingNanos(long var0, long var2) {
      long var4 = 0L;
      if (var2 <= 0L) {
         var0 = var4;
      } else {
         var0 = var2 - (System.nanoTime() - var0);
      }

      return var0;
   }

   private void signalAllWaiters() {
      for (Monitor.Guard var1 = this.activeGuards; var1 != null; var1 = var1.next) {
         var1.condition.signalAll();
      }
   }

   private void signalNextWaiter() {
      for (Monitor.Guard var1 = this.activeGuards; var1 != null; var1 = var1.next) {
         if (this.isSatisfied(var1)) {
            var1.condition.signal();
            break;
         }
      }
   }

   private static long toSafeNanos(long var0, TimeUnit var2) {
      return Longs.constrainToRange(var2.toNanos(var0), 0L, 6917529027641081853L);
   }

   public void enter() {
      this.lock.lock();
   }

   public boolean enter(long param1, TimeUnit param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: lload 1
      // 01: aload 3
      // 02: invokestatic com/google/common/util/concurrent/Monitor.toSafeNanos (JLjava/util/concurrent/TimeUnit;)J
      // 05: lstore 8
      // 07: aload 0
      // 08: getfield com/google/common/util/concurrent/Monitor.lock Ljava/util/concurrent/locks/ReentrantLock;
      // 0b: astore 12
      // 0d: aload 0
      // 0e: getfield com/google/common/util/concurrent/Monitor.fair Z
      // 11: istore 4
      // 13: bipush 1
      // 14: istore 6
      // 16: iload 4
      // 18: ifne 25
      // 1b: aload 12
      // 1d: invokevirtual java/util/concurrent/locks/ReentrantLock.tryLock ()Z
      // 20: ifeq 25
      // 23: bipush 1
      // 24: ireturn
      // 25: invokestatic java/lang/Thread.interrupted ()Z
      // 28: istore 5
      // 2a: iload 5
      // 2c: istore 4
      // 2e: invokestatic java/lang/System.nanoTime ()J
      // 31: lstore 10
      // 33: lload 8
      // 35: lstore 1
      // 36: iload 5
      // 38: istore 4
      // 3a: aload 12
      // 3c: lload 1
      // 3d: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 40: invokevirtual java/util/concurrent/locks/ReentrantLock.tryLock (JLjava/util/concurrent/TimeUnit;)Z
      // 43: istore 7
      // 45: iload 5
      // 47: ifeq 50
      // 4a: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 4d: invokevirtual java/lang/Thread.interrupt ()V
      // 50: iload 7
      // 52: ireturn
      // 53: astore 3
      // 54: lload 10
      // 56: lload 8
      // 58: invokestatic com/google/common/util/concurrent/Monitor.remainingNanos (JJ)J
      // 5b: lstore 1
      // 5c: bipush 1
      // 5d: istore 5
      // 5f: goto 36
      // 62: astore 3
      // 63: iload 6
      // 65: istore 4
      // 67: goto 6b
      // 6a: astore 3
      // 6b: iload 4
      // 6d: ifeq 76
      // 70: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 73: invokevirtual java/lang/Thread.interrupt ()V
      // 76: aload 3
      // 77: athrow
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean enterIf(Monitor.Guard var1) {
      if (var1.monitor == this) {
         ReentrantLock var3 = this.lock;
         var3.lock();
         boolean var5 = false /* VF: Semaphore variable */;

         boolean var2;
         try {
            var5 = true;
            var2 = var1.isSatisfied();
            var5 = false;
         } finally {
            if (var5) {
               var3.unlock();
            }
         }

         if (!var2) {
            var3.unlock();
         }

         return var2;
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean enterIf(Monitor.Guard var1, long var2, TimeUnit var4) {
      if (var1.monitor == this) {
         if (!this.enter(var2, var4)) {
            return false;
         } else {
            boolean var7 = false /* VF: Semaphore variable */;

            boolean var5;
            try {
               var7 = true;
               var5 = var1.isSatisfied();
               var7 = false;
            } finally {
               if (var7) {
                  this.lock.unlock();
               }
            }

            if (!var5) {
               this.lock.unlock();
            }

            return var5;
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean enterIfInterruptibly(Monitor.Guard var1) throws InterruptedException {
      if (var1.monitor == this) {
         ReentrantLock var3 = this.lock;
         var3.lockInterruptibly();
         boolean var5 = false /* VF: Semaphore variable */;

         boolean var2;
         try {
            var5 = true;
            var2 = var1.isSatisfied();
            var5 = false;
         } finally {
            if (var5) {
               var3.unlock();
            }
         }

         if (!var2) {
            var3.unlock();
         }

         return var2;
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean enterIfInterruptibly(Monitor.Guard var1, long var2, TimeUnit var4) throws InterruptedException {
      if (var1.monitor == this) {
         ReentrantLock var6 = this.lock;
         if (!var6.tryLock(var2, var4)) {
            return false;
         } else {
            boolean var8 = false /* VF: Semaphore variable */;

            boolean var5;
            try {
               var8 = true;
               var5 = var1.isSatisfied();
               var8 = false;
            } finally {
               if (var8) {
                  var6.unlock();
               }
            }

            if (!var5) {
               var6.unlock();
            }

            return var5;
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   public void enterInterruptibly() throws InterruptedException {
      this.lock.lockInterruptibly();
   }

   public boolean enterInterruptibly(long var1, TimeUnit var3) throws InterruptedException {
      return this.lock.tryLock(var1, var3);
   }

   public void enterWhen(Monitor.Guard var1) throws InterruptedException {
      if (var1.monitor == this) {
         ReentrantLock var3 = this.lock;
         boolean var2 = var3.isHeldByCurrentThread();
         var3.lockInterruptibly();

         try {
            if (!var1.isSatisfied()) {
               this.await(var1, var2);
            }
         } finally {
            this.leave();
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean enterWhen(Monitor.Guard var1, long var2, TimeUnit var4) throws InterruptedException {
      long var7 = toSafeNanos(var2, var4);
      if (var1.monitor != this) {
         throw new IllegalMonitorStateException();
      } else {
         long var5;
         boolean var9;
         boolean var11;
         ReentrantLock var12;
         label217: {
            var12 = this.lock;
            var11 = var12.isHeldByCurrentThread();
            boolean var10 = this.fair;
            var9 = false;
            if (!var10) {
               if (Thread.interrupted()) {
                  throw new InterruptedException();
               }

               if (var12.tryLock()) {
                  var5 = 0L;
                  break label217;
               }
            }

            var5 = initNanoTime(var7);
            if (!var12.tryLock(var2, var4)) {
               return false;
            }
         }

         label211: {
            label221: {
               Throwable var10000;
               label222: {
                  try {
                     if (var1.isSatisfied()) {
                        break label221;
                     }
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label222;
                  }

                  if (var5 == 0L) {
                     var2 = var7;
                  } else {
                     try {
                        var2 = remainingNanos(var5, var7);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        boolean var36 = false;
                        break label222;
                     }
                  }

                  boolean var35;
                  try {
                     var35 = this.awaitNanos(var1, var2, var11);
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var37 = false;
                     break label222;
                  }

                  if (!var35) {
                     break label211;
                  }
                  break label221;
               }

               Throwable var33 = var10000;
               if (!var11) {
                  try {
                     this.signalNextWaiter();
                  } finally {
                     var12.unlock();
                  }
               }

               throw var33;
            }

            var9 = true;
         }

         if (!var9) {
            var12.unlock();
         }

         return var9;
      }
   }

   public void enterWhenUninterruptibly(Monitor.Guard var1) {
      if (var1.monitor == this) {
         ReentrantLock var3 = this.lock;
         boolean var2 = var3.isHeldByCurrentThread();
         var3.lock();

         try {
            if (!var1.isSatisfied()) {
               this.awaitUninterruptibly(var1, var2);
            }
         } finally {
            this.leave();
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   public boolean enterWhenUninterruptibly(Monitor.Guard param1, long param2, TimeUnit param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: lload 2
      // 001: aload 4
      // 003: invokestatic com/google/common/util/concurrent/Monitor.toSafeNanos (JLjava/util/concurrent/TimeUnit;)J
      // 006: lstore 5
      // 008: aload 1
      // 009: getfield com/google/common/util/concurrent/Monitor$Guard.monitor Lcom/google/common/util/concurrent/Monitor;
      // 00c: aload 0
      // 00d: if_acmpne 11d
      // 010: aload 0
      // 011: getfield com/google/common/util/concurrent/Monitor.lock Ljava/util/concurrent/locks/ReentrantLock;
      // 014: astore 4
      // 016: aload 4
      // 018: invokevirtual java/util/concurrent/locks/ReentrantLock.isHeldByCurrentThread ()Z
      // 01b: istore 14
      // 01d: invokestatic java/lang/Thread.interrupted ()Z
      // 020: istore 12
      // 022: bipush 1
      // 023: istore 13
      // 025: iload 12
      // 027: istore 11
      // 029: aload 0
      // 02a: getfield com/google/common/util/concurrent/Monitor.fair Z
      // 02d: ifne 048
      // 030: iload 12
      // 032: istore 11
      // 034: aload 4
      // 036: invokevirtual java/util/concurrent/locks/ReentrantLock.tryLock ()Z
      // 039: ifne 03f
      // 03c: goto 048
      // 03f: lconst_0
      // 040: lstore 2
      // 041: iload 14
      // 043: istore 11
      // 045: goto 071
      // 048: iload 12
      // 04a: istore 11
      // 04c: lload 5
      // 04e: invokestatic com/google/common/util/concurrent/Monitor.initNanoTime (J)J
      // 051: lstore 7
      // 053: lload 5
      // 055: lstore 2
      // 056: iload 12
      // 058: istore 11
      // 05a: aload 4
      // 05c: lload 2
      // 05d: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 060: invokevirtual java/util/concurrent/locks/ReentrantLock.tryLock (JLjava/util/concurrent/TimeUnit;)Z
      // 063: istore 15
      // 065: iload 15
      // 067: ifeq 0eb
      // 06a: lload 7
      // 06c: lstore 2
      // 06d: iload 14
      // 06f: istore 11
      // 071: lload 2
      // 072: lstore 7
      // 074: aload 1
      // 075: invokevirtual com/google/common/util/concurrent/Monitor$Guard.isSatisfied ()Z
      // 078: ifeq 07e
      // 07b: goto 0b1
      // 07e: lload 2
      // 07f: lconst_0
      // 080: lcmp
      // 081: ifne 094
      // 084: lload 2
      // 085: lstore 7
      // 087: lload 5
      // 089: invokestatic com/google/common/util/concurrent/Monitor.initNanoTime (J)J
      // 08c: lstore 2
      // 08d: lload 5
      // 08f: lstore 9
      // 091: goto 09f
      // 094: lload 2
      // 095: lstore 7
      // 097: lload 2
      // 098: lload 5
      // 09a: invokestatic com/google/common/util/concurrent/Monitor.remainingNanos (JJ)J
      // 09d: lstore 9
      // 09f: lload 2
      // 0a0: lstore 7
      // 0a2: aload 0
      // 0a3: aload 1
      // 0a4: lload 9
      // 0a6: iload 11
      // 0a8: invokespecial com/google/common/util/concurrent/Monitor.awaitNanos (Lcom/google/common/util/concurrent/Monitor$Guard;JZ)Z
      // 0ab: istore 11
      // 0ad: iload 11
      // 0af: istore 13
      // 0b1: iload 13
      // 0b3: ifne 0bf
      // 0b6: iload 12
      // 0b8: istore 11
      // 0ba: aload 4
      // 0bc: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 0bf: iload 12
      // 0c1: ifeq 0ca
      // 0c4: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 0c7: invokevirtual java/lang/Thread.interrupt ()V
      // 0ca: iload 13
      // 0cc: ireturn
      // 0cd: astore 1
      // 0ce: iload 12
      // 0d0: istore 11
      // 0d2: aload 4
      // 0d4: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 0d7: iload 12
      // 0d9: istore 11
      // 0db: aload 1
      // 0dc: athrow
      // 0dd: astore 16
      // 0df: bipush 0
      // 0e0: istore 11
      // 0e2: bipush 1
      // 0e3: istore 12
      // 0e5: lload 7
      // 0e7: lstore 2
      // 0e8: goto 071
      // 0eb: iload 12
      // 0ed: ifeq 0f6
      // 0f0: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 0f3: invokevirtual java/lang/Thread.interrupt ()V
      // 0f6: bipush 0
      // 0f7: ireturn
      // 0f8: astore 16
      // 0fa: lload 7
      // 0fc: lload 5
      // 0fe: invokestatic com/google/common/util/concurrent/Monitor.remainingNanos (JJ)J
      // 101: lstore 2
      // 102: bipush 1
      // 103: istore 12
      // 105: goto 056
      // 108: astore 1
      // 109: bipush 1
      // 10a: istore 11
      // 10c: goto 110
      // 10f: astore 1
      // 110: iload 11
      // 112: ifeq 11b
      // 115: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 118: invokevirtual java/lang/Thread.interrupt ()V
      // 11b: aload 1
      // 11c: athrow
      // 11d: new java/lang/IllegalMonitorStateException
      // 120: dup
      // 121: invokespecial java/lang/IllegalMonitorStateException.<init> ()V
      // 124: athrow
   }

   public int getOccupiedDepth() {
      return this.lock.getHoldCount();
   }

   public int getQueueLength() {
      return this.lock.getQueueLength();
   }

   public int getWaitQueueLength(Monitor.Guard var1) {
      if (var1.monitor == this) {
         this.lock.lock();

         int var2;
         try {
            var2 = var1.waiterCount;
         } finally {
            this.lock.unlock();
         }

         return var2;
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   public boolean hasQueuedThread(Thread var1) {
      return this.lock.hasQueuedThread(var1);
   }

   public boolean hasQueuedThreads() {
      return this.lock.hasQueuedThreads();
   }

   public boolean hasWaiters(Monitor.Guard var1) {
      boolean var2;
      if (this.getWaitQueueLength(var1) > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isFair() {
      return this.fair;
   }

   public boolean isOccupied() {
      return this.lock.isLocked();
   }

   public boolean isOccupiedByCurrentThread() {
      return this.lock.isHeldByCurrentThread();
   }

   public void leave() {
      ReentrantLock var1 = this.lock;

      try {
         if (var1.getHoldCount() == 1) {
            this.signalNextWaiter();
         }
      } finally {
         var1.unlock();
      }
   }

   public boolean tryEnter() {
      return this.lock.tryLock();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean tryEnterIf(Monitor.Guard var1) {
      if (var1.monitor == this) {
         ReentrantLock var3 = this.lock;
         if (!var3.tryLock()) {
            return false;
         } else {
            boolean var5 = false /* VF: Semaphore variable */;

            boolean var2;
            try {
               var5 = true;
               var2 = var1.isSatisfied();
               var5 = false;
            } finally {
               if (var5) {
                  var3.unlock();
               }
            }

            if (!var2) {
               var3.unlock();
            }

            return var2;
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   public void waitFor(Monitor.Guard var1) throws InterruptedException {
      boolean var2;
      if (var1.monitor == this) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2 & this.lock.isHeldByCurrentThread()) {
         if (!var1.isSatisfied()) {
            this.await(var1, true);
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   public boolean waitFor(Monitor.Guard var1, long var2, TimeUnit var4) throws InterruptedException {
      var2 = toSafeNanos(var2, var4);
      boolean var5;
      if (var1.monitor == this) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5 & this.lock.isHeldByCurrentThread()) {
         if (var1.isSatisfied()) {
            return true;
         } else if (!Thread.interrupted()) {
            return this.awaitNanos(var1, var2, true);
         } else {
            throw new InterruptedException();
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   public void waitForUninterruptibly(Monitor.Guard var1) {
      boolean var2;
      if (var1.monitor == this) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2 & this.lock.isHeldByCurrentThread()) {
         if (!var1.isSatisfied()) {
            this.awaitUninterruptibly(var1, true);
         }
      } else {
         throw new IllegalMonitorStateException();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean waitForUninterruptibly(Monitor.Guard var1, long var2, TimeUnit var4) {
      long var6 = toSafeNanos(var2, var4);
      Monitor var30 = ((Monitor.Guard)var1).monitor;
      boolean var12 = true;
      boolean var5;
      if (var30 == this) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!(var5 & this.lock.isHeldByCurrentThread())) {
         throw new IllegalMonitorStateException();
      } else if (((Monitor.Guard)var1).isSatisfied()) {
         return true;
      } else {
         long var8 = initNanoTime(var6);
         boolean var10 = Thread.interrupted();
         var2 = var6;
         boolean var11 = true;

         label172: {
            while (true) {
               try {
                  var11 = this.awaitNanos((Monitor.Guard)var1, var2, var11);
                  break label172;
               } catch (InterruptedException var27) {
               } finally {
                  break;
               }

               Throwable var10000;
               label174: {
                  try {
                     var10 = ((Monitor.Guard)var1).isSatisfied();
                  } catch (Throwable var26) {
                     var10000 = var26;
                     boolean var10001 = false;
                     break label174;
                  }

                  if (var10) {
                     Thread.currentThread().interrupt();
                     return true;
                  }

                  try {
                     var2 = remainingNanos(var8, var6);
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var33 = false;
                     break label174;
                  }

                  var10 = true;
                  var11 = false;
                  continue;
               }

               var1 = var10000;
               var10 = var12;
               break;
            }

            if (var10) {
               Thread.currentThread().interrupt();
            }

            throw var1;
         }

         if (var10) {
            Thread.currentThread().interrupt();
         }

         return var11;
      }
   }

   public abstract static class Guard {
      final Condition condition;
      final Monitor monitor;
      @CheckForNull
      Monitor.Guard next;
      int waiterCount = 0;

      protected Guard(Monitor var1) {
         this.monitor = Preconditions.checkNotNull(var1, "monitor");
         this.condition = var1.lock.newCondition();
      }

      public abstract boolean isSatisfied();
   }
}
