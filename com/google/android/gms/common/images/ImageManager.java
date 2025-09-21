package com.google.android.gms.common.images;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.widget.ImageView;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zak;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.internal.base.zaq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public final class ImageManager {
   private static final Object zaa = new Object();
   private static HashSet<Uri> zab = new HashSet<>();
   private static ImageManager zac;
   private final Context zad;
   private final Handler zae;
   private final ExecutorService zaf;
   private final zak zag;
   private final Map<zag, ImageManager.ImageReceiver> zah;
   private final Map<Uri, ImageManager.ImageReceiver> zai;
   private final Map<Uri, Long> zaj;

   private ImageManager(Context var1, boolean var2) {
      this.zad = var1.getApplicationContext();
      this.zae = new zaq(Looper.getMainLooper());
      this.zaf = zap.zaa().zab(4, 2);
      this.zag = new zak();
      this.zah = new HashMap<>();
      this.zai = new HashMap<>();
      this.zaj = new HashMap<>();
   }

   public static ImageManager create(Context var0) {
      if (zac == null) {
         zac = new ImageManager(var0, false);
      }

      return zac;
   }

   public void loadImage(ImageView var1, int var2) {
      this.zaj(new zae(var1, var2));
   }

   public void loadImage(ImageView var1, Uri var2) {
      this.zaj(new zae(var1, var2));
   }

   public void loadImage(ImageView var1, Uri var2, int var3) {
      zae var4 = new zae(var1, var2);
      var4.zab = var3;
      this.zaj(var4);
   }

   public void loadImage(ImageManager.OnImageLoadedListener var1, Uri var2) {
      this.zaj(new zaf(var1, var2));
   }

   public void loadImage(ImageManager.OnImageLoadedListener var1, Uri var2, int var3) {
      zaf var4 = new zaf(var1, var2);
      var4.zab = var3;
      this.zaj(var4);
   }

   public final void zaj(zag var1) {
      Asserts.checkMainThread("ImageManager.loadImage() must be called in the main thread");
      new zab(this, var1).run();
   }

   private final class ImageReceiver extends ResultReceiver {
      final ImageManager zaa;
      private final Uri zab;
      private final ArrayList<zag> zac;

      ImageReceiver(ImageManager var1, Uri var2) {
         super(new zaq(Looper.getMainLooper()));
         this.zaa = var1;
         this.zab = var2;
         this.zac = new ArrayList<>();
      }

      public final void onReceiveResult(int var1, Bundle var2) {
         ParcelFileDescriptor var3 = (ParcelFileDescriptor)var2.getParcelable("com.google.android.gms.extra.fileDescriptor");
         ImageManager var4 = this.zaa;
         var4.zaf.execute(new zaa(var4, this.zab, var3));
      }

      public final void zab(zag var1) {
         Asserts.checkMainThread("ImageReceiver.addImageRequest() must be called in the main thread");
         this.zac.add(var1);
      }

      public final void zac(zag var1) {
         Asserts.checkMainThread("ImageReceiver.removeImageRequest() must be called in the main thread");
         this.zac.remove(var1);
      }

      public final void zad() {
         Intent var1 = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
         var1.setPackage("com.google.android.gms");
         var1.putExtra("com.google.android.gms.extras.uri", this.zab);
         var1.putExtra("com.google.android.gms.extras.resultReceiver", this);
         var1.putExtra("com.google.android.gms.extras.priority", 3);
         this.zaa.zad.sendBroadcast(var1);
      }
   }

   public interface OnImageLoadedListener {
      void onImageLoaded(Uri var1, Drawable var2, boolean var3);
   }
}
