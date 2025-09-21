package androidx.core.graphics

import android.graphics.Matrix
import android.graphics.Shader

public inline fun Shader.transform(block: (Matrix) -> Unit) {
   var var2: Matrix = new Matrix();
   var0.getLocalMatrix(var2);
   var1.invoke(var2);
   var0.setLocalMatrix(var2);
}

