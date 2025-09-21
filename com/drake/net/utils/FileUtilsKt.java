package com.drake.net.utils

import android.webkit.MimeTypeMap
import com.drake.net.Net
import java.io.Closeable
import java.io.File
import java.io.FileInputStream
import java.io.IOException
import java.security.DigestInputStream
import java.security.MessageDigest
import okhttp3.MediaType
import okhttp3.RequestBody
import okio.BufferedSink
import okio.ByteString
import okio.Okio
import okio.Source
import okio.ByteString.Companion

public fun File.md5(base64: Boolean): String? {
   label72: {
      var var10000: IOException;
      label73: {
         var var2: DigestInputStream;
         var var48: ByteArray;
         try {
            var2 = new DigestInputStream(new FileInputStream(var0), MessageDigest.getInstance("MD5"));
            var48 = new byte[262144];
            var41 = var2;
         } catch (IOException var13) {
            var10000 = var13;
            break label73;
         }

         label64: {
            try {
               var var4: DigestInputStream = var41 as DigestInputStream;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label64;
            }

            label61:
            try {
               while (var2.read(var48) > 0) {
               }
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label61;
            }
         }

         var var45: java.lang.Throwable = var10000;

         try {
            throw var45;
         } catch (java.lang.Throwable var6) {
            try {
               CloseableKt.closeFinally(var41, var45);
            } catch (IOException var5) {
               var10000 = var5;
               break label73;
            }
         }

         try {
            CloseableKt.closeFinally(var41, null);
            var42 = var2.getMessageDigest().digest();
         } catch (IOException var10) {
            var10000 = var10;
            break label73;
         }

         var var43: java.lang.String;
         if (var1) {
            try {
               var var46: Companion = ByteString.Companion;
               var43 = Companion.of$default(var46, var42, 0, 0, 3, null).base64();
            } catch (IOException var9) {
               var10000 = var9;
               break label73;
            }
         } else {
            try {
               var var47: Companion = ByteString.Companion;
               var43 = Companion.of$default(var47, var42, 0, 0, 3, null).hex();
            } catch (IOException var8) {
               var10000 = var8;
               break label73;
            }
         }

         try {
            return var43;
         } catch (IOException var7) {
            var10000 = var7;
         }
      }

      Net.debug(var10000);
      return null;
   }
}

@JvmSynthetic
fun `md5$default`(var0: File, var1: Boolean, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 1) != 0) {
      var1 = false;
   }

   return md5(var0, var1);
}

public fun File.mediaType(): MediaType? {
   var var2: java.lang.String = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(var0.getAbsolutePath()));
   var var3: MediaType;
   if (var2 != null) {
      var3 = MediaType.Companion.parse(var2);
   } else {
      var3 = null;
   }

   return var3;
}

public fun File.toRequestBody(contentType: MediaType?): RequestBody {
   var var2: MediaType = var1;
   if (var1 == null) {
      var2 = mediaType(var0);
   }

   return new RequestBody(var2, var0) {
      final MediaType $fileMediaType;
      final File $this_toRequestBody;

      {
         this.$fileMediaType = var1;
         this.$this_toRequestBody = var2;
      }

      public long contentLength() {
         return this.$this_toRequestBody.length();
      }

      public MediaType contentType() {
         return this.$fileMediaType;
      }

      public void writeTo(BufferedSink var1) {
         label18: {
            var var2: Closeable = Okio.source(this.$this_toRequestBody) as Closeable;

            try {
               var1.writeAll(var2 as Source);
            } catch (java.lang.Throwable var5) {
               var var10: java.lang.Throwable = var5;

               try {
                  throw var10;
               } catch (java.lang.Throwable var4) {
                  CloseableKt.closeFinally(var2, var5);
               }
            }

            CloseableKt.closeFinally(var2, null);
         }
      }
   };
}

@JvmSynthetic
fun `toRequestBody$default`(var0: File, var1: MediaType, var2: Int, var3: Any): RequestBody {
   if ((var2 and 1) != 0) {
      var1 = null;
   }

   return toRequestBody(var0, var1);
}

