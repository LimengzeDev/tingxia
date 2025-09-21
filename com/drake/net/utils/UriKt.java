package com.drake.net.utils

import android.content.ContentResolver
import android.net.Uri
import android.webkit.MimeTypeMap
import androidx.documentfile.provider.DocumentFile
import com.drake.net.NetConfig
import java.io.Closeable
import java.io.InputStream
import okhttp3.MediaType
import okhttp3.RequestBody
import okio.BufferedSink
import okio.Okio

public fun Uri.fileName(): String? {
   var var1: DocumentFile = DocumentFile.fromSingleUri(NetConfig.INSTANCE.getApp(), var0);
   var var2: java.lang.String;
   if (var1 != null) {
      var2 = var1.getName();
   } else {
      var2 = null;
   }

   return var2;
}

public fun Uri.mediaType(): MediaType? {
   var var3: DocumentFile = DocumentFile.fromSingleUri(NetConfig.INSTANCE.getApp(), var0);
   var var4: java.lang.String;
   if (var3 != null) {
      var4 = var3.getName();
   } else {
      var4 = null;
   }

   var var2: java.lang.String = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(var4));
   var var6: MediaType = null;
   if (var2 != null) {
      var6 = MediaType.Companion.parse(var2);
   }

   return var6;
}

@Throws(java/io/FileNotFoundException::class)
public fun Uri.toRequestBody(): RequestBody {
   var var3: DocumentFile = DocumentFile.fromSingleUri(NetConfig.INSTANCE.getApp(), var0);
   var var4: ContentResolver = NetConfig.INSTANCE.getApp().getContentResolver();
   var var1: Long;
   if (var3 != null) {
      var1 = var3.length();
   } else {
      var1 = -1L;
   }

   return new RequestBody(mediaType(var0), var1, var4, var0) {
      final long $contentLength;
      final ContentResolver $contentResolver;
      final MediaType $contentType;
      final Uri $this_toRequestBody;

      {
         this.$contentType = var1;
         this.$contentLength = var2;
         this.$contentResolver = var4;
         this.$this_toRequestBody = var5;
      }

      public long contentLength() {
         return this.$contentLength;
      }

      public MediaType contentType() {
         return this.$contentType;
      }

      public void writeTo(BufferedSink var1) {
         label21: {
            var var2: InputStream = this.$contentResolver.openInputStream(this.$this_toRequestBody);
            if (var2 != null) {
               var var10: Closeable = var2;

               try {
                  var1.writeAll(Okio.source(var10 as InputStream));
               } catch (java.lang.Throwable var5) {
                  var var3: java.lang.Throwable = var5;

                  try {
                     throw var3;
                  } catch (java.lang.Throwable var4) {
                     CloseableKt.closeFinally(var2, var5);
                  }
               }

               CloseableKt.closeFinally(var2, null);
            }
         }
      }
   };
}

