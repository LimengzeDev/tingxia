package kotlin.text

enum class CharDirectionality {
   @JvmStatic
   ARABIC_NUMBER(6),
   @JvmStatic
   BOUNDARY_NEUTRAL(9),
   @JvmStatic
   COMMON_NUMBER_SEPARATOR(7),
   @JvmStatic
   EUROPEAN_NUMBER(3),
   @JvmStatic
   EUROPEAN_NUMBER_SEPARATOR(4),
   @JvmStatic
   EUROPEAN_NUMBER_TERMINATOR(5),
   @JvmStatic
   LEFT_TO_RIGHT(0),
   @JvmStatic
   LEFT_TO_RIGHT_EMBEDDING(14),
   @JvmStatic
   LEFT_TO_RIGHT_OVERRIDE(15),
   @JvmStatic
   NONSPACING_MARK(8),
   @JvmStatic
   OTHER_NEUTRALS(13),
   @JvmStatic
   PARAGRAPH_SEPARATOR(10),
   @JvmStatic
   POP_DIRECTIONAL_FORMAT(18),
   @JvmStatic
   RIGHT_TO_LEFT(1),
   @JvmStatic
   RIGHT_TO_LEFT_ARABIC(2),
   @JvmStatic
   RIGHT_TO_LEFT_EMBEDDING(16),
   @JvmStatic
   RIGHT_TO_LEFT_OVERRIDE(17),
   @JvmStatic
   SEGMENT_SEPARATOR(11),
   @JvmStatic
   UNDEFINED(-1),
   @JvmStatic
   WHITESPACE(12);

   @JvmStatic
   private CharDirectionality[] $VALUES = $values();
   @JvmStatic
   public CharDirectionality.Companion Companion = new CharDirectionality.Companion(null);
   @JvmStatic
   private Lazy<java.util.Map<Integer, CharDirectionality>> directionalityMap$delegate = LazyKt.lazy(<unrepresentable>.INSTANCE);

   public final val value: Int

   init {
      this.value = var3;
   }

   companion object Companion private constructor() {
      private final val directionalityMap: Map<Int, CharDirectionality>
         private final get() {
            return CharDirectionality.access$getDirectionalityMap$delegate$cp().getValue() as java.util.Map<Integer, CharDirectionality>;
         }



      public fun valueOf(directionality: Int): CharDirectionality {
         var var2: CharDirectionality = this.getDirectionalityMap().get(var1);
         if (var2 != null) {
            return var2;
         } else {
            var var3: StringBuilder = new StringBuilder();
            var3.append("Directionality #");
            var3.append(var1);
            var3.append(" is not defined.");
            throw new IllegalArgumentException(var3.toString());
         }
      }
   }
}
