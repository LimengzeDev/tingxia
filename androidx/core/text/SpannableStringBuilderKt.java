package androidx.core.text

import android.text.SpannableStringBuilder
import android.text.SpannedString
import android.text.style.BackgroundColorSpan
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import android.text.style.StrikethroughSpan
import android.text.style.StyleSpan
import android.text.style.SubscriptSpan
import android.text.style.SuperscriptSpan
import android.text.style.UnderlineSpan

public inline fun SpannableStringBuilder.backgroundColor(color: Int, builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: BackgroundColorSpan = new BackgroundColorSpan(var1);
   var1 = var0.length();
   var2.invoke(var0);
   var0.setSpan(var3, var1, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.bold(builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: StyleSpan = new StyleSpan(1);
   var var2: Int = var0.length();
   var1.invoke(var0);
   var0.setSpan(var3, var2, var0.length(), 17);
   return var0;
}

public inline fun buildSpannedString(builderAction: (SpannableStringBuilder) -> Unit): SpannedString {
   var var1: SpannableStringBuilder = new SpannableStringBuilder();
   var0.invoke(var1);
   return new SpannedString(var1 as java.lang.CharSequence);
}

public inline fun SpannableStringBuilder.color(color: Int, builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: ForegroundColorSpan = new ForegroundColorSpan(var1);
   var1 = var0.length();
   var2.invoke(var0);
   var0.setSpan(var3, var1, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.inSpans(span: Any, builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: Int = var0.length();
   var2.invoke(var0);
   var0.setSpan(var1, var3, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.inSpans(vararg spans: Any, builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var4: Int = var0.length();
   var2.invoke(var0);
   var var5: Int = var1.length;
   var var3: Int = 0;

   while (var3 < var5) {
      var var6: Any = var1[var3];
      var3++;
      var0.setSpan(var6, var4, var0.length(), 17);
   }

   return var0;
}

public inline fun SpannableStringBuilder.italic(builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: StyleSpan = new StyleSpan(2);
   var var2: Int = var0.length();
   var1.invoke(var0);
   var0.setSpan(var3, var2, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.scale(proportion: Float, builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var4: RelativeSizeSpan = new RelativeSizeSpan(var1);
   var var3: Int = var0.length();
   var2.invoke(var0);
   var0.setSpan(var4, var3, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.strikeThrough(builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: StrikethroughSpan = new StrikethroughSpan();
   var var2: Int = var0.length();
   var1.invoke(var0);
   var0.setSpan(var3, var2, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.subscript(builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: SubscriptSpan = new SubscriptSpan();
   var var2: Int = var0.length();
   var1.invoke(var0);
   var0.setSpan(var3, var2, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.superscript(builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: SuperscriptSpan = new SuperscriptSpan();
   var var2: Int = var0.length();
   var1.invoke(var0);
   var0.setSpan(var3, var2, var0.length(), 17);
   return var0;
}

public inline fun SpannableStringBuilder.underline(builderAction: (SpannableStringBuilder) -> Unit): SpannableStringBuilder {
   var var3: UnderlineSpan = new UnderlineSpan();
   var var2: Int = var0.length();
   var1.invoke(var0);
   var0.setSpan(var3, var2, var0.length(), 17);
   return var0;
}

