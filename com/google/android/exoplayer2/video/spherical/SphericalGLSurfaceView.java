package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class SphericalGLSurfaceView extends GLSurfaceView {
   private static final int FIELD_OF_VIEW_DEGREES = 90;
   private static final float PX_PER_DEGREES = 25.0F;
   static final float UPRIGHT_ROLL = (float) Math.PI;
   private static final float Z_FAR = 100.0F;
   private static final float Z_NEAR = 0.1F;
   private boolean isOrientationListenerRegistered;
   private boolean isStarted;
   private final Handler mainHandler;
   private final OrientationListener orientationListener;
   private final Sensor orientationSensor;
   private final SceneRenderer scene;
   private final SensorManager sensorManager;
   private Surface surface;
   private SurfaceTexture surfaceTexture;
   private final TouchTracker touchTracker;
   private boolean useSensorRotation;
   private final CopyOnWriteArrayList<VideoSurfaceListener> videoSurfaceListeners = new CopyOnWriteArrayList<>();

   public SphericalGLSurfaceView(Context var1) {
      this(var1, null);
   }

   public SphericalGLSurfaceView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mainHandler = new Handler(Looper.getMainLooper());
      SensorManager var4 = Assertions.checkNotNull((SensorManager)var1.getSystemService("sensor"));
      this.sensorManager = var4;
      Sensor var5;
      if (Util.SDK_INT >= 18) {
         var5 = var4.getDefaultSensor(15);
      } else {
         var5 = null;
      }

      Sensor var3 = var5;
      if (var5 == null) {
         var3 = var4.getDefaultSensor(11);
      }

      this.orientationSensor = var3;
      SceneRenderer var6 = new SceneRenderer();
      this.scene = var6;
      SphericalGLSurfaceView.Renderer var7 = new SphericalGLSurfaceView.Renderer(this, var6);
      TouchTracker var8 = new TouchTracker(var1, var7, 25.0F);
      this.touchTracker = var8;
      this.orientationListener = new OrientationListener(
         ((WindowManager)Assertions.checkNotNull((WindowManager)var1.getSystemService("window"))).getDefaultDisplay(), var8, var7
      );
      this.useSensorRotation = true;
      this.setEGLContextClientVersion(2);
      this.setRenderer(var7);
      this.setOnTouchListener(var8);
   }

   private void onSurfaceTextureAvailable(SurfaceTexture var1) {
      this.mainHandler.post(new SphericalGLSurfaceView$$ExternalSyntheticLambda1(this, var1));
   }

   private static void releaseSurface(SurfaceTexture var0, Surface var1) {
      if (var0 != null) {
         var0.release();
      }

      if (var1 != null) {
         var1.release();
      }
   }

   private void updateOrientationListenerRegistration() {
      boolean var1;
      if (this.useSensorRotation && this.isStarted) {
         var1 = true;
      } else {
         var1 = false;
      }

      Sensor var2 = this.orientationSensor;
      if (var2 != null && var1 != this.isOrientationListenerRegistered) {
         if (var1) {
            this.sensorManager.registerListener(this.orientationListener, var2, 0);
         } else {
            this.sensorManager.unregisterListener(this.orientationListener);
         }

         this.isOrientationListenerRegistered = var1;
      }
   }

   public void addVideoSurfaceListener(VideoSurfaceListener var1) {
      this.videoSurfaceListeners.add(var1);
   }

   public CameraMotionListener getCameraMotionListener() {
      return this.scene;
   }

   public VideoFrameMetadataListener getVideoFrameMetadataListener() {
      return this.scene;
   }

   public Surface getVideoSurface() {
      return this.surface;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.mainHandler.post(new SphericalGLSurfaceView$$ExternalSyntheticLambda0(this));
   }

   public void onPause() {
      this.isStarted = false;
      this.updateOrientationListenerRegistration();
      super.onPause();
   }

   public void onResume() {
      super.onResume();
      this.isStarted = true;
      this.updateOrientationListenerRegistration();
   }

   public void removeVideoSurfaceListener(VideoSurfaceListener var1) {
      this.videoSurfaceListeners.remove(var1);
   }

   public void setDefaultStereoMode(int var1) {
      this.scene.setDefaultStereoMode(var1);
   }

   public void setUseSensorRotation(boolean var1) {
      this.useSensorRotation = var1;
      this.updateOrientationListenerRegistration();
   }

   final class Renderer implements android.opengl.GLSurfaceView.Renderer, TouchTracker.Listener, OrientationListener.Listener {
      private final float[] deviceOrientationMatrix;
      private float deviceRoll;
      private final float[] projectionMatrix;
      private final SceneRenderer scene;
      private final float[] tempMatrix;
      final SphericalGLSurfaceView this$0;
      private float touchPitch;
      private final float[] touchPitchMatrix;
      private final float[] touchYawMatrix;
      private final float[] viewMatrix;
      private final float[] viewProjectionMatrix;

      public Renderer(SphericalGLSurfaceView var1, SceneRenderer var2) {
         this.this$0 = var1;
         this.projectionMatrix = new float[16];
         this.viewProjectionMatrix = new float[16];
         float[] var5 = new float[16];
         this.deviceOrientationMatrix = var5;
         float[] var3 = new float[16];
         this.touchPitchMatrix = var3;
         float[] var4 = new float[16];
         this.touchYawMatrix = var4;
         this.viewMatrix = new float[16];
         this.tempMatrix = new float[16];
         this.scene = var2;
         Matrix.setIdentityM(var5, 0);
         Matrix.setIdentityM(var3, 0);
         Matrix.setIdentityM(var4, 0);
         this.deviceRoll = (float) Math.PI;
      }

      private float calculateFieldOfViewInYDirection(float var1) {
         boolean var2;
         if (var1 > 1.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2 ? (float)(Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0)) / (double)var1)) * 2.0) : 90.0F;
      }

      private void updatePitchMatrix() {
         Matrix.setRotateM(this.touchPitchMatrix, 0, -this.touchPitch, (float)Math.cos((double)this.deviceRoll), (float)Math.sin((double)this.deviceRoll), 0.0F);
      }

      public void onDrawFrame(GL10 param1) {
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
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: monitorenter
         // 02: aload 0
         // 03: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.tempMatrix [F
         // 06: bipush 0
         // 07: aload 0
         // 08: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.deviceOrientationMatrix [F
         // 0b: bipush 0
         // 0c: aload 0
         // 0d: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.touchYawMatrix [F
         // 10: bipush 0
         // 11: invokestatic android/opengl/Matrix.multiplyMM ([FI[FI[FI)V
         // 14: aload 0
         // 15: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.viewMatrix [F
         // 18: bipush 0
         // 19: aload 0
         // 1a: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.touchPitchMatrix [F
         // 1d: bipush 0
         // 1e: aload 0
         // 1f: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.tempMatrix [F
         // 22: bipush 0
         // 23: invokestatic android/opengl/Matrix.multiplyMM ([FI[FI[FI)V
         // 26: aload 0
         // 27: monitorexit
         // 28: aload 0
         // 29: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.viewProjectionMatrix [F
         // 2c: bipush 0
         // 2d: aload 0
         // 2e: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.projectionMatrix [F
         // 31: bipush 0
         // 32: aload 0
         // 33: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.viewMatrix [F
         // 36: bipush 0
         // 37: invokestatic android/opengl/Matrix.multiplyMM ([FI[FI[FI)V
         // 3a: aload 0
         // 3b: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.scene Lcom/google/android/exoplayer2/video/spherical/SceneRenderer;
         // 3e: aload 0
         // 3f: getfield com/google/android/exoplayer2/video/spherical/SphericalGLSurfaceView$Renderer.viewProjectionMatrix [F
         // 42: bipush 0
         // 43: invokevirtual com/google/android/exoplayer2/video/spherical/SceneRenderer.drawFrame ([FZ)V
         // 46: return
         // 47: astore 1
         // 48: aload 0
         // 49: monitorexit
         // 4a: aload 1
         // 4b: athrow
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void onOrientationChange(float[] var1, float var2) {
         synchronized (this){} // $VF: monitorenter 

         try {
            float[] var3 = this.deviceOrientationMatrix;
            System.arraycopy(var1, 0, var3, 0, var3.length);
            this.deviceRoll = -var2;
            this.updatePitchMatrix();
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void onScrollChange(PointF var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.touchPitch = var1.y;
            this.updatePitchMatrix();
            Matrix.setRotateM(this.touchYawMatrix, 0, -var1.x, 0.0F, 1.0F, 0.0F);
         } finally {
            // $VF: monitorexit
         }
      }

      @Override
      public boolean onSingleTapUp(MotionEvent var1) {
         return this.this$0.performClick();
      }

      public void onSurfaceChanged(GL10 var1, int var2, int var3) {
         GLES20.glViewport(0, 0, var2, var3);
         float var4 = (float)var2 / (float)var3;
         float var5 = this.calculateFieldOfViewInYDirection(var4);
         Matrix.perspectiveM(this.projectionMatrix, 0, var5, var4, 0.1F, 100.0F);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void onSurfaceCreated(GL10 var1, EGLConfig var2) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.this$0.onSurfaceTextureAvailable(this.scene.init());
         } finally {
            // $VF: monitorexit
         }
      }
   }
}
