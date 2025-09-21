package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.styleable.ShapeRelativeLayoutStyleable;

public class ShapeRelativeLayout extends RelativeLayout {
   private static final ShapeRelativeLayoutStyleable STYLEABLE = new ShapeRelativeLayoutStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;

   public ShapeRelativeLayout(Context var1) {
      this(var1, null);
   }

   public ShapeRelativeLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShapeRelativeLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.ShapeRelativeLayout);
      ShapeDrawableBuilder var5 = new ShapeDrawableBuilder(this, var4, STYLEABLE);
      this.mShapeDrawableBuilder = var5;
      var4.recycle();
      var5.intoBackground();
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }
}
