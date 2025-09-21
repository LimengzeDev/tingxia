package com.lxj.xpopup.util;

import android.widget.ProgressBar;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener;

public class SSIVListener implements OnImageEventListener {
   private final int errorImage;
   private final ProgressBar progressBar;
   private final SubsamplingScaleImageView ssiv;

   public SSIVListener(SubsamplingScaleImageView var1, ProgressBar var2, int var3) {
      this.ssiv = var1;
      this.progressBar = var2;
      this.errorImage = var3;
   }

   public void onImageLoadError(Exception var1) {
      this.ssiv.setImage(ImageSource.resource(this.errorImage));
      this.progressBar.setVisibility(4);
   }

   public void onImageLoaded() {
      this.progressBar.setVisibility(4);
   }

   public void onPreviewLoadError(Exception var1) {
   }

   public void onPreviewReleased() {
   }

   public void onReady() {
   }

   public void onTileLoadError(Exception var1) {
   }
}
