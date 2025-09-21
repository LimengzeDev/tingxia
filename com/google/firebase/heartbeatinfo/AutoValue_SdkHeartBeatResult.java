package com.google.firebase.heartbeatinfo;

import java.util.Objects;

final class AutoValue_SdkHeartBeatResult extends SdkHeartBeatResult {
   private final long millis;
   private final String sdkName;

   AutoValue_SdkHeartBeatResult(String var1, long var2) {
      Objects.requireNonNull(var1, "Null sdkName");
      this.sdkName = var1;
      this.millis = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SdkHeartBeatResult)) {
         return false;
      } else {
         var1 = var1;
         if (!this.sdkName.equals(var1.getSdkName()) || this.millis != var1.getMillis()) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public long getMillis() {
      return this.millis;
   }

   @Override
   public String getSdkName() {
      return this.sdkName;
   }

   @Override
   public int hashCode() {
      int var1 = this.sdkName.hashCode();
      long var2 = this.millis;
      return (var1 ^ 1000003) * 1000003 ^ (int)(var2 ^ var2 >>> 32);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SdkHeartBeatResult{sdkName=");
      var1.append(this.sdkName);
      var1.append(", millis=");
      var1.append(this.millis);
      var1.append("}");
      return var1.toString();
   }
}
