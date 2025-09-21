package androidx.core.graphics

import android.graphics.Matrix

public fun rotationMatrix(degrees: Float, px: Float, py: Float): Matrix {
   var var3: Matrix = new Matrix();
   var3.setRotate(var0, var1, var2);
   return var3;
}

@JvmSynthetic
fun `rotationMatrix$default`(var0: Float, var1: Float, var2: Float, var3: Int, var4: Any): Matrix {
   if ((var3 and 2) != 0) {
      var1 = 0.0F;
   }

   if ((var3 and 4) != 0) {
      var2 = 0.0F;
   }

   return rotationMatrix(var0, var1, var2);
}

public fun scaleMatrix(sx: Float, sy: Float): Matrix {
   var var2: Matrix = new Matrix();
   var2.setScale(var0, var1);
   return var2;
}

@JvmSynthetic
fun `scaleMatrix$default`(var0: Float, var1: Float, var2: Int, var3: Any): Matrix {
   if ((var2 and 1) != 0) {
      var0 = 1.0F;
   }

   if ((var2 and 2) != 0) {
      var1 = 1.0F;
   }

   return scaleMatrix(var0, var1);
}

public inline operator fun Matrix.times(m: Matrix): Matrix {
   var0 = new Matrix(var0);
   var0.preConcat(var1);
   return var0;
}

public fun translationMatrix(tx: Float, ty: Float): Matrix {
   var var2: Matrix = new Matrix();
   var2.setTranslate(var0, var1);
   return var2;
}

@JvmSynthetic
fun `translationMatrix$default`(var0: Float, var1: Float, var2: Int, var3: Any): Matrix {
   if ((var2 and 1) != 0) {
      var0 = 0.0F;
   }

   if ((var2 and 2) != 0) {
      var1 = 0.0F;
   }

   return translationMatrix(var0, var1);
}

public inline fun Matrix.values(): FloatArray {
   var var1: FloatArray = new float[9];
   var0.getValues(var1);
   return var1;
}

