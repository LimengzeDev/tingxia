package androidx.recyclerview.widget;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

public class SortedList<T> {
   private static final int CAPACITY_GROWTH = 10;
   private static final int DELETION = 2;
   private static final int INSERTION = 1;
   public static final int INVALID_POSITION = -1;
   private static final int LOOKUP = 4;
   private static final int MIN_CAPACITY = 10;
   private SortedList.BatchedCallback mBatchedCallback;
   private SortedList.Callback mCallback;
   T[] mData;
   private int mNewDataStart;
   private T[] mOldData;
   private int mOldDataSize;
   private int mOldDataStart;
   private int mSize;
   private final Class<T> mTClass;

   public SortedList(Class<T> var1, SortedList.Callback<T> var2) {
      this(var1, var2, 10);
   }

   public SortedList(Class<T> var1, SortedList.Callback<T> var2, int var3) {
      this.mTClass = var1;
      this.mData = (T[])((Object[])Array.newInstance(var1, var3));
      this.mCallback = var2;
      this.mSize = 0;
   }

   private int add(T var1, boolean var2) {
      int var4 = this.findIndexOf((T)var1, this.mData, 0, this.mSize, 1);
      int var3;
      if (var4 == -1) {
         var3 = 0;
      } else {
         var3 = var4;
         if (var4 < this.mSize) {
            Object var6 = this.mData[var4];
            var3 = var4;
            if (this.mCallback.areItemsTheSame(var6, var1)) {
               if (this.mCallback.areContentsTheSame(var6, var1)) {
                  this.mData[var4] = (T)var1;
                  return var4;
               }

               this.mData[var4] = (T)var1;
               SortedList.Callback var5 = this.mCallback;
               var5.onChanged(var4, 1, var5.getChangePayload(var6, var1));
               return var4;
            }
         }
      }

      this.addToData(var3, (T)var1);
      if (var2) {
         this.mCallback.onInserted(var3, 1);
      }

      return var3;
   }

   private void addAllInternal(T[] var1) {
      if (var1.length >= 1) {
         int var2 = this.sortAndDedup((T[])var1);
         if (this.mSize == 0) {
            this.mData = (T[])var1;
            this.mSize = var2;
            this.mCallback.onInserted(0, var2);
         } else {
            this.merge((T[])var1, var2);
         }
      }
   }

   private void addToData(int var1, T var2) {
      int var3 = this.mSize;
      if (var1 <= var3) {
         Object[] var4 = this.mData;
         if (var3 == var4.length) {
            var4 = (Object[])Array.newInstance(this.mTClass, var4.length + 10);
            System.arraycopy(this.mData, 0, var4, 0, var1);
            var4[var1] = var2;
            System.arraycopy(this.mData, var1, var4, var1 + 1, this.mSize - var1);
            this.mData = (T[])var4;
         } else {
            System.arraycopy(var4, var1, var4, var1 + 1, var3 - var1);
            this.mData[var1] = (T)var2;
         }

         this.mSize++;
      } else {
         var2 = new StringBuilder();
         var2.append("cannot add item to ");
         var2.append(var1);
         var2.append(" because size is ");
         var2.append(this.mSize);
         throw new IndexOutOfBoundsException(var2.toString());
      }
   }

   private T[] copyArray(T[] var1) {
      Object[] var2 = (Object[])Array.newInstance(this.mTClass, var1.length);
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return (T[])var2;
   }

   private int findIndexOf(T var1, T[] var2, int var3, int var4, int var5) {
      while (var3 < var4) {
         int var6 = (var3 + var4) / 2;
         Object var8 = var2[var6];
         int var7 = this.mCallback.compare(var8, var1);
         if (var7 < 0) {
            var3 = var6 + 1;
         } else {
            if (var7 == 0) {
               if (this.mCallback.areItemsTheSame(var8, var1)) {
                  return var6;
               }

               var3 = this.linearEqualitySearch((T)var1, var6, var3, var4);
               if (var5 == 1) {
                  if (var3 == -1) {
                     var3 = var6;
                  }

                  return var3;
               }

               return var3;
            }

            var4 = var6;
         }
      }

      if (var5 != 1) {
         var3 = -1;
      }

      return var3;
   }

   private int findSameItem(T var1, T[] var2, int var3, int var4) {
      while (var3 < var4) {
         if (this.mCallback.areItemsTheSame(var2[var3], var1)) {
            return var3;
         }

         var3++;
      }

      return -1;
   }

   private int linearEqualitySearch(T var1, int var2, int var3, int var4) {
      int var6 = var2 - 1;

      int var5;
      while (true) {
         var5 = var2;
         if (var6 < var3) {
            break;
         }

         Object var7 = this.mData[var6];
         if (this.mCallback.compare(var7, var1) != 0) {
            var5 = var2;
            break;
         }

         if (this.mCallback.areItemsTheSame(var7, var1)) {
            return var6;
         }

         var6--;
      }

      while (true) {
         var2 = var5 + 1;
         if (var2 >= var4) {
            break;
         }

         Object var9 = this.mData[var2];
         if (this.mCallback.compare(var9, var1) != 0) {
            break;
         }

         var5 = var2;
         if (this.mCallback.areItemsTheSame(var9, var1)) {
            return var2;
         }
      }

      return -1;
   }

   private void merge(T[] var1, int var2) {
      boolean var5 = this.mCallback instanceof SortedList.BatchedCallback ^ true;
      if (var5) {
         this.beginBatchedUpdates();
      }

      this.mOldData = this.mData;
      int var3 = 0;
      this.mOldDataStart = 0;
      int var4 = this.mSize;
      this.mOldDataSize = var4;
      this.mData = (T[])((Object[])Array.newInstance(this.mTClass, var4 + var2 + 10));
      this.mNewDataStart = 0;

      while (true) {
         var4 = this.mOldDataStart;
         int var6 = this.mOldDataSize;
         if (var4 >= var6 && var3 >= var2) {
            break;
         }

         if (var4 == var6) {
            var2 -= var3;
            System.arraycopy(var1, var3, this.mData, this.mNewDataStart, var2);
            var3 = this.mNewDataStart + var2;
            this.mNewDataStart = var3;
            this.mSize += var2;
            this.mCallback.onInserted(var3 - var2, var2);
            break;
         }

         if (var3 == var2) {
            var2 = var6 - var4;
            System.arraycopy(this.mOldData, var4, this.mData, this.mNewDataStart, var2);
            this.mNewDataStart += var2;
            break;
         }

         Object var7 = this.mOldData[var4];
         Object var8 = var1[var3];
         var4 = this.mCallback.compare(var7, var8);
         if (var4 > 0) {
            var7 = this.mData;
            var6 = this.mNewDataStart;
            var4 = var6 + 1;
            this.mNewDataStart = var4;
            ((Object[])var7)[var6] = var8;
            this.mSize++;
            var3++;
            this.mCallback.onInserted(var4 - 1, 1);
         } else if (var4 == 0 && this.mCallback.areItemsTheSame(var7, var8)) {
            Object[] var9 = this.mData;
            var4 = this.mNewDataStart++;
            var9[var4] = var8;
            var4 = var3 + 1;
            this.mOldDataStart++;
            var3 = var4;
            if (!this.mCallback.areContentsTheSame(var7, var8)) {
               SortedList.Callback var22 = this.mCallback;
               var22.onChanged(this.mNewDataStart - 1, 1, var22.getChangePayload(var7, var8));
               var3 = var4;
            }
         } else {
            var8 = this.mData;
            var4 = this.mNewDataStart++;
            ((Object[])var8)[var4] = var7;
            this.mOldDataStart++;
         }
      }

      this.mOldData = null;
      if (var5) {
         this.endBatchedUpdates();
      }
   }

   private boolean remove(T var1, boolean var2) {
      int var3 = this.findIndexOf((T)var1, this.mData, 0, this.mSize, 2);
      if (var3 == -1) {
         return false;
      } else {
         this.removeItemAtIndex(var3, var2);
         return true;
      }
   }

   private void removeItemAtIndex(int var1, boolean var2) {
      Object[] var4 = this.mData;
      System.arraycopy(var4, var1 + 1, var4, var1, this.mSize - var1 - 1);
      int var3 = this.mSize - 1;
      this.mSize = var3;
      this.mData[var3] = null;
      if (var2) {
         this.mCallback.onRemoved(var1, 1);
      }
   }

   private void replaceAllInsert(T var1) {
      Object[] var3 = this.mData;
      int var2 = this.mNewDataStart;
      var3[var2] = var1;
      this.mNewDataStart = ++var2;
      this.mSize++;
      this.mCallback.onInserted(var2 - 1, 1);
   }

   private void replaceAllInternal(T[] var1) {
      boolean var2 = this.mCallback instanceof SortedList.BatchedCallback ^ true;
      if (var2) {
         this.beginBatchedUpdates();
      }

      this.mOldDataStart = 0;
      this.mOldDataSize = this.mSize;
      this.mOldData = this.mData;
      this.mNewDataStart = 0;
      int var4 = this.sortAndDedup((T[])var1);
      this.mData = (T[])((Object[])Array.newInstance(this.mTClass, var4));

      while (true) {
         int var3 = this.mNewDataStart;
         if (var3 >= var4 && this.mOldDataStart >= this.mOldDataSize) {
            break;
         }

         int var6 = this.mOldDataStart;
         int var5 = this.mOldDataSize;
         if (var6 >= var5) {
            var4 -= var3;
            System.arraycopy(var1, var3, this.mData, var3, var4);
            this.mNewDataStart += var4;
            this.mSize += var4;
            this.mCallback.onInserted(var3, var4);
            break;
         }

         if (var3 >= var4) {
            var4 = var5 - var6;
            this.mSize -= var4;
            this.mCallback.onRemoved(var3, var4);
            break;
         }

         Object var8 = this.mOldData[var6];
         Object var7 = var1[var3];
         var3 = this.mCallback.compare(var8, var7);
         if (var3 < 0) {
            this.replaceAllRemove();
         } else if (var3 > 0) {
            this.replaceAllInsert((T)var7);
         } else if (!this.mCallback.areItemsTheSame(var8, var7)) {
            this.replaceAllRemove();
            this.replaceAllInsert((T)var7);
         } else {
            Object[] var9 = this.mData;
            var3 = this.mNewDataStart;
            var9[var3] = var7;
            this.mOldDataStart++;
            this.mNewDataStart = var3 + 1;
            if (!this.mCallback.areContentsTheSame(var8, var7)) {
               SortedList.Callback var14 = this.mCallback;
               var14.onChanged(this.mNewDataStart - 1, 1, var14.getChangePayload(var8, var7));
            }
         }
      }

      this.mOldData = null;
      if (var2) {
         this.endBatchedUpdates();
      }
   }

   private void replaceAllRemove() {
      this.mSize--;
      this.mOldDataStart++;
      this.mCallback.onRemoved(this.mNewDataStart, 1);
   }

   private int sortAndDedup(T[] var1) {
      if (var1.length == 0) {
         return 0;
      } else {
         Arrays.sort(var1, this.mCallback);
         int var3 = 1;
         int var2 = 1;

         for (int var4 = 0; var3 < var1.length; var3++) {
            Object var6 = var1[var3];
            if (this.mCallback.compare(var1[var4], var6) == 0) {
               int var5 = this.findSameItem((T)var6, (T[])var1, var4, var2);
               if (var5 != -1) {
                  var1[var5] = var6;
               } else {
                  if (var2 != var3) {
                     var1[var2] = var6;
                  }

                  var2++;
               }
            } else {
               if (var2 != var3) {
                  var1[var2] = var6;
               }

               var4 = var2++;
            }
         }

         return var2;
      }
   }

   private void throwIfInMutationOperation() {
      if (this.mOldData != null) {
         throw new IllegalStateException("Data cannot be mutated in the middle of a batch update operation such as addAll or replaceAll.");
      }
   }

   public int add(T var1) {
      this.throwIfInMutationOperation();
      return this.add((T)var1, true);
   }

   public void addAll(Collection<T> var1) {
      this.addAll((T[])var1.toArray((T[])((Object[])Array.newInstance(this.mTClass, var1.size()))), true);
   }

   public void addAll(T... var1) {
      this.addAll((T[])var1, false);
   }

   public void addAll(T[] var1, boolean var2) {
      this.throwIfInMutationOperation();
      if (var1.length != 0) {
         if (var2) {
            this.addAllInternal((T[])var1);
         } else {
            this.addAllInternal(this.copyArray((T[])var1));
         }
      }
   }

   public void beginBatchedUpdates() {
      this.throwIfInMutationOperation();
      SortedList.Callback var1 = this.mCallback;
      if (!(var1 instanceof SortedList.BatchedCallback)) {
         if (this.mBatchedCallback == null) {
            this.mBatchedCallback = new SortedList.BatchedCallback(var1);
         }

         this.mCallback = this.mBatchedCallback;
      }
   }

   public void clear() {
      this.throwIfInMutationOperation();
      int var1 = this.mSize;
      if (var1 != 0) {
         Arrays.fill(this.mData, 0, var1, null);
         this.mSize = 0;
         this.mCallback.onRemoved(0, var1);
      }
   }

   public void endBatchedUpdates() {
      this.throwIfInMutationOperation();
      SortedList.Callback var1 = this.mCallback;
      if (var1 instanceof SortedList.BatchedCallback) {
         ((SortedList.BatchedCallback)var1).dispatchLastEvent();
      }

      var1 = this.mCallback;
      SortedList.BatchedCallback var2 = this.mBatchedCallback;
      if (var1 == var2) {
         this.mCallback = var2.mWrappedCallback;
      }
   }

   public T get(int var1) throws IndexOutOfBoundsException {
      if (var1 < this.mSize && var1 >= 0) {
         Object[] var4 = this.mOldData;
         if (var4 != null) {
            int var2 = this.mNewDataStart;
            if (var1 >= var2) {
               return (T)var4[var1 - var2 + this.mOldDataStart];
            }
         }

         return this.mData[var1];
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Asked to get item at ");
         var3.append(var1);
         var3.append(" but size is ");
         var3.append(this.mSize);
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public int indexOf(T var1) {
      if (this.mOldData != null) {
         int var2 = this.findIndexOf((T)var1, this.mData, 0, this.mNewDataStart, 4);
         if (var2 != -1) {
            return var2;
         } else {
            var2 = this.findIndexOf((T)var1, this.mOldData, this.mOldDataStart, this.mOldDataSize, 4);
            return var2 != -1 ? var2 - this.mOldDataStart + this.mNewDataStart : -1;
         }
      } else {
         return this.findIndexOf((T)var1, this.mData, 0, this.mSize, 4);
      }
   }

   public void recalculatePositionOfItemAt(int var1) {
      this.throwIfInMutationOperation();
      Object var3 = this.get(var1);
      this.removeItemAtIndex(var1, false);
      int var2 = this.add((T)var3, false);
      if (var1 != var2) {
         this.mCallback.onMoved(var1, var2);
      }
   }

   public boolean remove(T var1) {
      this.throwIfInMutationOperation();
      return this.remove((T)var1, true);
   }

   public T removeItemAt(int var1) {
      this.throwIfInMutationOperation();
      Object var2 = this.get(var1);
      this.removeItemAtIndex(var1, true);
      return (T)var2;
   }

   public void replaceAll(Collection<T> var1) {
      this.replaceAll((T[])var1.toArray((T[])((Object[])Array.newInstance(this.mTClass, var1.size()))), true);
   }

   public void replaceAll(T... var1) {
      this.replaceAll((T[])var1, false);
   }

   public void replaceAll(T[] var1, boolean var2) {
      this.throwIfInMutationOperation();
      if (var2) {
         this.replaceAllInternal((T[])var1);
      } else {
         this.replaceAllInternal(this.copyArray((T[])var1));
      }
   }

   public int size() {
      return this.mSize;
   }

   public void updateItemAt(int var1, T var2) {
      this.throwIfInMutationOperation();
      Object var4 = this.get(var1);
      boolean var3;
      if (var4 != var2 && this.mCallback.areContentsTheSame(var4, var2)) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      if (var4 != var2 && this.mCallback.compare(var4, var2) == 0) {
         this.mData[var1] = (T)var2;
         if (var3) {
            SortedList.Callback var7 = this.mCallback;
            var7.onChanged(var1, 1, var7.getChangePayload(var4, var2));
         }
      } else {
         if (var3) {
            SortedList.Callback var5 = this.mCallback;
            var5.onChanged(var1, 1, var5.getChangePayload(var4, var2));
         }

         this.removeItemAtIndex(var1, false);
         var3 = this.add((T)var2, false);
         if (var1 != var3) {
            this.mCallback.onMoved(var1, var3);
         }
      }
   }

   public static class BatchedCallback<T2> extends SortedList.Callback<T2> {
      private final BatchingListUpdateCallback mBatchingListUpdateCallback;
      final SortedList.Callback<T2> mWrappedCallback;

      public BatchedCallback(SortedList.Callback<T2> var1) {
         this.mWrappedCallback = var1;
         this.mBatchingListUpdateCallback = new BatchingListUpdateCallback(var1);
      }

      @Override
      public boolean areContentsTheSame(T2 var1, T2 var2) {
         return this.mWrappedCallback.areContentsTheSame((T2)var1, (T2)var2);
      }

      @Override
      public boolean areItemsTheSame(T2 var1, T2 var2) {
         return this.mWrappedCallback.areItemsTheSame((T2)var1, (T2)var2);
      }

      @Override
      public int compare(T2 var1, T2 var2) {
         return this.mWrappedCallback.compare((T2)var1, (T2)var2);
      }

      public void dispatchLastEvent() {
         this.mBatchingListUpdateCallback.dispatchLastEvent();
      }

      @Override
      public Object getChangePayload(T2 var1, T2 var2) {
         return this.mWrappedCallback.getChangePayload((T2)var1, (T2)var2);
      }

      @Override
      public void onChanged(int var1, int var2) {
         this.mBatchingListUpdateCallback.onChanged(var1, var2, null);
      }

      @Override
      public void onChanged(int var1, int var2, Object var3) {
         this.mBatchingListUpdateCallback.onChanged(var1, var2, var3);
      }

      @Override
      public void onInserted(int var1, int var2) {
         this.mBatchingListUpdateCallback.onInserted(var1, var2);
      }

      @Override
      public void onMoved(int var1, int var2) {
         this.mBatchingListUpdateCallback.onMoved(var1, var2);
      }

      @Override
      public void onRemoved(int var1, int var2) {
         this.mBatchingListUpdateCallback.onRemoved(var1, var2);
      }
   }

   public abstract static class Callback<T2> implements Comparator<T2>, ListUpdateCallback {
      public abstract boolean areContentsTheSame(T2 var1, T2 var2);

      public abstract boolean areItemsTheSame(T2 var1, T2 var2);

      @Override
      public abstract int compare(T2 var1, T2 var2);

      public Object getChangePayload(T2 var1, T2 var2) {
         return null;
      }

      public abstract void onChanged(int var1, int var2);

      @Override
      public void onChanged(int var1, int var2, Object var3) {
         this.onChanged(var1, var2);
      }
   }
}
