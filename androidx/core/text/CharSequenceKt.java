package androidx.core.text

import android.text.TextUtils

public inline fun CharSequence.isDigitsOnly(): Boolean {
   return TextUtils.isDigitsOnly(var0);
}

public inline fun CharSequence.trimmedLength(): Int {
   return TextUtils.getTrimmedLength(var0);
}

