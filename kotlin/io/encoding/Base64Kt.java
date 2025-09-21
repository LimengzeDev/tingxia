package kotlin.io.encoding

private final val base64DecodeMap: IntArray
private final val base64EncodeMap: ByteArray
private final val base64UrlDecodeMap: IntArray
private final val base64UrlEncodeMap: ByteArray

@JvmSynthetic
fun `access$getBase64DecodeMap$p`(): IntArray {
   return base64DecodeMap;
}

@JvmSynthetic
fun `access$getBase64EncodeMap$p`(): ByteArray {
   return base64EncodeMap;
}

@JvmSynthetic
fun `access$getBase64UrlDecodeMap$p`(): IntArray {
   return base64UrlDecodeMap;
}

@JvmSynthetic
fun `access$getBase64UrlEncodeMap$p`(): ByteArray {
   return base64UrlEncodeMap;
}

@JvmSynthetic
fun `getBase64DecodeMap$annotations`() {
}

@JvmSynthetic
fun `getBase64EncodeMap$annotations`() {
}

@JvmSynthetic
fun `getBase64UrlDecodeMap$annotations`() {
}

@JvmSynthetic
fun `getBase64UrlEncodeMap$annotations`() {
}

internal fun isInMimeAlphabet(symbol: Int): Boolean {
   var var2: Boolean = true;
   var var1: Boolean;
   if (var0 >= 0 && var0 < base64DecodeMap.length) {
      var1 = true;
   } else {
      var1 = false;
   }

   if (!var1 || base64DecodeMap[var0] == -1) {
      var2 = false;
   }

   return var2;
}

