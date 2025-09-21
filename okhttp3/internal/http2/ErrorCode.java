package okhttp3.internal.http2

enum class ErrorCode {
   @JvmStatic
   CANCEL,
   @JvmStatic
   COMPRESSION_ERROR,
   @JvmStatic
   CONNECT_ERROR,
   @JvmStatic
   ENHANCE_YOUR_CALM,
   @JvmStatic
   FLOW_CONTROL_ERROR,
   @JvmStatic
   FRAME_SIZE_ERROR,
   @JvmStatic
   HTTP_1_1_REQUIRED,
   @JvmStatic
   INADEQUATE_SECURITY,
   @JvmStatic
   INTERNAL_ERROR,
   @JvmStatic
   NO_ERROR,
   @JvmStatic
   PROTOCOL_ERROR,
   @JvmStatic
   REFUSED_STREAM,
   @JvmStatic
   SETTINGS_TIMEOUT,
   @JvmStatic
   STREAM_CLOSED;

   @JvmStatic
   private ErrorCode[] $VALUES;
   @JvmStatic
   public ErrorCode.Companion Companion = new ErrorCode.Companion(null);

   public final val httpCode: Int

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      var var2: ErrorCode = new ErrorCode(0);
      NO_ERROR = var2;
      var var7: ErrorCode = new ErrorCode(1);
      PROTOCOL_ERROR = var7;
      var var10: ErrorCode = new ErrorCode(2);
      INTERNAL_ERROR = var10;
      var var6: ErrorCode = new ErrorCode(3);
      FLOW_CONTROL_ERROR = var6;
      var var3: ErrorCode = new ErrorCode(4);
      SETTINGS_TIMEOUT = var3;
      var var0: ErrorCode = new ErrorCode(5);
      STREAM_CLOSED = var0;
      var var1: ErrorCode = new ErrorCode(6);
      FRAME_SIZE_ERROR = var1;
      var var9: ErrorCode = new ErrorCode(7);
      REFUSED_STREAM = var9;
      var var5: ErrorCode = new ErrorCode(8);
      CANCEL = var5;
      var var11: ErrorCode = new ErrorCode(9);
      COMPRESSION_ERROR = var11;
      var var13: ErrorCode = new ErrorCode(10);
      CONNECT_ERROR = var13;
      var var4: ErrorCode = new ErrorCode(11);
      ENHANCE_YOUR_CALM = var4;
      var var8: ErrorCode = new ErrorCode(12);
      INADEQUATE_SECURITY = var8;
      var var12: ErrorCode = new ErrorCode(13);
      HTTP_1_1_REQUIRED = var12;
      $VALUES = new ErrorCode[]{var2, var7, var10, var6, var3, var0, var1, var9, var5, var11, var13, var4, var8, var12};
   }

   init {
      this.httpCode = var3;
   }

   companion object Companion private constructor() {
      public fun fromHttp2(code: Int): ErrorCode? {
         var var6: Array<ErrorCode> = ErrorCode.values();
         var var4: Int = var6.length;
         var var2: Int = 0;

         var var5: ErrorCode;
         while (true) {
            if (var2 >= var4) {
               var5 = null;
               break;
            }

            var5 = var6[var2];
            var var3: Boolean;
            if (var6[var2].getHttpCode() == var1) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               break;
            }

            var2++;
         }

         return var5;
      }
   }
}
