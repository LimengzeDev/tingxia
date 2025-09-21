package kotlinx.coroutines.debug.internal

internal object AgentInstallationType private constructor() {
   @JvmStatic
   public AgentInstallationType INSTANCE = new AgentInstallationType();

   internal final var isInstalledStatically: Boolean

}
