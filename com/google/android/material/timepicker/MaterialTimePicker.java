package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public final class MaterialTimePicker extends DialogFragment implements TimePickerView.OnDoubleTapListener {
   public static final int INPUT_MODE_CLOCK = 0;
   static final String INPUT_MODE_EXTRA = "TIME_PICKER_INPUT_MODE";
   public static final int INPUT_MODE_KEYBOARD = 1;
   static final String NEGATIVE_BUTTON_TEXT_EXTRA = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
   static final String NEGATIVE_BUTTON_TEXT_RES_EXTRA = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
   static final String OVERRIDE_THEME_RES_ID = "TIME_PICKER_OVERRIDE_THEME_RES_ID";
   static final String POSITIVE_BUTTON_TEXT_EXTRA = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
   static final String POSITIVE_BUTTON_TEXT_RES_EXTRA = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
   static final String TIME_MODEL_EXTRA = "TIME_PICKER_TIME_MODEL";
   static final String TITLE_RES_EXTRA = "TIME_PICKER_TITLE_RES";
   static final String TITLE_TEXT_EXTRA = "TIME_PICKER_TITLE_TEXT";
   private TimePickerPresenter activePresenter;
   private Button cancelButton;
   private final Set<OnCancelListener> cancelListeners;
   private int clockIcon;
   private final Set<OnDismissListener> dismissListeners;
   private int inputMode;
   private int keyboardIcon;
   private MaterialButton modeButton;
   private final Set<OnClickListener> negativeButtonListeners;
   private CharSequence negativeButtonText;
   private int negativeButtonTextResId;
   private int overrideThemeResId;
   private final Set<OnClickListener> positiveButtonListeners = new LinkedHashSet<>();
   private CharSequence positiveButtonText;
   private int positiveButtonTextResId;
   private ViewStub textInputStub;
   private TimeModel time;
   private TimePickerClockPresenter timePickerClockPresenter;
   private TimePickerTextInputPresenter timePickerTextInputPresenter;
   private TimePickerView timePickerView;
   private int titleResId;
   private CharSequence titleText;

   public MaterialTimePicker() {
      this.negativeButtonListeners = new LinkedHashSet<>();
      this.cancelListeners = new LinkedHashSet<>();
      this.dismissListeners = new LinkedHashSet<>();
      this.titleResId = 0;
      this.positiveButtonTextResId = 0;
      this.negativeButtonTextResId = 0;
      this.inputMode = 0;
      this.overrideThemeResId = 0;
   }

   private Pair<Integer, Integer> dataForMode(int var1) {
      if (var1 != 0) {
         if (var1 == 1) {
            return new Pair(this.clockIcon, R.string.material_timepicker_clock_mode_description);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("no icon for mode: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         return new Pair(this.keyboardIcon, R.string.material_timepicker_text_input_mode_description);
      }
   }

   private int getThemeResId() {
      int var1 = this.overrideThemeResId;
      if (var1 != 0) {
         return var1;
      } else {
         TypedValue var2 = MaterialAttributes.resolve(this.requireContext(), R.attr.materialTimePickerTheme);
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.data;
         }

         return var1;
      }
   }

   private TimePickerPresenter initializeOrRetrieveActivePresenterForMode(int var1, TimePickerView var2, ViewStub var3) {
      if (var1 == 0) {
         TimePickerClockPresenter var4 = this.timePickerClockPresenter;
         TimePickerClockPresenter var5 = var4;
         if (var4 == null) {
            var5 = new TimePickerClockPresenter(var2, this.time);
         }

         this.timePickerClockPresenter = var5;
         return var5;
      } else {
         if (this.timePickerTextInputPresenter == null) {
            this.timePickerTextInputPresenter = new TimePickerTextInputPresenter((LinearLayout)var3.inflate(), this.time);
         }

         this.timePickerTextInputPresenter.clearCheck();
         return this.timePickerTextInputPresenter;
      }
   }

   private static MaterialTimePicker newInstance(MaterialTimePicker.Builder var0) {
      MaterialTimePicker var2 = new MaterialTimePicker();
      Bundle var1 = new Bundle();
      var1.putParcelable("TIME_PICKER_TIME_MODEL", var0.time);
      var1.putInt("TIME_PICKER_INPUT_MODE", var0.inputMode);
      var1.putInt("TIME_PICKER_TITLE_RES", var0.titleTextResId);
      if (var0.titleText != null) {
         var1.putCharSequence("TIME_PICKER_TITLE_TEXT", var0.titleText);
      }

      var1.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", var0.positiveButtonTextResId);
      if (var0.positiveButtonText != null) {
         var1.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", var0.positiveButtonText);
      }

      var1.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", var0.negativeButtonTextResId);
      if (var0.negativeButtonText != null) {
         var1.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", var0.negativeButtonText);
      }

      var1.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", var0.overrideThemeResId);
      var2.setArguments(var1);
      return var2;
   }

   private void restoreState(Bundle var1) {
      if (var1 != null) {
         TimeModel var2 = (TimeModel)var1.getParcelable("TIME_PICKER_TIME_MODEL");
         this.time = var2;
         if (var2 == null) {
            this.time = new TimeModel();
         }

         this.inputMode = var1.getInt("TIME_PICKER_INPUT_MODE", 0);
         this.titleResId = var1.getInt("TIME_PICKER_TITLE_RES", 0);
         this.titleText = var1.getCharSequence("TIME_PICKER_TITLE_TEXT");
         this.positiveButtonTextResId = var1.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
         this.positiveButtonText = var1.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
         this.negativeButtonTextResId = var1.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
         this.negativeButtonText = var1.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
         this.overrideThemeResId = var1.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
      }
   }

   private void updateCancelButtonVisibility() {
      Button var2 = this.cancelButton;
      if (var2 != null) {
         byte var1;
         if (this.isCancelable()) {
            var1 = 0;
         } else {
            var1 = 8;
         }

         var2.setVisibility(var1);
      }
   }

   private void updateInputMode(MaterialButton var1) {
      if (var1 != null && this.timePickerView != null && this.textInputStub != null) {
         TimePickerPresenter var2 = this.activePresenter;
         if (var2 != null) {
            var2.hide();
         }

         var2 = this.initializeOrRetrieveActivePresenterForMode(this.inputMode, this.timePickerView, this.textInputStub);
         this.activePresenter = var2;
         var2.show();
         this.activePresenter.invalidate();
         Pair var4 = this.dataForMode(this.inputMode);
         var1.setIconResource((Integer)var4.first);
         var1.setContentDescription(this.getResources().getString((Integer)var4.second));
         var1.sendAccessibilityEvent(4);
      }
   }

   public boolean addOnCancelListener(OnCancelListener var1) {
      return this.cancelListeners.add(var1);
   }

   public boolean addOnDismissListener(OnDismissListener var1) {
      return this.dismissListeners.add(var1);
   }

   public boolean addOnNegativeButtonClickListener(OnClickListener var1) {
      return this.negativeButtonListeners.add(var1);
   }

   public boolean addOnPositiveButtonClickListener(OnClickListener var1) {
      return this.positiveButtonListeners.add(var1);
   }

   public void clearOnCancelListeners() {
      this.cancelListeners.clear();
   }

   public void clearOnDismissListeners() {
      this.dismissListeners.clear();
   }

   public void clearOnNegativeButtonClickListeners() {
      this.negativeButtonListeners.clear();
   }

   public void clearOnPositiveButtonClickListeners() {
      this.positiveButtonListeners.clear();
   }

   public int getHour() {
      return this.time.hour % 24;
   }

   public int getInputMode() {
      return this.inputMode;
   }

   public int getMinute() {
      return this.time.minute;
   }

   TimePickerClockPresenter getTimePickerClockPresenter() {
      return this.timePickerClockPresenter;
   }

   public final void onCancel(DialogInterface var1) {
      Iterator var2 = this.cancelListeners.iterator();

      while (var2.hasNext()) {
         ((OnCancelListener)var2.next()).onCancel(var1);
      }

      super.onCancel(var1);
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      Bundle var2 = var1;
      if (var1 == null) {
         var2 = this.getArguments();
      }

      this.restoreState(var2);
   }

   public final Dialog onCreateDialog(Bundle var1) {
      Dialog var6 = new Dialog(this.requireContext(), this.getThemeResId());
      Context var4 = var6.getContext();
      int var2 = MaterialAttributes.resolveOrThrow(var4, R.attr.colorSurface, MaterialTimePicker.class.getCanonicalName());
      MaterialShapeDrawable var3 = new MaterialShapeDrawable(var4, null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
      TypedArray var5 = var4.obtainStyledAttributes(
         null, R.styleable.MaterialTimePicker, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker
      );
      this.clockIcon = var5.getResourceId(R.styleable.MaterialTimePicker_clockIcon, 0);
      this.keyboardIcon = var5.getResourceId(R.styleable.MaterialTimePicker_keyboardIcon, 0);
      var5.recycle();
      var3.initializeElevationOverlay(var4);
      var3.setFillColor(ColorStateList.valueOf(var2));
      Window var7 = var6.getWindow();
      var7.setBackgroundDrawable(var3);
      var7.requestFeature(1);
      var7.setLayout(-2, -2);
      var3.setElevation(ViewCompat.getElevation(var7.getDecorView()));
      return var6;
   }

   public final View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      ViewGroup var5 = (ViewGroup)var1.inflate(R.layout.material_timepicker_dialog, var2);
      TimePickerView var6 = (TimePickerView)var5.findViewById(R.id.material_timepicker_view);
      this.timePickerView = var6;
      var6.setOnDoubleTapListener(this);
      this.textInputStub = (ViewStub)var5.findViewById(R.id.material_textinput_timepicker);
      this.modeButton = (MaterialButton)var5.findViewById(R.id.material_timepicker_mode_button);
      TextView var7 = (TextView)var5.findViewById(R.id.header_title);
      int var4 = this.titleResId;
      if (var4 != 0) {
         var7.setText(var4);
      } else if (!TextUtils.isEmpty(this.titleText)) {
         var7.setText(this.titleText);
      }

      this.updateInputMode(this.modeButton);
      Button var8 = (Button)var5.findViewById(R.id.material_timepicker_ok_button);
      var8.setOnClickListener(new OnClickListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            Iterator var2 = this.this$0.positiveButtonListeners.iterator();

            while (var2.hasNext()) {
               ((OnClickListener)var2.next()).onClick(var1);
            }

            this.this$0.dismiss();
         }
      });
      var4 = this.positiveButtonTextResId;
      if (var4 != 0) {
         var8.setText(var4);
      } else if (!TextUtils.isEmpty(this.positiveButtonText)) {
         var8.setText(this.positiveButtonText);
      }

      Button var9 = (Button)var5.findViewById(R.id.material_timepicker_cancel_button);
      this.cancelButton = var9;
      var9.setOnClickListener(new OnClickListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            Iterator var2 = this.this$0.negativeButtonListeners.iterator();

            while (var2.hasNext()) {
               ((OnClickListener)var2.next()).onClick(var1);
            }

            this.this$0.dismiss();
         }
      });
      var4 = this.negativeButtonTextResId;
      if (var4 != 0) {
         this.cancelButton.setText(var4);
      } else if (!TextUtils.isEmpty(this.negativeButtonText)) {
         this.cancelButton.setText(this.negativeButtonText);
      }

      this.updateCancelButtonVisibility();
      this.modeButton.setOnClickListener(new OnClickListener(this) {
         final MaterialTimePicker this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            MaterialTimePicker var3 = this.this$0;
            byte var2;
            if (var3.inputMode == 0) {
               var2 = 1;
            } else {
               var2 = 0;
            }

            var3.inputMode = var2;
            MaterialTimePicker var4 = this.this$0;
            var4.updateInputMode(var4.modeButton);
         }
      });
      return var5;
   }

   public void onDestroyView() {
      super.onDestroyView();
      this.activePresenter = null;
      this.timePickerClockPresenter = null;
      this.timePickerTextInputPresenter = null;
      TimePickerView var1 = this.timePickerView;
      if (var1 != null) {
         var1.setOnDoubleTapListener(null);
         this.timePickerView = null;
      }
   }

   public final void onDismiss(DialogInterface var1) {
      Iterator var2 = this.dismissListeners.iterator();

      while (var2.hasNext()) {
         ((OnDismissListener)var2.next()).onDismiss(var1);
      }

      super.onDismiss(var1);
   }

   @Override
   public void onDoubleTap() {
      this.inputMode = 1;
      this.updateInputMode(this.modeButton);
      this.timePickerTextInputPresenter.resetChecked();
   }

   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putParcelable("TIME_PICKER_TIME_MODEL", this.time);
      var1.putInt("TIME_PICKER_INPUT_MODE", this.inputMode);
      var1.putInt("TIME_PICKER_TITLE_RES", this.titleResId);
      var1.putCharSequence("TIME_PICKER_TITLE_TEXT", this.titleText);
      var1.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.positiveButtonTextResId);
      var1.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.positiveButtonText);
      var1.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.negativeButtonTextResId);
      var1.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.negativeButtonText);
      var1.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.overrideThemeResId);
   }

   public boolean removeOnCancelListener(OnCancelListener var1) {
      return this.cancelListeners.remove(var1);
   }

   public boolean removeOnDismissListener(OnDismissListener var1) {
      return this.dismissListeners.remove(var1);
   }

   public boolean removeOnNegativeButtonClickListener(OnClickListener var1) {
      return this.negativeButtonListeners.remove(var1);
   }

   public boolean removeOnPositiveButtonClickListener(OnClickListener var1) {
      return this.positiveButtonListeners.remove(var1);
   }

   public void setCancelable(boolean var1) {
      super.setCancelable(var1);
      this.updateCancelButtonVisibility();
   }

   public static final class Builder {
      private int inputMode;
      private CharSequence negativeButtonText;
      private int negativeButtonTextResId;
      private int overrideThemeResId;
      private CharSequence positiveButtonText;
      private int positiveButtonTextResId;
      private TimeModel time = new TimeModel();
      private CharSequence titleText;
      private int titleTextResId = 0;

      public Builder() {
         this.positiveButtonTextResId = 0;
         this.negativeButtonTextResId = 0;
         this.overrideThemeResId = 0;
      }

      public MaterialTimePicker build() {
         return MaterialTimePicker.newInstance(this);
      }

      public MaterialTimePicker.Builder setHour(int var1) {
         this.time.setHourOfDay(var1);
         return this;
      }

      public MaterialTimePicker.Builder setInputMode(int var1) {
         this.inputMode = var1;
         return this;
      }

      public MaterialTimePicker.Builder setMinute(int var1) {
         this.time.setMinute(var1);
         return this;
      }

      public MaterialTimePicker.Builder setNegativeButtonText(int var1) {
         this.negativeButtonTextResId = var1;
         return this;
      }

      public MaterialTimePicker.Builder setNegativeButtonText(CharSequence var1) {
         this.negativeButtonText = var1;
         return this;
      }

      public MaterialTimePicker.Builder setPositiveButtonText(int var1) {
         this.positiveButtonTextResId = var1;
         return this;
      }

      public MaterialTimePicker.Builder setPositiveButtonText(CharSequence var1) {
         this.positiveButtonText = var1;
         return this;
      }

      public MaterialTimePicker.Builder setTheme(int var1) {
         this.overrideThemeResId = var1;
         return this;
      }

      public MaterialTimePicker.Builder setTimeFormat(int var1) {
         int var2 = this.time.hour;
         int var3 = this.time.minute;
         TimeModel var4 = new TimeModel(var1);
         this.time = var4;
         var4.setMinute(var3);
         this.time.setHourOfDay(var2);
         return this;
      }

      public MaterialTimePicker.Builder setTitleText(int var1) {
         this.titleTextResId = var1;
         return this;
      }

      public MaterialTimePicker.Builder setTitleText(CharSequence var1) {
         this.titleText = var1;
         return this;
      }
   }
}
