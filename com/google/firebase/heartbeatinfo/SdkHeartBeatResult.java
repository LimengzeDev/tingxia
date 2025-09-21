package com.google.firebase.heartbeatinfo;

public abstract class SdkHeartBeatResult implements Comparable<SdkHeartBeatResult> {
   public static SdkHeartBeatResult create(String var0, long var1) {
      return new AutoValue_SdkHeartBeatResult(var0, var1);
   }

   public int compareTo(SdkHeartBeatResult var1) {
      byte var2;
      if (this.getMillis() < var1.getMillis()) {
         var2 = -1;
      } else {
         var2 = 1;
      }

      return var2;
   }

   public abstract long getMillis();

   public abstract String getSdkName();
}
