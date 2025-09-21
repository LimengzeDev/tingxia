package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.util.Pair;
import androidx.core.util.Preconditions;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

public class RangeDateSelector implements DateSelector<Pair<Long, Long>> {
   public static final Creator<RangeDateSelector> CREATOR = new Creator<RangeDateSelector>() {
      public RangeDateSelector createFromParcel(Parcel var1) {
         RangeDateSelector var2 = new RangeDateSelector();
         var2.selectedStartItem = (Long)var1.readValue(Long.class.getClassLoader());
         var2.selectedEndItem = (Long)var1.readValue(Long.class.getClassLoader());
         return var2;
      }

      public RangeDateSelector[] newArray(int var1) {
         return new RangeDateSelector[var1];
      }
   };
   private final String invalidRangeEndError = " ";
   private String invalidRangeStartError;
   private Long proposedTextEnd;
   private Long proposedTextStart;
   private Long selectedEndItem;
   private Long selectedStartItem = null;

   public RangeDateSelector() {
      this.selectedEndItem = null;
      this.proposedTextStart = null;
      this.proposedTextEnd = null;
   }

   private void clearInvalidRange(TextInputLayout var1, TextInputLayout var2) {
      if (var1.getError() != null && this.invalidRangeStartError.contentEquals(var1.getError())) {
         var1.setError(null);
      }

      if (var2.getError() != null && " ".contentEquals(var2.getError())) {
         var2.setError(null);
      }
   }

   private boolean isValidRange(long var1, long var3) {
      boolean var5;
      if (var1 <= var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private void setInvalidRange(TextInputLayout var1, TextInputLayout var2) {
      var1.setError(this.invalidRangeStartError);
      var2.setError(" ");
   }

   private void updateIfValidTextProposal(TextInputLayout var1, TextInputLayout var2, OnSelectionChangedListener<Pair<Long, Long>> var3) {
      Long var4 = this.proposedTextStart;
      if (var4 != null && this.proposedTextEnd != null) {
         if (this.isValidRange(var4, this.proposedTextEnd)) {
            this.selectedStartItem = this.proposedTextStart;
            this.selectedEndItem = this.proposedTextEnd;
            var3.onSelectionChanged(this.getSelection());
         } else {
            this.setInvalidRange(var1, var2);
            var3.onIncompleteSelectionChanged();
         }
      } else {
         this.clearInvalidRange(var1, var2);
         var3.onIncompleteSelectionChanged();
      }
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public int getDefaultThemeResId(Context var1) {
      Resources var3 = var1.getResources();
      DisplayMetrics var4 = var3.getDisplayMetrics();
      int var2 = var3.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis);
      if (Math.min(var4.widthPixels, var4.heightPixels) > var2) {
         var2 = R.attr.materialCalendarTheme;
      } else {
         var2 = R.attr.materialCalendarFullscreenTheme;
      }

      return MaterialAttributes.resolveOrThrow(var1, var2, MaterialDatePicker.class.getCanonicalName());
   }

   @Override
   public int getDefaultTitleResId() {
      return R.string.mtrl_picker_range_header_title;
   }

   @Override
   public Collection<Long> getSelectedDays() {
      ArrayList var1 = new ArrayList();
      Long var2 = this.selectedStartItem;
      if (var2 != null) {
         var1.add(var2);
      }

      var2 = this.selectedEndItem;
      if (var2 != null) {
         var1.add(var2);
      }

      return var1;
   }

   @Override
   public Collection<Pair<Long, Long>> getSelectedRanges() {
      if (this.selectedStartItem != null && this.selectedEndItem != null) {
         ArrayList var1 = new ArrayList();
         var1.add(new Pair(this.selectedStartItem, this.selectedEndItem));
         return var1;
      } else {
         return new ArrayList<>();
      }
   }

   public Pair<Long, Long> getSelection() {
      return new Pair(this.selectedStartItem, this.selectedEndItem);
   }

   @Override
   public String getSelectionDisplayString(Context var1) {
      Resources var4 = var1.getResources();
      Long var3 = this.selectedStartItem;
      if (var3 == null && this.selectedEndItem == null) {
         return var4.getString(R.string.mtrl_picker_range_header_unselected);
      } else {
         Long var2 = this.selectedEndItem;
         if (var2 == null) {
            return var4.getString(R.string.mtrl_picker_range_header_only_start_selected, new Object[]{DateStrings.getDateString(this.selectedStartItem)});
         } else if (var3 == null) {
            return var4.getString(R.string.mtrl_picker_range_header_only_end_selected, new Object[]{DateStrings.getDateString(this.selectedEndItem)});
         } else {
            Pair var5 = DateStrings.getDateRangeString(var3, var2);
            return var4.getString(R.string.mtrl_picker_range_header_selected, new Object[]{var5.first, var5.second});
         }
      }
   }

   @Override
   public boolean isSelectionComplete() {
      Long var2 = this.selectedStartItem;
      boolean var1;
      if (var2 != null && this.selectedEndItem != null && this.isValidRange(var2, this.selectedEndItem)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public View onCreateTextInputView(
      LayoutInflater var1, ViewGroup var2, Bundle var3, CalendarConstraints var4, OnSelectionChangedListener<Pair<Long, Long>> var5
   ) {
      View var7 = var1.inflate(R.layout.mtrl_picker_text_input_date_range, var2, false);
      TextInputLayout var8 = (TextInputLayout)var7.findViewById(R.id.mtrl_picker_text_input_range_start);
      TextInputLayout var6 = (TextInputLayout)var7.findViewById(R.id.mtrl_picker_text_input_range_end);
      EditText var11 = var8.getEditText();
      EditText var10 = var6.getEditText();
      if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters()) {
         var11.setInputType(17);
         var10.setInputType(17);
      }

      this.invalidRangeStartError = var7.getResources().getString(R.string.mtrl_picker_invalid_range);
      SimpleDateFormat var12 = UtcDates.getTextInputFormat();
      Long var9 = this.selectedStartItem;
      if (var9 != null) {
         var11.setText(var12.format(var9));
         this.proposedTextStart = this.selectedStartItem;
      }

      var9 = this.selectedEndItem;
      if (var9 != null) {
         var10.setText(var12.format(var9));
         this.proposedTextEnd = this.selectedEndItem;
      }

      String var14 = UtcDates.getTextInputHint(var7.getResources(), var12);
      var8.setPlaceholderText(var14);
      var6.setPlaceholderText(var14);
      var11.addTextChangedListener(new DateFormatTextWatcher(this, var14, var12, var8, var4, var8, var6, var5) {
         final RangeDateSelector this$0;
         final TextInputLayout val$endTextInput;
         final OnSelectionChangedListener val$listener;
         final TextInputLayout val$startTextInput;

         {
            this.this$0 = var1;
            this.val$startTextInput = var6;
            this.val$endTextInput = var7;
            this.val$listener = var8;
         }

         @Override
         void onInvalidDate() {
            this.this$0.proposedTextStart = null;
            this.this$0.updateIfValidTextProposal(this.val$startTextInput, this.val$endTextInput, this.val$listener);
         }

         @Override
         void onValidDate(Long var1) {
            this.this$0.proposedTextStart = var1;
            this.this$0.updateIfValidTextProposal(this.val$startTextInput, this.val$endTextInput, this.val$listener);
         }
      });
      var10.addTextChangedListener(new DateFormatTextWatcher(this, var14, var12, var6, var4, var8, var6, var5) {
         final RangeDateSelector this$0;
         final TextInputLayout val$endTextInput;
         final OnSelectionChangedListener val$listener;
         final TextInputLayout val$startTextInput;

         {
            this.this$0 = var1;
            this.val$startTextInput = var6;
            this.val$endTextInput = var7;
            this.val$listener = var8;
         }

         @Override
         void onInvalidDate() {
            this.this$0.proposedTextEnd = null;
            this.this$0.updateIfValidTextProposal(this.val$startTextInput, this.val$endTextInput, this.val$listener);
         }

         @Override
         void onValidDate(Long var1) {
            this.this$0.proposedTextEnd = var1;
            this.this$0.updateIfValidTextProposal(this.val$startTextInput, this.val$endTextInput, this.val$listener);
         }
      });
      ViewUtils.requestFocusAndShowKeyboard(var11);
      return var7;
   }

   @Override
   public void select(long var1) {
      Long var3 = this.selectedStartItem;
      if (var3 == null) {
         this.selectedStartItem = var1;
      } else if (this.selectedEndItem == null && this.isValidRange(var3, var1)) {
         this.selectedEndItem = var1;
      } else {
         this.selectedEndItem = null;
         this.selectedStartItem = var1;
      }
   }

   public void setSelection(Pair<Long, Long> var1) {
      if (var1.first != null && var1.second != null) {
         Preconditions.checkArgument(this.isValidRange((Long)var1.first, (Long)var1.second));
      }

      Object var2 = var1.first;
      Object var3 = null;
      if (var2 == null) {
         var2 = null;
      } else {
         var2 = UtcDates.canonicalYearMonthDay((Long)var1.first);
      }

      this.selectedStartItem = (Long)var2;
      Long var4;
      if (var1.second == null) {
         var4 = (Long)var3;
      } else {
         var4 = UtcDates.canonicalYearMonthDay((Long)var1.second);
      }

      this.selectedEndItem = var4;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeValue(this.selectedStartItem);
      var1.writeValue(this.selectedEndItem);
   }
}
