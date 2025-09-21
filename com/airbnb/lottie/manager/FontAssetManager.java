package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable.Callback;
import android.view.View;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.utils.Logger;
import java.util.HashMap;
import java.util.Map;

public class FontAssetManager {
   private final AssetManager assetManager;
   private String defaultFontFileExtension;
   private FontAssetDelegate delegate;
   private final Map<String, Typeface> fontFamilies;
   private final Map<MutablePair<String>, Typeface> fontMap;
   private final MutablePair<String> tempPair = new MutablePair<>();

   public FontAssetManager(Callback var1, FontAssetDelegate var2) {
      this.fontMap = new HashMap<>();
      this.fontFamilies = new HashMap<>();
      this.defaultFontFileExtension = ".ttf";
      this.delegate = var2;
      if (!(var1 instanceof View)) {
         Logger.warning("LottieDrawable must be inside of a view for images to work.");
         this.assetManager = null;
      } else {
         this.assetManager = ((View)var1).getContext().getAssets();
      }
   }

   private Typeface getFontFamily(String var1) {
      Typeface var2 = this.fontFamilies.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         var2 = null;
         FontAssetDelegate var3 = this.delegate;
         if (var3 != null) {
            var2 = var3.fetchFont(var1);
         }

         FontAssetDelegate var4 = this.delegate;
         Typeface var9 = var2;
         if (var4 != null) {
            var9 = var2;
            if (var2 == null) {
               String var10 = var4.getFontPath(var1);
               var9 = var2;
               if (var10 != null) {
                  var9 = Typeface.createFromAsset(this.assetManager, var10);
               }
            }
         }

         var2 = var9;
         if (var9 == null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("fonts/");
            var7.append(var1);
            var7.append(this.defaultFontFileExtension);
            String var8 = var7.toString();
            var2 = Typeface.createFromAsset(this.assetManager, var8);
         }

         this.fontFamilies.put(var1, var2);
         return var2;
      }
   }

   private Typeface typefaceForStyle(Typeface var1, String var2) {
      boolean var5 = var2.contains("Italic");
      boolean var4 = var2.contains("Bold");
      byte var3;
      if (var5 && var4) {
         var3 = 3;
      } else if (var5) {
         var3 = 2;
      } else if (var4) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      return var1.getStyle() == var3 ? var1 : Typeface.create(var1, var3);
   }

   public Typeface getTypeface(String var1, String var2) {
      this.tempPair.set(var1, var2);
      Typeface var3 = this.fontMap.get(this.tempPair);
      if (var3 != null) {
         return var3;
      } else {
         Typeface var4 = this.typefaceForStyle(this.getFontFamily(var1), var2);
         this.fontMap.put(this.tempPair, var4);
         return var4;
      }
   }

   public void setDefaultFontFileExtension(String var1) {
      this.defaultFontFileExtension = var1;
   }

   public void setDelegate(FontAssetDelegate var1) {
      this.delegate = var1;
   }
}
