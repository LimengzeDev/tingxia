package androidx.core.graphics.drawable

import android.graphics.Color
import android.graphics.drawable.ColorDrawable

public inline fun Int.toDrawable(): ColorDrawable {
   return new ColorDrawable(var0);
}

public inline fun Color.toDrawable(): ColorDrawable {
   return new ColorDrawable(var0.toArgb());
}

