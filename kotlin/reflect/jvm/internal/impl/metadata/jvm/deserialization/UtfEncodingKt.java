package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;

public final class UtfEncodingKt {
   public static final byte[] stringsToBytes(String[] var0) {
      Intrinsics.checkNotNullParameter(var0, "strings");
      int var3 = var0.length;
      int var1 = 0;

      int var2;
      for (var2 = 0; var1 < var3; var1++) {
         var2 += var0[var1].length();
      }

      byte[] var8 = new byte[var2];
      int var5 = var0.length;
      var2 = 0;
      var1 = 0;

      while (var2 < var5) {
         String var7 = var0[var2];
         int var4 = var2 + 1;
         int var6 = var7.length() - 1;
         var2 = var4;
         if (var6 >= 0) {
            var3 = 0;
            var2 = var1;

            while (true) {
               var1 = var2 + 1;
               var8[var2] = (byte)var7.charAt(var3);
               if (var3 == var6) {
                  var2 = var4;
                  break;
               }

               var3++;
               var2 = var1;
            }
         }
      }

      return var8;
   }
}
