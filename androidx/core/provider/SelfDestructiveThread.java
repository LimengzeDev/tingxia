package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Handler.Callback;
import java.util.concurrent.Callable;

@Deprecated
public class SelfDestructiveThread {
   private static final int MSG_DESTRUCTION = 0;
   private static final int MSG_INVOKE_RUNNABLE = 1;
   private Callback mCallback;
   private final int mDestructAfterMillisec;
   private int mGeneration;
   private Handler mHandler;
   private final Object mLock = new Object();
   private final int mPriority;
   private HandlerThread mThread;
   private final String mThreadName;

   public SelfDestructiveThread(String var1, int var2, int var3) {
      this.mCallback = new Callback(this) {
         final SelfDestructiveThread this$0;

         {
            this.this$0 = var1;
         }

         public boolean handleMessage(Message var1) {
            int var2 = var1.what;
            if (var2 != 0) {
               if (var2 != 1) {
                  return true;
               } else {
                  this.this$0.onInvokeRunnable((Runnable)var1.obj);
                  return true;
               }
            } else {
               this.this$0.onDestruction();
               return true;
            }
         }
      };
      this.mThreadName = var1;
      this.mPriority = var2;
      this.mDestructAfterMillisec = var3;
      this.mGeneration = 0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void post(Runnable var1) {
      Object var2 = this.mLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.mThread == null) {
               HandlerThread var3 = new HandlerThread(this.mThreadName, this.mPriority);
               this.mThread = var3;
               var3.start();
               Handler var17 = new Handler(this.mThread.getLooper(), this.mCallback);
               this.mHandler = var17;
               this.mGeneration++;
            }

            this.mHandler.removeMessages(0);
            Handler var18 = this.mHandler;
            var18.sendMessage(var18.obtainMessage(1, var1));
            // $VF: monitorexit
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var19 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var20 = false;
            continue;
         }
      }
   }

   public int getGeneration() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/core/provider/SelfDestructiveThread.mLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield androidx/core/provider/SelfDestructiveThread.mGeneration I
      // 0b: istore 1
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: iload 1
      // 0f: ireturn
      // 10: astore 3
      // 11: aload 2
      // 12: monitorexit
      // 13: aload 3
      // 14: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isRunning() {
      Object var3 = this.mLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.mThread != null) {
                     break label99;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label101;
               }

               var1 = false;
               break label100;
            }

            var1 = true;
         }

         label93:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void onDestruction() {
      Object var2 = this.mLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (this.mHandler.hasMessages(1)) {
               // $VF: monitorexit
               return;
            }

            this.mThread.quit();
            this.mThread = null;
            this.mHandler = null;
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var15 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var1 = var10000;

         try {
            // $VF: monitorexit
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            continue;
         }
      }
   }

   void onInvokeRunnable(Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokeinterface java/lang/Runnable.run ()V 1
      // 06: aload 0
      // 07: getfield androidx/core/provider/SelfDestructiveThread.mLock Ljava/lang/Object;
      // 0a: astore 1
      // 0b: aload 1
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield androidx/core/provider/SelfDestructiveThread.mHandler Landroid/os/Handler;
      // 11: bipush 0
      // 12: invokevirtual android/os/Handler.removeMessages (I)V
      // 15: aload 0
      // 16: getfield androidx/core/provider/SelfDestructiveThread.mHandler Landroid/os/Handler;
      // 19: astore 2
      // 1a: aload 2
      // 1b: aload 2
      // 1c: bipush 0
      // 1d: invokevirtual android/os/Handler.obtainMessage (I)Landroid/os/Message;
      // 20: aload 0
      // 21: getfield androidx/core/provider/SelfDestructiveThread.mDestructAfterMillisec I
      // 24: i2l
      // 25: invokevirtual android/os/Handler.sendMessageDelayed (Landroid/os/Message;J)Z
      // 28: pop
      // 29: aload 1
      // 2a: monitorexit
      // 2b: return
      // 2c: astore 2
      // 2d: aload 1
      // 2e: monitorexit
      // 2f: aload 2
      // 30: athrow
   }

   public <T> void postAndReply(Callable<T> var1, SelfDestructiveThread.ReplyCallback<T> var2) {
      this.post(new Runnable(this, var1, CalleeHandler.create(), var2) {
         final SelfDestructiveThread this$0;
         final Callable val$callable;
         final Handler val$calleeHandler;
         final SelfDestructiveThread.ReplyCallback val$reply;

         {
            this.this$0 = var1;
            this.val$callable = var2;
            this.val$calleeHandler = var3;
            this.val$reply = var4;
         }

         @Override
         public void run() {
            Object var1;
            try {
               var1 = this.val$callable.call();
            } catch (Exception var2) {
               var1 = null;
            }

            this.val$calleeHandler.post(new Runnable(this, var1) {
               final <unrepresentable> this$1;
               final Object val$result;

               {
                  this.this$1 = var1;
                  this.val$result = var2;
               }

               @Override
               public void run() {
                  this.this$1.val$reply.onReply(this.val$result);
               }
            });
         }
      });
   }

   public <T> T postAndWait(Callable<T> param1, int param2) throws InterruptedException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/util/concurrent/locks/ReentrantLock
      // 03: dup
      // 04: invokespecial java/util/concurrent/locks/ReentrantLock.<init> ()V
      // 07: astore 7
      // 09: aload 7
      // 0b: invokevirtual java/util/concurrent/locks/ReentrantLock.newCondition ()Ljava/util/concurrent/locks/Condition;
      // 0e: astore 9
      // 10: new java/util/concurrent/atomic/AtomicReference
      // 13: dup
      // 14: invokespecial java/util/concurrent/atomic/AtomicReference.<init> ()V
      // 17: astore 8
      // 19: new java/util/concurrent/atomic/AtomicBoolean
      // 1c: dup
      // 1d: bipush 1
      // 1e: invokespecial java/util/concurrent/atomic/AtomicBoolean.<init> (Z)V
      // 21: astore 10
      // 23: aload 0
      // 24: new androidx/core/provider/SelfDestructiveThread$3
      // 27: dup
      // 28: aload 0
      // 29: aload 8
      // 2b: aload 1
      // 2c: aload 7
      // 2e: aload 10
      // 30: aload 9
      // 32: invokespecial androidx/core/provider/SelfDestructiveThread$3.<init> (Landroidx/core/provider/SelfDestructiveThread;Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/Callable;Ljava/util/concurrent/locks/ReentrantLock;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/locks/Condition;)V
      // 35: invokespecial androidx/core/provider/SelfDestructiveThread.post (Ljava/lang/Runnable;)V
      // 38: aload 7
      // 3a: invokevirtual java/util/concurrent/locks/ReentrantLock.lock ()V
      // 3d: aload 10
      // 3f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 42: ifne 52
      // 45: aload 8
      // 47: invokevirtual java/util/concurrent/atomic/AtomicReference.get ()Ljava/lang/Object;
      // 4a: astore 1
      // 4b: aload 7
      // 4d: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 50: aload 1
      // 51: areturn
      // 52: getstatic java/util/concurrent/TimeUnit.MILLISECONDS Ljava/util/concurrent/TimeUnit;
      // 55: iload 2
      // 56: i2l
      // 57: invokevirtual java/util/concurrent/TimeUnit.toNanos (J)J
      // 5a: lstore 3
      // 5b: aload 9
      // 5d: lload 3
      // 5e: invokeinterface java/util/concurrent/locks/Condition.awaitNanos (J)J 3
      // 63: lstore 5
      // 65: lload 5
      // 67: lstore 3
      // 68: aload 10
      // 6a: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 6d: ifne 7d
      // 70: aload 8
      // 72: invokevirtual java/util/concurrent/atomic/AtomicReference.get ()Ljava/lang/Object;
      // 75: astore 1
      // 76: aload 7
      // 78: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 7b: aload 1
      // 7c: areturn
      // 7d: lload 3
      // 7e: lconst_0
      // 7f: lcmp
      // 80: ifle 86
      // 83: goto 5b
      // 86: new java/lang/InterruptedException
      // 89: astore 1
      // 8a: aload 1
      // 8b: ldc "timeout"
      // 8d: invokespecial java/lang/InterruptedException.<init> (Ljava/lang/String;)V
      // 90: aload 1
      // 91: athrow
      // 92: astore 1
      // 93: aload 7
      // 95: invokevirtual java/util/concurrent/locks/ReentrantLock.unlock ()V
      // 98: aload 1
      // 99: athrow
      // 9a: astore 1
      // 9b: goto 68
   }

   public interface ReplyCallback<T> {
      void onReply(T var1);
   }
}
