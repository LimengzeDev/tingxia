package androidx.arch.core.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {
   private SafeIterableMap.Entry<K, V> mEnd;
   private WeakHashMap<SafeIterableMap.SupportRemove<K, V>, Boolean> mIterators = new WeakHashMap<>();
   private int mSize = 0;
   SafeIterableMap.Entry<K, V> mStart;

   public Iterator<Map.Entry<K, V>> descendingIterator() {
      SafeIterableMap.DescendingIterator var1 = new SafeIterableMap.DescendingIterator<>(this.mEnd, this.mStart);
      this.mIterators.put(var1, false);
      return var1;
   }

   public Map.Entry<K, V> eldest() {
      return this.mStart;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SafeIterableMap)) {
         return false;
      } else {
         SafeIterableMap var3 = (SafeIterableMap)var1;
         if (this.size() != var3.size()) {
            return false;
         } else {
            var1 = this.iterator();
            Iterator var4 = var3.iterator();

            while (var1.hasNext() && var4.hasNext()) {
               Map.Entry var5 = (Map.Entry)var1.next();
               Object var7 = var4.next();
               if (var5 == null && var7 != null || var5 != null && !var5.equals(var7)) {
                  return false;
               }
            }

            if (var1.hasNext() || var4.hasNext()) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   protected SafeIterableMap.Entry<K, V> get(K var1) {
      SafeIterableMap.Entry var2 = this.mStart;

      while (var2 != null && !var2.mKey.equals(var1)) {
         var2 = var2.mNext;
      }

      return var2;
   }

   @Override
   public int hashCode() {
      Iterator var2 = this.iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Map.Entry)var2.next()).hashCode();
      }

      return var1;
   }

   @Override
   public Iterator<Map.Entry<K, V>> iterator() {
      SafeIterableMap.AscendingIterator var1 = new SafeIterableMap.AscendingIterator<>(this.mStart, this.mEnd);
      this.mIterators.put(var1, false);
      return var1;
   }

   public SafeIterableMap<K, V>.IteratorWithAdditions iteratorWithAdditions() {
      SafeIterableMap.IteratorWithAdditions var1 = new SafeIterableMap.IteratorWithAdditions(this);
      this.mIterators.put(var1, false);
      return var1;
   }

   public Map.Entry<K, V> newest() {
      return this.mEnd;
   }

   protected SafeIterableMap.Entry<K, V> put(K var1, V var2) {
      var2 = new SafeIterableMap.Entry<>(var1, var2);
      this.mSize++;
      var1 = this.mEnd;
      if (var1 == null) {
         this.mStart = var2;
         this.mEnd = var2;
         return var2;
      } else {
         var1.mNext = var2;
         var2.mPrevious = this.mEnd;
         this.mEnd = var2;
         return var2;
      }
   }

   public V putIfAbsent(K var1, V var2) {
      SafeIterableMap.Entry var3 = this.get((K)var1);
      if (var3 != null) {
         return var3.mValue;
      } else {
         this.put((K)var1, (V)var2);
         return null;
      }
   }

   public V remove(K var1) {
      SafeIterableMap.Entry var2 = this.get((K)var1);
      if (var2 == null) {
         return null;
      } else {
         this.mSize--;
         if (!this.mIterators.isEmpty()) {
            var1 = this.mIterators.keySet().iterator();

            while (var1.hasNext()) {
               ((SafeIterableMap.SupportRemove)var1.next()).supportRemove(var2);
            }
         }

         if (var2.mPrevious != null) {
            var2.mPrevious.mNext = var2.mNext;
         } else {
            this.mStart = var2.mNext;
         }

         if (var2.mNext != null) {
            var2.mNext.mPrevious = var2.mPrevious;
         } else {
            this.mEnd = var2.mPrevious;
         }

         var2.mNext = null;
         var2.mPrevious = null;
         return var2.mValue;
      }
   }

   public int size() {
      return this.mSize;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("[");
      Iterator var1 = this.iterator();

      while (var1.hasNext()) {
         var2.append(((Map.Entry)var1.next()).toString());
         if (var1.hasNext()) {
            var2.append(", ");
         }
      }

      var2.append("]");
      return var2.toString();
   }

   static class AscendingIterator<K, V> extends SafeIterableMap.ListIterator<K, V> {
      AscendingIterator(SafeIterableMap.Entry<K, V> var1, SafeIterableMap.Entry<K, V> var2) {
         super(var1, var2);
      }

      @Override
      SafeIterableMap.Entry<K, V> backward(SafeIterableMap.Entry<K, V> var1) {
         return var1.mPrevious;
      }

      @Override
      SafeIterableMap.Entry<K, V> forward(SafeIterableMap.Entry<K, V> var1) {
         return var1.mNext;
      }
   }

   private static class DescendingIterator<K, V> extends SafeIterableMap.ListIterator<K, V> {
      DescendingIterator(SafeIterableMap.Entry<K, V> var1, SafeIterableMap.Entry<K, V> var2) {
         super(var1, var2);
      }

      @Override
      SafeIterableMap.Entry<K, V> backward(SafeIterableMap.Entry<K, V> var1) {
         return var1.mNext;
      }

      @Override
      SafeIterableMap.Entry<K, V> forward(SafeIterableMap.Entry<K, V> var1) {
         return var1.mPrevious;
      }
   }

   static class Entry<K, V> implements Map.Entry<K, V> {
      final K mKey;
      SafeIterableMap.Entry<K, V> mNext;
      SafeIterableMap.Entry<K, V> mPrevious;
      final V mValue;

      Entry(K var1, V var2) {
         this.mKey = (K)var1;
         this.mValue = (V)var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof SafeIterableMap.Entry)) {
            return false;
         } else {
            var1 = var1;
            if (!this.mKey.equals(var1.mKey) || !this.mValue.equals(var1.mValue)) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public K getKey() {
         return this.mKey;
      }

      @Override
      public V getValue() {
         return this.mValue;
      }

      @Override
      public int hashCode() {
         return this.mKey.hashCode() ^ this.mValue.hashCode();
      }

      @Override
      public V setValue(V var1) {
         throw new UnsupportedOperationException("An entry modification is not supported");
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.mKey);
         var1.append("=");
         var1.append(this.mValue);
         return var1.toString();
      }
   }

   private class IteratorWithAdditions implements Iterator<Map.Entry<K, V>>, SafeIterableMap.SupportRemove<K, V> {
      private boolean mBeforeStart;
      private SafeIterableMap.Entry<K, V> mCurrent;
      final SafeIterableMap this$0;

      IteratorWithAdditions(SafeIterableMap var1) {
         this.this$0 = var1;
         this.mBeforeStart = true;
      }

      @Override
      public boolean hasNext() {
         boolean var3 = this.mBeforeStart;
         boolean var2 = true;
         boolean var1 = true;
         if (var3) {
            if (this.this$0.mStart == null) {
               var1 = false;
            }

            return var1;
         } else {
            SafeIterableMap.Entry var4 = this.mCurrent;
            if (var4 != null && var4.mNext != null) {
               var1 = var2;
            } else {
               var1 = false;
            }

            return var1;
         }
      }

      public Map.Entry<K, V> next() {
         if (this.mBeforeStart) {
            this.mBeforeStart = false;
            this.mCurrent = this.this$0.mStart;
         } else {
            SafeIterableMap.Entry var1 = this.mCurrent;
            if (var1 != null) {
               var1 = var1.mNext;
            } else {
               var1 = null;
            }

            this.mCurrent = var1;
         }

         return this.mCurrent;
      }

      @Override
      public void supportRemove(SafeIterableMap.Entry<K, V> var1) {
         SafeIterableMap.Entry var3 = this.mCurrent;
         if (var1 == var3) {
            var1 = var3.mPrevious;
            this.mCurrent = var1;
            boolean var2;
            if (var1 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            this.mBeforeStart = var2;
         }
      }
   }

   private abstract static class ListIterator<K, V> implements Iterator<Map.Entry<K, V>>, SafeIterableMap.SupportRemove<K, V> {
      SafeIterableMap.Entry<K, V> mExpectedEnd;
      SafeIterableMap.Entry<K, V> mNext;

      ListIterator(SafeIterableMap.Entry<K, V> var1, SafeIterableMap.Entry<K, V> var2) {
         this.mExpectedEnd = var2;
         this.mNext = var1;
      }

      private SafeIterableMap.Entry<K, V> nextNode() {
         SafeIterableMap.Entry var1 = this.mNext;
         SafeIterableMap.Entry var2 = this.mExpectedEnd;
         return var1 != var2 && var2 != null ? this.forward(var1) : null;
      }

      abstract SafeIterableMap.Entry<K, V> backward(SafeIterableMap.Entry<K, V> var1);

      abstract SafeIterableMap.Entry<K, V> forward(SafeIterableMap.Entry<K, V> var1);

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.mNext != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<K, V> next() {
         SafeIterableMap.Entry var1 = this.mNext;
         this.mNext = this.nextNode();
         return var1;
      }

      @Override
      public void supportRemove(SafeIterableMap.Entry<K, V> var1) {
         if (this.mExpectedEnd == var1 && var1 == this.mNext) {
            this.mNext = null;
            this.mExpectedEnd = null;
         }

         SafeIterableMap.Entry var2 = this.mExpectedEnd;
         if (var2 == var1) {
            this.mExpectedEnd = this.backward(var2);
         }

         if (this.mNext == var1) {
            this.mNext = this.nextNode();
         }
      }
   }

   interface SupportRemove<K, V> {
      void supportRemove(SafeIterableMap.Entry<K, V> var1);
   }
}
