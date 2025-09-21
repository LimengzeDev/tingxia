package top.zibin.luban;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory.Options;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

class Engine {
   private boolean focusAlpha;
   private int srcHeight;
   private InputStreamProvider srcImg;
   private int srcWidth;
   private File tagImg;

   Engine(InputStreamProvider var1, File var2, boolean var3) throws IOException {
      this.tagImg = var2;
      this.srcImg = var1;
      this.focusAlpha = var3;
      Options var4 = new Options();
      var4.inJustDecodeBounds = true;
      var4.inSampleSize = 1;
      BitmapFactory.decodeStream(var1.open(), null, var4);
      this.srcWidth = var4.outWidth;
      this.srcHeight = var4.outHeight;
   }

   private int computeSize() {
      int var5 = this.srcWidth;
      byte var6 = 1;
      int var4 = var5;
      if (var5 % 2 == 1) {
         var4 = var5 + 1;
      }

      this.srcWidth = var4;
      int var7 = this.srcHeight;
      var5 = var7;
      if (var7 % 2 == 1) {
         var5 = var7 + 1;
      }

      this.srcHeight = var5;
      var4 = Math.max(var4, var5);
      float var3 = (float)Math.min(this.srcWidth, this.srcHeight) / (float)var4;
      if (!(var3 <= 1.0F) || !((double)var3 > 0.5625)) {
         double var1 = (double)var3;
         if (var1 <= 0.5625 && var1 > 0.5) {
            var4 /= 1280;
            if (var4 == 0) {
               var4 = var6;
            }

            return var4;
         } else {
            return (int)Math.ceil((double)var4 / (1280.0 / var1));
         }
      } else if (var4 < 1664) {
         return 1;
      } else if (var4 < 4990) {
         return 2;
      } else {
         return var4 > 4990 && var4 < 10240 ? 4 : var4 / 1280;
      }
   }

   private Bitmap rotatingImage(Bitmap var1, int var2) {
      Matrix var3 = new Matrix();
      var3.postRotate((float)var2);
      return Bitmap.createBitmap(var1, 0, 0, var1.getWidth(), var1.getHeight(), var3, true);
   }

   File compress() throws IOException {
      Options var1 = new Options();
      var1.inSampleSize = this.computeSize();
      Bitmap var2 = BitmapFactory.decodeStream(this.srcImg.open(), null, var1);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      Bitmap var4 = var2;
      if (Checker.SINGLE.isJPG(this.srcImg.open())) {
         var4 = this.rotatingImage(var2, Checker.SINGLE.getOrientation(this.srcImg.open()));
      }

      CompressFormat var6;
      if (!this.focusAlpha && !var4.hasAlpha()) {
         var6 = CompressFormat.JPEG;
      } else {
         var6 = CompressFormat.PNG;
      }

      var4.compress(var6, 60, var3);
      var4.recycle();
      FileOutputStream var5 = new FileOutputStream(this.tagImg);
      var5.write(var3.toByteArray());
      var5.flush();
      var5.close();
      var3.close();
      return this.tagImg;
   }
}
