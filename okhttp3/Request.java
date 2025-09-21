package okhttp3

import java.net.URL
import java.util.LinkedHashMap
import okhttp3.internal.Util
import okhttp3.internal.http.HttpMethod

class Request internal constructor(url: HttpUrl, method: String, headers: Headers, body: RequestBody?, tags: Map<Class<*>, Any>) {
   public final val body: RequestBody?
   public final val cacheControl: CacheControl
      public final get() {
         var var1: CacheControl = this.lazyCacheControl;
         if (this.lazyCacheControl == null) {
            var1 = CacheControl.Companion.parse(this.headers);
            this.lazyCacheControl = var1;
         }

         return var1;
      }

   public final val headers: Headers
   public final val isHttps: Boolean
      public final get() {
         return this.url.isHttps();
      }

   private final var lazyCacheControl: CacheControl?
   public final val method: String
   internal final val tags: Map<Class<*>, Any>
   public final val url: HttpUrl

   init {
      this.url = var1;
      this.method = var2;
      this.headers = var3;
      this.body = var4;
      this.tags = var5;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = []))
   public fun body(): RequestBody? {
      return this.body;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheControl", imports = []))
   public fun cacheControl(): CacheControl {
      return this.cacheControl();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = []))
   public fun headers(): Headers {
      return this.headers;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "method", imports = []))
   public fun method(): String {
      return this.method;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "url", imports = []))
   public fun url(): HttpUrl {
      return this.url;
   }

   public fun header(name: String): String? {
      return this.headers.get(var1);
   }

   public fun headers(name: String): List<String> {
      return this.headers.values(var1);
   }

   public fun newBuilder(): okhttp3.Request.Builder {
      return new Request.Builder(this);
   }

   public fun tag(): Any? {
      return this.tag(Object.class);
   }

   public fun <T> tag(type: Class<out T>): T? {
      return (T)var1.cast(this.tags.get(var1));
   }

   public override fun toString(): String {
      var var2: StringBuilder = new StringBuilder();
      var2.append("Request{method=");
      var2.append(this.method);
      var2.append(", url=");
      var2.append(this.url);
      if (this.headers.size() != 0) {
         var2.append(", headers=[");
         var var3: java.lang.Iterable = this.headers;
         var var1: Int = 0;

         for (Object var4 : var3) {
            if (var1 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            var var8: java.lang.String = (var4 as Pair).component1() as java.lang.String;
            var var9: java.lang.String = (var4 as Pair).component2() as java.lang.String;
            if (var1 > 0) {
               var2.append(", ");
            }

            var2.append(var8);
            var2.append(':');
            var2.append(var9);
            var1++;
         }

         var2.append(']');
      }

      if (this.tags.isEmpty() xor true) {
         var2.append(", tags=");
         var2.append(this.tags);
      }

      var2.append('}');
      var var6: java.lang.String = var2.toString();
      return var6;
   }

   open class Builder {
      internal final var body: RequestBody?
      internal final var headers: Headers.Builder
      internal final var method: String
      internal final var tags: MutableMap<Class<*>, Any> = (new LinkedHashMap()) as java.util.Map
      internal final var url: HttpUrl?

      public constructor()  {
         this.method = "GET";
         this.headers = new Headers.Builder();
      }

      internal constructor(request: Request)  {
         this.url = var1.url();
         this.method = var1.method();
         this.body = var1.body();
         var var2: java.util.Map;
         if (var1.getTags$okhttp().isEmpty()) {
            var2 = new LinkedHashMap();
         } else {
            var2 = MapsKt.toMutableMap(var1.getTags$okhttp());
         }

         this.tags = var2;
         this.headers = var1.headers().newBuilder();
      }

      public open fun addHeader(name: String, value: String): okhttp3.Request.Builder {
         var var3: Request.Builder = this;
         this.headers.add(var1, var2);
         return var3;
      }

      public open fun build(): Request {
         if (this.url != null) {
            return new Request(this.url, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
         } else {
            throw (new IllegalStateException("url == null".toString())) as java.lang.Throwable;
         }
      }

      public open fun cacheControl(cacheControl: CacheControl): okhttp3.Request.Builder {
         var var3: java.lang.String = var1.toString();
         var var2: Boolean;
         if (var3.length() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         var var4: Request.Builder;
         if (var2) {
            var4 = this.removeHeader("Cache-Control");
         } else {
            var4 = this.header("Cache-Control", var3);
         }

         return var4;
      }

      fun delete(): Request.Builder {
         return delete$default(this, null, 1, null);
      }

      public open fun delete(body: RequestBody?): okhttp3.Request.Builder {
         return this.method("DELETE", var1);
      }

      public open fun get(): okhttp3.Request.Builder {
         return this.method("GET", null);
      }

      public open fun head(): okhttp3.Request.Builder {
         return this.method("HEAD", null);
      }

      public open fun header(name: String, value: String): okhttp3.Request.Builder {
         var var3: Request.Builder = this;
         this.headers.set(var1, var2);
         return var3;
      }

      public open fun headers(headers: Headers): okhttp3.Request.Builder {
         var var2: Request.Builder = this;
         this.headers = var1.newBuilder();
         return var2;
      }

      public open fun method(method: String, body: RequestBody?): okhttp3.Request.Builder {
         var var4: Request.Builder = this;
         var var3: Boolean;
         if (var1.length() > 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            if (var2 == null) {
               if (!(true xor HttpMethod.requiresRequestBody(var1))) {
                  var var5: StringBuilder = new StringBuilder();
                  var5.append("method ");
                  var5.append(var1);
                  var5.append(" must have a request body.");
                  throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
               }
            } else if (!HttpMethod.permitsRequestBody(var1)) {
               var var6: StringBuilder = new StringBuilder();
               var6.append("method ");
               var6.append(var1);
               var6.append(" must not have a request body.");
               throw (new IllegalArgumentException(var6.toString().toString())) as java.lang.Throwable;
            }

            var4.method = var1;
            var4.body = var2;
            return var4;
         } else {
            throw (new IllegalArgumentException("method.isEmpty() == true".toString())) as java.lang.Throwable;
         }
      }

      public open fun patch(body: RequestBody): okhttp3.Request.Builder {
         return this.method("PATCH", var1);
      }

      public open fun post(body: RequestBody): okhttp3.Request.Builder {
         return this.method("POST", var1);
      }

      public open fun put(body: RequestBody): okhttp3.Request.Builder {
         return this.method("PUT", var1);
      }

      public open fun removeHeader(name: String): okhttp3.Request.Builder {
         var var2: Request.Builder = this;
         this.headers.removeAll(var1);
         return var2;
      }

      public open fun <T> tag(type: Class<in T>, tag: T?): okhttp3.Request.Builder {
         var var3: Request.Builder = this;
         if (var2 == null) {
            var3.tags.remove(var1);
         } else {
            if (var3.tags.isEmpty()) {
               var3.tags = new LinkedHashMap<>();
            }

            var var4: java.util.Map = var3.tags;
            var2 = var1.cast(var2);
            var4.put(var1, var2);
         }

         return var3;
      }

      public open fun tag(tag: Any?): okhttp3.Request.Builder {
         return this.tag(Object.class, var1);
      }

      public open fun url(url: String): okhttp3.Request.Builder {
         var var5: java.lang.String;
         if (StringsKt.startsWith(var1, "ws:", true)) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("http:");
            var1 = var1.substring(3);
            var2.append(var1);
            var5 = var2.toString();
         } else {
            var5 = var1;
            if (StringsKt.startsWith(var1, "wss:", true)) {
               var var6: StringBuilder = new StringBuilder();
               var6.append("https:");
               var1 = var1.substring(4);
               var6.append(var1);
               var5 = var6.toString();
            }
         }

         return this.url(HttpUrl.Companion.get(var5));
      }

      public open fun url(url: URL): okhttp3.Request.Builder {
         var var2: HttpUrl.Companion = HttpUrl.Companion;
         var var3: java.lang.String = var1.toString();
         return this.url(var2.get(var3));
      }

      public open fun url(url: HttpUrl): okhttp3.Request.Builder {
         var var2: Request.Builder = this;
         this.url = var1;
         return var2;
      }
   }
}
