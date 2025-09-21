package androidx.core.text

import android.text.Spannable
import android.text.SpannableString
import android.text.Spanned

public inline fun Spannable.clearSpans() {
   var var3: Spanned = var0 as Spanned;
   var var2: Int = (var0 as Spanned).length();
   var var1: Int = 0;
   var var5: Array<Any> = var3.getSpans(0, var2, Object.class);

   for (int var4 = var5.length; var1 < var4; var1++) {
      var0.removeSpan(var5[var1]);
   }
}

public inline operator fun Spannable.set(start: Int, end: Int, span: Any) {
   var0.setSpan(var3, var1, var2, 17);
}

public inline operator fun Spannable.set(range: IntRange, span: Any) {
   var0.setSpan(var2, var1.getStart(), var1.getEndInclusive(), 17);
}

public inline fun CharSequence.toSpannable(): Spannable {
   var var1: SpannableString = SpannableString.valueOf(var0);
   return var1 as Spannable;
}

