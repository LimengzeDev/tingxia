package androidx.core.graphics.drawable

import android.graphics.Bitmap
import android.graphics.drawable.Icon
import android.net.Uri

public inline fun Bitmap.toAdaptiveIcon(): Icon {
   var var1: Icon = Icon.createWithAdaptiveBitmap(var0);
   return var1;
}

public inline fun Bitmap.toIcon(): Icon {
   var var1: Icon = Icon.createWithBitmap(var0);
   return var1;
}

public inline fun Uri.toIcon(): Icon {
   var var1: Icon = Icon.createWithContentUri(var0);
   return var1;
}

public inline fun ByteArray.toIcon(): Icon {
   var var1: Icon = Icon.createWithData(var0, 0, var0.length);
   return var1;
}

