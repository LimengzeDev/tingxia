package androidx.core.database.sqlite

import android.database.sqlite.SQLiteDatabase
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.InlineMarker

public inline fun <T> SQLiteDatabase.transaction(exclusive: Boolean, body: (SQLiteDatabase) -> T): T {
   label16: {
      if (var1) {
         var0.beginTransaction();
      } else {
         var0.beginTransactionNonExclusive();
      }

      try {
         var var5: Any = var2.invoke(var0);
         var0.setTransactionSuccessful();
      } catch (java.lang.Throwable var3) {
         InlineMarker.finallyStart(1);
         var0.endTransaction();
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.endTransaction();
      InlineMarker.finallyEnd(1);
   }
}

@JvmSynthetic
fun `transaction$default`(var0: SQLiteDatabase, var1: Boolean, var2: Function1, var3: Int, var4: Any): Any {
   label20: {
      if ((var3 and 1) != 0) {
         var1 = true;
      }

      if (var1) {
         var0.beginTransaction();
      } else {
         var0.beginTransactionNonExclusive();
      }

      try {
         var var7: Any = var2.invoke(var0);
         var0.setTransactionSuccessful();
      } catch (java.lang.Throwable var5) {
         InlineMarker.finallyStart(1);
         var0.endTransaction();
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var0.endTransaction();
      InlineMarker.finallyEnd(1);
   }
}

