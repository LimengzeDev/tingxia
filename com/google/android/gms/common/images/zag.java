package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zak;

public abstract class zag {
   final zad zaa;
   protected int zab = 0;

   public zag(Uri var1, int var2) {
      this.zaa = new zad(var1);
      this.zab = var2;
   }

   protected abstract void zaa(Drawable var1, boolean var2, boolean var3, boolean var4);

   final void zab(Context var1, zak var2, boolean var3) {
      int var4 = this.zab;
      Drawable var5;
      if (var4 != 0) {
         var5 = var1.getResources().getDrawable(var4);
      } else {
         var5 = null;
      }

      this.zaa(var5, var3, false, false);
   }

   final void zac(Context var1, Bitmap var2, boolean var3) {
      Asserts.checkNotNull(var2);
      this.zaa(new BitmapDrawable(var1.getResources(), var2), false, false, true);
   }
}
