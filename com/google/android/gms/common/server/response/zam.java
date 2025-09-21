package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zam extends AbstractSafeParcelable {
   public static final Creator<zam> CREATOR = new zak();
   final int zaa;
   final String zab;
   final FastJsonResponse.Field<?, ?> zac;

   zam(int var1, String var2, FastJsonResponse.Field<?, ?> var3) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
   }

   zam(String var1, FastJsonResponse.Field<?, ?> var2) {
      this.zaa = 1;
      this.zab = var1;
      this.zac = var2;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeString(var1, 2, this.zab, false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zac, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
