package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

final class zaap extends zaav {
   final zaaw zaa;
   private final ArrayList<Api.Client> zac;

   public zaap(ArrayList<Api.Client> var1, ArrayList var2) {
      super(var1, null);
      this.zaa = var1;
      this.zac = var2;
   }

   @Override
   public final void zaa() {
      zaaw var3 = this.zaa;
      zaaw.zak(var3).zag.zad = zaaw.zao(var3);
      ArrayList var4 = this.zac;
      int var2 = var4.size();

      for (int var1 = 0; var1 < var2; var1++) {
         Api.Client var5 = (Api.Client)var4.get(var1);
         var3 = this.zaa;
         var5.getRemoteService(zaaw.zam(var3), zaaw.zak(var3).zag.zad);
      }
   }
}
