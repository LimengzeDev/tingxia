package kotlin.text

enum class RegexOption : FlagEnum {
   @JvmStatic
   CANON_EQ(128, 0, 2, null),
   @JvmStatic
   COMMENTS(4, 0, 2, null),
   @JvmStatic
   DOT_MATCHES_ALL(32, 0, 2, null),
   @JvmStatic
   IGNORE_CASE(2, 0, 2, null),
   @JvmStatic
   LITERAL(16, 0, 2, null),
   @JvmStatic
   MULTILINE(8, 0, 2, null),
   @JvmStatic
   UNIX_LINES(1, 0, 2, null);

   @JvmStatic
   private RegexOption[] $VALUES = $values();

   public open val mask: Int
   public open val value: Int

   init {
      this.value = var3;
      this.mask = var4;
   }
}
