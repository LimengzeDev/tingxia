package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;

public class ToolbarUtils {
   private ToolbarUtils() {
   }

   public static ActionMenuItemView getActionMenuItemView(Toolbar var0, int var1) {
      ActionMenuView var4 = getActionMenuView(var0);
      if (var4 != null) {
         for (int var2 = 0; var2 < var4.getChildCount(); var2++) {
            View var3 = var4.getChildAt(var2);
            if (var3 instanceof ActionMenuItemView) {
               ActionMenuItemView var5 = (ActionMenuItemView)var3;
               if (var5.getItemData().getItemId() == var1) {
                  return var5;
               }
            }
         }
      }

      return null;
   }

   public static ActionMenuView getActionMenuView(Toolbar var0) {
      for (int var1 = 0; var1 < var0.getChildCount(); var1++) {
         View var2 = var0.getChildAt(var1);
         if (var2 instanceof ActionMenuView) {
            return (ActionMenuView)var2;
         }
      }

      return null;
   }

   public static ImageButton getNavigationIconButton(Toolbar var0) {
      Drawable var2 = var0.getNavigationIcon();
      if (var2 == null) {
         return null;
      } else {
         for (int var1 = 0; var1 < var0.getChildCount(); var1++) {
            View var3 = var0.getChildAt(var1);
            if (var3 instanceof ImageButton) {
               ImageButton var4 = (ImageButton)var3;
               if (var4.getDrawable() == var2) {
                  return var4;
               }
            }
         }

         return null;
      }
   }

   public static View getSecondaryActionMenuItemView(Toolbar var0) {
      ActionMenuView var1 = getActionMenuView(var0);
      return var1 != null && var1.getChildCount() > 1 ? var1.getChildAt(0) : null;
   }

   public static TextView getSubtitleTextView(Toolbar var0) {
      return getTextView(var0, var0.getSubtitle());
   }

   private static TextView getTextView(Toolbar var0, CharSequence var1) {
      for (int var2 = 0; var2 < var0.getChildCount(); var2++) {
         View var3 = var0.getChildAt(var2);
         if (var3 instanceof TextView) {
            TextView var4 = (TextView)var3;
            if (TextUtils.equals(var4.getText(), var1)) {
               return var4;
            }
         }
      }

      return null;
   }

   public static TextView getTitleTextView(Toolbar var0) {
      return getTextView(var0, var0.getTitle());
   }
}
