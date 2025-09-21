package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;

interface StableIdStorage {
   StableIdStorage.StableIdLookup createStableIdLookup();

   public static class IsolatedStableIdStorage implements StableIdStorage {
      long mNextStableId = 0L;

      @Override
      public StableIdStorage.StableIdLookup createStableIdLookup() {
         return new StableIdStorage.IsolatedStableIdStorage.WrapperStableIdLookup(this);
      }

      long obtainId() {
         return (long)(this.mNextStableId++);
      }

      class WrapperStableIdLookup implements StableIdStorage.StableIdLookup {
         private final LongSparseArray<Long> mLocalToGlobalLookup;
         final StableIdStorage.IsolatedStableIdStorage this$0;

         WrapperStableIdLookup(StableIdStorage.IsolatedStableIdStorage var1) {
            this.this$0 = var1;
            this.mLocalToGlobalLookup = new LongSparseArray<>();
         }

         @Override
         public long localToGlobal(long var1) {
            Long var4 = this.mLocalToGlobalLookup.get(var1);
            Long var3 = var4;
            if (var4 == null) {
               var3 = this.this$0.obtainId();
               this.mLocalToGlobalLookup.put(var1, var3);
            }

            return var3;
         }
      }
   }

   public static class NoStableIdStorage implements StableIdStorage {
      private final StableIdStorage.StableIdLookup mNoIdLookup = new StableIdStorage.StableIdLookup(this) {
         final StableIdStorage.NoStableIdStorage this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public long localToGlobal(long var1) {
            return -1L;
         }
      };

      @Override
      public StableIdStorage.StableIdLookup createStableIdLookup() {
         return this.mNoIdLookup;
      }
   }

   public static class SharedPoolStableIdStorage implements StableIdStorage {
      private final StableIdStorage.StableIdLookup mSameIdLookup = new StableIdStorage.StableIdLookup(this) {
         final StableIdStorage.SharedPoolStableIdStorage this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public long localToGlobal(long var1) {
            return var1;
         }
      };

      @Override
      public StableIdStorage.StableIdLookup createStableIdLookup() {
         return this.mSameIdLookup;
      }
   }

   public interface StableIdLookup {
      long localToGlobal(long var1);
   }
}
