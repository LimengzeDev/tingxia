package com.google.android.material.textfield;

class NoEndIconDelegate extends EndIconDelegate {
   NoEndIconDelegate(TextInputLayout var1) {
      super(var1, 0);
   }

   @Override
   void initialize() {
      this.textInputLayout.setEndIconOnClickListener(null);
      this.textInputLayout.setEndIconDrawable(null);
      this.textInputLayout.setEndIconContentDescription(null);
   }
}
