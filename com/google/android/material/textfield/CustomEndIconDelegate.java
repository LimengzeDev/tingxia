package com.google.android.material.textfield;

class CustomEndIconDelegate extends EndIconDelegate {
   CustomEndIconDelegate(TextInputLayout var1, int var2) {
      super(var1, var2);
   }

   @Override
   void initialize() {
      this.textInputLayout.setEndIconDrawable(this.customEndIcon);
      this.textInputLayout.setEndIconOnClickListener(null);
      this.textInputLayout.setEndIconOnLongClickListener(null);
   }
}
