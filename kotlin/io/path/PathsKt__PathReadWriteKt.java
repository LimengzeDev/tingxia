package kotlin.io.path

import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.Closeable
import java.io.InputStream
import java.io.InputStreamReader
import java.io.OutputStream
import java.io.OutputStreamWriter
import java.nio.charset.Charset
import java.nio.file.Files
import java.nio.file.OpenOption
import java.nio.file.Path
import java.nio.file.StandardOpenOption
import java.util.Arrays
import kotlin.jvm.internal.InlineMarker

// $VF: Class flags could not be determined
internal class PathsKt__PathReadWriteKt {
   open fun PathsKt__PathReadWriteKt() {
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.appendBytes(array: ByteArray) {
      Files.write(var0, var1, StandardOpenOption.APPEND);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.appendLines(lines: Iterable<CharSequence>, charset: Charset): Path {
      var0 = Files.write(var0, var1, var2, StandardOpenOption.APPEND);
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.appendLines(lines: Sequence<CharSequence>, charset: Charset): Path {
      var0 = Files.write(var0, SequencesKt.asIterable(var1), var2, StandardOpenOption.APPEND);
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Path.appendText(text: CharSequence, charset: Charset) {
      label18: {
         var var9: OutputStream = Files.newOutputStream(var0, StandardOpenOption.APPEND);
         var var10: Closeable = new OutputStreamWriter(var9, var2);

         try {
            (var10 as OutputStreamWriter).append(var1);
         } catch (java.lang.Throwable var4) {
            var var11: java.lang.Throwable = var4;

            try {
               throw var11;
            } catch (java.lang.Throwable var3) {
               CloseableKt.closeFinally(var10, var4);
            }
         }

         CloseableKt.closeFinally(var10, null);
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.bufferedReader(charset: Charset, bufferSize: Int, vararg options: OpenOption): BufferedReader {
      return new BufferedReader(new InputStreamReader(Files.newInputStream(var0, Arrays.copyOf(var3, var3.length)), var1), var2);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.bufferedWriter(charset: Charset, bufferSize: Int, vararg options: OpenOption): BufferedWriter {
      return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(var0, Arrays.copyOf(var3, var3.length)), var1), var2);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.forEachLine(charset: Charset, action: (String) -> Unit) {
      label42: {
         var var23: BufferedReader = Files.newBufferedReader(var0, var1);
         var var24: Closeable = var23 as BufferedReader;

         label43: {
            var var10000: java.lang.Throwable;
            label38: {
               try {
                  var25 = TextStreamsKt.lineSequence(var24 as BufferedReader).iterator();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label38;
               }

               while (true) {
                  try {
                     if (var25.hasNext()) {
                        var2.invoke(var25.next());
                        continue;
                     }
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break;
                  }

                  try {
                     break label43;
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break;
                  }
               }
            }

            var var26: java.lang.Throwable = var10000;

            try {
               throw var26;
            } catch (java.lang.Throwable var3) {
               InlineMarker.finallyStart(1);
               CloseableKt.closeFinally(var23 as BufferedReader, var10000);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         CloseableKt.closeFinally(var23 as BufferedReader, null);
         InlineMarker.finallyEnd(1);
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.inputStream(vararg options: OpenOption): InputStream {
      var var2: InputStream = Files.newInputStream(var0, Arrays.copyOf(var1, var1.length));
      return var2;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.outputStream(vararg options: OpenOption): OutputStream {
      var var2: OutputStream = Files.newOutputStream(var0, Arrays.copyOf(var1, var1.length));
      return var2;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.readBytes(): ByteArray {
      var var1: ByteArray = Files.readAllBytes(var0);
      return var1;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.readLines(charset: Charset): List<String> {
      var var2: java.util.List = Files.readAllLines(var0, var1);
      return var2;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Path.readText(charset: Charset): String {
      label18: {
         var var9: Closeable = new InputStreamReader(Files.newInputStream(var0, Arrays.copyOf(new OpenOption[0], 0)), var1);

         try {
            var11 = TextStreamsKt.readText(var9 as InputStreamReader);
         } catch (java.lang.Throwable var4) {
            var var10: java.lang.Throwable = var4;

            try {
               throw var10;
            } catch (java.lang.Throwable var3) {
               CloseableKt.closeFinally(var9, var4);
            }
         }

         CloseableKt.closeFinally(var9, null);
         return var11;
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.reader(charset: Charset, vararg options: OpenOption): InputStreamReader {
      return new InputStreamReader(Files.newInputStream(var0, Arrays.copyOf(var2, var2.length)), var1);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun <T> Path.useLines(charset: Charset, block: (Sequence<String>) -> T): T {
      label18: {
         var var9: Closeable = Files.newBufferedReader(var0, var1);

         try {
            var var11: BufferedReader = var9 as BufferedReader;
            var12 = var2.invoke(TextStreamsKt.lineSequence(var11));
         } catch (java.lang.Throwable var4) {
            var var10: java.lang.Throwable = var4;

            try {
               throw var10;
            } catch (java.lang.Throwable var3) {
               InlineMarker.finallyStart(1);
               CloseableKt.closeFinally(var9, var4);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         CloseableKt.closeFinally(var9, null);
         InlineMarker.finallyEnd(1);
         return (T)var12;
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.writeBytes(array: ByteArray, vararg options: OpenOption) {
      Files.write(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.writeLines(lines: Iterable<CharSequence>, charset: Charset, vararg options: OpenOption): Path {
      var0 = Files.write(var0, var1, var2, Arrays.copyOf(var3, var3.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.writeLines(lines: Sequence<CharSequence>, charset: Charset, vararg options: OpenOption): Path {
      var0 = Files.write(var0, SequencesKt.asIterable(var1), var2, Arrays.copyOf(var3, var3.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Path.writeText(text: CharSequence, charset: Charset, vararg options: OpenOption) {
      label18: {
         var var10: OutputStream = Files.newOutputStream(var0, Arrays.copyOf(var3, var3.length));
         var var11: Closeable = new OutputStreamWriter(var10, var2);

         try {
            (var11 as OutputStreamWriter).append(var1);
         } catch (java.lang.Throwable var5) {
            var var12: java.lang.Throwable = var5;

            try {
               throw var12;
            } catch (java.lang.Throwable var4) {
               CloseableKt.closeFinally(var11, var5);
            }
         }

         CloseableKt.closeFinally(var11, null);
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.writer(charset: Charset, vararg options: OpenOption): OutputStreamWriter {
      return new OutputStreamWriter(Files.newOutputStream(var0, Arrays.copyOf(var2, var2.length)), var1);
   }
}
