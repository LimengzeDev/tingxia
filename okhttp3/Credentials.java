package okhttp3

import java.nio.charset.Charset
import okio.ByteString

object Credentials private constructor() {
   @JvmStatic
   public Credentials INSTANCE = new Credentials();


   @JvmStatic
   fun basic(var0: java.lang.String, var1: java.lang.String): java.lang.String {
      return basic$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun basic(username: String, password: String, charset: Charset): String {
      var var3: StringBuilder = new StringBuilder();
      var3.append(var0);
      var3.append(':');
      var3.append(var1);
      var1 = ByteString.Companion.encodeString(var3.toString(), var2).base64();
      var var5: StringBuilder = new StringBuilder();
      var5.append("Basic ");
      var5.append(var1);
      return var5.toString();
   }
}
