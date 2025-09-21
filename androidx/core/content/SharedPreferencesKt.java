package androidx.core.content

import android.content.SharedPreferences
import android.content.SharedPreferences.Editor
import kotlin.jvm.functions.Function1

public inline fun SharedPreferences.edit(commit: Boolean, action: (Editor) -> Unit) {
   var var3: Editor = var0.edit();
   var2.invoke(var3);
   if (var1) {
      var3.commit();
   } else {
      var3.apply();
   }
}

@JvmSynthetic
fun `edit$default`(var0: SharedPreferences, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   var var5: Editor = var0.edit();
   var2.invoke(var5);
   if (var1) {
      var5.commit();
   } else {
      var5.apply();
   }
}

