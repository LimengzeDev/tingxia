package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;

final class SpannedData<V> {
   private int memoizedReadIndex;
   private final Consumer<V> removeCallback;
   private final SparseArray<V> spans = new SparseArray();

   public SpannedData() {
      this(SpannedData$$ExternalSyntheticLambda0.INSTANCE);
   }

   public SpannedData(Consumer<V> var1) {
      this.removeCallback = var1;
      this.memoizedReadIndex = -1;
   }

   public void appendSpan(int var1, V var2) {
      int var3 = this.memoizedReadIndex;
      boolean var5 = false;
      if (var3 == -1) {
         boolean var4;
         if (this.spans.size() == 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkState(var4);
         this.memoizedReadIndex = 0;
      }

      if (this.spans.size() > 0) {
         SparseArray var6 = this.spans;
         var3 = var6.keyAt(var6.size() - 1);
         boolean var9 = var5;
         if (var1 >= var3) {
            var9 = true;
         }

         Assertions.checkArgument(var9);
         if (var3 == var1) {
            Consumer var7 = this.removeCallback;
            var6 = this.spans;
            var7.accept(var6.valueAt(var6.size() - 1));
         }
      }

      this.spans.append(var1, var2);
   }

   public void clear() {
      for (int var1 = 0; var1 < this.spans.size(); var1++) {
         this.removeCallback.accept((V)this.spans.valueAt(var1));
      }

      this.memoizedReadIndex = -1;
      this.spans.clear();
   }

   public void discardFrom(int var1) {
      for (int var2 = this.spans.size() - 1; var2 >= 0 && var1 < this.spans.keyAt(var2); var2--) {
         this.removeCallback.accept((V)this.spans.valueAt(var2));
         this.spans.removeAt(var2);
      }

      if (this.spans.size() > 0) {
         var1 = Math.min(this.memoizedReadIndex, this.spans.size() - 1);
      } else {
         var1 = -1;
      }

      this.memoizedReadIndex = var1;
   }

   public void discardTo(int var1) {
      int var2 = 0;

      while (var2 < this.spans.size() - 1) {
         SparseArray var4 = this.spans;
         int var3 = var2 + 1;
         if (var1 < var4.keyAt(var3)) {
            break;
         }

         this.removeCallback.accept((V)this.spans.valueAt(var2));
         this.spans.removeAt(var2);
         var2 = this.memoizedReadIndex;
         if (var2 > 0) {
            this.memoizedReadIndex = var2 - 1;
         }

         var2 = var3;
      }
   }

   public V get(int var1) {
      if (this.memoizedReadIndex == -1) {
         this.memoizedReadIndex = 0;
      }

      while (true) {
         int var2 = this.memoizedReadIndex;
         if (var2 <= 0 || var1 >= this.spans.keyAt(var2)) {
            while (this.memoizedReadIndex < this.spans.size() - 1 && var1 >= this.spans.keyAt(this.memoizedReadIndex + 1)) {
               this.memoizedReadIndex++;
            }

            return (V)this.spans.valueAt(this.memoizedReadIndex);
         }

         this.memoizedReadIndex--;
      }
   }

   public V getEndValue() {
      SparseArray var1 = this.spans;
      return (V)var1.valueAt(var1.size() - 1);
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.spans.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
