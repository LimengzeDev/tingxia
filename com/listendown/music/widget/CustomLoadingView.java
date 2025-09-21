package com.listendown.music.widget;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.nmmedit.protect.NativeUtil;
import java.util.List;

public class CustomLoadingView extends View {
   private static final int CIRCLE_COUNT = 3;
   private static final int CIRCLE_VAL = 15;
   private static final float CIRCLE_VALUE = 0.55191505F;
   private static final int[] COLORS = new int[]{-8467494, -1660628, -1007451, -10831212};
   private static final int DURATION_DEFAULT = 1250;
   private static final int PATH_CHANGE_VAL = 5;
   private static final int STATUS_LOADING = 1;
   private static final int STATUS_NORNAL = 0;
   private static final int STEP_FOUR = 3;
   private static final int STEP_ONE = 0;
   private static final int STEP_THREE = 2;
   private static final int STEP_TWO = 1;
   private static final int TRANSLATE_DEFALT = 250;
   private List<Animator> mAnimatorList;
   private float mCenterDistance;
   private int mCircleColor = Color.parseColor("#ffffff");
   private float mCircleRadius;
   private int mCurrentCount = 3;
   private int mCurrentStatus;
   private int mCurrentStep = 0;
   private float mDoubleDistance;
   private int mDuration = 1250;
   private int mHeight;
   private boolean mIsPath;
   private boolean mIsTranslate;
   private float mMaxDistance;
   private float mMinPathDistance;
   private Paint mPaint;
   private Path mPath;
   private float mPathDistance;
   private float mSmallRadius;
   private int mStartDistance;
   private int mTranslateDuration = 250;
   private float mTranslateValue;
   private int mWidth;

   static {
      NativeUtil.classes2Init0(159);
   }

   public CustomLoadingView(Context var1) {
      this(var1, null);
   }

   public CustomLoadingView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CustomLoadingView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private native void calculatePath(int var1);

   private native void cancelAnim();

   private native void circleFourAnim();

   private native void circleOneAnim();

   private native void circleThreeAnim();

   private native void circleTwoAnim();

   private native int dp2px(Context var1, float var2);

   private native void drawCircle(Canvas var1, int var2);

   private native void drawCirclePath(Canvas var1, float var2);

   private native void init();

   private native void initData();

   private native void initView();

   private native void translateAnim(int var1, float... var2);

   public native boolean isStart();

   protected native void onDraw(Canvas var1);

   protected native void onSizeChanged(int var1, int var2, int var3, int var4);

   public native void setCircleColor(int var1);

   public native void start();

   public native void stop();

   private class CirclePoint {
      final CustomLoadingView this$0;
      float x;
      float y;

      public CirclePoint(CustomLoadingView var1, float var2, float var3) {
         this.this$0 = var1;
         this.x = var2;
         this.y = var3;
      }
   }
}
