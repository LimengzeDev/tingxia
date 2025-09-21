package com.google.firebase.database.core.persistence;

public class LRUCachePolicy implements CachePolicy {
   private static final long MAX_NUMBER_OF_PRUNABLE_QUERIES_TO_KEEP = 1000L;
   private static final float PERCENT_OF_QUERIES_TO_PRUNE_AT_ONCE = 0.2F;
   private static final long SERVER_UPDATES_BETWEEN_CACHE_SIZE_CHECKS = 1000L;
   public final long maxSizeBytes;

   public LRUCachePolicy(long var1) {
      this.maxSizeBytes = var1;
   }

   @Override
   public long getMaxNumberOfQueriesToKeep() {
      return 1000L;
   }

   @Override
   public float getPercentOfQueriesToPruneAtOnce() {
      return 0.2F;
   }

   @Override
   public boolean shouldCheckCacheSize(long var1) {
      boolean var3;
      if (var1 > 1000L) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public boolean shouldPrune(long var1, long var3) {
      boolean var5;
      if (var1 <= this.maxSizeBytes && var3 <= 1000L) {
         var5 = false;
      } else {
         var5 = true;
      }

      return var5;
   }
}
