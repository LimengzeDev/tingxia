package com.google.common.collect;

import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements ListMultimap<K, V> {
   private static final long serialVersionUID = 0L;
   @LazyInit
   @CheckForNull
   private transient ImmutableListMultimap<V, K> inverse;

   ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> var1, int var2) {
      super(var1, var2);
   }

   public static <K, V> ImmutableListMultimap.Builder<K, V> builder() {
      return new ImmutableListMultimap.Builder<>();
   }

   public static <K, V> ImmutableListMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> var0) {
      if (var0.isEmpty()) {
         return of();
      } else {
         if (var0 instanceof ImmutableListMultimap) {
            ImmutableListMultimap var1 = (ImmutableListMultimap)var0;
            if (!var1.isPartialView()) {
               return var1;
            }
         }

         return fromMapEntries(var0.asMap().entrySet(), null);
      }
   }

   public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      return new ImmutableListMultimap.Builder<K, V>().putAll(var0).build();
   }

   static <K, V> ImmutableListMultimap<K, V> fromMapEntries(
      Collection<? extends Entry<? extends K, ? extends Collection<? extends V>>> var0, Comparator<? super V> var1
   ) {
      if (var0.isEmpty()) {
         return of();
      } else {
         ImmutableMap.Builder var3 = new ImmutableMap.Builder(var0.size());
         int var2 = 0;

         for (Entry var6 : var0) {
            Object var5 = var6.getKey();
            var0 = (Collection)var6.getValue();
            ImmutableList var8;
            if (var1 == null) {
               var8 = ImmutableList.copyOf(var0);
            } else {
               var8 = ImmutableList.sortedCopyOf(var1, var0);
            }

            if (!var8.isEmpty()) {
               var3.put(var5, var8);
               var2 += var8.size();
            }
         }

         return new ImmutableListMultimap<>(var3.build(), var2);
      }
   }

   private ImmutableListMultimap<V, K> invert() {
      ImmutableListMultimap.Builder var1 = builder();

      for (Entry var2 : this.entries()) {
         var1.put(var2.getValue(), var2.getKey());
      }

      ImmutableListMultimap var4 = var1.build();
      var4.inverse = (ImmutableListMultimap<V, K>)this;
      return var4;
   }

   public static <K, V> ImmutableListMultimap<K, V> of() {
      return EmptyImmutableListMultimap.INSTANCE;
   }

   public static <K, V> ImmutableListMultimap<K, V> of(K var0, V var1) {
      ImmutableListMultimap.Builder var2 = builder();
      var2.put(var0, var1);
      return var2.build();
   }

   public static <K, V> ImmutableListMultimap<K, V> of(K var0, V var1, K var2, V var3) {
      ImmutableListMultimap.Builder var4 = builder();
      var4.put(var0, var1);
      var4.put(var2, var3);
      return var4.build();
   }

   public static <K, V> ImmutableListMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      ImmutableListMultimap.Builder var6 = builder();
      var6.put(var0, var1);
      var6.put(var2, var3);
      var6.put(var4, var5);
      return var6.build();
   }

   public static <K, V> ImmutableListMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      ImmutableListMultimap.Builder var8 = builder();
      var8.put(var0, var1);
      var8.put(var2, var3);
      var8.put(var4, var5);
      var8.put(var6, var7);
      return var8.build();
   }

   public static <K, V> ImmutableListMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      ImmutableListMultimap.Builder var10 = builder();
      var10.put(var0, var1);
      var10.put(var2, var3);
      var10.put(var4, var5);
      var10.put(var6, var7);
      var10.put(var8, var9);
      return var10.build();
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var5 = var1.readInt();
      if (var5 < 0) {
         StringBuilder var13 = new StringBuilder(29);
         var13.append("Invalid key count ");
         var13.append(var5);
         throw new InvalidObjectException(var13.toString());
      } else {
         ImmutableMap.Builder var8 = ImmutableMap.builder();
         int var2 = 0;

         int var3;
         for (var3 = 0; var2 < var5; var2++) {
            Object var7 = var1.readObject();
            int var6 = var1.readInt();
            if (var6 <= 0) {
               StringBuilder var11 = new StringBuilder(31);
               var11.append("Invalid value count ");
               var11.append(var6);
               throw new InvalidObjectException(var11.toString());
            }

            ImmutableList.Builder var9 = ImmutableList.builder();

            for (int var4 = 0; var4 < var6; var4++) {
               var9.add(var1.readObject());
            }

            var8.put(var7, var9.build());
            var3 += var6;
         }

         try {
            var12 = var8.build();
         } catch (IllegalArgumentException var10) {
            throw (InvalidObjectException)new InvalidObjectException(var10.getMessage()).initCause(var10);
         }

         ImmutableMultimap.FieldSettersHolder.MAP_FIELD_SETTER.set(this, var12);
         ImmutableMultimap.FieldSettersHolder.SIZE_FIELD_SETTER.set(this, var3);
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      Serialization.writeMultimap(this, var1);
   }

   public ImmutableList<V> get(K var1) {
      ImmutableList var2 = (ImmutableList)this.map.get(var1);
      var1 = var2;
      if (var2 == null) {
         var1 = ImmutableList.of();
      }

      return var1;
   }

   public ImmutableListMultimap<V, K> inverse() {
      ImmutableListMultimap var2 = this.inverse;
      ImmutableListMultimap var1 = var2;
      if (var2 == null) {
         var1 = this.invert();
         this.inverse = var1;
      }

      return var1;
   }

   @Deprecated
   public final ImmutableList<V> removeAll(@CheckForNull Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public final ImmutableList<V> replaceValues(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
      public ImmutableListMultimap<K, V> build() {
         return (ImmutableListMultimap<K, V>)super.build();
      }

      ImmutableListMultimap.Builder<K, V> combine(ImmutableMultimap.Builder<K, V> var1) {
         super.combine(var1);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> orderKeysBy(Comparator<? super K> var1) {
         super.orderKeysBy(var1);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> orderValuesBy(Comparator<? super V> var1) {
         super.orderValuesBy(var1);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> put(K var1, V var2) {
         super.put((K)var1, (V)var2);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> put(Entry<? extends K, ? extends V> var1) {
         super.put(var1);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> putAll(Multimap<? extends K, ? extends V> var1) {
         super.putAll(var1);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> putAll(Iterable<? extends Entry<? extends K, ? extends V>> var1) {
         super.putAll(var1);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> putAll(K var1, Iterable<? extends V> var2) {
         super.putAll((K)var1, var2);
         return this;
      }

      public ImmutableListMultimap.Builder<K, V> putAll(K var1, V... var2) {
         super.putAll((K)var1, (V[])var2);
         return this;
      }
   }
}
