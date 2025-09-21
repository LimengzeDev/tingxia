package okhttp3.internal.tls

import java.security.cert.CertificateParsingException
import java.security.cert.X509Certificate
import java.util.ArrayList
import java.util.Locale
import java.util.Objects
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLException
import javax.net.ssl.SSLSession
import okhttp3.internal.HostnamesKt
import okhttp3.internal.Util
import okio.Utf8

object OkHostnameVerifier private constructor() : HostnameVerifier {
   @JvmStatic
   public OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

   private const val ALT_DNS_NAME: Int = 2
   private const val ALT_IPA_NAME: Int = 7


   private fun String.asciiToLowercase(): String {
      var var2: java.lang.String = var1;
      if (this.isAscii(var1)) {
         var var3: Locale = Locale.US;
         Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
         var2 = var1.toLowerCase(var3);
      }

      return var2;
   }

   private fun getSubjectAltNames(certificate: X509Certificate, type: Int): List<String> {
      var var3: java.util.Collection;
      try {
         var3 = var1.getSubjectAlternativeNames();
      } catch (CertificateParsingException var10) {
         return CollectionsKt.emptyList();
      }

      if (var3 == null) {
         try {
            return CollectionsKt.emptyList();
         } catch (CertificateParsingException var6) {
         }
      } else {
         try {
            var15 = new ArrayList();
            var17 = var3.iterator();
         } catch (CertificateParsingException var9) {
            return CollectionsKt.emptyList();
         }

         while (true) {
            var var4: java.util.List;
            try {
               if (!var17.hasNext()) {
                  return var15;
               }

               var4 = var17.next() as java.util.List;
            } catch (CertificateParsingException var13) {
               break;
            }

            if (var4 != null) {
               try {
                  if (var4.size() < 2) {
                     continue;
                  }
               } catch (CertificateParsingException var12) {
                  break;
               }

               try {
                  if (var4.get(0) == var2 xor true) {
                     continue;
                  }
               } catch (CertificateParsingException var11) {
                  break;
               }

               try {
                  var18 = var4.get(1);
               } catch (CertificateParsingException var8) {
                  break;
               }

               if (var18 != null) {
                  if (var18 == null) {
                     try {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                     } catch (CertificateParsingException var5) {
                        break;
                     }
                  }

                  try {
                     var15.add(var18 as java.lang.String);
                  } catch (CertificateParsingException var7) {
                     break;
                  }
               }
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private fun String.isAscii(): Boolean {
      var var2: Int = var1.length();
      var var3: Boolean = false;
      if (var2 == (int)Utf8.size$default(var1, 0, 0, 3, null)) {
         var3 = true;
      }

      return var3;
   }

   private fun verifyHostname(hostname: String?, pattern: String?): Boolean {
      var var3: Boolean;
      if (var1 != null && var1.length() != 0) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      if (!var3 && !StringsKt.startsWith$default(var1, ".", false, 2, null) && !StringsKt.endsWith$default(var1, "..", false, 2, null)) {
         if (var2 != null && var2.length() != 0) {
            var3 = (boolean)0;
         } else {
            var3 = (boolean)1;
         }

         if (!var3 && !StringsKt.startsWith$default(var2, ".", false, 2, null) && !StringsKt.endsWith$default(var2, "..", false, 2, null)) {
            var var13: java.lang.String = var1;
            if (!StringsKt.endsWith$default(var1, ".", false, 2, null)) {
               var var14: StringBuilder = new StringBuilder();
               var14.append(var1);
               var14.append(".");
               var13 = var14.toString();
            }

            var1 = var2;
            if (!StringsKt.endsWith$default(var2, ".", false, 2, null)) {
               var var6: StringBuilder = new StringBuilder();
               var6.append(var2);
               var6.append(".");
               var1 = var6.toString();
            }

            var2 = this.asciiToLowercase(var1);
            var var7: java.lang.CharSequence = var2;
            if (!StringsKt.contains$default(var2, "*", false, 2, null)) {
               return var13 == var2;
            }

            if (StringsKt.startsWith$default(var2, "*.", false, 2, null) && StringsKt.indexOf$default(var7, '*', 1, false, 4, null) == -1) {
               if (var13.length() < var2.length()) {
                  return false;
               }

               if ("*." == var2) {
                  return false;
               }

               Objects.requireNonNull(var2, "null cannot be cast to non-null type java.lang.String");
               var1 = var2.substring(1);
               if (!StringsKt.endsWith$default(var13, var1, false, 2, null)) {
                  return false;
               }

               var3 = var13.length() - var1.length();
               if (var3 > 0 && StringsKt.lastIndexOf$default(var13, '.', var3 - 1, false, 4, null) != -1) {
                  return false;
               }

               return true;
            }
         }
      }

      return false;
   }

   private fun verifyHostname(hostname: String, certificate: X509Certificate): Boolean {
      var1 = this.asciiToLowercase(var1);
      var var7: java.lang.Iterable = this.getSubjectAltNames(var2, 2);
      var var3: Boolean = var7 is java.util.Collection;
      var var4: Boolean = false;
      if (var3 && (var7 as java.util.Collection).isEmpty()) {
         var3 = false;
      } else {
         var var8: java.util.Iterator = var7.iterator();

         while (true) {
            var3 = var4;
            if (!var8.hasNext()) {
               break;
            }

            if (INSTANCE.verifyHostname(var1, var8.next() as java.lang.String)) {
               var3 = true;
               break;
            }
         }
      }

      return var3;
   }

   private fun verifyIpAddress(ipAddress: String, certificate: X509Certificate): Boolean {
      var1 = HostnamesKt.toCanonicalHost(var1);
      var var6: java.lang.Iterable = this.getSubjectAltNames(var2, 7);
      var var3: Boolean = var6 is java.util.Collection;
      var var4: Boolean = false;
      if (var3 && (var6 as java.util.Collection).isEmpty()) {
         var3 = false;
      } else {
         var var7: java.util.Iterator = var6.iterator();

         while (true) {
            var3 = var4;
            if (!var7.hasNext()) {
               break;
            }

            if (var1 == HostnamesKt.toCanonicalHost(var7.next() as java.lang.String)) {
               var3 = true;
               break;
            }
         }
      }

      return var3;
   }

   public fun allSubjectAltNames(certificate: X509Certificate): List<String> {
      return CollectionsKt.plus(this.getSubjectAltNames(var1, 7), this.getSubjectAltNames(var1, 2));
   }

   public fun verify(host: String, certificate: X509Certificate): Boolean {
      var var3: Boolean;
      if (Util.canParseAsIpAddress(var1)) {
         var3 = this.verifyIpAddress(var1, var2);
      } else {
         var3 = this.verifyHostname(var1, var2);
      }

      return var3;
   }

   public override fun verify(host: String, session: SSLSession): Boolean {
      var var4: Boolean = this.isAscii(var1);
      var var3: Boolean = false;
      if (var4) {
         try {
            var9 = var2.getPeerCertificates()[0];
         } catch (SSLException var7) {
            return false;
         }

         if (var9 != null) {
            try {
               var4 = this.verify(var1, var9 as X509Certificate);
            } catch (SSLException var6) {
               return false;
            }

            var3 = var4;
         } else {
            try {
               throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            } catch (SSLException var5) {
            }
         }
      }

      return var3;
   }
}
