package androidx.core.os;

import android.os.Build.VERSION;

public final class CancellationSignal {
   private boolean mCancelInProgress;
   private Object mCancellationSignalObj;
   private boolean mIsCanceled;
   private CancellationSignal.OnCancelListener mOnCancelListener;

   private void waitForCancelFinishedLocked() {
      while (this.mCancelInProgress) {
         try {
            this.wait();
         } catch (InterruptedException var2) {
         }
      }
   }

   public void cancel() {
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
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield androidx/core/os/CancellationSignal.mIsCanceled Z
      // 06: ifeq 0c
      // 09: aload 0
      // 0a: monitorexit
      // 0b: return
      // 0c: aload 0
      // 0d: bipush 1
      // 0e: putfield androidx/core/os/CancellationSignal.mIsCanceled Z
      // 11: aload 0
      // 12: bipush 1
      // 13: putfield androidx/core/os/CancellationSignal.mCancelInProgress Z
      // 16: aload 0
      // 17: getfield androidx/core/os/CancellationSignal.mOnCancelListener Landroidx/core/os/CancellationSignal$OnCancelListener;
      // 1a: astore 1
      // 1b: aload 0
      // 1c: getfield androidx/core/os/CancellationSignal.mCancellationSignalObj Ljava/lang/Object;
      // 1f: astore 2
      // 20: aload 0
      // 21: monitorexit
      // 22: aload 1
      // 23: ifnull 33
      // 26: aload 1
      // 27: invokeinterface androidx/core/os/CancellationSignal$OnCancelListener.onCancel ()V 1
      // 2c: goto 33
      // 2f: astore 1
      // 30: goto 49
      // 33: aload 2
      // 34: ifnull 5d
      // 37: getstatic android/os/Build$VERSION.SDK_INT I
      // 3a: bipush 16
      // 3c: if_icmplt 5d
      // 3f: aload 2
      // 40: checkcast android/os/CancellationSignal
      // 43: invokevirtual android/os/CancellationSignal.cancel ()V
      // 46: goto 5d
      // 49: aload 0
      // 4a: monitorenter
      // 4b: aload 0
      // 4c: bipush 0
      // 4d: putfield androidx/core/os/CancellationSignal.mCancelInProgress Z
      // 50: aload 0
      // 51: invokevirtual java/lang/Object.notifyAll ()V
      // 54: aload 0
      // 55: monitorexit
      // 56: aload 1
      // 57: athrow
      // 58: astore 1
      // 59: aload 0
      // 5a: monitorexit
      // 5b: aload 1
      // 5c: athrow
      // 5d: aload 0
      // 5e: monitorenter
      // 5f: aload 0
      // 60: bipush 0
      // 61: putfield androidx/core/os/CancellationSignal.mCancelInProgress Z
      // 64: aload 0
      // 65: invokevirtual java/lang/Object.notifyAll ()V
      // 68: aload 0
      // 69: monitorexit
      // 6a: return
      // 6b: astore 1
      // 6c: aload 0
      // 6d: monitorexit
      // 6e: aload 1
      // 6f: athrow
      // 70: astore 1
      // 71: aload 0
      // 72: monitorexit
      // 73: aload 1
      // 74: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Object getCancellationSignalObject() {
      if (VERSION.SDK_INT < 16) {
         return null;
      } else {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label109: {
            Object var14;
            try {
               if (this.mCancellationSignalObj == null) {
                  var14 = new android.os.CancellationSignal();
                  this.mCancellationSignalObj = var14;
                  if (this.mIsCanceled) {
                     ((android.os.CancellationSignal)var14).cancel();
                  }
               }

               var14 = this.mCancellationSignalObj;
               // $VF: monitorexit
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label109;
            }

            label106:
            try {
               return var14;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               break label106;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   public boolean isCanceled() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 0: aload 0
      // 1: monitorenter
      // 2: aload 0
      // 3: getfield androidx/core/os/CancellationSignal.mIsCanceled Z
      // 6: istore 1
      // 7: aload 0
      // 8: monitorexit
      // 9: iload 1
      // a: ireturn
      // b: astore 2
      // c: aload 0
      // d: monitorexit
      // e: aload 2
      // f: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setOnCancelListener(CancellationSignal.OnCancelListener var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label199: {
         try {
            this.waitForCancelFinishedLocked();
            if (this.mOnCancelListener == var1) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var10001 = false;
            break label199;
         }

         label191: {
            try {
               this.mOnCancelListener = var1;
               if (!this.mIsCanceled) {
                  break label191;
               }
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var33 = false;
               break label199;
            }

            if (var1 != null) {
               try {
                  // $VF: monitorexit
               } catch (Throwable var28) {
                  var10000 = var28;
                  boolean var34 = false;
                  break label199;
               }

               var1.onCancel();
               return;
            }
         }

         label185:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var35 = false;
            break label185;
         }
      }

      while (true) {
         Throwable var32 = var10000;

         try {
            // $VF: monitorexit
            throw var32;
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var36 = false;
            continue;
         }
      }
   }

   public void throwIfCanceled() {
      if (this.isCanceled()) {
         throw new OperationCanceledException();
      }
   }

   public interface OnCancelListener {
      void onCancel();
   }
}
