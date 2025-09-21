package okhttp3

import java.net.InetAddress
import java.net.UnknownHostException

interface Dns {
   @JvmStatic
   Dns.Companion Companion = new Dns.Companion(null);
   @JvmStatic
   Dns SYSTEM = new Dns.Companion.DnsSystem();

   @Throws(java/net/UnknownHostException::class)
   public abstract fun lookup(hostname: String): List<InetAddress> {
   }

   companion object Companion private constructor() {
      @JvmStatic
      Dns.Companion $$INSTANCE;

      public final val SYSTEM: Dns


      private class DnsSystem : Dns {
         public override fun lookup(hostname: String): List<InetAddress> {
            try {
               var var2: Array<InetAddress> = InetAddress.getAllByName(var1);
               return ArraysKt.toList(var2);
            } catch (NullPointerException var4) {
               var var3: StringBuilder = new StringBuilder();
               var3.append("Broken system behaviour for dns lookup of ");
               var3.append(var1);
               var var5: UnknownHostException = new UnknownHostException(var3.toString());
               var5.initCause(var4);
               throw var5 as java.lang.Throwable;
            }
         }
      }
   }
}
