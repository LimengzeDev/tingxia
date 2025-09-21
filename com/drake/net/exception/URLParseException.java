package com.drake.net.exception

open class URLParseException(message: String?, cause: Throwable?) : Exception(var1, var2) {
   public final var occurred: String = ""
      internal set

   open fun URLParseException() {
      this(null, null, 3, null);
   }


   public override fun getLocalizedMessage(): String? {
      var var1: StringBuilder = new StringBuilder();
      var1.append(super.getLocalizedMessage());
      var1.append(this.occurred);
      return var1.toString();
   }
}
