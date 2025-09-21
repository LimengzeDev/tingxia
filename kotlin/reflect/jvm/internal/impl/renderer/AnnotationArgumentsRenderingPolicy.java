package kotlin.reflect.jvm.internal.impl.renderer;

public enum AnnotationArgumentsRenderingPolicy {
   ALWAYS_PARENTHESIZED(true, true),
   NO_ARGUMENTS(false, false, 3, null),
   UNLESS_EMPTY(true, false, 2, null);

   private static final AnnotationArgumentsRenderingPolicy[] $VALUES = $values();
   private final boolean includeAnnotationArguments;
   private final boolean includeEmptyAnnotationArguments;

   private AnnotationArgumentsRenderingPolicy(boolean var3, boolean var4) {
      this.includeAnnotationArguments = var3;
      this.includeEmptyAnnotationArguments = var4;
   }

   public final boolean getIncludeAnnotationArguments() {
      return this.includeAnnotationArguments;
   }

   public final boolean getIncludeEmptyAnnotationArguments() {
      return this.includeEmptyAnnotationArguments;
   }
}
