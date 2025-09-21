package com.google.android.gms.common.util;

import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class CollectionUtils {
   private CollectionUtils() {
   }

   public static boolean isEmpty(Collection<?> var0) {
      return var0 == null ? true : var0.isEmpty();
   }

   @Deprecated
   public static <T> List<T> listOf() {
      return Collections.emptyList();
   }

   @Deprecated
   public static <T> List<T> listOf(T var0) {
      return Collections.singletonList((T)var0);
   }

   @Deprecated
   public static <T> List<T> listOf(T... var0) {
      int var1 = var0.length;
      if (var1 != 0) {
         return var1 != 1 ? Collections.unmodifiableList(Arrays.asList((T[])var0)) : listOf((T)var0[0]);
      } else {
         return listOf();
      }
   }

   public static <K, V> Map<K, V> mapOf(K var0, V var1, K var2, V var3, K var4, V var5) {
      Map var6 = zza(3, false);
      var6.put(var0, var1);
      var6.put(var2, var3);
      var6.put(var4, var5);
      return Collections.unmodifiableMap(var6);
   }

   public static <K, V> Map<K, V> mapOf(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11) {
      Map var12 = zza(6, false);
      var12.put(var0, var1);
      var12.put(var2, var3);
      var12.put(var4, var5);
      var12.put(var6, var7);
      var12.put(var8, var9);
      var12.put(var10, var11);
      return Collections.unmodifiableMap(var12);
   }

   public static <K, V> Map<K, V> mapOfKeyValueArrays(K[] var0, V[] var1) {
      int var3 = var0.length;
      int var2 = var1.length;
      if (var3 != var2) {
         StringBuilder var5 = new StringBuilder(66);
         var5.append("Key and values array lengths not equal: ");
         var5.append(var3);
         var5.append(" != ");
         var5.append(var2);
         throw new IllegalArgumentException(var5.toString());
      } else if (var3 == 0) {
         return Collections.emptyMap();
      } else {
         var2 = 0;
         if (var3 == 1) {
            return Collections.singletonMap((K)var0[0], (V)var1[0]);
         } else {
            Map var4;
            for (var4 = zza(var3, false); var2 < var0.length; var2++) {
               var4.put(var0[var2], var1[var2]);
            }

            return Collections.unmodifiableMap(var4);
         }
      }
   }

   public static <T> Set<T> mutableSetOfWithSize(int var0) {
      Object var1;
      if (var0 == 0) {
         var1 = new ArraySet();
      } else {
         var1 = zzb(var0, true);
      }

      return (Set<T>)var1;
   }

   @Deprecated
   public static <T> Set<T> setOf(T var0, T var1, T var2) {
      Set var3 = zzb(3, false);
      var3.add(var0);
      var3.add(var1);
      var3.add(var2);
      return Collections.unmodifiableSet(var3);
   }

   @Deprecated
   public static <T> Set<T> setOf(T... var0) {
      int var1 = ((Object[])var0).length;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     Set var9 = zzb(var1, false);
                     Collections.addAll(var9, (T[])var0);
                     return Collections.unmodifiableSet(var9);
                  } else {
                     Object var8 = ((Object[])var0)[0];
                     Object var4 = ((Object[])var0)[1];
                     Object var10 = ((Object[])var0)[2];
                     var0 = ((Object[])var0)[3];
                     Set var5 = zzb(4, false);
                     var5.add(var8);
                     var5.add(var4);
                     var5.add(var10);
                     var5.add(var0);
                     return Collections.unmodifiableSet(var5);
                  }
               } else {
                  return setOf((T)((Object[])var0)[0], (T)((Object[])var0)[1], (T)((Object[])var0)[2]);
               }
            } else {
               Object var2 = ((Object[])var0)[0];
               Object var3 = ((Object[])var0)[1];
               var0 = zzb(2, false);
               var0.add(var2);
               var0.add(var3);
               return Collections.unmodifiableSet(var0);
            }
         } else {
            return Collections.singleton((T)((Object[])var0)[0]);
         }
      } else {
         return Collections.emptySet();
      }
   }

   private static <K, V> Map<K, V> zza(int var0, boolean var1) {
      Object var2;
      if (var0 <= 256) {
         var2 = new ArrayMap(var0);
      } else {
         var2 = new HashMap(var0, 1.0F);
      }

      return (Map<K, V>)var2;
   }

   private static <T> Set<T> zzb(int var0, boolean var1) {
      float var2;
      if (!var1) {
         var2 = 1.0F;
      } else {
         var2 = 0.75F;
      }

      short var3;
      if (!var1) {
         var3 = 256;
      } else {
         var3 = 128;
      }

      Object var4;
      if (var0 <= var3) {
         var4 = new ArraySet(var0);
      } else {
         var4 = new HashSet(var0, var2);
      }

      return (Set<T>)var4;
   }
}
