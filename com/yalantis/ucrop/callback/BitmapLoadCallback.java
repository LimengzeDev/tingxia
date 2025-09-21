package com.yalantis.ucrop.callback;

import android.graphics.Bitmap;
import android.net.Uri;
import com.yalantis.ucrop.model.ExifInfo;

public interface BitmapLoadCallback {
   void onBitmapLoaded(Bitmap var1, ExifInfo var2, Uri var3, Uri var4);

   void onFailure(Exception var1);
}
