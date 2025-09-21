package kotlin.reflect.jvm.internal.impl.descriptors;

public enum ClassKind {
   ANNOTATION_CLASS,
   CLASS,
   ENUM_CLASS,
   ENUM_ENTRY,
   INTERFACE,
   OBJECT;
   private static final ClassKind[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ClassKind var3 = new ClassKind();
      CLASS = var3;
      ClassKind var4 = new ClassKind();
      INTERFACE = var4;
      ClassKind var5 = new ClassKind();
      ENUM_CLASS = var5;
      ClassKind var1 = new ClassKind();
      ENUM_ENTRY = var1;
      ClassKind var0 = new ClassKind();
      ANNOTATION_CLASS = var0;
      ClassKind var2 = new ClassKind();
      OBJECT = var2;
      $VALUES = new ClassKind[]{var3, var4, var5, var1, var0, var2};
   }

   public boolean isSingleton() {
      boolean var1;
      if (this != OBJECT && this != ENUM_ENTRY) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
