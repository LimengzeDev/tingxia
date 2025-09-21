package okio

@JvmSynthetic
// $VF: Class flags could not be determined
internal class Okio__OkioKt {
   @JvmStatic
   public fun blackholeSink(): Sink {
      return new BlackholeSink();
   }

   @JvmStatic
   public fun Sink.buffer(): BufferedSink {
      return new RealBufferedSink(var0);
   }

   @JvmStatic
   public fun Source.buffer(): BufferedSource {
      return new RealBufferedSource(var0);
   }
}
