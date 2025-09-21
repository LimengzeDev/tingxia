package kotlin.contracts

enum class InvocationKind {
   @JvmStatic
   AT_LEAST_ONCE,
   @JvmStatic
   AT_MOST_ONCE,
   @JvmStatic
   EXACTLY_ONCE,
   @JvmStatic
   UNKNOWN;
   @JvmStatic
   private InvocationKind[] $VALUES = $values();

}
