package kotlin.io.path

import java.nio.file.FileVisitResult
import java.nio.file.FileVisitor
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.SimpleFileVisitor
import java.nio.file.attribute.BasicFileAttributes

private class DirectoryEntriesReader(followLinks: Boolean) : SimpleFileVisitor<Path> {
   private final var directoryNode: PathNode?
   private final var entries: ArrayDeque<PathNode>
   public final val followLinks: Boolean

   init {
      this.followLinks = var1;
      this.entries = new ArrayDeque<>();
   }

   public open fun preVisitDirectory(dir: Path, attrs: BasicFileAttributes): FileVisitResult {
      this.entries.add(new PathNode(var1, var2.fileKey(), this.directoryNode));
      var var4: FileVisitResult = super.preVisitDirectory(var1, var2);
      return var4;
   }

   public fun readEntries(directoryNode: PathNode): List<PathNode> {
      this.directoryNode = var1;
      Files.walkFileTree(var1.getPath(), LinkFollowing.INSTANCE.toVisitOptions(this.followLinks), 1, this as FileVisitor<? super Path>);
      this.entries.removeFirst();
      var var2: ArrayDeque = this.entries;
      this.entries = new ArrayDeque<>();
      return var2;
   }

   public open fun visitFile(file: Path, attrs: BasicFileAttributes): FileVisitResult {
      this.entries.add(new PathNode(var1, null, this.directoryNode));
      var var4: FileVisitResult = super.visitFile(var1, var2);
      return var4;
   }
}
