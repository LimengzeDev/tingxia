package okhttp3.internal

import javax.net.ssl.SSLSocket
import okhttp3.Cache
import okhttp3.ConnectionSpec
import okhttp3.Cookie
import okhttp3.HttpUrl
import okhttp3.Request
import okhttp3.Response
import okhttp3.Headers.Builder

public fun addHeaderLenient(builder: Builder, line: String): Builder {
   return var0.addLenient$okhttp(var1);
}

public fun addHeaderLenient(builder: Builder, name: String, value: String): Builder {
   return var0.addLenient$okhttp(var1, var2);
}

public fun applyConnectionSpec(connectionSpec: ConnectionSpec, sslSocket: SSLSocket, isFallback: Boolean) {
   var0.apply$okhttp(var1, var2);
}

public fun cacheGet(cache: Cache, request: Request): Response? {
   return var0.get$okhttp(var1);
}

public fun cookieToString(cookie: Cookie, forObsoleteRfc2965: Boolean): String {
   return var0.toString$okhttp(var1);
}

public fun parseCookie(currentTimeMillis: Long, url: HttpUrl, setCookie: String): Cookie? {
   return Cookie.Companion.parse$okhttp(var0, var2, var3);
}

