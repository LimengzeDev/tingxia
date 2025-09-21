package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.View.OnTouchListener;

final class TouchTracker extends SimpleOnGestureListener implements OnTouchListener, OrientationListener.Listener {
   static final float MAX_PITCH_DEGREES = 45.0F;
   private final PointF accumulatedTouchOffsetDegrees;
   private final GestureDetector gestureDetector;
   private final TouchTracker.Listener listener;
   private final PointF previousTouchPointPx = new PointF();
   private final float pxPerDegrees;
   private volatile float roll;

   public TouchTracker(Context var1, TouchTracker.Listener var2, float var3) {
      this.accumulatedTouchOffsetDegrees = new PointF();
      this.listener = var2;
      this.pxPerDegrees = var3;
      this.gestureDetector = new GestureDetector(var1, this);
      this.roll = (float) Math.PI;
   }

   public boolean onDown(MotionEvent var1) {
      this.previousTouchPointPx.set(var1.getX(), var1.getY());
      return true;
   }

   @Override
   public void onOrientationChange(float[] var1, float var2) {
      this.roll = -var2;
   }

   public boolean onScroll(MotionEvent var1, MotionEvent var2, float var3, float var4) {
      var3 = (var2.getX() - this.previousTouchPointPx.x) / this.pxPerDegrees;
      float var8 = (var2.getY() - this.previousTouchPointPx.y) / this.pxPerDegrees;
      this.previousTouchPointPx.set(var2.getX(), var2.getY());
      double var5 = (double)this.roll;
      var4 = (float)Math.cos(var5);
      float var7 = (float)Math.sin(var5);
      PointF var9 = this.accumulatedTouchOffsetDegrees;
      var9.x -= var4 * var3 - var7 * var8;
      PointF var10 = this.accumulatedTouchOffsetDegrees;
      var10.y += var7 * var3 + var4 * var8;
      PointF var11 = this.accumulatedTouchOffsetDegrees;
      var11.y = Math.max(-45.0F, Math.min(45.0F, var11.y));
      this.listener.onScrollChange(this.accumulatedTouchOffsetDegrees);
      return true;
   }

   public boolean onSingleTapUp(MotionEvent var1) {
      return this.listener.onSingleTapUp(var1);
   }

   public boolean onTouch(View var1, MotionEvent var2) {
      return this.gestureDetector.onTouchEvent(var2);
   }

   public interface Listener {
      void onScrollChange(PointF var1);

      boolean onSingleTapUp(MotionEvent var1);
   }
}
