package kotlinx.coroutines.internal

import java.util.ServiceLoader
import kotlinx.coroutines.MainCoroutineDispatcher

internal object MainDispatcherLoader private constructor() {
   @JvmStatic
   public MainDispatcherLoader INSTANCE;

   private final val FAST_SERVICE_LOADER_ENABLED: Boolean = SystemPropsKt.systemProp("kotlinx.coroutines.fast.service.loader", true)
   public final val dispatcher: MainCoroutineDispatcher

   @JvmStatic
   fun {
      var var0: MainDispatcherLoader = new MainDispatcherLoader();
      INSTANCE = var0;
      dispatcher = var0.loadMainDispatcher();
   }


   private fun loadMainDispatcher(): MainCoroutineDispatcher {
      var var10000: java.lang.Throwable;
      label683: {
         var var5: java.util.List;
         label94: {
            try {
               if (FAST_SERVICE_LOADER_ENABLED) {
                  var5 = FastServiceLoader.INSTANCE.loadMainDispatcherFactory$kotlinx_coroutines_core();
                  break label94;
               }
            } catch (java.lang.Throwable var18) {
               var10000 = var18;
               break label683;
            }

            try {
               var5 = SequencesKt.toList(
                  SequencesKt.asSequence(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator())
               );
            } catch (java.lang.Throwable var17) {
               var10000 = var17;
               break label683;
            }
         }

         var var4: Any;
         label84: {
            label684: {
               var var8: java.util.Iterator;
               try {
                  var8 = var5.iterator();
                  if (!var8.hasNext()) {
                     break label684;
                  }
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label683;
               }

               try {
                  var4 = var8.next();
                  if (!var8.hasNext()) {
                     break label84;
                  }
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label683;
               }

               var var2: Int;
               try {
                  var2 = (var4 as MainDispatcherFactory).getLoadPriority();
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label683;
               }

               var var6: Any = var4;

               while (true) {
                  var var3: Int;
                  var var7: Any;
                  try {
                     var7 = var8.next();
                     var3 = (var7 as MainDispatcherFactory).getLoadPriority();
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label683;
                  }

                  var4 = var6;
                  var var1: Int = var2;
                  if (var2 < var3) {
                     var4 = var7;
                     var1 = var3;
                  }

                  var6 = var4;
                  var2 = var1;

                  try {
                     if (!var8.hasNext()) {
                        break label84;
                     }
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label683;
                  }
               }
            }

            var4 = null;
         }

         try {
            var4 = var4 as MainDispatcherFactory;
         } catch (java.lang.Throwable var11) {
            var10000 = var11;
            break label683;
         }

         if (var4 != null) {
            try {
               var122 = MainDispatchersKt.tryCreateDispatcher((MainDispatcherFactory)var4, var5);
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label683;
            }

            if (var122 != null) {
               return var122;
            }
         }

         label51:
         try {
            return MainDispatchersKt.createMissingDispatcher$default(null, null, 3, null);
         } catch (java.lang.Throwable var9) {
            var10000 = var9;
            break label51;
         }
      }

      return MainDispatchersKt.createMissingDispatcher$default(var10000, null, 2, null);
   }
}
