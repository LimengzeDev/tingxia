package com.yalantis.ucrop;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.yalantis.ucrop.UCropImageEngine.OnCallbackListener;

public interface UCropImageEngine {
   @Deprecated
   void loadImage(Context var1, Uri var2, int var3, int var4, OnCallbackListener<Bitmap> var5);

   void loadImage(Context var1, String var2, ImageView var3);
}
