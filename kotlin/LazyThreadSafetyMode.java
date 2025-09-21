package kotlin

enum class LazyThreadSafetyMode {
   @JvmStatic
   NONE,
   @JvmStatic
   PUBLICATION,
   @JvmStatic
   SYNCHRONIZED;
   @JvmStatic
   private LazyThreadSafetyMode[] $VALUES = $values();

}
