package androidx.core.graphics.drawable

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable

public inline fun Bitmap.toDrawable(resources: Resources): BitmapDrawable {
   return new BitmapDrawable(var1, var0);
}

