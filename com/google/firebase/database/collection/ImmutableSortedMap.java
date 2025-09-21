package com.google.firebase.database.collection;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public abstract class ImmutableSortedMap<K, V> implements Iterable<Entry<K, V>> {
   public abstract boolean containsKey(K var1);

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ImmutableSortedMap)) {
         return false;
      } else {
         ImmutableSortedMap var2 = (ImmutableSortedMap)var1;
         if (!this.getComparator().equals(var2.getComparator())) {
            return false;
         } else if (this.size() != var2.size()) {
            return false;
         } else {
            var1 = this.iterator();
            Iterator var4 = var2.iterator();

            while (var1.hasNext()) {
               if (!((Entry)var1.next()).equals(var4.next())) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public abstract V get(K var1);

   public abstract Comparator<K> getComparator();

   public abstract K getMaxKey();

   public abstract K getMinKey();

   public abstract K getPredecessorKey(K var1);

   public abstract K getSuccessorKey(K var1);

   @Override
   public int hashCode() {
      int var1 = this.getComparator().hashCode();
      Iterator var2 = this.iterator();

      while (var2.hasNext()) {
         var1 = var1 * 31 + ((Entry)var2.next()).hashCode();
      }

      return var1;
   }

   public abstract void inOrderTraversal(LLRBNode.NodeVisitor<K, V> var1);

   public abstract int indexOf(K var1);

   public abstract ImmutableSortedMap<K, V> insert(K var1, V var2);

   public abstract boolean isEmpty();

   @Override
   public abstract Iterator<Entry<K, V>> iterator();

   public abstract Iterator<Entry<K, V>> iteratorFrom(K var1);

   public abstract ImmutableSortedMap<K, V> remove(K var1);

   public abstract Iterator<Entry<K, V>> reverseIterator();

   public abstract Iterator<Entry<K, V>> reverseIteratorFrom(K var1);

   public abstract int size();

   @Override
   public String toString() {
      StringBuilder var4 = new StringBuilder();
      var4.append(this.getClass().getSimpleName());
      var4.append("{");
      Iterator var2 = this.iterator();
      boolean var1 = true;

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (var1) {
            var1 = false;
         } else {
            var4.append(", ");
         }

         var4.append("(");
         var4.append(var3.getKey());
         var4.append("=>");
         var4.append(var3.getValue());
         var4.append(")");
      }

      var4.append("};");
      return var4.toString();
   }

   public static class Builder {
      static final int ARRAY_TO_RB_TREE_SIZE_THRESHOLD = 25;
      private static final ImmutableSortedMap.Builder.KeyTranslator IDENTITY_TRANSLATOR = ImmutableSortedMap$Builder$$ExternalSyntheticLambda0.INSTANCE;

      public static <A, B, C> ImmutableSortedMap<A, C> buildFrom(
         List<A> var0, Map<B, C> var1, ImmutableSortedMap.Builder.KeyTranslator<A, B> var2, Comparator<A> var3
      ) {
         return (ImmutableSortedMap<A, C>)(var0.size() < 25
            ? ArraySortedMap.buildFrom(var0, var1, var2, var3)
            : RBTreeSortedMap.buildFrom(var0, var1, var2, var3));
      }

      public static <K, V> ImmutableSortedMap<K, V> emptyMap(Comparator<K> var0) {
         return new ArraySortedMap<>(var0);
      }

      public static <A, B> ImmutableSortedMap<A, B> fromMap(Map<A, B> var0, Comparator<A> var1) {
         return (ImmutableSortedMap<A, B>)(var0.size() < 25 ? ArraySortedMap.fromMap(var0, var1) : RBTreeSortedMap.fromMap(var0, var1));
      }

      public static <A> ImmutableSortedMap.Builder.KeyTranslator<A, A> identityTranslator() {
         return IDENTITY_TRANSLATOR;
      }

      public interface KeyTranslator<C, D> {
         D translate(C var1);
      }
   }
}
