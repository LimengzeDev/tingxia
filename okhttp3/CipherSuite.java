package okhttp3

import java.util.Comparator
import java.util.LinkedHashMap
import java.util.Objects
import kotlin.jvm.internal.Intrinsics

class CipherSuite private constructor(javaName: String) {
   @JvmStatic
   public CipherSuite.Companion Companion;
   @JvmStatic
   private java.util.Map<java.lang.String, CipherSuite> INSTANCES = new LinkedHashMap<>();
   @JvmStatic
   private Comparator<java.lang.String> ORDER_BY_NAME = new Comparator<java.lang.String>() {
      public int compare(java.lang.String var1, java.lang.String var2) {
         var var5: Int = Math.min(var1.length(), var2.length());
         var var4: Int = 4;

         while (true) {
            var var3: Byte = -1;
            if (var4 >= var5) {
               var4 = var1.length();
               var5 = var2.length();
               if (var4 != var5) {
                  if (var4 >= var5) {
                     var3 = 1;
                  }

                  return var3;
               }

               return 0;
            }

            var var6: Char = var1.charAt(var4);
            var var7: Char = var2.charAt(var4);
            if (var6 != var7) {
               if (Intrinsics.compare(var6, var7) >= 0) {
                  var3 = 1;
               }

               return var3;
            }

            var4++;
         }
      }
   };
   @JvmStatic
   public CipherSuite TLS_AES_128_CCM_8_SHA256;
   @JvmStatic
   public CipherSuite TLS_AES_128_CCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_CHACHA20_POLY1305_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_DSS_WITH_DES_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
   @JvmStatic
   public CipherSuite TLS_DHE_RSA_WITH_DES_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DH_anon_EXPORT_WITH_RC4_40_MD5;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_DES_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_DH_anon_WITH_RC4_128_MD5;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_NULL_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_ECDSA_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_NULL_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDHE_RSA_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_NULL_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_ECDSA_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_NULL_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_RSA_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_anon_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_anon_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_anon_WITH_NULL_SHA;
   @JvmStatic
   public CipherSuite TLS_ECDH_anon_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_EMPTY_RENEGOTIATION_INFO_SCSV;
   @JvmStatic
   public CipherSuite TLS_FALLBACK_SCSV;
   @JvmStatic
   public CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5;
   @JvmStatic
   public CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA;
   @JvmStatic
   public CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_MD5;
   @JvmStatic
   public CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_SHA;
   @JvmStatic
   public CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_MD5;
   @JvmStatic
   public CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_KRB5_WITH_DES_CBC_MD5;
   @JvmStatic
   public CipherSuite TLS_KRB5_WITH_DES_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_KRB5_WITH_RC4_128_MD5;
   @JvmStatic
   public CipherSuite TLS_KRB5_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_PSK_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_PSK_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_PSK_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_PSK_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_EXPORT_WITH_DES40_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_EXPORT_WITH_RC4_40_MD5;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_3DES_EDE_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_AES_128_GCM_SHA256;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA256;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_AES_256_GCM_SHA384;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_CAMELLIA_128_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_CAMELLIA_256_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_DES_CBC_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_NULL_MD5;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_NULL_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_NULL_SHA256;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_RC4_128_MD5;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_RC4_128_SHA;
   @JvmStatic
   public CipherSuite TLS_RSA_WITH_SEED_CBC_SHA;

   public final val javaName: String

   @JvmStatic
   fun {
      var var0: CipherSuite.Companion = new CipherSuite.Companion(null);
      Companion = var0;
      TLS_RSA_WITH_NULL_MD5 = CipherSuite.Companion.access$init(var0, "SSL_RSA_WITH_NULL_MD5", 1);
      TLS_RSA_WITH_NULL_SHA = CipherSuite.Companion.access$init(var0, "SSL_RSA_WITH_NULL_SHA", 2);
      TLS_RSA_EXPORT_WITH_RC4_40_MD5 = CipherSuite.Companion.access$init(var0, "SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
      TLS_RSA_WITH_RC4_128_MD5 = CipherSuite.Companion.access$init(var0, "SSL_RSA_WITH_RC4_128_MD5", 4);
      TLS_RSA_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "SSL_RSA_WITH_RC4_128_SHA", 5);
      TLS_RSA_EXPORT_WITH_DES40_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
      TLS_RSA_WITH_DES_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_RSA_WITH_DES_CBC_SHA", 9);
      TLS_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
      TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
      TLS_DHE_DSS_WITH_DES_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
      TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
      TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
      TLS_DHE_RSA_WITH_DES_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
      TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
      TLS_DH_anon_EXPORT_WITH_RC4_40_MD5 = CipherSuite.Companion.access$init(var0, "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
      TLS_DH_anon_WITH_RC4_128_MD5 = CipherSuite.Companion.access$init(var0, "SSL_DH_anon_WITH_RC4_128_MD5", 24);
      TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
      TLS_DH_anon_WITH_DES_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DH_anon_WITH_DES_CBC_SHA", 26);
      TLS_DH_anon_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
      TLS_KRB5_WITH_DES_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_KRB5_WITH_DES_CBC_SHA", 30);
      TLS_KRB5_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
      TLS_KRB5_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_KRB5_WITH_RC4_128_SHA", 32);
      TLS_KRB5_WITH_DES_CBC_MD5 = CipherSuite.Companion.access$init(var0, "TLS_KRB5_WITH_DES_CBC_MD5", 34);
      TLS_KRB5_WITH_3DES_EDE_CBC_MD5 = CipherSuite.Companion.access$init(var0, "TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
      TLS_KRB5_WITH_RC4_128_MD5 = CipherSuite.Companion.access$init(var0, "TLS_KRB5_WITH_RC4_128_MD5", 36);
      TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA = CipherSuite.Companion.access$init(var0, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
      TLS_KRB5_EXPORT_WITH_RC4_40_SHA = CipherSuite.Companion.access$init(var0, "TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
      TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5 = CipherSuite.Companion.access$init(var0, "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
      TLS_KRB5_EXPORT_WITH_RC4_40_MD5 = CipherSuite.Companion.access$init(var0, "TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
      TLS_RSA_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_AES_128_CBC_SHA", 47);
      TLS_DHE_DSS_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
      TLS_DHE_RSA_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
      TLS_DH_anon_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
      TLS_RSA_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_AES_256_CBC_SHA", 53);
      TLS_DHE_DSS_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
      TLS_DHE_RSA_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
      TLS_DH_anon_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
      TLS_RSA_WITH_NULL_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_NULL_SHA256", 59);
      TLS_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
      TLS_RSA_WITH_AES_256_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
      TLS_DHE_DSS_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
      TLS_RSA_WITH_CAMELLIA_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
      TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
      TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
      TLS_DHE_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
      TLS_DHE_DSS_WITH_AES_256_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
      TLS_DHE_RSA_WITH_AES_256_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
      TLS_DH_anon_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
      TLS_DH_anon_WITH_AES_256_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
      TLS_RSA_WITH_CAMELLIA_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
      TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
      TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
      TLS_PSK_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_PSK_WITH_RC4_128_SHA", 138);
      TLS_PSK_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
      TLS_PSK_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_PSK_WITH_AES_128_CBC_SHA", 140);
      TLS_PSK_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_PSK_WITH_AES_256_CBC_SHA", 141);
      TLS_RSA_WITH_SEED_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_SEED_CBC_SHA", 150);
      TLS_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
      TLS_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
      TLS_DHE_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
      TLS_DHE_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
      TLS_DHE_DSS_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
      TLS_DHE_DSS_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
      TLS_DH_anon_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
      TLS_DH_anon_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
      TLS_EMPTY_RENEGOTIATION_INFO_SCSV = CipherSuite.Companion.access$init(var0, "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
      TLS_FALLBACK_SCSV = CipherSuite.Companion.access$init(var0, "TLS_FALLBACK_SCSV", 22016);
      TLS_ECDH_ECDSA_WITH_NULL_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
      TLS_ECDH_ECDSA_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
      TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
      TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
      TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
      TLS_ECDHE_ECDSA_WITH_NULL_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
      TLS_ECDHE_ECDSA_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
      TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
      TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
      TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
      TLS_ECDH_RSA_WITH_NULL_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
      TLS_ECDH_RSA_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
      TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
      TLS_ECDH_RSA_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
      TLS_ECDH_RSA_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
      TLS_ECDHE_RSA_WITH_NULL_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
      TLS_ECDHE_RSA_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
      TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
      TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
      TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
      TLS_ECDH_anon_WITH_NULL_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_anon_WITH_NULL_SHA", 49173);
      TLS_ECDH_anon_WITH_RC4_128_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
      TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
      TLS_ECDH_anon_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
      TLS_ECDH_anon_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
      TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
      TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
      TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
      TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
      TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
      TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
      TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
      TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
      TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
      TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
      TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
      TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
      TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
      TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
      TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
      TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
      TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
      TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
      TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
      TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
      TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
      TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
      TLS_AES_128_GCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_AES_128_GCM_SHA256", 4865);
      TLS_AES_256_GCM_SHA384 = CipherSuite.Companion.access$init(var0, "TLS_AES_256_GCM_SHA384", 4866);
      TLS_CHACHA20_POLY1305_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_CHACHA20_POLY1305_SHA256", 4867);
      TLS_AES_128_CCM_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_AES_128_CCM_SHA256", 4868);
      TLS_AES_128_CCM_8_SHA256 = CipherSuite.Companion.access$init(var0, "TLS_AES_128_CCM_8_SHA256", 4869);
   }

   init {
      this.javaName = var1;
   }

   @JvmStatic
   fun forJavaName(var0: java.lang.String): CipherSuite {
      label13: {
         synchronized (CipherSuite::class.java){} // $VF: monitorenter 

         try {
            var var4: CipherSuite = Companion.forJavaName(var0);
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "javaName", imports = []))
   public fun javaName(): String {
      return this.javaName;
   }

   public override fun toString(): String {
      return this.javaName;
   }

   companion object Companion private constructor() {
      private final val INSTANCES: MutableMap<String, CipherSuite>
      internal final val ORDER_BY_NAME: Comparator<String>
      public final val TLS_AES_128_CCM_8_SHA256: CipherSuite
      public final val TLS_AES_128_CCM_SHA256: CipherSuite
      public final val TLS_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_CHACHA20_POLY1305_SHA256: CipherSuite
      public final val TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA: CipherSuite
      public final val TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_DHE_DSS_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_DHE_DSS_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_DHE_DSS_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_DHE_DSS_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_DHE_DSS_WITH_AES_256_CBC_SHA256: CipherSuite
      public final val TLS_DHE_DSS_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA: CipherSuite
      public final val TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA: CipherSuite
      public final val TLS_DHE_DSS_WITH_DES_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_DHE_RSA_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_DHE_RSA_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_WITH_AES_256_CBC_SHA256: CipherSuite
      public final val TLS_DHE_RSA_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA: CipherSuite
      public final val TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256: CipherSuite
      public final val TLS_DHE_RSA_WITH_DES_CBC_SHA: CipherSuite
      public final val TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA: CipherSuite
      public final val TLS_DH_anon_EXPORT_WITH_RC4_40_MD5: CipherSuite
      public final val TLS_DH_anon_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_DH_anon_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_DH_anon_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_DH_anon_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_DH_anon_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_DH_anon_WITH_AES_256_CBC_SHA256: CipherSuite
      public final val TLS_DH_anon_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_DH_anon_WITH_DES_CBC_SHA: CipherSuite
      public final val TLS_DH_anon_WITH_RC4_128_MD5: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_NULL_SHA: CipherSuite
      public final val TLS_ECDHE_ECDSA_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_NULL_SHA: CipherSuite
      public final val TLS_ECDHE_RSA_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_NULL_SHA: CipherSuite
      public final val TLS_ECDH_ECDSA_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_ECDH_RSA_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_ECDH_RSA_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384: CipherSuite
      public final val TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_ECDH_RSA_WITH_NULL_SHA: CipherSuite
      public final val TLS_ECDH_RSA_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_ECDH_anon_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_ECDH_anon_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_ECDH_anon_WITH_NULL_SHA: CipherSuite
      public final val TLS_ECDH_anon_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_EMPTY_RENEGOTIATION_INFO_SCSV: CipherSuite
      public final val TLS_FALLBACK_SCSV: CipherSuite
      public final val TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5: CipherSuite
      public final val TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA: CipherSuite
      public final val TLS_KRB5_EXPORT_WITH_RC4_40_MD5: CipherSuite
      public final val TLS_KRB5_EXPORT_WITH_RC4_40_SHA: CipherSuite
      public final val TLS_KRB5_WITH_3DES_EDE_CBC_MD5: CipherSuite
      public final val TLS_KRB5_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_KRB5_WITH_DES_CBC_MD5: CipherSuite
      public final val TLS_KRB5_WITH_DES_CBC_SHA: CipherSuite
      public final val TLS_KRB5_WITH_RC4_128_MD5: CipherSuite
      public final val TLS_KRB5_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_PSK_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_PSK_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_PSK_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_PSK_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_RSA_EXPORT_WITH_DES40_CBC_SHA: CipherSuite
      public final val TLS_RSA_EXPORT_WITH_RC4_40_MD5: CipherSuite
      public final val TLS_RSA_WITH_3DES_EDE_CBC_SHA: CipherSuite
      public final val TLS_RSA_WITH_AES_128_CBC_SHA: CipherSuite
      public final val TLS_RSA_WITH_AES_128_CBC_SHA256: CipherSuite
      public final val TLS_RSA_WITH_AES_128_GCM_SHA256: CipherSuite
      public final val TLS_RSA_WITH_AES_256_CBC_SHA: CipherSuite
      public final val TLS_RSA_WITH_AES_256_CBC_SHA256: CipherSuite
      public final val TLS_RSA_WITH_AES_256_GCM_SHA384: CipherSuite
      public final val TLS_RSA_WITH_CAMELLIA_128_CBC_SHA: CipherSuite
      public final val TLS_RSA_WITH_CAMELLIA_256_CBC_SHA: CipherSuite
      public final val TLS_RSA_WITH_DES_CBC_SHA: CipherSuite
      public final val TLS_RSA_WITH_NULL_MD5: CipherSuite
      public final val TLS_RSA_WITH_NULL_SHA: CipherSuite
      public final val TLS_RSA_WITH_NULL_SHA256: CipherSuite
      public final val TLS_RSA_WITH_RC4_128_MD5: CipherSuite
      public final val TLS_RSA_WITH_RC4_128_SHA: CipherSuite
      public final val TLS_RSA_WITH_SEED_CBC_SHA: CipherSuite


      private fun init(javaName: String, value: Int): CipherSuite {
         var var3: CipherSuite = new CipherSuite(var1, null);
         CipherSuite.access$getINSTANCES$cp().put(var1, var3);
         return var3;
      }

      private fun secondaryName(javaName: String): String {
         var var5: java.lang.String;
         if (StringsKt.startsWith$default(var1, "TLS_", false, 2, null)) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("SSL_");
            Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
            var1 = var1.substring(4);
            var2.append(var1);
            var5 = var2.toString();
         } else {
            var5 = var1;
            if (StringsKt.startsWith$default(var1, "SSL_", false, 2, null)) {
               var var6: StringBuilder = new StringBuilder();
               var6.append("TLS_");
               Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
               var1 = var1.substring(4);
               var6.append(var1);
               var5 = var6.toString();
            }
         }

         return var5;
      }

      public fun forJavaName(javaName: String): CipherSuite {
         synchronized (this){} // $VF: monitorenter 

         var var2: CipherSuite;
         label37: {
            var var10000: java.lang.Throwable;
            label41: {
               var var3: CipherSuite;
               try {
                  var3 = CipherSuite.access$getINSTANCES$cp().get(var1) as CipherSuite;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label41;
               }

               var2 = var3;
               if (var3 != null) {
                  break label37;
               }

               try {
                  var3 = CipherSuite.access$getINSTANCES$cp().get(this.secondaryName(var1)) as CipherSuite;
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label41;
               }

               var2 = var3;
               if (var3 == null) {
                  try {
                     var2 = new CipherSuite(var1, null);
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label41;
                  }
               }

               label25:
               try {
                  CipherSuite.access$getINSTANCES$cp().put(var1, var2);
                  break label37;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label25;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         return var2;
      }
   }
}
