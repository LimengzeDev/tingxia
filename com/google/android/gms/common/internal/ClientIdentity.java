package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class ClientIdentity extends AbstractSafeParcelable {
   public static final Creator<ClientIdentity> CREATOR = new zaa();
   public final String packageName;
   public final int uid;

   public ClientIdentity(int var1, String var2) {
      this.uid = var1;
      this.packageName = var2;
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ClientIdentity)) {
         return false;
      } else {
         var1 = var1;
         return var1.uid == this.uid && Objects.equal(var1.packageName, this.packageName);
      }
   }

   @Override
   public final int hashCode() {
      return this.uid;
   }

   @Override
   public final String toString() {
      int var1 = this.uid;
      String var3 = this.packageName;
      StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 12);
      var2.append(var1);
      var2.append(":");
      var2.append(var3);
      return var2.toString();
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.uid);
      SafeParcelWriter.writeString(var1, 2, this.packageName, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
