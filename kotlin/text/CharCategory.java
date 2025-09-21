package kotlin.text

enum class CharCategory {
   @JvmStatic
   COMBINING_SPACING_MARK(8, "Mc"),
   @JvmStatic
   CONNECTOR_PUNCTUATION(23, "Pc"),
   @JvmStatic
   CONTROL(15, "Cc"),
   @JvmStatic
   CURRENCY_SYMBOL(26, "Sc"),
   @JvmStatic
   DASH_PUNCTUATION(20, "Pd"),
   @JvmStatic
   DECIMAL_DIGIT_NUMBER(9, "Nd"),
   @JvmStatic
   ENCLOSING_MARK(7, "Me"),
   @JvmStatic
   END_PUNCTUATION(22, "Pe"),
   @JvmStatic
   FINAL_QUOTE_PUNCTUATION(30, "Pf"),
   @JvmStatic
   FORMAT(16, "Cf"),
   @JvmStatic
   INITIAL_QUOTE_PUNCTUATION(29, "Pi"),
   @JvmStatic
   LETTER_NUMBER(10, "Nl"),
   @JvmStatic
   LINE_SEPARATOR(13, "Zl"),
   @JvmStatic
   LOWERCASE_LETTER(2, "Ll"),
   @JvmStatic
   MATH_SYMBOL(25, "Sm"),
   @JvmStatic
   MODIFIER_LETTER(4, "Lm"),
   @JvmStatic
   MODIFIER_SYMBOL(27, "Sk"),
   @JvmStatic
   NON_SPACING_MARK(6, "Mn"),
   @JvmStatic
   OTHER_LETTER(5, "Lo"),
   @JvmStatic
   OTHER_NUMBER(11, "No"),
   @JvmStatic
   OTHER_PUNCTUATION(24, "Po"),
   @JvmStatic
   OTHER_SYMBOL(28, "So"),
   @JvmStatic
   PARAGRAPH_SEPARATOR(14, "Zp"),
   @JvmStatic
   PRIVATE_USE(18, "Co"),
   @JvmStatic
   SPACE_SEPARATOR(12, "Zs"),
   @JvmStatic
   START_PUNCTUATION(21, "Ps"),
   @JvmStatic
   SURROGATE(19, "Cs"),
   @JvmStatic
   TITLECASE_LETTER(3, "Lt"),
   @JvmStatic
   UNASSIGNED(0, "Cn"),
   @JvmStatic
   UPPERCASE_LETTER(1, "Lu");

   @JvmStatic
   private CharCategory[] $VALUES = $values();
   @JvmStatic
   public CharCategory.Companion Companion = new CharCategory.Companion(null);

   public final val code: String
   public final val value: Int

   init {
      this.value = var3;
      this.code = var4;
   }

   public operator fun contains(char: Char): Boolean {
      var var2: Boolean;
      if (Character.getType(var1) == this.value) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   companion object Companion private constructor() {
      public fun valueOf(category: Int): CharCategory {
         var var2: CharCategory;
         if (new IntRange(0, 16).contains(var1)) {
            var2 = CharCategory.values()[var1];
         } else {
            if (!new IntRange(18, 30).contains(var1)) {
               var var3: StringBuilder = new StringBuilder();
               var3.append("Category #");
               var3.append(var1);
               var3.append(" is not defined.");
               throw new IllegalArgumentException(var3.toString());
            }

            var2 = CharCategory.values()[var1 - 1];
         }

         return var2;
      }
   }
}
