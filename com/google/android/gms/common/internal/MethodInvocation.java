package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class MethodInvocation extends AbstractSafeParcelable {
   public static final Creator<MethodInvocation> CREATOR = new zan();
   private final int zaa;
   private final int zab;
   private final int zac;
   private final long zad;
   private final long zae;
   private final String zaf;
   private final String zag;
   private final int zah;
   private final int zai;

   @Deprecated
   public MethodInvocation(int var1, int var2, int var3, long var4, long var6, String var8, String var9, int var10) {
      this(var1, var2, var3, var4, var6, var8, var9, var10, -1);
   }

   public MethodInvocation(int var1, int var2, int var3, long var4, long var6, String var8, String var9, int var10, int var11) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
      this.zad = var4;
      this.zae = var6;
      this.zaf = var8;
      this.zag = var9;
      this.zah = var10;
      this.zai = var11;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeInt(var1, 2, this.zab);
      SafeParcelWriter.writeInt(var1, 3, this.zac);
      SafeParcelWriter.writeLong(var1, 4, this.zad);
      SafeParcelWriter.writeLong(var1, 5, this.zae);
      SafeParcelWriter.writeString(var1, 6, this.zaf, false);
      SafeParcelWriter.writeString(var1, 7, this.zag, false);
      SafeParcelWriter.writeInt(var1, 8, this.zah);
      SafeParcelWriter.writeInt(var1, 9, this.zai);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
