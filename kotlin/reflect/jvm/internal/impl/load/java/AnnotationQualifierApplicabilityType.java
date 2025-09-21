package kotlin.reflect.jvm.internal.impl.load.java;

public enum AnnotationQualifierApplicabilityType {
   FIELD("FIELD"),
   METHOD_RETURN_TYPE("METHOD"),
   TYPE_PARAMETER("TYPE_PARAMETER"),
   TYPE_PARAMETER_BOUNDS("TYPE_USE"),
   TYPE_USE("TYPE_USE"),
   VALUE_PARAMETER("PARAMETER");

   private static final AnnotationQualifierApplicabilityType[] $VALUES = $values();
   private final String javaTarget;

   private AnnotationQualifierApplicabilityType(String var3) {
      this.javaTarget = var3;
   }

   public final String getJavaTarget() {
      return this.javaTarget;
   }
}
