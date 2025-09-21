package okhttp3.internal.http1

import okhttp3.Headers
import okio.BufferedSource

class HeadersReader(source: BufferedSource) {
   @JvmStatic
   public HeadersReader.Companion Companion = new HeadersReader.Companion(null);
   @JvmStatic
   private int HEADER_LIMIT = 262144;

   private final var headerLimit: Long
   public final val source: BufferedSource

   init {
      this.source = var1;
      this.headerLimit = (long)262144;
   }

   public fun readHeaders(): Headers {
      var var3: Headers.Builder = new Headers.Builder();

      while (true) {
         var var2: java.lang.String = this.readLine();
         var var1: Boolean;
         if (var2.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            return var3.build();
         }

         var3.addLenient$okhttp(var2);
      }
   }

   public fun readLine(): String {
      var var1: java.lang.String = this.source.readUtf8LineStrict(this.headerLimit);
      this.headerLimit = this.headerLimit - (long)var1.length();
      return var1;
   }

   companion object Companion private constructor() {
      private const val HEADER_LIMIT: Int

   }
}
