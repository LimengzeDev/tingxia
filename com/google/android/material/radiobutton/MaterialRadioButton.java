package com.google.android.material.radiobutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialRadioButton extends AppCompatRadioButton {
   private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_CompoundButton_RadioButton;
   private static final int[][] ENABLED_CHECKED_STATES;
   private ColorStateList materialThemeColorsTintList;
   private boolean useMaterialThemeColors;

   static {
      int[] var0 = new int[]{16842910, -16842912};
      ENABLED_CHECKED_STATES = new int[][]{{16842910, 16842912}, var0, {-16842910, 16842912}, {-16842910, -16842912}};
   }

   public MaterialRadioButton(Context var1) {
      this(var1, null);
   }

   public MaterialRadioButton(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.radioButtonStyle);
   }

   public MaterialRadioButton(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      TypedArray var6 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialRadioButton, var3, var4);
      if (var6.hasValue(R.styleable.MaterialRadioButton_buttonTint)) {
         CompoundButtonCompat.setButtonTintList(this, MaterialResources.getColorStateList(var1, var6, R.styleable.MaterialRadioButton_buttonTint));
      }

      this.useMaterialThemeColors = var6.getBoolean(R.styleable.MaterialRadioButton_useMaterialThemeColors, false);
      var6.recycle();
   }

   private ColorStateList getMaterialThemeColorsTintList() {
      if (this.materialThemeColorsTintList == null) {
         int var2 = MaterialColors.getColor(this, R.attr.colorControlActivated);
         int var3 = MaterialColors.getColor(this, R.attr.colorOnSurface);
         int var1 = MaterialColors.getColor(this, R.attr.colorSurface);
         int[][] var4 = ENABLED_CHECKED_STATES;
         int[] var5 = new int[var4.length];
         var5[0] = MaterialColors.layer(var1, var2, 1.0F);
         var5[1] = MaterialColors.layer(var1, var3, 0.54F);
         var5[2] = MaterialColors.layer(var1, var3, 0.38F);
         var5[3] = MaterialColors.layer(var1, var3, 0.38F);
         this.materialThemeColorsTintList = new ColorStateList(var4, var5);
      }

      return this.materialThemeColorsTintList;
   }

   public boolean isUseMaterialThemeColors() {
      return this.useMaterialThemeColors;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.useMaterialThemeColors && CompoundButtonCompat.getButtonTintList(this) == null) {
         this.setUseMaterialThemeColors(true);
      }
   }

   public void setUseMaterialThemeColors(boolean var1) {
      this.useMaterialThemeColors = var1;
      if (var1) {
         CompoundButtonCompat.setButtonTintList(this, this.getMaterialThemeColorsTintList());
      } else {
         CompoundButtonCompat.setButtonTintList(this, null);
      }
   }
}
