package kotlin.collections

private enum class State {
   @JvmStatic
   Done,
   @JvmStatic
   Failed,
   @JvmStatic
   NotReady,
   @JvmStatic
   Ready;
   @JvmStatic
   private State[] $VALUES = $values();

}
