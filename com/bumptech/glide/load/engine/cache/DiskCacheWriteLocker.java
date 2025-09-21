package com.bumptech.glide.load.engine.cache;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

final class DiskCacheWriteLocker {
   private final Map<String, DiskCacheWriteLocker.WriteLock> locks = new HashMap<>();
   private final DiskCacheWriteLocker.WriteLockPool writeLockPool = new DiskCacheWriteLocker.WriteLockPool();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void acquire(String var1) {
      synchronized (this){} // $VF: monitorenter 

      DiskCacheWriteLocker.WriteLock var2;
      label137: {
         Throwable var10000;
         label138: {
            DiskCacheWriteLocker.WriteLock var3;
            try {
               var3 = this.locks.get(var1);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label138;
            }

            var2 = var3;
            if (var3 == null) {
               try {
                  var2 = this.writeLockPool.obtain();
                  this.locks.put(var1, var2);
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var25 = false;
                  break label138;
               }
            }

            label125:
            try {
               var2.interestedThreads++;
               // $VF: monitorexit
               break label137;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label125;
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               continue;
            }
         }
      }

      var2.lock.lock();
   }

   void release(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.locks Ljava/util/Map;
      // 06: aload 1
      // 07: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0c: invokestatic com/bumptech/glide/util/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f: checkcast com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
      // 12: astore 2
      // 13: aload 2
      // 14: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.interestedThreads I
      // 17: bipush 1
      // 18: if_icmplt a3
      // 1b: aload 2
      // 1c: aload 2
      // 1d: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.interestedThreads I
      // 20: bipush 1
      // 21: isub
      // 22: putfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.interestedThreads I
      // 25: aload 2
      // 26: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.interestedThreads I
      // 29: ifne 97
      // 2c: aload 0
      // 2d: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.locks Ljava/util/Map;
      // 30: aload 1
      // 31: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 36: checkcast com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
      // 39: astore 5
      // 3b: aload 5
      // 3d: aload 2
      // 3e: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 41: ifeq 50
      // 44: aload 0
      // 45: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.writeLockPool Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLockPool;
      // 48: aload 5
      // 4a: invokevirtual com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLockPool.offer (Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock;)V
      // 4d: goto 97
      // 50: new java/lang/IllegalStateException
      // 53: astore 3
      // 54: new java/lang/StringBuilder
      // 57: astore 4
      // 59: aload 4
      // 5b: invokespecial java/lang/StringBuilder.<init> ()V
      // 5e: aload 4
      // 60: ldc "Removed the wrong lock, expected to remove: "
      // 62: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 65: pop
      // 66: aload 4
      // 68: aload 2
      // 69: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 6c: pop
      // 6d: aload 4
      // 6f: ldc ", but actually removed: "
      // 71: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 74: pop
      // 75: aload 4
      // 77: aload 5
      // 79: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 7c: pop
      // 7d: aload 4
      // 7f: ldc ", safeKey: "
      // 81: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 84: pop
      // 85: aload 4
      // 87: aload 1
      // 88: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 8b: pop
      // 8c: aload 3
      // 8d: aload 4
      // 8f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 92: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 95: aload 3
      // 96: athrow
      // 97: aload 0
      // 98: monitorexit
      // 99: aload 2
      // 9a: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.lock Ljava/util/concurrent/locks/Lock;
      // 9d: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // a2: return
      // a3: new java/lang/IllegalStateException
      // a6: astore 4
      // a8: new java/lang/StringBuilder
      // ab: astore 3
      // ac: aload 3
      // ad: invokespecial java/lang/StringBuilder.<init> ()V
      // b0: aload 3
      // b1: ldc "Cannot release a lock that is not held, safeKey: "
      // b3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b6: pop
      // b7: aload 3
      // b8: aload 1
      // b9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // bc: pop
      // bd: aload 3
      // be: ldc ", interestedThreads: "
      // c0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // c3: pop
      // c4: aload 3
      // c5: aload 2
      // c6: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.interestedThreads I
      // c9: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // cc: pop
      // cd: aload 4
      // cf: aload 3
      // d0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // d3: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // d6: aload 4
      // d8: athrow
      // d9: astore 1
      // da: aload 0
      // db: monitorexit
      // dc: aload 1
      // dd: athrow
   }

   private static class WriteLock {
      int interestedThreads;
      final Lock lock = new ReentrantLock();

      WriteLock() {
      }
   }

   private static class WriteLockPool {
      private static final int MAX_POOL_SIZE = 10;
      private final Queue<DiskCacheWriteLocker.WriteLock> pool = new ArrayDeque<>();

      WriteLockPool() {
      }

      DiskCacheWriteLocker.WriteLock obtain() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLockPool.pool Ljava/util/Queue;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLockPool.pool Ljava/util/Queue;
         // 0b: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
         // 10: checkcast com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
         // 13: astore 2
         // 14: aload 1
         // 15: monitorexit
         // 16: aload 2
         // 17: astore 1
         // 18: aload 2
         // 19: ifnonnull 24
         // 1c: new com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock
         // 1f: dup
         // 20: invokespecial com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker$WriteLock.<init> ()V
         // 23: astore 1
         // 24: aload 1
         // 25: areturn
         // 26: astore 2
         // 27: aload 1
         // 28: monitorexit
         // 29: aload 2
         // 2a: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void offer(DiskCacheWriteLocker.WriteLock var1) {
         Queue var2 = this.pool;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.pool.size() < 10) {
                  this.pool.offer(var1);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }
}
