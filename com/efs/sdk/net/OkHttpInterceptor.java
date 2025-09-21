package com.efs.sdk.net;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.net.a.a.e;
import com.efs.sdk.net.a.a.f;
import com.efs.sdk.net.a.a.g;
import com.efs.sdk.net.a.a.h;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.zip.InflaterOutputStream;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Interceptor.Chain;
import okhttp3.Response.Builder;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

public class OkHttpInterceptor implements Interceptor {
   private final f a = g.c();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Response intercept(Chain var1) {
      Request var8 = var1.request();
      Object var7 = null;
      boolean var2 = false;

      String var398;
      h var400;
      label1915: {
         Throwable var5;
         label1919: {
            label1913: {
               Throwable var10000;
               label1912: {
                  try {
                     Log.d("NetTrace-Interceptor", "begin intercept");
                  } catch (Throwable var391) {
                     var10000 = var391;
                     boolean var10001 = false;
                     break label1912;
                  }

                  label1909:
                  try {
                     if (NetManager.getNetConfigManager() != null) {
                        var2 = NetManager.getNetConfigManager().enableTracer();
                     }
                     break label1913;
                  } catch (Throwable var390) {
                     var10000 = var390;
                     boolean var419 = false;
                     break label1909;
                  }
               }

               var5 = var10000;
               var3 = null;
               var4 = null;
               var2 = false;
               break label1919;
            }

            Throwable var417;
            label1920: {
               label1921: {
                  if (!var2) {
                     try {
                        if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                           break label1921;
                        }
                     } catch (Throwable var389) {
                        var417 = var389;
                        boolean var420 = false;
                        break label1920;
                     }
                  }

                  if (var8 != null) {
                     try {
                        StringBuilder var397 = new StringBuilder("intercept request is ");
                        var397.append(var8.toString());
                        Log.d("NetTrace-Interceptor", var397.toString());
                     } catch (Throwable var388) {
                        var417 = var388;
                        boolean var421 = false;
                        break label1920;
                     }
                  } else {
                     try {
                        Log.d("NetTrace-Interceptor", "intercept request is null~");
                     } catch (Throwable var387) {
                        var417 = var387;
                        boolean var422 = false;
                        break label1920;
                     }
                  }

                  try {
                     var398 = this.a.b();
                  } catch (Throwable var386) {
                     var417 = var386;
                     boolean var423 = false;
                     break label1920;
                  }

                  boolean var258 = false /* VF: Semaphore variable */;

                  try {
                     var258 = true;
                     Log.d("NetTrace-Interceptor", "intercept request id is ".concat(String.valueOf(var398)));
                     com.efs.sdk.net.a.a.a().a(var398).c = var8.url().toString();
                     var400 = new h(this.a, var398);
                     var258 = false;
                  } finally {
                     if (var258) {
                        var4 = var398;
                        var3 = null;
                        break label1919;
                     }
                  }

                  boolean var238 = false /* VF: Semaphore variable */;

                  try {
                     var238 = true;
                     OkHttpInterceptor.b var405 = new OkHttpInterceptor.b(var398, var8, var400);
                     this.a.a(var405);
                     var238 = false;
                     break label1915;
                  } finally {
                     if (var238) {
                        var3 = var400;
                        var4 = var398;
                        break label1919;
                     }
                  }
               }

               try {
                  Log.d("NetTrace-Interceptor", "net enable is false~");
               } catch (Throwable var383) {
                  var417 = var383;
                  boolean var424 = false;
                  break label1920;
               }

               var400 = null;
               var398 = null;
               break label1915;
            }

            var5 = var417;
            var4 = null;
            var3 = null;
         }

         var5.printStackTrace();
         var398 = var4;
         var400 = var3;
      }

      Response var411;
      Throwable var418;
      label1922: {
         var411 = var1.proceed(var8);
         if (!var2) {
            Response var407 = var411;

            try {
               if (!IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                  return var407;
               }
            } catch (Throwable var382) {
               var418 = var382;
               boolean var425 = false;
               break label1922;
            }
         }

         if (var400 != null) {
            try {
               if (var400.a()) {
                  var400.b();
                  f var408 = var400.a;
                  var400.b.size();
                  var408.a();
               }
            } catch (Throwable var381) {
               var418 = var381;
               boolean var426 = false;
               break label1922;
            }
         }

         Connection var409;
         try {
            var409 = var1.connection();
         } catch (Throwable var380) {
            var418 = var380;
            boolean var427 = false;
            break label1922;
         }

         label1863:
         if (var409 != null) {
            try {
               f var392 = this.a;
               OkHttpInterceptor.c var401 = new OkHttpInterceptor.c(var398, var8, var411, var409);
               var392.a(var401);
               var412 = var411.body();
            } catch (Throwable var379) {
               var418 = var379;
               boolean var428 = false;
               break label1863;
            }

            InputStream var393;
            MediaType var402;
            if (var412 != null) {
               try {
                  var402 = var412.contentType();
                  var393 = var412.byteStream();
               } catch (Throwable var378) {
                  var418 = var378;
                  boolean var429 = false;
                  break label1863;
               }
            } else {
               var402 = null;
               var393 = null;
            }

            f var9;
            try {
               var9 = this.a;
            } catch (Throwable var377) {
               var418 = var377;
               boolean var430 = false;
               break label1863;
            }

            String var410 = (String)var7;
            if (var402 != null) {
               try {
                  var410 = var402.toString();
               } catch (Throwable var376) {
                  var418 = var376;
                  boolean var431 = false;
                  break label1863;
               }
            }

            try {
               String var403 = var411.header("Content-Encoding");
               new com.efs.sdk.net.a.a.c(this.a, var398);
               var394 = var9.a(var398, var410, var403, var393);
            } catch (Throwable var375) {
               var418 = var375;
               boolean var432 = false;
               break label1863;
            }

            if (var394 == null) {
               return var411;
            }

            label1844:
            try {
               Builder var399 = var411.newBuilder();
               OkHttpInterceptor.a var404 = new OkHttpInterceptor.a(var412, var394);
               Response var435 = var399.body(var404).build();
               return var435;
            } catch (Throwable var374) {
               var418 = var374;
               boolean var433 = false;
               break label1844;
            }
         } else {
            label1839:
            try {
               IllegalStateException var396 = new IllegalStateException(
                  "No connection associated with this request; did you use addInterceptor instead of addNetworkInterceptor?"
               );
               throw var396;
            } catch (Throwable var373) {
               var418 = var373;
               boolean var434 = false;
               break label1839;
            }
         }
      }

      Throwable var395 = var418;
      var395.printStackTrace();
      return var411;
   }

   static final class a extends ResponseBody {
      private final ResponseBody a;
      private final BufferedSource b;

      public a(ResponseBody var1, InputStream var2) {
         this.a = var1;
         this.b = Okio.buffer(Okio.source(var2));
      }

      public final long contentLength() {
         return this.a.contentLength();
      }

      public final MediaType contentType() {
         return this.a.contentType();
      }

      public final BufferedSource source() {
         return this.b;
      }
   }

   static final class b implements f.a {
      private final String a;
      private final Request b;
      private h c;

      public b(String var1, Request var2, h var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      @Override
      public final String a() {
         return this.a;
      }

      @Override
      public final String b() {
         return this.b.url().toString();
      }

      @Override
      public final String c() {
         return this.b.method();
      }

      @Override
      public final byte[] d() {
         RequestBody var3 = this.b.body();
         if (var3 == null) {
            return null;
         } else {
            h var4 = this.c;
            String var1 = this.b.header("Content-Encoding");
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            if ("gzip".equals(var1)) {
               var1 = e.a(var2);
            } else if ("deflate".equals(var1)) {
               var1 = new InflaterOutputStream(var2);
            } else {
               var1 = var2;
            }

            var4.c = new com.efs.sdk.net.a.a.a(var1);
            var4.b = var2;
            BufferedSink var8 = Okio.buffer(Okio.sink(var4.c));

            try {
               var3.writeTo(var8);
            } finally {
               var8.close();
            }

            h var9 = this.c;
            var9.b();
            return var9.b.toByteArray();
         }
      }
   }

   static final class c implements f.c {
      private final String a;
      private final Request b;
      private final Response c;
      private final Connection d;

      public c(String var1, Request var2, Response var3, Connection var4) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
      }

      @Override
      public final String a() {
         return this.a;
      }

      @Override
      public final int b() {
         return this.c.code();
      }
   }
}
