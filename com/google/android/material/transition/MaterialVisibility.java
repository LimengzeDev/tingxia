package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {
   private final List<VisibilityAnimatorProvider> additionalAnimatorProviders = new ArrayList<>();
   private final P primaryAnimatorProvider;
   private VisibilityAnimatorProvider secondaryAnimatorProvider;

   protected MaterialVisibility(P var1, VisibilityAnimatorProvider var2) {
      this.primaryAnimatorProvider = (P)var1;
      this.secondaryAnimatorProvider = var2;
   }

   private static void addAnimatorIfNeeded(List<Animator> var0, VisibilityAnimatorProvider var1, ViewGroup var2, View var3, boolean var4) {
      if (var1 != null) {
         Animator var5;
         if (var4) {
            var5 = var1.createAppear(var2, var3);
         } else {
            var5 = var1.createDisappear(var2, var3);
         }

         if (var5 != null) {
            var0.add(var5);
         }
      }
   }

   private Animator createAnimator(ViewGroup var1, View var2, boolean var3) {
      AnimatorSet var6 = new AnimatorSet();
      ArrayList var4 = new ArrayList();
      addAnimatorIfNeeded(var4, this.primaryAnimatorProvider, var1, var2, var3);
      addAnimatorIfNeeded(var4, this.secondaryAnimatorProvider, var1, var2, var3);
      Iterator var5 = this.additionalAnimatorProviders.iterator();

      while (var5.hasNext()) {
         addAnimatorIfNeeded(var4, (VisibilityAnimatorProvider)var5.next(), var1, var2, var3);
      }

      this.maybeApplyThemeValues(var1.getContext(), var3);
      AnimatorSetCompat.playTogether(var6, var4);
      return var6;
   }

   private void maybeApplyThemeValues(Context var1, boolean var2) {
      TransitionUtils.maybeApplyThemeDuration(this, var1, this.getDurationThemeAttrResId(var2));
      TransitionUtils.maybeApplyThemeInterpolator(this, var1, this.getEasingThemeAttrResId(var2), this.getDefaultEasingInterpolator(var2));
   }

   public void addAdditionalAnimatorProvider(VisibilityAnimatorProvider var1) {
      this.additionalAnimatorProviders.add(var1);
   }

   public void clearAdditionalAnimatorProvider() {
      this.additionalAnimatorProviders.clear();
   }

   TimeInterpolator getDefaultEasingInterpolator(boolean var1) {
      return AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
   }

   int getDurationThemeAttrResId(boolean var1) {
      return 0;
   }

   int getEasingThemeAttrResId(boolean var1) {
      return 0;
   }

   public P getPrimaryAnimatorProvider() {
      return this.primaryAnimatorProvider;
   }

   public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
      return this.secondaryAnimatorProvider;
   }

   public Animator onAppear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      return this.createAnimator(var1, var2, true);
   }

   public Animator onDisappear(ViewGroup var1, View var2, TransitionValues var3, TransitionValues var4) {
      return this.createAnimator(var1, var2, false);
   }

   public boolean removeAdditionalAnimatorProvider(VisibilityAnimatorProvider var1) {
      return this.additionalAnimatorProviders.remove(var1);
   }

   public void setSecondaryAnimatorProvider(VisibilityAnimatorProvider var1) {
      this.secondaryAnimatorProvider = var1;
   }
}
