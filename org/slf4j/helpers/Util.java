package org.slf4j.helpers;

import java.io.PrintStream;

public final class Util {
   private static Util.ClassContextSecurityManager SECURITY_MANAGER;
   private static boolean SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED;

   private Util() {
   }

   public static Class<?> getCallingClass() {
      Util.ClassContextSecurityManager var1 = getSecurityManager();
      if (var1 == null) {
         return null;
      } else {
         Class[] var2 = var1.getClassContext();
         String var4 = Util.class.getName();
         int var0 = 0;

         while (var0 < var2.length && !var4.equals(var2[var0].getName())) {
            var0++;
         }

         if (var0 < var2.length) {
            var0 += 2;
            if (var0 < var2.length) {
               return var2[var0];
            }
         }

         throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
      }
   }

   private static Util.ClassContextSecurityManager getSecurityManager() {
      Util.ClassContextSecurityManager var0 = SECURITY_MANAGER;
      if (var0 != null) {
         return var0;
      } else if (SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED) {
         return null;
      } else {
         var0 = safeCreateSecurityManager();
         SECURITY_MANAGER = var0;
         SECURITY_MANAGER_CREATION_ALREADY_ATTEMPTED = true;
         return var0;
      }
   }

   public static final void report(String var0) {
      PrintStream var2 = System.err;
      StringBuilder var1 = new StringBuilder();
      var1.append("SLF4J: ");
      var1.append(var0);
      var2.println(var1.toString());
   }

   public static final void report(String var0, Throwable var1) {
      System.err.println(var0);
      System.err.println("Reported exception:");
      var1.printStackTrace();
   }

   private static Util.ClassContextSecurityManager safeCreateSecurityManager() {
      try {
         return new Util.ClassContextSecurityManager();
      } catch (SecurityException var1) {
         return null;
      }
   }

   public static boolean safeGetBooleanSystemProperty(String var0) {
      var0 = safeGetSystemProperty(var0);
      return var0 == null ? false : var0.equalsIgnoreCase("true");
   }

   public static String safeGetSystemProperty(String var0) {
      if (var0 != null) {
         Object var1 = null;

         try {
            var0 = System.getProperty(var0);
         } catch (SecurityException var2) {
            var0 = (String)var1;
         }

         return var0;
      } else {
         throw new IllegalArgumentException("null input");
      }
   }

   private static final class ClassContextSecurityManager extends SecurityManager {
      private ClassContextSecurityManager() {
      }

      @Override
      protected Class<?>[] getClassContext() {
         return super.getClassContext();
      }
   }
}
