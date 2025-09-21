package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
   private static final byte ABSENT = -1;
   private static final int BYTE_MASK = 255;
   private static final int BYTE_MAX_SIZE = 128;
   static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap<>(null, new Object[0], 0);
   private static final int SHORT_MASK = 65535;
   private static final int SHORT_MAX_SIZE = 32768;
   private static final long serialVersionUID = 0L;
   final transient Object[] alternatingKeysAndValues;
   @CheckForNull
   private final transient Object hashTable;
   private final transient int size;

   private RegularImmutableMap(@CheckForNull Object var1, Object[] var2, int var3) {
      this.hashTable = var1;
      this.alternatingKeysAndValues = var2;
      this.size = var3;
   }

   static <K, V> RegularImmutableMap<K, V> create(int var0, Object[] var1) {
      if (var0 == 0) {
         return (RegularImmutableMap<K, V>)EMPTY;
      } else if (var0 == 1) {
         Object var2 = var1[0];
         Objects.requireNonNull(var2);
         Object var3 = var1[1];
         Objects.requireNonNull(var3);
         CollectPreconditions.checkEntryNotNull(var2, var3);
         return new RegularImmutableMap<>(null, var1, 1);
      } else {
         Preconditions.checkPositionIndex(var0, var1.length >> 1);
         return new RegularImmutableMap<>(createHashTable(var1, var0, ImmutableSet.chooseTableSize(var0), 0), var1, var0);
      }
   }

   @CheckForNull
   static Object createHashTable(Object[] var0, int var1, int var2, int var3) {
      if (var1 == 1) {
         Object var29 = ((Object[])var0)[var3];
         Objects.requireNonNull(var29);
         var0 = ((Object[])var0)[var3 ^ 1];
         Objects.requireNonNull(var0);
         CollectPreconditions.checkEntryNotNull(var29, var0);
         return null;
      } else {
         int var7 = var2 - 1;
         int var6 = 0;
         int var5 = 0;
         int var4 = 0;
         if (var2 <= 128) {
            byte[] var33 = new byte[var2];
            Arrays.fill(var33, (byte)-1);

            for (int var14 = var4; var14 < var1; var14++) {
               var5 = var14 * 2 + var3;
               Object var31 = ((Object[])var0)[var5];
               Objects.requireNonNull(var31);
               Object var28 = ((Object[])var0)[var5 ^ 1];
               Objects.requireNonNull(var28);
               CollectPreconditions.checkEntryNotNull(var31, var28);
               var4 = Hashing.smear(var31.hashCode());

               while (true) {
                  var6 = var4 & var7;
                  var4 = var33[var6] & 255;
                  if (var4 == 255) {
                     var33[var6] = (byte)var5;
                     break;
                  }

                  if (var31.equals(((Object[])var0)[var4])) {
                     throw duplicateKeyException(var31, var28, (Object[])var0, var4);
                  }

                  var4 = var6 + 1;
               }
            }

            return var33;
         } else if (var2 <= 32768) {
            short[] var27 = new short[var2];
            Arrays.fill(var27, (short)-1);

            for (int var13 = var6; var13 < var1; var13++) {
               var5 = var13 * 2 + var3;
               Object var32 = ((Object[])var0)[var5];
               Objects.requireNonNull(var32);
               Object var30 = ((Object[])var0)[var5 ^ 1];
               Objects.requireNonNull(var30);
               CollectPreconditions.checkEntryNotNull(var32, var30);
               var4 = Hashing.smear(var32.hashCode());

               while (true) {
                  var6 = var4 & var7;
                  var4 = var27[var6] & '\uffff';
                  if (var4 == 65535) {
                     var27[var6] = (short)var5;
                     break;
                  }

                  if (var32.equals(((Object[])var0)[var4])) {
                     throw duplicateKeyException(var32, var30, (Object[])var0, var4);
                  }

                  var4 = var6 + 1;
               }
            }

            return var27;
         } else {
            int[] var9 = new int[var2];
            Arrays.fill(var9, -1);

            for (int var12 = var5; var12 < var1; var12++) {
               var5 = var12 * 2 + var3;
               Object var10 = ((Object[])var0)[var5];
               Objects.requireNonNull(var10);
               Object var8 = ((Object[])var0)[var5 ^ 1];
               Objects.requireNonNull(var8);
               CollectPreconditions.checkEntryNotNull(var10, var8);
               var4 = Hashing.smear(var10.hashCode());

               while (true) {
                  var4 &= var7;
                  var6 = var9[var4];
                  if (var6 == -1) {
                     var9[var4] = var5;
                     break;
                  }

                  if (var10.equals(((Object[])var0)[var6])) {
                     throw duplicateKeyException(var10, var8, (Object[])var0, var6);
                  }

                  var4++;
               }
            }

            return var9;
         }
      }
   }

   private static IllegalArgumentException duplicateKeyException(Object var0, Object var1, Object[] var2, int var3) {
      var0 = String.valueOf(var0);
      String var4 = String.valueOf(var1);
      var1 = String.valueOf(var2[var3]);
      String var5 = String.valueOf(var2[var3 ^ 1]);
      StringBuilder var8 = new StringBuilder(
         String.valueOf(var0).length() + 39 + String.valueOf(var4).length() + String.valueOf(var1).length() + String.valueOf(var5).length()
      );
      var8.append("Multiple entries with same key: ");
      var8.append(var0);
      var8.append("=");
      var8.append(var4);
      var8.append(" and ");
      var8.append(var1);
      var8.append("=");
      var8.append(var5);
      return new IllegalArgumentException(var8.toString());
   }

   @CheckForNull
   static Object get(@CheckForNull Object var0, Object[] var1, int var2, int var3, @CheckForNull Object var4) {
      Object var6 = null;
      if (var4 == null) {
         return null;
      } else if (var2 == 1) {
         Object var7 = var1[var3];
         Objects.requireNonNull(var7);
         var0 = var6;
         if (var7.equals(var4)) {
            var0 = var1[var3 ^ 1];
            Objects.requireNonNull(var0);
         }

         return var0;
      } else if (var0 == null) {
         return null;
      } else if (var0 instanceof byte[]) {
         var0 = var0;
         var3 = var0.length;
         var2 = Hashing.smear(var4.hashCode());

         while (true) {
            var2 &= var3 - 1;
            int var22 = var0[var2] & 255;
            if (var22 == 255) {
               return null;
            }

            if (var4.equals(var1[var22])) {
               return var1[var22 ^ 1];
            }

            var2++;
         }
      } else if (var0 instanceof short[]) {
         short[] var9 = (short[])var0;
         var3 = var9.length;
         var2 = Hashing.smear(var4.hashCode());

         while (true) {
            int var21 = var2 & var3 - 1;
            var2 = var9[var21] & '\uffff';
            if (var2 == 65535) {
               return null;
            }

            if (var4.equals(var1[var2])) {
               return var1[var2 ^ 1];
            }

            var2 = var21 + 1;
         }
      } else {
         int[] var8 = (int[])var0;
         var3 = var8.length;
         var2 = Hashing.smear(var4.hashCode());

         while (true) {
            var2 &= var3 - 1;
            int var5 = var8[var2];
            if (var5 == -1) {
               return null;
            }

            if (var4.equals(var1[var5])) {
               return var1[var5 ^ 1];
            }

            var2++;
         }
      }
   }

   @Override
   ImmutableSet<Entry<K, V>> createEntrySet() {
      return new RegularImmutableMap.EntrySet<>(this, this.alternatingKeysAndValues, 0, this.size);
   }

   @Override
   ImmutableSet<K> createKeySet() {
      return new RegularImmutableMap.KeySet<>(this, new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size));
   }

   @Override
   ImmutableCollection<V> createValues() {
      return new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1) {
      Object var2 = get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, var1);
      var1 = var2;
      if (var2 == null) {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public int size() {
      return this.size;
   }

   static class EntrySet<K, V> extends ImmutableSet<Entry<K, V>> {
      private final transient Object[] alternatingKeysAndValues;
      private final transient int keyOffset;
      private final transient ImmutableMap<K, V> map;
      private final transient int size;

      EntrySet(ImmutableMap<K, V> var1, Object[] var2, int var3, int var4) {
         this.map = var1;
         this.alternatingKeysAndValues = var2;
         this.keyOffset = var3;
         this.size = var4;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Entry var5 = (Entry)var1;
            var1 = var5.getKey();
            Object var7 = var5.getValue();
            var2 = var3;
            if (var7 != null) {
               var2 = var3;
               if (var7.equals(this.map.get(var1))) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      int copyIntoArray(Object[] var1, int var2) {
         return this.asList().copyIntoArray(var1, var2);
      }

      @Override
      ImmutableList<Entry<K, V>> createAsList() {
         return new ImmutableList<Entry<K, V>>(this) {
            final RegularImmutableMap.EntrySet this$0;

            {
               this.this$0 = var1;
            }

            public Entry<K, V> get(int var1) {
               Preconditions.checkElementIndex(var1, this.this$0.size);
               Object[] var2 = this.this$0.alternatingKeysAndValues;
               var1 *= 2;
               var2 = (Object[])var2[this.this$0.keyOffset + var1];
               Objects.requireNonNull(var2);
               Object var3 = this.this$0.alternatingKeysAndValues[var1 + (this.this$0.keyOffset ^ 1)];
               Objects.requireNonNull(var3);
               return new SimpleImmutableEntry<>((K)var2, (V)var3);
            }

            @Override
            public boolean isPartialView() {
               return true;
            }

            @Override
            public int size() {
               return this.this$0.size;
            }
         };
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      public UnmodifiableIterator<Entry<K, V>> iterator() {
         return this.asList().iterator();
      }

      @Override
      public int size() {
         return this.size;
      }
   }

   static final class KeySet<K> extends ImmutableSet<K> {
      private final transient ImmutableList<K> list;
      private final transient ImmutableMap<K, ?> map;

      KeySet(ImmutableMap<K, ?> var1, ImmutableList<K> var2) {
         this.map = var1;
         this.list = var2;
      }

      @Override
      public ImmutableList<K> asList() {
         return this.list;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var2;
         if (this.map.get(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      int copyIntoArray(Object[] var1, int var2) {
         return this.asList().copyIntoArray(var1, var2);
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      public UnmodifiableIterator<K> iterator() {
         return this.asList().iterator();
      }

      @Override
      public int size() {
         return this.map.size();
      }
   }

   static final class KeysOrValuesAsList extends ImmutableList<Object> {
      private final transient Object[] alternatingKeysAndValues;
      private final transient int offset;
      private final transient int size;

      KeysOrValuesAsList(Object[] var1, int var2, int var3) {
         this.alternatingKeysAndValues = var1;
         this.offset = var2;
         this.size = var3;
      }

      @Override
      public Object get(int var1) {
         Preconditions.checkElementIndex(var1, this.size);
         Object var2 = this.alternatingKeysAndValues[var1 * 2 + this.offset];
         Objects.requireNonNull(var2);
         return var2;
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      public int size() {
         return this.size;
      }
   }
}
