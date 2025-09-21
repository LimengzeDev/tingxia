package kotlinx.coroutines.debug.internal

import java.lang.ref.Reference
import java.lang.ref.ReferenceQueue
import java.util.NoSuchElementException
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceArray
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.collections.MutableMap.MutableEntry
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.markers.KMutableIterator
import kotlin.jvm.internal.markers.KMutableMap
import kotlinx.atomicfu.AtomicArray
import kotlinx.atomicfu.AtomicInt
import kotlinx.atomicfu.AtomicRef
import kotlinx.coroutines.internal.Symbol

internal class ConcurrentWeakMap<K, V>(weakRefQueue: Boolean) : AbstractMutableMap<K, V> {
   @JvmStatic
   private AtomicIntegerFieldUpdater _size$FU = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");
   @JvmStatic
   private AtomicReferenceFieldUpdater core$FU = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core");
   @Volatile
   @Volatile
   private int _size;
   @Volatile
   @Volatile
   private Object core = new ConcurrentWeakMap.Core((int)this, 16);

   private final val _size: AtomicInt
   private final val core: AtomicRef<kotlinx.coroutines.debug.internal.ConcurrentWeakMap.Core>
   public open val entries: MutableSet<MutableEntry<Any, Any>>
      public open get() {
         return new ConcurrentWeakMap.KeyValueSet<>(this, <unrepresentable>.INSTANCE);
      }

   public open val keys: MutableSet<Any>
      public open get() {
         return new ConcurrentWeakMap.KeyValueSet<>(this, <unrepresentable>.INSTANCE);
      }

   public open val size: Int
      public open get() {
         return _size$FU.get(this);
      }

   private final val weakRefQueue: ReferenceQueue<Any>?

   fun ConcurrentWeakMap() {
      this(false, 1, null);
   }

   init {
      var var2: ReferenceQueue;
      if (var1) {
         var2 = new ReferenceQueue();
      } else {
         var2 = null;
      }

      this.weakRefQueue = var2;
   }

   private fun cleanWeakRef(w: HashedWeakRef<*>) {
      (core$FU.get(this) as ConcurrentWeakMap.Core).cleanWeakRef(var1);
   }

   private fun decrementSize() {
      _size$FU.decrementAndGet(this);
   }

   private fun putSynchronized(key: Any, value: Any?): Any? {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label30: {
         var var3: ConcurrentWeakMap.Core;
         try {
            var3 = core$FU.get(this) as ConcurrentWeakMap.Core;
         } catch (java.lang.Throwable var8) {
            var10000 = var8;
            break label30;
         }

         while (true) {
            var var4: Any;
            var var5: Symbol;
            try {
               var4 = ConcurrentWeakMap.Core.putImpl$default(var3, var1, var2, null, 4, null);
               var5 = ConcurrentWeakMapKt.access$getREHASH$p();
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break;
            }

            if (var4 != var5) {
               // $VF: monitorexit
               return (V)var4;
            }

            try {
               var3 = var3.rehash();
               core$FU.set(this, var3);
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   public override fun clear() {
      var var1: java.util.Iterator = this.keySet().iterator();

      while (var1.hasNext()) {
         this.remove(var1.next());
      }
   }

   public override operator fun get(key: Any): Any? {
      return (V)(if (var1 == null) null else (core$FU.get(this) as ConcurrentWeakMap.Core).getImpl((K)var1));
   }

   public override fun put(key: Any, value: Any): Any? {
      var var4: Any = ConcurrentWeakMap.Core.putImpl$default(core$FU.get(this) as ConcurrentWeakMap.Core, var1, var2, null, 4, null);
      var var3: Any = var4;
      if (var4 === ConcurrentWeakMapKt.access$getREHASH$p()) {
         var3 = this.putSynchronized((K)var1, (V)var2);
      }

      if (var3 == null) {
         _size$FU.incrementAndGet(this);
      }

      return (V)var3;
   }

   public override fun remove(key: Any): Any? {
      if (var1 == null) {
         return null;
      } else {
         var var3: Any = ConcurrentWeakMap.Core.putImpl$default(core$FU.get(this) as ConcurrentWeakMap.Core, var1, null, null, 4, null);
         var var2: Any = var3;
         if (var3 === ConcurrentWeakMapKt.access$getREHASH$p()) {
            var2 = this.putSynchronized((K)var1, null);
         }

         if (var2 != null) {
            _size$FU.decrementAndGet(this);
         }

         return (V)var2;
      }
   }

   public fun runWeakRefQueueCleaningLoopUntilInterrupted() {
      var var1: Boolean;
      if (this.weakRefQueue != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         while (true) {
            try {
               var var2: Reference = this.weakRefQueue.remove();
               this.cleanWeakRef(var2 as HashedWeakRef<?>);
            } catch (InterruptedException var3) {
               Thread.currentThread().interrupt();
               return;
            }
         }
      } else {
         throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
      }
   }

   private inner class Core(allocated: Int) {
      @JvmStatic
      private AtomicIntegerFieldUpdater load$FU = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.Core.class, "load");
      private AtomicReferenceArray keys;
      @Volatile
      @Volatile
      private int load;
      ConcurrentWeakMap<K, V> this$0;
      private AtomicReferenceArray values;

      private final val allocated: Int
      private final val keys: AtomicArray<HashedWeakRef<Any>?>
      private final val load: AtomicInt
      private final val shift: Int
      private final val threshold: Int
      private final val values: AtomicArray<Any?>

      init {
         this.this$0 = var1;
         this.allocated = var2;
         this.shift = Integer.numberOfLeadingZeros(var2) + 1;
         this.threshold = var2 * 2 / 3;
         this.keys = new AtomicReferenceArray(var2);
         this.values = new AtomicReferenceArray(var2);
      }

      private fun index(hash: Int): Int {
         return var1 * -1640531527 ushr this.shift;
      }

      private fun removeCleanedAt(index: Int) {
         var var2: Any;
         do {
            var2 = this.values.get(var1);
            if (var2 == null) {
               return;
            }

            if (var2 is Marked) {
               return;
            }
         } while (!this.values.compareAndSet(var1, var2, null));

         ConcurrentWeakMap.access$decrementSize(this.this$0);
      }

      fun `update$atomicfu`(var1: AtomicIntegerFieldUpdater, var2: (Int?) -> Int, var3: Any) {
         var var4: Int;
         do {
            var4 = var1.get(var3);
         } while (!var1.compareAndSet(var3, var4, ((java.lang.Number)var2.invoke(var4)).intValue()));
      }

      public fun cleanWeakRef(weakRef: HashedWeakRef<*>) {
         var var2: Int = this.index(var1.hash);

         while (true) {
            var var4: HashedWeakRef = this.keys.get(var2) as HashedWeakRef;
            if (var4 == null) {
               return;
            }

            if (var4 === var1) {
               this.removeCleanedAt(var2);
               return;
            }

            var var3: Int = var2;
            if (var2 == 0) {
               var3 = this.allocated;
            }

            var2 = var3 - 1;
         }
      }

      public fun getImpl(key: Any): Any? {
         var var2: Int = this.index(var1.hashCode());

         while (true) {
            var var4: HashedWeakRef = this.keys.get(var2) as HashedWeakRef;
            if (var4 == null) {
               return null;
            }

            var var6: Any = var4.get();
            if (var1 == var6) {
               var6 = this.values.get(var2);
               var1 = var6;
               if (var6 is Marked) {
                  var1 = (var6 as Marked).ref;
               }

               return (V)var1;
            }

            if (var6 == null) {
               this.removeCleanedAt(var2);
            }

            var var3: Int = var2;
            if (var2 == 0) {
               var3 = this.allocated;
            }

            var2 = var3 - 1;
         }
      }

      public fun <E> keyValueIterator(factory: (Any, Any) -> E): MutableIterator<E> {
         return new ConcurrentWeakMap.Core.KeyValueIterator(this, var1);
      }

      public fun putImpl(key: Any, value: Any?, weakKey0: HashedWeakRef<Any>?): Any? {
         var var4: Int = this.index(var1.hashCode());
         var var5: Int = 0;

         while (true) {
            var var7: HashedWeakRef = this.keys.get(var4) as HashedWeakRef;
            if (var7 == null) {
               if (var2 == null) {
                  return null;
               }

               var var10: Boolean = (boolean)var5;
               if (!var5) {
                  var var12: AtomicIntegerFieldUpdater = load$FU;

                  do {
                     var5 = var12.get(this);
                     if (var5 >= this.threshold) {
                        return ConcurrentWeakMapKt.access$getREHASH$p();
                     }
                  } while (!var12.compareAndSet(this, var5, var5 + 1));

                  var10 = true;
               }

               var7 = var3;
               if (var3 == null) {
                  var7 = new HashedWeakRef<>(var1, ConcurrentWeakMap.access$getWeakRefQueue$p(this.this$0));
               }

               if (this.keys.compareAndSet(var4, null, var7)) {
                  break;
               }

               var5 = var10;
               var3 = var7;
            } else {
               var var11: Any = var7.get();
               if (var1 == var11) {
                  if (var5) {
                     load$FU.decrementAndGet(this);
                  }
                  break;
               }

               if (var11 == null) {
                  this.removeCleanedAt(var4);
               }

               var var6: Int = var4;
               if (var4 == 0) {
                  var6 = this.allocated;
               }

               var4 = var6 - 1;
            }
         }

         do {
            var1 = this.values.get(var4);
            if (var1 is Marked) {
               return ConcurrentWeakMapKt.access$getREHASH$p();
            }
         } while (!this.values.compareAndSet(var4, var1, var2));

         return var1;
      }

      public fun rehash(): kotlinx.coroutines.debug.internal.ConcurrentWeakMap.Core {
         label39:
         while (true) {
            var var5: ConcurrentWeakMap.Core = this.this$0.new Core((int)this.this$0, Integer.highestOneBit(RangesKt.coerceAtLeast(this.this$0.size(), 4)) * 4);
            var var7: Int = 0;

            for (int var2 = this.allocated; var7 < var2; var7++) {
               var var6: HashedWeakRef = this.keys.get(var7) as HashedWeakRef;
               var var3: Any;
               if (var6 != null) {
                  var3 = var6.get();
               } else {
                  var3 = null;
               }

               if (var6 != null && var3 == null) {
                  this.removeCleanedAt(var7);
               }

               var var4: Any;
               do {
                  var4 = this.values.get(var7);
                  if (var4 is Marked) {
                     var4 = (var4 as Marked).ref;
                     break;
                  }
               } while (!this.values.compareAndSet(var7, var4, ConcurrentWeakMapKt.access$mark(var4)));

               if (var3 != null && var4 != null && var5.putImpl(var3, (HashedWeakRef)var4, var6) === ConcurrentWeakMapKt.access$getREHASH$p()) {
                  continue label39;
               }
            }

            return var5;
         }
      }

      private inner class KeyValueIterator<E>(factory: (Any, Any) -> Any) : java.util.Iterator<E>, KMutableIterator {
         ConcurrentWeakMap<K, V>.Core this$0;

         private final val factory: (Any, Any) -> Any
         private final var index: Int
         private final lateinit var key: Any
         private final lateinit var value: Any

         init {
            this.this$0 = var1;
            this.factory = var2;
            this.index = -1;
            this.findNext();
         }

         private fun findNext() {
            while (true) {
               var var1: Int = this.index + 1;
               this.index += 1;
               if (var1 < ConcurrentWeakMap.Core.access$getAllocated$p(this.this$0)) {
                  var var2: HashedWeakRef = ConcurrentWeakMap.Core.access$getKeys$p(this.this$0).get(this.index) as HashedWeakRef;
                  if (var2 == null) {
                     continue;
                  }

                  var var4: Any = var2.get();
                  if (var4 == null) {
                     continue;
                  }

                  this.key = (K)var4;
                  var var3: Any = ConcurrentWeakMap.Core.access$getValues$p(this.this$0).get(this.index);
                  var4 = var3;
                  if (var3 is Marked) {
                     var4 = (var3 as Marked).ref;
                  }

                  if (var4 == null) {
                     continue;
                  }

                  this.value = (V)var4;
               }

               return;
            }
         }

         public override operator fun hasNext(): Boolean {
            var var1: Boolean;
            if (this.index < ConcurrentWeakMap.Core.access$getAllocated$p(this.this$0)) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public override operator fun next(): Any {
            if (this.index < ConcurrentWeakMap.Core.access$getAllocated$p(this.this$0)) {
               var var1: Any = this.key;
               if (this.key == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("key");
                  var1 = Unit.INSTANCE;
               }

               var var6: Any = this.value;
               if (this.value == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("value");
                  var6 = Unit.INSTANCE;
               }

               var1 = this.factory.invoke((K)var1, (V)var6);
               this.findNext();
               return (E)var1;
            } else {
               throw new NoSuchElementException();
            }
         }

         public open fun remove(): Nothing {
            ConcurrentWeakMapKt.access$noImpl();
            throw new KotlinNothingValueException();
         }
      }
   }

   private class Entry<K, V>(key: Any, value: Any) : java.util.Map.Entry<K, V>, KMutableMap.Entry {
      public open val key: Any
      public open val value: Any

      init {
         this.key = (K)var1;
         this.value = (V)var2;
      }

      public override fun setValue(newValue: Any): Any {
         ConcurrentWeakMapKt.access$noImpl();
         throw new KotlinNothingValueException();
      }
   }

   private inner class KeyValueSet<E>(factory: (Any, Any) -> Any) : AbstractMutableSet<E> {
      ConcurrentWeakMap<K, V> this$0;

      private final val factory: (Any, Any) -> Any
      public open val size: Int
         public open get() {
            return this.this$0.size();
         }


      init {
         this.this$0 = var1;
         this.factory = var2;
      }

      public override fun add(element: Any): Boolean {
         ConcurrentWeakMapKt.access$noImpl();
         throw new KotlinNothingValueException();
      }

      public override operator fun iterator(): MutableIterator<Any> {
         return (ConcurrentWeakMap.access$getCore$FU$p().get(this.this$0) as ConcurrentWeakMap.Core).keyValueIterator(this.factory);
      }
   }
}
