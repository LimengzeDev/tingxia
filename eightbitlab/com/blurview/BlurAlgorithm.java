package eightbitlab.com.blurview;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;

public interface BlurAlgorithm {
   Bitmap blur(Bitmap var1, float var2);

   boolean canModifyBitmap();

   void destroy();

   Config getSupportedBitmapConfig();
}
