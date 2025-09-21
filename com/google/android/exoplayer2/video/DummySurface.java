package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Handler.Callback;
import android.view.Surface;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import com.google.android.exoplayer2.util.GlUtil;

public final class DummySurface extends Surface {
   private static final String TAG = "DummySurface";
   private static int secureMode;
   private static boolean secureModeInitialized;
   public final boolean secure;
   private final DummySurface.DummySurfaceThread thread;
   private boolean threadReleased;

   private DummySurface(DummySurface.DummySurfaceThread var1, SurfaceTexture var2, boolean var3) {
      super(var2);
      this.thread = var1;
      this.secure = var3;
   }

   private static int getSecureMode(Context var0) {
      if (GlUtil.isProtectedContentExtensionSupported(var0)) {
         return GlUtil.isSurfacelessContextExtensionSupported() ? 1 : 2;
      } else {
         return 0;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isSecureSupported(Context var0) {
      Class<DummySurface> var4 = DummySurface.class;
      synchronized (var4){} // $VF: monitorenter 

      int var1;
      boolean var2;
      label93: {
         Throwable var10000;
         label97: {
            boolean var3;
            try {
               var3 = secureModeInitialized;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label97;
            }

            var2 = true;
            if (!var3) {
               try {
                  secureMode = getSecureMode(var0);
                  secureModeInitialized = true;
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var18 = false;
                  break label97;
               }
            }

            label85:
            try {
               var1 = secureMode;
               break label93;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               break label85;
            }
         }

         Throwable var17 = var10000;
         // $VF: monitorexit
         throw var17;
      }

      if (var1 == 0) {
         var2 = false;
      }

      // $VF: monitorexit
      return var2;
   }

   public static DummySurface newInstanceV17(Context var0, boolean var1) {
      int var2 = 0;
      boolean var3;
      if (var1 && !isSecureSupported(var0)) {
         var3 = false;
      } else {
         var3 = true;
      }

      Assertions.checkState(var3);
      DummySurface.DummySurfaceThread var4 = new DummySurface.DummySurfaceThread();
      if (var1) {
         var2 = secureMode;
      }

      return var4.init(var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void release() {
      super.release();
      DummySurface.DummySurfaceThread var1 = this.thread;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (!this.threadReleased) {
               this.thread.release();
               this.threadReleased = true;
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var16 = false;
            continue;
         }
      }
   }

   private static class DummySurfaceThread extends HandlerThread implements Callback {
      private static final int MSG_INIT = 1;
      private static final int MSG_RELEASE = 2;
      private EGLSurfaceTexture eglSurfaceTexture;
      private Handler handler;
      private Error initError;
      private RuntimeException initException;
      private DummySurface surface;

      public DummySurfaceThread() {
         super("ExoPlayer:DummySurface");
      }

      private void initInternal(int var1) {
         Assertions.checkNotNull(this.eglSurfaceTexture);
         this.eglSurfaceTexture.init(var1);
         SurfaceTexture var3 = this.eglSurfaceTexture.getSurfaceTexture();
         boolean var2;
         if (var1 != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.surface = new DummySurface(this, var3, var2);
      }

      private void releaseInternal() {
         Assertions.checkNotNull(this.eglSurfaceTexture);
         this.eglSurfaceTexture.release();
      }

      public boolean handleMessage(Message param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 1
         // 01: getfield android/os/Message.what I
         // 04: istore 2
         // 05: iload 2
         // 06: bipush 1
         // 07: if_icmpeq 33
         // 0a: iload 2
         // 0b: bipush 2
         // 0c: if_icmpeq 11
         // 0f: bipush 1
         // 10: ireturn
         // 11: aload 0
         // 12: invokespecial com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.releaseInternal ()V
         // 15: aload 0
         // 16: invokevirtual com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.quit ()Z
         // 19: pop
         // 1a: goto 29
         // 1d: astore 1
         // 1e: ldc "DummySurface"
         // 20: ldc "Failed to release dummy surface"
         // 22: aload 1
         // 23: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 26: goto 15
         // 29: bipush 1
         // 2a: ireturn
         // 2b: astore 1
         // 2c: aload 0
         // 2d: invokevirtual com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.quit ()Z
         // 30: pop
         // 31: aload 1
         // 32: athrow
         // 33: aload 0
         // 34: aload 1
         // 35: getfield android/os/Message.arg1 I
         // 38: invokespecial com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initInternal (I)V
         // 3b: aload 0
         // 3c: monitorenter
         // 3d: aload 0
         // 3e: invokevirtual java/lang/Object.notify ()V
         // 41: aload 0
         // 42: monitorexit
         // 43: goto 83
         // 46: astore 1
         // 47: aload 0
         // 48: monitorexit
         // 49: aload 1
         // 4a: athrow
         // 4b: astore 1
         // 4c: goto 8a
         // 4f: astore 1
         // 50: ldc "DummySurface"
         // 52: ldc "Failed to initialize dummy surface"
         // 54: aload 1
         // 55: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 58: aload 0
         // 59: aload 1
         // 5a: putfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initError Ljava/lang/Error;
         // 5d: aload 0
         // 5e: monitorenter
         // 5f: aload 0
         // 60: invokevirtual java/lang/Object.notify ()V
         // 63: aload 0
         // 64: monitorexit
         // 65: goto 83
         // 68: astore 1
         // 69: aload 0
         // 6a: monitorexit
         // 6b: aload 1
         // 6c: athrow
         // 6d: astore 1
         // 6e: ldc "DummySurface"
         // 70: ldc "Failed to initialize dummy surface"
         // 72: aload 1
         // 73: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
         // 76: aload 0
         // 77: aload 1
         // 78: putfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initException Ljava/lang/RuntimeException;
         // 7b: aload 0
         // 7c: monitorenter
         // 7d: aload 0
         // 7e: invokevirtual java/lang/Object.notify ()V
         // 81: aload 0
         // 82: monitorexit
         // 83: bipush 1
         // 84: ireturn
         // 85: astore 1
         // 86: aload 0
         // 87: monitorexit
         // 88: aload 1
         // 89: athrow
         // 8a: aload 0
         // 8b: monitorenter
         // 8c: aload 0
         // 8d: invokevirtual java/lang/Object.notify ()V
         // 90: aload 0
         // 91: monitorexit
         // 92: aload 1
         // 93: athrow
         // 94: astore 1
         // 95: aload 0
         // 96: monitorexit
         // 97: aload 1
         // 98: athrow
      }

      public DummySurface init(int param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokevirtual com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.start ()V
         // 04: aload 0
         // 05: new android/os/Handler
         // 08: dup
         // 09: aload 0
         // 0a: invokevirtual com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.getLooper ()Landroid/os/Looper;
         // 0d: aload 0
         // 0e: invokespecial android/os/Handler.<init> (Landroid/os/Looper;Landroid/os/Handler$Callback;)V
         // 11: putfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.handler Landroid/os/Handler;
         // 14: aload 0
         // 15: new com/google/android/exoplayer2/util/EGLSurfaceTexture
         // 18: dup
         // 19: aload 0
         // 1a: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.handler Landroid/os/Handler;
         // 1d: invokespecial com/google/android/exoplayer2/util/EGLSurfaceTexture.<init> (Landroid/os/Handler;)V
         // 20: putfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.eglSurfaceTexture Lcom/google/android/exoplayer2/util/EGLSurfaceTexture;
         // 23: aload 0
         // 24: monitorenter
         // 25: aload 0
         // 26: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.handler Landroid/os/Handler;
         // 29: astore 3
         // 2a: bipush 0
         // 2b: istore 2
         // 2c: aload 3
         // 2d: bipush 1
         // 2e: iload 1
         // 2f: bipush 0
         // 30: invokevirtual android/os/Handler.obtainMessage (III)Landroid/os/Message;
         // 33: invokevirtual android/os/Message.sendToTarget ()V
         // 36: iload 2
         // 37: istore 1
         // 38: aload 0
         // 39: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.surface Lcom/google/android/exoplayer2/video/DummySurface;
         // 3c: ifnonnull 5c
         // 3f: aload 0
         // 40: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initException Ljava/lang/RuntimeException;
         // 43: ifnonnull 5c
         // 46: aload 0
         // 47: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initError Ljava/lang/Error;
         // 4a: astore 3
         // 4b: aload 3
         // 4c: ifnonnull 5c
         // 4f: aload 0
         // 50: invokevirtual java/lang/Object.wait ()V
         // 53: goto 38
         // 56: astore 3
         // 57: bipush 1
         // 58: istore 1
         // 59: goto 38
         // 5c: aload 0
         // 5d: monitorexit
         // 5e: iload 1
         // 5f: ifeq 68
         // 62: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
         // 65: invokevirtual java/lang/Thread.interrupt ()V
         // 68: aload 0
         // 69: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initException Ljava/lang/RuntimeException;
         // 6c: astore 3
         // 6d: aload 3
         // 6e: ifnonnull 87
         // 71: aload 0
         // 72: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.initError Ljava/lang/Error;
         // 75: astore 3
         // 76: aload 3
         // 77: ifnonnull 85
         // 7a: aload 0
         // 7b: getfield com/google/android/exoplayer2/video/DummySurface$DummySurfaceThread.surface Lcom/google/android/exoplayer2/video/DummySurface;
         // 7e: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 81: checkcast com/google/android/exoplayer2/video/DummySurface
         // 84: areturn
         // 85: aload 3
         // 86: athrow
         // 87: aload 3
         // 88: athrow
         // 89: astore 3
         // 8a: aload 0
         // 8b: monitorexit
         // 8c: aload 3
         // 8d: athrow
      }

      public void release() {
         Assertions.checkNotNull(this.handler);
         this.handler.sendEmptyMessage(2);
      }
   }
}
