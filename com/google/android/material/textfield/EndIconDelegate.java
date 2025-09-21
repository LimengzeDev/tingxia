package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

abstract class EndIconDelegate {
   Context context;
   final int customEndIcon;
   CheckableImageButton endIconView;
   TextInputLayout textInputLayout;

   EndIconDelegate(TextInputLayout var1, int var2) {
      this.textInputLayout = var1;
      this.context = var1.getContext();
      this.endIconView = var1.getEndIconView();
      this.customEndIcon = var2;
   }

   abstract void initialize();

   boolean isBoxBackgroundModeSupported(int var1) {
      return true;
   }

   void onSuffixVisibilityChanged(boolean var1) {
   }

   boolean shouldTintIconOnError() {
      return false;
   }
}
