package androidx.databinding.adapters;

import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import androidx.databinding.InverseBindingListener;

public class SeekBarBindingAdapter {
   public static void setOnSeekBarChangeListener(
      SeekBar var0,
      SeekBarBindingAdapter.OnStartTrackingTouch var1,
      SeekBarBindingAdapter.OnStopTrackingTouch var2,
      SeekBarBindingAdapter.OnProgressChanged var3,
      InverseBindingListener var4
   ) {
      if (var1 == null && var2 == null && var3 == null && var4 == null) {
         var0.setOnSeekBarChangeListener(null);
      } else {
         var0.setOnSeekBarChangeListener(new OnSeekBarChangeListener(var3, var4, var1, var2) {
            final InverseBindingListener val$attrChanged;
            final SeekBarBindingAdapter.OnProgressChanged val$progressChanged;
            final SeekBarBindingAdapter.OnStartTrackingTouch val$start;
            final SeekBarBindingAdapter.OnStopTrackingTouch val$stop;

            {
               this.val$progressChanged = var1;
               this.val$attrChanged = var2;
               this.val$start = var3;
               this.val$stop = var4;
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
               SeekBarBindingAdapter.OnProgressChanged var4 = this.val$progressChanged;
               if (var4 != null) {
                  var4.onProgressChanged(var1, var2, var3);
               }

               InverseBindingListener var5 = this.val$attrChanged;
               if (var5 != null) {
                  var5.onChange();
               }
            }

            public void onStartTrackingTouch(SeekBar var1) {
               SeekBarBindingAdapter.OnStartTrackingTouch var2 = this.val$start;
               if (var2 != null) {
                  var2.onStartTrackingTouch(var1);
               }
            }

            public void onStopTrackingTouch(SeekBar var1) {
               SeekBarBindingAdapter.OnStopTrackingTouch var2 = this.val$stop;
               if (var2 != null) {
                  var2.onStopTrackingTouch(var1);
               }
            }
         });
      }
   }

   public static void setProgress(SeekBar var0, int var1) {
      if (var1 != var0.getProgress()) {
         var0.setProgress(var1);
      }
   }

   public interface OnProgressChanged {
      void onProgressChanged(SeekBar var1, int var2, boolean var3);
   }

   public interface OnStartTrackingTouch {
      void onStartTrackingTouch(SeekBar var1);
   }

   public interface OnStopTrackingTouch {
      void onStopTrackingTouch(SeekBar var1);
   }
}
