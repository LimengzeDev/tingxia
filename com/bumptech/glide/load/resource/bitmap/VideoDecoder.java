package com.bumptech.glide.load.resource.bitmap;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

public class VideoDecoder<T> implements ResourceDecoder<T, Bitmap> {
   private static final VideoDecoder.MediaMetadataRetrieverFactory DEFAULT_FACTORY = new VideoDecoder.MediaMetadataRetrieverFactory();
   public static final long DEFAULT_FRAME = -1L;
   static final int DEFAULT_FRAME_OPTION = 2;
   public static final Option<Integer> FRAME_OPTION = Option.disk(
      "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption",
      2,
      new Option.CacheKeyUpdater<Integer>() {
         private final ByteBuffer buffer = ByteBuffer.allocate(4);

         public void update(byte[] param1, Integer param2, MessageDigest param3) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: aload 2
            // 01: ifnonnull 05
            // 04: return
            // 05: aload 3
            // 06: aload 1
            // 07: invokevirtual java/security/MessageDigest.update ([B)V
            // 0a: aload 0
            // 0b: getfield com/bumptech/glide/load/resource/bitmap/VideoDecoder$2.buffer Ljava/nio/ByteBuffer;
            // 0e: astore 1
            // 0f: aload 1
            // 10: monitorenter
            // 11: aload 0
            // 12: getfield com/bumptech/glide/load/resource/bitmap/VideoDecoder$2.buffer Ljava/nio/ByteBuffer;
            // 15: bipush 0
            // 16: invokevirtual java/nio/ByteBuffer.position (I)Ljava/nio/Buffer;
            // 19: pop
            // 1a: aload 3
            // 1b: aload 0
            // 1c: getfield com/bumptech/glide/load/resource/bitmap/VideoDecoder$2.buffer Ljava/nio/ByteBuffer;
            // 1f: aload 2
            // 20: invokevirtual java/lang/Integer.intValue ()I
            // 23: invokevirtual java/nio/ByteBuffer.putInt (I)Ljava/nio/ByteBuffer;
            // 26: invokevirtual java/nio/ByteBuffer.array ()[B
            // 29: invokevirtual java/security/MessageDigest.update ([B)V
            // 2c: aload 1
            // 2d: monitorexit
            // 2e: return
            // 2f: astore 2
            // 30: aload 1
            // 31: monitorexit
            // 32: aload 2
            // 33: athrow
         }
      }
   );
   private static final String TAG = "VideoDecoder";
   public static final Option<Long> TARGET_FRAME = Option.disk(
      "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame",
      -1L,
      new Option.CacheKeyUpdater<Long>() {
         private final ByteBuffer buffer = ByteBuffer.allocate(8);

         public void update(byte[] param1, Long param2, MessageDigest param3) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: aload 3
            // 01: aload 1
            // 02: invokevirtual java/security/MessageDigest.update ([B)V
            // 05: aload 0
            // 06: getfield com/bumptech/glide/load/resource/bitmap/VideoDecoder$1.buffer Ljava/nio/ByteBuffer;
            // 09: astore 1
            // 0a: aload 1
            // 0b: monitorenter
            // 0c: aload 0
            // 0d: getfield com/bumptech/glide/load/resource/bitmap/VideoDecoder$1.buffer Ljava/nio/ByteBuffer;
            // 10: bipush 0
            // 11: invokevirtual java/nio/ByteBuffer.position (I)Ljava/nio/Buffer;
            // 14: pop
            // 15: aload 3
            // 16: aload 0
            // 17: getfield com/bumptech/glide/load/resource/bitmap/VideoDecoder$1.buffer Ljava/nio/ByteBuffer;
            // 1a: aload 2
            // 1b: invokevirtual java/lang/Long.longValue ()J
            // 1e: invokevirtual java/nio/ByteBuffer.putLong (J)Ljava/nio/ByteBuffer;
            // 21: invokevirtual java/nio/ByteBuffer.array ()[B
            // 24: invokevirtual java/security/MessageDigest.update ([B)V
            // 27: aload 1
            // 28: monitorexit
            // 29: return
            // 2a: astore 2
            // 2b: aload 1
            // 2c: monitorexit
            // 2d: aload 2
            // 2e: athrow
         }
      }
   );
   private final BitmapPool bitmapPool;
   private final VideoDecoder.MediaMetadataRetrieverFactory factory;
   private final VideoDecoder.MediaMetadataRetrieverInitializer<T> initializer;

   VideoDecoder(BitmapPool var1, VideoDecoder.MediaMetadataRetrieverInitializer<T> var2) {
      this(var1, var2, DEFAULT_FACTORY);
   }

   VideoDecoder(BitmapPool var1, VideoDecoder.MediaMetadataRetrieverInitializer<T> var2, VideoDecoder.MediaMetadataRetrieverFactory var3) {
      this.bitmapPool = var1;
      this.initializer = var2;
      this.factory = var3;
   }

   public static ResourceDecoder<AssetFileDescriptor, Bitmap> asset(BitmapPool var0) {
      return new VideoDecoder<>(var0, new VideoDecoder.AssetFileDescriptorInitializer());
   }

   public static ResourceDecoder<ByteBuffer, Bitmap> byteBuffer(BitmapPool var0) {
      return new VideoDecoder<>(var0, new VideoDecoder.ByteBufferInitializer());
   }

   private static Bitmap decodeFrame(MediaMetadataRetriever var0, long var1, int var3, int var4, int var5, DownsampleStrategy var6) {
      Bitmap var8;
      if (VERSION.SDK_INT >= 27 && var4 != Integer.MIN_VALUE && var5 != Integer.MIN_VALUE && var6 != DownsampleStrategy.NONE) {
         var8 = decodeScaledFrame(var0, var1, var3, var4, var5, var6);
      } else {
         var8 = null;
      }

      Bitmap var7 = var8;
      if (var8 == null) {
         var7 = decodeOriginalFrame(var0, var1, var3);
      }

      if (var7 != null) {
         return var7;
      } else {
         throw new VideoDecoder.VideoDecoderException();
      }
   }

   private static Bitmap decodeOriginalFrame(MediaMetadataRetriever var0, long var1, int var3) {
      return var0.getFrameAtTime(var1, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Bitmap decodeScaledFrame(MediaMetadataRetriever var0, long var1, int var3, int var4, int var5, DownsampleStrategy var6) {
      Throwable var10000;
      label68: {
         int var8;
         int var11;
         int var12;
         try {
            var11 = Integer.parseInt(var0.extractMetadata(18));
            var8 = Integer.parseInt(var0.extractMetadata(19));
            var12 = Integer.parseInt(var0.extractMetadata(24));
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var10001 = false;
            break label68;
         }

         int var9;
         int var10;
         label59: {
            if (var12 != 90) {
               var10 = var11;
               var9 = var8;
               if (var12 != 270) {
                  break label59;
               }
            }

            var9 = var11;
            var10 = var8;
         }

         label61:
         try {
            float var7 = var6.getScaleFactor(var10, var9, var4, var5);
            return var0.getScaledFrameAtTime(var1, var3, Math.round((float)var10 * var7), Math.round(var7 * (float)var9));
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var20 = false;
            break label61;
         }
      }

      Throwable var19 = var10000;
      if (Log.isLoggable("VideoDecoder", 3)) {
         Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", var19);
      }

      return null;
   }

   public static ResourceDecoder<ParcelFileDescriptor, Bitmap> parcel(BitmapPool var0) {
      return new VideoDecoder<>(var0, new VideoDecoder.ParcelFileDescriptorInitializer());
   }

   @Override
   public Resource<Bitmap> decode(T var1, int var2, int var3, Options var4) throws IOException {
      long var5 = var4.get(TARGET_FRAME);
      if (var5 < 0L && var5 != -1L) {
         var1 = new StringBuilder();
         var1.append("Requested frame must be non-negative, or DEFAULT_FRAME, given: ");
         var1.append(var5);
         throw new IllegalArgumentException(var1.toString());
      } else {
         Integer var8 = var4.get(FRAME_OPTION);
         Integer var7 = var8;
         if (var8 == null) {
            var7 = 2;
         }

         DownsampleStrategy var14 = var4.get(DownsampleStrategy.OPTION);
         DownsampleStrategy var13 = var14;
         if (var14 == null) {
            var13 = DownsampleStrategy.DEFAULT;
         }

         MediaMetadataRetriever var15 = this.factory.build();

         try {
            this.initializer.initialize(var15, (T)var1);
            var1 = decodeFrame(var15, var5, var7, var2, var3, var13);
         } finally {
            var15.release();
         }

         return BitmapResource.obtain(var1, this.bitmapPool);
      }
   }

   @Override
   public boolean handles(T var1, Options var2) {
      return true;
   }

   private static final class AssetFileDescriptorInitializer implements VideoDecoder.MediaMetadataRetrieverInitializer<AssetFileDescriptor> {
      private AssetFileDescriptorInitializer() {
      }

      public void initialize(MediaMetadataRetriever var1, AssetFileDescriptor var2) {
         var1.setDataSource(var2.getFileDescriptor(), var2.getStartOffset(), var2.getLength());
      }
   }

   static final class ByteBufferInitializer implements VideoDecoder.MediaMetadataRetrieverInitializer<ByteBuffer> {
      public void initialize(MediaMetadataRetriever var1, ByteBuffer var2) {
         var1.setDataSource(new MediaDataSource(this, var2) {
            final VideoDecoder.ByteBufferInitializer this$0;
            final ByteBuffer val$data;

            {
               this.this$0 = var1;
               this.val$data = var2;
            }

            public void close() {
            }

            public long getSize() {
               return (long)this.val$data.limit();
            }

            public int readAt(long var1, byte[] var3, int var4, int var5) {
               if (var1 >= (long)this.val$data.limit()) {
                  return -1;
               } else {
                  ((Buffer)this.val$data).position((int)var1);
                  var5 = Math.min(var5, this.val$data.remaining());
                  this.val$data.get(var3, var4, var5);
                  return var5;
               }
            }
         });
      }
   }

   static class MediaMetadataRetrieverFactory {
      public MediaMetadataRetriever build() {
         return new MediaMetadataRetriever();
      }
   }

   interface MediaMetadataRetrieverInitializer<T> {
      void initialize(MediaMetadataRetriever var1, T var2);
   }

   static final class ParcelFileDescriptorInitializer implements VideoDecoder.MediaMetadataRetrieverInitializer<ParcelFileDescriptor> {
      public void initialize(MediaMetadataRetriever var1, ParcelFileDescriptor var2) {
         var1.setDataSource(var2.getFileDescriptor());
      }
   }

   private static final class VideoDecoderException extends RuntimeException {
      private static final long serialVersionUID = -2556382523004027815L;

      VideoDecoderException() {
         super(
            "MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details"
         );
      }
   }
}
