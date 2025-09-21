package kotlin.reflect.jvm.internal.impl.name;

public class SpecialNames {
   public static final Name ANONYMOUS_FUNCTION = Name.special("<anonymous>");
   public static final Name DEFAULT_NAME_FOR_COMPANION_OBJECT = Name.identifier("Companion");
   public static final Name NO_NAME_PROVIDED = Name.special("<no name provided>");
   public static final Name ROOT_PACKAGE = Name.special("<root package>");
   public static final Name SAFE_IDENTIFIER_FOR_NO_NAME = Name.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");

   public static boolean isSafeIdentifier(Name var0) {
      boolean var1 = true;
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      if (var0.asString().isEmpty() || var0.isSpecial()) {
         var1 = false;
      }

      return var1;
   }

   public static Name safeIdentifier(Name var0) {
      if (var0 == null || var0.isSpecial()) {
         var0 = SAFE_IDENTIFIER_FOR_NO_NAME;
      }

      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return var0;
   }
}
