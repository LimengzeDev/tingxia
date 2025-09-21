package kotlinx.coroutines.channels

enum class TickerMode {
   @JvmStatic
   FIXED_DELAY,
   @JvmStatic
   FIXED_PERIOD;
   @JvmStatic
   private TickerMode[] $VALUES = $values();

}
