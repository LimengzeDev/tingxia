package com.luck.picture.lib.magical;

import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.LinearLayout.LayoutParams;

public class MagicalViewWrapper {
   private final MarginLayoutParams params;
   private final View viewWrapper;

   public MagicalViewWrapper(View var1) {
      this.viewWrapper = var1;
      MarginLayoutParams var2 = (MarginLayoutParams)var1.getLayoutParams();
      this.params = var2;
      if (var2 instanceof LayoutParams) {
         ((LayoutParams)var2).gravity = 8388611;
      }
   }

   public int getHeight() {
      return this.params.height;
   }

   public int getMarginBottom() {
      return this.params.bottomMargin;
   }

   public int getMarginLeft() {
      return this.params.leftMargin;
   }

   public int getMarginRight() {
      return this.params.rightMargin;
   }

   public int getMarginTop() {
      return this.params.topMargin;
   }

   public int getWidth() {
      return this.params.width;
   }

   public void setHeight(float var1) {
      this.params.height = Math.round(var1);
      this.viewWrapper.setLayoutParams(this.params);
   }

   public void setMarginBottom(int var1) {
      this.params.bottomMargin = var1;
      this.viewWrapper.setLayoutParams(this.params);
   }

   public void setMarginLeft(int var1) {
      this.params.leftMargin = var1;
      this.viewWrapper.setLayoutParams(this.params);
   }

   public void setMarginRight(int var1) {
      this.params.rightMargin = var1;
      this.viewWrapper.setLayoutParams(this.params);
   }

   public void setMarginTop(int var1) {
      this.params.topMargin = var1;
      this.viewWrapper.setLayoutParams(this.params);
   }

   public void setWidth(float var1) {
      this.params.width = Math.round(var1);
      this.viewWrapper.setLayoutParams(this.params);
   }
}
