package com.google.common.collect;

import java.io.Serializable;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class ImmutableMapEntrySet<K, V> extends ImmutableSet<Entry<K, V>> {
   @Override
   public boolean contains(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof Entry;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         Entry var5 = (Entry)var1;
         var1 = this.map().get(var5.getKey());
         var2 = var3;
         if (var1 != null) {
            var2 = var3;
            if (var1.equals(var5.getValue())) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return this.map().hashCode();
   }

   @Override
   boolean isHashCodeFast() {
      return this.map().isHashCodeFast();
   }

   @Override
   boolean isPartialView() {
      return this.map().isPartialView();
   }

   abstract ImmutableMap<K, V> map();

   @Override
   public int size() {
      return this.map().size();
   }

   @Override
   Object writeReplace() {
      return new ImmutableMapEntrySet.EntrySetSerializedForm<>(this.map());
   }

   private static class EntrySetSerializedForm<K, V> implements Serializable {
      private static final long serialVersionUID = 0L;
      final ImmutableMap<K, V> map;

      EntrySetSerializedForm(ImmutableMap<K, V> var1) {
         this.map = var1;
      }

      Object readResolve() {
         return this.map.entrySet();
      }
   }

   static final class RegularEntrySet<K, V> extends ImmutableMapEntrySet<K, V> {
      private final transient ImmutableList<Entry<K, V>> entries;
      private final transient ImmutableMap<K, V> map;

      RegularEntrySet(ImmutableMap<K, V> var1, ImmutableList<Entry<K, V>> var2) {
         this.map = var1;
         this.entries = var2;
      }

      RegularEntrySet(ImmutableMap<K, V> var1, Entry<K, V>[] var2) {
         this(var1, ImmutableList.asImmutableList(var2));
      }

      @Override
      int copyIntoArray(Object[] var1, int var2) {
         return this.entries.copyIntoArray(var1, var2);
      }

      @Override
      ImmutableList<Entry<K, V>> createAsList() {
         return this.entries;
      }

      @Override
      public UnmodifiableIterator<Entry<K, V>> iterator() {
         return this.entries.iterator();
      }

      @Override
      ImmutableMap<K, V> map() {
         return this.map;
      }
   }
}
