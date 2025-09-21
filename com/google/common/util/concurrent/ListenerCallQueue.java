package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

@ElementTypesAreNonnullByDefault
final class ListenerCallQueue<L> {
   private static final Logger logger = Logger.getLogger(ListenerCallQueue.class.getName());
   private final List<ListenerCallQueue.PerListenerQueue<L>> listeners = Collections.synchronizedList(new ArrayList<>());

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void enqueueHelper(ListenerCallQueue.Event<L> var1, Object var2) {
      Preconditions.checkNotNull(var1, "event");
      Preconditions.checkNotNull(var2, "label");
      List var3 = this.listeners;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var4;
         try {
            var4 = this.listeners.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var4.hasNext()) {
                  ((ListenerCallQueue.PerListenerQueue)var4.next()).add(var1, var2);
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var26 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   public void addListener(L var1, Executor var2) {
      Preconditions.checkNotNull(var1, "listener");
      Preconditions.checkNotNull(var2, "executor");
      this.listeners.add(new ListenerCallQueue.PerListenerQueue<>((L)var1, var2));
   }

   public void dispatch() {
      for (int var1 = 0; var1 < this.listeners.size(); var1++) {
         this.listeners.get(var1).dispatch();
      }
   }

   public void enqueue(ListenerCallQueue.Event<L> var1) {
      this.enqueueHelper(var1, var1);
   }

   public void enqueue(ListenerCallQueue.Event<L> var1, String var2) {
      this.enqueueHelper(var1, var2);
   }

   interface Event<L> {
      void call(L var1);
   }

   private static final class PerListenerQueue<L> implements Runnable {
      final Executor executor;
      boolean isThreadScheduled;
      final Queue<Object> labelQueue;
      final L listener;
      final Queue<ListenerCallQueue.Event<L>> waitQueue = Queues.newArrayDeque();

      PerListenerQueue(L var1, Executor var2) {
         this.labelQueue = Queues.newArrayDeque();
         this.listener = Preconditions.checkNotNull((L)var1);
         this.executor = Preconditions.checkNotNull(var2);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void add(ListenerCallQueue.Event<L> var1, Object var2) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.waitQueue.add(var1);
            this.labelQueue.add(var2);
         } finally {
            // $VF: monitorexit
         }
      }

      void dispatch() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.isThreadScheduled Z
         // 06: istore 2
         // 07: bipush 1
         // 08: istore 1
         // 09: iload 2
         // 0a: ifne 15
         // 0d: aload 0
         // 0e: bipush 1
         // 0f: putfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.isThreadScheduled Z
         // 12: goto 17
         // 15: bipush 0
         // 16: istore 1
         // 17: aload 0
         // 18: monitorexit
         // 19: iload 1
         // 1a: ifeq a2
         // 1d: aload 0
         // 1e: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.executor Ljava/util/concurrent/Executor;
         // 21: aload 0
         // 22: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
         // 27: goto a2
         // 2a: astore 5
         // 2c: aload 0
         // 2d: monitorenter
         // 2e: aload 0
         // 2f: bipush 0
         // 30: putfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.isThreadScheduled Z
         // 33: aload 0
         // 34: monitorexit
         // 35: invokestatic com/google/common/util/concurrent/ListenerCallQueue.access$000 ()Ljava/util/logging/Logger;
         // 38: astore 3
         // 39: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
         // 3c: astore 6
         // 3e: aload 0
         // 3f: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.listener Ljava/lang/Object;
         // 42: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 45: astore 8
         // 47: aload 0
         // 48: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.executor Ljava/util/concurrent/Executor;
         // 4b: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 4e: astore 7
         // 50: new java/lang/StringBuilder
         // 53: dup
         // 54: aload 8
         // 56: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 59: invokevirtual java/lang/String.length ()I
         // 5c: bipush 42
         // 5e: iadd
         // 5f: aload 7
         // 61: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 64: invokevirtual java/lang/String.length ()I
         // 67: iadd
         // 68: invokespecial java/lang/StringBuilder.<init> (I)V
         // 6b: astore 4
         // 6d: aload 4
         // 6f: ldc "Exception while running callbacks for "
         // 71: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 74: pop
         // 75: aload 4
         // 77: aload 8
         // 79: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 7c: pop
         // 7d: aload 4
         // 7f: ldc " on "
         // 81: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 84: pop
         // 85: aload 4
         // 87: aload 7
         // 89: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 8c: pop
         // 8d: aload 3
         // 8e: aload 6
         // 90: aload 4
         // 92: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 95: aload 5
         // 97: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 9a: aload 5
         // 9c: athrow
         // 9d: astore 3
         // 9e: aload 0
         // 9f: monitorexit
         // a0: aload 3
         // a1: athrow
         // a2: return
         // a3: astore 3
         // a4: aload 0
         // a5: monitorexit
         // a6: aload 3
         // a7: athrow
      }

      @Override
      public void run() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: bipush 1
         // 01: istore 1
         // 02: aload 0
         // 03: monitorenter
         // 04: aload 0
         // 05: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.isThreadScheduled Z
         // 08: invokestatic com/google/common/base/Preconditions.checkState (Z)V
         // 0b: aload 0
         // 0c: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.waitQueue Ljava/util/Queue;
         // 0f: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
         // 14: checkcast com/google/common/util/concurrent/ListenerCallQueue$Event
         // 17: astore 4
         // 19: aload 0
         // 1a: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.labelQueue Ljava/util/Queue;
         // 1d: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
         // 22: astore 8
         // 24: aload 4
         // 26: ifnonnull 38
         // 29: aload 0
         // 2a: bipush 0
         // 2b: putfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.isThreadScheduled Z
         // 2e: aload 0
         // 2f: monitorexit
         // 30: return
         // 31: astore 4
         // 33: bipush 0
         // 34: istore 1
         // 35: goto bb
         // 38: aload 0
         // 39: monitorexit
         // 3a: aload 4
         // 3c: aload 0
         // 3d: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.listener Ljava/lang/Object;
         // 40: invokeinterface com/google/common/util/concurrent/ListenerCallQueue$Event.call (Ljava/lang/Object;)V 2
         // 45: goto 00
         // 48: astore 7
         // 4a: invokestatic com/google/common/util/concurrent/ListenerCallQueue.access$000 ()Ljava/util/logging/Logger;
         // 4d: astore 5
         // 4f: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
         // 52: astore 6
         // 54: aload 0
         // 55: getfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.listener Ljava/lang/Object;
         // 58: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 5b: astore 4
         // 5d: aload 8
         // 5f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 62: astore 8
         // 64: aload 4
         // 66: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 69: invokevirtual java/lang/String.length ()I
         // 6c: istore 2
         // 6d: aload 8
         // 6f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 72: invokevirtual java/lang/String.length ()I
         // 75: istore 3
         // 76: new java/lang/StringBuilder
         // 79: astore 9
         // 7b: aload 9
         // 7d: iload 2
         // 7e: bipush 37
         // 80: iadd
         // 81: iload 3
         // 82: iadd
         // 83: invokespecial java/lang/StringBuilder.<init> (I)V
         // 86: aload 9
         // 88: ldc "Exception while executing callback: "
         // 8a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 8d: pop
         // 8e: aload 9
         // 90: aload 4
         // 92: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 95: pop
         // 96: aload 9
         // 98: ldc " "
         // 9a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 9d: pop
         // 9e: aload 9
         // a0: aload 8
         // a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // a5: pop
         // a6: aload 5
         // a8: aload 6
         // aa: aload 9
         // ac: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // af: aload 7
         // b1: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
         // b4: goto 00
         // b7: astore 4
         // b9: bipush 1
         // ba: istore 1
         // bb: aload 0
         // bc: monitorexit
         // bd: aload 4
         // bf: athrow
         // c0: astore 4
         // c2: goto cc
         // c5: astore 4
         // c7: goto bb
         // ca: astore 4
         // cc: iload 1
         // cd: ifeq e3
         // d0: aload 0
         // d1: monitorenter
         // d2: aload 0
         // d3: bipush 0
         // d4: putfield com/google/common/util/concurrent/ListenerCallQueue$PerListenerQueue.isThreadScheduled Z
         // d7: aload 0
         // d8: monitorexit
         // d9: goto e3
         // dc: astore 4
         // de: aload 0
         // df: monitorexit
         // e0: aload 4
         // e2: athrow
         // e3: aload 4
         // e5: athrow
      }
   }
}
