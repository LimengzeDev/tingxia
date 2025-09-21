package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;

public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements CircularRevealWidget {
   private final CircularRevealHelper helper = new CircularRevealHelper(this);

   public CircularRevealCoordinatorLayout(Context var1) {
      this(var1, null);
   }

   public CircularRevealCoordinatorLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   @Override
   public void actualDraw(Canvas var1) {
      super.draw(var1);
   }

   @Override
   public boolean actualIsOpaque() {
      return super.isOpaque();
   }

   @Override
   public void buildCircularRevealCache() {
      this.helper.buildCircularRevealCache();
   }

   @Override
   public void destroyCircularRevealCache() {
      this.helper.destroyCircularRevealCache();
   }

   @Override
   public void draw(Canvas var1) {
      CircularRevealHelper var2 = this.helper;
      if (var2 != null) {
         var2.draw(var1);
      } else {
         super.draw(var1);
      }
   }

   @Override
   public Drawable getCircularRevealOverlayDrawable() {
      return this.helper.getCircularRevealOverlayDrawable();
   }

   @Override
   public int getCircularRevealScrimColor() {
      return this.helper.getCircularRevealScrimColor();
   }

   @Override
   public CircularRevealWidget.RevealInfo getRevealInfo() {
      return this.helper.getRevealInfo();
   }

   @Override
   public boolean isOpaque() {
      CircularRevealHelper var1 = this.helper;
      return var1 != null ? var1.isOpaque() : super.isOpaque();
   }

   @Override
   public void setCircularRevealOverlayDrawable(Drawable var1) {
      this.helper.setCircularRevealOverlayDrawable(var1);
   }

   @Override
   public void setCircularRevealScrimColor(int var1) {
      this.helper.setCircularRevealScrimColor(var1);
   }

   @Override
   public void setRevealInfo(CircularRevealWidget.RevealInfo var1) {
      this.helper.setRevealInfo(var1);
   }
}
