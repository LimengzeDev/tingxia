package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public final class zal extends AbstractSafeParcelable {
   public static final Creator<zal> CREATOR = new zap();
   final int zaa;
   final String zab;
   final ArrayList<zam> zac;

   zal(int var1, String var2, ArrayList<zam> var3) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
   }

   zal(String var1, Map<String, FastJsonResponse.Field<?, ?>> var2) {
      this.zaa = 1;
      this.zab = var1;
      ArrayList var5;
      if (var2 == null) {
         var5 = null;
      } else {
         ArrayList var3 = new ArrayList();
         Iterator var4 = var2.keySet().iterator();

         while (true) {
            var5 = var3;
            if (!var4.hasNext()) {
               break;
            }

            var1 = (String)var4.next();
            var3.add(new zam(var1, (FastJsonResponse.Field<?, ?>)var2.get(var1)));
         }
      }

      this.zac = var5;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeString(var1, 2, this.zab, false);
      SafeParcelWriter.writeTypedList(var1, 3, this.zac, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
