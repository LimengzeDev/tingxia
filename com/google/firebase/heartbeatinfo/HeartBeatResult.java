package com.google.firebase.heartbeatinfo;

import java.util.List;

public abstract class HeartBeatResult {
   public static HeartBeatResult create(String var0, List<String> var1) {
      return new AutoValue_HeartBeatResult(var0, var1);
   }

   public abstract List<String> getUsedDates();

   public abstract String getUserAgent();
}
