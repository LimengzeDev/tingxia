package androidx.core.database

import android.database.Cursor

public inline fun Cursor.getBlobOrNull(index: Int): ByteArray? {
   var var2: ByteArray;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getBlob(var1);
   }

   return var2;
}

public inline fun Cursor.getDoubleOrNull(index: Int): Double? {
   var var2: java.lang.Double;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getDouble(var1);
   }

   return var2;
}

public inline fun Cursor.getFloatOrNull(index: Int): Float? {
   var var2: java.lang.Float;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getFloat(var1);
   }

   return var2;
}

public inline fun Cursor.getIntOrNull(index: Int): Int? {
   var var2: Int;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getInt(var1);
   }

   return var2;
}

public inline fun Cursor.getLongOrNull(index: Int): Long? {
   var var2: java.lang.Long;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getLong(var1);
   }

   return var2;
}

public inline fun Cursor.getShortOrNull(index: Int): Short? {
   var var2: java.lang.Short;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getShort(var1);
   }

   return var2;
}

public inline fun Cursor.getStringOrNull(index: Int): String? {
   var var2: java.lang.String;
   if (var0.isNull(var1)) {
      var2 = null;
   } else {
      var2 = var0.getString(var1);
   }

   return var2;
}

