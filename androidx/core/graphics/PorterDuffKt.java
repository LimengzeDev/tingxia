package androidx.core.graphics

import android.graphics.PorterDuffColorFilter
import android.graphics.PorterDuffXfermode
import android.graphics.PorterDuff.Mode

public inline fun Mode.toColorFilter(color: Int): PorterDuffColorFilter {
   return new PorterDuffColorFilter(var1, var0);
}

public inline fun Mode.toXfermode(): PorterDuffXfermode {
   return new PorterDuffXfermode(var0);
}

