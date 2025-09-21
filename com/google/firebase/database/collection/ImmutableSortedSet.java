package com.google.firebase.database.collection;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public class ImmutableSortedSet<T> implements Iterable<T> {
   private final ImmutableSortedMap<T, Void> map;

   private ImmutableSortedSet(ImmutableSortedMap<T, Void> var1) {
      this.map = var1;
   }

   public ImmutableSortedSet(List<T> var1, Comparator<T> var2) {
      this.map = ImmutableSortedMap.Builder.buildFrom(var1, Collections.emptyMap(), ImmutableSortedMap.Builder.identityTranslator(), var2);
   }

   public boolean contains(T var1) {
      return this.map.containsKey((T)var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ImmutableSortedSet)) {
         return false;
      } else {
         var1 = var1;
         return this.map.equals(var1.map);
      }
   }

   public T getMaxEntry() {
      return this.map.getMaxKey();
   }

   public T getMinEntry() {
      return this.map.getMinKey();
   }

   public T getPredecessorEntry(T var1) {
      return this.map.getPredecessorKey((T)var1);
   }

   @Override
   public int hashCode() {
      return this.map.hashCode();
   }

   public int indexOf(T var1) {
      return this.map.indexOf((T)var1);
   }

   public ImmutableSortedSet<T> insert(T var1) {
      return new ImmutableSortedSet<>(this.map.insert((T)var1, null));
   }

   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   @Override
   public Iterator<T> iterator() {
      return new ImmutableSortedSet.WrappedEntryIterator<>(this.map.iterator());
   }

   public Iterator<T> iteratorFrom(T var1) {
      return new ImmutableSortedSet.WrappedEntryIterator<>(this.map.iteratorFrom((T)var1));
   }

   public ImmutableSortedSet<T> remove(T var1) {
      var1 = this.map.remove((T)var1);
      ImmutableSortedSet var3;
      if (var1 == this.map) {
         var3 = this;
      } else {
         var3 = new ImmutableSortedSet(var1);
      }

      return var3;
   }

   public Iterator<T> reverseIterator() {
      return new ImmutableSortedSet.WrappedEntryIterator<>(this.map.reverseIterator());
   }

   public Iterator<T> reverseIteratorFrom(T var1) {
      return new ImmutableSortedSet.WrappedEntryIterator<>(this.map.reverseIteratorFrom((T)var1));
   }

   public int size() {
      return this.map.size();
   }

   public ImmutableSortedSet<T> unionWith(ImmutableSortedSet<T> var1) {
      ImmutableSortedSet var2;
      if (this.size() < var1.size()) {
         var2 = this;
      } else {
         var2 = var1;
         var1 = this;
      }

      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         var1 = var1.insert(var4.next());
      }

      return var1;
   }

   private static class WrappedEntryIterator<T> implements Iterator<T> {
      final Iterator<Entry<T, Void>> iterator;

      public WrappedEntryIterator(Iterator<Entry<T, Void>> var1) {
         this.iterator = var1;
      }

      @Override
      public boolean hasNext() {
         return this.iterator.hasNext();
      }

      @Override
      public T next() {
         return this.iterator.next().getKey();
      }

      @Override
      public void remove() {
         this.iterator.remove();
      }
   }
}
