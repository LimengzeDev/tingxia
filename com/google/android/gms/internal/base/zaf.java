package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;

final class zaf extends ConstantState {
   private zaf() {
   }

   public final int getChangingConfigurations() {
      return 0;
   }

   public final Drawable newDrawable() {
      return zag.zaa();
   }
}
