package com.bumptech.glide.load.resource;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ColorSpace.Named;
import android.graphics.ImageDecoder.DecodeException;
import android.graphics.ImageDecoder.ImageInfo;
import android.graphics.ImageDecoder.OnHeaderDecodedListener;
import android.graphics.ImageDecoder.OnPartialImageListener;
import android.graphics.ImageDecoder.Source;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import java.io.IOException;

public abstract class ImageDecoderResourceDecoder<T> implements ResourceDecoder<Source, T> {
   private static final String TAG = "ImageDecoder";
   final HardwareConfigState hardwareConfigState = HardwareConfigState.getInstance();

   protected abstract Resource<T> decode(Source var1, int var2, int var3, OnHeaderDecodedListener var4) throws IOException;

   public final Resource<T> decode(Source var1, int var2, int var3, Options var4) throws IOException {
      DecodeFormat var7 = var4.get(Downsampler.DECODE_FORMAT);
      DownsampleStrategy var6 = var4.get(DownsampleStrategy.OPTION);
      boolean var5;
      if (var4.get(Downsampler.ALLOW_HARDWARE_CONFIG) != null && var4.get(Downsampler.ALLOW_HARDWARE_CONFIG)) {
         var5 = true;
      } else {
         var5 = false;
      }

      return this.decode(var1, var2, var3, new OnHeaderDecodedListener(this, var2, var3, var5, var7, var6, var4.get(Downsampler.PREFERRED_COLOR_SPACE)) {
         final ImageDecoderResourceDecoder this$0;
         final DecodeFormat val$decodeFormat;
         final boolean val$isHardwareConfigAllowed;
         final PreferredColorSpace val$preferredColorSpace;
         final int val$requestedHeight;
         final int val$requestedWidth;
         final DownsampleStrategy val$strategy;

         {
            this.this$0 = var1;
            this.val$requestedWidth = var2;
            this.val$requestedHeight = var3;
            this.val$isHardwareConfigAllowed = var4;
            this.val$decodeFormat = var5;
            this.val$strategy = var6;
            this.val$preferredColorSpace = var7;
         }

         public void onHeaderDecoded(ImageDecoder var1, ImageInfo var2, Source var3) {
            HardwareConfigState var12 = this.this$0.hardwareConfigState;
            int var5 = this.val$requestedWidth;
            int var6 = this.val$requestedHeight;
            boolean var9 = this.val$isHardwareConfigAllowed;
            boolean var7 = false;
            if (var12.isHardwareConfigAllowed(var5, var6, var9, false)) {
               var1.setAllocator(3);
            } else {
               var1.setAllocator(1);
            }

            if (this.val$decodeFormat == DecodeFormat.PREFER_RGB_565) {
               var1.setMemorySizePolicy(0);
            }

            var1.setOnPartialImageListener(new OnPartialImageListener(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
               }

               public boolean onPartialImage(DecodeException var1) {
                  return false;
               }
            });
            Size var10 = var2.getSize();
            var6 = this.val$requestedWidth;
            var5 = var6;
            if (var6 == Integer.MIN_VALUE) {
               var5 = var10.getWidth();
            }

            int var8 = this.val$requestedHeight;
            var6 = var8;
            if (var8 == Integer.MIN_VALUE) {
               var6 = var10.getHeight();
            }

            float var4 = this.val$strategy.getScaleFactor(var10.getWidth(), var10.getHeight(), var5, var6);
            var6 = Math.round((float)var10.getWidth() * var4);
            var5 = Math.round((float)var10.getHeight() * var4);
            if (Log.isLoggable("ImageDecoder", 2)) {
               StringBuilder var13 = new StringBuilder();
               var13.append("Resizing from [");
               var13.append(var10.getWidth());
               var13.append("x");
               var13.append(var10.getHeight());
               var13.append("] to [");
               var13.append(var6);
               var13.append("x");
               var13.append(var5);
               var13.append("] scaleFactor: ");
               var13.append(var4);
               Log.v("ImageDecoder", var13.toString());
            }

            var1.setTargetSize(var6, var5);
            if (VERSION.SDK_INT >= 28) {
               boolean var16 = var7;
               if (this.val$preferredColorSpace == PreferredColorSpace.DISPLAY_P3) {
                  var16 = var7;
                  if (var2.getColorSpace() != null) {
                     var16 = var7;
                     if (var2.getColorSpace().isWideGamut()) {
                        var16 = true;
                     }
                  }
               }

               Named var11;
               if (var16) {
                  var11 = Named.DISPLAY_P3;
               } else {
                  var11 = Named.SRGB;
               }

               var1.setTargetColorSpace(ColorSpace.get(var11));
            } else if (VERSION.SDK_INT >= 26) {
               var1.setTargetColorSpace(ColorSpace.get(Named.SRGB));
            }
         }
      });
   }

   public final boolean handles(Source var1, Options var2) {
      return true;
   }
}
