package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import java.lang.ref.WeakReference;

public final class zaf extends zag {
   private final WeakReference<ImageManager.OnImageLoadedListener> zac;

   public zaf(ImageManager.OnImageLoadedListener var1, Uri var2) {
      super(var2, 0);
      Asserts.checkNotNull(var1);
      this.zac = new WeakReference<>(var1);
   }

   @Override
   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof zaf)) {
         return false;
      } else {
         zaf var2 = (zaf)var1;
         var1 = this.zac.get();
         ImageManager.OnImageLoadedListener var3 = var2.zac.get();
         return var3 != null && var1 != null && Objects.equal(var3, var1) && Objects.equal(var2.zaa, this.zaa);
      }
   }

   @Override
   public final int hashCode() {
      return Objects.hashCode(this.zaa);
   }

   @Override
   protected final void zaa(Drawable var1, boolean var2, boolean var3, boolean var4) {
      if (!var3) {
         ImageManager.OnImageLoadedListener var5 = this.zac.get();
         if (var5 != null) {
            var5.onImageLoaded(this.zaa.zaa, var1, var4);
         }
      }
   }
}
