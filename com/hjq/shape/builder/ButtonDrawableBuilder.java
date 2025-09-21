package com.hjq.shape.builder;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.CompoundButton;
import androidx.core.widget.CompoundButtonCompat;
import com.hjq.shape.styleable.ICompoundButtonStyleable;

public final class ButtonDrawableBuilder {
   private Drawable mButtonDrawable;
   private final CompoundButton mCompoundButton;
   private Drawable mDrawableCheckedDrawable;
   private Drawable mDrawableDisabledDrawable;
   private Drawable mDrawableFocusedDrawable;
   private Drawable mDrawablePressedDrawable;
   private Drawable mDrawableSelectedDrawable;

   public ButtonDrawableBuilder(CompoundButton var1, TypedArray var2, ICompoundButtonStyleable var3) {
      this.mCompoundButton = var1;
      if (var2.hasValue(var3.getButtonDrawableStyleable())) {
         this.mButtonDrawable = var2.getDrawable(var3.getButtonDrawableStyleable());
      } else {
         this.mButtonDrawable = CompoundButtonCompat.getButtonDrawable(var1);
      }

      if (var2.hasValue(var3.getButtonPressedDrawableStyleable())) {
         this.mDrawablePressedDrawable = var2.getDrawable(var3.getButtonPressedDrawableStyleable());
      }

      if (var2.hasValue(var3.getButtonCheckedDrawableStyleable())) {
         this.mDrawableCheckedDrawable = var2.getDrawable(var3.getButtonCheckedDrawableStyleable());
      }

      if (var2.hasValue(var3.getButtonDisabledDrawableStyleable())) {
         this.mDrawableDisabledDrawable = var2.getDrawable(var3.getButtonDisabledDrawableStyleable());
      }

      if (var2.hasValue(var3.getButtonFocusedDrawableStyleable())) {
         this.mDrawableFocusedDrawable = var2.getDrawable(var3.getButtonFocusedDrawableStyleable());
      }

      if (var2.hasValue(var3.getButtonSelectedDrawableStyleable())) {
         this.mDrawableSelectedDrawable = var2.getDrawable(var3.getButtonSelectedDrawableStyleable());
      }
   }

   public Drawable getButtonDrawable() {
      return this.mButtonDrawable;
   }

   public Drawable getDrawableCheckedDrawable() {
      return this.mDrawableCheckedDrawable;
   }

   public Drawable getDrawableDisabledDrawable() {
      return this.mDrawableDisabledDrawable;
   }

   public Drawable getDrawableFocusedDrawable() {
      return this.mDrawableFocusedDrawable;
   }

   public Drawable getDrawablePressedDrawable() {
      return this.mDrawablePressedDrawable;
   }

   public Drawable getDrawableSelectedDrawable() {
      return this.mDrawableSelectedDrawable;
   }

   public void intoButtonDrawable() {
      Drawable var1 = this.mButtonDrawable;
      if (var1 != null) {
         if (this.mDrawablePressedDrawable == null
            && this.mDrawableCheckedDrawable == null
            && this.mDrawableDisabledDrawable == null
            && this.mDrawableFocusedDrawable == null
            && this.mDrawableSelectedDrawable == null) {
            this.mCompoundButton.setButtonDrawable(var1);
         } else {
            StateListDrawable var3 = new StateListDrawable();
            Drawable var2 = this.mDrawablePressedDrawable;
            if (var2 != null) {
               var3.addState(new int[]{16842919}, var2);
            }

            var2 = this.mDrawableCheckedDrawable;
            if (var2 != null) {
               var3.addState(new int[]{16842912}, var2);
            }

            var2 = this.mDrawableDisabledDrawable;
            if (var2 != null) {
               var3.addState(new int[]{-16842910}, var2);
            }

            var2 = this.mDrawableFocusedDrawable;
            if (var2 != null) {
               var3.addState(new int[]{16842908}, var2);
            }

            var2 = this.mDrawableSelectedDrawable;
            if (var2 != null) {
               var3.addState(new int[]{16842913}, var2);
            }

            var2 = this.mButtonDrawable;
            var3.addState(new int[0], var2);
            this.mCompoundButton.setButtonDrawable(var3);
         }
      }
   }

   public ButtonDrawableBuilder setButtonDrawable(Drawable var1) {
      Drawable var2 = this.mDrawablePressedDrawable;
      Drawable var3 = this.mButtonDrawable;
      if (var2 == var3) {
         this.mDrawablePressedDrawable = var1;
      }

      if (this.mDrawableCheckedDrawable == var3) {
         this.mDrawableCheckedDrawable = var1;
      }

      if (this.mDrawableDisabledDrawable == var3) {
         this.mDrawableDisabledDrawable = var1;
      }

      if (this.mDrawableFocusedDrawable == var3) {
         this.mDrawableFocusedDrawable = var1;
      }

      if (this.mDrawableSelectedDrawable == var3) {
         this.mDrawableSelectedDrawable = var1;
      }

      this.mButtonDrawable = var1;
      return this;
   }

   public ButtonDrawableBuilder setDrawableCheckedDrawable(Drawable var1) {
      this.mDrawableCheckedDrawable = var1;
      return this;
   }

   public ButtonDrawableBuilder setDrawableDisabledDrawable(Drawable var1) {
      this.mDrawableDisabledDrawable = var1;
      return this;
   }

   public ButtonDrawableBuilder setDrawableFocusedDrawable(Drawable var1) {
      this.mDrawableFocusedDrawable = var1;
      return this;
   }

   public ButtonDrawableBuilder setDrawablePressedDrawable(Drawable var1) {
      this.mDrawablePressedDrawable = var1;
      return this;
   }

   public ButtonDrawableBuilder setDrawableSelectedDrawable(Drawable var1) {
      this.mDrawableSelectedDrawable = var1;
      return this;
   }
}
