package com.google.common.cache;

import com.google.common.base.Supplier;
import java.util.concurrent.atomic.AtomicLong;

@ElementTypesAreNonnullByDefault
final class LongAddables {
   private static final Supplier<LongAddable> SUPPLIER;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      boolean var2 = false /* VF: Semaphore variable */;

      Supplier var0;
      label17:
      try {
         var2 = true;
         new LongAdder();
         var0 = new Supplier<LongAddable>() {
            public LongAddable get() {
               return new LongAdder();
            }
         };
         var2 = false;
      } finally {
         if (var2) {
            var0 = new Supplier<LongAddable>() {
               public LongAddable get() {
                  return new LongAddables.PureJavaLongAddable();
               }
            };
            break label17;
         }
      }

      SUPPLIER = var0;
   }

   public static LongAddable create() {
      return SUPPLIER.get();
   }

   private static final class PureJavaLongAddable extends AtomicLong implements LongAddable {
      private PureJavaLongAddable() {
      }

      @Override
      public void add(long var1) {
         this.getAndAdd(var1);
      }

      @Override
      public void increment() {
         this.getAndIncrement();
      }

      @Override
      public long sum() {
         return this.get();
      }
   }
}
