package kotlin.annotation

enum class AnnotationRetention {
   @JvmStatic
   BINARY,
   @JvmStatic
   RUNTIME,
   @JvmStatic
   SOURCE;
   @JvmStatic
   private AnnotationRetention[] $VALUES = $values();

}
