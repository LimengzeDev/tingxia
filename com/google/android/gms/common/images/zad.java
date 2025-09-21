package com.google.android.gms.common.images;

import android.net.Uri;
import com.google.android.gms.common.internal.Objects;

final class zad {
   public final Uri zaa;

   public zad(Uri var1) {
      this.zaa = var1;
   }

   @Override
   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof zad) ? false : Objects.equal(((zad)var1).zaa, this.zaa);
      }
   }

   @Override
   public final int hashCode() {
      return Objects.hashCode(this.zaa);
   }
}
