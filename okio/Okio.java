package okio

import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.net.Socket
import java.nio.file.OpenOption
import java.nio.file.Path

// $VF: Class flags could not be determined
internal class Okio {
   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   fun appendingSink(var0: File): Sink {
      return Okio__JvmOkioKt.appendingSink(var0);
   }

   @JvmStatic
   fun blackhole(): Sink {
      return Okio__OkioKt.blackhole();
   }

   @JvmStatic
   fun buffer(var0: Sink): BufferedSink {
      return Okio__OkioKt.buffer(var0);
   }

   @JvmStatic
   fun buffer(var0: Source): BufferedSource {
      return Okio__OkioKt.buffer(var0);
   }

   @JvmStatic
   fun isAndroidGetsocknameError(var0: AssertionError): Boolean {
      return Okio__JvmOkioKt.isAndroidGetsocknameError(var0);
   }

   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   fun sink(var0: File): Sink {
      return sink$default(var0, false, 1, null);
   }

   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   fun sink(var0: File, var1: Boolean): Sink {
      return Okio__JvmOkioKt.sink(var0, var1);
   }

   @JvmStatic
   fun sink(var0: OutputStream): Sink {
      return Okio__JvmOkioKt.sink(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   fun sink(var0: Socket): Sink {
      return Okio__JvmOkioKt.sink(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   fun sink(var0: Path, vararg var1: OpenOption): Sink {
      return Okio__JvmOkioKt.sink(var0, var1);
   }

   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   fun source(var0: File): Source {
      return Okio__JvmOkioKt.source(var0);
   }

   @JvmStatic
   fun source(var0: InputStream): Source {
      return Okio__JvmOkioKt.source(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   fun source(var0: Socket): Source {
      return Okio__JvmOkioKt.source(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   fun source(var0: Path, vararg var1: OpenOption): Source {
      return Okio__JvmOkioKt.source(var0, var1);
   }
}
