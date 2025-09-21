package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.styleable.ShapeImageViewStyleable;

public class ShapeImageView extends AppCompatImageView {
   private static final ShapeImageViewStyleable STYLEABLE = new ShapeImageViewStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;

   public ShapeImageView(Context var1) {
      this(var1, null);
   }

   public ShapeImageView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShapeImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.ShapeImageView);
      ShapeDrawableBuilder var5 = new ShapeDrawableBuilder(this, var4, STYLEABLE);
      this.mShapeDrawableBuilder = var5;
      var4.recycle();
      var5.intoBackground();
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }
}
