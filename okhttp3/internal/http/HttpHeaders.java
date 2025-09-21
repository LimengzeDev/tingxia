package okhttp3.internal.http

import java.io.EOFException
import java.util.ArrayList
import java.util.Collections
import java.util.LinkedHashMap
import okhttp3.Challenge
import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.Headers
import okhttp3.HttpUrl
import okhttp3.Response
import okhttp3.internal.Util
import okhttp3.internal.platform.Platform
import okio.Buffer
import okio.ByteString

private final val QUOTED_STRING_DELIMITERS: ByteString = ByteString.Companion.encodeUtf8("\"\\")
private final val TOKEN_DELIMITERS: ByteString = ByteString.Companion.encodeUtf8("\t ,=")

@Deprecated(level = DeprecationLevel.ERROR, message = "No longer supported", replaceWith = @ReplaceWith(expression = "response.promisesBody()", imports = []))
public fun hasBody(response: Response): Boolean {
   return promisesBody(var0);
}

public fun Headers.parseChallenges(headerName: String): List<Challenge> {
   var var4: java.util.List = new ArrayList();
   var var3: Int = var0.size();

   for (int var2 = 0; var2 < var3; var2++) {
      if (StringsKt.equals(var1, var0.name(var2), true)) {
         var var5: Buffer = new Buffer().writeUtf8(var0.value(var2));

         try {
            readChallengeHeader(var5, var4);
         } catch (EOFException var6) {
            Platform.Companion.get().log("Unable to parse challenge", 5, var6);
         }
      }
   }

   return var4;
}

public fun Response.promisesBody(): Boolean {
   if (var0.request().method() == "HEAD") {
      return false;
   } else {
      var var1: Int = var0.code();
      if ((var1 < 100 || var1 >= 200) && var1 != 204 && var1 != 304) {
         return true;
      } else {
         return Util.headersContentLength(var0) != -1L || StringsKt.equals("chunked", Response.header$default(var0, "Transfer-Encoding", null, 2, null), true);
      }
   }
}

@Throws(java/io/EOFException::class)
private fun Buffer.readChallengeHeader(result: MutableList<Challenge>) {
   var var8: java.lang.String = null as java.lang.String;

   while (true) {
      var var6: java.lang.String = var8;

      while (true) {
         var var9: java.lang.String = var6;
         if (var6 == null) {
            skipCommasAndWhitespace(var0);
            var6 = readToken(var0);
            var9 = var6;
            if (var6 == null) {
               return;
            }
         }

         var var5: Boolean = skipCommasAndWhitespace(var0);
         var var7: java.lang.String = readToken(var0);
         if (var7 == null) {
            if (!var0.exhausted()) {
               return;
            }

            var1.add(new Challenge(var9, MapsKt.emptyMap()));
            return;
         }

         var var2: Byte = (byte)61;
         var var3: Int = Util.skipAll(var0, (byte)61);
         if (!var5 && (skipCommasAndWhitespace(var0) || var0.exhausted())) {
            var var13: StringBuilder = new StringBuilder();
            var13.append(var7);
            var13.append(StringsKt.repeat("=", var3));
            var var14: java.util.Map = Collections.singletonMap(null, var13.toString());
            var1.add(new Challenge(var9, var14));
            break;
         }

         var var10: java.util.Map = new LinkedHashMap();
         var3 = var3 + Util.skipAll(var0, var2);

         while (true) {
            var6 = var7;
            if (var7 == null) {
               var6 = readToken(var0);
               if (skipCommasAndWhitespace(var0)) {
                  break;
               }

               var3 = Util.skipAll(var0, var2);
            }

            if (var3 == 0) {
               break;
            }

            if (var3 > 1) {
               return;
            }

            if (skipCommasAndWhitespace(var0)) {
               return;
            }

            if (startsWith(var0, (byte)34)) {
               var7 = readQuotedString(var0);
            } else {
               var7 = readToken(var0);
            }

            if (var7 == null) {
               return;
            }

            if (var10.put(var6, var7) != null) {
               return;
            }

            if (!skipCommasAndWhitespace(var0) && !var0.exhausted()) {
               return;
            }

            var7 = var8;
         }

         var1.add(new Challenge(var9, var10));
      }
   }
}

@Throws(java/io/EOFException::class)
private fun Buffer.readQuotedString(): String? {
   var var1: Byte = var0.readByte();
   var var2: Byte = (byte)34;
   var var6: Boolean;
   if (var1 == (byte)34) {
      var6 = true;
   } else {
      var6 = false;
   }

   if (var6) {
      var var5: Buffer = new Buffer();

      while (true) {
         var var3: Long = var0.indexOfElement(QUOTED_STRING_DELIMITERS);
         if (var3 == -1L) {
            return null;
         }

         if (var0.getByte(var3) == var2) {
            var5.write(var0, var3);
            var0.readByte();
            return var5.readUtf8();
         }

         if (var0.size() == var3 + 1L) {
            return null;
         }

         var5.write(var0, var3);
         var0.readByte();
         var5.write(var0, 1L);
      }
   } else {
      throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
   }
}

private fun Buffer.readToken(): String? {
   var var3: Long = var0.indexOfElement(TOKEN_DELIMITERS);
   var var1: Long = var3;
   if (var3 == -1L) {
      var1 = var0.size();
   }

   var var5: java.lang.String;
   if (var1 != 0L) {
      var5 = var0.readUtf8(var1);
   } else {
      var5 = null;
   }

   return var5;
}

public fun CookieJar.receiveHeaders(url: HttpUrl, headers: Headers) {
   if (var0 != CookieJar.NO_COOKIES) {
      var var3: java.util.List = Cookie.Companion.parseAll(var1, var2);
      if (!var3.isEmpty()) {
         var0.saveFromResponse(var1, var3);
      }
   }
}

private fun Buffer.skipCommasAndWhitespace(): Boolean {
   var var2: Boolean = false;

   while (!var0.exhausted()) {
      var var1: Byte = var0.getByte(0L);
      if (var1 != 9 && var1 != 32) {
         if (var1 != 44) {
            break;
         }

         var0.readByte();
         var2 = true;
      } else {
         var0.readByte();
      }
   }

   return var2;
}

private fun Buffer.startsWith(prefix: Byte): Boolean {
   var var2: Boolean;
   if (!var0.exhausted() && var0.getByte(0L) == var1) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

