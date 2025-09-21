package kotlin.io.path

import java.nio.file.Path
import java.nio.file.Paths

private object PathRelativizer private constructor() {
   @JvmStatic
   public PathRelativizer INSTANCE = new PathRelativizer();

   private final val emptyPath: Path = Paths.get("")
   private final val parentPath: Path = Paths.get("..")


   public fun tryRelativeTo(path: Path, base: Path): Path {
      var var5: Path = var2.normalize();
      var2 = var1.normalize();
      var1 = var5.relativize(var2);
      var var4: Int = Math.min(var5.getNameCount(), var2.getNameCount());

      for (int var3 = 0; var3 < var4; var3++) {
         var var6: Path = var5.getName(var3);
         var var7: Path = parentPath;
         if (!(var6 == parentPath)) {
            break;
         }

         if (!(var2.getName(var3) == var7)) {
            throw new IllegalArgumentException("Unable to compute relative path");
         }
      }

      if (!(var2 == var5) && var5 == emptyPath) {
         var1 = var2;
      } else {
         var var10: java.lang.String = var1.toString();
         var var11: java.lang.String = var1.getFileSystem().getSeparator();
         if (StringsKt.endsWith$default(var10, var11, false, 2, null)) {
            var1 = var1.getFileSystem().getPath(StringsKt.dropLast(var10, var1.getFileSystem().getSeparator().length()));
         }
      }

      return var1;
   }
}
