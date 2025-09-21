package kotlin.coroutines.jvm.internal

import java.lang.reflect.Method

private object ModuleNameRetriever private constructor() {
   @JvmStatic
   public ModuleNameRetriever INSTANCE = new ModuleNameRetriever();

   private final var cache: kotlin.coroutines.jvm.internal.ModuleNameRetriever.Cache?
   private final val notOnJava9: kotlin.coroutines.jvm.internal.ModuleNameRetriever.Cache = new ModuleNameRetriever.Cache(null, null, null)


   private fun buildCache(continuation: BaseContinuationImpl): kotlin.coroutines.jvm.internal.ModuleNameRetriever.Cache {
      try {
         var var4: ModuleNameRetriever.Cache = new ModuleNameRetriever.Cache(
            Class.class.getDeclaredMethod("getModule"),
            var1.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor"),
            var1.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name")
         );
         cache = var4;
         return var4;
      } catch (Exception var5) {
         var var6: ModuleNameRetriever.Cache = notOnJava9;
         cache = notOnJava9;
         return var6;
      }
   }

   public fun getModuleName(continuation: BaseContinuationImpl): String? {
      var var2: ModuleNameRetriever.Cache = cache;
      if (cache == null) {
         var2 = this.buildCache(var1);
      }

      if (var2 === notOnJava9) {
         return null;
      } else {
         var var5: Any;
         if (var2.getModuleMethod != null) {
            var5 = var2.getModuleMethod.invoke(var1.getClass());
         } else {
            var5 = null;
         }

         if (var5 == null) {
            return null;
         } else {
            if (var2.getDescriptorMethod != null) {
               var5 = var2.getDescriptorMethod.invoke(var5);
            } else {
               var5 = null;
            }

            if (var5 == null) {
               return null;
            } else {
               if (var2.nameMethod != null) {
                  var5 = var2.nameMethod.invoke(var5);
               } else {
                  var5 = null;
               }

               var var9: java.lang.String = null;
               if (var5 is java.lang.String) {
                  var9 = var5 as java.lang.String;
               }

               return var9;
            }
         }
      }
   }

   private class Cache(getModuleMethod: Method?, getDescriptorMethod: Method?, nameMethod: Method?) {
      public final val getDescriptorMethod: Method?
      public final val getModuleMethod: Method?
      public final val nameMethod: Method?

      init {
         this.getModuleMethod = var1;
         this.getDescriptorMethod = var2;
         this.nameMethod = var3;
      }
   }
}
