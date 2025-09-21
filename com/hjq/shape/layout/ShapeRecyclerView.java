package com.hjq.shape.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.styleable.ShapeRecyclerViewStyleable;

public class ShapeRecyclerView extends RecyclerView {
   private static final ShapeRecyclerViewStyleable STYLEABLE = new ShapeRecyclerViewStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;

   public ShapeRecyclerView(Context var1) {
      this(var1, null);
   }

   public ShapeRecyclerView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShapeRecyclerView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.ShapeRecyclerView);
      ShapeDrawableBuilder var4 = new ShapeDrawableBuilder(this, var5, STYLEABLE);
      this.mShapeDrawableBuilder = var4;
      var5.recycle();
      var4.intoBackground();
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }
}
