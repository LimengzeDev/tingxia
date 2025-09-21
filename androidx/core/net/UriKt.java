package androidx.core.net

import android.net.Uri
import java.io.File
import kotlin.jvm.internal.Intrinsics

public fun Uri.toFile(): File {
   if (var0.getScheme() == "file") {
      var var1: java.lang.String = var0.getPath();
      if (var1 != null) {
         return new File(var1);
      } else {
         throw (new IllegalArgumentException(Intrinsics.stringPlus("Uri path is null: ", var0).toString())) as java.lang.Throwable;
      }
   } else {
      throw (new IllegalArgumentException(Intrinsics.stringPlus("Uri lacks 'file' scheme: ", var0).toString())) as java.lang.Throwable;
   }
}

public inline fun File.toUri(): Uri {
   var var1: Uri = Uri.fromFile(var0);
   return var1;
}

public inline fun String.toUri(): Uri {
   var var1: Uri = Uri.parse(var0);
   return var1;
}

