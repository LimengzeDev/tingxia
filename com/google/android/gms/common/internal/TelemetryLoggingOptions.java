package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;

public class TelemetryLoggingOptions implements Api.ApiOptions.Optional {
   public static final TelemetryLoggingOptions zaa = builder().build();
   private final String zab;

   public static TelemetryLoggingOptions.Builder builder() {
      return new TelemetryLoggingOptions.Builder(null);
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof TelemetryLoggingOptions)) {
         return false;
      } else {
         var1 = var1;
         return Objects.equal(this.zab, var1.zab);
      }
   }

   @Override
   public final int hashCode() {
      return Objects.hashCode(this.zab);
   }

   public final Bundle zaa() {
      Bundle var2 = new Bundle();
      String var1 = this.zab;
      if (var1 != null) {
         var2.putString("api", var1);
      }

      return var2;
   }

   public static class Builder {
      private String zaa;

      private Builder() {
      }

      public TelemetryLoggingOptions build() {
         return new TelemetryLoggingOptions(this.zaa, null);
      }

      public TelemetryLoggingOptions.Builder setApi(String var1) {
         this.zaa = var1;
         return this;
      }
   }
}
