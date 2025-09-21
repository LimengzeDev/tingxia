package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class PriorityDataSource implements DataSource {
   private final int priority;
   private final PriorityTaskManager priorityTaskManager;
   private final DataSource upstream;

   public PriorityDataSource(DataSource var1, PriorityTaskManager var2, int var3) {
      this.upstream = Assertions.checkNotNull(var1);
      this.priorityTaskManager = Assertions.checkNotNull(var2);
      this.priority = var3;
   }

   public void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      this.upstream.addTransferListener(var1);
   }

   public void close() throws IOException {
      this.upstream.close();
   }

   public Map<String, List<String>> getResponseHeaders() {
      return this.upstream.getResponseHeaders();
   }

   public Uri getUri() {
      return this.upstream.getUri();
   }

   public long open(DataSpec var1) throws IOException {
      this.priorityTaskManager.proceedOrThrow(this.priority);
      return this.upstream.open(var1);
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      this.priorityTaskManager.proceedOrThrow(this.priority);
      return this.upstream.read(var1, var2, var3);
   }

   public static final class Factory implements DataSource$Factory {
      private final int priority;
      private final PriorityTaskManager priorityTaskManager;
      private final DataSource$Factory upstreamFactory;

      public Factory(DataSource$Factory var1, PriorityTaskManager var2, int var3) {
         this.upstreamFactory = var1;
         this.priorityTaskManager = var2;
         this.priority = var3;
      }

      public PriorityDataSource createDataSource() {
         return new PriorityDataSource(this.upstreamFactory.createDataSource(), this.priorityTaskManager, this.priority);
      }
   }
}
