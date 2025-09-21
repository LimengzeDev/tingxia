package okhttp3.internal.http2

import java.io.IOException

class StreamResetException(errorCode: ErrorCode) : IOException {
   public final val errorCode: ErrorCode

   init {
      var var2: StringBuilder = new StringBuilder();
      var2.append("stream was reset: ");
      var2.append(var1);
      super(var2.toString());
      this.errorCode = var1;
   }
}
