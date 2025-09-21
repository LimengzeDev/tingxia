package okhttp3

import java.security.Principal
import java.security.PublicKey
import java.security.cert.Certificate
import java.security.cert.X509Certificate
import java.util.ArrayList
import java.util.Objects
import javax.net.ssl.SSLPeerUnverifiedException
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.TypeIntrinsics
import okhttp3.internal.HostnamesKt
import okhttp3.internal.tls.CertificateChainCleaner
import okio.ByteString

class CertificatePinner internal constructor(pins: Set<okhttp3.CertificatePinner.Pin>, certificateChainCleaner: CertificateChainCleaner?) {
   @JvmStatic
   public CertificatePinner.Companion Companion = new CertificatePinner.Companion(null);
   @JvmStatic
   public CertificatePinner DEFAULT = new CertificatePinner.Builder().build();

   internal final val certificateChainCleaner: CertificateChainCleaner?
   public final val pins: Set<okhttp3.CertificatePinner.Pin>

   init {
      this.pins = var1;
      this.certificateChainCleaner = var2;
   }

   @JvmStatic
   fun pin(var0: Certificate): java.lang.String {
      return Companion.pin(var0);
   }

   @JvmStatic
   fun sha1Hash(var0: X509Certificate): ByteString {
      return Companion.sha1Hash(var0);
   }

   @JvmStatic
   fun sha256Hash(var0: X509Certificate): ByteString {
      return Companion.sha256Hash(var0);
   }

   @Throws(javax/net/ssl/SSLPeerUnverifiedException::class)
   public fun check(hostname: String, peerCertificates: List<Certificate>) {
      this.check$okhttp(var1, (new Function0<java.util.List<? extends X509Certificate>>(this, var2, var1) {
         final java.lang.String $hostname;
         final java.util.List $peerCertificates;
         final CertificatePinner this$0;

         {
            super(0);
            this.this$0 = var1;
            this.$peerCertificates = var2;
            this.$hostname = var3;
         }

         public final java.util.List<X509Certificate> invoke() {
            var var4: java.util.List;
            label21: {
               var var1: CertificateChainCleaner = this.this$0.getCertificateChainCleaner$okhttp();
               if (var1 != null) {
                  var4 = var1.clean(this.$peerCertificates, this.$hostname);
                  if (var4 != null) {
                     break label21;
                  }
               }

               var4 = this.$peerCertificates;
            }

            var var2: java.lang.Iterable = var4;
            var var5: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));

            for (Certificate var3 : var2) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type java.security.cert.X509Certificate");
               var5.add(var3 as X509Certificate);
            }

            return var5 as java.util.List<X509Certificate>;
         }
      }) as Function0<? extends java.util.List<? extends X509Certificate>>);
   }

   @Deprecated(message = "replaced with {@link #check(String, List)}.", replaceWith = @ReplaceWith(expression = "check(hostname, peerCertificates.toList())", imports = []))
   @Throws(javax/net/ssl/SSLPeerUnverifiedException::class)
   public fun check(hostname: String, vararg peerCertificates: Certificate) {
      this.check(var1, ArraysKt.toList(var2));
   }

   internal fun check(hostname: String, cleanedPeerCertificatesFn: () -> List<X509Certificate>) {
      var var6: java.util.List = this.findMatchingPins(var1);
      if (!var6.isEmpty()) {
         var var7: java.util.List = var2.invoke() as java.util.List;
         var var9: java.util.Iterator = var7.iterator();

         var var11: CertificatePinner.Pin;
         label64:
         while (true) {
            if (!var9.hasNext()) {
               var var16: StringBuilder = new StringBuilder();
               var16.append("Certificate pinning failure!");
               var16.append("\n  Peer certificate chain:");

               for (X509Certificate var21 : var7) {
                  var16.append("\n    ");
                  var16.append(Companion.pin(var21));
                  var16.append(": ");
                  var var22: Principal = var21.getSubjectDN();
                  var16.append(var22.getName());
               }

               var16.append("\n  Pinned certificates for ");
               var16.append(var1);
               var16.append(":");

               for (CertificatePinner.Pin var13 : var6) {
                  var16.append("\n    ");
                  var16.append(var13);
               }

               var1 = var16.toString();
               throw (new SSLPeerUnverifiedException(var1)) as java.lang.Throwable;
            }

            var var8: X509Certificate = var9.next() as X509Certificate;
            var var4: ByteString = null as ByteString;
            var var10: java.util.Iterator = var6.iterator();
            var var15: ByteString = var4;

            while (var10.hasNext()) {
               var11 = var10.next() as CertificatePinner.Pin;
               var var5: java.lang.String = var11.getHashAlgorithm();
               var var3: Int = var5.hashCode();
               if (var3 != -903629273) {
                  if (var3 != 3528965 || !var5.equals("sha1")) {
                     break label64;
                  }

                  var var19: ByteString = var15;
                  if (var15 == null) {
                     var19 = Companion.sha1Hash(var8);
                  }

                  var15 = var19;
                  if (var11.getHash() == var19) {
                     return;
                  }
               } else {
                  if (!var5.equals("sha256")) {
                     break label64;
                  }

                  var var20: ByteString = var4;
                  if (var4 == null) {
                     var20 = Companion.sha256Hash(var8);
                  }

                  var4 = var20;
                  if (var11.getHash() == var20) {
                     return;
                  }
               }
            }
         }

         var var12: StringBuilder = new StringBuilder();
         var12.append("unsupported hashAlgorithm: ");
         var12.append(var11.getHashAlgorithm());
         throw (new AssertionError(var12.toString())) as java.lang.Throwable;
      }
   }

   public override operator fun equals(other: Any?): Boolean {
      return var1 is CertificatePinner
         && (var1 as CertificatePinner).pins == this.pins
         && (var1 as CertificatePinner).certificateChainCleaner == this.certificateChainCleaner;
   }

   public fun findMatchingPins(hostname: String): List<okhttp3.CertificatePinner.Pin> {
      var var3: java.lang.Iterable = this.pins;
      var var2: java.util.List = CollectionsKt.emptyList();

      for (Object var5 : var3) {
         if ((var5 as CertificatePinner.Pin).matchesHostname(var1)) {
            var var6: java.util.List = var2;
            if (var2.isEmpty()) {
               var6 = new ArrayList();
            }

            Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.collections.MutableList<T>");
            TypeIntrinsics.asMutableList(var6).add(var5);
            var2 = var6;
         }
      }

      return var2;
   }

   public override fun hashCode(): Int {
      var var2: Int = this.pins.hashCode();
      var var1: Int;
      if (this.certificateChainCleaner != null) {
         var1 = this.certificateChainCleaner.hashCode();
      } else {
         var1 = 0;
      }

      return (1517 + var2) * 41 + var1;
   }

   internal fun withCertificateChainCleaner(certificateChainCleaner: CertificateChainCleaner): CertificatePinner {
      var var2: CertificatePinner;
      if (this.certificateChainCleaner == var1) {
         var2 = this;
      } else {
         var2 = new CertificatePinner(this.pins, var1);
      }

      return var2;
   }

   class Builder {
      public final val pins: MutableList<okhttp3.CertificatePinner.Pin> = (new ArrayList()) as java.util.List


      public fun add(pattern: String, vararg pins: String): okhttp3.CertificatePinner.Builder {
         var var5: CertificatePinner.Builder = this;
         var var4: Int = var2.length;

         for (int var3 = 0; var3 < var4; var3++) {
            var5.pins.add(new CertificatePinner.Pin(var1, var2[var3]));
         }

         return var5;
      }

      public fun build(): CertificatePinner {
         return new CertificatePinner(CollectionsKt.toSet(this.pins), null, 2, null);
      }
   }

   companion object Companion private constructor() {
      public final val DEFAULT: CertificatePinner


      public fun pin(certificate: Certificate): String {
         if (var1 is X509Certificate) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("sha256/");
            var2.append(this.sha256Hash(var1 as X509Certificate).base64());
            return var2.toString();
         } else {
            throw (new IllegalArgumentException("Certificate pinning requires X509 certificates".toString())) as java.lang.Throwable;
         }
      }

      public fun X509Certificate.sha1Hash(): ByteString {
         var var2: ByteString.Companion = ByteString.Companion;
         var var3: PublicKey = var1.getPublicKey();
         var var4: ByteArray = var3.getEncoded();
         return ByteString.Companion.of$default(var2, var4, 0, 0, 3, null).sha1();
      }

      public fun X509Certificate.sha256Hash(): ByteString {
         var var2: ByteString.Companion = ByteString.Companion;
         var var3: PublicKey = var1.getPublicKey();
         var var4: ByteArray = var3.getEncoded();
         return ByteString.Companion.of$default(var2, var4, 0, 0, 3, null).sha256();
      }
   }

   class Pin(pattern: String, pin: String) {
      public final val hash: ByteString
      public final val hashAlgorithm: String
      public final val pattern: String

      init {
         var var3: Boolean;
         if ((!StringsKt.startsWith$default(var1, "*.", false, 2, null) || StringsKt.indexOf$default(var1, "*", 1, false, 4, null) != -1)
            && (!StringsKt.startsWith$default(var1, "**.", false, 2, null) || StringsKt.indexOf$default(var1, "*", 2, false, 4, null) != -1)
            && StringsKt.indexOf$default(var1, "*", 0, false, 6, null) != -1) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (var3) {
            var var4: java.lang.String = HostnamesKt.toCanonicalHost(var1);
            if (var4 != null) {
               this.pattern = var4;
               if (StringsKt.startsWith$default(var2, "sha1/", false, 2, null)) {
                  this.hashAlgorithm = "sha1";
                  var var5: ByteString.Companion = ByteString.Companion;
                  var4 = var2.substring(5);
                  var var6: ByteString = var5.decodeBase64(var4);
                  if (var6 == null) {
                     var var7: StringBuilder = new StringBuilder();
                     var7.append("Invalid pin hash: ");
                     var7.append(var2);
                     throw (new IllegalArgumentException(var7.toString())) as java.lang.Throwable;
                  }

                  this.hash = var6;
               } else {
                  if (!StringsKt.startsWith$default(var2, "sha256/", false, 2, null)) {
                     var var11: StringBuilder = new StringBuilder();
                     var11.append("pins must start with 'sha256/' or 'sha1/': ");
                     var11.append(var2);
                     throw (new IllegalArgumentException(var11.toString())) as java.lang.Throwable;
                  }

                  this.hashAlgorithm = "sha256";
                  var var15: ByteString.Companion = ByteString.Companion;
                  var1 = var2.substring(7);
                  var var9: ByteString = var15.decodeBase64(var1);
                  if (var9 == null) {
                     var var10: StringBuilder = new StringBuilder();
                     var10.append("Invalid pin hash: ");
                     var10.append(var2);
                     throw (new IllegalArgumentException(var10.toString())) as java.lang.Throwable;
                  }

                  this.hash = var9;
               }
            } else {
               var var13: StringBuilder = new StringBuilder();
               var13.append("Invalid pattern: ");
               var13.append(var1);
               throw (new IllegalArgumentException(var13.toString())) as java.lang.Throwable;
            }
         } else {
            var var12: StringBuilder = new StringBuilder();
            var12.append("Unexpected pattern: ");
            var12.append(var1);
            throw (new IllegalArgumentException(var12.toString().toString())) as java.lang.Throwable;
         }
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === var1) {
            return true;
         } else if (var1 !is CertificatePinner.Pin) {
            return false;
         } else {
            var1 = var1;
            if (this.pattern == var1.pattern xor true) {
               return false;
            } else if (this.hashAlgorithm == var1.hashAlgorithm xor true) {
               return false;
            } else {
               return !(this.hash == var1.hash xor true);
            }
         }
      }

      public override fun hashCode(): Int {
         return (this.pattern.hashCode() * 31 + this.hashAlgorithm.hashCode()) * 31 + this.hash.hashCode();
      }

      public fun matchesCertificate(certificate: X509Certificate): Boolean {
         var var4: java.lang.String = this.hashAlgorithm;
         var var2: Int = this.hashAlgorithm.hashCode();
         if (var2 != -903629273) {
            if (var2 == 3528965 && var4.equals("sha1")) {
               return this.hash == CertificatePinner.Companion.sha1Hash(var1);
            }
         } else if (var4.equals("sha256")) {
            return this.hash == CertificatePinner.Companion.sha256Hash(var1);
         }

         return false;
      }

      public fun matchesHostname(hostname: String): Boolean {
         if (StringsKt.startsWith$default(this.pattern, "**.", false, 2, null)) {
            var var3: Int = this.pattern.length() - 3;
            var var2: Int = var1.length() - var3;
            if (!StringsKt.regionMatches$default(var1, var1.length() - var3, this.pattern, 3, var3, false, 16, null)) {
               return false;
            }

            if (var2 != 0 && var1.charAt(var2 - 1) != '.') {
               return false;
            }
         } else {
            if (!StringsKt.startsWith$default(this.pattern, "*.", false, 2, null)) {
               return var1 == this.pattern;
            }

            var var8: Int = this.pattern.length() - 1;
            var var7: Int = var1.length();
            if (!StringsKt.regionMatches$default(var1, var1.length() - var8, this.pattern, 1, var8, false, 16, null)) {
               return false;
            }

            if (StringsKt.lastIndexOf$default(var1, '.', var7 - var8 - 1, false, 4, null) != -1) {
               return false;
            }
         }

         return true;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append(this.hashAlgorithm);
         var1.append('/');
         var1.append(this.hash.base64());
         return var1.toString();
      }
   }
}
