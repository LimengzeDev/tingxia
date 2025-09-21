package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.util.Pair;
import com.google.android.material.R;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

public class SingleDateSelector implements DateSelector<Long> {
   public static final Creator<SingleDateSelector> CREATOR = new Creator<SingleDateSelector>() {
      public SingleDateSelector createFromParcel(Parcel var1) {
         SingleDateSelector var2 = new SingleDateSelector();
         var2.selectedItem = (Long)var1.readValue(Long.class.getClassLoader());
         return var2;
      }

      public SingleDateSelector[] newArray(int var1) {
         return new SingleDateSelector[var1];
      }
   };
   private Long selectedItem;

   private void clearSelection() {
      this.selectedItem = null;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public int getDefaultThemeResId(Context var1) {
      return MaterialAttributes.resolveOrThrow(var1, R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
   }

   @Override
   public int getDefaultTitleResId() {
      return R.string.mtrl_picker_date_header_title;
   }

   @Override
   public Collection<Long> getSelectedDays() {
      ArrayList var1 = new ArrayList();
      Long var2 = this.selectedItem;
      if (var2 != null) {
         var1.add(var2);
      }

      return var1;
   }

   @Override
   public Collection<Pair<Long, Long>> getSelectedRanges() {
      return new ArrayList<>();
   }

   public Long getSelection() {
      return this.selectedItem;
   }

   @Override
   public String getSelectionDisplayString(Context var1) {
      Resources var3 = var1.getResources();
      Long var2 = this.selectedItem;
      if (var2 == null) {
         return var3.getString(R.string.mtrl_picker_date_header_unselected);
      } else {
         String var4 = DateStrings.getYearMonthDay(var2);
         return var3.getString(R.string.mtrl_picker_date_header_selected, new Object[]{var4});
      }
   }

   @Override
   public boolean isSelectionComplete() {
      boolean var1;
      if (this.selectedItem != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public View onCreateTextInputView(LayoutInflater var1, ViewGroup var2, Bundle var3, CalendarConstraints var4, OnSelectionChangedListener<Long> var5) {
      View var6 = var1.inflate(R.layout.mtrl_picker_text_input_date, var2, false);
      TextInputLayout var8 = (TextInputLayout)var6.findViewById(R.id.mtrl_picker_text_input_date);
      EditText var7 = var8.getEditText();
      if (ManufacturerUtils.isDateInputKeyboardMissingSeparatorCharacters()) {
         var7.setInputType(17);
      }

      SimpleDateFormat var10 = UtcDates.getTextInputFormat();
      String var9 = UtcDates.getTextInputHint(var6.getResources(), var10);
      var8.setPlaceholderText(var9);
      Long var11 = this.selectedItem;
      if (var11 != null) {
         var7.setText(var10.format(var11));
      }

      var7.addTextChangedListener(new DateFormatTextWatcher(this, var9, var10, var8, var4, var5) {
         final SingleDateSelector this$0;
         final OnSelectionChangedListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var6;
         }

         @Override
         void onInvalidDate() {
            this.val$listener.onIncompleteSelectionChanged();
         }

         @Override
         void onValidDate(Long var1) {
            if (var1 == null) {
               this.this$0.clearSelection();
            } else {
               this.this$0.select(var1);
            }

            this.val$listener.onSelectionChanged(this.this$0.getSelection());
         }
      });
      ViewUtils.requestFocusAndShowKeyboard(var7);
      return var6;
   }

   @Override
   public void select(long var1) {
      this.selectedItem = var1;
   }

   public void setSelection(Long var1) {
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = UtcDates.canonicalYearMonthDay(var1);
      }

      this.selectedItem = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeValue(this.selectedItem);
   }
}
