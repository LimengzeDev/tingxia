package kotlin.reflect

interface KParameter : KAnnotatedElement {
   public val index: Int
   public val isOptional: Boolean
   public val isVararg: Boolean
   public val kind: kotlin.reflect.KParameter.Kind
   public val name: String?
   public val type: KType

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }

   enum class Kind {
      @JvmStatic
      EXTENSION_RECEIVER,
      @JvmStatic
      INSTANCE,
      @JvmStatic
      VALUE;
      @JvmStatic
      private KParameter.Kind[] $VALUES = $values();

   }
}
