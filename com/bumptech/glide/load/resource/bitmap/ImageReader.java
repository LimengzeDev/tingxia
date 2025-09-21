package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

interface ImageReader {
   Bitmap decodeBitmap(Options var1) throws IOException;

   int getImageOrientation() throws IOException;

   ImageHeaderParser.ImageType getImageType() throws IOException;

   void stopGrowingBuffers();

   public static final class InputStreamImageReader implements ImageReader {
      private final ArrayPool byteArrayPool;
      private final InputStreamRewinder dataRewinder;
      private final List<ImageHeaderParser> parsers;

      InputStreamImageReader(InputStream var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.byteArrayPool = Preconditions.checkNotNull(var3);
         this.parsers = Preconditions.checkNotNull(var2);
         this.dataRewinder = new InputStreamRewinder(var1, var3);
      }

      @Override
      public Bitmap decodeBitmap(Options var1) throws IOException {
         return BitmapFactory.decodeStream(this.dataRewinder.rewindAndGet(), null, var1);
      }

      @Override
      public int getImageOrientation() throws IOException {
         return ImageHeaderParserUtils.getOrientation(this.parsers, this.dataRewinder.rewindAndGet(), this.byteArrayPool);
      }

      @Override
      public ImageHeaderParser.ImageType getImageType() throws IOException {
         return ImageHeaderParserUtils.getType(this.parsers, this.dataRewinder.rewindAndGet(), this.byteArrayPool);
      }

      @Override
      public void stopGrowingBuffers() {
         this.dataRewinder.fixMarkLimits();
      }
   }

   public static final class ParcelFileDescriptorImageReader implements ImageReader {
      private final ArrayPool byteArrayPool;
      private final ParcelFileDescriptorRewinder dataRewinder;
      private final List<ImageHeaderParser> parsers;

      ParcelFileDescriptorImageReader(ParcelFileDescriptor var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.byteArrayPool = Preconditions.checkNotNull(var3);
         this.parsers = Preconditions.checkNotNull(var2);
         this.dataRewinder = new ParcelFileDescriptorRewinder(var1);
      }

      @Override
      public Bitmap decodeBitmap(Options var1) throws IOException {
         return BitmapFactory.decodeFileDescriptor(this.dataRewinder.rewindAndGet().getFileDescriptor(), null, var1);
      }

      @Override
      public int getImageOrientation() throws IOException {
         return ImageHeaderParserUtils.getOrientation(this.parsers, this.dataRewinder, this.byteArrayPool);
      }

      @Override
      public ImageHeaderParser.ImageType getImageType() throws IOException {
         return ImageHeaderParserUtils.getType(this.parsers, this.dataRewinder, this.byteArrayPool);
      }

      @Override
      public void stopGrowingBuffers() {
      }
   }
}
