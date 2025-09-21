package com.google.android.material.color;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;

public class MaterialColors {
   public static final float ALPHA_DISABLED = 0.38F;
   public static final float ALPHA_DISABLED_LOW = 0.12F;
   public static final float ALPHA_FULL = 1.0F;
   public static final float ALPHA_LOW = 0.32F;
   public static final float ALPHA_MEDIUM = 0.54F;
   private static final int TONE_ACCENT_CONTAINER_DARK = 20;
   private static final int TONE_ACCENT_CONTAINER_LIGHT = 90;
   private static final int TONE_ACCENT_DARK = 70;
   private static final int TONE_ACCENT_LIGHT = 40;
   private static final int TONE_ON_ACCENT_CONTAINER_DARK = 80;
   private static final int TONE_ON_ACCENT_CONTAINER_LIGHT = 10;
   private static final int TONE_ON_ACCENT_DARK = 10;
   private static final int TONE_ON_ACCENT_LIGHT = 100;

   private MaterialColors() {
   }

   public static int compositeARGBWithAlpha(int var0, int var1) {
      return androidx.core.graphics.ColorUtils.setAlphaComponent(var0, Color.alpha(var0) * var1 / 255);
   }

   public static int getColor(Context var0, int var1, int var2) {
      TypedValue var3 = MaterialAttributes.resolve(var0, var1);
      return var3 != null ? var3.data : var2;
   }

   public static int getColor(Context var0, int var1, String var2) {
      return MaterialAttributes.resolveOrThrow(var0, var1, var2);
   }

   public static int getColor(View var0, int var1) {
      return MaterialAttributes.resolveOrThrow(var0, var1);
   }

   public static int getColor(View var0, int var1, int var2) {
      return getColor(var0.getContext(), var1, var2);
   }

   private static int getColorRole(int var0, int var1) {
      Hct var2 = Hct.fromInt(var0);
      var2.setTone((float)var1);
      return var2.toInt();
   }

   public static ColorRoles getColorRoles(int var0, boolean var1) {
      ColorRoles var2;
      if (var1) {
         var2 = new ColorRoles(getColorRole(var0, 40), getColorRole(var0, 100), getColorRole(var0, 90), getColorRole(var0, 10));
      } else {
         var2 = new ColorRoles(getColorRole(var0, 70), getColorRole(var0, 10), getColorRole(var0, 20), getColorRole(var0, 80));
      }

      return var2;
   }

   public static ColorRoles getColorRoles(Context var0, int var1) {
      return getColorRoles(var1, MaterialAttributes.resolveBoolean(var0, R.attr.isLightTheme, true));
   }

   public static int harmonize(int var0, int var1) {
      return Blend.harmonize(var0, var1);
   }

   public static int harmonizeWithPrimary(Context var0, int var1) {
      return harmonize(var1, getColor(var0, R.attr.colorPrimary, MaterialColors.class.getCanonicalName()));
   }

   public static boolean isColorLight(int var0) {
      boolean var1;
      if (var0 != 0 && androidx.core.graphics.ColorUtils.calculateLuminance(var0) > 0.5) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static int layer(int var0, int var1) {
      return androidx.core.graphics.ColorUtils.compositeColors(var1, var0);
   }

   public static int layer(int var0, int var1, float var2) {
      return layer(var0, androidx.core.graphics.ColorUtils.setAlphaComponent(var1, Math.round((float)Color.alpha(var1) * var2)));
   }

   public static int layer(View var0, int var1, int var2) {
      return layer(var0, var1, var2, 1.0F);
   }

   public static int layer(View var0, int var1, int var2, float var3) {
      return layer(getColor(var0, var1), getColor(var0, var2), var3);
   }
}
