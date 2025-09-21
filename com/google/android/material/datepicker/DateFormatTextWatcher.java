package com.google.android.material.datepicker;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

abstract class DateFormatTextWatcher extends TextWatcherAdapter {
   private static final int VALIDATION_DELAY = 1000;
   private final CalendarConstraints constraints;
   private final DateFormat dateFormat;
   private final String outOfRange;
   private final Runnable setErrorCallback;
   private Runnable setRangeErrorCallback;
   private final TextInputLayout textInputLayout;

   DateFormatTextWatcher(String var1, DateFormat var2, TextInputLayout var3, CalendarConstraints var4) {
      this.dateFormat = var2;
      this.textInputLayout = var3;
      this.constraints = var4;
      this.outOfRange = var3.getContext().getString(R.string.mtrl_picker_out_of_range);
      this.setErrorCallback = new Runnable(this, var1) {
         final DateFormatTextWatcher this$0;
         final String val$formatHint;

         {
            this.this$0 = var1;
            this.val$formatHint = var2;
         }

         @Override
         public void run() {
            TextInputLayout var1 = this.this$0.textInputLayout;
            DateFormat var5 = this.this$0.dateFormat;
            Context var4 = var1.getContext();
            String var3 = var4.getString(R.string.mtrl_picker_invalid_format);
            String var2 = String.format(var4.getString(R.string.mtrl_picker_invalid_format_use), this.val$formatHint);
            String var6 = String.format(
               var4.getString(R.string.mtrl_picker_invalid_format_example), var5.format(new Date(UtcDates.getTodayCalendar().getTimeInMillis()))
            );
            StringBuilder var7 = new StringBuilder();
            var7.append(var3);
            var7.append("\n");
            var7.append(var2);
            var7.append("\n");
            var7.append(var6);
            var1.setError(var7.toString());
            this.this$0.onInvalidDate();
         }
      };
   }

   private Runnable createRangeErrorCallback(long var1) {
      return new Runnable(this, var1) {
         final DateFormatTextWatcher this$0;
         final long val$milliseconds;

         {
            this.this$0 = var1;
            this.val$milliseconds = var2;
         }

         @Override
         public void run() {
            this.this$0.textInputLayout.setError(String.format(this.this$0.outOfRange, DateStrings.getDateString(this.val$milliseconds)));
            this.this$0.onInvalidDate();
         }
      };
   }

   void onInvalidDate() {
   }

   @Override
   public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
      this.textInputLayout.removeCallbacks(this.setErrorCallback);
      this.textInputLayout.removeCallbacks(this.setRangeErrorCallback);
      this.textInputLayout.setError(null);
      this.onValidDate(null);
      if (!TextUtils.isEmpty(var1)) {
         try {
            Date var8 = this.dateFormat.parse(var1.toString());
            this.textInputLayout.setError(null);
            long var5 = var8.getTime();
            if (this.constraints.getDateValidator().isValid(var5) && this.constraints.isWithinBounds(var5)) {
               this.onValidDate(var8.getTime());
               return;
            }

            Runnable var9 = this.createRangeErrorCallback(var5);
            this.setRangeErrorCallback = var9;
            this.runValidation(this.textInputLayout, var9);
         } catch (ParseException var7) {
            this.runValidation(this.textInputLayout, this.setErrorCallback);
         }
      }
   }

   abstract void onValidDate(Long var1);

   public void runValidation(View var1, Runnable var2) {
      var1.postDelayed(var2, 1000L);
   }
}
