package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class ImageHeaderParserUtils {
   private static final int MARK_READ_LIMIT = 5242880;

   private ImageHeaderParserUtils() {
   }

   public static int getOrientation(List<ImageHeaderParser> var0, ParcelFileDescriptorRewinder var1, ArrayPool var2) throws IOException {
      return getOrientationInternal(
         var0,
         new ImageHeaderParserUtils.OrientationReader(var1, var2) {
            final ArrayPool val$byteArrayPool;
            final ParcelFileDescriptorRewinder val$parcelFileDescriptorRewinder;

            {
               this.val$parcelFileDescriptorRewinder = var1;
               this.val$byteArrayPool = var2;
            }

            // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public int getOrientation(ImageHeaderParser var1) throws IOException {
               Object var3 = null;
               boolean var14 = false /* VF: Semaphore variable */;

               RecyclableBufferedInputStream var4;
               try {
                  var14 = true;
                  FileInputStream var5 = new FileInputStream(this.val$parcelFileDescriptorRewinder.rewindAndGet().getFileDescriptor());
                  var4 = new RecyclableBufferedInputStream(var5, this.val$byteArrayPool);
                  var14 = false;
               } finally {
                  if (var14) {
                     if (var3 != null) {
                        try {
                           var3.close();
                        } catch (IOException var15) {
                        }
                     }

                     this.val$parcelFileDescriptorRewinder.rewindAndGet();
                  }
               }

               int var2;
               try {
                  var2 = var1.getOrientation(var4, this.val$byteArrayPool);
               } finally {
                  ;
               }

               try {
                  var4.close();
               } catch (IOException var16) {
               }

               this.val$parcelFileDescriptorRewinder.rewindAndGet();
               return var2;
            }
         }
      );
   }

   public static int getOrientation(List<ImageHeaderParser> var0, InputStream var1, ArrayPool var2) throws IOException {
      if (var1 == null) {
         return -1;
      } else {
         Object var3 = var1;
         if (!var1.markSupported()) {
            var3 = new RecyclableBufferedInputStream(var1, var2);
         }

         var3.mark(5242880);
         return getOrientationInternal(var0, new ImageHeaderParserUtils.OrientationReader((InputStream)var3, var2) {
            final ArrayPool val$byteArrayPool;
            final InputStream val$finalIs;

            {
               this.val$finalIs = var1;
               this.val$byteArrayPool = var2;
            }

            @Override
            public int getOrientation(ImageHeaderParser var1) throws IOException {
               int var2;
               try {
                  var2 = var1.getOrientation(this.val$finalIs, this.val$byteArrayPool);
               } finally {
                  this.val$finalIs.reset();
               }

               return var2;
            }
         });
      }
   }

   private static int getOrientationInternal(List<ImageHeaderParser> var0, ImageHeaderParserUtils.OrientationReader var1) throws IOException {
      int var3 = var0.size();

      for (int var2 = 0; var2 < var3; var2++) {
         int var4 = var1.getOrientation((ImageHeaderParser)var0.get(var2));
         if (var4 != -1) {
            return var4;
         }
      }

      return -1;
   }

   public static ImageHeaderParser.ImageType getType(List<ImageHeaderParser> var0, ParcelFileDescriptorRewinder var1, ArrayPool var2) throws IOException {
      return getTypeInternal(
         var0,
         new ImageHeaderParserUtils.TypeReader(var1, var2) {
            final ArrayPool val$byteArrayPool;
            final ParcelFileDescriptorRewinder val$parcelFileDescriptorRewinder;

            {
               this.val$parcelFileDescriptorRewinder = var1;
               this.val$byteArrayPool = var2;
            }

            // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public ImageHeaderParser.ImageType getType(ImageHeaderParser var1) throws IOException {
               Object var2 = null;
               boolean var13 = false /* VF: Semaphore variable */;

               RecyclableBufferedInputStream var3;
               try {
                  var13 = true;
                  FileInputStream var4 = new FileInputStream(this.val$parcelFileDescriptorRewinder.rewindAndGet().getFileDescriptor());
                  var3 = new RecyclableBufferedInputStream(var4, this.val$byteArrayPool);
                  var13 = false;
               } finally {
                  if (var13) {
                     if (var2 != null) {
                        try {
                           var2.close();
                        } catch (IOException var14) {
                        }
                     }

                     this.val$parcelFileDescriptorRewinder.rewindAndGet();
                  }
               }

               try {
                  var18 = var1.getType(var3);
               } finally {
                  ;
               }

               try {
                  var3.close();
               } catch (IOException var15) {
               }

               this.val$parcelFileDescriptorRewinder.rewindAndGet();
               return var18;
            }
         }
      );
   }

   public static ImageHeaderParser.ImageType getType(List<ImageHeaderParser> var0, InputStream var1, ArrayPool var2) throws IOException {
      if (var1 == null) {
         return ImageHeaderParser.ImageType.UNKNOWN;
      } else {
         Object var3 = var1;
         if (!var1.markSupported()) {
            var3 = new RecyclableBufferedInputStream(var1, var2);
         }

         var3.mark(5242880);
         return getTypeInternal(var0, new ImageHeaderParserUtils.TypeReader((InputStream)var3) {
            final InputStream val$finalIs;

            {
               this.val$finalIs = var1;
            }

            @Override
            public ImageHeaderParser.ImageType getType(ImageHeaderParser var1) throws IOException {
               try {
                  var4 = var1.getType(this.val$finalIs);
               } finally {
                  this.val$finalIs.reset();
               }

               return var4;
            }
         });
      }
   }

   public static ImageHeaderParser.ImageType getType(List<ImageHeaderParser> var0, ByteBuffer var1) throws IOException {
      return var1 == null ? ImageHeaderParser.ImageType.UNKNOWN : getTypeInternal(var0, new ImageHeaderParserUtils.TypeReader(var1) {
         final ByteBuffer val$buffer;

         {
            this.val$buffer = var1;
         }

         @Override
         public ImageHeaderParser.ImageType getType(ImageHeaderParser var1) throws IOException {
            return var1.getType(this.val$buffer);
         }
      });
   }

   private static ImageHeaderParser.ImageType getTypeInternal(List<ImageHeaderParser> var0, ImageHeaderParserUtils.TypeReader var1) throws IOException {
      int var3 = var0.size();

      for (int var2 = 0; var2 < var3; var2++) {
         ImageHeaderParser.ImageType var4 = var1.getType((ImageHeaderParser)var0.get(var2));
         if (var4 != ImageHeaderParser.ImageType.UNKNOWN) {
            return var4;
         }
      }

      return ImageHeaderParser.ImageType.UNKNOWN;
   }

   private interface OrientationReader {
      int getOrientation(ImageHeaderParser var1) throws IOException;
   }

   private interface TypeReader {
      ImageHeaderParser.ImageType getType(ImageHeaderParser var1) throws IOException;
   }
}
