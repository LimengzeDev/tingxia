package kotlin.coroutines.intrinsics

internal enum class CoroutineSingletons {
   @JvmStatic
   COROUTINE_SUSPENDED,
   @JvmStatic
   RESUMED,
   @JvmStatic
   UNDECIDED;
   @JvmStatic
   private CoroutineSingletons[] $VALUES = $values();

}
