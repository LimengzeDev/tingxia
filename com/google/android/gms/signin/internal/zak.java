package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zak extends AbstractSafeParcelable {
   public static final Creator<zak> CREATOR = new zal();
   final int zaa;
   private final ConnectionResult zab;
   private final zav zac;

   zak(int var1, ConnectionResult var2, zav var3) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeParcelable(var1, 2, this.zab, var2, false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zac, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final ConnectionResult zaa() {
      return this.zab;
   }

   public final zav zab() {
      return this.zac;
   }
}
