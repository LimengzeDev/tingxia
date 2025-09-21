package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SkiaImageRegionDecoder implements ImageRegionDecoder {
   private static final String ASSET_PREFIX = "file:///android_asset/";
   private static final String FILE_PREFIX = "file://";
   private static final String RESOURCE_PREFIX = "android.resource://";
   private final Config bitmapConfig;
   private BitmapRegionDecoder decoder;
   private final ReadWriteLock decoderLock = new ReentrantReadWriteLock(true);

   public SkiaImageRegionDecoder() {
      this(null);
   }

   public SkiaImageRegionDecoder(Config var1) {
      Config var2 = SubsamplingScaleImageView.getPreferredBitmapConfig();
      if (var1 != null) {
         this.bitmapConfig = var1;
      } else if (var2 != null) {
         this.bitmapConfig = var2;
      } else {
         this.bitmapConfig = Config.RGB_565;
      }
   }

   private Lock getDecodeLock() {
      return VERSION.SDK_INT < 21 ? this.decoderLock.writeLock() : this.decoderLock.readLock();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Bitmap decodeRegion(Rect var1, int var2) {
      this.getDecodeLock().lock();

      Throwable var10000;
      label139: {
         BitmapRegionDecoder var3;
         try {
            var3 = this.decoder;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label139;
         }

         label131: {
            if (var3 != null) {
               try {
                  if (!var3.isRecycled()) {
                     Options var28 = new Options();
                     var28.inSampleSize = var2;
                     var28.inPreferredConfig = this.bitmapConfig;
                     var25 = this.decoder.decodeRegion(var1, var28);
                     break label131;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var29 = false;
                  break label139;
               }
            }

            try {
               IllegalStateException var24 = new IllegalStateException("Cannot decode region after decoder has been recycled");
               throw var24;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var30 = false;
               break label139;
            }
         }

         if (var25 != null) {
            this.getDecodeLock().unlock();
            return var25;
         }

         label121:
         try {
            RuntimeException var27 = new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
            throw var27;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var31 = false;
            break label121;
         }
      }

      Throwable var26 = var10000;
      this.getDecodeLock().unlock();
      throw var26;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Point init(Context var1, Uri var2) throws Exception {
      String var4 = var2.toString();
      if (var4.startsWith("android.resource://")) {
         String var5 = var2.getAuthority();
         Resources var27;
         if (var1.getPackageName().equals(var5)) {
            var27 = var1.getResources();
         } else {
            var27 = var1.getPackageManager().getResourcesForApplication(var5);
         }

         List var24 = var2.getPathSegments();
         int var3 = var24.size();
         if (var3 == 2 && ((String)var24.get(0)).equals("drawable")) {
            var3 = var27.getIdentifier((String)var24.get(1), "drawable", var5);
         } else {
            label178: {
               if (var3 == 1 && TextUtils.isDigitsOnly((CharSequence)var24.get(0))) {
                  try {
                     var3 = Integer.parseInt((String)var24.get(0));
                     break label178;
                  } catch (NumberFormatException var18) {
                  }
               }

               var3 = 0;
            }
         }

         this.decoder = BitmapRegionDecoder.newInstance(var1.getResources().openRawResource(var3), false);
      } else if (var4.startsWith("file:///android_asset/")) {
         String var23 = var4.substring(22);
         this.decoder = BitmapRegionDecoder.newInstance(var1.getAssets().open(var23, 1), false);
      } else if (var4.startsWith("file://")) {
         this.decoder = BitmapRegionDecoder.newInstance(var4.substring(7), false);
      } else {
         InputStream var26 = null;

         label172: {
            Throwable var10000;
            label173: {
               try {
                  var21 = var1.getContentResolver().openInputStream(var2);
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var10001 = false;
                  break label173;
               }

               var26 = var21;

               label155:
               try {
                  this.decoder = BitmapRegionDecoder.newInstance(var21, false);
                  break label172;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var28 = false;
                  break label155;
               }
            }

            Throwable var22 = var10000;
            if (var26 != null) {
               try {
                  var26.close();
               } catch (Exception var16) {
               }
            }

            throw var22;
         }

         if (var21 != null) {
            try {
               var21.close();
            } catch (Exception var17) {
            }
         }
      }

      return new Point(this.decoder.getWidth(), this.decoder.getHeight());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isReady() {
      synchronized (this){} // $VF: monitorenter 

      boolean var9;
      label70: {
         label69: {
            Throwable var10000;
            label74: {
               BitmapRegionDecoder var2;
               try {
                  var2 = this.decoder;
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var10001 = false;
                  break label74;
               }

               if (var2 == null) {
                  break label69;
               }

               try {
                  var9 = var2.isRecycled();
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var11 = false;
                  break label74;
               }

               if (!var9) {
                  var9 = true;
                  break label70;
               }
               break label69;
            }

            Throwable var10 = var10000;
            // $VF: monitorexit
            throw var10;
         }

         var9 = false;
      }

      // $VF: monitorexit
      return var9;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void recycle() {
      synchronized (this){} // $VF: monitorenter 

      label105: {
         Throwable var10000;
         label104: {
            try {
               this.decoderLock.writeLock().lock();
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var10001 = false;
               break label104;
            }

            try {
               this.decoder.recycle();
               this.decoder = null;
               break label105;
            } finally {
               label98:
               try {
                  this.decoderLock.writeLock().unlock();
               } catch (Throwable var17) {
                  var10000 = var17;
                  boolean var20 = false;
                  break label98;
               }
            }
         }

         Throwable var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
   }
}
