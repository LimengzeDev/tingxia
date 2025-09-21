package okhttp3.internal.http

import java.net.ProtocolException
import okhttp3.Protocol
import okhttp3.Response

class StatusLine(protocol: Protocol, code: Int, message: String) {
   @JvmStatic
   public StatusLine.Companion Companion = new StatusLine.Companion(null);
   @JvmStatic
   public int HTTP_CONTINUE = 100;
   @JvmStatic
   public int HTTP_MISDIRECTED_REQUEST = 421;
   @JvmStatic
   public int HTTP_PERM_REDIRECT = 308;
   @JvmStatic
   public int HTTP_TEMP_REDIRECT = 307;

   public final val code: Int
   public final val message: String
   public final val protocol: Protocol

   init {
      this.protocol = var1;
      this.code = var2;
      this.message = var3;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      if (this.protocol === Protocol.HTTP_1_0) {
         var1.append("HTTP/1.0");
      } else {
         var1.append("HTTP/1.1");
      }

      var1.append(' ');
      var1.append(this.code);
      var1.append(' ');
      var1.append(this.message);
      var var2: java.lang.String = var1.toString();
      return var2;
   }

   companion object Companion private constructor() {
      public const val HTTP_CONTINUE: Int
      public const val HTTP_MISDIRECTED_REQUEST: Int
      public const val HTTP_PERM_REDIRECT: Int
      public const val HTTP_TEMP_REDIRECT: Int


      public fun get(response: Response): StatusLine {
         return new StatusLine(var1.protocol(), var1.code(), var1.message());
      }

      @Throws(java/io/IOException::class)
      public fun parse(statusLine: String): StatusLine {
         var var5: Boolean = StringsKt.startsWith$default(var1, "HTTP/1.", false, 2, null);
         var var2: Byte = 9;
         var var6: Protocol;
         if (var5) {
            if (var1.length() < 9 || var1.charAt(8) != ' ') {
               var var13: StringBuilder = new StringBuilder();
               var13.append("Unexpected status line: ");
               var13.append(var1);
               throw (new ProtocolException(var13.toString())) as java.lang.Throwable;
            }

            var var3: Int = var1.charAt(7) - '0';
            if (var3 == 0) {
               var6 = Protocol.HTTP_1_0;
            } else {
               if (var3 != 1) {
                  var var12: StringBuilder = new StringBuilder();
                  var12.append("Unexpected status line: ");
                  var12.append(var1);
                  throw (new ProtocolException(var12.toString())) as java.lang.Throwable;
               }

               var6 = Protocol.HTTP_1_1;
            }
         } else {
            if (!StringsKt.startsWith$default(var1, "ICY ", false, 2, null)) {
               var var17: StringBuilder = new StringBuilder();
               var17.append("Unexpected status line: ");
               var17.append(var1);
               throw (new ProtocolException(var17.toString())) as java.lang.Throwable;
            }

            var6 = Protocol.HTTP_1_0;
            var2 = 4;
         }

         var var4: Int = var1.length();
         var var10: Int = var2 + 3;
         if (var4 >= var2 + 3) {
            try {
               var var7: java.lang.String = var1.substring(var2, var10);
               var4 = Integer.parseInt(var7);
            } catch (NumberFormatException var8) {
               var var15: StringBuilder = new StringBuilder();
               var15.append("Unexpected status line: ");
               var15.append(var1);
               throw (new ProtocolException(var15.toString())) as java.lang.Throwable;
            }

            if (var1.length() > var10) {
               if (var1.charAt(var10) != ' ') {
                  var var16: StringBuilder = new StringBuilder();
                  var16.append("Unexpected status line: ");
                  var16.append(var1);
                  throw (new ProtocolException(var16.toString())) as java.lang.Throwable;
               }

               var1 = var1.substring(var2 + 4);
            } else {
               var1 = "";
            }

            return new StatusLine(var6, var4, var1);
         } else {
            var var14: StringBuilder = new StringBuilder();
            var14.append("Unexpected status line: ");
            var14.append(var1);
            throw (new ProtocolException(var14.toString())) as java.lang.Throwable;
         }
      }
   }
}
