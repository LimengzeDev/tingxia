package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RadioGroup;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.styleable.ShapeRadioGroupStyleable;

public class ShapeRadioGroup extends RadioGroup {
   private static final ShapeRadioGroupStyleable STYLEABLE = new ShapeRadioGroupStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;

   public ShapeRadioGroup(Context var1) {
      this(var1, null);
   }

   public ShapeRadioGroup(Context var1, AttributeSet var2) {
      super(var1, var2);
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.ShapeRadioGroup);
      ShapeDrawableBuilder var4 = new ShapeDrawableBuilder(this, var3, STYLEABLE);
      this.mShapeDrawableBuilder = var4;
      var3.recycle();
      var4.intoBackground();
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }
}
