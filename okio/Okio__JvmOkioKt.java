package okio

import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.net.Socket
import java.nio.file.Files
import java.nio.file.OpenOption
import java.nio.file.Path
import java.util.Arrays
import java.util.logging.Logger

@JvmSynthetic
// $VF: Class flags could not be determined
internal class Okio__JvmOkioKt {
   private final val logger: Logger = Logger.getLogger("okio.Okio")
   internal final val isAndroidGetsocknameError: Boolean
      internal final get() {
         var var4: java.lang.Throwable = var0.getCause();
         var var1: Boolean = false;
         if (var4 != null) {
            var var5: java.lang.String = var0.getMessage();
            var var2: Boolean;
            if (var5 != null) {
               var2 = StringsKt.contains$default(var5, "getsockname failed", false, 2, null);
            } else {
               var2 = false;
            }

            var1 = false;
            if (var2) {
               var1 = true;
            }
         }

         return var1;
      }


   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   public fun File.appendingSink(): Sink {
      return Okio.sink(new FileOutputStream(var0, true));
   }

   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   fun sink(var0: File): Sink {
      return Okio.sink$default(var0, false, 1, null);
   }

   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   public fun File.sink(append: Boolean): Sink {
      return Okio.sink(new FileOutputStream(var0, var1));
   }

   @JvmStatic
   public fun OutputStream.sink(): Sink {
      return new OutputStreamSink(var0, new Timeout());
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Socket.sink(): Sink {
      var var1: SocketAsyncTimeout = new SocketAsyncTimeout(var0);
      var var2: OutputStream = var0.getOutputStream();
      return var1.sink(new OutputStreamSink(var2, var1));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Path.sink(vararg options: OpenOption): Sink {
      var var2: OutputStream = Files.newOutputStream(var0, Arrays.copyOf(var1, var1.length));
      return Okio.sink(var2);
   }

   @Throws(java/io/FileNotFoundException::class)
   @JvmStatic
   public fun File.source(): Source {
      return Okio.source(new FileInputStream(var0));
   }

   @JvmStatic
   public fun InputStream.source(): Source {
      return new InputStreamSource(var0, new Timeout());
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Socket.source(): Source {
      var var1: SocketAsyncTimeout = new SocketAsyncTimeout(var0);
      var var2: InputStream = var0.getInputStream();
      return var1.source(new InputStreamSource(var2, var1));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Path.source(vararg options: OpenOption): Source {
      var var2: InputStream = Files.newInputStream(var0, Arrays.copyOf(var1, var1.length));
      return Okio.source(var2);
   }
}
