package com.drake.net.convert

import com.drake.net.NetConfig
import com.drake.net.R
import com.drake.net.exception.ConvertException
import com.drake.net.exception.RequestParamsException
import com.drake.net.exception.ResponseException
import com.drake.net.exception.ServerResponseException
import java.lang.reflect.Type
import okhttp3.Response
import okhttp3.ResponseBody
import org.json.JSONException
import org.json.JSONObject

abstract class JSONConvert : NetConverter {
   public final val code: String
   public final val message: String
   public final val success: String

   open fun JSONConvert() {
      this(null, null, null, 7, null);
   }

   open fun JSONConvert(var1: java.lang.String, var2: java.lang.String, var3: java.lang.String) {
      this.success = var1;
      this.code = var2;
      this.message = var3;
   }

   public override fun <R> onConvert(succeed: Type, response: Response): R? {
      try {
         return (R)NetConverter.DEFAULT.onConvert(var1, var2);
      } catch (ConvertException var11) {
         var var5: Int = var2.code();
         var var3: Boolean;
         if (200 <= var5 && var5 < 300) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            var var6: ResponseBody = var2.body();
            if (var6 != null) {
               var var15: java.lang.String = var6.string();
               if (var15 != null) {
                  try {
                     var var8: JSONObject = new JSONObject(var15);
                     var var7: java.lang.String = var8.getString(this.code);
                     if (!(var7 == this.success)) {
                        throw new ResponseException(
                           var2, var8.optString(this.message, NetConfig.INSTANCE.getApp().getString(R.string.no_error_message)), null, var7, 4, null
                        );
                     }

                     var13 = this.parseBody(var15, var1);
                  } catch (JSONException var10) {
                     return (R)this.parseBody(var15, var1);
                  }

                  return (R)var13;
               }
            }

            return null;
         } else {
            if (400 <= var5 && var5 < 500) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               if (var5 >= 500) {
                  throw new ServerResponseException(var2, java.lang.String.valueOf(var5), null, null, 12, null);
               } else {
                  throw new ConvertException(var2, "Http status code not within range", null, null, 12, null);
               }
            } else {
               throw new RequestParamsException(var2, java.lang.String.valueOf(var5), null, null, 12, null);
            }
         }
      }
   }

   public abstract fun <R> String.parseBody(succeed: Type): R? {
   }
}
