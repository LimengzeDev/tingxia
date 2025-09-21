package kotlin.annotation

enum class AnnotationTarget {
   @JvmStatic
   ANNOTATION_CLASS,
   @JvmStatic
   CLASS,
   @JvmStatic
   CONSTRUCTOR,
   @JvmStatic
   EXPRESSION,
   @JvmStatic
   FIELD,
   @JvmStatic
   FILE,
   @JvmStatic
   FUNCTION,
   @JvmStatic
   LOCAL_VARIABLE,
   @JvmStatic
   PROPERTY,
   @JvmStatic
   PROPERTY_GETTER,
   @JvmStatic
   PROPERTY_SETTER,
   @JvmStatic
   TYPE,
   @JvmStatic
   TYPEALIAS,
   @JvmStatic
   TYPE_PARAMETER,
   @JvmStatic
   VALUE_PARAMETER;
   @JvmStatic
   private AnnotationTarget[] $VALUES = $values();

}
