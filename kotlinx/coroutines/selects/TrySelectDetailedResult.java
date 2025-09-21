package kotlinx.coroutines.selects

internal enum class TrySelectDetailedResult {
   @JvmStatic
   ALREADY_SELECTED,
   @JvmStatic
   CANCELLED,
   @JvmStatic
   REREGISTER,
   @JvmStatic
   SUCCESSFUL;
   @JvmStatic
   private TrySelectDetailedResult[] $VALUES = $values();

}
