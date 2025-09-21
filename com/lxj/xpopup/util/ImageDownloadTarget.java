package com.lxj.xpopup.util;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.io.File;

public abstract class ImageDownloadTarget implements Target<File> {
   private final int height;
   private Request request;
   private final int width;

   protected ImageDownloadTarget() {
      this(Integer.MIN_VALUE, Integer.MIN_VALUE);
   }

   private ImageDownloadTarget(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public Request getRequest() {
      return this.request;
   }

   public final void getSize(SizeReadyCallback var1) {
      if (Util.isValidDimensions(this.width, this.height)) {
         var1.onSizeReady(this.width, this.height);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ");
         var2.append(this.width);
         var2.append(" and height: ");
         var2.append(this.height);
         var2.append(", either provide dimensions in the constructor or call override()");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void onDestroy() {
   }

   public void onLoadCleared(Drawable var1) {
   }

   public void onLoadFailed(Drawable var1) {
   }

   public void onLoadStarted(Drawable var1) {
   }

   public void onResourceReady(File var1, Transition<? super File> var2) {
   }

   public void onStart() {
   }

   public void onStop() {
   }

   public void removeCallback(SizeReadyCallback var1) {
   }

   public void setRequest(Request var1) {
      this.request = var1;
   }
}
