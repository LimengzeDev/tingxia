package com.drake.net.convert

import com.drake.net.exception.ConvertException
import com.drake.net.response.ResponseExtensionKt
import java.io.File
import java.lang.reflect.GenericArrayType
import java.lang.reflect.Type
import okhttp3.Response
import okhttp3.ResponseBody
import okio.ByteString

interface NetConverter {
   @JvmStatic
   NetConverter.DEFAULT DEFAULT = NetConverter.DEFAULT.$$INSTANCE;

   @Throws(java/lang/Throwable::class)
   public abstract fun <R> onConvert(succeed: Type, response: Response): R? {
   }

   companion object DEFAULT private constructor() : NetConverter {
      @JvmStatic
      NetConverter.DEFAULT $$INSTANCE = new NetConverter.DEFAULT();


      public override fun <R> onConvert(succeed: Type, response: Response): R? {
         var var6: Any;
         if (var1 === java.lang.String::class.java && var2.isSuccessful()) {
            var var12: ResponseBody = var2.body();
            var6 = null;
            if (var12 != null) {
               var6 = var12.string();
            }

            var6 = var6;
         } else if (var1 === ByteString::class.java && var2.isSuccessful()) {
            var var11: ResponseBody = var2.body();
            var6 = null;
            if (var11 != null) {
               var6 = var11.byteString();
            }

            var6 = var6;
         } else if (var1 is GenericArrayType
            && (var1 as GenericArrayType).getGenericComponentType() === java.lang.Byte::class.javaPrimitiveType
            && var2.isSuccessful()) {
            var var10: ResponseBody = var2.body();
            var6 = null;
            if (var10 != null) {
               var6 = var10.bytes();
            }

            var6 = var6;
         } else if (var1 === File::class.java && var2.isSuccessful()) {
            var6 = ResponseExtensionKt.file(var2);
         } else {
            if (var1 != Response::class.java) {
               throw new ConvertException(var2, "An exception occurred while converting the NetConverter.DEFAULT", null, null, 12, null);
            }

            var6 = var2;
         }

         return (R)var6;
      }
   }
}
