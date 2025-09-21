package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@ElementTypesAreNonnullByDefault
public final class Queues {
   private Queues() {
   }

   public static <E> int drain(BlockingQueue<E> var0, Collection<? super E> var1, int var2, long var3, TimeUnit var5) throws InterruptedException {
      Preconditions.checkNotNull(var1);
      long var8 = System.nanoTime();
      var3 = var5.toNanos(var3);
      int var6 = 0;

      int var7;
      while (true) {
         var7 = var6;
         if (var6 >= var2) {
            break;
         }

         var7 = var6 + var0.drainTo(var1, var2 - var6);
         var6 = var7;
         if (var7 < var2) {
            Object var11 = var0.poll(var8 + var3 - System.nanoTime(), TimeUnit.NANOSECONDS);
            if (var11 == null) {
               break;
            }

            var1.add(var11);
            var6 = var7 + 1;
         }
      }

      return var7;
   }

   public static <E> int drainUninterruptibly(BlockingQueue<E> param0, Collection<? super E> param1, int param2, long param3, TimeUnit param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 04: pop
      // 05: invokestatic java/lang/System.nanoTime ()J
      // 08: lstore 10
      // 0a: aload 5
      // 0c: lload 3
      // 0d: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 10: lstore 3
      // 11: bipush 0
      // 12: istore 6
      // 14: bipush 0
      // 15: istore 7
      // 17: iload 6
      // 19: istore 9
      // 1b: iload 7
      // 1d: istore 8
      // 1f: iload 6
      // 21: iload 2
      // 22: if_icmpge 96
      // 25: iload 7
      // 27: istore 8
      // 29: aload 0
      // 2a: aload 1
      // 2b: iload 2
      // 2c: iload 6
      // 2e: isub
      // 2f: invokeinterface java/util/concurrent/BlockingQueue.drainTo (Ljava/util/Collection;I)I 3
      // 34: istore 9
      // 36: iload 6
      // 38: iload 9
      // 3a: iadd
      // 3b: istore 9
      // 3d: iload 9
      // 3f: istore 6
      // 41: iload 9
      // 43: iload 2
      // 44: if_icmpge 17
      // 47: iload 7
      // 49: istore 8
      // 4b: aload 0
      // 4c: lload 10
      // 4e: lload 3
      // 4f: ladd
      // 50: invokestatic java/lang/System.nanoTime ()J
      // 53: lsub
      // 54: getstatic java/util/concurrent/TimeUnit.NANOSECONDS Ljava/util/concurrent/TimeUnit;
      // 57: invokeinterface java/util/concurrent/BlockingQueue.poll (JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object; 4
      // 5c: astore 5
      // 5e: aload 5
      // 60: ifnonnull 6a
      // 63: iload 7
      // 65: istore 8
      // 67: goto 96
      // 6a: iload 7
      // 6c: istore 8
      // 6e: aload 1
      // 6f: aload 5
      // 71: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 76: pop
      // 77: iload 9
      // 79: bipush 1
      // 7a: iadd
      // 7b: istore 6
      // 7d: goto 17
      // 80: astore 5
      // 82: bipush 1
      // 83: istore 7
      // 85: goto 47
      // 88: astore 0
      // 89: iload 8
      // 8b: ifeq 94
      // 8e: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 91: invokevirtual java/lang/Thread.interrupt ()V
      // 94: aload 0
      // 95: athrow
      // 96: iload 8
      // 98: ifeq a1
      // 9b: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 9e: invokevirtual java/lang/Thread.interrupt ()V
      // a1: iload 9
      // a3: ireturn
   }

   public static <E> ArrayBlockingQueue<E> newArrayBlockingQueue(int var0) {
      return new ArrayBlockingQueue<>(var0);
   }

   public static <E> ArrayDeque<E> newArrayDeque() {
      return new ArrayDeque<>();
   }

   public static <E> ArrayDeque<E> newArrayDeque(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new ArrayDeque<>((Collection<? extends E>)var0);
      } else {
         ArrayDeque var1 = new ArrayDeque();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> ConcurrentLinkedQueue<E> newConcurrentLinkedQueue() {
      return new ConcurrentLinkedQueue<>();
   }

   public static <E> ConcurrentLinkedQueue<E> newConcurrentLinkedQueue(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new ConcurrentLinkedQueue<>((Collection<? extends E>)var0);
      } else {
         ConcurrentLinkedQueue var1 = new ConcurrentLinkedQueue();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> LinkedBlockingDeque<E> newLinkedBlockingDeque() {
      return new LinkedBlockingDeque<>();
   }

   public static <E> LinkedBlockingDeque<E> newLinkedBlockingDeque(int var0) {
      return new LinkedBlockingDeque<>(var0);
   }

   public static <E> LinkedBlockingDeque<E> newLinkedBlockingDeque(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new LinkedBlockingDeque<>((Collection<? extends E>)var0);
      } else {
         LinkedBlockingDeque var1 = new LinkedBlockingDeque();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> LinkedBlockingQueue<E> newLinkedBlockingQueue() {
      return new LinkedBlockingQueue<>();
   }

   public static <E> LinkedBlockingQueue<E> newLinkedBlockingQueue(int var0) {
      return new LinkedBlockingQueue<>(var0);
   }

   public static <E> LinkedBlockingQueue<E> newLinkedBlockingQueue(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new LinkedBlockingQueue<>((Collection<? extends E>)var0);
      } else {
         LinkedBlockingQueue var1 = new LinkedBlockingQueue();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E extends Comparable> PriorityBlockingQueue<E> newPriorityBlockingQueue() {
      return new PriorityBlockingQueue<>();
   }

   public static <E extends Comparable> PriorityBlockingQueue<E> newPriorityBlockingQueue(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new PriorityBlockingQueue<>((Collection<? extends E>)var0);
      } else {
         PriorityBlockingQueue var1 = new PriorityBlockingQueue();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E extends Comparable> PriorityQueue<E> newPriorityQueue() {
      return new PriorityQueue<>();
   }

   public static <E extends Comparable> PriorityQueue<E> newPriorityQueue(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new PriorityQueue<>((Collection<? extends E>)var0);
      } else {
         PriorityQueue var1 = new PriorityQueue();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> SynchronousQueue<E> newSynchronousQueue() {
      return new SynchronousQueue<>();
   }

   public static <E> Deque<E> synchronizedDeque(Deque<E> var0) {
      return Synchronized.deque(var0, null);
   }

   public static <E> Queue<E> synchronizedQueue(Queue<E> var0) {
      return Synchronized.queue(var0, null);
   }
}
