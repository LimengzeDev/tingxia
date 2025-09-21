package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.base.zai;
import com.google.android.gms.internal.base.zaj;
import java.lang.ref.WeakReference;

public final class zae extends zag {
   private final WeakReference<ImageView> zac;

   public zae(ImageView var1, int var2) {
      super(Uri.EMPTY, var2);
      Asserts.checkNotNull(var1);
      this.zac = new WeakReference<>(var1);
   }

   public zae(ImageView var1, Uri var2) {
      super(var2, 0);
      Asserts.checkNotNull(var1);
      this.zac = new WeakReference<>(var1);
   }

   @Override
   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof zae)) {
         return false;
      } else {
         zae var2 = (zae)var1;
         var1 = this.zac.get();
         ImageView var4 = var2.zac.get();
         return var4 != null && var1 != null && Objects.equal(var4, var1);
      }
   }

   @Override
   public final int hashCode() {
      return 0;
   }

   @Override
   protected final void zaa(Drawable var1, boolean var2, boolean var3, boolean var4) {
      ImageView var9 = this.zac.get();
      if (var9 != null) {
         if (!var3 && !var4 && var9 instanceof zaj) {
            zaj var11 = (zaj)var9;
            throw null;
         }

         boolean var6 = false;
         boolean var5 = var6;
         if (!var3) {
            if (var2) {
               var5 = var6;
            } else {
               var5 = true;
            }
         }

         Object var7 = var1;
         if (var5) {
            Drawable var8 = var9.getDrawable();
            if (var8 != null) {
               var7 = var8;
               if (var8 instanceof zai) {
                  var7 = ((zai)var8).zaa();
               }
            } else {
               var7 = null;
            }

            var7 = new zai((Drawable)var7, var1);
         }

         var9.setImageDrawable((Drawable)var7);
         if (var9 instanceof zaj) {
            zaj var10 = (zaj)var9;
            throw null;
         }

         if (var7 != null && var5) {
            ((zai)var7).zab(250);
            return;
         }
      }
   }
}
