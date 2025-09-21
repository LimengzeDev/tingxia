package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zai extends AbstractSafeParcelable {
   public static final Creator<zai> CREATOR = new zaj();
   final int zaa;
   final zat zab;

   zai(int var1, zat var2) {
      this.zaa = var1;
      this.zab = var2;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeParcelable(var1, 2, this.zab, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
