package org.slf4j;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.SubstituteLoggingEvent;
import org.slf4j.helpers.NOPLoggerFactory;
import org.slf4j.helpers.SubstituteLogger;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticLoggerBinder;

public final class LoggerFactory {
   private static final String[] API_COMPATIBILITY_LIST = new String[]{"1.6", "1.7"};
   static final String CODES_PREFIX = "http://www.slf4j.org/codes.html";
   static boolean DETECT_LOGGER_NAME_MISMATCH = Util.safeGetBooleanSystemProperty("slf4j.detectLoggerNameMismatch");
   static final String DETECT_LOGGER_NAME_MISMATCH_PROPERTY = "slf4j.detectLoggerNameMismatch";
   static final int FAILED_INITIALIZATION = 2;
   static volatile int INITIALIZATION_STATE;
   static final String JAVA_VENDOR_PROPERTY = "java.vendor.url";
   static final String LOGGER_NAME_MISMATCH_URL = "http://www.slf4j.org/codes.html#loggerNameMismatch";
   static final String MULTIPLE_BINDINGS_URL = "http://www.slf4j.org/codes.html#multiple_bindings";
   static NOPLoggerFactory NOP_FALLBACK_FACTORY = new NOPLoggerFactory();
   static final int NOP_FALLBACK_INITIALIZATION = 4;
   static final String NO_STATICLOGGERBINDER_URL = "http://www.slf4j.org/codes.html#StaticLoggerBinder";
   static final String NULL_LF_URL = "http://www.slf4j.org/codes.html#null_LF";
   static final int ONGOING_INITIALIZATION = 1;
   static final String REPLAY_URL = "http://www.slf4j.org/codes.html#replay";
   private static String STATIC_LOGGER_BINDER_PATH = "org/slf4j/impl/StaticLoggerBinder.class";
   static final String SUBSTITUTE_LOGGER_URL = "http://www.slf4j.org/codes.html#substituteLogger";
   static SubstituteLoggerFactory SUBST_FACTORY = new SubstituteLoggerFactory();
   static final int SUCCESSFUL_INITIALIZATION = 3;
   static final int UNINITIALIZED = 0;
   static final String UNSUCCESSFUL_INIT_MSG = "org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit";
   static final String UNSUCCESSFUL_INIT_URL = "http://www.slf4j.org/codes.html#unsuccessfulInit";
   static final String VERSION_MISMATCH = "http://www.slf4j.org/codes.html#version_mismatch";

   private LoggerFactory() {
   }

   private static final void bind() {
      Set var0 = null;

      try {
         if (!isAndroid()) {
            var0 = findPossibleStaticLoggerBinderPathSet();
            reportMultipleBindingAmbiguity(var0);
         }

         StaticLoggerBinder.getSingleton();
         INITIALIZATION_STATE = 3;
         reportActualBinding(var0);
         fixSubstituteLoggers();
         replayEvents();
         SUBST_FACTORY.clear();
      } catch (NoClassDefFoundError var2) {
         if (!messageContainsOrgSlf4jImplStaticLoggerBinder(var2.getMessage())) {
            failedBinding(var2);
            throw var2;
         }

         INITIALIZATION_STATE = 4;
         Util.report("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
         Util.report("Defaulting to no-operation (NOP) logger implementation");
         Util.report("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
      } catch (NoSuchMethodError var3) {
         String var5 = var3.getMessage();
         if (var5 != null && var5.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
            INITIALIZATION_STATE = 2;
            Util.report("slf4j-api 1.6.x (or later) is incompatible with this binding.");
            Util.report("Your binding is version 1.5.5 or earlier.");
            Util.report("Upgrade your binding to version 1.6.x.");
         }

         throw var3;
      } catch (Exception var4) {
         failedBinding(var4);
         throw new IllegalStateException("Unexpected initialization failure", var4);
      }
   }

   private static void emitReplayOrSubstituionWarning(SubstituteLoggingEvent var0, int var1) {
      if (var0.getLogger().isDelegateEventAware()) {
         emitReplayWarning(var1);
      } else if (!var0.getLogger().isDelegateNOP()) {
         emitSubstitutionWarning();
      }
   }

   private static void emitReplayWarning(int var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("A number (");
      var1.append(var0);
      var1.append(") of logging calls during the initialization phase have been intercepted and are");
      Util.report(var1.toString());
      Util.report("now being replayed. These are subject to the filtering rules of the underlying logging system.");
      Util.report("See also http://www.slf4j.org/codes.html#replay");
   }

   private static void emitSubstitutionWarning() {
      Util.report("The following set of substitute loggers may have been accessed");
      Util.report("during the initialization phase. Logging calls during this");
      Util.report("phase were not honored. However, subsequent logging calls to these");
      Util.report("loggers will work as normally expected.");
      Util.report("See also http://www.slf4j.org/codes.html#substituteLogger");
   }

   static void failedBinding(Throwable var0) {
      INITIALIZATION_STATE = 2;
      Util.report("Failed to instantiate SLF4J LoggerFactory", var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static Set<URL> findPossibleStaticLoggerBinderPathSet() {
      LinkedHashSet var1 = new LinkedHashSet();

      IOException var10000;
      label44: {
         ClassLoader var0;
         try {
            var0 = LoggerFactory.class.getClassLoader();
         } catch (IOException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label44;
         }

         Enumeration var6;
         if (var0 == null) {
            try {
               var6 = ClassLoader.getSystemResources(STATIC_LOGGER_BINDER_PATH);
            } catch (IOException var4) {
               var10000 = var4;
               boolean var8 = false;
               break label44;
            }
         } else {
            try {
               var6 = var0.getResources(STATIC_LOGGER_BINDER_PATH);
            } catch (IOException var3) {
               var10000 = var3;
               boolean var9 = false;
               break label44;
            }
         }

         while (true) {
            try {
               if (!var6.hasMoreElements()) {
                  return var1;
               }

               var1.add((URL)var6.nextElement());
            } catch (IOException var2) {
               var10000 = var2;
               boolean var10 = false;
               break;
            }
         }
      }

      IOException var7 = var10000;
      Util.report("Error getting resources from path", var7);
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void fixSubstituteLoggers() {
      SubstituteLoggerFactory var0 = SUBST_FACTORY;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var1;
         try {
            SUBST_FACTORY.postInitialization();
            var1 = SUBST_FACTORY.getLoggers().iterator();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var1.hasNext()) {
                  SubstituteLogger var2 = (SubstituteLogger)var1.next();
                  var2.setDelegate(getLogger(var2.getName()));
                  continue;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var24 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ILoggerFactory getILoggerFactory() {
      label142:
      if (INITIALIZATION_STATE == 0) {
         Class<LoggerFactory> var2 = LoggerFactory.class;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label151: {
            try {
               if (INITIALIZATION_STATE == 0) {
                  INITIALIZATION_STATE = 1;
                  performInitialization();
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label151;
            }

            label148:
            try {
               // $VF: monitorexit
               break label142;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var15 = false;
               break label148;
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               continue;
            }
         }
      }

      int var0 = INITIALIZATION_STATE;
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               if (var0 == 4) {
                  return NOP_FALLBACK_FACTORY;
               } else {
                  throw new IllegalStateException("Unreachable code");
               }
            } else {
               return StaticLoggerBinder.getSingleton().getLoggerFactory();
            }
         } else {
            throw new IllegalStateException(
               "org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit"
            );
         }
      } else {
         return SUBST_FACTORY;
      }
   }

   public static Logger getLogger(Class<?> var0) {
      Logger var2 = getLogger(var0.getName());
      if (DETECT_LOGGER_NAME_MISMATCH) {
         Class var1 = Util.getCallingClass();
         if (var1 != null && nonMatchingClasses(var0, var1)) {
            Util.report(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", var2.getName(), var1.getName()));
            Util.report("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
         }
      }

      return var2;
   }

   public static Logger getLogger(String var0) {
      return getILoggerFactory().getLogger(var0);
   }

   private static boolean isAmbiguousStaticLoggerBinderPathSet(Set<URL> var0) {
      int var1 = var0.size();
      boolean var2 = true;
      if (var1 <= 1) {
         var2 = false;
      }

      return var2;
   }

   private static boolean isAndroid() {
      String var0 = Util.safeGetSystemProperty("java.vendor.url");
      return var0 == null ? false : var0.toLowerCase().contains("android");
   }

   private static boolean messageContainsOrgSlf4jImplStaticLoggerBinder(String var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0.contains("org/slf4j/impl/StaticLoggerBinder") ? true : var0.contains("org.slf4j.impl.StaticLoggerBinder");
      }
   }

   private static boolean nonMatchingClasses(Class<?> var0, Class<?> var1) {
      return var1.isAssignableFrom(var0) ^ true;
   }

   private static final void performInitialization() {
      bind();
      if (INITIALIZATION_STATE == 3) {
         versionSanityCheck();
      }
   }

   private static void replayEvents() {
      LinkedBlockingQueue var5 = SUBST_FACTORY.getEventQueue();
      int var1 = var5.size();
      ArrayList var3 = new ArrayList(128);
      int var0 = 0;

      while (var5.drainTo(var3, 128) != 0) {
         for (SubstituteLoggingEvent var2 : var3) {
            replaySingleEvent(var2);
            if (var0 == 0) {
               emitReplayOrSubstituionWarning(var2, var1);
            }

            var0++;
         }

         var3.clear();
      }
   }

   private static void replaySingleEvent(SubstituteLoggingEvent var0) {
      if (var0 != null) {
         SubstituteLogger var1 = var0.getLogger();
         String var2 = var1.getName();
         if (!var1.isDelegateNull()) {
            if (!var1.isDelegateNOP()) {
               if (var1.isDelegateEventAware()) {
                  var1.log(var0);
               } else {
                  Util.report(var2);
               }
            }
         } else {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
         }
      }
   }

   private static void reportActualBinding(Set<URL> var0) {
      if (var0 != null && isAmbiguousStaticLoggerBinderPathSet(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Actual binding is of type [");
         var1.append(StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr());
         var1.append("]");
         Util.report(var1.toString());
      }
   }

   private static void reportMultipleBindingAmbiguity(Set<URL> var0) {
      if (isAmbiguousStaticLoggerBinderPathSet(var0)) {
         Util.report("Class path contains multiple SLF4J bindings.");

         for (URL var2 : var0) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Found binding in [");
            var1.append(var2);
            var1.append("]");
            Util.report(var1.toString());
         }

         Util.report("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
      }
   }

   static void reset() {
      INITIALIZATION_STATE = 0;
   }

   private static final void versionSanityCheck() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/slf4j/impl/StaticLoggerBinder.REQUESTED_API_VERSION Ljava/lang/String;
      // 03: astore 3
      // 04: getstatic org/slf4j/LoggerFactory.API_COMPATIBILITY_LIST [Ljava/lang/String;
      // 07: astore 4
      // 09: aload 4
      // 0b: arraylength
      // 0c: istore 2
      // 0d: bipush 0
      // 0e: istore 0
      // 0f: bipush 0
      // 10: istore 1
      // 11: iload 0
      // 12: iload 2
      // 13: if_icmpge 29
      // 16: aload 3
      // 17: aload 4
      // 19: iload 0
      // 1a: aaload
      // 1b: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 1e: ifeq 23
      // 21: bipush 1
      // 22: istore 1
      // 23: iinc 0 1
      // 26: goto 11
      // 29: iload 1
      // 2a: ifne 78
      // 2d: new java/lang/StringBuilder
      // 30: astore 4
      // 32: aload 4
      // 34: invokespecial java/lang/StringBuilder.<init> ()V
      // 37: aload 4
      // 39: ldc_w "The requested version "
      // 3c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3f: pop
      // 40: aload 4
      // 42: aload 3
      // 43: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 46: pop
      // 47: aload 4
      // 49: ldc_w " by your slf4j binding is not compatible with "
      // 4c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4f: pop
      // 50: aload 4
      // 52: getstatic org/slf4j/LoggerFactory.API_COMPATIBILITY_LIST [Ljava/lang/String;
      // 55: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 58: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 5b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5e: pop
      // 5f: aload 4
      // 61: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 64: invokestatic org/slf4j/helpers/Util.report (Ljava/lang/String;)V
      // 67: ldc_w "See http://www.slf4j.org/codes.html#version_mismatch for further details."
      // 6a: invokestatic org/slf4j/helpers/Util.report (Ljava/lang/String;)V
      // 6d: goto 78
      // 70: astore 3
      // 71: ldc_w "Unexpected problem occured during version sanity check"
      // 74: aload 3
      // 75: invokestatic org/slf4j/helpers/Util.report (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 78: return
      // 79: astore 3
      // 7a: goto 78
   }
}
