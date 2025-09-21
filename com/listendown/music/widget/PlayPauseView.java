package com.listendown.music.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.nmmedit.protect.NativeUtil;

public class PlayPauseView extends View {
   private boolean hasProgress;
   private boolean isLoading;
   private boolean isPlaying;
   private int mAnimDuration;
   private int mBgColor = -1;
   private float mBorderWidth;
   private int mBtnColor = -16777216;
   private int mDirection = PlayPauseView.Direction.POSITIVE.value;
   private float mGapWidth;
   private int mHeight;
   private Path mLeftPath;
   private int mLoadingColor;
   private float mPadding;
   private Paint mPaint;
   private PlayPauseView.PlayPauseListener mPlayPauseListener;
   private float mProgress;
   private Paint mProgressPaint;
   private RectF mProgressRect;
   private int mRadius;
   private Rect mRect;
   private float mRectHeight;
   private int mRectLT;
   private float mRectWidth;
   private Path mRightPath;
   private Paint mRingPaint;
   private RectF mRingRect;
   private int mWidth;
   private float newAngle;
   private float startAngle;
   private float sweepAngle;

   static {
      NativeUtil.classes2Init0(685);
   }

   public PlayPauseView(Context var1) {
      super(var1);
      this.mAnimDuration = 200;
   }

   public PlayPauseView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mAnimDuration = 200;
      this.init(var1, var2);
   }

   public PlayPauseView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mAnimDuration = 200;
      this.init(var1, var2);
   }

   private native void init(Context var1, AttributeSet var2);

   private native void initValue();

   public native int getAnimDuration();

   public native int getBgColor();

   public native int getBtnColor();

   public native int getDirection();

   public native float getGapWidth();

   public native ValueAnimator getLoadingAnim();

   public native ValueAnimator getPlayPauseAnim();

   public native float getSpacePadding();

   public native boolean isPlaying();

   protected native void onDraw(Canvas var1);

   protected native void onMeasure(int var1, int var2);

   protected native void onSizeChanged(int var1, int var2, int var3, int var4);

   public native void pause();

   public native void play();

   public native void setAnimDuration(int var1);

   public native void setBgColor(int var1);

   public native void setBtnColor(int var1);

   public native void setDirection(PlayPauseView.Direction var1);

   public native void setGapWidth(int var1);

   public native void setLoading(boolean var1);

   public native void setPlayPauseListener(PlayPauseView.PlayPauseListener var1);

   public native void setPlaying(boolean var1);

   public native void setProgress(float var1);

   public native void setSpacePadding(float var1);

   public native void startLoading();

   public native void stopLoading();

   public static enum Direction {
      NEGATIVE(2),
      POSITIVE(1);

      private static final PlayPauseView.Direction[] $VALUES = $values();
      int value;

      static {
         NativeUtil.classes2Init0(160);
      }

      private Direction(int var3) {
         this.value = var3;
      }
   }

   public interface PlayPauseListener {
      void pause();

      void play();
   }
}
