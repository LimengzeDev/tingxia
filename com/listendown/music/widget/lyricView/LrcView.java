package com.listendown.music.widget.lyricView;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Paint.FontMetrics;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.widget.Scroller;
import com.nmmedit.protect.NativeUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class LrcView extends View {
   private static final long ADJUST_DURATION = 100L;
   private static final String TAG = "LrcView";
   private static final long TIMELINE_KEEP_TIME = 4000L;
   private Runnable hideTimelineRunnable;
   private boolean isFling;
   private boolean isShowTimeline;
   private boolean isTouching;
   private long mAnimationDuration;
   private ValueAnimator mAnimator;
   private Drawable mBtnBgDrawable;
   private RectF mBtnBgRectF;
   private int mBtnDrawableWidth;
   private int mCurrentLine;
   private int mCurrentTextColor;
   private float mCurrentTextSize;
   private String mDefaultLabel;
   private float mDividerHeight;
   private int mDrawableWidth;
   private Object mFlag;
   private GestureDetector mGestureDetector;
   private List<LrcEntry> mLrcEntryList = new ArrayList<>();
   private float mLrcPadding;
   private TextPaint mLrcPaint = new TextPaint();
   private int mNormalTextColor;
   private float mNormalTextSize;
   private float mOffset;
   private LrcView.OnPlayClickListener mOnPlayClickListener;
   private LrcView.OnTapListener mOnTapListener;
   private Drawable mPlayDrawable;
   private Scroller mScroller;
   private SimpleOnGestureListener mSimpleOnGestureListener;
   private int mTextGravity;
   private FontMetrics mTimeFontMetrics;
   private TextPaint mTimePaint = new TextPaint();
   private int mTimeTextColor;
   private int mTimeTextWidth;
   private int mTimelineColor;
   private int mTimelineTextColor;
   private int playBtnAndTimeTextSpace;

   static {
      NativeUtil.classes2Init0(1019);
   }

   public LrcView(Context var1) {
      this(var1, null);
   }

   public LrcView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public LrcView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mSimpleOnGestureListener = new SimpleOnGestureListener(this) {
         private boolean isTouchForStopFling;
         final LrcView this$0;

         static {
            NativeUtil.classes2Init0(484);
         }

         {
            this.this$0 = var1;
            this.isTouchForStopFling = false;
         }

         public native boolean onDown(MotionEvent var1);

         public native boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4);

         public native boolean onScroll(MotionEvent var1, MotionEvent var2, float var3, float var4);

         public native boolean onSingleTapConfirmed(MotionEvent var1);
      };
      this.hideTimelineRunnable = new Runnable(this) {
         final LrcView this$0;

         static {
            NativeUtil.classes2Init0(485);
         }

         {
            this.this$0 = var1;
         }

         @Override
         public native void run();
      };
      this.init(var2);
   }

   private native void adjustCenter();

   private native void drawText(Canvas var1, StaticLayout var2, float var3);

   private native void endAnimation();

   private native int findShowLine(long var1);

   private native int getCenterLine();

   private native Object getFlag();

   private native float getLrcWidth();

   private native float getOffset(int var1);

   private native void init(AttributeSet var1);

   private native void initBtnBgDrawable();

   private native void initEntryList();

   private native void initPlayDrawable();

   private native void onLrcLoaded(List<LrcEntry> var1);

   private native void reset();

   private native void runOnUi(Runnable var1);

   private native void setFlag(Object var1);

   private native void smoothScrollTo(int var1);

   private native void smoothScrollTo(int var1, long var2);

   public native void computeScroll();

   public native float dp2px(float var1);

   public native String getCenterLrc();

   public native boolean hasLrc();

   public native void loadLrc(File var1);

   public native void loadLrc(File var1, File var2);

   public native void loadLrc(String var1);

   public native void loadLrc(String var1, String var2);

   public native void loadLrcByUrl(String var1);

   public native void loadLrcByUrl(String var1, String var2);

   protected native void onDetachedFromWindow();

   @Deprecated
   public native void onDrag(long var1);

   protected native void onDraw(Canvas var1);

   protected native void onLayout(boolean var1, int var2, int var3, int var4, int var5);

   public native boolean onTouchEvent(MotionEvent var1);

   public native void setCurrentColor(int var1);

   public native void setCurrentTextSize(float var1);

   public native void setDraggable(boolean var1, LrcView.OnPlayClickListener var2);

   public native void setLabel(String var1);

   public native void setLrcGravity(int var1);

   public native void setNormalColor(int var1);

   public native void setNormalTextSize(float var1);

   @Deprecated
   public native void setOnPlayClickListener(LrcView.OnPlayClickListener var1);

   public native void setOnTapListener(LrcView.OnTapListener var1);

   public native void setTimeTextColor(int var1);

   public native void setTimelineColor(int var1);

   public native void setTimelineTextColor(int var1);

   public native void updateTime(long var1);

   public interface OnPlayClickListener {
      boolean onPlayClick(LrcView var1, long var2);
   }

   public interface OnTapListener {
      void onTap(LrcView var1, float var2, float var3);
   }
}
