package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Objects;

final class zabs {
   private final ApiKey<?> zaa;
   private final Feature zab;

   @Override
   public final boolean equals(Object var1) {
      if (var1 != null && var1 instanceof zabs) {
         var1 = var1;
         if (Objects.equal(this.zaa, var1.zaa) && Objects.equal(this.zab, var1.zab)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public final int hashCode() {
      return Objects.hashCode(this.zaa, this.zab);
   }

   @Override
   public final String toString() {
      return Objects.toStringHelper(this).add("key", this.zaa).add("feature", this.zab).toString();
   }
}
