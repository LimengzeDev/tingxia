package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {
   public static final Creator<StringToIntConverter> CREATOR = new zad();
   final int zaa;
   private final HashMap<String, Integer> zab;
   private final SparseArray<String> zac;

   public StringToIntConverter() {
      this.zaa = 1;
      this.zab = new HashMap<>();
      this.zac = new SparseArray();
   }

   StringToIntConverter(int var1, ArrayList<zac> var2) {
      this.zaa = var1;
      this.zab = new HashMap<>();
      this.zac = new SparseArray();
      int var3 = var2.size();

      for (int var5 = 0; var5 < var3; var5++) {
         zac var4 = (zac)var2.get(var5);
         this.add(var4.zab, var4.zac);
      }
   }

   public StringToIntConverter add(String var1, int var2) {
      this.zab.put(var1, var2);
      this.zac.put(var2, var1);
      return this;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      ArrayList var5 = new ArrayList();

      for (String var4 : this.zab.keySet()) {
         var5.add(new zac(var4, this.zab.get(var4)));
      }

      SafeParcelWriter.writeTypedList(var1, 2, var5, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   @Override
   public final int zaa() {
      return 7;
   }

   @Override
   public final int zab() {
      return 0;
   }
}
