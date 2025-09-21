package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedMap<K, V> extends ForwardingMap<K, V> implements SortedMap<K, V> {
   protected ForwardingSortedMap() {
   }

   static int unsafeCompare(@CheckForNull Comparator<?> var0, @CheckForNull Object var1, @CheckForNull Object var2) {
      return var0 == null ? ((Comparable)var1).compareTo(var2) : var0.compare(var1, var2);
   }

   @CheckForNull
   @Override
   public Comparator<? super K> comparator() {
      return this.delegate().comparator();
   }

   protected abstract SortedMap<K, V> delegate();

   @ParametricNullness
   @Override
   public K firstKey() {
      return this.delegate().firstKey();
   }

   @Override
   public SortedMap<K, V> headMap(@ParametricNullness K var1) {
      return this.delegate().headMap((K)var1);
   }

   @ParametricNullness
   @Override
   public K lastKey() {
      return this.delegate().lastKey();
   }

   @Override
   protected boolean standardContainsKey(@CheckForNull Object var1) {
      boolean var3 = false;

      int var2;
      try {
         Object var4 = this.tailMap((K)var1).firstKey();
         var2 = unsafeCompare(this.comparator(), var4, var1);
      } catch (NoSuchElementException | NullPointerException | ClassCastException var5) {
         return var3;
      }

      if (var2 == 0) {
         var3 = true;
      }

      return var3;
   }

   protected SortedMap<K, V> standardSubMap(K var1, K var2) {
      boolean var3;
      if (unsafeCompare(this.comparator(), var1, var2) <= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "fromKey must be <= toKey");
      return this.tailMap((K)var1).headMap((K)var2);
   }

   @Override
   public SortedMap<K, V> subMap(@ParametricNullness K var1, @ParametricNullness K var2) {
      return this.delegate().subMap((K)var1, (K)var2);
   }

   @Override
   public SortedMap<K, V> tailMap(@ParametricNullness K var1) {
      return this.delegate().tailMap((K)var1);
   }

   protected class StandardKeySet extends Maps.SortedKeySet<K, V> {
      public StandardKeySet(ForwardingSortedMap var1) {
         super(var1);
      }
   }
}
