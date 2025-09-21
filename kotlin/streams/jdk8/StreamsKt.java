package kotlin.streams.jdk8

import java.util.Spliterator
import java.util.Spliterators
import java.util.PrimitiveIterator.OfDouble
import java.util.PrimitiveIterator.OfInt
import java.util.PrimitiveIterator.OfLong
import java.util.stream.Collectors
import java.util.stream.DoubleStream
import java.util.stream.IntStream
import java.util.stream.LongStream
import java.util.stream.Stream
import java.util.stream.StreamSupport

@JvmSynthetic
fun `$r8$lambda$D6rJ2g9z2pCQAEMFkqgtKPOz0JA`(var0: Sequence): Spliterator {
   return asStream$lambda$4(var0);
}

public fun DoubleStream.asSequence(): Sequence<Double> {
   return new Sequence<java.lang.Double>(var0) {
      final DoubleStream $this_asSequence$inlined;

      {
         this.$this_asSequence$inlined = var1;
      }

      @Override
      public java.util.Iterator<java.lang.Double> iterator() {
         var var1: OfDouble = this.$this_asSequence$inlined.iterator();
         return var1;
      }
   };
}

public fun IntStream.asSequence(): Sequence<Int> {
   return new Sequence<Integer>(var0) {
      final IntStream $this_asSequence$inlined;

      {
         this.$this_asSequence$inlined = var1;
      }

      @Override
      public java.util.Iterator<Integer> iterator() {
         var var1: OfInt = this.$this_asSequence$inlined.iterator();
         return var1;
      }
   };
}

public fun LongStream.asSequence(): Sequence<Long> {
   return new Sequence<java.lang.Long>(var0) {
      final LongStream $this_asSequence$inlined;

      {
         this.$this_asSequence$inlined = var1;
      }

      @Override
      public java.util.Iterator<java.lang.Long> iterator() {
         var var1: OfLong = this.$this_asSequence$inlined.iterator();
         return var1;
      }
   };
}

public fun <T> Stream<T>.asSequence(): Sequence<T> {
   return new Sequence<T>(var0) {
      final Stream $this_asSequence$inlined;

      {
         this.$this_asSequence$inlined = var1;
      }

      @Override
      public java.util.Iterator<T> iterator() {
         var var1: java.util.Iterator = this.$this_asSequence$inlined.iterator();
         return var1;
      }
   };
}

public fun <T> Sequence<T>.asStream(): Stream<T> {
   var var1: Stream = StreamSupport.stream(new StreamsKt$$ExternalSyntheticLambda0(var0), 16, false);
   return var1;
}

fun `asStream$lambda$4`(var0: Sequence): Spliterator {
   return Spliterators.spliteratorUnknownSize(var0.iterator(), 16);
}

public fun DoubleStream.toList(): List<Double> {
   var var1: DoubleArray = var0.toArray();
   return ArraysKt.asList(var1);
}

public fun IntStream.toList(): List<Int> {
   var var1: IntArray = var0.toArray();
   return ArraysKt.asList(var1);
}

public fun LongStream.toList(): List<Long> {
   var var1: LongArray = var0.toArray();
   return ArraysKt.asList(var1);
}

public fun <T> Stream<T>.toList(): List<T> {
   var var1: Any = var0.collect(Collectors.toList());
   return var1 as java.util.List<T>;
}

