package com.google.android.exoplayer2.util;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class RunnableFutureTask<R, E extends Exception> implements RunnableFuture<R> {
   private final Object cancelLock;
   private boolean canceled;
   private Exception exception;
   private final ConditionVariable finished;
   private R result;
   private final ConditionVariable started = new ConditionVariable();
   private Thread workThread;

   protected RunnableFutureTask() {
      this.finished = new ConditionVariable();
      this.cancelLock = new Object();
   }

   private R getResult() throws ExecutionException {
      if (!this.canceled) {
         if (this.exception == null) {
            return this.result;
         } else {
            throw new ExecutionException(this.exception);
         }
      } else {
         throw new CancellationException();
      }
   }

   public final void blockUntilFinished() {
      this.finished.blockUninterruptible();
   }

   public final void blockUntilStarted() {
      this.started.blockUninterruptible();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final boolean cancel(boolean var1) {
      Object var2 = this.cancelLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label401: {
         label403: {
            try {
               if (!this.canceled && !this.finished.isOpen()) {
                  break label403;
               }
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var10001 = false;
               break label401;
            }

            try {
               // $VF: monitorexit
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var77 = false;
               break label401;
            }

            try {
               return false;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var78 = false;
               break label401;
            }
         }

         Thread var3;
         try {
            this.canceled = true;
            this.cancelWork();
            var3 = this.workThread;
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var79 = false;
            break label401;
         }

         if (var3 != null) {
            if (var1) {
               try {
                  var3.interrupt();
               } catch (Throwable var71) {
                  var10000 = var71;
                  boolean var80 = false;
                  break label401;
               }
            }
         } else {
            try {
               this.started.open();
               this.finished.open();
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var81 = false;
               break label401;
            }
         }

         label372:
         try {
            // $VF: monitorexit
            return true;
         } catch (Throwable var69) {
            var10000 = var69;
            boolean var82 = false;
            break label372;
         }
      }

      while (true) {
         Throwable var76 = var10000;

         try {
            // $VF: monitorexit
            throw var76;
         } catch (Throwable var68) {
            var10000 = var68;
            boolean var83 = false;
            continue;
         }
      }
   }

   protected void cancelWork() {
   }

   protected abstract R doWork() throws E;

   @Override
   public final R get() throws ExecutionException, InterruptedException {
      this.finished.block();
      return this.getResult();
   }

   @Override
   public final R get(long var1, TimeUnit var3) throws ExecutionException, InterruptedException, TimeoutException {
      var1 = TimeUnit.MILLISECONDS.convert(var1, var3);
      if (this.finished.block(var1)) {
         return this.getResult();
      } else {
         throw new TimeoutException();
      }
   }

   @Override
   public final boolean isCancelled() {
      return this.canceled;
   }

   @Override
   public final boolean isDone() {
      return this.finished.isOpen();
   }

   @Override
   public final void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/util/RunnableFutureTask.cancelLock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/exoplayer2/util/RunnableFutureTask.canceled Z
      // 0b: ifeq 11
      // 0e: aload 1
      // 0f: monitorexit
      // 10: return
      // 11: aload 0
      // 12: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 15: putfield com/google/android/exoplayer2/util/RunnableFutureTask.workThread Ljava/lang/Thread;
      // 18: aload 1
      // 19: monitorexit
      // 1a: aload 0
      // 1b: getfield com/google/android/exoplayer2/util/RunnableFutureTask.started Lcom/google/android/exoplayer2/util/ConditionVariable;
      // 1e: invokevirtual com/google/android/exoplayer2/util/ConditionVariable.open ()Z
      // 21: pop
      // 22: aload 0
      // 23: aload 0
      // 24: invokevirtual com/google/android/exoplayer2/util/RunnableFutureTask.doWork ()Ljava/lang/Object;
      // 27: putfield com/google/android/exoplayer2/util/RunnableFutureTask.result Ljava/lang/Object;
      // 2a: aload 0
      // 2b: getfield com/google/android/exoplayer2/util/RunnableFutureTask.cancelLock Ljava/lang/Object;
      // 2e: astore 2
      // 2f: aload 2
      // 30: monitorenter
      // 31: aload 0
      // 32: getfield com/google/android/exoplayer2/util/RunnableFutureTask.finished Lcom/google/android/exoplayer2/util/ConditionVariable;
      // 35: invokevirtual com/google/android/exoplayer2/util/ConditionVariable.open ()Z
      // 38: pop
      // 39: aload 0
      // 3a: aconst_null
      // 3b: putfield com/google/android/exoplayer2/util/RunnableFutureTask.workThread Ljava/lang/Thread;
      // 3e: invokestatic java/lang/Thread.interrupted ()Z
      // 41: pop
      // 42: aload 2
      // 43: monitorexit
      // 44: goto 70
      // 47: astore 1
      // 48: aload 2
      // 49: monitorexit
      // 4a: aload 1
      // 4b: athrow
      // 4c: astore 2
      // 4d: goto 76
      // 50: astore 1
      // 51: aload 0
      // 52: aload 1
      // 53: putfield com/google/android/exoplayer2/util/RunnableFutureTask.exception Ljava/lang/Exception;
      // 56: aload 0
      // 57: getfield com/google/android/exoplayer2/util/RunnableFutureTask.cancelLock Ljava/lang/Object;
      // 5a: astore 2
      // 5b: aload 2
      // 5c: monitorenter
      // 5d: aload 0
      // 5e: getfield com/google/android/exoplayer2/util/RunnableFutureTask.finished Lcom/google/android/exoplayer2/util/ConditionVariable;
      // 61: invokevirtual com/google/android/exoplayer2/util/ConditionVariable.open ()Z
      // 64: pop
      // 65: aload 0
      // 66: aconst_null
      // 67: putfield com/google/android/exoplayer2/util/RunnableFutureTask.workThread Ljava/lang/Thread;
      // 6a: invokestatic java/lang/Thread.interrupted ()Z
      // 6d: pop
      // 6e: aload 2
      // 6f: monitorexit
      // 70: return
      // 71: astore 1
      // 72: aload 2
      // 73: monitorexit
      // 74: aload 1
      // 75: athrow
      // 76: aload 0
      // 77: getfield com/google/android/exoplayer2/util/RunnableFutureTask.cancelLock Ljava/lang/Object;
      // 7a: astore 1
      // 7b: aload 1
      // 7c: monitorenter
      // 7d: aload 0
      // 7e: getfield com/google/android/exoplayer2/util/RunnableFutureTask.finished Lcom/google/android/exoplayer2/util/ConditionVariable;
      // 81: invokevirtual com/google/android/exoplayer2/util/ConditionVariable.open ()Z
      // 84: pop
      // 85: aload 0
      // 86: aconst_null
      // 87: putfield com/google/android/exoplayer2/util/RunnableFutureTask.workThread Ljava/lang/Thread;
      // 8a: invokestatic java/lang/Thread.interrupted ()Z
      // 8d: pop
      // 8e: aload 1
      // 8f: monitorexit
      // 90: aload 2
      // 91: athrow
      // 92: astore 2
      // 93: aload 1
      // 94: monitorexit
      // 95: aload 2
      // 96: athrow
      // 97: astore 2
      // 98: aload 1
      // 99: monitorexit
      // 9a: aload 2
      // 9b: athrow
   }
}
