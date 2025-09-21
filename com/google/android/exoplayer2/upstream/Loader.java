package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.Loader.Callback;
import com.google.android.exoplayer2.upstream.Loader.Loadable;
import com.google.android.exoplayer2.upstream.Loader.ReleaseCallback;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

public final class Loader implements LoaderErrorThrower {
   private static final int ACTION_TYPE_DONT_RETRY = 2;
   private static final int ACTION_TYPE_DONT_RETRY_FATAL = 3;
   private static final int ACTION_TYPE_RETRY = 0;
   private static final int ACTION_TYPE_RETRY_AND_RESET_ERROR_COUNT = 1;
   public static final Loader.LoadErrorAction DONT_RETRY = new Loader.LoadErrorAction(2, -9223372036854775807L);
   public static final Loader.LoadErrorAction DONT_RETRY_FATAL = new Loader.LoadErrorAction(3, -9223372036854775807L);
   public static final Loader.LoadErrorAction RETRY = createRetryAction(false, -9223372036854775807L);
   public static final Loader.LoadErrorAction RETRY_RESET_ERROR_COUNT = createRetryAction(true, -9223372036854775807L);
   private static final String THREAD_NAME_PREFIX = "ExoPlayer:Loader:";
   private Loader.LoadTask<? extends Loadable> currentTask;
   private final ExecutorService downloadExecutorService;
   private IOException fatalError;

   public Loader(String var1) {
      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "ExoPlayer:Loader:".concat(var1);
      } else {
         var1 = new String("ExoPlayer:Loader:");
      }

      this.downloadExecutorService = Util.newSingleThreadExecutor(var1);
   }

   public static Loader.LoadErrorAction createRetryAction(boolean var0, long var1) {
      return new Loader.LoadErrorAction(var0, var1);
   }

   public void cancelLoading() {
      Assertions.checkStateNotNull(this.currentTask).cancel(false);
   }

   public void clearFatalError() {
      this.fatalError = null;
   }

   public boolean hasFatalError() {
      boolean var1;
      if (this.fatalError != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isLoading() {
      boolean var1;
      if (this.currentTask != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void maybeThrowError() throws IOException {
      this.maybeThrowError(Integer.MIN_VALUE);
   }

   public void maybeThrowError(int var1) throws IOException {
      IOException var3 = this.fatalError;
      if (var3 == null) {
         Loader.LoadTask var4 = this.currentTask;
         if (var4 != null) {
            int var2 = var1;
            if (var1 == Integer.MIN_VALUE) {
               var2 = var4.defaultMinRetryCount;
            }

            var4.maybeThrowError(var2);
         }
      } else {
         throw var3;
      }
   }

   public void release() {
      this.release(null);
   }

   public void release(ReleaseCallback var1) {
      Loader.LoadTask var2 = this.currentTask;
      if (var2 != null) {
         var2.cancel(true);
      }

      if (var1 != null) {
         this.downloadExecutorService.execute(new Loader.ReleaseTask(var1));
      }

      this.downloadExecutorService.shutdown();
   }

   public <T extends Loadable> long startLoading(T var1, Callback<T> var2, int var3) {
      Looper var6 = Assertions.checkStateNotNull(Looper.myLooper());
      this.fatalError = null;
      long var4 = SystemClock.elapsedRealtime();
      new Loader.LoadTask(this, (T)var6, var1, (int)var2, (long)var3, var4).start(0L);
      return var4;
   }

   public static final class LoadErrorAction {
      private final long retryDelayMillis;
      private final int type;

      private LoadErrorAction(int var1, long var2) {
         this.type = var1;
         this.retryDelayMillis = var2;
      }

      public boolean isRetry() {
         int var1 = this.type;
         boolean var3 = true;
         boolean var2 = var3;
         if (var1 != 0) {
            if (var1 == 1) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         return var2;
      }
   }

   private final class LoadTask<T extends Loadable> extends Handler implements Runnable {
      private static final int MSG_FATAL_ERROR = 3;
      private static final int MSG_FINISH = 1;
      private static final int MSG_IO_EXCEPTION = 2;
      private static final int MSG_START = 0;
      private static final String TAG = "LoadTask";
      private Callback<T> callback;
      private boolean canceled;
      private IOException currentError;
      public final int defaultMinRetryCount;
      private int errorCount;
      private Thread executorThread;
      private final T loadable;
      private volatile boolean released;
      private final long startTimeMs;
      final Loader this$0;

      public LoadTask(Looper var1, T var2, Callback<T> var3, int var4, long var5, long param7) {
         super(var2);
         this.this$0 = var1;
         this.loadable = (T)var3;
         this.callback = var4;
         this.defaultMinRetryCount = var5;
         this.startTimeMs = var6;
      }

      private void execute() {
         this.currentError = null;
         this.this$0.downloadExecutorService.execute(Assertions.checkNotNull(this.this$0.currentTask));
      }

      private void finish() {
         this.this$0.currentTask = null;
      }

      private long getRetryDelayMillis() {
         return (long)Math.min((this.errorCount - 1) * 1000, 5000);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void cancel(boolean var1) {
         this.released = var1;
         this.currentError = null;
         if (this.hasMessages(0)) {
            this.canceled = true;
            this.removeMessages(0);
            if (!var1) {
               this.sendEmptyMessage(1);
            }
         } else {
            label174: {
               synchronized (this){} // $VF: monitorenter 

               Throwable var10000;
               label173: {
                  Thread var4;
                  try {
                     this.canceled = true;
                     this.loadable.cancelLoad();
                     var4 = this.executorThread;
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var10001 = false;
                     break label173;
                  }

                  if (var4 != null) {
                     try {
                        var4.interrupt();
                     } catch (Throwable var23) {
                        var10000 = var23;
                        boolean var26 = false;
                        break label173;
                     }
                  }

                  label158:
                  try {
                     // $VF: monitorexit
                     break label174;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var27 = false;
                     break label158;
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
         }

         if (var1) {
            this.finish();
            long var2 = SystemClock.elapsedRealtime();
            Assertions.checkNotNull(this.callback).onLoadCanceled(this.loadable, var2, var2 - this.startTimeMs, true);
            this.callback = null;
         }
      }

      public void handleMessage(Message var1) {
         if (!this.released) {
            if (var1.what == 0) {
               this.execute();
            } else if (var1.what != 3) {
               this.finish();
               long var3 = SystemClock.elapsedRealtime();
               long var5 = var3 - this.startTimeMs;
               Callback var7 = Assertions.checkNotNull(this.callback);
               if (this.canceled) {
                  var7.onLoadCanceled(this.loadable, var3, var5, false);
               } else {
                  int var2 = var1.what;
                  if (var2 != 1) {
                     if (var2 == 2) {
                        IOException var9 = (IOException)var1.obj;
                        this.currentError = var9;
                        var2 = this.errorCount + 1;
                        this.errorCount = var2;
                        Loader.LoadErrorAction var10 = var7.onLoadError(this.loadable, var3, var5, var9, var2);
                        if (var10.type == 3) {
                           this.this$0.fatalError = this.currentError;
                        } else if (var10.type != 2) {
                           if (var10.type == 1) {
                              this.errorCount = 1;
                           }

                           if (var10.retryDelayMillis != -9223372036854775807L) {
                              var3 = var10.retryDelayMillis;
                           } else {
                              var3 = this.getRetryDelayMillis();
                           }

                           this.start(var3);
                        }
                     }
                  } else {
                     try {
                        var7.onLoadCompleted(this.loadable, var3, var5);
                     } catch (RuntimeException var8) {
                        Log.e("LoadTask", "Unexpected exception handling load completed", var8);
                        this.this$0.fatalError = new Loader.UnexpectedLoaderException(var8);
                     }
                  }
               }
            } else {
               throw (Error)var1.obj;
            }
         }
      }

      public void maybeThrowError(int var1) throws IOException {
         IOException var2 = this.currentError;
         if (var2 != null && this.errorCount > var1) {
            throw var2;
         }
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
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.canceled Z
         // 06: ifne 0e
         // 09: bipush 1
         // 0a: istore 1
         // 0b: goto 10
         // 0e: bipush 0
         // 0f: istore 1
         // 10: aload 0
         // 11: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 14: putfield com/google/android/exoplayer2/upstream/Loader$LoadTask.executorThread Ljava/lang/Thread;
         // 17: aload 0
         // 18: monitorexit
         // 19: iload 1
         // 1a: ifeq 5f
         // 1d: aload 0
         // 1e: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.loadable Lcom/google/android/exoplayer2/upstream/Loader$Loadable;
         // 21: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // 24: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
         // 27: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 2a: astore 2
         // 2b: aload 2
         // 2c: invokevirtual java/lang/String.length ()I
         // 2f: ifeq 3c
         // 32: ldc "load:"
         // 34: aload 2
         // 35: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
         // 38: astore 2
         // 39: goto 46
         // 3c: new java/lang/String
         // 3f: dup
         // 40: ldc "load:"
         // 42: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
         // 45: astore 2
         // 46: aload 2
         // 47: invokestatic com/google/android/exoplayer2/util/TraceUtil.beginSection (Ljava/lang/String;)V
         // 4a: aload 0
         // 4b: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.loadable Lcom/google/android/exoplayer2/upstream/Loader$Loadable;
         // 4e: invokeinterface com/google/android/exoplayer2/upstream/Loader$Loadable.load ()V 1
         // 53: invokestatic com/google/android/exoplayer2/util/TraceUtil.endSection ()V
         // 56: goto 5f
         // 59: astore 2
         // 5a: invokestatic com/google/android/exoplayer2/util/TraceUtil.endSection ()V
         // 5d: aload 2
         // 5e: athrow
         // 5f: aload 0
         // 60: monitorenter
         // 61: aload 0
         // 62: aconst_null
         // 63: putfield com/google/android/exoplayer2/upstream/Loader$LoadTask.executorThread Ljava/lang/Thread;
         // 66: invokestatic java/lang/Thread.interrupted ()Z
         // 69: pop
         // 6a: aload 0
         // 6b: monitorexit
         // 6c: aload 0
         // 6d: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.released Z
         // 70: ifne fb
         // 73: aload 0
         // 74: bipush 1
         // 75: invokevirtual com/google/android/exoplayer2/upstream/Loader$LoadTask.sendEmptyMessage (I)Z
         // 78: pop
         // 79: goto fb
         // 7c: astore 2
         // 7d: aload 0
         // 7e: monitorexit
         // 7f: aload 2
         // 80: athrow
         // 81: astore 2
         // 82: aload 0
         // 83: monitorexit
         // 84: aload 2
         // 85: athrow
         // 86: astore 2
         // 87: aload 0
         // 88: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.released Z
         // 8b: ifne a0
         // 8e: ldc "LoadTask"
         // 90: ldc_w "Unexpected error loading stream"
         // 93: aload 2
         // 94: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 97: aload 0
         // 98: bipush 3
         // 99: aload 2
         // 9a: invokevirtual com/google/android/exoplayer2/upstream/Loader$LoadTask.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // 9d: invokevirtual android/os/Message.sendToTarget ()V
         // a0: aload 2
         // a1: athrow
         // a2: astore 2
         // a3: aload 0
         // a4: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.released Z
         // a7: ifne fb
         // aa: ldc "LoadTask"
         // ac: ldc_w "OutOfMemory error loading stream"
         // af: aload 2
         // b0: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // b3: aload 0
         // b4: bipush 2
         // b5: new com/google/android/exoplayer2/upstream/Loader$UnexpectedLoaderException
         // b8: dup
         // b9: aload 2
         // ba: invokespecial com/google/android/exoplayer2/upstream/Loader$UnexpectedLoaderException.<init> (Ljava/lang/Throwable;)V
         // bd: invokevirtual com/google/android/exoplayer2/upstream/Loader$LoadTask.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // c0: invokevirtual android/os/Message.sendToTarget ()V
         // c3: goto fb
         // c6: astore 2
         // c7: aload 0
         // c8: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.released Z
         // cb: ifne fb
         // ce: ldc "LoadTask"
         // d0: ldc_w "Unexpected exception loading stream"
         // d3: aload 2
         // d4: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // d7: aload 0
         // d8: bipush 2
         // d9: new com/google/android/exoplayer2/upstream/Loader$UnexpectedLoaderException
         // dc: dup
         // dd: aload 2
         // de: invokespecial com/google/android/exoplayer2/upstream/Loader$UnexpectedLoaderException.<init> (Ljava/lang/Throwable;)V
         // e1: invokevirtual com/google/android/exoplayer2/upstream/Loader$LoadTask.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // e4: invokevirtual android/os/Message.sendToTarget ()V
         // e7: goto fb
         // ea: astore 2
         // eb: aload 0
         // ec: getfield com/google/android/exoplayer2/upstream/Loader$LoadTask.released Z
         // ef: ifne fb
         // f2: aload 0
         // f3: bipush 2
         // f4: aload 2
         // f5: invokevirtual com/google/android/exoplayer2/upstream/Loader$LoadTask.obtainMessage (ILjava/lang/Object;)Landroid/os/Message;
         // f8: invokevirtual android/os/Message.sendToTarget ()V
         // fb: return
      }

      public void start(long var1) {
         boolean var3;
         if (this.this$0.currentTask == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkState(var3);
         this.this$0.currentTask = this;
         if (var1 > 0L) {
            this.sendEmptyMessageDelayed(0, var1);
         } else {
            this.execute();
         }
      }
   }

   private static final class ReleaseTask implements Runnable {
      private final ReleaseCallback callback;

      public ReleaseTask(ReleaseCallback var1) {
         this.callback = var1;
      }

      @Override
      public void run() {
         this.callback.onLoaderReleased();
      }
   }

   public static final class UnexpectedLoaderException extends IOException {
      public UnexpectedLoaderException(Throwable var1) {
         String var2 = var1.getClass().getSimpleName();
         String var4 = var1.getMessage();
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 13 + String.valueOf(var4).length());
         var3.append("Unexpected ");
         var3.append(var2);
         var3.append(": ");
         var3.append(var4);
         super(var3.toString(), var1);
      }
   }
}
