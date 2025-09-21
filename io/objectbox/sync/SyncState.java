package io.objectbox.sync;

public enum SyncState {
   CONNECTED,
   CREATED,
   DEAD,
   DISCONNECTED,
   LOGGED_IN,
   STARTED,
   STOPPED,
   UNKNOWN;

   private static final SyncState[] $VALUES;
   public final int id;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      SyncState var5 = new SyncState(0);
      UNKNOWN = var5;
      SyncState var0 = new SyncState(1);
      CREATED = var0;
      SyncState var1 = new SyncState(2);
      STARTED = var1;
      SyncState var3 = new SyncState(3);
      CONNECTED = var3;
      SyncState var6 = new SyncState(4);
      LOGGED_IN = var6;
      SyncState var4 = new SyncState(5);
      DISCONNECTED = var4;
      SyncState var2 = new SyncState(6);
      STOPPED = var2;
      SyncState var7 = new SyncState(7);
      DEAD = var7;
      $VALUES = new SyncState[]{var5, var0, var1, var3, var6, var4, var2, var7};
   }

   private SyncState(int var3) {
      this.id = var3;
   }

   public static SyncState fromId(int var0) {
      for (SyncState var3 : values()) {
         if (var3.id == var0) {
            return var3;
         }
      }

      return UNKNOWN;
   }
}
