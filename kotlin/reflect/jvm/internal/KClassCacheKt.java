package kotlin.reflect.jvm.internal

import java.lang.ref.WeakReference
import kotlin.reflect.jvm.internal.pcollections.HashPMap

private final var K_CLASS_CACHE: HashPMap<String, Any>

internal fun clearKClassCache() {
   var var0: HashPMap = HashPMap.empty();
   K_CLASS_CACHE = var0;
}

internal fun <T : Any> getOrCreateKotlinClass(jClass: Class<T>): KClassImpl<T> {
   var var5: java.lang.String = var0.getName();
   var var6: KClassImpl = (KClassImpl)K_CLASS_CACHE.get(var5);
   var var3: Boolean = var6 is WeakReference;
   var var4: Class = null;
   if (var3) {
      var6 = (var6 as WeakReference).get() as KClassImpl;
      if (var6 != null) {
         var4 = var6.getJClass();
      }

      if (var4 == var0) {
         return var6;
      }
   } else if (var6 != null) {
      var var8: Array<WeakReference> = var6 as WeakReference[];
      var var2: Int = (var6 as WeakReference[]).length;

      for (int var1 = 0; var1 < var2; var1++) {
         var var7: KClassImpl = var8[var1].get() as KClassImpl;
         if (var7 != null) {
            var4 = var7.getJClass();
         } else {
            var4 = null;
         }

         if (var4 == var0) {
            return var7;
         }
      }

      var var11: Int = (var6 as Object[]).length;
      var var14: Array<WeakReference> = new WeakReference[(var6 as Object[]).length + 1];
      System.arraycopy(var6, 0, var14, 0, (var6 as Object[]).length);
      var var10: KClassImpl = new KClassImpl(var0);
      var14[var11] = new WeakReference<>(var10);
      var var15: HashPMap = K_CLASS_CACHE.plus(var5, var14);
      K_CLASS_CACHE = var15;
      return var10;
   }

   var var9: KClassImpl = new KClassImpl(var0);
   var var12: HashPMap = K_CLASS_CACHE.plus(var5, new WeakReference<>(var9));
   K_CLASS_CACHE = var12;
   return var9;
}

