package com.listendown.music.ui.activity.timerView;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.nmmedit.protect.NativeUtil;

public class RippleWrapper extends RelativeLayout {
   private AnimatorSet mAnimatorSet;
   private boolean mIsRunning;
   private int mRippleAmount;
   private int mRippleColor;
   private int mRippleDelay;
   private int mRippleDuration;

   static {
      NativeUtil.classes2Init0(268);
   }

   public RippleWrapper(Context var1) {
      this(var1, null, 0);
   }

   public RippleWrapper(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public RippleWrapper(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1, var2);
   }

   public native void build();

   public native void init(Context var1, AttributeSet var2);

   public native void start();

   public native void stop();

   private class RippleView extends View {
      private int mColor;
      private Paint mPaint;
      final RippleWrapper this$0;

      static {
         NativeUtil.classes2Init0(19);
      }

      public RippleView(RippleWrapper var1, Context var2, int var3) {
         super(var2);
         this.this$0 = var1;
         this.mColor = var3;
         this.mPaint = this.getDrawPaint();
      }

      private native Paint getDrawPaint();

      protected native void onDraw(Canvas var1);
   }
}
