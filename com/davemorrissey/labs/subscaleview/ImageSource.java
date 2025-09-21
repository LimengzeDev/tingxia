package com.davemorrissey.labs.subscaleview;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Objects;

public final class ImageSource {
   static final String ASSET_SCHEME = "file:///android_asset/";
   static final String FILE_SCHEME = "file:///";
   private final Bitmap bitmap;
   private boolean cached;
   private final Integer resource;
   private int sHeight;
   private Rect sRegion;
   private int sWidth;
   private boolean tile;
   private final Uri uri;

   private ImageSource(int var1) {
      this.bitmap = null;
      this.uri = null;
      this.resource = var1;
      this.tile = true;
   }

   private ImageSource(Bitmap var1, boolean var2) {
      this.bitmap = var1;
      this.uri = null;
      this.resource = null;
      this.tile = false;
      this.sWidth = var1.getWidth();
      this.sHeight = var1.getHeight();
      this.cached = var2;
   }

   private ImageSource(Uri var1) {
      String var3 = var1.toString();
      Uri var2 = var1;
      if (var3.startsWith("file:///")) {
         var2 = var1;
         if (!new File(var3.substring(7)).exists()) {
            try {
               var2 = Uri.parse(URLDecoder.decode(var3, "UTF-8"));
            } catch (UnsupportedEncodingException var4) {
               var2 = var1;
            }
         }
      }

      this.bitmap = null;
      this.uri = var2;
      this.resource = null;
      this.tile = true;
   }

   public static ImageSource asset(String var0) {
      Objects.requireNonNull(var0, "Asset name must not be null");
      StringBuilder var1 = new StringBuilder();
      var1.append("file:///android_asset/");
      var1.append(var0);
      return uri(var1.toString());
   }

   public static ImageSource bitmap(Bitmap var0) {
      Objects.requireNonNull(var0, "Bitmap must not be null");
      return new ImageSource(var0, false);
   }

   public static ImageSource cachedBitmap(Bitmap var0) {
      Objects.requireNonNull(var0, "Bitmap must not be null");
      return new ImageSource(var0, true);
   }

   public static ImageSource resource(int var0) {
      return new ImageSource(var0);
   }

   private void setInvariants() {
      Rect var1 = this.sRegion;
      if (var1 != null) {
         this.tile = true;
         this.sWidth = var1.width();
         this.sHeight = this.sRegion.height();
      }
   }

   public static ImageSource uri(Uri var0) {
      Objects.requireNonNull(var0, "Uri must not be null");
      return new ImageSource(var0);
   }

   public static ImageSource uri(String var0) {
      Objects.requireNonNull(var0, "Uri must not be null");
      String var1 = var0;
      if (!var0.contains("://")) {
         var1 = var0;
         if (var0.startsWith("/")) {
            var1 = var0.substring(1);
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("file:///");
         var2.append(var1);
         var1 = var2.toString();
      }

      return new ImageSource(Uri.parse(var1));
   }

   public ImageSource dimensions(int var1, int var2) {
      if (this.bitmap == null) {
         this.sWidth = var1;
         this.sHeight = var2;
      }

      this.setInvariants();
      return this;
   }

   protected final Bitmap getBitmap() {
      return this.bitmap;
   }

   protected final Integer getResource() {
      return this.resource;
   }

   protected final int getSHeight() {
      return this.sHeight;
   }

   protected final Rect getSRegion() {
      return this.sRegion;
   }

   protected final int getSWidth() {
      return this.sWidth;
   }

   protected final boolean getTile() {
      return this.tile;
   }

   protected final Uri getUri() {
      return this.uri;
   }

   protected final boolean isCached() {
      return this.cached;
   }

   public ImageSource region(Rect var1) {
      this.sRegion = var1;
      this.setInvariants();
      return this;
   }

   public ImageSource tiling(boolean var1) {
      this.tile = var1;
      return this;
   }

   public ImageSource tilingDisabled() {
      return this.tiling(false);
   }

   public ImageSource tilingEnabled() {
      return this.tiling(true);
   }
}
