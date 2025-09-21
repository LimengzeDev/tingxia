package androidx.core.util

import android.util.LruCache
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4

public inline fun <K : Any, V : Any> lruCache(
   maxSize: Int,
   crossinline sizeOf: (K, V) -> Int,
   crossinline create: (K) -> V?,
   crossinline onEntryRemoved: (Boolean, K, V, V?) -> Unit
): LruCache<K, V> {
   return new LruCache<K, V>(var1, var2, var3, var0) {
      final Function1<K, V> $create;
      final int $maxSize;
      final Function4<java.lang.Boolean, K, V, V, Unit> $onEntryRemoved;
      final Function2<K, V, Integer> $sizeOf;

      {
         super(var4);
         this.$sizeOf = var1;
         this.$create = var2;
         this.$onEntryRemoved = var3;
         this.$maxSize = var4;
      }

      protected V create(K var1) {
         return (V)this.$create.invoke(var1);
      }

      protected void entryRemoved(boolean var1, K var2, V var3, V var4) {
         this.$onEntryRemoved.invoke(var1, var2, var3, var4);
      }

      protected int sizeOf(K var1, V var2) {
         return (this.$sizeOf.invoke(var1, var2) as java.lang.Number).intValue();
      }
   };
}

@JvmSynthetic
fun `lruCache$default`(var0: Int, var1: Function2, var2: Function1, var3: Function4, var4: Int, var5: Any): LruCache {
   if ((var4 and 2) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   if ((var4 and 4) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   if ((var4 and 8) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   return new LruCache<K, V>(var1, var2, var3, var0) {
      final Function1<K, V> $create;
      final int $maxSize;
      final Function4<java.lang.Boolean, K, V, V, Unit> $onEntryRemoved;
      final Function2<K, V, Integer> $sizeOf;

      {
         super(var4);
         this.$sizeOf = var1;
         this.$create = var2;
         this.$onEntryRemoved = var3;
         this.$maxSize = var4;
      }

      protected V create(K var1) {
         return (V)this.$create.invoke(var1);
      }

      protected void entryRemoved(boolean var1, K var2, V var3, V var4) {
         this.$onEntryRemoved.invoke(var1, var2, var3, var4);
      }

      protected int sizeOf(K var1, V var2) {
         return (this.$sizeOf.invoke(var1, var2) as java.lang.Number).intValue();
      }
   };
}

