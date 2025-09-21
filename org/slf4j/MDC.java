package org.slf4j;

import java.io.Closeable;
import java.util.Map;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMDCBinder;
import org.slf4j.spi.MDCAdapter;

public class MDC {
   static final String NO_STATIC_MDC_BINDER_URL = "http://www.slf4j.org/codes.html#no_static_mdc_binder";
   static final String NULL_MDCA_URL = "http://www.slf4j.org/codes.html#null_MDCA";
   static MDCAdapter mdcAdapter;

   static {
      try {
         mdcAdapter = bwCompatibleGetMDCAdapterFromBinder();
      } catch (NoClassDefFoundError var2) {
         mdcAdapter = new NOPMDCAdapter();
         String var1 = var2.getMessage();
         if (var1 == null || !var1.contains("StaticMDCBinder")) {
            throw var2;
         }

         Util.report("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
         Util.report("Defaulting to no-operation MDCAdapter implementation.");
         Util.report("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
      } catch (Exception var3) {
         Util.report("MDC binding unsuccessful.", var3);
      }
   }

   private MDC() {
   }

   private static MDCAdapter bwCompatibleGetMDCAdapterFromBinder() throws NoClassDefFoundError {
      try {
         return StaticMDCBinder.getSingleton().getMDCA();
      } catch (NoSuchMethodError var1) {
         return StaticMDCBinder.SINGLETON.getMDCA();
      }
   }

   public static void clear() {
      MDCAdapter var0 = mdcAdapter;
      if (var0 != null) {
         var0.clear();
      } else {
         throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
      }
   }

   public static String get(String var0) throws IllegalArgumentException {
      if (var0 != null) {
         MDCAdapter var1 = mdcAdapter;
         if (var1 != null) {
            return var1.get(var0);
         } else {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
         }
      } else {
         throw new IllegalArgumentException("key parameter cannot be null");
      }
   }

   public static Map<String, String> getCopyOfContextMap() {
      MDCAdapter var0 = mdcAdapter;
      if (var0 != null) {
         return var0.getCopyOfContextMap();
      } else {
         throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
      }
   }

   public static MDCAdapter getMDCAdapter() {
      return mdcAdapter;
   }

   public static void put(String var0, String var1) throws IllegalArgumentException {
      if (var0 != null) {
         MDCAdapter var2 = mdcAdapter;
         if (var2 != null) {
            var2.put(var0, var1);
         } else {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
         }
      } else {
         throw new IllegalArgumentException("key parameter cannot be null");
      }
   }

   public static MDC.MDCCloseable putCloseable(String var0, String var1) throws IllegalArgumentException {
      put(var0, var1);
      return new MDC.MDCCloseable(var0);
   }

   public static void remove(String var0) throws IllegalArgumentException {
      if (var0 != null) {
         MDCAdapter var1 = mdcAdapter;
         if (var1 != null) {
            var1.remove(var0);
         } else {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
         }
      } else {
         throw new IllegalArgumentException("key parameter cannot be null");
      }
   }

   public static void setContextMap(Map<String, String> var0) {
      MDCAdapter var1 = mdcAdapter;
      if (var1 != null) {
         var1.setContextMap(var0);
      } else {
         throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
      }
   }

   public static class MDCCloseable implements Closeable {
      private final String key;

      private MDCCloseable(String var1) {
         this.key = var1;
      }

      @Override
      public void close() {
         MDC.remove(this.key);
      }
   }
}
