package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.graphics.ColorSpace.Named;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public final class Downsampler {
   public static final Option<Boolean> ALLOW_HARDWARE_CONFIG;
   public static final Option<DecodeFormat> DECODE_FORMAT = Option.memory(
      "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT
   );
   @Deprecated
   public static final Option<DownsampleStrategy> DOWNSAMPLE_STRATEGY = DownsampleStrategy.OPTION;
   private static final Downsampler.DecodeCallbacks EMPTY_CALLBACKS = new Downsampler.DecodeCallbacks() {
      @Override
      public void onDecodeComplete(BitmapPool var1, Bitmap var2) {
      }

      @Override
      public void onObtainBounds() {
      }
   };
   public static final Option<Boolean> FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS;
   private static final String ICO_MIME_TYPE = "image/x-ico";
   private static final Set<String> NO_DOWNSAMPLE_PRE_N_MIME_TYPES = Collections.unmodifiableSet(
      new HashSet<>(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico"))
   );
   private static final Queue<Options> OPTIONS_QUEUE = Util.createQueue(0);
   public static final Option<PreferredColorSpace> PREFERRED_COLOR_SPACE = Option.memory(
      "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", PreferredColorSpace.SRGB
   );
   static final String TAG = "Downsampler";
   private static final Set<ImageHeaderParser.ImageType> TYPES_THAT_USE_POOL_PRE_KITKAT = Collections.unmodifiableSet(
      EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG)
   );
   private static final String WBMP_MIME_TYPE = "image/vnd.wap.wbmp";
   private final BitmapPool bitmapPool;
   private final ArrayPool byteArrayPool;
   private final DisplayMetrics displayMetrics;
   private final HardwareConfigState hardwareConfigState = HardwareConfigState.getInstance();
   private final List<ImageHeaderParser> parsers;

   static {
      Boolean var0 = false;
      FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", var0);
      ALLOW_HARDWARE_CONFIG = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", var0);
   }

   public Downsampler(List<ImageHeaderParser> var1, DisplayMetrics var2, BitmapPool var3, ArrayPool var4) {
      this.parsers = var1;
      this.displayMetrics = Preconditions.checkNotNull(var2);
      this.bitmapPool = Preconditions.checkNotNull(var3);
      this.byteArrayPool = Preconditions.checkNotNull(var4);
   }

   private static int adjustTargetDensityForError(double var0) {
      int var3 = getDensityMultiplier(var0);
      int var2 = round((double)var3 * var0);
      return round(var0 / (double)((float)var2 / (float)var3) * (double)var2);
   }

   private void calculateConfig(ImageReader var1, DecodeFormat var2, boolean var3, boolean var4, Options var5, int var6, int var7) {
      if (!this.hardwareConfigState.setHardwareConfigIfAllowed(var6, var7, var5, var3, var4)) {
         if (var2 != DecodeFormat.PREFER_ARGB_8888 && VERSION.SDK_INT != 16) {
            var4 = false;

            try {
               var3 = var1.getImageType().hasAlpha();
            } catch (IOException var9) {
               var3 = var4;
               if (Log.isLoggable("Downsampler", 3)) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Cannot determine whether the image has alpha or not from header, format ");
                  var10.append(var2);
                  Log.d("Downsampler", var10.toString(), var9);
                  var3 = var4;
               }
            }

            Config var11;
            if (var3) {
               var11 = Config.ARGB_8888;
            } else {
               var11 = Config.RGB_565;
            }

            var5.inPreferredConfig = var11;
            if (var5.inPreferredConfig == Config.RGB_565) {
               var5.inDither = true;
            }
         } else {
            var5.inPreferredConfig = Config.ARGB_8888;
         }
      }
   }

   private static void calculateScaling(
      ImageHeaderParser.ImageType var0,
      ImageReader var1,
      Downsampler.DecodeCallbacks var2,
      BitmapPool var3,
      DownsampleStrategy var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      Options var10
   ) throws IOException {
      if (var6 > 0 && var7 > 0) {
         int var17;
         int var18;
         if (isRotationRequired(var5)) {
            var17 = var6;
            var18 = var7;
         } else {
            var18 = var6;
            var17 = var7;
         }

         float var15 = var4.getScaleFactor(var18, var17, var8, var9);
         if (var15 <= 0.0F) {
            StringBuilder var26 = new StringBuilder();
            var26.append("Cannot scale with factor: ");
            var26.append(var15);
            var26.append(" from: ");
            var26.append(var4);
            var26.append(", source: [");
            var26.append(var6);
            var26.append("x");
            var26.append(var7);
            var26.append("], target: [");
            var26.append(var8);
            var26.append("x");
            var26.append(var9);
            var26.append("]");
            throw new IllegalArgumentException(var26.toString());
         } else {
            DownsampleStrategy.SampleSizeRounding var23 = var4.getSampleSizeRounding(var18, var17, var8, var9);
            if (var23 != null) {
               float var14 = (float)var18;
               int var20 = round((double)(var15 * var14));
               float var13 = (float)var17;
               int var19 = round((double)(var15 * var13));
               var20 = var18 / var20;
               var19 = var17 / var19;
               if (var23 == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                  var19 = Math.max(var20, var19);
               } else {
                  var19 = Math.min(var20, var19);
               }

               if (VERSION.SDK_INT <= 23 && NO_DOWNSAMPLE_PRE_N_MIME_TYPES.contains(var10.outMimeType)) {
                  var19 = 1;
               } else {
                  var20 = Math.max(1, Integer.highestOneBit(var19));
                  var19 = var20;
                  if (var23 == DownsampleStrategy.SampleSizeRounding.MEMORY) {
                     var19 = var20;
                     if ((float)var20 < 1.0F / var15) {
                        var19 = var20 << 1;
                     }
                  }
               }

               var10.inSampleSize = var19;
               if (var0 == ImageHeaderParser.ImageType.JPEG) {
                  float var16 = (float)Math.min(var19, 8);
                  int var21 = (int)Math.ceil((double)(var14 / var16));
                  var20 = (int)Math.ceil((double)(var13 / var16));
                  int var22 = var19 / 8;
                  var17 = var20;
                  var18 = var21;
                  if (var22 > 0) {
                     var18 = var21 / var22;
                     var17 = var20 / var22;
                  }
               } else {
                  label104: {
                     double var11;
                     if (var0 != ImageHeaderParser.ImageType.PNG && var0 != ImageHeaderParser.ImageType.PNG_A) {
                        if (var0 != ImageHeaderParser.ImageType.WEBP && var0 != ImageHeaderParser.ImageType.WEBP_A) {
                           if (var18 % var19 == 0 && var17 % var19 == 0) {
                              var18 /= var19;
                              var17 /= var19;
                           } else {
                              int[] var24 = getDimensions(var1, var10, var2, var3);
                              var18 = var24[0];
                              var17 = var24[1];
                           }
                           break label104;
                        }

                        if (VERSION.SDK_INT >= 24) {
                           float var31 = (float)var19;
                           var18 = Math.round(var14 / var31);
                           var17 = Math.round(var13 / var31);
                           break label104;
                        }

                        float var30 = (float)var19;
                        var18 = (int)Math.floor((double)(var14 / var30));
                        var11 = Math.floor((double)(var13 / var30));
                     } else {
                        float var29 = (float)var19;
                        var18 = (int)Math.floor((double)(var14 / var29));
                        var11 = Math.floor((double)(var13 / var29));
                     }

                     var17 = (int)var11;
                  }
               }

               double var28 = (double)var4.getScaleFactor(var18, var17, var8, var9);
               if (VERSION.SDK_INT >= 19) {
                  var10.inTargetDensity = adjustTargetDensityForError(var28);
                  var10.inDensity = getDensityMultiplier(var28);
               }

               if (isScaling(var10)) {
                  var10.inScaled = true;
               } else {
                  var10.inTargetDensity = 0;
                  var10.inDensity = 0;
               }

               if (Log.isLoggable("Downsampler", 2)) {
                  StringBuilder var25 = new StringBuilder();
                  var25.append("Calculate scaling, source: [");
                  var25.append(var6);
                  var25.append("x");
                  var25.append(var7);
                  var25.append("], degreesToRotate: ");
                  var25.append(var5);
                  var25.append(", target: [");
                  var25.append(var8);
                  var25.append("x");
                  var25.append(var9);
                  var25.append("], power of two scaled: [");
                  var25.append(var18);
                  var25.append("x");
                  var25.append(var17);
                  var25.append("], exact scale factor: ");
                  var25.append(var15);
                  var25.append(", power of 2 sample size: ");
                  var25.append(var19);
                  var25.append(", adjusted scale factor: ");
                  var25.append(var28);
                  var25.append(", target density: ");
                  var25.append(var10.inTargetDensity);
                  var25.append(", density: ");
                  var25.append(var10.inDensity);
                  Log.v("Downsampler", var25.toString());
               }
            } else {
               throw new IllegalArgumentException("Cannot round with null rounding");
            }
         }
      } else {
         if (Log.isLoggable("Downsampler", 3)) {
            StringBuilder var27 = new StringBuilder();
            var27.append("Unable to determine dimensions for: ");
            var27.append(var0);
            var27.append(" with target [");
            var27.append(var8);
            var27.append("x");
            var27.append(var9);
            var27.append("]");
            Log.d("Downsampler", var27.toString());
         }
      }
   }

   private Resource<Bitmap> decode(ImageReader var1, int var2, int var3, com.bumptech.glide.load.Options var4, Downsampler.DecodeCallbacks var5) throws IOException {
      byte[] var8 = this.byteArrayPool.get(65536, byte[].class);
      Options var9 = getDefaultOptions();
      var9.inTempStorage = var8;
      DecodeFormat var12 = var4.get(DECODE_FORMAT);
      PreferredColorSpace var13 = var4.get(PREFERRED_COLOR_SPACE);
      DownsampleStrategy var10 = var4.get(DownsampleStrategy.OPTION);
      boolean var7 = var4.get(FIX_BITMAP_SIZE_TO_REQUESTED_DIMENSIONS);
      Option var11 = ALLOW_HARDWARE_CONFIG;
      boolean var6;
      if (var4.get(var11) != null && var4.<Boolean>get(var11)) {
         var6 = true;
      } else {
         var6 = false;
      }

      try {
         var16 = BitmapResource.obtain(this.decodeFromWrappedStreams(var1, var9, var10, var12, var13, var6, var2, var3, var7, var5), this.bitmapPool);
      } finally {
         releaseOptions(var9);
         this.byteArrayPool.put(var8);
      }

      return var16;
   }

   private Bitmap decodeFromWrappedStreams(
      ImageReader var1,
      Options var2,
      DownsampleStrategy var3,
      DecodeFormat var4,
      PreferredColorSpace var5,
      boolean var6,
      int var7,
      int var8,
      boolean var9,
      Downsampler.DecodeCallbacks var10
   ) throws IOException {
      long var24 = LogTime.getLogTime();
      int[] var26 = getDimensions(var1, var2, var10, this.bitmapPool);
      boolean var19 = false;
      int var17 = var26[0];
      int var16 = var26[1];
      String var38 = var2.outMimeType;
      if (var17 == -1 || var16 == -1) {
         var6 = false;
      }

      int var21 = var1.getImageOrientation();
      int var18 = TransformationUtils.getExifOrientationDegrees(var21);
      boolean var23 = TransformationUtils.isExifOrientationRequired(var21);
      int var14;
      if (var7 == Integer.MIN_VALUE) {
         if (isRotationRequired(var18)) {
            var14 = var16;
         } else {
            var14 = var17;
         }
      } else {
         var14 = var7;
      }

      int var15;
      if (var8 == Integer.MIN_VALUE) {
         if (isRotationRequired(var18)) {
            var15 = var17;
         } else {
            var15 = var16;
         }
      } else {
         var15 = var8;
      }

      ImageHeaderParser.ImageType var27 = var1.getImageType();
      calculateScaling(var27, var1, var10, this.bitmapPool, var3, var18, var17, var16, var14, var15, var2);
      this.calculateConfig(var1, var4, var6, var23, var2, var14, var15);
      boolean var36;
      if (VERSION.SDK_INT >= 19) {
         var36 = 1;
      } else {
         var36 = 0;
      }

      if ((var2.inSampleSize == 1 || var36) && this.shouldUsePool(var27)) {
         if (var17 < 0 || var16 < 0 || !var9 || !var36) {
            float var11;
            if (isScaling(var2)) {
               var11 = (float)var2.inTargetDensity / (float)var2.inDensity;
            } else {
               var11 = 1.0F;
            }

            int var22 = var2.inSampleSize;
            float var12 = (float)var17;
            float var13 = (float)var22;
            var15 = (int)Math.ceil((double)(var12 / var13));
            var14 = (int)Math.ceil((double)((float)var16 / var13));
            var36 = Math.round((float)var15 * var11);
            int var20 = Math.round((float)var14 * var11);
            var14 = var36;
            var15 = var20;
            if (Log.isLoggable("Downsampler", 2)) {
               StringBuilder var30 = new StringBuilder();
               var30.append("Calculated target [");
               var30.append(var36);
               var30.append("x");
               var30.append(var20);
               var30.append("] for source [");
               var30.append(var17);
               var30.append("x");
               var30.append(var16);
               var30.append("], sampleSize: ");
               var30.append(var22);
               var30.append(", targetDensity: ");
               var30.append(var2.inTargetDensity);
               var30.append(", density: ");
               var30.append(var2.inDensity);
               var30.append(", density multiplier: ");
               var30.append(var11);
               Log.v("Downsampler", var30.toString());
               var15 = var20;
               var14 = var36;
            }
         }

         if (var14 > 0 && var15 > 0) {
            setInBitmap(var2, this.bitmapPool, var14, var15);
         }
      }

      if (VERSION.SDK_INT >= 28) {
         boolean var34 = var19;
         if (var5 == PreferredColorSpace.DISPLAY_P3) {
            var34 = var19;
            if (var2.outColorSpace != null) {
               var34 = var19;
               if (var2.outColorSpace.isWideGamut()) {
                  var34 = true;
               }
            }
         }

         Named var31;
         if (var34) {
            var31 = Named.DISPLAY_P3;
         } else {
            var31 = Named.SRGB;
         }

         var2.inPreferredColorSpace = ColorSpace.get(var31);
      } else if (VERSION.SDK_INT >= 26) {
         var2.inPreferredColorSpace = ColorSpace.get(Named.SRGB);
      }

      Bitmap var32 = decodeStream(var1, var2, var10, this.bitmapPool);
      var10.onDecodeComplete(this.bitmapPool, var32);
      if (Log.isLoggable("Downsampler", 2)) {
         logDecode(var17, var16, var38, var2, var32, var7, var8, var24);
      }

      Bitmap var28 = null;
      if (var32 != null) {
         var32.setDensity(this.displayMetrics.densityDpi);
         Bitmap var29 = TransformationUtils.rotateImageExif(this.bitmapPool, var32, var21);
         var28 = var29;
         if (!var32.equals(var29)) {
            this.bitmapPool.put(var32);
            var28 = var29;
         }
      }

      return var28;
   }

   private static Bitmap decodeStream(ImageReader param0, Options param1, Downsampler.DecodeCallbacks param2, BitmapPool param3) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: getfield android/graphics/BitmapFactory$Options.inJustDecodeBounds Z
      // 04: ifne 13
      // 07: aload 2
      // 08: invokeinterface com/bumptech/glide/load/resource/bitmap/Downsampler$DecodeCallbacks.onObtainBounds ()V 1
      // 0d: aload 0
      // 0e: invokeinterface com/bumptech/glide/load/resource/bitmap/ImageReader.stopGrowingBuffers ()V 1
      // 13: aload 1
      // 14: getfield android/graphics/BitmapFactory$Options.outWidth I
      // 17: istore 4
      // 19: aload 1
      // 1a: getfield android/graphics/BitmapFactory$Options.outHeight I
      // 1d: istore 5
      // 1f: aload 1
      // 20: getfield android/graphics/BitmapFactory$Options.outMimeType Ljava/lang/String;
      // 23: astore 6
      // 25: invokestatic com/bumptech/glide/load/resource/bitmap/TransformationUtils.getBitmapDrawableLock ()Ljava/util/concurrent/locks/Lock;
      // 28: invokeinterface java/util/concurrent/locks/Lock.lock ()V 1
      // 2d: aload 0
      // 2e: aload 1
      // 2f: invokeinterface com/bumptech/glide/load/resource/bitmap/ImageReader.decodeBitmap (Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap; 2
      // 34: astore 7
      // 36: invokestatic com/bumptech/glide/load/resource/bitmap/TransformationUtils.getBitmapDrawableLock ()Ljava/util/concurrent/locks/Lock;
      // 39: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 3e: aload 7
      // 40: areturn
      // 41: astore 0
      // 42: goto 9c
      // 45: astore 7
      // 47: aload 7
      // 49: iload 4
      // 4b: iload 5
      // 4d: aload 6
      // 4f: aload 1
      // 50: invokestatic com/bumptech/glide/load/resource/bitmap/Downsampler.newIoExceptionForInBitmapAssertion (Ljava/lang/IllegalArgumentException;IILjava/lang/String;Landroid/graphics/BitmapFactory$Options;)Ljava/io/IOException;
      // 53: astore 6
      // 55: ldc "Downsampler"
      // 57: bipush 3
      // 58: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 5b: ifeq 69
      // 5e: ldc "Downsampler"
      // 60: ldc_w "Failed to decode with inBitmap, trying again without Bitmap re-use"
      // 63: aload 6
      // 65: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 68: pop
      // 69: aload 1
      // 6a: getfield android/graphics/BitmapFactory$Options.inBitmap Landroid/graphics/Bitmap;
      // 6d: astore 7
      // 6f: aload 7
      // 71: ifnull 99
      // 74: aload 3
      // 75: aload 1
      // 76: getfield android/graphics/BitmapFactory$Options.inBitmap Landroid/graphics/Bitmap;
      // 79: invokeinterface com/bumptech/glide/load/engine/bitmap_recycle/BitmapPool.put (Landroid/graphics/Bitmap;)V 2
      // 7e: aload 1
      // 7f: aconst_null
      // 80: putfield android/graphics/BitmapFactory$Options.inBitmap Landroid/graphics/Bitmap;
      // 83: aload 0
      // 84: aload 1
      // 85: aload 2
      // 86: aload 3
      // 87: invokestatic com/bumptech/glide/load/resource/bitmap/Downsampler.decodeStream (Lcom/bumptech/glide/load/resource/bitmap/ImageReader;Landroid/graphics/BitmapFactory$Options;Lcom/bumptech/glide/load/resource/bitmap/Downsampler$DecodeCallbacks;Lcom/bumptech/glide/load/engine/bitmap_recycle/BitmapPool;)Landroid/graphics/Bitmap;
      // 8a: astore 0
      // 8b: invokestatic com/bumptech/glide/load/resource/bitmap/TransformationUtils.getBitmapDrawableLock ()Ljava/util/concurrent/locks/Lock;
      // 8e: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // 93: aload 0
      // 94: areturn
      // 95: astore 0
      // 96: aload 6
      // 98: athrow
      // 99: aload 6
      // 9b: athrow
      // 9c: invokestatic com/bumptech/glide/load/resource/bitmap/TransformationUtils.getBitmapDrawableLock ()Ljava/util/concurrent/locks/Lock;
      // 9f: invokeinterface java/util/concurrent/locks/Lock.unlock ()V 1
      // a4: aload 0
      // a5: athrow
   }

   private static String getBitmapString(Bitmap var0) {
      if (var0 == null) {
         return null;
      } else {
         String var3;
         if (VERSION.SDK_INT >= 19) {
            StringBuilder var1 = new StringBuilder();
            var1.append(" (");
            var1.append(var0.getAllocationByteCount());
            var1.append(")");
            var3 = var1.toString();
         } else {
            var3 = "";
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("[");
         var2.append(var0.getWidth());
         var2.append("x");
         var2.append(var0.getHeight());
         var2.append("] ");
         var2.append(var0.getConfig());
         var2.append(var3);
         return var2.toString();
      }
   }

   private static Options getDefaultOptions() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/bumptech/glide/load/resource/bitmap/Downsampler
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: getstatic com/bumptech/glide/load/resource/bitmap/Downsampler.OPTIONS_QUEUE Ljava/util/Queue;
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: aload 0
      // 0c: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 11: checkcast android/graphics/BitmapFactory$Options
      // 14: astore 1
      // 15: aload 0
      // 16: monitorexit
      // 17: aload 1
      // 18: astore 0
      // 19: aload 1
      // 1a: ifnonnull 29
      // 1d: new android/graphics/BitmapFactory$Options
      // 20: astore 0
      // 21: aload 0
      // 22: invokespecial android/graphics/BitmapFactory$Options.<init> ()V
      // 25: aload 0
      // 26: invokestatic com/bumptech/glide/load/resource/bitmap/Downsampler.resetOptions (Landroid/graphics/BitmapFactory$Options;)V
      // 29: aload 2
      // 2a: monitorexit
      // 2b: aload 0
      // 2c: areturn
      // 2d: astore 1
      // 2e: aload 0
      // 2f: monitorexit
      // 30: aload 1
      // 31: athrow
      // 32: astore 0
      // 33: aload 2
      // 34: monitorexit
      // 35: aload 0
      // 36: athrow
   }

   private static int getDensityMultiplier(double var0) {
      if (!(var0 <= 1.0)) {
         var0 = 1.0 / var0;
      }

      return (int)Math.round(var0 * 2.147483647E9);
   }

   private static int[] getDimensions(ImageReader var0, Options var1, Downsampler.DecodeCallbacks var2, BitmapPool var3) throws IOException {
      var1.inJustDecodeBounds = true;
      decodeStream(var0, var1, var2, var3);
      var1.inJustDecodeBounds = false;
      return new int[]{var1.outWidth, var1.outHeight};
   }

   private static String getInBitmapString(Options var0) {
      return getBitmapString(var0.inBitmap);
   }

   private static boolean isRotationRequired(int var0) {
      boolean var1;
      if (var0 != 90 && var0 != 270) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isScaling(Options var0) {
      boolean var1;
      if (var0.inTargetDensity > 0 && var0.inDensity > 0 && var0.inTargetDensity != var0.inDensity) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void logDecode(int var0, int var1, String var2, Options var3, Bitmap var4, int var5, int var6, long var7) {
      StringBuilder var9 = new StringBuilder();
      var9.append("Decoded ");
      var9.append(getBitmapString(var4));
      var9.append(" from [");
      var9.append(var0);
      var9.append("x");
      var9.append(var1);
      var9.append("] ");
      var9.append(var2);
      var9.append(" with inBitmap ");
      var9.append(getInBitmapString(var3));
      var9.append(" for [");
      var9.append(var5);
      var9.append("x");
      var9.append(var6);
      var9.append("], sample size: ");
      var9.append(var3.inSampleSize);
      var9.append(", density: ");
      var9.append(var3.inDensity);
      var9.append(", target density: ");
      var9.append(var3.inTargetDensity);
      var9.append(", thread: ");
      var9.append(Thread.currentThread().getName());
      var9.append(", duration: ");
      var9.append(LogTime.getElapsedMillis(var7));
      Log.v("Downsampler", var9.toString());
   }

   private static IOException newIoExceptionForInBitmapAssertion(IllegalArgumentException var0, int var1, int var2, String var3, Options var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("Exception decoding bitmap, outWidth: ");
      var5.append(var1);
      var5.append(", outHeight: ");
      var5.append(var2);
      var5.append(", outMimeType: ");
      var5.append(var3);
      var5.append(", inBitmap: ");
      var5.append(getInBitmapString(var4));
      return new IOException(var5.toString(), var0);
   }

   private static void releaseOptions(Options param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic com/bumptech/glide/load/resource/bitmap/Downsampler.resetOptions (Landroid/graphics/BitmapFactory$Options;)V
      // 04: getstatic com/bumptech/glide/load/resource/bitmap/Downsampler.OPTIONS_QUEUE Ljava/util/Queue;
      // 07: astore 1
      // 08: aload 1
      // 09: monitorenter
      // 0a: aload 1
      // 0b: aload 0
      // 0c: invokeinterface java/util/Queue.offer (Ljava/lang/Object;)Z 2
      // 11: pop
      // 12: aload 1
      // 13: monitorexit
      // 14: return
      // 15: astore 0
      // 16: aload 1
      // 17: monitorexit
      // 18: aload 0
      // 19: athrow
   }

   private static void resetOptions(Options var0) {
      var0.inTempStorage = null;
      var0.inDither = false;
      var0.inScaled = false;
      var0.inSampleSize = 1;
      var0.inPreferredConfig = null;
      var0.inJustDecodeBounds = false;
      var0.inDensity = 0;
      var0.inTargetDensity = 0;
      if (VERSION.SDK_INT >= 26) {
         var0.inPreferredColorSpace = null;
         var0.outColorSpace = null;
         var0.outConfig = null;
      }

      var0.outWidth = 0;
      var0.outHeight = 0;
      var0.outMimeType = null;
      var0.inBitmap = null;
      var0.inMutable = true;
   }

   private static int round(double var0) {
      return (int)(var0 + 0.5);
   }

   private static void setInBitmap(Options var0, BitmapPool var1, int var2, int var3) {
      Config var4;
      if (VERSION.SDK_INT >= 26) {
         if (var0.inPreferredConfig == Config.HARDWARE) {
            return;
         }

         var4 = var0.outConfig;
      } else {
         var4 = null;
      }

      Config var5 = var4;
      if (var4 == null) {
         var5 = var0.inPreferredConfig;
      }

      var0.inBitmap = var1.getDirty(var2, var3, var5);
   }

   private boolean shouldUsePool(ImageHeaderParser.ImageType var1) {
      return VERSION.SDK_INT >= 19 ? true : TYPES_THAT_USE_POOL_PRE_KITKAT.contains(var1);
   }

   public Resource<Bitmap> decode(ParcelFileDescriptor var1, int var2, int var3, com.bumptech.glide.load.Options var4) throws IOException {
      return this.decode(new ImageReader.ParcelFileDescriptorImageReader(var1, this.parsers, this.byteArrayPool), var2, var3, var4, EMPTY_CALLBACKS);
   }

   public Resource<Bitmap> decode(InputStream var1, int var2, int var3, com.bumptech.glide.load.Options var4) throws IOException {
      return this.decode(var1, var2, var3, var4, EMPTY_CALLBACKS);
   }

   public Resource<Bitmap> decode(InputStream var1, int var2, int var3, com.bumptech.glide.load.Options var4, Downsampler.DecodeCallbacks var5) throws IOException {
      return this.decode(new ImageReader.InputStreamImageReader(var1, this.parsers, this.byteArrayPool), var2, var3, var4, var5);
   }

   public boolean handles(ParcelFileDescriptor var1) {
      return ParcelFileDescriptorRewinder.isSupported();
   }

   public boolean handles(InputStream var1) {
      return true;
   }

   public boolean handles(ByteBuffer var1) {
      return true;
   }

   public interface DecodeCallbacks {
      void onDecodeComplete(BitmapPool var1, Bitmap var2) throws IOException;

      void onObtainBounds();
   }
}
