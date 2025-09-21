package kotlinx.coroutines.debug

import java.lang.instrument.ClassFileTransformer
import java.lang.instrument.Instrumentation
import java.security.ProtectionDomain
import kotlinx.coroutines.debug.internal.AgentInstallationType
import kotlinx.coroutines.debug.internal.DebugProbesImpl
import sun.misc.Signal

internal object AgentPremain private constructor() {
   @JvmStatic
   public AgentPremain INSTANCE = new AgentPremain();

   private final val enableCreationStackTraces: Boolean

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      var var19: Any;
      label41: {
         var var10000: java.lang.Throwable;
         label45: {
            try {
               var19 = Result.Companion;
               var19 = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label45;
            }

            if (var19 != null) {
               try {
                  var19 = java.lang.Boolean.parseBoolean((java.lang.String)var19);
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label45;
               }
            } else {
               var19 = null;
            }

            label32:
            try {
               var19 = (java.lang.Boolean)Result.constructor-impl(var19);
               break label41;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label32;
            }
         }

         var19 = Result.Companion;
         var19 = (java.lang.Boolean)Result.constructor-impl(ResultKt.createFailure(var10000));
      }

      if (Result.isFailure-impl(var19)) {
         var19 = null;
      }

      var19 = var19;
      var var0: Boolean;
      if (var19 != null) {
         var0 = var19;
      } else {
         var0 = DebugProbesImpl.INSTANCE.getEnableCreationStackTraces$kotlinx_coroutines_core();
      }

      enableCreationStackTraces = var0;
   }


   private fun installSignalHandler() {
      label10:
      try {
         Signal.handle(new Signal("TRAP"), AgentPremain$$ExternalSyntheticLambda0.INSTANCE);
      } catch (java.lang.Throwable var2) {
         ;
      }
   }

   @JvmStatic
   fun `installSignalHandler$lambda$1`(var0: Signal) {
      if (DebugProbesImpl.INSTANCE.isInstalled$kotlinx_coroutines_debug()) {
         DebugProbesImpl.INSTANCE.dumpCoroutines(System.out);
      } else {
         System.out.println("Cannot perform coroutines dump, debug probes are disabled");
      }
   }

   @JvmStatic
   public fun premain(args: String?, instrumentation: Instrumentation) {
      AgentInstallationType.INSTANCE.setInstalledStatically$kotlinx_coroutines_core(true);
      var1.addTransformer(AgentPremain.DebugProbesTransformer.INSTANCE);
      DebugProbesImpl.INSTANCE.setEnableCreationStackTraces$kotlinx_coroutines_core(enableCreationStackTraces);
      DebugProbesImpl.INSTANCE.install$kotlinx_coroutines_core();
      INSTANCE.installSignalHandler();
   }

   internal object DebugProbesTransformer private constructor() : ClassFileTransformer {
      @JvmStatic
      public AgentPremain.DebugProbesTransformer INSTANCE = new AgentPremain.DebugProbesTransformer();


      public override fun transform(
         loader: ClassLoader?,
         className: String,
         classBeingRedefined: Class<*>?,
         protectionDomain: ProtectionDomain,
         classfileBuffer: ByteArray?
      ): ByteArray? {
         if (var1 != null && var2 == "kotlin/coroutines/jvm/internal/DebugProbesKt") {
            AgentInstallationType.INSTANCE.setInstalledStatically$kotlinx_coroutines_core(true);
            return ByteStreamsKt.readBytes(var1.getResourceAsStream("DebugProbesKt.bin"));
         } else {
            return null;
         }
      }
   }
}
