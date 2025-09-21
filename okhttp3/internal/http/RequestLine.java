package okhttp3.internal.http

import java.net.Proxy.Type
import okhttp3.HttpUrl
import okhttp3.Request

object RequestLine private constructor() {
   @JvmStatic
   public RequestLine INSTANCE = new RequestLine();


   private fun includeAuthorityInRequestLine(request: Request, proxyType: Type): Boolean {
      var var3: Boolean;
      if (!var1.isHttps() && var2 === Type.HTTP) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public fun get(request: Request, proxyType: Type): String {
      var var4: StringBuilder = new StringBuilder();
      var4.append(var1.method());
      var4.append(' ');
      var var3: RequestLine = INSTANCE;
      if (INSTANCE.includeAuthorityInRequestLine(var1, var2)) {
         var4.append(var1.url());
      } else {
         var4.append(var3.requestPath(var1.url()));
      }

      var4.append(" HTTP/1.1");
      var var5: java.lang.String = var4.toString();
      return var5;
   }

   public fun requestPath(url: HttpUrl): String {
      var var2: java.lang.String = var1.encodedPath();
      var var3: java.lang.String = var1.encodedQuery();
      var var4: java.lang.String = var2;
      if (var3 != null) {
         var var5: StringBuilder = new StringBuilder();
         var5.append(var2);
         var5.append('?');
         var5.append(var3);
         var4 = var5.toString();
      }

      return var4;
   }
}
