package kotlin.internal

internal enum class RequireKotlinVersionKind {
   @JvmStatic
   API_VERSION,
   @JvmStatic
   COMPILER_VERSION,
   @JvmStatic
   LANGUAGE_VERSION;
   @JvmStatic
   private RequireKotlinVersionKind[] $VALUES = $values();

}
