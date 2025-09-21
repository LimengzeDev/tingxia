package com.drake.net.request

import android.net.Uri
import com.drake.net.interfaces.ProgressListener
import com.drake.net.utils.FileUtilsKt
import com.drake.net.utils.UriKt
import java.io.File
import okhttp3.FormBody
import okhttp3.MediaType
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.FormBody.Builder
import okhttp3.MultipartBody.Part
import okhttp3.RequestBody.Companion
import okio.ByteString
import org.json.JSONArray
import org.json.JSONObject

open class BodyRequest : BaseRequest {
   public open var body: RequestBody?
      internal final set
   public open var formBody: Builder
      internal final set
   public open var mediaType: MediaType
      internal final set
   public open var method: Method
      internal final set
   public open var partBody: okhttp3.MultipartBody.Builder = new okhttp3.MultipartBody.Builder(null, 1, null)
      internal final set


   public fun addUploadListener(progressListener: ProgressListener) {
      RequestBuilderKt.uploadListeners(this.getOkHttpRequest()).add(var1);
   }

   public override fun buildRequest(): Request {
      var var3: RequestBody;
      if (this.getBody() != null) {
         var3 = this.getBody();
      } else {
         var var4: FormBody = this.getFormBody().build();

         label48: {
            try {
               this.getPartBody().build();
            } catch (IllegalStateException var9) {
               break label48;
            }

            var var1: Int = 0;

            var var2: Int;
            try {
               var2 = var4.size();
            } catch (IllegalStateException var8) {
               break label48;
            }

            for (; var1 < var2; var1++) {
               try {
                  this.getPartBody().addFormDataPart(var4.name(var1), var4.value(var1));
               } catch (IllegalStateException var7) {
                  break label48;
               }
            }

            try {
               return RequestBuilderKt.setConverter(
                     this.getOkHttpRequest()
                        .method(this.getMethod().name(), this.getPartBody().setType(this.getMediaType()).build() as RequestBody)
                        .url(this.getHttpUrl().build()),
                     this.getConverter()
                  )
                  .build();
            } catch (IllegalStateException var6) {
            }
         }

         var3 = var4 as RequestBody;
      }

      return RequestBuilderKt.setConverter(this.getOkHttpRequest().method(this.getMethod().name(), var3).url(this.getHttpUrl().build()), this.getConverter())
         .build();
   }

   public fun json(body: String?) {
      var var2: RequestBody;
      if (var1 != null) {
         var2 = RequestBody.Companion.create(var1, MediaConst.INSTANCE.getJSON());
      } else {
         var2 = null;
      }

      this.setBody(var2);
   }

   public fun json(body: Map<String, Any?>?) {
      var var2: Companion = RequestBody.Companion;
      if (var1 != null) {
         var var3: java.lang.String = new JSONObject(var1).toString();
         this.setBody(var2.create(var3, MediaConst.INSTANCE.getJSON()));
      }
   }

   public fun json(body: JSONArray?) {
      label12: {
         if (var1 != null) {
            var var2: java.lang.String = var1.toString();
            if (var2 != null) {
               var3 = RequestBody.Companion.create(var2, MediaConst.INSTANCE.getJSON());
               break label12;
            }
         }

         var3 = null;
      }

      this.setBody(var3);
   }

   public fun json(body: JSONObject?) {
      label12: {
         if (var1 != null) {
            var var2: java.lang.String = var1.toString();
            if (var2 != null) {
               var3 = RequestBody.Companion.create(var2, MediaConst.INSTANCE.getJSON());
               break label12;
            }
         }

         var3 = null;
      }

      this.setBody(var3);
   }

   public fun json(vararg body: Pair<String, Any?>) {
      var var2: Companion = RequestBody.Companion;
      var var3: java.lang.String = new JSONObject(MapsKt.toMap(var1)).toString();
      this.setBody(var2.create(var3, MediaConst.INSTANCE.getJSON()));
   }

   public fun param(name: String, value: Uri?) {
      if (var2 != null) {
         this.getPartBody().addFormDataPart(var1, UriKt.fileName(var2), UriKt.toRequestBody(var2));
      }
   }

   public fun param(name: String, value: File?) {
      if (var2 != null) {
         this.getPartBody().addFormDataPart(var1, var2.getName(), FileUtilsKt.toRequestBody$default(var2, null, 1, null));
      }
   }

   public override fun param(name: String, value: Boolean?) {
      if (var2 != null) {
         var2;
         this.getFormBody().add(var1, var2.toString());
      }
   }

   public override fun param(name: String, value: Number?) {
      if (var2 != null) {
         this.getFormBody().add(var1, var2.toString());
      }
   }

   public override fun param(name: String, value: String?) {
      var var3: Builder = this.getFormBody();
      if (var2 != null) {
         var3.add(var1, var2);
      }
   }

   public fun param(name: String, fileName: String?, value: File?) {
      var var4: okhttp3.MultipartBody.Builder = this.getPartBody();
      if (var3 != null) {
         var var5: RequestBody = FileUtilsKt.toRequestBody$default(var3, null, 1, null);
         if (var5 != null) {
            var4.addFormDataPart(var1, var2, var5);
         }
      }
   }

   public fun param(name: String, filename: String?, value: RequestBody?) {
      if (var3 != null) {
         this.getPartBody().addFormDataPart(var1, var2, var3);
      }
   }

   public override fun param(name: String, value: String?, encoded: Boolean) {
      if (var2 != null) {
         if (var3) {
            this.getFormBody().addEncoded(var1, var2);
         } else {
            this.getFormBody().add(var1, var2);
         }
      }
   }

   public fun param(name: String, value: List<File?>?) {
      if (var2 != null) {
         var var3: java.util.Iterator = var2.iterator();

         while (var3.hasNext()) {
            this.param(var1, var3.next() as File);
         }
      }
   }

   public fun param(name: String, value: RequestBody?) {
      if (var2 != null) {
         this.getPartBody().addFormDataPart(var1, null, var2);
      }
   }

   public fun param(name: String, value: ByteString?) {
      if (var2 != null) {
         this.getPartBody().addFormDataPart(var1, null, Companion.create$default(RequestBody.Companion, var2, null, 1, null));
      }
   }

   public fun param(name: String, value: ByteArray?) {
      if (var2 != null) {
         this.getPartBody().addFormDataPart(var1, null, Companion.create$default(RequestBody.Companion, var2, null, 0, 0, 7, null));
      }
   }

   public fun param(body: Part) {
      this.getPartBody().addPart(var1);
   }
}
