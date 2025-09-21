package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;

public final class MaterialFade extends MaterialVisibility<FadeProvider> {
   private static final float DEFAULT_FADE_END_THRESHOLD_ENTER = 0.3F;
   private static final float DEFAULT_START_SCALE = 0.8F;
   private static final int DEFAULT_THEMED_EASING_ATTR = R.attr.motionEasingLinear;
   private static final int DEFAULT_THEMED_INCOMING_DURATION_ATTR = R.attr.motionDurationShort2;
   private static final int DEFAULT_THEMED_OUTGOING_DURATION_ATTR = R.attr.motionDurationShort1;

   public MaterialFade() {
      super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
   }

   private static FadeProvider createPrimaryAnimatorProvider() {
      FadeProvider var0 = new FadeProvider();
      var0.setIncomingEndThreshold(0.3F);
      return var0;
   }

   private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
      ScaleProvider var0 = new ScaleProvider();
      var0.setScaleOnDisappear(false);
      var0.setIncomingStartScale(0.8F);
      return var0;
   }

   @Override
   TimeInterpolator getDefaultEasingInterpolator(boolean var1) {
      return AnimationUtils.LINEAR_INTERPOLATOR;
   }

   @Override
   int getDurationThemeAttrResId(boolean var1) {
      int var2;
      if (var1) {
         var2 = DEFAULT_THEMED_INCOMING_DURATION_ATTR;
      } else {
         var2 = DEFAULT_THEMED_OUTGOING_DURATION_ATTR;
      }

      return var2;
   }

   @Override
   int getEasingThemeAttrResId(boolean var1) {
      return DEFAULT_THEMED_EASING_ATTR;
   }
}
