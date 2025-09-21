package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {
   private static final ByteBufferGifDecoder.GifDecoderFactory GIF_DECODER_FACTORY = new ByteBufferGifDecoder.GifDecoderFactory();
   private static final ByteBufferGifDecoder.GifHeaderParserPool PARSER_POOL = new ByteBufferGifDecoder.GifHeaderParserPool();
   private static final String TAG = "BufferGifDecoder";
   private final Context context;
   private final ByteBufferGifDecoder.GifDecoderFactory gifDecoderFactory;
   private final ByteBufferGifDecoder.GifHeaderParserPool parserPool;
   private final List<ImageHeaderParser> parsers;
   private final GifBitmapProvider provider;

   public ByteBufferGifDecoder(Context var1) {
      this(var1, Glide.get(var1).getRegistry().getImageHeaderParsers(), Glide.get(var1).getBitmapPool(), Glide.get(var1).getArrayPool());
   }

   public ByteBufferGifDecoder(Context var1, List<ImageHeaderParser> var2, BitmapPool var3, ArrayPool var4) {
      this(var1, var2, var3, var4, PARSER_POOL, GIF_DECODER_FACTORY);
   }

   ByteBufferGifDecoder(
      Context var1,
      List<ImageHeaderParser> var2,
      BitmapPool var3,
      ArrayPool var4,
      ByteBufferGifDecoder.GifHeaderParserPool var5,
      ByteBufferGifDecoder.GifDecoderFactory var6
   ) {
      this.context = var1.getApplicationContext();
      this.parsers = var2;
      this.gifDecoderFactory = var6;
      this.provider = new GifBitmapProvider(var3, var4);
      this.parserPool = var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private GifDrawableResource decode(ByteBuffer var1, int var2, int var3, GifHeaderParser var4, Options var5) {
      long var7 = LogTime.getLogTime();

      Throwable var10000;
      label297: {
         label299: {
            GifHeader var9;
            try {
               var9 = var4.parseHeader();
               if (var9.getNumFrames() <= 0 || var9.getStatus() != 0) {
                  break label299;
               }
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var10001 = false;
               break label297;
            }

            label283: {
               try {
                  if (var5.get(GifOptions.DECODE_FORMAT) == DecodeFormat.PREFER_RGB_565) {
                     var45 = Config.RGB_565;
                     break label283;
                  }
               } catch (Throwable var38) {
                  var10000 = var38;
                  boolean var51 = false;
                  break label297;
               }

               try {
                  var45 = Config.ARGB_8888;
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var52 = false;
                  break label297;
               }
            }

            try {
               int var6 = getSampleSize(var9, var2, var3);
               var40 = this.gifDecoderFactory.build(this.provider, var9, var1, var6);
               var40.setDefaultBitmapConfig(var45);
               var40.advance();
               var46 = var40.getNextFrame();
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var53 = false;
               break label297;
            }

            if (var46 == null) {
               if (Log.isLoggable("BufferGifDecoder", 2)) {
                  StringBuilder var43 = new StringBuilder();
                  var43.append("Decoded GIF from stream in ");
                  var43.append(LogTime.getElapsedMillis(var7));
                  Log.v("BufferGifDecoder", var43.toString());
               }

               return null;
            }

            try {
               UnitTransformation var49 = UnitTransformation.get();
               GifDrawable var50 = new GifDrawable(this.context, var40, var49, var2, var3, var46);
               var42 = new GifDrawableResource(var50);
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var54 = false;
               break label297;
            }

            if (Log.isLoggable("BufferGifDecoder", 2)) {
               StringBuilder var48 = new StringBuilder();
               var48.append("Decoded GIF from stream in ");
               var48.append(LogTime.getElapsedMillis(var7));
               Log.v("BufferGifDecoder", var48.toString());
            }

            return var42;
         }

         if (Log.isLoggable("BufferGifDecoder", 2)) {
            StringBuilder var44 = new StringBuilder();
            var44.append("Decoded GIF from stream in ");
            var44.append(LogTime.getElapsedMillis(var7));
            Log.v("BufferGifDecoder", var44.toString());
         }

         return null;
      }

      Throwable var47 = var10000;
      if (Log.isLoggable("BufferGifDecoder", 2)) {
         StringBuilder var41 = new StringBuilder();
         var41.append("Decoded GIF from stream in ");
         var41.append(LogTime.getElapsedMillis(var7));
         Log.v("BufferGifDecoder", var41.toString());
      }

      throw var47;
   }

   private static int getSampleSize(GifHeader var0, int var1, int var2) {
      int var3 = Math.min(var0.getHeight() / var2, var0.getWidth() / var1);
      if (var3 == 0) {
         var3 = 0;
      } else {
         var3 = Integer.highestOneBit(var3);
      }

      var3 = Math.max(1, var3);
      if (Log.isLoggable("BufferGifDecoder", 2) && var3 > 1) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Downsampling GIF, sampleSize: ");
         var4.append(var3);
         var4.append(", target dimens: [");
         var4.append(var1);
         var4.append("x");
         var4.append(var2);
         var4.append("], actual dimens: [");
         var4.append(var0.getWidth());
         var4.append("x");
         var4.append(var0.getHeight());
         var4.append("]");
         Log.v("BufferGifDecoder", var4.toString());
      }

      return var3;
   }

   public GifDrawableResource decode(ByteBuffer var1, int var2, int var3, Options var4) {
      GifHeaderParser var5 = this.parserPool.obtain(var1);

      try {
         var8 = this.decode(var1, var2, var3, var5, var4);
      } finally {
         this.parserPool.release(var5);
      }

      return var8;
   }

   public boolean handles(ByteBuffer var1, Options var2) throws IOException {
      boolean var3;
      if (!var2.get(GifOptions.DISABLE_ANIMATION) && ImageHeaderParserUtils.getType(this.parsers, var1) == ImageHeaderParser.ImageType.GIF) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   static class GifDecoderFactory {
      GifDecoder build(GifDecoder.BitmapProvider var1, GifHeader var2, ByteBuffer var3, int var4) {
         return new StandardGifDecoder(var1, var2, var3, var4);
      }
   }

   static class GifHeaderParserPool {
      private final Queue<GifHeaderParser> pool = Util.createQueue(0);

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      GifHeaderParser obtain(ByteBuffer var1) {
         synchronized (this){} // $VF: monitorenter 

         label82: {
            Throwable var10000;
            label86: {
               GifHeaderParser var3;
               try {
                  var3 = this.pool.poll();
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label86;
               }

               GifHeaderParser var2 = var3;
               if (var3 == null) {
                  try {
                     var2 = new GifHeaderParser();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var18 = false;
                     break label86;
                  }
               }

               label74:
               try {
                  var17 = var2.setData(var1);
                  break label82;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var19 = false;
                  break label74;
               }
            }

            Throwable var16 = var10000;
            // $VF: monitorexit
            throw var16;
         }

         // $VF: monitorexit
         return var17;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void release(GifHeaderParser var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            var1.clear();
            this.pool.offer(var1);
         } finally {
            // $VF: monitorexit
         }
      }
   }
}
