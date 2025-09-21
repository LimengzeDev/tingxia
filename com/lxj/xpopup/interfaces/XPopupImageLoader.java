package com.lxj.xpopup.interfaces;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.photoview.PhotoView;
import java.io.File;

public interface XPopupImageLoader {
   File getImageFile(Context var1, Object var2);

   View loadImage(int var1, Object var2, ImageViewerPopupView var3, PhotoView var4, ProgressBar var5);

   void loadSnapshot(Object var1, PhotoView var2);
}
