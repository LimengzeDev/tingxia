package com.google.android.exoplayer2.source.dash.manifest;

import com.google.common.base.Objects;

public final class BaseUrl {
   public static final int DEFAULT_DVB_PRIORITY = 1;
   public static final int DEFAULT_WEIGHT = 1;
   public static final int PRIORITY_UNSET = Integer.MIN_VALUE;
   public final int priority;
   public final String serviceLocation;
   public final String url;
   public final int weight;

   public BaseUrl(String var1) {
      this(var1, var1, Integer.MIN_VALUE, 1);
   }

   public BaseUrl(String var1, String var2, int var3, int var4) {
      this.url = var1;
      this.serviceLocation = var2;
      this.priority = var3;
      this.weight = var4;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BaseUrl)) {
         return false;
      } else {
         var1 = var1;
         if (this.priority != var1.priority
            || this.weight != var1.weight
            || !Objects.equal(this.url, var1.url)
            || !Objects.equal(this.serviceLocation, var1.serviceLocation)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(new Object[]{this.url, this.serviceLocation, this.priority, this.weight});
   }
}
