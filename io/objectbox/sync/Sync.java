package io.objectbox.sync;

import io.objectbox.BoxStore;
import io.objectbox.sync.server.SyncServerBuilder;

public final class Sync {
   private Sync() {
   }

   public static SyncBuilder client(BoxStore var0, String var1, SyncCredentials var2) {
      return new SyncBuilder(var0, var1, var2);
   }

   public static boolean isAvailable() {
      return BoxStore.isSyncAvailable();
   }

   public static boolean isServerAvailable() {
      return BoxStore.isSyncServerAvailable();
   }

   public static SyncServerBuilder server(BoxStore var0, String var1, SyncCredentials var2) {
      return new SyncServerBuilder(var0, var1, var2);
   }
}
