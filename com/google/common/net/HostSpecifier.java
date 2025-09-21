package com.google.common.net;

import com.google.common.base.Preconditions;
import java.net.InetAddress;
import java.text.ParseException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class HostSpecifier {
   private final String canonicalForm;

   private HostSpecifier(String var1) {
      this.canonicalForm = var1;
   }

   public static HostSpecifier from(String var0) throws ParseException {
      try {
         return fromValid(var0);
      } catch (IllegalArgumentException var2) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Invalid host specifier: ".concat(var0);
         } else {
            var0 = new String("Invalid host specifier: ");
         }

         ParseException var5 = new ParseException(var0, 0);
         var5.initCause(var2);
         throw var5;
      }
   }

   public static HostSpecifier fromValid(String var0) {
      HostAndPort var4 = HostAndPort.fromString(var0);
      Preconditions.checkArgument(var4.hasPort() ^ true);
      String var2 = var4.getHost();
      InetAddress var5 = null;

      label26: {
         InetAddress var1;
         try {
            var1 = InetAddresses.forString(var2);
         } catch (IllegalArgumentException var3) {
            break label26;
         }

         var5 = var1;
      }

      if (var5 != null) {
         return new HostSpecifier(InetAddresses.toUriString(var5));
      } else {
         InternetDomainName var6 = InternetDomainName.from(var2);
         if (var6.hasPublicSuffix()) {
            return new HostSpecifier(var6.toString());
         } else {
            var0 = String.valueOf(var2);
            if (var0.length() != 0) {
               var0 = "Domain name does not have a recognized public suffix: ".concat(var0);
            } else {
               var0 = new String("Domain name does not have a recognized public suffix: ");
            }

            throw new IllegalArgumentException(var0);
         }
      }
   }

   public static boolean isValid(String var0) {
      try {
         fromValid(var0);
         return true;
      } catch (IllegalArgumentException var1) {
         return false;
      }
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof HostSpecifier) {
         var1 = var1;
         return this.canonicalForm.equals(var1.canonicalForm);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.canonicalForm.hashCode();
   }

   @Override
   public String toString() {
      return this.canonicalForm;
   }
}
