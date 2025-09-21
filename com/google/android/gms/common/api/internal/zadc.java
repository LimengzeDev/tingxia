package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class zadc {
   public static final Status zaa = new Status(8, "The connection to Google Play services was lost");
   final Set<BasePendingResult<?>> zab = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
   private final zadb zac = new zadb(this);

   final void zaa(BasePendingResult<? extends Result> var1) {
      this.zab.add(var1);
      var1.zan(this.zac);
   }

   public final void zab() {
      Set var3 = this.zab;
      int var1 = 0;
      BasePendingResult[] var4 = var3.toArray(new BasePendingResult[0]);

      for (int var2 = var4.length; var1 < var2; var1++) {
         BasePendingResult var5 = var4[var1];
         var5.zan(null);
         if (var5.zam()) {
            this.zab.remove(var5);
         }
      }
   }
}
