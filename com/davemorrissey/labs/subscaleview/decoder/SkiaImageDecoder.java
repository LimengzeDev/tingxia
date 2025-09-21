package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.text.TextUtils;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.List;

public class SkiaImageDecoder implements ImageDecoder {
   private static final String ASSET_PREFIX = "file:///android_asset/";
   private static final String FILE_PREFIX = "file://";
   private static final String RESOURCE_PREFIX = "android.resource://";
   private final Config bitmapConfig;

   public SkiaImageDecoder() {
      this(null);
   }

   public SkiaImageDecoder(Config var1) {
      Config var2 = SubsamplingScaleImageView.getPreferredBitmapConfig();
      if (var1 != null) {
         this.bitmapConfig = var1;
      } else if (var2 != null) {
         this.bitmapConfig = var2;
      } else {
         this.bitmapConfig = Config.RGB_565;
      }
   }

   @Override
   public Bitmap decode(Context var1, Uri var2) throws Exception {
      String var9 = var2.toString();
      Options var8 = new Options();
      var8.inPreferredConfig = this.bitmapConfig;
      if (var9.startsWith("android.resource://")) {
         var9 = var2.getAuthority();
         Resources var7;
         if (var1.getPackageName().equals(var9)) {
            var7 = var1.getResources();
         } else {
            var7 = var1.getPackageManager().getResourcesForApplication(var9);
         }

         List var25 = var2.getPathSegments();
         int var5 = var25.size();
         byte var4 = 0;
         int var3;
         if (var5 == 2 && ((String)var25.get(0)).equals("drawable")) {
            var3 = var7.getIdentifier((String)var25.get(1), "drawable", var9);
         } else {
            var3 = var4;
            if (var5 == 1) {
               var3 = var4;
               if (TextUtils.isDigitsOnly((CharSequence)var25.get(0))) {
                  try {
                     var3 = Integer.parseInt((String)var25.get(0));
                  } catch (NumberFormatException var24) {
                     var3 = var4;
                  }
               }
            }
         }

         var1 = BitmapFactory.decodeResource(var1.getResources(), var3, var8);
      } else {
         boolean var6 = var9.startsWith("file:///android_asset/");
         Object var28 = null;
         if (var6) {
            String var26 = var9.substring(22);
            var1 = BitmapFactory.decodeStream(var1.getAssets().open(var26), null, var8);
         } else if (var9.startsWith("file://")) {
            var1 = BitmapFactory.decodeFile(var9.substring(7), var8);
         } else {
            try {
               var27 = var1.getContentResolver().openInputStream(var2);
            } finally {
               ;
            }

            try {
               var1 = BitmapFactory.decodeStream(var27, null, var8);
            } finally {
               if (var27 != null) {
                  try {
                     var27.close();
                  } catch (Exception var20) {
                  }
               }

               throw (Exception)var1;
            }

            if (var27 != null) {
               try {
                  var27.close();
               } catch (Exception var21) {
               }
            }
         }
      }

      if (var1 != null) {
         return (Bitmap)var1;
      } else {
         throw new RuntimeException("Skia image region decoder returned null bitmap - image format may not be supported");
      }
   }
}
