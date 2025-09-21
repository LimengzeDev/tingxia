package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

public class TelemetryData extends AbstractSafeParcelable {
   public static final Creator<TelemetryData> CREATOR = new zaab();
   private final int zaa;
   @Nullable
   private List<MethodInvocation> zab;

   public TelemetryData(int var1, @Nullable List<MethodInvocation> var2) {
      this.zaa = var1;
      this.zab = var2;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeTypedList(var1, 2, this.zab, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   public final int zaa() {
      return this.zaa;
   }

   public final List<MethodInvocation> zab() {
      return this.zab;
   }

   public final void zac(MethodInvocation var1) {
      if (this.zab == null) {
         this.zab = new ArrayList<>();
      }

      this.zab.add(var1);
   }
}
