package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;

public class AvailabilityException extends Exception {
   private final ArrayMap<ApiKey<?>, ConnectionResult> zaa;

   public AvailabilityException(ArrayMap<ApiKey<?>, ConnectionResult> var1) {
      this.zaa = var1;
   }

   public ConnectionResult getConnectionResult(GoogleApi<? extends Api.ApiOptions> var1) {
      ApiKey var3 = var1.getApiKey();
      boolean var2;
      if (this.zaa.get(var3) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      String var5 = var3.zab();
      StringBuilder var4 = new StringBuilder(String.valueOf(var5).length() + 58);
      var4.append("The given API (");
      var4.append(var5);
      var4.append(") was not part of the availability request.");
      Preconditions.checkArgument(var2, var4.toString());
      return Preconditions.checkNotNull((ConnectionResult)this.zaa.get(var3));
   }

   public ConnectionResult getConnectionResult(HasApiKey<? extends Api.ApiOptions> var1) {
      ApiKey var4 = var1.getApiKey();
      boolean var2;
      if (this.zaa.get(var4) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      String var5 = var4.zab();
      StringBuilder var3 = new StringBuilder(String.valueOf(var5).length() + 58);
      var3.append("The given API (");
      var3.append(var5);
      var3.append(") was not part of the availability request.");
      Preconditions.checkArgument(var2, var3.toString());
      return Preconditions.checkNotNull((ConnectionResult)this.zaa.get(var4));
   }

   @Override
   public String getMessage() {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.zaa.keySet().iterator();
      boolean var1 = true;

      while (var3.hasNext()) {
         ApiKey var4 = (ApiKey)var3.next();
         ConnectionResult var5 = Preconditions.checkNotNull((ConnectionResult)this.zaa.get(var4));
         var1 &= var5.isSuccess() ^ true;
         String var8 = var4.zab();
         String var9 = String.valueOf(var5);
         StringBuilder var6 = new StringBuilder(String.valueOf(var8).length() + 2 + String.valueOf(var9).length());
         var6.append(var8);
         var6.append(": ");
         var6.append(var9);
         var2.add(var6.toString());
      }

      StringBuilder var7 = new StringBuilder();
      if (var1) {
         var7.append("None of the queried APIs are available. ");
      } else {
         var7.append("Some of the queried APIs are unavailable. ");
      }

      var7.append(TextUtils.join("; ", var2));
      return var7.toString();
   }
}
