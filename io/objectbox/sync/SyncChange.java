package io.objectbox.sync;

public class SyncChange {
   final long[] changedIds;
   final int entityTypeId;
   final long[] removedIds;

   public SyncChange(int var1, long[] var2, long[] var3) {
      this.entityTypeId = var1;
      this.changedIds = var2;
      this.removedIds = var3;
   }

   @Deprecated
   public SyncChange(long var1, long[] var3, long[] var4) {
      this.entityTypeId = (int)var1;
      this.changedIds = var3;
      this.removedIds = var4;
   }

   public long[] getChangedIds() {
      return this.changedIds;
   }

   public int getEntityTypeId() {
      return this.entityTypeId;
   }

   public long[] getRemovedIds() {
      return this.removedIds;
   }
}
