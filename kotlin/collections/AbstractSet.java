package kotlin.collections

import kotlin.jvm.internal.markers.KMappedMarker

abstract class AbstractSet<E> : AbstractCollection<E>, java.util.Set<E>, KMappedMarker {
   @JvmStatic
   public AbstractSet.Companion Companion = new AbstractSet.Companion(null);

   open fun AbstractSet() {
   }

   public override operator fun equals(other: Any?): Boolean {
      if (var1 === this) {
         return true;
      } else {
         return var1 is java.util.Set && Companion.setEquals$kotlin_stdlib(this, var1 as java.util.Set<?>);
      }
   }

   public override fun hashCode(): Int {
      return Companion.unorderedHashCode$kotlin_stdlib(this);
   }

   override fun iterator(): MutableIterator<E> {
      throw new UnsupportedOperationException("Operation is not supported for read-only collection");
   }

   internal companion object Companion private constructor() {
      internal fun setEquals(c: Set<*>, other: Set<*>): Boolean {
         return var1.size() == var2.size() && var1.containsAll(var2);
      }

      internal fun unorderedHashCode(c: Collection<*>): Int {
         var var5: java.util.Iterator = var1.iterator();
         var var2: Int = 0;

         while (var5.hasNext()) {
            var var4: Any = var5.next();
            var var3: Int;
            if (var4 != null) {
               var3 = var4.hashCode();
            } else {
               var3 = 0;
            }

            var2 += var3;
         }

         return var2;
      }
   }
}
