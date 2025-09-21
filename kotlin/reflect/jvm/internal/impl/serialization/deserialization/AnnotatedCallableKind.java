package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

public enum AnnotatedCallableKind {
   FUNCTION,
   PROPERTY,
   PROPERTY_GETTER,
   PROPERTY_SETTER;
   private static final AnnotatedCallableKind[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      AnnotatedCallableKind var0 = new AnnotatedCallableKind();
      FUNCTION = var0;
      AnnotatedCallableKind var3 = new AnnotatedCallableKind();
      PROPERTY = var3;
      AnnotatedCallableKind var2 = new AnnotatedCallableKind();
      PROPERTY_GETTER = var2;
      AnnotatedCallableKind var1 = new AnnotatedCallableKind();
      PROPERTY_SETTER = var1;
      $VALUES = new AnnotatedCallableKind[]{var0, var3, var2, var1};
   }
}
