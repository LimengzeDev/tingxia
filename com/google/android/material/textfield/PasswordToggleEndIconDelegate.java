package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.EditText;
import com.google.android.material.R;
import com.google.android.material.internal.TextWatcherAdapter;

class PasswordToggleEndIconDelegate extends EndIconDelegate {
   private final TextInputLayout.OnEditTextAttachedListener onEditTextAttachedListener;
   private final TextInputLayout.OnEndIconChangedListener onEndIconChangedListener;
   private final TextWatcher textWatcher = new TextWatcherAdapter(this) {
      final PasswordToggleEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      @Override
      public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         this.this$0.endIconView.setChecked(this.this$0.hasPasswordTransformation() ^ true);
      }
   };

   PasswordToggleEndIconDelegate(TextInputLayout var1, int var2) {
      super(var1, var2);
      this.onEditTextAttachedListener = new TextInputLayout.OnEditTextAttachedListener(this) {
         final PasswordToggleEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onEditTextAttached(TextInputLayout var1) {
            EditText var2 = var1.getEditText();
            var1.setEndIconVisible(true);
            var1.setEndIconCheckable(true);
            this.this$0.endIconView.setChecked(true ^ this.this$0.hasPasswordTransformation());
            var2.removeTextChangedListener(this.this$0.textWatcher);
            var2.addTextChangedListener(this.this$0.textWatcher);
         }
      };
      this.onEndIconChangedListener = new TextInputLayout.OnEndIconChangedListener(this) {
         final PasswordToggleEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onEndIconChanged(TextInputLayout var1, int var2) {
            EditText var3 = var1.getEditText();
            if (var3 != null && var2 == 1) {
               var3.setTransformationMethod(PasswordTransformationMethod.getInstance());
               var3.post(new Runnable(this, var3) {
                  final <unrepresentable> this$1;
                  final EditText val$editText;

                  {
                     this.this$1 = var1;
                     this.val$editText = var2;
                  }

                  @Override
                  public void run() {
                     this.val$editText.removeTextChangedListener(this.this$1.this$0.textWatcher);
                  }
               });
            }
         }
      };
   }

   private boolean hasPasswordTransformation() {
      EditText var2 = this.textInputLayout.getEditText();
      boolean var1;
      if (var2 != null && var2.getTransformationMethod() instanceof PasswordTransformationMethod) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isInputTypePassword(EditText var0) {
      boolean var1;
      if (var0 == null || var0.getInputType() != 16 && var0.getInputType() != 128 && var0.getInputType() != 144 && var0.getInputType() != 224) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   void initialize() {
      TextInputLayout var2 = this.textInputLayout;
      int var1;
      if (this.customEndIcon == 0) {
         var1 = R.drawable.design_password_eye;
      } else {
         var1 = this.customEndIcon;
      }

      var2.setEndIconDrawable(var1);
      this.textInputLayout.setEndIconContentDescription(this.textInputLayout.getResources().getText(R.string.password_toggle_content_description));
      this.textInputLayout.setEndIconOnClickListener(new OnClickListener(this) {
         final PasswordToggleEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            EditText var3 = this.this$0.textInputLayout.getEditText();
            if (var3 != null) {
               int var2 = var3.getSelectionEnd();
               if (this.this$0.hasPasswordTransformation()) {
                  var3.setTransformationMethod(null);
               } else {
                  var3.setTransformationMethod(PasswordTransformationMethod.getInstance());
               }

               if (var2 >= 0) {
                  var3.setSelection(var2);
               }

               this.this$0.textInputLayout.refreshEndIconDrawableState();
            }
         }
      });
      this.textInputLayout.addOnEditTextAttachedListener(this.onEditTextAttachedListener);
      this.textInputLayout.addOnEndIconChangedListener(this.onEndIconChangedListener);
      EditText var3 = this.textInputLayout.getEditText();
      if (isInputTypePassword(var3)) {
         var3.setTransformationMethod(PasswordTransformationMethod.getInstance());
      }
   }
}
