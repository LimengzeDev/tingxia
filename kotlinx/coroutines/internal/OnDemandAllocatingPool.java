package kotlinx.coroutines.internal

import java.util.ArrayList
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceArray
import kotlinx.atomicfu.AtomicArray
import kotlinx.atomicfu.AtomicInt

internal class OnDemandAllocatingPool<T>(maxCapacity: Int, create: (Int) -> Any) {
   @JvmStatic
   private AtomicIntegerFieldUpdater controlState$FU = AtomicIntegerFieldUpdater.newUpdater(OnDemandAllocatingPool.class, "controlState");
   @Volatile
   @Volatile
   private int controlState;
   private AtomicReferenceArray elements;

   private final val controlState: AtomicInt
   private final val create: (Int) -> Any
   private final val elements: AtomicArray<Any?>
   private final val maxCapacity: Int

   init {
      this.maxCapacity = var1;
      this.create = var2;
      this.elements = new AtomicReferenceArray(var1);
   }

   private inline fun Int.isClosed(): Boolean {
      var var2: Boolean;
      if ((var1 and Integer.MIN_VALUE) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   fun `loop$atomicfu`(var1: AtomicIntegerFieldUpdater, var2: (Int?) -> Unit, var3: Any) {
      while (true) {
         var2.invoke(var1.get(var3));
      }
   }

   private inline fun tryForbidNewElements(): Int {
      var var3: AtomicIntegerFieldUpdater = controlState$FU;

      var var2: Int;
      do {
         var2 = var3.get(this);
         var var1: Boolean;
         if ((var2 and Integer.MIN_VALUE) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            return 0;
         }
      } while (!controlState$FU.compareAndSet(this, var2, -2147483648 | var2));

      return var2;
   }

   public fun allocate(): Boolean {
      var var3: AtomicIntegerFieldUpdater = controlState$FU;

      var var2: Int;
      do {
         var2 = var3.get(this);
         var var1: Boolean;
         if ((Integer.MIN_VALUE and var2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            return false;
         }

         if (var2 >= this.maxCapacity) {
            return true;
         }
      } while (!controlState$FU.compareAndSet(this, var2, var2 + 1));

      this.elements.set(var2, this.create.invoke(var2));
      return true;
   }

   public fun close(): List<Any> {
      var var3: AtomicIntegerFieldUpdater = controlState$FU;

      var var6: Int;
      while (true) {
         var var2: Int = var3.get(this);
         var var1: Boolean;
         if ((var2 and Integer.MIN_VALUE) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var6 = 0;
            break;
         }

         if (controlState$FU.compareAndSet(this, var2, Integer.MIN_VALUE or var2)) {
            var6 = var2;
            break;
         }
      }

      var var4: java.lang.Iterable = RangesKt.until(0, var6);
      var var8: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
      var var5: java.util.Iterator = var4.iterator();

      while (var5.hasNext()) {
         var6 = (var5 as IntIterator).nextInt();

         do {
            var9 = this.elements.getAndSet(var6, null);
         } while (var9 == null);

         var8.add(var9);
      }

      return var8 as java.util.List<T>;
   }

   internal fun stateRepresentation(): String {
      var var2: Int = controlState$FU.get(this);
      var var1: Boolean = false;
      var var5: java.lang.Iterable = RangesKt.until(0, Integer.MAX_VALUE and var2);
      var var4: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10));
      var var8: java.util.Iterator = var5.iterator();

      while (var8.hasNext()) {
         var4.add(this.elements.get((var8 as IntIterator).nextInt()));
      }

      var var9: java.lang.String = (var4 as java.util.List).toString();
      if ((var2 and Integer.MIN_VALUE) != 0) {
         var1 = true;
      }

      var var7: java.lang.String;
      if (var1) {
         var7 = "[closed]";
      } else {
         var7 = "";
      }

      var var6: StringBuilder = new StringBuilder();
      var6.append(var9);
      var6.append(var7);
      return var6.toString();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("OnDemandAllocatingPool(");
      var1.append(this.stateRepresentation$kotlinx_coroutines_core());
      var1.append(')');
      return var1.toString();
   }
}
