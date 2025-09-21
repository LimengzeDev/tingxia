package androidx.core.content

import android.content.ContentValues

public fun contentValuesOf(vararg pairs: Pair<String, Any?>): ContentValues {
   var var4: ContentValues = new ContentValues(var0.length);
   var var2: Int = var0.length;
   var var1: Int = 0;

   while (var1 < var2) {
      var var5: Pair = var0[var1];
      var1++;
      var var3: java.lang.String = var5.component1() as java.lang.String;
      var var8: Any = var5.component2();
      if (var8 == null) {
         var4.putNull(var3);
      } else if (var8 is java.lang.String) {
         var4.put(var3, var8 as java.lang.String);
      } else if (var8 is Integer) {
         var4.put(var3, var8 as Integer);
      } else if (var8 is java.lang.Long) {
         var4.put(var3, var8 as java.lang.Long);
      } else if (var8 is java.lang.Boolean) {
         var4.put(var3, var8 as java.lang.Boolean);
      } else if (var8 is java.lang.Float) {
         var4.put(var3, var8 as java.lang.Float);
      } else if (var8 is java.lang.Double) {
         var4.put(var3, var8 as java.lang.Double);
      } else if (var8 is byte[]) {
         var4.put(var3, var8 as byte[]);
      } else if (var8 is java.lang.Byte) {
         var4.put(var3, var8 as java.lang.Byte);
      } else {
         if (var8 !is java.lang.Short) {
            var var6: java.lang.String = var8.getClass().getCanonicalName();
            var var7: StringBuilder = new StringBuilder();
            var7.append("Illegal value type ");
            var7.append((Object)var6);
            var7.append(" for key \"");
            var7.append(var3);
            var7.append('"');
            throw new IllegalArgumentException(var7.toString());
         }

         var4.put(var3, var8 as java.lang.Short);
      }
   }

   return var4;
}

