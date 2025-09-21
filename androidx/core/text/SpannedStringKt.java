package androidx.core.text

import android.text.Spanned
import android.text.SpannedString
import kotlin.jvm.internal.Intrinsics

@JvmSynthetic
public inline fun <reified T : Any> Spanned.getSpans(start: Int, end: Int): Array<out T> {
   Intrinsics.reifiedOperationMarker(4, "T");
   var var3: Array<Any> = var0.getSpans(var1, var2, Object::class.java);
   return (T[])(var3 as Object[]);
}

@JvmSynthetic
fun `getSpans$default`(var0: Spanned, var1: Int, var2: Int, var3: Int, var4: Any): Array<Any> {
   if ((var3 and 1) != 0) {
      var1 = 0;
   }

   if ((var3 and 2) != 0) {
      var2 = var0.length();
   }

   Intrinsics.reifiedOperationMarker(4, "T");
   var var5: Array<Any> = var0.getSpans(var1, var2, Object::class.java);
   return var5;
}

public inline fun CharSequence.toSpanned(): Spanned {
   var var1: SpannedString = SpannedString.valueOf(var0);
   return var1 as Spanned;
}

