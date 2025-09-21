package eightbitlab.com.blurview;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;

class NoOpBlurAlgorithm implements BlurAlgorithm {
   @Override
   public Bitmap blur(Bitmap var1, float var2) {
      return var1;
   }

   @Override
   public boolean canModifyBitmap() {
      return true;
   }

   @Override
   public void destroy() {
   }

   @Override
   public Config getSupportedBitmapConfig() {
      return Config.ARGB_8888;
   }
}
