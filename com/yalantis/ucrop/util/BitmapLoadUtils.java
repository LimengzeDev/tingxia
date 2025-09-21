package com.yalantis.ucrop.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.view.WindowManager;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.task.BitmapLoadTask;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public class BitmapLoadUtils {
   private static final String CONTENT_SCHEME = "content";
   private static final int MAX_BITMAP_SIZE = 104857600;
   private static final String TAG = "BitmapLoadUtils";

   @Deprecated
   public static int calculateInSampleSize(Options var0, int var1, int var2) {
      int var7 = var0.outHeight;
      int var6 = var0.outWidth;
      byte var4 = 1;
      byte var5 = 1;
      byte var3 = var5;
      if (var7 <= var2) {
         if (var6 <= var1) {
            return var4;
         }

         var3 = var5;
      }

      while (true) {
         if (var7 / var3 <= var2 && var6 / var3 <= var1) {
            return var3;
         }

         var3 *= 2;
      }
   }

   public static int calculateMaxBitmapSize(Context var0) {
      WindowManager var4 = (WindowManager)var0.getSystemService("window");
      Point var5 = new Point();
      if (var4 != null) {
         var4.getDefaultDisplay().getSize(var5);
      }

      int var2 = var5.x;
      int var1 = var5.y;
      var2 = (int)Math.sqrt(Math.pow((double)var2, 2.0) + Math.pow((double)var1, 2.0));
      Canvas var6 = new Canvas();
      int var3 = Math.min(var6.getMaximumBitmapWidth(), var6.getMaximumBitmapHeight());
      var1 = var2;
      if (var3 > 0) {
         var1 = Math.min(var2, var3);
      }

      var3 = EglUtils.getMaxTextureSize();
      var2 = var1;
      if (var3 > 0) {
         var2 = Math.min(var1, var3);
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("maxBitmapSize: ");
      var7.append(var2);
      Log.d("BitmapLoadUtils", var7.toString());
      return var2;
   }

   public static boolean checkSize(Bitmap var0, Options var1) {
      int var2;
      if (var0 != null) {
         var2 = var0.getByteCount();
      } else {
         var2 = 0;
      }

      if ((long)var2 > getTotalMemory()) {
         var1.inSampleSize *= 2;
         return true;
      } else {
         return false;
      }
   }

   public static void close(Closeable var0) {
      if (var0 != null && var0 instanceof Closeable) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   public static int computeSize(int var0, int var1) {
      byte var6 = 1;
      int var5 = var0;
      if (var0 % 2 == 1) {
         var5 = var0 + 1;
      }

      var0 = var1;
      if (var1 % 2 == 1) {
         var0 = var1 + 1;
      }

      var1 = Math.max(var5, var0);
      float var4 = (float)Math.min(var5, var0) / (float)var1;
      if (!(var4 <= 1.0F) || !((double)var4 > 0.5625)) {
         double var2 = (double)var4;
         if (var2 <= 0.5625 && var2 > 0.5) {
            var0 = var1 / 1280;
            if (var0 == 0) {
               var0 = var6;
            }

            return var0;
         } else {
            return (int)Math.ceil((double)var1 / (1280.0 / var2));
         }
      } else if (var1 < 1664) {
         return 1;
      } else if (var1 < 4990) {
         return 2;
      } else {
         return var1 > 4990 && var1 < 10240 ? 4 : var1 / 1280;
      }
   }

   public static void decodeBitmapInBackground(Context var0, Uri var1, Uri var2, int var3, int var4, BitmapLoadCallback var5) {
      new BitmapLoadTask(var0, var1, var2, var3, var4, var5).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
   }

   public static int exifToDegrees(int var0) {
      short var1;
      switch (var0) {
         case 3:
         case 4:
            var1 = 180;
            break;
         case 5:
         case 6:
            var1 = 90;
            break;
         case 7:
         case 8:
            var1 = 270;
            break;
         default:
            var1 = 0;
      }

      return var1;
   }

   public static int exifToTranslation(int var0) {
      byte var1;
      if (var0 != 2 && var0 != 7 && var0 != 4 && var0 != 5) {
         var1 = 1;
      } else {
         var1 = -1;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static int getExifOrientation(Context var0, Uri var1) {
      int var3 = 0;
      int var2 = var3;

      IOException var10000;
      label60: {
         try {
            var10 = var0.getContentResolver().openInputStream(var1);
         } catch (IOException var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label60;
         }

         if (var10 == null) {
            return 0;
         }

         var2 = var3;

         ImageHeaderParser var4;
         try {
            var4 = new ImageHeaderParser;
         } catch (IOException var8) {
            var10000 = var8;
            boolean var14 = false;
            break label60;
         }

         var2 = var3;

         try {
            var4./* $VF: Unable to resugar constructor */<init>(var10);
         } catch (IOException var7) {
            var10000 = var7;
            boolean var15 = false;
            break label60;
         }

         var2 = var3;

         try {
            var3 = var4.getOrientation();
         } catch (IOException var6) {
            var10000 = var6;
            boolean var16 = false;
            break label60;
         }

         var2 = var3;

         try {
            close(var10);
            return var3;
         } catch (IOException var5) {
            var10000 = var5;
            boolean var17 = false;
         }
      }

      IOException var11 = var10000;
      StringBuilder var13 = new StringBuilder();
      var13.append("getExifOrientation: ");
      var13.append(var1.toString());
      Log.e("BitmapLoadUtils", var13.toString(), var11);
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Deprecated
   public static int[] getMaxImageSize(Context var0, Uri var1) {
      int var3 = calculateMaxBitmapSize(var0);
      Options var4 = new Options();
      var4.inJustDecodeBounds = true;

      try {
         BitmapFactory.decodeStream(var0.getContentResolver().openInputStream(var1), null, var4);
         var4.inSampleSize = computeSize(var4.outWidth, var4.outHeight);
      } catch (Exception var15) {
         var15.printStackTrace();
      }

      var4.inJustDecodeBounds = false;
      boolean var2 = false;

      while (!var2) {
         Bitmap var6;
         label96: {
            OutOfMemoryError var23;
            label95: {
               label94: {
                  InputStream var5;
                  try {
                     var5 = var0.getContentResolver().openInputStream(var1);
                  } catch (OutOfMemoryError var19) {
                     var23 = var19;
                     boolean var24 = false;
                     break label95;
                  } catch (IOException var20) {
                     var10000 = var20;
                     boolean var10001 = false;
                     break label94;
                  }

                  try {
                     var6 = BitmapFactory.decodeStream(var5, null, var4);
                     break label96;
                  } finally {
                     label88:
                     try {
                        close(var5);
                     } catch (OutOfMemoryError var16) {
                        var23 = var16;
                        boolean var26 = false;
                        break label95;
                     } catch (IOException var17) {
                        var10000 = var17;
                        boolean var25 = false;
                        break label88;
                     }
                  }
               }

               IOException var21 = var10000;
               Log.e("BitmapLoadUtils", "doInBackground: ImageDecoder.createSource: ", var21);
               continue;
            }

            OutOfMemoryError var22 = var23;
            Log.e("BitmapLoadUtils", "doInBackground: BitmapFactory.decodeFileDescriptor: ", var22);
            var4.inSampleSize *= 2;
            continue;
         }

         if (!checkSize(var6, var4)) {
            var2 = true;
         }
      }

      return var4.outWidth > 0 && var4.outHeight > 0 ? new int[]{var4.outWidth / var4.inSampleSize, var4.outHeight / var4.inSampleSize} : new int[]{var3, var3};
   }

   public static long getTotalMemory() {
      long var2 = Runtime.getRuntime().totalMemory();
      long var0 = var2;
      if (var2 > 104857600L) {
         var0 = 104857600L;
      }

      return var0;
   }

   public static boolean hasContentScheme(Uri var0) {
      boolean var1;
      if (var0 != null && "content".equals(var0.getScheme())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static Bitmap transformBitmap(Bitmap var0, Matrix var1) {
      boolean var2;
      try {
         var4 = Bitmap.createBitmap(var0, 0, 0, var0.getWidth(), var0.getHeight(), var1, true);
         var2 = var0.sameAs(var4);
      } catch (OutOfMemoryError var3) {
         Log.e("BitmapLoadUtils", "transformBitmap: ", var3);
         return var0;
      }

      if (!var2) {
         var0 = var4;
      }

      return var0;
   }
}
