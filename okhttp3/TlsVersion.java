package okhttp3

enum class TlsVersion {
   @JvmStatic
   SSL_3_0,
   @JvmStatic
   TLS_1_0,
   @JvmStatic
   TLS_1_1,
   @JvmStatic
   TLS_1_2,
   @JvmStatic
   TLS_1_3;

   @JvmStatic
   private TlsVersion[] $VALUES;
   @JvmStatic
   public TlsVersion.Companion Companion = new TlsVersion.Companion(null);

   public final val javaName: String

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      var var1: TlsVersion = new TlsVersion("TLSv1.3");
      TLS_1_3 = var1;
      var var0: TlsVersion = new TlsVersion("TLSv1.2");
      TLS_1_2 = var0;
      var var4: TlsVersion = new TlsVersion("TLSv1.1");
      TLS_1_1 = var4;
      var var2: TlsVersion = new TlsVersion("TLSv1");
      TLS_1_0 = var2;
      var var3: TlsVersion = new TlsVersion("SSLv3");
      SSL_3_0 = var3;
      $VALUES = new TlsVersion[]{var1, var0, var4, var2, var3};
   }

   init {
      this.javaName = var3;
   }

   @JvmStatic
   fun forJavaName(var0: java.lang.String): TlsVersion {
      return Companion.forJavaName(var0);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "javaName", imports = []))
   public fun javaName(): String {
      return this.javaName;
   }

   companion object Companion private constructor() {
      public fun forJavaName(javaName: String): TlsVersion {
         var var2: Int = var1.hashCode();
         if (var2 != 79201641) {
            if (var2 != 79923350) {
               switch (var2) {
                  case -503070503:
                     if (var1.equals("TLSv1.1")) {
                        return TlsVersion.TLS_1_1;
                     }
                     break;
                  case -503070502:
                     if (var1.equals("TLSv1.2")) {
                        return TlsVersion.TLS_1_2;
                     }
                     break;
                  case -503070501:
                     if (var1.equals("TLSv1.3")) {
                        return TlsVersion.TLS_1_3;
                     }
                  default:
               }
            } else if (var1.equals("TLSv1")) {
               return TlsVersion.TLS_1_0;
            }
         } else if (var1.equals("SSLv3")) {
            return TlsVersion.SSL_3_0;
         }

         var var3: StringBuilder = new StringBuilder();
         var3.append("Unexpected TLS version: ");
         var3.append(var1);
         throw (new IllegalArgumentException(var3.toString())) as java.lang.Throwable;
      }
   }
}
