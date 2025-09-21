package androidx.core.text

import android.text.Spanned
import android.text.Html.ImageGetter
import android.text.Html.TagHandler

public inline fun String.parseAsHtml(flags: Int, imageGetter: ImageGetter?, tagHandler: TagHandler?): Spanned {
   var var4: Spanned = HtmlCompat.fromHtml(var0, var1, var2, var3);
   return var4;
}

@JvmSynthetic
fun `parseAsHtml$default`(var0: java.lang.String, var1: Int, var2: ImageGetter, var3: TagHandler, var4: Int, var5: Any): Spanned {
   if ((var4 and 1) != 0) {
      var1 = 0;
   }

   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = null;
   }

   var var6: Spanned = HtmlCompat.fromHtml(var0, var1, var2, var3);
   return var6;
}

public inline fun Spanned.toHtml(option: Int): String {
   var var2: java.lang.String = HtmlCompat.toHtml(var0, var1);
   return var2;
}

@JvmSynthetic
fun `toHtml$default`(var0: Spanned, var1: Int, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 1) != 0) {
      var1 = 0;
   }

   var var4: java.lang.String = HtmlCompat.toHtml(var0, var1);
   return var4;
}

