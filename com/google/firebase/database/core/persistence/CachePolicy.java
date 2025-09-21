package com.google.firebase.database.core.persistence;

public interface CachePolicy {
   CachePolicy NONE = new CachePolicy() {
      @Override
      public long getMaxNumberOfQueriesToKeep() {
         return Long.MAX_VALUE;
      }

      @Override
      public float getPercentOfQueriesToPruneAtOnce() {
         return 0.0F;
      }

      @Override
      public boolean shouldCheckCacheSize(long var1) {
         return false;
      }

      @Override
      public boolean shouldPrune(long var1, long var3) {
         return false;
      }
   };

   long getMaxNumberOfQueriesToKeep();

   float getPercentOfQueriesToPruneAtOnce();

   boolean shouldCheckCacheSize(long var1);

   boolean shouldPrune(long var1, long var3);
}
