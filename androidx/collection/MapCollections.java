package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;

abstract class MapCollections<K, V> {
   MapCollections<K, V>.EntrySet mEntrySet;
   MapCollections<K, V>.KeySet mKeySet;
   MapCollections<K, V>.ValuesCollection mValues;

   public static <K, V> boolean containsAllHelper(Map<K, V> var0, Collection<?> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (!var0.containsKey(var2.next())) {
            return false;
         }
      }

      return true;
   }

   public static <T> boolean equalsSetHelper(Set<T> var0, Object var1) {
      boolean var2 = true;
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Set) {
         var1 = var1;

         boolean var3;
         try {
            if (var0.size() != var1.size()) {
               return false;
            }

            var3 = var0.containsAll(var1);
         } catch (ClassCastException | NullPointerException var4) {
            return false;
         }

         return var3 ? var2 : false;
      } else {
         return false;
      }
   }

   public static <K, V> boolean removeAllHelper(Map<K, V> var0, Collection<?> var1) {
      int var2 = var0.size();
      Iterator var4 = var1.iterator();

      while (var4.hasNext()) {
         var0.remove(var4.next());
      }

      boolean var3;
      if (var2 != var0.size()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static <K, V> boolean retainAllHelper(Map<K, V> var0, Collection<?> var1) {
      int var2 = var0.size();
      Iterator var4 = var0.keySet().iterator();

      while (var4.hasNext()) {
         if (!var1.contains(var4.next())) {
            var4.remove();
         }
      }

      boolean var3;
      if (var2 != var0.size()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   protected abstract void colClear();

   protected abstract Object colGetEntry(int var1, int var2);

   protected abstract Map<K, V> colGetMap();

   protected abstract int colGetSize();

   protected abstract int colIndexOfKey(Object var1);

   protected abstract int colIndexOfValue(Object var1);

   protected abstract void colPut(K var1, V var2);

   protected abstract void colRemoveAt(int var1);

   protected abstract V colSetValue(int var1, V var2);

   public Set<Entry<K, V>> getEntrySet() {
      if (this.mEntrySet == null) {
         this.mEntrySet = new MapCollections.EntrySet(this);
      }

      return this.mEntrySet;
   }

   public Set<K> getKeySet() {
      if (this.mKeySet == null) {
         this.mKeySet = new MapCollections.KeySet(this);
      }

      return this.mKeySet;
   }

   public Collection<V> getValues() {
      if (this.mValues == null) {
         this.mValues = new MapCollections.ValuesCollection(this);
      }

      return this.mValues;
   }

   public Object[] toArrayHelper(int var1) {
      int var3 = this.colGetSize();
      Object[] var4 = new Object[var3];

      for (int var2 = 0; var2 < var3; var2++) {
         var4[var2] = this.colGetEntry(var2, var1);
      }

      return var4;
   }

   public <T> T[] toArrayHelper(T[] var1, int var2) {
      int var4 = this.colGetSize();
      Object[] var5 = var1;
      if (var1.length < var4) {
         var5 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var4);
      }

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3] = this.colGetEntry(var3, var2);
      }

      if (var5.length > var4) {
         var5[var4] = null;
      }

      return (T[])var5;
   }

   final class ArrayIterator<T> implements Iterator<T> {
      boolean mCanRemove;
      int mIndex;
      final int mOffset;
      int mSize;
      final MapCollections this$0;

      ArrayIterator(MapCollections var1, int var2) {
         this.this$0 = var1;
         this.mCanRemove = false;
         this.mOffset = var2;
         this.mSize = var1.colGetSize();
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.mIndex < this.mSize) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public T next() {
         if (this.hasNext()) {
            Object var1 = this.this$0.colGetEntry(this.mIndex, this.mOffset);
            this.mIndex++;
            this.mCanRemove = true;
            return (T)var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         if (this.mCanRemove) {
            int var1 = this.mIndex - 1;
            this.mIndex = var1;
            this.mSize--;
            this.mCanRemove = false;
            this.this$0.colRemoveAt(var1);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   final class EntrySet implements Set<Entry<K, V>> {
      final MapCollections this$0;

      EntrySet(MapCollections var1) {
         this.this$0 = var1;
      }

      public boolean add(Entry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends Entry<K, V>> var1) {
         int var2 = this.this$0.colGetSize();

         for (Entry var5 : var1) {
            this.this$0.colPut(var5.getKey(), var5.getValue());
         }

         boolean var3;
         if (var2 != this.this$0.colGetSize()) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      @Override
      public void clear() {
         this.this$0.colClear();
      }

      @Override
      public boolean contains(Object var1) {
         if (!(var1 instanceof Entry)) {
            return false;
         } else {
            var1 = var1;
            int var2 = this.this$0.colIndexOfKey(var1.getKey());
            return var2 < 0 ? false : ContainerHelpers.equal(this.this$0.colGetEntry(var2, 1), var1.getValue());
         }
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            if (!this.contains(var2.next())) {
               return false;
            }
         }

         return true;
      }

      @Override
      public boolean equals(Object var1) {
         return MapCollections.equalsSetHelper(this, var1);
      }

      @Override
      public int hashCode() {
         int var1 = this.this$0.colGetSize() - 1;

         int var2;
         for (var2 = 0; var1 >= 0; var1--) {
            Object var5 = this.this$0.colGetEntry(var1, 0);
            Object var6 = this.this$0.colGetEntry(var1, 1);
            int var3;
            if (var5 == null) {
               var3 = 0;
            } else {
               var3 = var5.hashCode();
            }

            int var4;
            if (var6 == null) {
               var4 = 0;
            } else {
               var4 = var6.hashCode();
            }

            var2 += var3 ^ var4;
         }

         return var2;
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.this$0.colGetSize() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return this.this$0.new MapIterator(this.this$0);
      }

      @Override
      public boolean remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int size() {
         return this.this$0.colGetSize();
      }

      @Override
      public Object[] toArray() {
         throw new UnsupportedOperationException();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         throw new UnsupportedOperationException();
      }
   }

   final class KeySet implements Set<K> {
      final MapCollections this$0;

      KeySet(MapCollections var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean add(K var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends K> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         this.this$0.colClear();
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2;
         if (this.this$0.colIndexOfKey(var1) >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         return MapCollections.containsAllHelper(this.this$0.colGetMap(), var1);
      }

      @Override
      public boolean equals(Object var1) {
         return MapCollections.equalsSetHelper(this, var1);
      }

      @Override
      public int hashCode() {
         int var1 = this.this$0.colGetSize() - 1;

         int var2;
         for (var2 = 0; var1 >= 0; var1--) {
            Object var4 = this.this$0.colGetEntry(var1, 0);
            int var3;
            if (var4 == null) {
               var3 = 0;
            } else {
               var3 = var4.hashCode();
            }

            var2 += var3;
         }

         return var2;
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.this$0.colGetSize() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Iterator<K> iterator() {
         return this.this$0.new ArrayIterator<>(this.this$0, 0);
      }

      @Override
      public boolean remove(Object var1) {
         int var2 = this.this$0.colIndexOfKey(var1);
         if (var2 >= 0) {
            this.this$0.colRemoveAt(var2);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         return MapCollections.removeAllHelper(this.this$0.colGetMap(), var1);
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         return MapCollections.retainAllHelper(this.this$0.colGetMap(), var1);
      }

      @Override
      public int size() {
         return this.this$0.colGetSize();
      }

      @Override
      public Object[] toArray() {
         return this.this$0.toArrayHelper(0);
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.this$0.toArrayHelper(var1, 0);
      }
   }

   final class MapIterator implements Iterator<Entry<K, V>>, Entry<K, V> {
      int mEnd;
      boolean mEntryValid;
      int mIndex;
      final MapCollections this$0;

      MapIterator(MapCollections var1) {
         this.this$0 = var1;
         this.mEntryValid = false;
         this.mEnd = var1.colGetSize() - 1;
         this.mIndex = -1;
      }

      @Override
      public boolean equals(Object var1) {
         if (this.mEntryValid) {
            boolean var2 = var1 instanceof Entry;
            boolean var3 = false;
            if (!var2) {
               return false;
            } else {
               var1 = var1;
               var2 = var3;
               if (ContainerHelpers.equal(var1.getKey(), this.this$0.colGetEntry(this.mIndex, 0))) {
                  var2 = var3;
                  if (ContainerHelpers.equal(var1.getValue(), this.this$0.colGetEntry(this.mIndex, 1))) {
                     var2 = true;
                  }
               }

               return var2;
            }
         } else {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         }
      }

      @Override
      public K getKey() {
         if (this.mEntryValid) {
            return (K)this.this$0.colGetEntry(this.mIndex, 0);
         } else {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         }
      }

      @Override
      public V getValue() {
         if (this.mEntryValid) {
            return (V)this.this$0.colGetEntry(this.mIndex, 1);
         } else {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         }
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.mIndex < this.mEnd) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public int hashCode() {
         if (this.mEntryValid) {
            MapCollections var3 = this.this$0;
            int var1 = this.mIndex;
            int var2 = 0;
            Object var6 = var3.colGetEntry(var1, 0);
            Object var4 = this.this$0.colGetEntry(this.mIndex, 1);
            if (var6 == null) {
               var1 = 0;
            } else {
               var1 = var6.hashCode();
            }

            if (var4 != null) {
               var2 = var4.hashCode();
            }

            return var1 ^ var2;
         } else {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         }
      }

      public Entry<K, V> next() {
         if (this.hasNext()) {
            this.mIndex++;
            this.mEntryValid = true;
            return this;
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         if (this.mEntryValid) {
            this.this$0.colRemoveAt(this.mIndex);
            this.mIndex--;
            this.mEnd--;
            this.mEntryValid = false;
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public V setValue(V var1) {
         if (this.mEntryValid) {
            return (V)this.this$0.colSetValue(this.mIndex, var1);
         } else {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
         }
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getKey());
         var1.append("=");
         var1.append(this.getValue());
         return var1.toString();
      }
   }

   final class ValuesCollection implements Collection<V> {
      final MapCollections this$0;

      ValuesCollection(MapCollections var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean add(V var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void clear() {
         this.this$0.colClear();
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2;
         if (this.this$0.colIndexOfValue(var1) >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean containsAll(Collection<?> var1) {
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            if (!this.contains(var2.next())) {
               return false;
            }
         }

         return true;
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.this$0.colGetSize() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Iterator<V> iterator() {
         return this.this$0.new ArrayIterator<>(this.this$0, 1);
      }

      @Override
      public boolean remove(Object var1) {
         int var2 = this.this$0.colIndexOfValue(var1);
         if (var2 >= 0) {
            this.this$0.colRemoveAt(var2);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean removeAll(Collection<?> var1) {
         int var3 = this.this$0.colGetSize();
         int var2 = 0;
         boolean var6 = false;

         while (var2 < var3) {
            int var4 = var3;
            int var5 = var2;
            if (var1.contains(this.this$0.colGetEntry(var2, 1))) {
               this.this$0.colRemoveAt(var2);
               var5 = var2 - 1;
               var4 = var3 - 1;
               var6 = true;
            }

            var2 = var5 + 1;
            var3 = var4;
         }

         return var6;
      }

      @Override
      public boolean retainAll(Collection<?> var1) {
         int var3 = this.this$0.colGetSize();
         int var2 = 0;
         boolean var6 = false;

         while (var2 < var3) {
            int var4 = var3;
            int var5 = var2;
            if (!var1.contains(this.this$0.colGetEntry(var2, 1))) {
               this.this$0.colRemoveAt(var2);
               var5 = var2 - 1;
               var4 = var3 - 1;
               var6 = true;
            }

            var2 = var5 + 1;
            var3 = var4;
         }

         return var6;
      }

      @Override
      public int size() {
         return this.this$0.colGetSize();
      }

      @Override
      public Object[] toArray() {
         return this.this$0.toArrayHelper(1);
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.this$0.toArrayHelper(var1, 1);
      }
   }
}
