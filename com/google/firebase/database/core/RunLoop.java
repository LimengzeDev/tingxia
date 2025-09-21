package com.google.firebase.database.core;

import java.util.concurrent.ScheduledFuture;

public interface RunLoop {
   void restart();

   ScheduledFuture schedule(Runnable var1, long var2);

   void scheduleNow(Runnable var1);

   void shutdown();
}
