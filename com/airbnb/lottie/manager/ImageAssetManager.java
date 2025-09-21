package com.airbnb.lottie.manager;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.drawable.Drawable.Callback;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ImageAssetManager {
   private static final Object bitmapHashLock = new Object();
   private final Context context;
   private ImageAssetDelegate delegate;
   private final Map<String, LottieImageAsset> imageAssets;
   private final String imagesFolder;

   public ImageAssetManager(Callback var1, String var2, ImageAssetDelegate var3, Map<String, LottieImageAsset> var4) {
      if (!TextUtils.isEmpty(var2) && var2.charAt(var2.length() - 1) != '/') {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('/');
         this.imagesFolder = var5.toString();
      } else {
         this.imagesFolder = var2;
      }

      if (!(var1 instanceof View)) {
         Logger.warning("LottieDrawable must be inside of a view for images to work.");
         this.imageAssets = new HashMap<>();
         this.context = null;
      } else {
         this.context = ((View)var1).getContext();
         this.imageAssets = var4;
         this.setDelegate(var3);
      }
   }

   private Bitmap putBitmap(String param1, Bitmap param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/airbnb/lottie/manager/ImageAssetManager.bitmapHashLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: getfield com/airbnb/lottie/manager/ImageAssetManager.imageAssets Ljava/util/Map;
      // 0a: aload 1
      // 0b: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 10: checkcast com/airbnb/lottie/LottieImageAsset
      // 13: aload 2
      // 14: invokevirtual com/airbnb/lottie/LottieImageAsset.setBitmap (Landroid/graphics/Bitmap;)V
      // 17: aload 3
      // 18: monitorexit
      // 19: aload 2
      // 1a: areturn
      // 1b: astore 1
      // 1c: aload 3
      // 1d: monitorexit
      // 1e: aload 1
      // 1f: athrow
   }

   public Bitmap bitmapForId(String var1) {
      LottieImageAsset var2 = this.imageAssets.get(var1);
      if (var2 == null) {
         return null;
      } else {
         Bitmap var3 = var2.getBitmap();
         if (var3 != null) {
            return var3;
         } else {
            ImageAssetDelegate var13 = this.delegate;
            if (var13 != null) {
               Bitmap var12 = var13.fetchBitmap(var2);
               if (var12 != null) {
                  this.putBitmap(var1, var12);
               }

               return var12;
            } else {
               String var6 = var2.getFileName();
               Options var14 = new Options();
               var14.inScaled = true;
               var14.inDensity = 160;
               if (var6.startsWith("data:") && var6.indexOf("base64,") > 0) {
                  try {
                     var11 = Base64.decode(var6.substring(var6.indexOf(44) + 1), 0);
                  } catch (IllegalArgumentException var7) {
                     Logger.warning("data URL did not have correct base64 format.", var7);
                     return null;
                  }

                  return this.putBitmap(var1, BitmapFactory.decodeByteArray(var11, 0, var11.length, var14));
               } else {
                  InputStream var16;
                  try {
                     if (TextUtils.isEmpty(this.imagesFolder)) {
                        IllegalStateException var10 = new IllegalStateException(
                           "You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder"
                        );
                        throw var10;
                     }

                     AssetManager var5 = this.context.getAssets();
                     StringBuilder var4 = new StringBuilder();
                     var4.append(this.imagesFolder);
                     var4.append(var6);
                     var16 = var5.open(var4.toString());
                  } catch (IOException var9) {
                     Logger.warning("Unable to open asset.", var9);
                     return null;
                  }

                  try {
                     var3 = BitmapFactory.decodeStream(var16, null, var14);
                  } catch (IllegalArgumentException var8) {
                     Logger.warning("Unable to decode image.", var8);
                     return null;
                  }

                  return this.putBitmap(var1, Utils.resizeBitmapIfNeeded(var3, var2.getWidth(), var2.getHeight()));
               }
            }
         }
      }
   }

   public LottieImageAsset getImageAssetById(String var1) {
      return this.imageAssets.get(var1);
   }

   public boolean hasSameContext(Context var1) {
      boolean var2;
      if ((var1 != null || this.context != null) && !this.context.equals(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void setDelegate(ImageAssetDelegate var1) {
      this.delegate = var1;
   }

   public Bitmap updateBitmap(String var1, Bitmap var2) {
      if (var2 == null) {
         LottieImageAsset var4 = this.imageAssets.get(var1);
         var2 = var4.getBitmap();
         var4.setBitmap(null);
         return var2;
      } else {
         Bitmap var3 = this.imageAssets.get(var1).getBitmap();
         this.putBitmap(var1, var2);
         return var3;
      }
   }
}
