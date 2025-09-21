package com.google.android.material.transition.platform;

import com.google.android.material.R;

public final class MaterialFadeThrough extends MaterialVisibility<FadeThroughProvider> {
   private static final float DEFAULT_START_SCALE = 0.92F;
   private static final int DEFAULT_THEMED_DURATION_ATTR = R.attr.motionDurationLong1;
   private static final int DEFAULT_THEMED_EASING_ATTR = R.attr.motionEasingStandard;

   public MaterialFadeThrough() {
      super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
   }

   private static FadeThroughProvider createPrimaryAnimatorProvider() {
      return new FadeThroughProvider();
   }

   private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
      ScaleProvider var0 = new ScaleProvider();
      var0.setScaleOnDisappear(false);
      var0.setIncomingStartScale(0.92F);
      return var0;
   }

   @Override
   int getDurationThemeAttrResId(boolean var1) {
      return DEFAULT_THEMED_DURATION_ATTR;
   }

   @Override
   int getEasingThemeAttrResId(boolean var1) {
      return DEFAULT_THEMED_EASING_ATTR;
   }
}
