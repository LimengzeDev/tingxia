package kotlin.reflect.jvm.internal

import java.lang.ref.WeakReference
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ConcurrentMap
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt

private final val moduleByClassLoader: ConcurrentMap<WeakClassLoaderBox, WeakReference<RuntimeModuleData>> = (new ConcurrentHashMap()) as ConcurrentMap

internal fun clearModuleByClassLoaderCache() {
   moduleByClassLoader.clear();
}

internal fun Class<*>.getOrCreateModule(): RuntimeModuleData {
   var var4: ClassLoader = ReflectClassUtilKt.getSafeClassLoader(var0);
   var var17: WeakClassLoaderBox = new WeakClassLoaderBox(var4);
   var var1: ConcurrentMap = moduleByClassLoader;
   var var3: WeakReference = moduleByClassLoader.get(var17);
   if (var3 != null) {
      var var2: RuntimeModuleData = var3.get() as RuntimeModuleData;
      if (var2 != null) {
         return var2;
      }

      var1.remove(var17, var3);
   }

   var var20: RuntimeModuleData = RuntimeModuleData.Companion.create(var4);

   var var10000: java.lang.Throwable;
   while (true) {
      try {
         var1 = moduleByClassLoader;
         var3 = moduleByClassLoader.putIfAbsent(var17, new WeakReference<>(var20));
      } catch (java.lang.Throwable var7) {
         var10000 = var7;
         break;
      }

      if (var3 == null) {
         var17.setTemporaryStrongRef(null as ClassLoader);
         return var20;
      }

      try {
         var23 = var3.get() as RuntimeModuleData;
      } catch (java.lang.Throwable var6) {
         var10000 = var6;
         break;
      }

      if (var23 != null) {
         var17.setTemporaryStrongRef(null as ClassLoader);
         return var23;
      }

      try {
         var1.remove(var17, var3);
      } catch (java.lang.Throwable var5) {
         var10000 = var5;
         break;
      }
   }

   var17.setTemporaryStrongRef(null as ClassLoader);
   throw var10000;
}

