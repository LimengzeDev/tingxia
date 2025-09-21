package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zav extends AbstractSafeParcelable {
   public static final Creator<zav> CREATOR = new zaw();
   final int zaa;
   final IBinder zab;
   private final ConnectionResult zac;
   private final boolean zad;
   private final boolean zae;

   zav(int var1, IBinder var2, ConnectionResult var3, boolean var4, boolean var5) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
      this.zad = var4;
      this.zae = var5;
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (!(var1 instanceof zav)) {
         return false;
      } else {
         var1 = var1;
         return this.zac.equals(var1.zac) && Objects.equal(this.zab(), var1.zab());
      }
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeIBinder(var1, 2, this.zab, false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zac, var2, false);
      SafeParcelWriter.writeBoolean(var1, 4, this.zad);
      SafeParcelWriter.writeBoolean(var1, 5, this.zae);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final ConnectionResult zaa() {
      return this.zac;
   }

   public final IAccountAccessor zab() {
      IBinder var1 = this.zab;
      return var1 == null ? null : IAccountAccessor.Stub.asInterface(var1);
   }

   public final boolean zac() {
      return this.zad;
   }

   public final boolean zad() {
      return this.zae;
   }
}
