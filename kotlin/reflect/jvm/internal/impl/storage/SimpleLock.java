package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public interface SimpleLock {
   SimpleLock.Companion Companion = SimpleLock.Companion.$$INSTANCE;

   void lock();

   void unlock();

   public static final class Companion {
      static final SimpleLock.Companion $$INSTANCE = new SimpleLock.Companion();

      private Companion() {
      }

      public final DefaultSimpleLock simpleLock(Runnable var1, Function1<? super InterruptedException, Unit> var2) {
         DefaultSimpleLock var3;
         if (var1 != null && var2 != null) {
            var3 = new CancellableSimpleLock(var1, var2);
         } else {
            var3 = new DefaultSimpleLock(null, 1, null);
         }

         return var3;
      }
   }
}
