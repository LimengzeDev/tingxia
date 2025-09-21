package kotlin.io.path

enum class CopyActionResult {
   @JvmStatic
   CONTINUE,
   @JvmStatic
   SKIP_SUBTREE,
   @JvmStatic
   TERMINATE;
   @JvmStatic
   private CopyActionResult[] $VALUES = $values();

}
