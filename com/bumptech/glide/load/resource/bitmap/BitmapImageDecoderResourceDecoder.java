package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder.OnHeaderDecodedListener;
import android.graphics.ImageDecoder.Source;
import android.util.Log;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.resource.ImageDecoderResourceDecoder;
import java.io.IOException;

public final class BitmapImageDecoderResourceDecoder extends ImageDecoderResourceDecoder<Bitmap> {
   private static final String TAG = "BitmapImageDecoder";
   private final BitmapPool bitmapPool = new BitmapPoolAdapter();

   @Override
   protected Resource<Bitmap> decode(Source var1, int var2, int var3, OnHeaderDecodedListener var4) throws IOException {
      Bitmap var6 = ImageDecoder.decodeBitmap(var1, var4);
      if (Log.isLoggable("BitmapImageDecoder", 2)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Decoded [");
         var5.append(var6.getWidth());
         var5.append("x");
         var5.append(var6.getHeight());
         var5.append("] for [");
         var5.append(var2);
         var5.append("x");
         var5.append(var3);
         var5.append("]");
         Log.v("BitmapImageDecoder", var5.toString());
      }

      return new BitmapResource(var6, this.bitmapPool);
   }
}
