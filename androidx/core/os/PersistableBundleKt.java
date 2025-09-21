package androidx.core.os

import android.os.PersistableBundle
import android.os.Build.VERSION
import java.util.Objects

public fun persistableBundleOf(vararg pairs: Pair<String, Any?>): PersistableBundle {
   var var4: PersistableBundle = new PersistableBundle(var0.length);
   var var2: Int = var0.length;
   var var1: Int = 0;

   while (var1 < var2) {
      var var5: Pair = var0[var1];
      var1++;
      var var3: java.lang.String = var5.component1() as java.lang.String;
      var var13: Any = var5.component2();
      if (var13 == null) {
         var4.putString(var3, null);
      } else if (var13 is java.lang.Boolean) {
         if (VERSION.SDK_INT < 22) {
            var var7: StringBuilder = new StringBuilder();
            var7.append("Illegal value type boolean for key \"");
            var7.append(var3);
            var7.append('"');
            throw new IllegalArgumentException(var7.toString());
         }

         var4.putBoolean(var3, var13 as java.lang.Boolean);
      } else if (var13 is java.lang.Double) {
         var4.putDouble(var3, (var13 as java.lang.Number).doubleValue());
      } else if (var13 is Integer) {
         var4.putInt(var3, (var13 as java.lang.Number).intValue());
      } else if (var13 is java.lang.Long) {
         var4.putLong(var3, (var13 as java.lang.Number).longValue());
      } else if (var13 is java.lang.String) {
         var4.putString(var3, var13 as java.lang.String);
      } else if (var13 is boolean[]) {
         if (VERSION.SDK_INT < 22) {
            var var8: StringBuilder = new StringBuilder();
            var8.append("Illegal value type boolean[] for key \"");
            var8.append(var3);
            var8.append('"');
            throw new IllegalArgumentException(var8.toString());
         }

         var4.putBooleanArray(var3, var13 as boolean[]);
      } else if (var13 is double[]) {
         var4.putDoubleArray(var3, var13 as double[]);
      } else if (var13 is int[]) {
         var4.putIntArray(var3, var13 as int[]);
      } else if (var13 is long[]) {
         var4.putLongArray(var3, var13 as long[]);
      } else {
         if (var13 !is Object[]) {
            var var10: java.lang.String = var13.getClass().getCanonicalName();
            var var12: StringBuilder = new StringBuilder();
            var12.append("Illegal value type ");
            var12.append((Object)var10);
            var12.append(" for key \"");
            var12.append(var3);
            var12.append('"');
            throw new IllegalArgumentException(var12.toString());
         }

         var var6: Class = var13.getClass().getComponentType();
         if (!java.lang.String.class.isAssignableFrom(var6)) {
            var var9: java.lang.String = var6.getCanonicalName();
            var var11: StringBuilder = new StringBuilder();
            var11.append("Illegal value array type ");
            var11.append((Object)var9);
            var11.append(" for key \"");
            var11.append(var3);
            var11.append('"');
            throw new IllegalArgumentException(var11.toString());
         }

         Objects.requireNonNull(var13, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
         var4.putStringArray(var3, var13 as java.lang.String[]);
      }
   }

   return var4;
}

