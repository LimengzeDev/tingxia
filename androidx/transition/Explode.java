package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

public class Explode extends Visibility {
   private static final String PROPNAME_SCREEN_BOUNDS = "android:explode:screenBounds";
   private static final TimeInterpolator sAccelerate = new AccelerateInterpolator();
   private static final TimeInterpolator sDecelerate = new DecelerateInterpolator();
   private int[] mTempLoc = new int[2];

   public Explode() {
      this.setPropagation(new CircularPropagation());
   }

   public Explode(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setPropagation(new CircularPropagation());
   }

   private static float calculateDistance(float var0, float var1) {
      return (float)Math.sqrt((double)(var0 * var0 + var1 * var1));
   }

   private static float calculateMaxDistance(View var0, int var1, int var2) {
      var1 = Math.max(var1, var0.getWidth() - var1);
      var2 = Math.max(var2, var0.getHeight() - var2);
      return calculateDistance((float)var1, (float)var2);
   }

   private void calculateOut(View var1, Rect var2, int[] var3) {
      var1.getLocationOnScreen(this.mTempLoc);
      int[] var14 = this.mTempLoc;
      int var10 = var14[0];
      int var11 = var14[1];
      Rect var19 = this.getEpicenter();
      int var8;
      int var9;
      if (var19 == null) {
         var8 = var1.getWidth() / 2 + var10 + Math.round(var1.getTranslationX());
         var9 = var1.getHeight() / 2 + var11 + Math.round(var1.getTranslationY());
      } else {
         var8 = var19.centerX();
         var9 = var19.centerY();
      }

      int var13 = var2.centerX();
      int var12 = var2.centerY();
      float var7 = (float)(var13 - var8);
      float var6 = (float)(var12 - var9);
      float var5 = var7;
      float var4 = var6;
      if (var7 == 0.0F) {
         var5 = var7;
         var4 = var6;
         if (var6 == 0.0F) {
            var5 = (float)(Math.random() * 2.0) - 1.0F;
            var4 = (float)(Math.random() * 2.0) - 1.0F;
         }
      }

      var6 = calculateDistance(var5, var4);
      var5 /= var6;
      var6 = var4 / var6;
      var4 = calculateMaxDistance(var1, var8 - var10, var9 - var11);
      var3[0] = Math.round(var5 * var4);
      var3[1] = Math.round(var4 * var6);
   }

   private void captureValues(TransitionValues var1) {
      View var6 = var1.view;
      var6.getLocationOnScreen(this.mTempLoc);
      int[] var7 = this.mTempLoc;
      int var5 = var7[0];
      int var3 = var7[1];
      int var4 = var6.getWidth();
      int var2 = var6.getHeight();
      var1.values.put("android:explode:screenBounds", new Rect(var5, var3, var4 + var5, var2 + var3));
   }

   @Override
   public void captureEndValues(TransitionValues var1) {
      super.captureEndValues(var1);
      this.captureValues(var1);
   }

   @Override
   public void captureStartValues(TransitionValues var1) {
      super.captureStartValues(var1);
      this.captureValues(var1);
   }

   @Override
   public Animator onAppear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      if (var4 == null) {
         return null;
      } else {
         Rect var10 = (Rect)var4.values.get("android:explode:screenBounds");
         float var8 = var2.getTranslationX();
         float var7 = var2.getTranslationY();
         this.calculateOut(var1, var10, this.mTempLoc);
         int[] var9 = this.mTempLoc;
         float var6 = (float)var9[0];
         float var5 = (float)var9[1];
         return TranslationAnimationCreator.createAnimation(var2, var4, var10.left, var10.top, var8 + var6, var7 + var5, var8, var7, sDecelerate, this);
      }
   }

   @Override
   public Animator onDisappear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      if (var3 == null) {
         return null;
      } else {
         Rect var11 = (Rect)var3.values.get("android:explode:screenBounds");
         int var9 = var11.left;
         int var10 = var11.top;
         float var7 = var2.getTranslationX();
         float var8 = var2.getTranslationY();
         int[] var13 = (int[])var3.view.getTag(R.id.transition_position);
         float var5;
         float var6;
         if (var13 != null) {
            var6 = (float)(var13[0] - var11.left) + var7;
            var5 = (float)(var13[1] - var11.top) + var8;
            var11.offsetTo(var13[0], var13[1]);
         } else {
            var6 = var7;
            var5 = var8;
         }

         this.calculateOut(var1, var11, this.mTempLoc);
         int[] var12 = this.mTempLoc;
         return TranslationAnimationCreator.createAnimation(
            var2, var3, var9, var10, var7, var8, var6 + (float)var12[0], var5 + (float)var12[1], sAccelerate, this
         );
      }
   }
}
