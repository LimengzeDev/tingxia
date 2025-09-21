package kotlin.io.path

enum class PathWalkOption {
   @JvmStatic
   BREADTH_FIRST,
   @JvmStatic
   FOLLOW_LINKS,
   @JvmStatic
   INCLUDE_DIRECTORIES;
   @JvmStatic
   private PathWalkOption[] $VALUES = $values();

}
