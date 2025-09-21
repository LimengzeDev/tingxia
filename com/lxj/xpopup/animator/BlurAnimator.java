package com.lxj.xpopup.animator;

import android.animation.FloatEvaluator;
import android.graphics.Bitmap;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.lxj.xpopup.util.XPopupUtils;

public class BlurAnimator extends PopupAnimator {
   public Bitmap decorBitmap;
   private FloatEvaluator evaluate = new FloatEvaluator();
   public boolean hasShadowBg = false;
   public int shadowColor;

   public BlurAnimator() {
   }

   public BlurAnimator(View var1, int var2) {
      super(var1, 0);
      this.shadowColor = var2;
   }

   @Override
   public void animateDismiss() {
   }

   @Override
   public void animateShow() {
   }

   @Override
   public void initAnimator() {
      Bitmap var1 = XPopupUtils.renderScriptBlur(this.targetView.getContext(), this.decorBitmap, 25.0F, true);
      BitmapDrawable var2 = new BitmapDrawable(this.targetView.getResources(), var1);
      if (this.hasShadowBg) {
         var2.setColorFilter(this.shadowColor, Mode.SRC_OVER);
      }

      this.targetView.setBackground(var2);
   }
}
