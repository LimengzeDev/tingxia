package androidx.core.graphics.drawable

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Rect
import android.graphics.Bitmap.Config
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable

public fun Drawable.toBitmap(width: Int, height: Int, config: Config?): Bitmap {
   if (var0 !is BitmapDrawable || var3 != null && (var0 as BitmapDrawable).getBitmap().getConfig() != var3) {
      var var8: Rect = var0.getBounds();
      var var5: Int = var8.left;
      var var6: Int = var8.top;
      var var4: Int = var8.right;
      var var7: Int = var8.bottom;
      var var13: Config = var3;
      if (var3 == null) {
         var13 = Config.ARGB_8888;
      }

      var var12: Bitmap = Bitmap.createBitmap(var1, var2, var13);
      var0.setBounds(0, 0, var1, var2);
      var0.draw(new Canvas(var12));
      var0.setBounds(var5, var6, var4, var7);
      return var12;
   } else {
      var var9: BitmapDrawable = var0 as BitmapDrawable;
      if (var1 == (var0 as BitmapDrawable).getBitmap().getWidth() && var2 == (var0 as BitmapDrawable).getBitmap().getHeight()) {
         var var11: Bitmap = var9.getBitmap();
         return var11;
      } else {
         var var10: Bitmap = Bitmap.createScaledBitmap(var9.getBitmap(), var1, var2, true);
         return var10;
      }
   }
}

@JvmSynthetic
fun `toBitmap$default`(var0: Drawable, var1: Int, var2: Int, var3: Config, var4: Int, var5: Any): Bitmap {
   if ((var4 and 1) != 0) {
      var1 = var0.getIntrinsicWidth();
   }

   if ((var4 and 2) != 0) {
      var2 = var0.getIntrinsicHeight();
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   return toBitmap(var0, var1, var2, var3);
}

public fun Drawable.updateBounds(left: Int, top: Int, right: Int, bottom: Int) {
   var0.setBounds(var1, var2, var3, var4);
}

@JvmSynthetic
fun `updateBounds$default`(var0: Drawable, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Any) {
   if ((var5 and 1) != 0) {
      var1 = var0.getBounds().left;
   }

   if ((var5 and 2) != 0) {
      var2 = var0.getBounds().top;
   }

   if ((var5 and 4) != 0) {
      var3 = var0.getBounds().right;
   }

   if ((var5 and 8) != 0) {
      var4 = var0.getBounds().bottom;
   }

   updateBounds(var0, var1, var2, var3, var4);
}

