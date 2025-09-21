package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

public enum AnnotationUseSiteTarget {
   CONSTRUCTOR_PARAMETER("param"),
   FIELD(null, 1, null),
   FILE(null, 1, null),
   PROPERTY(null, 1, null),
   PROPERTY_DELEGATE_FIELD("delegate"),
   PROPERTY_GETTER("get"),
   PROPERTY_SETTER("set"),
   RECEIVER(null, 1, null),
   SETTER_PARAMETER("setparam");

   private static final AnnotationUseSiteTarget[] $VALUES = $values();
   private final String renderName;

   private AnnotationUseSiteTarget(String var3) {
      var1 = var3;
      if (var3 == null) {
         var1 = CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(this.name());
      }

      this.renderName = var1;
   }

   public final String getRenderName() {
      return this.renderName;
   }
}
