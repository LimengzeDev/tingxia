package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

final class OrientationListener implements SensorEventListener {
   private final float[] angles;
   private final float[] deviceOrientationMatrix4x4 = new float[16];
   private final Display display;
   private final OrientationListener.Listener[] listeners;
   private final float[] recenterMatrix4x4;
   private boolean recenterMatrixComputed;
   private final float[] tempMatrix4x4 = new float[16];

   public OrientationListener(Display var1, OrientationListener.Listener... var2) {
      this.recenterMatrix4x4 = new float[16];
      this.angles = new float[3];
      this.display = var1;
      this.listeners = var2;
   }

   private float extractRoll(float[] var1) {
      SensorManager.remapCoordinateSystem(var1, 1, 131, this.tempMatrix4x4);
      SensorManager.getOrientation(this.tempMatrix4x4, this.angles);
      return this.angles[2];
   }

   private void notifyListeners(float[] var1, float var2) {
      OrientationListener.Listener[] var5 = this.listeners;
      int var4 = var5.length;

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3].onOrientationChange(var1, var2);
      }
   }

   private void recenter(float[] var1) {
      if (!this.recenterMatrixComputed) {
         FrameRotationQueue.computeRecenterMatrix(this.recenterMatrix4x4, var1);
         this.recenterMatrixComputed = true;
      }

      float[] var2 = this.tempMatrix4x4;
      System.arraycopy(var1, 0, var2, 0, var2.length);
      Matrix.multiplyMM(var1, 0, this.tempMatrix4x4, 0, this.recenterMatrix4x4, 0);
   }

   private void rotateAroundZ(float[] var1, int var2) {
      if (var2 != 0) {
         short var3 = 130;
         short var4 = 129;
         short var6;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  throw new IllegalStateException();
               }

               byte var8 = 1;
               var6 = var3;
               var3 = var8;
            } else {
               var6 = 129;
               var3 = 130;
            }
         } else {
            var6 = 2;
            var3 = var4;
         }

         float[] var5 = this.tempMatrix4x4;
         System.arraycopy(var1, 0, var5, 0, var5.length);
         SensorManager.remapCoordinateSystem(this.tempMatrix4x4, var6, var3, var1);
      }
   }

   private static void rotateYtoSky(float[] var0) {
      Matrix.rotateM(var0, 0, 90.0F, 1.0F, 0.0F, 0.0F);
   }

   public void onAccuracyChanged(Sensor var1, int var2) {
   }

   public void onSensorChanged(SensorEvent var1) {
      SensorManager.getRotationMatrixFromVector(this.deviceOrientationMatrix4x4, var1.values);
      this.rotateAroundZ(this.deviceOrientationMatrix4x4, this.display.getRotation());
      float var2 = this.extractRoll(this.deviceOrientationMatrix4x4);
      rotateYtoSky(this.deviceOrientationMatrix4x4);
      this.recenter(this.deviceOrientationMatrix4x4);
      this.notifyListeners(this.deviceOrientationMatrix4x4, var2);
   }

   public interface Listener {
      void onOrientationChange(float[] var1, float var2);
   }
}
