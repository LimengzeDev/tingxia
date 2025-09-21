package com.luck.picture.lib.config;

import android.content.Intent;
import android.net.Uri;

public class Crop {
   public static final String EXTRA_ERROR = "com.yalantis.ucrop.Error";
   public static final String EXTRA_OUTPUT_CROP_ASPECT_RATIO = "com.yalantis.ucrop.CropAspectRatio";
   public static final String EXTRA_OUTPUT_IMAGE_HEIGHT = "com.yalantis.ucrop.ImageHeight";
   public static final String EXTRA_OUTPUT_IMAGE_WIDTH = "com.yalantis.ucrop.ImageWidth";
   public static final String EXTRA_OUTPUT_OFFSET_X = "com.yalantis.ucrop.OffsetX";
   public static final String EXTRA_OUTPUT_OFFSET_Y = "com.yalantis.ucrop.OffsetY";
   private static final String EXTRA_PREFIX = "com.yalantis.ucrop";
   public static final int REQUEST_CROP = 69;
   public static final int REQUEST_EDIT_CROP = 696;
   public static final int RESULT_CROP_ERROR = 96;

   public static Throwable getError(Intent var0) {
      return (Throwable)var0.getSerializableExtra("com.yalantis.ucrop.Error");
   }

   public static Uri getOutput(Intent var0) {
      return (Uri)var0.getParcelableExtra("output");
   }

   public static float getOutputCropAspectRatio(Intent var0) {
      return var0.getFloatExtra("com.yalantis.ucrop.CropAspectRatio", 0.0F);
   }

   public static String getOutputCustomExtraData(Intent var0) {
      return var0.getStringExtra("customExtraData");
   }

   public static int getOutputImageHeight(Intent var0) {
      return var0.getIntExtra("com.yalantis.ucrop.ImageHeight", -1);
   }

   public static int getOutputImageOffsetX(Intent var0) {
      return var0.getIntExtra("com.yalantis.ucrop.OffsetX", 0);
   }

   public static int getOutputImageOffsetY(Intent var0) {
      return var0.getIntExtra("com.yalantis.ucrop.OffsetY", 0);
   }

   public static int getOutputImageWidth(Intent var0) {
      return var0.getIntExtra("com.yalantis.ucrop.ImageWidth", -1);
   }
}
