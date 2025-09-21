package androidx.core.util

import java.io.FileOutputStream
import java.nio.charset.Charset
import kotlin.jvm.internal.InlineMarker

public inline fun android.util.AtomicFile.readBytes(): ByteArray {
   var var1: ByteArray = var0.readFully();
   return var1;
}

public fun android.util.AtomicFile.readText(charset: Charset): String {
   var var2: ByteArray = var0.readFully();
   return new java.lang.String(var2, var1);
}

@JvmSynthetic
fun `readText$default`(var0: android.util.AtomicFile, var1: Charset, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 1) != 0) {
      var1 = Charsets.UTF_8;
   }

   return readText(var0, var1);
}

public inline fun android.util.AtomicFile.tryWrite(block: (FileOutputStream) -> Unit) {
   label13: {
      var var2: FileOutputStream = var0.startWrite();

      try {
         ;
      } catch (java.lang.Throwable var3) {
         InlineMarker.finallyStart(1);
         var0.failWrite(var2);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.finishWrite(var2);
      InlineMarker.finallyEnd(1);
   }
}

public fun android.util.AtomicFile.writeBytes(array: ByteArray) {
   label13: {
      var var2: FileOutputStream = var0.startWrite();

      try {
         ;
      } catch (java.lang.Throwable var3) {
         var0.failWrite(var2);
      }

      var0.finishWrite(var2);
   }
}

public fun android.util.AtomicFile.writeText(text: String, charset: Charset) {
   var var3: ByteArray = var1.getBytes(var2);
   writeBytes(var0, var3);
}

@JvmSynthetic
fun `writeText$default`(var0: android.util.AtomicFile, var1: java.lang.String, var2: Charset, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = Charsets.UTF_8;
   }

   writeText(var0, var1, var2);
}

