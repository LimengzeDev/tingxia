package androidx.core.graphics

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.ColorSpace
import android.graphics.Point
import android.graphics.PointF
import android.graphics.Bitmap.Config
import android.graphics.ColorSpace.Named

public inline fun Bitmap.applyCanvas(block: (Canvas) -> Unit): Bitmap {
   var1.invoke(new Canvas(var0));
   return var0;
}

public inline operator fun Bitmap.contains(p: Point): Boolean {
   var var2: Boolean;
   if (var1.x >= 0 && var1.x < var0.getWidth() && var1.y >= 0 && var1.y < var0.getHeight()) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline operator fun Bitmap.contains(p: PointF): Boolean {
   var var2: Boolean;
   if (var1.x >= 0.0F && var1.x < (float)var0.getWidth() && var1.y >= 0.0F && var1.y < (float)var0.getHeight()) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun createBitmap(width: Int, height: Int, config: Config): Bitmap {
   var var3: Bitmap = Bitmap.createBitmap(var0, var1, var2);
   return var3;
}

public inline fun createBitmap(width: Int, height: Int, config: Config, hasAlpha: Boolean, colorSpace: ColorSpace): Bitmap {
   var var5: Bitmap = Bitmap.createBitmap(var0, var1, var2, var3, var4);
   return var5;
}

@JvmSynthetic
fun `createBitmap$default`(var0: Int, var1: Int, var2: Config, var3: Int, var4: Any): Bitmap {
   if ((var3 and 4) != 0) {
      var2 = Config.ARGB_8888;
   }

   var var5: Bitmap = Bitmap.createBitmap(var0, var1, var2);
   return var5;
}

@JvmSynthetic
fun `createBitmap$default`(var0: Int, var1: Int, var2: Config, var3: Boolean, var4: ColorSpace, var5: Int, var6: Any): Bitmap {
   if ((var5 and 4) != 0) {
      var2 = Config.ARGB_8888;
   }

   if ((var5 and 8) != 0) {
      var3 = true;
   }

   if ((var5 and 16) != 0) {
      var4 = ColorSpace.get(Named.SRGB);
   }

   var var7: Bitmap = Bitmap.createBitmap(var0, var1, var2, var3, var4);
   return var7;
}

public inline operator fun Bitmap.get(x: Int, y: Int): Int {
   return var0.getPixel(var1, var2);
}

public inline fun Bitmap.scale(width: Int, height: Int, filter: Boolean): Bitmap {
   var0 = Bitmap.createScaledBitmap(var0, var1, var2, var3);
   return var0;
}

@JvmSynthetic
fun `scale$default`(var0: Bitmap, var1: Int, var2: Int, var3: Boolean, var4: Int, var5: Any): Bitmap {
   if ((var4 and 4) != 0) {
      var3 = true;
   }

   var0 = Bitmap.createScaledBitmap(var0, var1, var2, var3);
   return var0;
}

public inline operator fun Bitmap.set(x: Int, y: Int, color: Int) {
   var0.setPixel(var1, var2, var3);
}

