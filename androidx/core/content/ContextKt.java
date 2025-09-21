package androidx.core.content

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics

@JvmSynthetic
public inline fun <reified T : Any> Context.getSystemService(): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)ContextCompat.getSystemService(var0, Object::class.java);
}

public inline fun Context.withStyledAttributes(resourceId: Int, attrs: IntArray, block: (TypedArray) -> Unit) {
   var var4: TypedArray = var0.obtainStyledAttributes(var1, var2);
   var3.invoke(var4);
   var4.recycle();
}

public inline fun Context.withStyledAttributes(set: AttributeSet?, attrs: IntArray, defStyleAttr: Int, defStyleRes: Int, block: (TypedArray) -> Unit) {
   var var6: TypedArray = var0.obtainStyledAttributes(var1, var2, var3, var4);
   var5.invoke(var6);
   var6.recycle();
}

@JvmSynthetic
fun `withStyledAttributes$default`(var0: Context, var1: AttributeSet, var2: IntArray, var3: Int, var4: Int, var5: Function1, var6: Int, var7: Any) {
   if ((var6 and 1) != 0) {
      var1 = null;
   }

   if ((var6 and 4) != 0) {
      var3 = 0;
   }

   if ((var6 and 8) != 0) {
      var4 = 0;
   }

   var var8: TypedArray = var0.obtainStyledAttributes(var1, var2, var3, var4);
   var5.invoke(var8);
   var8.recycle();
}

