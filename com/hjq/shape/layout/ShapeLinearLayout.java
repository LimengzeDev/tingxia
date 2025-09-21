package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.styleable.ShapeLinearLayoutStyleable;

public class ShapeLinearLayout extends LinearLayout {
   private static final ShapeLinearLayoutStyleable STYLEABLE = new ShapeLinearLayoutStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;

   public ShapeLinearLayout(Context var1) {
      this(var1, null);
   }

   public ShapeLinearLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShapeLinearLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.ShapeLinearLayout);
      ShapeDrawableBuilder var4 = new ShapeDrawableBuilder(this, var5, STYLEABLE);
      this.mShapeDrawableBuilder = var4;
      var5.recycle();
      var4.intoBackground();
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }
}
