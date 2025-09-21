package okhttp3

import java.io.IOException
import java.security.Principal
import java.security.cert.Certificate
import java.security.cert.X509Certificate
import java.util.ArrayList
import java.util.Arrays
import javax.net.ssl.SSLPeerUnverifiedException
import javax.net.ssl.SSLSession
import kotlin.jvm.functions.Function0
import okhttp3.internal.Util

class Handshake internal constructor(tlsVersion: TlsVersion,
   cipherSuite: CipherSuite,
   localCertificates: List<Certificate>,
   peerCertificatesFn: () -> List<Certificate>
) {
   @JvmStatic
   public Handshake.Companion Companion = new Handshake.Companion(null);

   public final val cipherSuite: CipherSuite
   public final val localCertificates: List<Certificate>
   public final val localPrincipal: Principal?
      public final get() {
         var var2: Any = CollectionsKt.firstOrNull(this.localCertificates);
         if (var2 !is X509Certificate) {
            var2 = null;
         }

         var var4: X509Certificate = var2 as X509Certificate;
         var2 = null;
         if (var4 != null) {
            var2 = var4.getSubjectX500Principal();
         }

         return var2 as Principal;
      }

   public final val peerCertificates: List<Certificate>
      public final get() {
         return this.peerCertificates$delegate.getValue() as java.util.List<Certificate>;
      }

   public final val peerPrincipal: Principal?
      public final get() {
         var var2: Any = CollectionsKt.firstOrNull(this.peerCertificates());
         if (var2 !is X509Certificate) {
            var2 = null;
         }

         var var4: X509Certificate = var2 as X509Certificate;
         var2 = null;
         if (var4 != null) {
            var2 = var4.getSubjectX500Principal();
         }

         return var2 as Principal;
      }

   public final val tlsVersion: TlsVersion
   private final val name: String
      private final get() {
         var var2: java.lang.String;
         if (var1 is X509Certificate) {
            var2 = (var1 as X509Certificate).getSubjectDN().toString();
         } else {
            var2 = var1.getType();
         }

         return var2;
      }


   init {
      this.tlsVersion = var1;
      this.cipherSuite = var2;
      this.localCertificates = var3;
      this.peerCertificates$delegate = LazyKt.lazy((new Function0<java.util.List<? extends Certificate>>(var4) {
         final Function0 $peerCertificatesFn;

         {
            super(0);
            this.$peerCertificatesFn = var1;
         }

         public final java.util.List<Certificate> invoke() {
            var var1: java.util.List;
            try {
               var1 = this.$peerCertificatesFn.invoke() as java.util.List;
            } catch (SSLPeerUnverifiedException var2) {
               var1 = CollectionsKt.emptyList();
            }

            return var1;
         }
      }) as Function0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   fun get(var0: SSLSession): Handshake {
      return Companion.get(var0);
   }

   @JvmStatic
   fun get(var0: TlsVersion, var1: CipherSuite, var2: MutableList<Certificate>, var3: MutableList<Certificate>): Handshake {
      return Companion.get(var0, var1, var2, var3);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cipherSuite", imports = []))
   public fun cipherSuite(): CipherSuite {
      return this.cipherSuite;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "localCertificates", imports = []))
   public fun localCertificates(): List<Certificate> {
      return this.localCertificates;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "localPrincipal", imports = []))
   public fun localPrincipal(): Principal? {
      return this.localPrincipal();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "peerCertificates", imports = []))
   public fun peerCertificates(): List<Certificate> {
      return this.peerCertificates();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "peerPrincipal", imports = []))
   public fun peerPrincipal(): Principal? {
      return this.peerPrincipal();
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "tlsVersion", imports = []))
   public fun tlsVersion(): TlsVersion {
      return this.tlsVersion;
   }

   public override operator fun equals(other: Any?): Boolean {
      return var1 is Handshake
         && (var1 as Handshake).tlsVersion === this.tlsVersion
         && (var1 as Handshake).cipherSuite == this.cipherSuite
         && (var1 as Handshake).peerCertificates() == this.peerCertificates()
         && (var1 as Handshake).localCertificates == this.localCertificates;
   }

   public override fun hashCode(): Int {
      return (((527 + this.tlsVersion.hashCode()) * 31 + this.cipherSuite.hashCode()) * 31 + this.peerCertificates().hashCode()) * 31
         + this.localCertificates.hashCode();
   }

   public override fun toString(): String {
      var var2: java.lang.Iterable = this.peerCertificates();
      var var1: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      var var5: java.util.Iterator = var2.iterator();

      while (var5.hasNext()) {
         var1.add(this.getName(var5.next() as Certificate));
      }

      var var6: java.lang.String = (var1 as java.util.List).toString();
      var var4: StringBuilder = new StringBuilder();
      var4.append("Handshake{");
      var4.append("tlsVersion=");
      var4.append(this.tlsVersion);
      var4.append(' ');
      var4.append("cipherSuite=");
      var4.append(this.cipherSuite);
      var4.append(' ');
      var4.append("peerCertificates=");
      var4.append(var6);
      var4.append(' ');
      var4.append("localCertificates=");
      var var3: java.lang.Iterable = this.localCertificates;
      var var7: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.localCertificates, 10));
      var var8: java.util.Iterator = var3.iterator();

      while (var8.hasNext()) {
         var7.add(this.getName(var8.next() as Certificate));
      }

      var4.append(var7 as java.util.List);
      var4.append('}');
      return var4.toString();
   }

   companion object Companion private constructor() {
      private fun Array<out Certificate>?.toImmutableList(): List<Certificate> {
         var var2: java.util.List;
         if (var1 != null) {
            var2 = Util.immutableListOf(Arrays.copyOf(var1, var1.length));
         } else {
            var2 = CollectionsKt.emptyList();
         }

         return var2;
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "sslSession.handshake()", imports = []))
      @Throws(java/io/IOException::class)
      public fun get(sslSession: SSLSession): Handshake {
         return this.get(var1);
      }

      @Throws(java/io/IOException::class)
      public fun SSLSession.handshake(): Handshake {
         var var3: java.lang.String = var1.getCipherSuite();
         if (var3 == null) {
            throw (new IllegalStateException("cipherSuite == null".toString())) as java.lang.Throwable;
         } else {
            var var2: Int = var3.hashCode();
            if (if (var2 != 1019404634) var2 != 1208658923 || !var3.equals("SSL_NULL_WITH_NULL_NULL") else !var3.equals("TLS_NULL_WITH_NULL_NULL")) {
               var var4: CipherSuite = CipherSuite.Companion.forJavaName(var3);
               var3 = var1.getProtocol();
               if (var3 == null) {
                  throw (new IllegalStateException("tlsVersion == null".toString())) as java.lang.Throwable;
               } else if (!("NONE" == var3)) {
                  try {
                     var9 = this.toImmutableList(var1.getPeerCertificates());
                  } catch (SSLPeerUnverifiedException var6) {
                     var9 = CollectionsKt.emptyList();
                  }

                  return new Handshake(
                     TlsVersion.Companion.forJavaName(var3),
                     var4,
                     this.toImmutableList(var1.getLocalCertificates()),
                     (new Function0<java.util.List<? extends Certificate>>(var9) {
                        final java.util.List $peerCertificatesCopy;

                        {
                           super(0);
                           this.$peerCertificatesCopy = var1;
                        }

                        public final java.util.List<Certificate> invoke() {
                           return this.$peerCertificatesCopy;
                        }
                     }) as Function0<? extends java.util.List<? extends Certificate>>
                  );
               } else {
                  throw (new IOException("tlsVersion == NONE")) as java.lang.Throwable;
               }
            } else {
               var var7: StringBuilder = new StringBuilder();
               var7.append("cipherSuite == ");
               var7.append(var3);
               throw (new IOException(var7.toString())) as java.lang.Throwable;
            }
         }
      }

      public fun get(tlsVersion: TlsVersion, cipherSuite: CipherSuite, peerCertificates: List<Certificate>, localCertificates: List<Certificate>): Handshake {
         return new Handshake(var1, var2, Util.toImmutableList(var4), (new Function0<java.util.List<? extends Certificate>>(Util.toImmutableList(var3)) {
            final java.util.List $peerCertificatesCopy;

            {
               super(0);
               this.$peerCertificatesCopy = var1;
            }

            public final java.util.List<Certificate> invoke() {
               return this.$peerCertificatesCopy;
            }
         }) as Function0<? extends java.util.List<? extends Certificate>>);
      }
   }
}
