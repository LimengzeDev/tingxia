package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

final class SceneRenderer implements VideoFrameMetadataListener, CameraMotionListener {
   private volatile int defaultStereoMode;
   private final AtomicBoolean frameAvailable = new AtomicBoolean();
   private final FrameRotationQueue frameRotationQueue;
   private byte[] lastProjectionData;
   private int lastStereoMode;
   private final TimedValueQueue<Projection> projectionQueue;
   private final ProjectionRenderer projectionRenderer;
   private final AtomicBoolean resetRotationAtNextFrame = new AtomicBoolean(true);
   private final float[] rotationMatrix;
   private final TimedValueQueue<Long> sampleTimestampQueue;
   private SurfaceTexture surfaceTexture;
   private final float[] tempMatrix;
   private int textureId;

   public SceneRenderer() {
      this.projectionRenderer = new ProjectionRenderer();
      this.frameRotationQueue = new FrameRotationQueue();
      this.sampleTimestampQueue = new TimedValueQueue<>();
      this.projectionQueue = new TimedValueQueue<>();
      this.rotationMatrix = new float[16];
      this.tempMatrix = new float[16];
      this.defaultStereoMode = 0;
      this.lastStereoMode = -1;
   }

   private void setProjection(byte[] var1, int var2, long var3) {
      byte[] var7 = this.lastProjectionData;
      int var6 = this.lastStereoMode;
      this.lastProjectionData = var1;
      int var5 = var2;
      if (var2 == -1) {
         var5 = this.defaultStereoMode;
      }

      this.lastStereoMode = var5;
      if (var6 != var5 || !Arrays.equals(var7, this.lastProjectionData)) {
         Projection var8 = null;
         var7 = this.lastProjectionData;
         if (var7 != null) {
            var8 = ProjectionDecoder.decode(var7, this.lastStereoMode);
         }

         if (var8 == null || !ProjectionRenderer.isSupported(var8)) {
            var8 = Projection.createEquirectangular(this.lastStereoMode);
         }

         this.projectionQueue.add(var3, var8);
      }
   }

   public void drawFrame(float[] var1, boolean var2) {
      GLES20.glClear(16384);
      GlUtil.checkGlError();
      if (this.frameAvailable.compareAndSet(true, false)) {
         Assertions.checkNotNull(this.surfaceTexture).updateTexImage();
         GlUtil.checkGlError();
         if (this.resetRotationAtNextFrame.compareAndSet(true, false)) {
            Matrix.setIdentityM(this.rotationMatrix, 0);
         }

         long var3 = this.surfaceTexture.getTimestamp();
         Long var5 = this.sampleTimestampQueue.poll(var3);
         if (var5 != null) {
            this.frameRotationQueue.pollRotationMatrix(this.rotationMatrix, var5);
         }

         Projection var6 = this.projectionQueue.pollFloor(var3);
         if (var6 != null) {
            this.projectionRenderer.setProjection(var6);
         }
      }

      Matrix.multiplyMM(this.tempMatrix, 0, var1, 0, this.rotationMatrix, 0);
      this.projectionRenderer.draw(this.textureId, this.tempMatrix, var2);
   }

   public SurfaceTexture init() {
      GLES20.glClearColor(0.5F, 0.5F, 0.5F, 1.0F);
      GlUtil.checkGlError();
      this.projectionRenderer.init();
      GlUtil.checkGlError();
      this.textureId = GlUtil.createExternalTexture();
      SurfaceTexture var1 = new SurfaceTexture(this.textureId);
      this.surfaceTexture = var1;
      var1.setOnFrameAvailableListener(new SceneRenderer$$ExternalSyntheticLambda0(this));
      return this.surfaceTexture;
   }

   public void onCameraMotion(long var1, float[] var3) {
      this.frameRotationQueue.setRotation(var1, var3);
   }

   public void onCameraMotionReset() {
      this.sampleTimestampQueue.clear();
      this.frameRotationQueue.reset();
      this.resetRotationAtNextFrame.set(true);
   }

   public void onVideoFrameAboutToBeRendered(long var1, long var3, Format var5, MediaFormat var6) {
      this.sampleTimestampQueue.add(var3, var1);
      this.setProjection(var5.projectionData, var5.stereoMode, var3);
   }

   public void setDefaultStereoMode(int var1) {
      this.defaultStereoMode = var1;
   }

   public void shutdown() {
      this.projectionRenderer.shutdown();
   }
}
