package androidx.core.graphics

import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.InlineMarker

public inline fun Canvas.withClip(left: Float, top: Float, right: Float, bottom: Float, block: (Canvas) -> Unit) {
   label13: {
      var var6: Int = var0.save();
      var0.clipRect(var1, var2, var3, var4);

      try {
         var5.invoke(var0);
      } catch (java.lang.Throwable var7) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var6);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var6);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withClip(left: Int, top: Int, right: Int, bottom: Int, block: (Canvas) -> Unit) {
   label13: {
      var var6: Int = var0.save();
      var0.clipRect(var1, var2, var3, var4);

      try {
         var5.invoke(var0);
      } catch (java.lang.Throwable var7) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var6);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var6);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withClip(clipPath: Path, block: (Canvas) -> Unit) {
   label13: {
      var var3: Int = var0.save();
      var0.clipPath(var1);

      try {
         var2.invoke(var0);
      } catch (java.lang.Throwable var4) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var3);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var3);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withClip(clipRect: Rect, block: (Canvas) -> Unit) {
   label13: {
      var var3: Int = var0.save();
      var0.clipRect(var1);

      try {
         var2.invoke(var0);
      } catch (java.lang.Throwable var4) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var3);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var3);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withClip(clipRect: RectF, block: (Canvas) -> Unit) {
   label13: {
      var var3: Int = var0.save();
      var0.clipRect(var1);

      try {
         var2.invoke(var0);
      } catch (java.lang.Throwable var4) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var3);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var3);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withMatrix(matrix: Matrix, block: (Canvas) -> Unit) {
   label13: {
      var var3: Int = var0.save();
      var0.concat(var1);

      try {
         var2.invoke(var0);
      } catch (java.lang.Throwable var4) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var3);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var3);
      InlineMarker.finallyEnd(1);
   }
}

@JvmSynthetic
fun `withMatrix$default`(var0: Canvas, var1: Matrix, var2: Function1, var3: Int, var4: Any) {
   label17: {
      if ((var3 and 1) != 0) {
         var1 = new Matrix();
      }

      var3 = var0.save();
      var0.concat(var1);

      try {
         var2.invoke(var0);
      } catch (java.lang.Throwable var5) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var3);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var3);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withRotation(degrees: Float, pivotX: Float, pivotY: Float, block: (Canvas) -> Unit) {
   label13: {
      var var5: Int = var0.save();
      var0.rotate(var1, var2, var3);

      try {
         var4.invoke(var0);
      } catch (java.lang.Throwable var6) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var5);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var5);
      InlineMarker.finallyEnd(1);
   }
}

@JvmSynthetic
fun `withRotation$default`(var0: Canvas, var1: Float, var2: Float, var3: Float, var4: Function1, var5: Int, var6: Any) {
   label25: {
      if ((var5 and 1) != 0) {
         var1 = 0.0F;
      }

      if ((var5 and 2) != 0) {
         var2 = 0.0F;
      }

      if ((var5 and 4) != 0) {
         var3 = 0.0F;
      }

      var5 = var0.save();
      var0.rotate(var1, var2, var3);

      try {
         var4.invoke(var0);
      } catch (java.lang.Throwable var7) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var5);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var5);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withSave(block: (Canvas) -> Unit) {
   label13: {
      var var2: Int = var0.save();

      try {
         var1.invoke(var0);
      } catch (java.lang.Throwable var3) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var2);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var2);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withScale(x: Float, y: Float, pivotX: Float, pivotY: Float, block: (Canvas) -> Unit) {
   label13: {
      var var6: Int = var0.save();
      var0.scale(var1, var2, var3, var4);

      try {
         var5.invoke(var0);
      } catch (java.lang.Throwable var7) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var6);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var6);
      InlineMarker.finallyEnd(1);
   }
}

@JvmSynthetic
fun `withScale$default`(var0: Canvas, var1: Float, var2: Float, var3: Float, var4: Float, var5: Function1, var6: Int, var7: Any) {
   label29: {
      if ((var6 and 1) != 0) {
         var1 = 1.0F;
      }

      if ((var6 and 2) != 0) {
         var2 = 1.0F;
      }

      if ((var6 and 4) != 0) {
         var3 = 0.0F;
      }

      if ((var6 and 8) != 0) {
         var4 = 0.0F;
      }

      var6 = var0.save();
      var0.scale(var1, var2, var3, var4);

      try {
         var5.invoke(var0);
      } catch (java.lang.Throwable var8) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var6);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var6);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withSkew(x: Float, y: Float, block: (Canvas) -> Unit) {
   label13: {
      var var4: Int = var0.save();
      var0.skew(var1, var2);

      try {
         var3.invoke(var0);
      } catch (java.lang.Throwable var5) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var4);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var4);
      InlineMarker.finallyEnd(1);
   }
}

@JvmSynthetic
fun `withSkew$default`(var0: Canvas, var1: Float, var2: Float, var3: Function1, var4: Int, var5: Any) {
   label21: {
      if ((var4 and 1) != 0) {
         var1 = 0.0F;
      }

      if ((var4 and 2) != 0) {
         var2 = 0.0F;
      }

      var4 = var0.save();
      var0.skew(var1, var2);

      try {
         var3.invoke(var0);
      } catch (java.lang.Throwable var6) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var4);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var4);
      InlineMarker.finallyEnd(1);
   }
}

public inline fun Canvas.withTranslation(x: Float, y: Float, block: (Canvas) -> Unit) {
   label13: {
      var var4: Int = var0.save();
      var0.translate(var1, var2);

      try {
         var3.invoke(var0);
      } catch (java.lang.Throwable var5) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var4);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var4);
      InlineMarker.finallyEnd(1);
   }
}

@JvmSynthetic
fun `withTranslation$default`(var0: Canvas, var1: Float, var2: Float, var3: Function1, var4: Int, var5: Any) {
   label21: {
      if ((var4 and 1) != 0) {
         var1 = 0.0F;
      }

      if ((var4 and 2) != 0) {
         var2 = 0.0F;
      }

      var4 = var0.save();
      var0.translate(var1, var2);

      try {
         var3.invoke(var0);
      } catch (java.lang.Throwable var6) {
         InlineMarker.finallyStart(1);
         var0.restoreToCount(var4);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.restoreToCount(var4);
      InlineMarker.finallyEnd(1);
   }
}

