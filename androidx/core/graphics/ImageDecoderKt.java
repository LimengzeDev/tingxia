package androidx.core.graphics

import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.graphics.ImageDecoder.ImageInfo
import android.graphics.ImageDecoder.OnHeaderDecodedListener
import android.graphics.ImageDecoder.Source
import android.graphics.drawable.Drawable
import kotlin.jvm.functions.Function3

public inline fun Source.decodeBitmap(crossinline action: (ImageDecoder, ImageInfo, Source) -> Unit): Bitmap {
   var var2: Bitmap = ImageDecoder.decodeBitmap(var0, new OnHeaderDecodedListener(var1) {
      final Function3<ImageDecoder, ImageInfo, Source, Unit> $action;

      {
         this.$action = var1;
      }

      public final void onHeaderDecoded(ImageDecoder var1, ImageInfo var2, Source var3) {
         this.$action.invoke(var1, var2, var3);
      }
   });
   return var2;
}

public inline fun Source.decodeDrawable(crossinline action: (ImageDecoder, ImageInfo, Source) -> Unit): Drawable {
   var var2: Drawable = ImageDecoder.decodeDrawable(var0, new OnHeaderDecodedListener(var1) {
      final Function3<ImageDecoder, ImageInfo, Source, Unit> $action;

      {
         this.$action = var1;
      }

      public final void onHeaderDecoded(ImageDecoder var1, ImageInfo var2, Source var3) {
         this.$action.invoke(var1, var2, var3);
      }
   });
   return var2;
}

