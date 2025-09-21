package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.PriorityTaskManager;

@Deprecated
public final class PriorityDataSourceFactory implements DataSource$Factory {
   private final int priority;
   private final PriorityTaskManager priorityTaskManager;
   private final DataSource$Factory upstreamFactory;

   public PriorityDataSourceFactory(DataSource$Factory var1, PriorityTaskManager var2, int var3) {
      this.upstreamFactory = var1;
      this.priorityTaskManager = var2;
      this.priority = var3;
   }

   public PriorityDataSource createDataSource() {
      return new PriorityDataSource(this.upstreamFactory.createDataSource(), this.priorityTaskManager, this.priority);
   }
}
