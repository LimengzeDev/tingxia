package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class zan extends AbstractSafeParcelable {
   public static final Creator<zan> CREATOR = new zao();
   final int zaa;
   private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> zab;
   private final String zac;

   zan(int var1, ArrayList<zal> var2, String var3) {
      this.zaa = var1;
      HashMap var11 = new HashMap();
      int var5 = var2.size();

      for (int var12 = 0; var12 < var5; var12++) {
         zal var7 = (zal)var2.get(var12);
         String var8 = var7.zab;
         HashMap var9 = new HashMap();
         int var6 = Preconditions.checkNotNull(var7.zac).size();

         for (int var4 = 0; var4 < var6; var4++) {
            zam var10 = var7.zac.get(var4);
            var9.put(var10.zab, var10.zac);
         }

         var11.put(var8, var9);
      }

      this.zab = var11;
      this.zac = Preconditions.checkNotNull(var3);
      this.zad();
   }

   public zan(java.lang.Class<? extends FastJsonResponse> var1) {
      this.zaa = 1;
      this.zab = new HashMap<>();
      this.zac = Preconditions.checkNotNull(var1.getCanonicalName());
   }

   @Override
   public final String toString() {
      StringBuilder var2 = new StringBuilder();

      for (String var3 : this.zab.keySet()) {
         var2.append(var3);
         var2.append(":\n");
         Map var6 = this.zab.get(var3);

         for (String var4 : var6.keySet()) {
            var2.append("  ");
            var2.append(var4);
            var2.append(": ");
            var2.append(var6.get(var4));
         }
      }

      return var2.toString();
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      ArrayList var3 = new ArrayList();

      for (String var4 : this.zab.keySet()) {
         var3.add(new zal(var4, this.zab.get(var4)));
      }

      SafeParcelWriter.writeTypedList(var1, 2, var3, false);
      SafeParcelWriter.writeString(var1, 3, this.zac, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   public final String zaa() {
      return this.zac;
   }

   public final Map<String, FastJsonResponse.Field<?, ?>> zab(String var1) {
      return this.zab.get(var1);
   }

   public final void zac() {
      for (String var6 : this.zab.keySet()) {
         Map var1 = this.zab.get(var6);
         HashMap var2 = new HashMap();

         for (String var3 : var1.keySet()) {
            var2.put(var3, ((FastJsonResponse.Field)var1.get(var3)).zab());
         }

         this.zab.put(var6, var2);
      }
   }

   public final void zad() {
      for (String var2 : this.zab.keySet()) {
         Map var4 = this.zab.get(var2);
         Iterator var3 = var4.keySet().iterator();

         while (var3.hasNext()) {
            ((FastJsonResponse.Field)var4.get((String)var3.next())).zai(this);
         }
      }
   }

   public final void zae(java.lang.Class<? extends FastJsonResponse> var1, Map<String, FastJsonResponse.Field<?, ?>> var2) {
      this.zab.put(Preconditions.checkNotNull(var1.getCanonicalName()), var2);
   }

   public final boolean zaf(java.lang.Class<? extends FastJsonResponse> var1) {
      return this.zab.containsKey(Preconditions.checkNotNull(var1.getCanonicalName()));
   }
}
