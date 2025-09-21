package androidx.core.util

import android.util.Range
import kotlin.ranges.ClosedRange.DefaultImpls

public inline infix fun <T : Comparable<T>> Range<T>.and(other: Range<T>): Range<T> {
   var0 = var0.intersect(var1);
   return var0;
}

public inline operator fun <T : Comparable<T>> Range<T>.plus(other: Range<T>): Range<T> {
   var0 = var0.extend(var1);
   return var0;
}

public inline operator fun <T : Comparable<T>> Range<T>.plus(value: T): Range<T> {
   var0 = var0.extend(var1);
   return var0;
}

public inline infix fun <T : Comparable<T>> T.rangeTo(that: T): Range<T> {
   return new Range(var0, var1);
}

public fun <T : Comparable<T>> Range<T>.toClosedRange(): ClosedRange<T> {
   return new ClosedRange<T>(var0) {
      final Range<T> $this_toClosedRange;

      {
         this.$this_toClosedRange = var1;
      }

      public boolean contains(T var1) {
         return DefaultImpls.contains(this, var1);
      }

      public T getEndInclusive() {
         return (T)this.$this_toClosedRange.getUpper();
      }

      public T getStart() {
         return (T)this.$this_toClosedRange.getLower();
      }

      public boolean isEmpty() {
         return DefaultImpls.isEmpty(this);
      }
   };
}

public fun <T : Comparable<T>> ClosedRange<T>.toRange(): Range<T> {
   return new Range(var0.getStart(), var0.getEndInclusive());
}

