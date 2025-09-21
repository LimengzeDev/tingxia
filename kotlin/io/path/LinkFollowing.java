package kotlin.io.path

import java.nio.file.FileVisitOption
import java.nio.file.LinkOption

internal object LinkFollowing private constructor() {
   @JvmStatic
   public LinkFollowing INSTANCE = new LinkFollowing();
   @JvmStatic
   private LinkOption[] followLinkOption = new LinkOption[0];
   @JvmStatic
   private LinkOption[] nofollowLinkOption = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};

   private final val followLinkOption: Array<LinkOption>
   private final val followVisitOption: Set<FileVisitOption> = SetsKt.setOf(FileVisitOption.FOLLOW_LINKS)
   private final val nofollowLinkOption: Array<LinkOption>
   private final val nofollowVisitOption: Set<FileVisitOption> = SetsKt.emptySet()


   public fun toLinkOptions(followLinks: Boolean): Array<LinkOption> {
      var var2: Array<LinkOption>;
      if (var1) {
         var2 = followLinkOption;
      } else {
         var2 = nofollowLinkOption;
      }

      return var2;
   }

   public fun toVisitOptions(followLinks: Boolean): Set<FileVisitOption> {
      var var2: java.util.Set;
      if (var1) {
         var2 = followVisitOption;
      } else {
         var2 = nofollowVisitOption;
      }

      return var2;
   }
}
