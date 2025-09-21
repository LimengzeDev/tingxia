package okio

import java.util.Arrays

internal final val BASE64: ByteArray = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio()
internal final val BASE64_URL_SAFE: ByteArray =
   ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio()

internal fun String.decodeBase64ToArray(): ByteArray? {
   var var3: Int;
   for (var3 = var0.length(); var3 > 0; var3--) {
      var var1: Char = var0.charAt(var3 - 1);
      if (var1 != '=' && var1 != '\n' && var1 != '\r' && var1 != ' ' && var1 != '\t') {
         break;
      }
   }

   var var9: Int = (int)((long)var3 * 6L / 8L);
   var var11: ByteArray = new byte[(int)((long)var3 * 6L / 8L)];
   var var4: Int = 0;
   var var6: Int = 0;
   var var5: Int = 0;
   var var2: Int = 0;

   while (var4 < var3) {
      var var7: Int;
      var var8: Int;
      var var14: Int;
      label114: {
         var var10: Char = var0.charAt(var4);
         if ('A' <= var10 && 'Z' >= var10) {
            var14 = var10 - 'A';
         } else if ('a' <= var10 && 'z' >= var10) {
            var14 = var10 - 'G';
         } else if ('0' <= var10 && '9' >= var10) {
            var14 = var10 + 4;
         } else if (var10 != '+' && var10 != '-') {
            if (var10 != '/' && var10 != '_') {
               var8 = var6;
               var14 = var5;
               var7 = var2;
               if (var10 != '\n') {
                  var8 = var6;
                  var14 = var5;
                  var7 = var2;
                  if (var10 != '\r') {
                     var8 = var6;
                     var14 = var5;
                     var7 = var2;
                     if (var10 != ' ') {
                        if (var10 != '\t') {
                           return null;
                        }

                        var8 = var6;
                        var14 = var5;
                        var7 = var2;
                     }
                  }
               }
               break label114;
            }

            var14 = 63;
         } else {
            var14 = 62;
         }

         var5 = var5 shl 6 or var14;
         var8 = ++var6;
         var14 = var5;
         var7 = var2;
         if (var6 % 4 == 0) {
            var14 = var2 + 1;
            var11[var2] = (byte)(var5 shr 16);
            var2 = var14 + 1;
            var11[var14] = (byte)(var5 shr 8);
            var11[var2] = (byte)var5;
            var7 = var2 + 1;
            var14 = var5;
            var8 = var6;
         }
      }

      var4++;
      var6 = var8;
      var5 = var14;
      var2 = var7;
   }

   var var16: Int = var6 % 4;
   if (var6 % 4 != 1) {
      if (var16 != 2) {
         if (var16 == 3) {
            var16 = var5 shl 6;
            var3 = var2 + 1;
            var11[var2] = (byte)(var16 shr 16);
            var2 = var3 + 1;
            var11[var3] = (byte)(var16 shr 8);
         }
      } else {
         var11[var2] = (byte)((var5 shl 12) shr 16);
         var2++;
      }

      if (var2 == var9) {
         return var11;
      } else {
         var var12: ByteArray = Arrays.copyOf(var11, var2);
         return var12;
      }
   } else {
      return null;
   }
}

internal fun ByteArray.encodeBase64(map: ByteArray): String {
   var var10: ByteArray = new byte[(var0.length + 2) / 3 * 4];
   var var5: Int = var0.length - var0.length % 3;
   var var14: Int = 0;

   var var3: Int;
   for (var3 = 0; var14 < var5; var14++) {
      var var6: Int = var14 + 1;
      var var7: Int = var0[var14];
      var14 = var6 + 1;
      var var8: Byte = var0[var6];
      var var20: Byte = var0[var14];
      var var9: Int = var3 + 1;
      var10[var3] = var1[(var7 and 255) shr 2];
      var3 = var9 + 1;
      var10[var9] = var1[(var7 and 3) shl 4 or (var8 and 255) shr 4];
      var7 = var3 + 1;
      var10[var3] = var1[(var8 and 15) shl 2 or (var20 and 255) shr 6];
      var3 = var7 + 1;
      var10[var7] = var1[var20 and 63];
   }

   var5 = var0.length - var5;
   if (var0.length - var5 != 1) {
      if (var5 == 2) {
         var var18: Byte = var0[var14];
         var var21: Byte = var0[var14 + 1];
         var14 = var3 + 1;
         var10[var3] = var1[(var18 and 255) shr 2];
         var3 = var14 + 1;
         var10[var14] = var1[(var18 and 3) shl 4 or (var21 and 255) shr 4];
         var10[var3] = var1[(var21 and 15) shl 2];
         var10[var3 + 1] = (byte)61;
      }
   } else {
      var var16: Byte = var0[var14];
      var5 = var3 + 1;
      var10[var3] = var1[(var16 and 255) shr 2];
      var3 = var5 + 1;
      var10[var5] = var1[(var16 and 3) shl 4];
      var10[var3] = (byte)61;
      var10[var3 + 1] = (byte)61;
   }

   return -Platform.toUtf8String(var10);
}

@JvmSynthetic
fun `encodeBase64$default`(var0: ByteArray, var1: ByteArray, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 1) != 0) {
      var1 = BASE64;
   }

   return encodeBase64(var0, var1);
}

