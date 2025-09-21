package io.objectbox.sync;

import javax.annotation.Nullable;

public abstract class ConnectivityMonitor {
   @Nullable
   private SyncClient syncClient;

   public final void notifyConnectionAvailable() {
      SyncClient var1 = this.syncClient;
      if (var1 != null) {
         var1.notifyConnectionAvailable();
      }
   }

   public void onObserverRemoved() {
   }

   public void onObserverSet() {
   }

   void removeObserver() {
      this.syncClient = null;
      this.onObserverRemoved();
   }

   void setObserver(SyncClient var1) {
      if (var1 != null) {
         this.syncClient = var1;
         this.onObserverSet();
      } else {
         throw new IllegalArgumentException("Sync client must not be null");
      }
   }
}
