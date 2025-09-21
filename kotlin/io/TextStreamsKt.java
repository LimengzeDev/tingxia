package kotlin.io

import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.Closeable
import java.io.InputStream
import java.io.Reader
import java.io.StringReader
import java.io.StringWriter
import java.io.Writer
import java.net.URL
import java.nio.charset.Charset
import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.InlineMarker

public inline fun Reader.buffered(bufferSize: Int): BufferedReader {
   var var2: BufferedReader;
   if (var0 is BufferedReader) {
      var2 = var0 as BufferedReader;
   } else {
      var2 = new BufferedReader(var0, var1);
   }

   return var2;
}

public inline fun Writer.buffered(bufferSize: Int): BufferedWriter {
   var var2: BufferedWriter;
   if (var0 is BufferedWriter) {
      var2 = var0 as BufferedWriter;
   } else {
      var2 = new BufferedWriter(var0, var1);
   }

   return var2;
}

@JvmSynthetic
fun `buffered$default`(var0: Reader, var1: Int, var2: Int, var3: Any): BufferedReader {
   if ((var2 and 1) != 0) {
      var1 = 8192;
   }

   var var4: BufferedReader;
   if (var0 is BufferedReader) {
      var4 = var0 as BufferedReader;
   } else {
      var4 = new BufferedReader(var0, var1);
   }

   return var4;
}

@JvmSynthetic
fun `buffered$default`(var0: Writer, var1: Int, var2: Int, var3: Any): BufferedWriter {
   if ((var2 and 1) != 0) {
      var1 = 8192;
   }

   var var4: BufferedWriter;
   if (var0 is BufferedWriter) {
      var4 = var0 as BufferedWriter;
   } else {
      var4 = new BufferedWriter(var0, var1);
   }

   return var4;
}

public fun Reader.copyTo(out: Writer, bufferSize: Int): Long {
   var var5: CharArray = new char[var2];
   var2 = var0.read(var5);

   var var3: Long;
   for (var3 = 0L; var2 >= 0; var2 = var0.read(var5)) {
      var1.write(var5, 0, var2);
      var3 += (long)var2;
   }

   return var3;
}

@JvmSynthetic
fun `copyTo$default`(var0: Reader, var1: Writer, var2: Int, var3: Int, var4: Any): Long {
   if ((var3 and 2) != 0) {
      var2 = 8192;
   }

   return copyTo(var0, var1, var2);
}

public fun Reader.forEachLine(action: (String) -> Unit) {
   label47: {
      var var23: BufferedReader;
      if (var0 is BufferedReader) {
         var23 = var0 as BufferedReader;
      } else {
         var23 = new BufferedReader(var0, 8192);
      }

      var var24: Closeable = var23;

      label48: {
         var var10000: java.lang.Throwable;
         label43: {
            var var2: java.util.Iterator;
            try {
               var2 = lineSequence(var24 as BufferedReader).iterator();
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label43;
            }

            while (true) {
               try {
                  if (var2.hasNext()) {
                     var1.invoke(var2.next());
                     continue;
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break;
               }

               try {
                  break label48;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break;
               }
            }
         }

         var var25: java.lang.Throwable = var10000;

         try {
            throw var25;
         } catch (java.lang.Throwable var3) {
            CloseableKt.closeFinally(var23, var10000);
         }
      }

      CloseableKt.closeFinally(var23, null);
   }
}

public fun BufferedReader.lineSequence(): Sequence<String> {
   return SequencesKt.constrainOnce(new LinesSequence(var0));
}

public fun URL.readBytes(): ByteArray {
   label18: {
      var var9: Closeable = var0.openStream();

      var var10: ByteArray;
      try {
         var var1: InputStream = var9 as InputStream;
         var10 = ByteStreamsKt.readBytes(var1);
      } catch (java.lang.Throwable var4) {
         var var2: java.lang.Throwable = var4;

         try {
            throw var2;
         } catch (java.lang.Throwable var3) {
            CloseableKt.closeFinally(var9, var4);
         }
      }

      CloseableKt.closeFinally(var9, null);
      return var10;
   }
}

public fun Reader.readLines(): List<String> {
   var var1: ArrayList = new ArrayList();
   forEachLine(var0, (new Function1<java.lang.String, Unit>(var1) {
      final ArrayList<java.lang.String> $result;

      {
         super(1);
         this.$result = var1;
      }

      public final void invoke(java.lang.String var1) {
         this.$result.add(var1);
      }
   }) as Function1<? super java.lang.String, Unit>);
   return var1;
}

public fun Reader.readText(): String {
   var var1: StringWriter = new StringWriter();
   copyTo$default(var0, var1, 0, 2, null);
   var var2: java.lang.String = var1.toString();
   return var2;
}

public inline fun URL.readText(charset: Charset): String {
   return new java.lang.String(readBytes(var0), var1);
}

@JvmSynthetic
fun `readText$default`(var0: URL, var1: Charset, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 1) != 0) {
      var1 = Charsets.UTF_8;
   }

   return new java.lang.String(readBytes(var0), var1);
}

public inline fun String.reader(): StringReader {
   return new StringReader(var0);
}

public inline fun <T> Reader.useLines(block: (Sequence<String>) -> T): T {
   label23: {
      var var9: BufferedReader;
      if (var0 is BufferedReader) {
         var9 = var0 as BufferedReader;
      } else {
         var9 = new BufferedReader(var0, 8192);
      }

      var var10: Closeable = var9;

      try {
         var12 = var1.invoke(lineSequence(var10 as BufferedReader));
      } catch (java.lang.Throwable var4) {
         var var11: java.lang.Throwable = var4;

         try {
            throw var11;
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

