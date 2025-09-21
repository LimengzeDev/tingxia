package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.styleable.ShapeFrameLayoutStyleable;

public class ShapeFrameLayout extends FrameLayout {
   private static final ShapeFrameLayoutStyleable STYLEABLE = new ShapeFrameLayoutStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;

   public ShapeFrameLayout(Context var1) {
      this(var1, null);
   }

   public ShapeFrameLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShapeFrameLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.ShapeFrameLayout);
      ShapeDrawableBuilder var5 = new ShapeDrawableBuilder(this, var4, STYLEABLE);
      this.mShapeDrawableBuilder = var5;
      var4.recycle();
      var5.intoBackground();
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }
}
