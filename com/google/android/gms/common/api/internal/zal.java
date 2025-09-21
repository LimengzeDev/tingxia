package com.google.android.gms.common.api.internal;

import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import java.util.Set;

public final class zal {
   private final ArrayMap<ApiKey<?>, ConnectionResult> zaa;
   private final ArrayMap<ApiKey<?>, String> zab = new ArrayMap();
   private final TaskCompletionSource<Map<ApiKey<?>, String>> zac = new TaskCompletionSource<>();
   private int zad;
   private boolean zae = false;

   public zal(Iterable<? extends HasApiKey<?>> var1) {
      this.zaa = new ArrayMap();

      for (HasApiKey var2 : var1) {
         this.zaa.put(var2.getApiKey(), null);
      }

      this.zad = this.zaa.keySet().size();
   }

   public final Task<Map<ApiKey<?>, String>> zaa() {
      return this.zac.getTask();
   }

   public final Set<ApiKey<?>> zab() {
      return this.zaa.keySet();
   }

   public final void zac(ApiKey<?> var1, ConnectionResult var2, String var3) {
      this.zaa.put(var1, var2);
      this.zab.put(var1, var3);
      this.zad--;
      if (!var2.isSuccess()) {
         this.zae = true;
      }

      if (this.zad == 0) {
         if (this.zae) {
            AvailabilityException var4 = new AvailabilityException(this.zaa);
            this.zac.setException(var4);
            return;
         }

         this.zac.setResult(this.zab);
      }
   }
}
