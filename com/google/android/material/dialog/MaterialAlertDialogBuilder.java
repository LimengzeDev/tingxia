package com.google.android.material.dialog;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface.OnMultiChoiceClickListener;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import android.widget.AdapterView.OnItemSelectedListener;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AlertDialog.Builder;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialAlertDialogBuilder extends Builder {
   private static final int DEF_STYLE_ATTR = R.attr.alertDialogStyle;
   private static final int DEF_STYLE_RES = R.style.MaterialAlertDialog_MaterialComponents;
   private static final int MATERIAL_ALERT_DIALOG_THEME_OVERLAY = R.attr.materialAlertDialogTheme;
   private Drawable background;
   private final Rect backgroundInsets;

   public MaterialAlertDialogBuilder(Context var1) {
      this(var1, 0);
   }

   public MaterialAlertDialogBuilder(Context var1, int var2) {
      super(createMaterialAlertDialogThemedContext(var1), getOverridingThemeResId(var1, var2));
      Context var7 = this.getContext();
      Theme var6 = var7.getTheme();
      var2 = DEF_STYLE_ATTR;
      int var4 = DEF_STYLE_RES;
      this.backgroundInsets = MaterialDialogs.getDialogBackgroundInsets(var7, var2, var4);
      int var5 = MaterialColors.getColor(var7, R.attr.colorSurface, this.getClass().getCanonicalName());
      MaterialShapeDrawable var8 = new MaterialShapeDrawable(var7, null, var2, var4);
      var8.initializeElevationOverlay(var7);
      var8.setFillColor(ColorStateList.valueOf(var5));
      if (VERSION.SDK_INT >= 28) {
         TypedValue var10 = new TypedValue();
         var6.resolveAttribute(16844145, var10, true);
         float var3 = var10.getDimension(this.getContext().getResources().getDisplayMetrics());
         if (var10.type == 5 && var3 >= 0.0F) {
            var8.setCornerSize(var3);
         }
      }

      this.background = var8;
   }

   private static Context createMaterialAlertDialogThemedContext(Context var0) {
      int var1 = getMaterialAlertDialogThemeOverlay(var0);
      var0 = MaterialThemeOverlay.wrap(var0, null, DEF_STYLE_ATTR, DEF_STYLE_RES);
      return (Context)(var1 == 0 ? var0 : new ContextThemeWrapper(var0, var1));
   }

   private static int getMaterialAlertDialogThemeOverlay(Context var0) {
      TypedValue var1 = MaterialAttributes.resolve(var0, MATERIAL_ALERT_DIALOG_THEME_OVERLAY);
      return var1 == null ? 0 : var1.data;
   }

   private static int getOverridingThemeResId(Context var0, int var1) {
      int var2 = var1;
      if (var1 == 0) {
         var2 = getMaterialAlertDialogThemeOverlay(var0);
      }

      return var2;
   }

   public AlertDialog create() {
      AlertDialog var4 = super.create();
      Window var1 = var4.getWindow();
      View var3 = var1.getDecorView();
      Drawable var2 = this.background;
      if (var2 instanceof MaterialShapeDrawable) {
         ((MaterialShapeDrawable)var2).setElevation(ViewCompat.getElevation(var3));
      }

      var1.setBackgroundDrawable(MaterialDialogs.insetDrawable(this.background, this.backgroundInsets));
      var3.setOnTouchListener(new InsetDialogOnTouchListener(var4, this.backgroundInsets));
      return var4;
   }

   public Drawable getBackground() {
      return this.background;
   }

   public MaterialAlertDialogBuilder setAdapter(ListAdapter var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setAdapter(var1, var2);
   }

   public MaterialAlertDialogBuilder setBackground(Drawable var1) {
      this.background = var1;
      return this;
   }

   public MaterialAlertDialogBuilder setBackgroundInsetBottom(int var1) {
      this.backgroundInsets.bottom = var1;
      return this;
   }

   public MaterialAlertDialogBuilder setBackgroundInsetEnd(int var1) {
      if (VERSION.SDK_INT >= 17 && this.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
         this.backgroundInsets.left = var1;
      } else {
         this.backgroundInsets.right = var1;
      }

      return this;
   }

   public MaterialAlertDialogBuilder setBackgroundInsetStart(int var1) {
      if (VERSION.SDK_INT >= 17 && this.getContext().getResources().getConfiguration().getLayoutDirection() == 1) {
         this.backgroundInsets.right = var1;
      } else {
         this.backgroundInsets.left = var1;
      }

      return this;
   }

   public MaterialAlertDialogBuilder setBackgroundInsetTop(int var1) {
      this.backgroundInsets.top = var1;
      return this;
   }

   public MaterialAlertDialogBuilder setCancelable(boolean var1) {
      return (MaterialAlertDialogBuilder)super.setCancelable(var1);
   }

   public MaterialAlertDialogBuilder setCursor(Cursor var1, OnClickListener var2, String var3) {
      return (MaterialAlertDialogBuilder)super.setCursor(var1, var2, var3);
   }

   public MaterialAlertDialogBuilder setCustomTitle(View var1) {
      return (MaterialAlertDialogBuilder)super.setCustomTitle(var1);
   }

   public MaterialAlertDialogBuilder setIcon(int var1) {
      return (MaterialAlertDialogBuilder)super.setIcon(var1);
   }

   public MaterialAlertDialogBuilder setIcon(Drawable var1) {
      return (MaterialAlertDialogBuilder)super.setIcon(var1);
   }

   public MaterialAlertDialogBuilder setIconAttribute(int var1) {
      return (MaterialAlertDialogBuilder)super.setIconAttribute(var1);
   }

   public MaterialAlertDialogBuilder setItems(int var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setItems(var1, var2);
   }

   public MaterialAlertDialogBuilder setItems(CharSequence[] var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setItems(var1, var2);
   }

   public MaterialAlertDialogBuilder setMessage(int var1) {
      return (MaterialAlertDialogBuilder)super.setMessage(var1);
   }

   public MaterialAlertDialogBuilder setMessage(CharSequence var1) {
      return (MaterialAlertDialogBuilder)super.setMessage(var1);
   }

   public MaterialAlertDialogBuilder setMultiChoiceItems(int var1, boolean[] var2, OnMultiChoiceClickListener var3) {
      return (MaterialAlertDialogBuilder)super.setMultiChoiceItems(var1, var2, var3);
   }

   public MaterialAlertDialogBuilder setMultiChoiceItems(Cursor var1, String var2, String var3, OnMultiChoiceClickListener var4) {
      return (MaterialAlertDialogBuilder)super.setMultiChoiceItems(var1, var2, var3, var4);
   }

   public MaterialAlertDialogBuilder setMultiChoiceItems(CharSequence[] var1, boolean[] var2, OnMultiChoiceClickListener var3) {
      return (MaterialAlertDialogBuilder)super.setMultiChoiceItems(var1, var2, var3);
   }

   public MaterialAlertDialogBuilder setNegativeButton(int var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setNegativeButton(var1, var2);
   }

   public MaterialAlertDialogBuilder setNegativeButton(CharSequence var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setNegativeButton(var1, var2);
   }

   public MaterialAlertDialogBuilder setNegativeButtonIcon(Drawable var1) {
      return (MaterialAlertDialogBuilder)super.setNegativeButtonIcon(var1);
   }

   public MaterialAlertDialogBuilder setNeutralButton(int var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setNeutralButton(var1, var2);
   }

   public MaterialAlertDialogBuilder setNeutralButton(CharSequence var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setNeutralButton(var1, var2);
   }

   public MaterialAlertDialogBuilder setNeutralButtonIcon(Drawable var1) {
      return (MaterialAlertDialogBuilder)super.setNeutralButtonIcon(var1);
   }

   public MaterialAlertDialogBuilder setOnCancelListener(OnCancelListener var1) {
      return (MaterialAlertDialogBuilder)super.setOnCancelListener(var1);
   }

   public MaterialAlertDialogBuilder setOnDismissListener(OnDismissListener var1) {
      return (MaterialAlertDialogBuilder)super.setOnDismissListener(var1);
   }

   public MaterialAlertDialogBuilder setOnItemSelectedListener(OnItemSelectedListener var1) {
      return (MaterialAlertDialogBuilder)super.setOnItemSelectedListener(var1);
   }

   public MaterialAlertDialogBuilder setOnKeyListener(OnKeyListener var1) {
      return (MaterialAlertDialogBuilder)super.setOnKeyListener(var1);
   }

   public MaterialAlertDialogBuilder setPositiveButton(int var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setPositiveButton(var1, var2);
   }

   public MaterialAlertDialogBuilder setPositiveButton(CharSequence var1, OnClickListener var2) {
      return (MaterialAlertDialogBuilder)super.setPositiveButton(var1, var2);
   }

   public MaterialAlertDialogBuilder setPositiveButtonIcon(Drawable var1) {
      return (MaterialAlertDialogBuilder)super.setPositiveButtonIcon(var1);
   }

   public MaterialAlertDialogBuilder setSingleChoiceItems(int var1, int var2, OnClickListener var3) {
      return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(var1, var2, var3);
   }

   public MaterialAlertDialogBuilder setSingleChoiceItems(Cursor var1, int var2, String var3, OnClickListener var4) {
      return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(var1, var2, var3, var4);
   }

   public MaterialAlertDialogBuilder setSingleChoiceItems(ListAdapter var1, int var2, OnClickListener var3) {
      return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(var1, var2, var3);
   }

   public MaterialAlertDialogBuilder setSingleChoiceItems(CharSequence[] var1, int var2, OnClickListener var3) {
      return (MaterialAlertDialogBuilder)super.setSingleChoiceItems(var1, var2, var3);
   }

   public MaterialAlertDialogBuilder setTitle(int var1) {
      return (MaterialAlertDialogBuilder)super.setTitle(var1);
   }

   public MaterialAlertDialogBuilder setTitle(CharSequence var1) {
      return (MaterialAlertDialogBuilder)super.setTitle(var1);
   }

   public MaterialAlertDialogBuilder setView(int var1) {
      return (MaterialAlertDialogBuilder)super.setView(var1);
   }

   public MaterialAlertDialogBuilder setView(View var1) {
      return (MaterialAlertDialogBuilder)super.setView(var1);
   }
}
