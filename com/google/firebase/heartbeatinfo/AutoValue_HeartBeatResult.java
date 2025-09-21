package com.google.firebase.heartbeatinfo;

import java.util.List;
import java.util.Objects;

final class AutoValue_HeartBeatResult extends HeartBeatResult {
   private final List<String> usedDates;
   private final String userAgent;

   AutoValue_HeartBeatResult(String var1, List<String> var2) {
      Objects.requireNonNull(var1, "Null userAgent");
      this.userAgent = var1;
      Objects.requireNonNull(var2, "Null usedDates");
      this.usedDates = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof HeartBeatResult)) {
         return false;
      } else {
         var1 = var1;
         if (!this.userAgent.equals(var1.getUserAgent()) || !this.usedDates.equals(var1.getUsedDates())) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public List<String> getUsedDates() {
      return this.usedDates;
   }

   @Override
   public String getUserAgent() {
      return this.userAgent;
   }

   @Override
   public int hashCode() {
      return (this.userAgent.hashCode() ^ 1000003) * 1000003 ^ this.usedDates.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HeartBeatResult{userAgent=");
      var1.append(this.userAgent);
      var1.append(", usedDates=");
      var1.append(this.usedDates);
      var1.append("}");
      return var1.toString();
   }
}
