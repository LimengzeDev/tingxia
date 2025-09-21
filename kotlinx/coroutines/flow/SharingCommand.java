package kotlinx.coroutines.flow

enum class SharingCommand {
   @JvmStatic
   START,
   @JvmStatic
   STOP,
   @JvmStatic
   STOP_AND_RESET_REPLAY_CACHE;
   @JvmStatic
   private SharingCommand[] $VALUES = $values();

}
