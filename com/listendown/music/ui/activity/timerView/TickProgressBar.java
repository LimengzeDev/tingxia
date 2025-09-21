package com.listendown.music.ui.activity.timerView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.nmmedit.protect.NativeUtil;

public class TickProgressBar extends View {
   private int mColorArc;
   private int mColorCircle;
   private long mMaxProgress;
   private Paint mPaintArc;
   private Paint mPaintCircle;
   private long mProgress;
   private RectF mRectF;

   static {
      NativeUtil.classes2Init0(89);
   }

   public TickProgressBar(Context var1) {
      this(var1, null, 0);
   }

   public TickProgressBar(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public TickProgressBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1);
   }

   private native Paint getPaint();

   private native float getSweepAngle();

   private native void init(Context var1);

   private native void initPainters();

   private native void setRectF();

   protected native void onDraw(Canvas var1);

   public native void setMaxProgress(long var1);

   public native void setProgress(long var1);
}
