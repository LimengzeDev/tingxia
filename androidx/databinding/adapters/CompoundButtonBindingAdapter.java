package androidx.databinding.adapters;

import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import androidx.databinding.InverseBindingListener;

public class CompoundButtonBindingAdapter {
   public static void setChecked(CompoundButton var0, boolean var1) {
      if (var0.isChecked() != var1) {
         var0.setChecked(var1);
      }
   }

   public static void setListeners(CompoundButton var0, OnCheckedChangeListener var1, InverseBindingListener var2) {
      if (var2 == null) {
         var0.setOnCheckedChangeListener(var1);
      } else {
         var0.setOnCheckedChangeListener(new OnCheckedChangeListener(var1, var2) {
            final InverseBindingListener val$attrChange;
            final OnCheckedChangeListener val$listener;

            {
               this.val$listener = var1;
               this.val$attrChange = var2;
            }

            public void onCheckedChanged(CompoundButton var1, boolean var2) {
               OnCheckedChangeListener var3 = this.val$listener;
               if (var3 != null) {
                  var3.onCheckedChanged(var1, var2);
               }

               this.val$attrChange.onChange();
            }
         });
      }
   }
}
