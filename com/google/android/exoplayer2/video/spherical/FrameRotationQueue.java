package com.google.android.exoplayer2.video.spherical;

import android.opengl.Matrix;
import com.google.android.exoplayer2.util.TimedValueQueue;

final class FrameRotationQueue {
   private final float[] recenterMatrix = new float[16];
   private boolean recenterMatrixComputed;
   private final float[] rotationMatrix = new float[16];
   private final TimedValueQueue<float[]> rotations = new TimedValueQueue<>();

   public FrameRotationQueue() {
   }

   public static void computeRecenterMatrix(float[] var0, float[] var1) {
      Matrix.setIdentityM(var0, 0);
      float var2 = (float)Math.sqrt((double)(var1[10] * var1[10] + var1[8] * var1[8]));
      var0[0] = var1[10] / var2;
      var0[2] = var1[8] / var2;
      var0[8] = -var1[8] / var2;
      var0[10] = var1[10] / var2;
   }

   private static void getRotationMatrixFromAngleAxis(float[] var0, float[] var1) {
      float var3 = var1[0];
      float var2 = -var1[1];
      float var4 = -var1[2];
      float var5 = Matrix.length(var3, var2, var4);
      if (var5 != 0.0F) {
         Matrix.setRotateM(var0, 0, (float)Math.toDegrees((double)var5), var3 / var5, var2 / var5, var4 / var5);
      } else {
         Matrix.setIdentityM(var0, 0);
      }
   }

   public boolean pollRotationMatrix(float[] var1, long var2) {
      float[] var4 = this.rotations.pollFloor(var2);
      if (var4 == null) {
         return false;
      } else {
         getRotationMatrixFromAngleAxis(this.rotationMatrix, var4);
         if (!this.recenterMatrixComputed) {
            computeRecenterMatrix(this.recenterMatrix, this.rotationMatrix);
            this.recenterMatrixComputed = true;
         }

         Matrix.multiplyMM(var1, 0, this.recenterMatrix, 0, this.rotationMatrix, 0);
         return true;
      }
   }

   public void reset() {
      this.rotations.clear();
      this.recenterMatrixComputed = false;
   }

   public void setRotation(long var1, float[] var3) {
      this.rotations.add(var1, var3);
   }
}
