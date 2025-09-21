package kotlin.collections

import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.jvm.internal.Ref
import kotlin.jvm.internal.TypeIntrinsics

// $VF: Class flags could not be determined
internal class GroupingKt__GroupingJVMKt {
   open fun GroupingKt__GroupingJVMKt() {
   }

   @JvmStatic
   public fun <T, K> Grouping<T, K>.eachCount(): Map<K, Int> {
      var var3: java.util.Map = new LinkedHashMap();
      var var5: java.util.Iterator = var0.sourceIterator();

      while (var5.hasNext()) {
         var var4: Any = var0.keyOf(var5.next());
         var var2: Any = var3.get(var4);
         var var1: Boolean;
         if (var2 == null && !var3.containsKey(var4)) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var2 = new Ref.IntRef();
         }

         var var7: Ref.IntRef = var2 as Ref.IntRef;
         (var2 as Ref.IntRef).element++;
         var3.put(var4, var7);
      }

      for (Entry var8 : var3.entrySet()) {
         TypeIntrinsics.asMutableMapEntry(var8).setValue((var8.getValue() as Ref.IntRef).element);
      }

      return TypeIntrinsics.asMutableMap(var3);
   }

   @JvmStatic
   internal inline fun <K, V, R> MutableMap<K, V>.mapValuesInPlace(f: (kotlin.collections.Map.Entry<K, V>) -> R): MutableMap<K, R> {
      for (Entry var2 : var0.entrySet()) {
         TypeIntrinsics.asMutableMapEntry(var2).setValue(var1.invoke(var2));
      }

      return TypeIntrinsics.asMutableMap(var0);
   }
}
