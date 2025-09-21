package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {
   private static final String TAG = "StreamGifDecoder";
   private final ArrayPool byteArrayPool;
   private final ResourceDecoder<ByteBuffer, GifDrawable> byteBufferDecoder;
   private final List<ImageHeaderParser> parsers;

   public StreamGifDecoder(List<ImageHeaderParser> var1, ResourceDecoder<ByteBuffer, GifDrawable> var2, ArrayPool var3) {
      this.parsers = var1;
      this.byteBufferDecoder = var2;
      this.byteArrayPool = var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static byte[] inputStreamToBytes(InputStream var0) {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(16384);

      IOException var10000;
      label38: {
         byte[] var2;
         try {
            var2 = new byte[16384];
         } catch (IOException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label38;
         }

         while (true) {
            int var1;
            try {
               var1 = var0.read(var2);
            } catch (IOException var5) {
               var10000 = var5;
               boolean var9 = false;
               break;
            }

            if (var1 == -1) {
               try {
                  var3.flush();
                  return var3.toByteArray();
               } catch (IOException var4) {
                  var10000 = var4;
                  boolean var11 = false;
                  break;
               }
            }

            try {
               var3.write(var2, 0, var1);
            } catch (IOException var6) {
               var10000 = var6;
               boolean var10 = false;
               break;
            }
         }
      }

      IOException var8 = var10000;
      if (Log.isLoggable("StreamGifDecoder", 5)) {
         Log.w("StreamGifDecoder", "Error reading data from stream", var8);
      }

      return null;
   }

   public Resource<GifDrawable> decode(InputStream var1, int var2, int var3, Options var4) throws IOException {
      byte[] var5 = inputStreamToBytes(var1);
      if (var5 == null) {
         return null;
      } else {
         ByteBuffer var6 = ByteBuffer.wrap(var5);
         return this.byteBufferDecoder.decode(var6, var2, var3, var4);
      }
   }

   public boolean handles(InputStream var1, Options var2) throws IOException {
      boolean var3;
      if (!var2.get(GifOptions.DISABLE_ANIMATION) && ImageHeaderParserUtils.getType(this.parsers, var1, this.byteArrayPool) == ImageHeaderParser.ImageType.GIF) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
