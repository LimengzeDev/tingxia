package com.google.android.material.datepicker;

import android.app.DatePickerDialog;
import android.app.DatePickerDialog.OnDateSetListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Build.VERSION;
import com.google.android.material.R;
import com.google.android.material.dialog.InsetDialogOnTouchListener;
import com.google.android.material.dialog.MaterialDialogs;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;

public class MaterialStyledDatePickerDialog extends DatePickerDialog {
   private static final int DEF_STYLE_ATTR = 16843612;
   private static final int DEF_STYLE_RES = R.style.MaterialAlertDialog_MaterialComponents_Picker_Date_Spinner;
   private final Drawable background;
   private final Rect backgroundInsets;

   public MaterialStyledDatePickerDialog(Context var1) {
      this(var1, 0);
   }

   public MaterialStyledDatePickerDialog(Context var1, int var2) {
      this(var1, var2, null, -1, -1, -1);
   }

   public MaterialStyledDatePickerDialog(Context var1, int var2, OnDateSetListener var3, int var4, int var5, int var6) {
      super(var1, var2, var3, var4, var5, var6);
      Context var9 = this.getContext();
      var2 = MaterialAttributes.resolveOrThrow(this.getContext(), R.attr.colorSurface, this.getClass().getCanonicalName());
      var4 = DEF_STYLE_RES;
      MaterialShapeDrawable var7 = new MaterialShapeDrawable(var9, null, 16843612, var4);
      if (VERSION.SDK_INT >= 21) {
         var7.setFillColor(ColorStateList.valueOf(var2));
      } else {
         var7.setFillColor(ColorStateList.valueOf(0));
      }

      Rect var10 = MaterialDialogs.getDialogBackgroundInsets(var9, 16843612, var4);
      this.backgroundInsets = var10;
      this.background = MaterialDialogs.insetDrawable(var7, var10);
   }

   public MaterialStyledDatePickerDialog(Context var1, OnDateSetListener var2, int var3, int var4, int var5) {
      this(var1, 0, var2, var3, var4, var5);
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.getWindow().setBackgroundDrawable(this.background);
      this.getWindow().getDecorView().setOnTouchListener(new InsetDialogOnTouchListener(this, this.backgroundInsets));
   }
}
