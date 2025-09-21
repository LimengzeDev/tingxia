package com.luck.picture.lib.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.luck.picture.lib.interfaces.OnCallbackListener;

public interface ImageEngine {
   void loadAlbumCover(Context var1, String var2, ImageView var3);

   void loadGridImage(Context var1, String var2, ImageView var3);

   void loadImage(Context var1, String var2, ImageView var3);

   void loadImageBitmap(Context var1, String var2, int var3, int var4, OnCallbackListener<Bitmap> var5);

   void pauseRequests(Context var1);

   void resumeRequests(Context var1);
}
