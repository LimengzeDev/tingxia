package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.CheckedTextView;
import java.lang.reflect.Field;

public final class CheckedTextViewCompat {
   private static final String TAG = "CheckedTextViewCompat";

   private CheckedTextViewCompat() {
   }

   public static Drawable getCheckMarkDrawable(CheckedTextView var0) {
      return VERSION.SDK_INT >= 16 ? CheckedTextViewCompat.Api16Impl.getCheckMarkDrawable(var0) : CheckedTextViewCompat.Api14Impl.getCheckMarkDrawable(var0);
   }

   public static ColorStateList getCheckMarkTintList(CheckedTextView var0) {
      if (VERSION.SDK_INT >= 21) {
         return CheckedTextViewCompat.Api21Impl.getCheckMarkTintList(var0);
      } else {
         return var0 instanceof TintableCheckedTextView ? ((TintableCheckedTextView)var0).getSupportCheckMarkTintList() : null;
      }
   }

   public static Mode getCheckMarkTintMode(CheckedTextView var0) {
      if (VERSION.SDK_INT >= 21) {
         return CheckedTextViewCompat.Api21Impl.getCheckMarkTintMode(var0);
      } else {
         return var0 instanceof TintableCheckedTextView ? ((TintableCheckedTextView)var0).getSupportCheckMarkTintMode() : null;
      }
   }

   public static void setCheckMarkTintList(CheckedTextView var0, ColorStateList var1) {
      if (VERSION.SDK_INT >= 21) {
         CheckedTextViewCompat.Api21Impl.setCheckMarkTintList(var0, var1);
      } else if (var0 instanceof TintableCheckedTextView) {
         ((TintableCheckedTextView)var0).setSupportCheckMarkTintList(var1);
      }
   }

   public static void setCheckMarkTintMode(CheckedTextView var0, Mode var1) {
      if (VERSION.SDK_INT >= 21) {
         CheckedTextViewCompat.Api21Impl.setCheckMarkTintMode(var0, var1);
      } else if (var0 instanceof TintableCheckedTextView) {
         ((TintableCheckedTextView)var0).setSupportCheckMarkTintMode(var1);
      }
   }

   private static class Api14Impl {
      private static Field sCheckMarkDrawableField;
      private static boolean sResolved;

      static Drawable getCheckMarkDrawable(CheckedTextView var0) {
         if (!sResolved) {
            try {
               Field var1 = CheckedTextView.class.getDeclaredField("mCheckMarkDrawable");
               sCheckMarkDrawableField = var1;
               var1.setAccessible(true);
            } catch (NoSuchFieldException var2) {
               Log.i("CheckedTextViewCompat", "Failed to retrieve mCheckMarkDrawable field", var2);
            }

            sResolved = true;
         }

         Field var4 = sCheckMarkDrawableField;
         if (var4 != null) {
            try {
               return (Drawable)var4.get(var0);
            } catch (IllegalAccessException var3) {
               Log.i("CheckedTextViewCompat", "Failed to get check mark drawable via reflection", var3);
               sCheckMarkDrawableField = null;
            }
         }

         return null;
      }
   }

   private static class Api16Impl {
      static Drawable getCheckMarkDrawable(CheckedTextView var0) {
         return var0.getCheckMarkDrawable();
      }
   }

   private static class Api21Impl {
      static ColorStateList getCheckMarkTintList(CheckedTextView var0) {
         return var0.getCheckMarkTintList();
      }

      static Mode getCheckMarkTintMode(CheckedTextView var0) {
         return var0.getCheckMarkTintMode();
      }

      static void setCheckMarkTintList(CheckedTextView var0, ColorStateList var1) {
         var0.setCheckMarkTintList(var1);
      }

      static void setCheckMarkTintMode(CheckedTextView var0, Mode var1) {
         var0.setCheckMarkTintMode(var1);
      }
   }
}
