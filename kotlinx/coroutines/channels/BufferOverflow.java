package kotlinx.coroutines.channels

enum class BufferOverflow {
   @JvmStatic
   DROP_LATEST,
   @JvmStatic
   DROP_OLDEST,
   @JvmStatic
   SUSPEND;
   @JvmStatic
   private BufferOverflow[] $VALUES = $values();

}
