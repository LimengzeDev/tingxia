package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.hjq.shape.R;
import com.hjq.shape.builder.ButtonDrawableBuilder;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.builder.TextColorBuilder;
import com.hjq.shape.styleable.ShapeCheckBoxStyleable;

public class ShapeCheckBox extends AppCompatCheckBox {
   private static final ShapeCheckBoxStyleable STYLEABLE = new ShapeCheckBoxStyleable();
   private final ButtonDrawableBuilder mButtonDrawableBuilder;
   private final ShapeDrawableBuilder mShapeDrawableBuilder;
   private final TextColorBuilder mTextColorBuilder;

   public ShapeCheckBox(Context var1) {
      this(var1, null);
   }

   public ShapeCheckBox(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.checkboxStyle);
   }

   public ShapeCheckBox(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var7 = var1.obtainStyledAttributes(var2, R.styleable.ShapeCheckBox);
      ShapeCheckBoxStyleable var5 = STYLEABLE;
      ShapeDrawableBuilder var6 = new ShapeDrawableBuilder(this, var7, var5);
      this.mShapeDrawableBuilder = var6;
      TextColorBuilder var4 = new TextColorBuilder(this, var7, var5);
      this.mTextColorBuilder = var4;
      ButtonDrawableBuilder var8 = new ButtonDrawableBuilder(this, var7, var5);
      this.mButtonDrawableBuilder = var8;
      var7.recycle();
      var6.intoBackground();
      if (!var4.isTextGradientColors() && !var4.isTextStrokeColor()) {
         var4.intoTextColor();
      } else {
         this.setText(this.getText());
      }

      var8.intoButtonDrawable();
   }

   public ButtonDrawableBuilder getButtonDrawableBuilder() {
      return this.mButtonDrawableBuilder;
   }

   public ShapeDrawableBuilder getShapeDrawableBuilder() {
      return this.mShapeDrawableBuilder;
   }

   public TextColorBuilder getTextColorBuilder() {
      return this.mTextColorBuilder;
   }

   public void setButtonDrawable(Drawable var1) {
      super.setButtonDrawable(var1);
      ButtonDrawableBuilder var2 = this.mButtonDrawableBuilder;
      if (var2 != null) {
         var2.setButtonDrawable(var1);
      }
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
