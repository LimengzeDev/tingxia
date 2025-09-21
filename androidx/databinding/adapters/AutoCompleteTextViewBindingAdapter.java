package androidx.databinding.adapters;

import android.widget.AutoCompleteTextView;
import android.widget.AutoCompleteTextView.Validator;

public class AutoCompleteTextViewBindingAdapter {
   public static void setOnItemSelectedListener(
      AutoCompleteTextView var0, AdapterViewBindingAdapter.OnItemSelected var1, AdapterViewBindingAdapter.OnNothingSelected var2
   ) {
      if (var1 == null && var2 == null) {
         var0.setOnItemSelectedListener(null);
      } else {
         var0.setOnItemSelectedListener(new AdapterViewBindingAdapter.OnItemSelectedComponentListener(var1, var2, null));
      }
   }

   public static void setValidator(AutoCompleteTextView var0, AutoCompleteTextViewBindingAdapter.FixText var1, AutoCompleteTextViewBindingAdapter.IsValid var2) {
      if (var1 == null && var2 == null) {
         var0.setValidator(null);
      } else {
         var0.setValidator(new Validator(var2, var1) {
            final AutoCompleteTextViewBindingAdapter.FixText val$fixText;
            final AutoCompleteTextViewBindingAdapter.IsValid val$isValid;

            {
               this.val$isValid = var1;
               this.val$fixText = var2;
            }

            public CharSequence fixText(CharSequence var1) {
               AutoCompleteTextViewBindingAdapter.FixText var3 = this.val$fixText;
               CharSequence var2 = var1;
               if (var3 != null) {
                  var2 = var3.fixText(var1);
               }

               return var2;
            }

            public boolean isValid(CharSequence var1) {
               AutoCompleteTextViewBindingAdapter.IsValid var2 = this.val$isValid;
               return var2 != null ? var2.isValid(var1) : true;
            }
         });
      }
   }

   public interface FixText {
      CharSequence fixText(CharSequence var1);
   }

   public interface IsValid {
      boolean isValid(CharSequence var1);
   }
}
