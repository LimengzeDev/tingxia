package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatTextView;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.builder.TextColorBuilder;
import com.hjq.shape.styleable.ShapeTextViewStyleable;

public class ShapeTextView extends AppCompatTextView {
   private static final ShapeTextViewStyleable STYLEABLE = new ShapeTextViewStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;
   private final TextColorBuilder mTextColorBuilder;

   public ShapeTextView(Context var1) {
      this(var1, null);
   }

   public ShapeTextView(Context var1, AttributeSet var2) {
      this(var1, var2, 16842884);
   }

   public ShapeTextView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.ShapeTextView);
      ShapeTextViewStyleable var4 = STYLEABLE;
      ShapeDrawableBuilder var6 = new ShapeDrawableBuilder(this, var5, var4);
      this.mShapeDrawableBuilder = var6;
      TextColorBuilder var7 = new TextColorBuilder(this, var5, var4);
      this.mTextColorBuilder = var7;
      var5.recycle();
      var6.intoBackground();
      if (!var7.isTextGradientColors() && !var7.isTextStrokeColor()) {
         var7.intoTextColor();
      } else {
         this.setText(this.getText());
      }
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }

   public TextColorBuilder getTextColorBuilder() {
      return this.mTextColorBuilder;
   }

   public void setText(CharSequence var1, BufferType var2) {
      TextColorBuilder var3 = this.mTextColorBuilder;
      if (var3 == null || !var3.isTextGradientColors() && !this.mTextColorBuilder.isTextStrokeColor()) {
         super.setText(var1, var2);
      } else {
         super.setText(this.mTextColorBuilder.buildTextSpannable(var1), var2);
      }
   }

   public void setTextColor(int var1) {
      super.setTextColor(var1);
      TextColorBuilder var2 = this.mTextColorBuilder;
      if (var2 != null) {
         var2.setTextColor(var1);
      }
   }
}
