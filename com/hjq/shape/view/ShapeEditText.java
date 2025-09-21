package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatEditText;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.builder.TextColorBuilder;
import com.hjq.shape.styleable.ShapeEditTextStyleable;

public class ShapeEditText extends AppCompatEditText {
   private static final ShapeEditTextStyleable STYLEABLE = new ShapeEditTextStyleable();
   private final ShapeDrawableBuilder mShapeDrawableBuilder;
   private final TextColorBuilder mTextColorBuilder;

   public ShapeEditText(Context var1) {
      this(var1, null);
   }

   public ShapeEditText(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.editTextStyle);
   }

   public ShapeEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.ShapeEditText);
      ShapeEditTextStyleable var4 = STYLEABLE;
      ShapeDrawableBuilder var5 = new ShapeDrawableBuilder(this, var6, var4);
      this.mShapeDrawableBuilder = var5;
      TextColorBuilder var7 = new TextColorBuilder(this, var6, var4);
      this.mTextColorBuilder = var7;
      var6.recycle();
      var5.intoBackground();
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
