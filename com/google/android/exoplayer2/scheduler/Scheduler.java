package com.google.android.exoplayer2.scheduler;

public interface Scheduler {
   boolean cancel();

   Requirements getSupportedRequirements(Requirements var1);

   boolean schedule(Requirements var1, String var2, String var3);
}
