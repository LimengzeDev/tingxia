package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class SequentialExecutor implements Executor {
   private static final Logger log = Logger.getLogger(SequentialExecutor.class.getName());
   private final Executor executor;
   private final Deque<Runnable> queue = new ArrayDeque<>();
   private final SequentialExecutor.QueueWorker worker;
   private long workerRunCount;
   private SequentialExecutor.WorkerRunningState workerRunningState = SequentialExecutor.WorkerRunningState.IDLE;

   SequentialExecutor(Executor var1) {
      this.workerRunCount = 0L;
      this.worker = new SequentialExecutor.QueueWorker(this);
      this.executor = Preconditions.checkNotNull(var1);
   }

   @Override
   public void execute(Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 004: pop
      // 005: aload 0
      // 006: getfield com/google/common/util/concurrent/SequentialExecutor.queue Ljava/util/Deque;
      // 009: astore 7
      // 00b: aload 7
      // 00d: monitorenter
      // 00e: aload 0
      // 00f: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 012: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.RUNNING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 015: if_acmpeq 0ee
      // 018: aload 0
      // 019: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 01c: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.QUEUED Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 01f: if_acmpne 025
      // 022: goto 0ee
      // 025: aload 0
      // 026: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunCount J
      // 029: lstore 4
      // 02b: new com/google/common/util/concurrent/SequentialExecutor$1
      // 02e: astore 6
      // 030: aload 6
      // 032: aload 0
      // 033: aload 1
      // 034: invokespecial com/google/common/util/concurrent/SequentialExecutor$1.<init> (Lcom/google/common/util/concurrent/SequentialExecutor;Ljava/lang/Runnable;)V
      // 037: aload 0
      // 038: getfield com/google/common/util/concurrent/SequentialExecutor.queue Ljava/util/Deque;
      // 03b: aload 6
      // 03d: invokeinterface java/util/Deque.add (Ljava/lang/Object;)Z 2
      // 042: pop
      // 043: aload 0
      // 044: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.QUEUING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 047: putfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 04a: aload 7
      // 04c: monitorexit
      // 04d: bipush 1
      // 04e: istore 3
      // 04f: bipush 1
      // 050: istore 2
      // 051: aload 0
      // 052: getfield com/google/common/util/concurrent/SequentialExecutor.executor Ljava/util/concurrent/Executor;
      // 055: aload 0
      // 056: getfield com/google/common/util/concurrent/SequentialExecutor.worker Lcom/google/common/util/concurrent/SequentialExecutor$QueueWorker;
      // 059: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 05e: aload 0
      // 05f: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 062: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.QUEUING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 065: if_acmpeq 06b
      // 068: goto 06d
      // 06b: bipush 0
      // 06c: istore 2
      // 06d: iload 2
      // 06e: ifeq 072
      // 071: return
      // 072: aload 0
      // 073: getfield com/google/common/util/concurrent/SequentialExecutor.queue Ljava/util/Deque;
      // 076: astore 6
      // 078: aload 6
      // 07a: monitorenter
      // 07b: aload 0
      // 07c: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunCount J
      // 07f: lload 4
      // 081: lcmp
      // 082: ifne 096
      // 085: aload 0
      // 086: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 089: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.QUEUING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 08c: if_acmpne 096
      // 08f: aload 0
      // 090: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.QUEUED Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 093: putfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 096: aload 6
      // 098: monitorexit
      // 099: return
      // 09a: astore 1
      // 09b: aload 6
      // 09d: monitorexit
      // 09e: aload 1
      // 09f: athrow
      // 0a0: astore 1
      // 0a1: goto 0a5
      // 0a4: astore 1
      // 0a5: aload 0
      // 0a6: getfield com/google/common/util/concurrent/SequentialExecutor.queue Ljava/util/Deque;
      // 0a9: astore 7
      // 0ab: aload 7
      // 0ad: monitorenter
      // 0ae: aload 0
      // 0af: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 0b2: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.IDLE Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 0b5: if_acmpeq 0c2
      // 0b8: aload 0
      // 0b9: getfield com/google/common/util/concurrent/SequentialExecutor.workerRunningState Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 0bc: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.QUEUING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
      // 0bf: if_acmpne 0d5
      // 0c2: aload 0
      // 0c3: getfield com/google/common/util/concurrent/SequentialExecutor.queue Ljava/util/Deque;
      // 0c6: aload 6
      // 0c8: invokeinterface java/util/Deque.removeLastOccurrence (Ljava/lang/Object;)Z 2
      // 0cd: ifeq 0d5
      // 0d0: iload 3
      // 0d1: istore 2
      // 0d2: goto 0d7
      // 0d5: bipush 0
      // 0d6: istore 2
      // 0d7: aload 1
      // 0d8: instanceof java/util/concurrent/RejectedExecutionException
      // 0db: ifeq 0e6
      // 0de: iload 2
      // 0df: ifne 0e6
      // 0e2: aload 7
      // 0e4: monitorexit
      // 0e5: return
      // 0e6: aload 1
      // 0e7: athrow
      // 0e8: astore 1
      // 0e9: aload 7
      // 0eb: monitorexit
      // 0ec: aload 1
      // 0ed: athrow
      // 0ee: aload 0
      // 0ef: getfield com/google/common/util/concurrent/SequentialExecutor.queue Ljava/util/Deque;
      // 0f2: aload 1
      // 0f3: invokeinterface java/util/Deque.add (Ljava/lang/Object;)Z 2
      // 0f8: pop
      // 0f9: aload 7
      // 0fb: monitorexit
      // 0fc: return
      // 0fd: astore 1
      // 0fe: aload 7
      // 100: monitorexit
      // 101: aload 1
      // 102: athrow
   }

   @Override
   public String toString() {
      int var1 = System.identityHashCode(this);
      String var2 = String.valueOf(this.executor);
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 32);
      var3.append("SequentialExecutor@");
      var3.append(var1);
      var3.append("{");
      var3.append(var2);
      var3.append("}");
      return var3.toString();
   }

   private final class QueueWorker implements Runnable {
      @CheckForNull
      Runnable task;
      final SequentialExecutor this$0;

      private QueueWorker(SequentialExecutor var1) {
         this.this$0 = var1;
      }

      private void workOnQueue() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: bipush 0
         // 001: istore 4
         // 003: bipush 0
         // 004: istore 1
         // 005: iload 1
         // 006: istore 3
         // 007: aload 0
         // 008: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 00b: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$100 (Lcom/google/common/util/concurrent/SequentialExecutor;)Ljava/util/Deque;
         // 00e: astore 6
         // 010: iload 1
         // 011: istore 3
         // 012: aload 6
         // 014: monitorenter
         // 015: iload 4
         // 017: istore 2
         // 018: iload 4
         // 01a: ifne 04d
         // 01d: aload 0
         // 01e: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 021: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$200 (Lcom/google/common/util/concurrent/SequentialExecutor;)Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 024: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.RUNNING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 027: if_acmpne 038
         // 02a: aload 6
         // 02c: monitorexit
         // 02d: iload 1
         // 02e: ifeq 037
         // 031: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 034: invokevirtual java/lang/Thread.interrupt ()V
         // 037: return
         // 038: aload 0
         // 039: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 03c: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$308 (Lcom/google/common/util/concurrent/SequentialExecutor;)J
         // 03f: pop2
         // 040: aload 0
         // 041: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 044: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.RUNNING Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 047: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$202 (Lcom/google/common/util/concurrent/SequentialExecutor;Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;)Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 04a: pop
         // 04b: bipush 1
         // 04c: istore 2
         // 04d: aload 0
         // 04e: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 051: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$100 (Lcom/google/common/util/concurrent/SequentialExecutor;)Ljava/util/Deque;
         // 054: invokeinterface java/util/Deque.poll ()Ljava/lang/Object; 1
         // 059: checkcast java/lang/Runnable
         // 05c: astore 7
         // 05e: aload 0
         // 05f: aload 7
         // 061: putfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.task Ljava/lang/Runnable;
         // 064: aload 7
         // 066: ifnonnull 082
         // 069: aload 0
         // 06a: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 06d: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.IDLE Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 070: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$202 (Lcom/google/common/util/concurrent/SequentialExecutor;Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;)Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 073: pop
         // 074: aload 6
         // 076: monitorexit
         // 077: iload 1
         // 078: ifeq 081
         // 07b: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 07e: invokevirtual java/lang/Thread.interrupt ()V
         // 081: return
         // 082: aload 6
         // 084: monitorexit
         // 085: iload 1
         // 086: istore 3
         // 087: invokestatic java/lang/Thread.interrupted ()Z
         // 08a: istore 5
         // 08c: iload 1
         // 08d: iload 5
         // 08f: ior
         // 090: istore 1
         // 091: aload 0
         // 092: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.task Ljava/lang/Runnable;
         // 095: invokeinterface java/lang/Runnable.run ()V 1
         // 09a: iload 1
         // 09b: istore 3
         // 09c: aload 0
         // 09d: aconst_null
         // 09e: putfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.task Ljava/lang/Runnable;
         // 0a1: iload 2
         // 0a2: istore 4
         // 0a4: goto 005
         // 0a7: astore 6
         // 0a9: goto 0f9
         // 0ac: astore 10
         // 0ae: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$400 ()Ljava/util/logging/Logger;
         // 0b1: astore 7
         // 0b3: getstatic java/util/logging/Level.SEVERE Ljava/util/logging/Level;
         // 0b6: astore 6
         // 0b8: aload 0
         // 0b9: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.task Ljava/lang/Runnable;
         // 0bc: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 0bf: astore 8
         // 0c1: aload 8
         // 0c3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 0c6: invokevirtual java/lang/String.length ()I
         // 0c9: istore 3
         // 0ca: new java/lang/StringBuilder
         // 0cd: astore 9
         // 0cf: aload 9
         // 0d1: iload 3
         // 0d2: bipush 35
         // 0d4: iadd
         // 0d5: invokespecial java/lang/StringBuilder.<init> (I)V
         // 0d8: aload 9
         // 0da: ldc "Exception while executing runnable "
         // 0dc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 0df: pop
         // 0e0: aload 9
         // 0e2: aload 8
         // 0e4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 0e7: pop
         // 0e8: aload 7
         // 0ea: aload 6
         // 0ec: aload 9
         // 0ee: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 0f1: aload 10
         // 0f3: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 0f6: goto 09a
         // 0f9: iload 1
         // 0fa: istore 3
         // 0fb: aload 0
         // 0fc: aconst_null
         // 0fd: putfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.task Ljava/lang/Runnable;
         // 100: iload 1
         // 101: istore 3
         // 102: aload 6
         // 104: athrow
         // 105: astore 7
         // 107: aload 6
         // 109: monitorexit
         // 10a: iload 1
         // 10b: istore 3
         // 10c: aload 7
         // 10e: athrow
         // 10f: astore 6
         // 111: iload 3
         // 112: ifeq 11b
         // 115: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 118: invokevirtual java/lang/Thread.interrupt ()V
         // 11b: aload 6
         // 11d: athrow
      }

      @Override
      public void run() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokespecial com/google/common/util/concurrent/SequentialExecutor$QueueWorker.workOnQueue ()V
         // 04: return
         // 05: astore 2
         // 06: aload 0
         // 07: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 0a: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$100 (Lcom/google/common/util/concurrent/SequentialExecutor;)Ljava/util/Deque;
         // 0d: astore 1
         // 0e: aload 1
         // 0f: monitorenter
         // 10: aload 0
         // 11: getfield com/google/common/util/concurrent/SequentialExecutor$QueueWorker.this$0 Lcom/google/common/util/concurrent/SequentialExecutor;
         // 14: getstatic com/google/common/util/concurrent/SequentialExecutor$WorkerRunningState.IDLE Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 17: invokestatic com/google/common/util/concurrent/SequentialExecutor.access$202 (Lcom/google/common/util/concurrent/SequentialExecutor;Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;)Lcom/google/common/util/concurrent/SequentialExecutor$WorkerRunningState;
         // 1a: pop
         // 1b: aload 1
         // 1c: monitorexit
         // 1d: aload 2
         // 1e: athrow
         // 1f: astore 2
         // 20: aload 1
         // 21: monitorexit
         // 22: aload 2
         // 23: athrow
      }

      @Override
      public String toString() {
         Runnable var1 = this.task;
         if (var1 != null) {
            String var4 = String.valueOf(var1);
            StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 34);
            var5.append("SequentialExecutorWorker{running=");
            var5.append(var4);
            var5.append("}");
            return var5.toString();
         } else {
            String var2 = String.valueOf(this.this$0.workerRunningState);
            StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 32);
            var3.append("SequentialExecutorWorker{state=");
            var3.append(var2);
            var3.append("}");
            return var3.toString();
         }
      }
   }

   static enum WorkerRunningState {
      IDLE,
      QUEUED,
      QUEUING,
      RUNNING;
      private static final SequentialExecutor.WorkerRunningState[] $VALUES = $values();
   }
}
