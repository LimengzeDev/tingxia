package okhttp3

import java.util.concurrent.TimeUnit
import kotlin.jvm.functions.Function1

fun interface Interceptor {
   @JvmStatic
   Interceptor.Companion Companion = Interceptor.Companion.$$INSTANCE;

   @Throws(java/io/IOException::class)
   public abstract fun intercept(chain: okhttp3.Interceptor.Chain): Response {
   }

   interface Chain {
      public abstract fun call(): Call {
      }

      public abstract fun connectTimeoutMillis(): Int {
      }

      public abstract fun connection(): Connection? {
      }

      @Throws(java/io/IOException::class)
      public abstract fun proceed(request: Request): Response {
      }

      public abstract fun readTimeoutMillis(): Int {
      }

      public abstract fun request(): Request {
      }

      public abstract fun withConnectTimeout(timeout: Int, unit: TimeUnit): okhttp3.Interceptor.Chain {
      }

      public abstract fun withReadTimeout(timeout: Int, unit: TimeUnit): okhttp3.Interceptor.Chain {
      }

      public abstract fun withWriteTimeout(timeout: Int, unit: TimeUnit): okhttp3.Interceptor.Chain {
      }

      public abstract fun writeTimeoutMillis(): Int {
      }
   }

   companion object Companion private constructor() {
      @JvmStatic
      Interceptor.Companion $$INSTANCE = new Interceptor.Companion();


      public inline operator fun invoke(crossinline block: (okhttp3.Interceptor.Chain) -> Response): Interceptor {
         return new Interceptor(var1) {
            final Function1 $block;

            {
               this.$block = var1;
            }

            @Override
            public final Response intercept(Interceptor.Chain var1) {
               return this.$block.invoke(var1) as Response;
            }
         };
      }
   }
}
