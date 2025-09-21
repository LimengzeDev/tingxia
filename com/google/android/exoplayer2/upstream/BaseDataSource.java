package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;

public abstract class BaseDataSource implements DataSource {
   private DataSpec dataSpec;
   private final boolean isNetwork;
   private int listenerCount;
   private final ArrayList<TransferListener> listeners;

   protected BaseDataSource(boolean var1) {
      this.isNetwork = var1;
      this.listeners = new ArrayList<>(1);
   }

   @Override
   public final void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      if (!this.listeners.contains(var1)) {
         this.listeners.add(var1);
         this.listenerCount++;
      }
   }

   protected final void bytesTransferred(int var1) {
      DataSpec var3 = (DataSpec)Util.castNonNull(this.dataSpec);

      for (int var2 = 0; var2 < this.listenerCount; var2++) {
         this.listeners.get(var2).onBytesTransferred(this, var3, this.isNetwork, var1);
      }
   }

   protected final void transferEnded() {
      DataSpec var2 = (DataSpec)Util.castNonNull(this.dataSpec);

      for (int var1 = 0; var1 < this.listenerCount; var1++) {
         this.listeners.get(var1).onTransferEnd(this, var2, this.isNetwork);
      }

      this.dataSpec = null;
   }

   protected final void transferInitializing(DataSpec var1) {
      for (int var2 = 0; var2 < this.listenerCount; var2++) {
         this.listeners.get(var2).onTransferInitializing(this, var1, this.isNetwork);
      }
   }

   protected final void transferStarted(DataSpec var1) {
      this.dataSpec = var1;

      for (int var2 = 0; var2 < this.listenerCount; var2++) {
         this.listeners.get(var2).onTransferStart(this, var1, this.isNetwork);
      }
   }
}
