package okhttp3.internal.tls

import java.security.cert.X509Certificate
import java.util.LinkedHashMap
import java.util.LinkedHashSet
import javax.security.auth.x500.X500Principal

class BasicTrustRootIndex(vararg caCerts: X509Certificate) : TrustRootIndex {
   private final val subjectToCaCerts: Map<X500Principal, Set<X509Certificate>>

   init {
      var var8: java.util.Map = new LinkedHashMap();
      var var3: Int = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var var6: X509Certificate = var1[var2];
         var var7: X500Principal = var1[var2].getSubjectX500Principal();
         var var5: Any = var8.get(var7);
         var var4: Any = var5;
         if (var5 == null) {
            var4 = new LinkedHashSet();
            var8.put(var7, var4);
         }

         (var4 as java.util.Set).add(var6);
      }

      this.subjectToCaCerts = var8;
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 === this || var1 is BasicTrustRootIndex && (var1 as BasicTrustRootIndex).subjectToCaCerts == this.subjectToCaCerts) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override fun findByIssuerAndSignature(cert: X509Certificate): X509Certificate? {
      var var5: java.util.Set = this.subjectToCaCerts.get(var1.getIssuerX500Principal());
      var var8: X509Certificate = null;
      var var4: Any = null;
      if (var5 != null) {
         var var10: java.util.Iterator = var5.iterator();

         var var2: Boolean;
         do {
            var9 = var4;
            if (!var10.hasNext()) {
               break;
            }

            var9 = var10.next();
            var var6: X509Certificate = var9 as X509Certificate;

            try {
               var1.verify(var6.getPublicKey());
            } catch (Exception var7) {
               var2 = false;
               continue;
            }

            var2 = true;
         } while (!var2);

         var8 = var9 as X509Certificate;
      }

      return var8;
   }

   public override fun hashCode(): Int {
      return this.subjectToCaCerts.hashCode();
   }
}
