package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import kotlin.jvm.internal.Intrinsics;

public class DefaultSimpleLock implements SimpleLock {
   private final Lock lock;

   public DefaultSimpleLock() {
      this(null, 1, null);
   }

   public DefaultSimpleLock(Lock var1) {
      Intrinsics.checkNotNullParameter(var1, "lock");
      super();
      this.lock = var1;
   }

   protected final Lock getLock() {
      return this.lock;
   }

   @Override
   public void lock() {
      this.lock.lock();
   }

   @Override
   public void unlock() {
      this.lock.unlock();
   }
}
