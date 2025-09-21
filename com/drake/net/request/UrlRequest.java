package com.drake.net.request

open class UrlRequest : BaseRequest {
   public override fun param(name: String, value: Boolean?) {
      if (var2 != null) {
         var2;
         this.getHttpUrl().setQueryParameter(var1, var2.toString());
      }
   }

   public override fun param(name: String, value: Number?) {
      if (var2 != null) {
         this.getHttpUrl().setQueryParameter(var1, var2.toString());
      }
   }

   public override fun param(name: String, value: String?) {
      if (var2 != null) {
         this.getHttpUrl().setQueryParameter(var1, var2);
      }
   }

   public override fun param(name: String, value: String?, encoded: Boolean) {
      if (var2 != null) {
         if (var3) {
            this.getHttpUrl().setEncodedQueryParameter(var1, var2);
         } else {
            this.getHttpUrl().setQueryParameter(var1, var2);
         }
      }
   }
}
