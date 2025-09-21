package kotlin.io.path

import java.io.Closeable
import java.net.URI
import java.nio.file.CopyOption
import java.nio.file.DirectoryStream
import java.nio.file.FileStore
import java.nio.file.FileVisitOption
import java.nio.file.FileVisitor
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.StandardCopyOption
import java.nio.file.attribute.FileAttribute
import java.nio.file.attribute.FileTime
import java.nio.file.attribute.PosixFilePermission
import java.nio.file.attribute.UserPrincipal
import java.util.Arrays
import kotlin.contracts.InvocationKind
import kotlin.jvm.internal.InlineMarker

// $VF: Class flags could not be determined
internal class PathsKt__PathUtilsKt : PathsKt__PathRecursiveFunctionsKt {
   public final val extension: String
      public final get() {
         var var2: Path = var0.getFileName();
         var var3: java.lang.String = "";
         if (var2 != null) {
            var var4: java.lang.String = var2.toString();
            var3 = "";
            if (var4 != null) {
               var3 = StringsKt.substringAfterLast(var4, '.', "");
               if (var3 == null) {
                  var3 = "";
               }
            }
         }

         return var3;
      }

   public final val invariantSeparatorsPath: String
      public final inline get() {
         return PathsKt.getInvariantSeparatorsPathString(var0);
      }

   public final val invariantSeparatorsPathString: String
      public final get() {
         var var1: java.lang.String = var0.getFileSystem().getSeparator();
         var var3: java.lang.String;
         if (!(var1 == "/")) {
            var var2: java.lang.String = var0.toString();
            var3 = StringsKt.replace$default(var2, var1, "/", false, 4, null);
         } else {
            var3 = var0.toString();
         }

         return var3;
      }

   public final val name: String
      public final get() {
         var0 = var0.getFileName();
         var var3: java.lang.String;
         if (var0 != null) {
            var3 = var0.toString();
         } else {
            var3 = null;
         }

         var var1: java.lang.String = var3;
         if (var3 == null) {
            var1 = "";
         }

         return var1;
      }

   public final val nameWithoutExtension: String
      public final get() {
         var0 = var0.getFileName();
         if (var0 != null) {
            var var3: java.lang.String = var0.toString();
            if (var3 != null) {
               var var1: java.lang.String = StringsKt.substringBeforeLast$default(var3, ".", null, 2, null);
               if (var1 != null) {
                  return var1;
               }
            }
         }

         return "";
      }

   public final val pathString: String
      public final inline get() {
         return var0.toString();
      }


   open fun PathsKt__PathUtilsKt() {
   }

   @JvmStatic
   public inline fun Path(path: String): Path {
      var var1: Path = Paths.get(var0);
      return var1;
   }

   @JvmStatic
   public inline fun Path(base: String, vararg subpaths: String): Path {
      var var2: Path = Paths.get(var0, Arrays.copyOf(var1, var1.length));
      return var2;
   }

   @JvmStatic
   public inline fun Path.absolute(): Path {
      var0 = var0.toAbsolutePath();
      return var0;
   }

   @JvmStatic
   public inline fun Path.absolutePathString(): String {
      return var0.toAbsolutePath().toString();
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.copyTo(target: Path, overwrite: Boolean): Path {
      var var3: Array<CopyOption>;
      if (var2) {
         var3 = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING};
      } else {
         var3 = new CopyOption[0];
      }

      var0 = Files.copy(var0, var1, Arrays.copyOf(var3, var3.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.copyTo(target: Path, vararg options: CopyOption): Path {
      var0 = Files.copy(var0, var1, Arrays.copyOf(var2, var2.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.createDirectories(vararg attributes: FileAttribute<*>): Path {
      var0 = Files.createDirectories(var0, Arrays.copyOf(var1, var1.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.createDirectory(vararg attributes: FileAttribute<*>): Path {
      var0 = Files.createDirectory(var0, Arrays.copyOf(var1, var1.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.createFile(vararg attributes: FileAttribute<*>): Path {
      var0 = Files.createFile(var0, Arrays.copyOf(var1, var1.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.createLinkPointingTo(target: Path): Path {
      var0 = Files.createLink(var0, var1);
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.createSymbolicLinkPointingTo(target: Path, vararg attributes: FileAttribute<*>): Path {
      var0 = Files.createSymbolicLink(var0, var1, Arrays.copyOf(var2, var2.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun createTempDirectory(prefix: String?, vararg attributes: FileAttribute<*>): Path {
      var var2: Path = Files.createTempDirectory(var0, Arrays.copyOf(var1, var1.length));
      return var2;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun createTempDirectory(directory: Path?, prefix: String?, vararg attributes: FileAttribute<*>): Path {
      if (var0 != null) {
         var0 = Files.createTempDirectory(var0, var1, Arrays.copyOf(var2, var2.length));
      } else {
         var0 = Files.createTempDirectory(var1, Arrays.copyOf(var2, var2.length));
      }

      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun createTempFile(prefix: String?, suffix: String?, vararg attributes: FileAttribute<*>): Path {
      var var3: Path = Files.createTempFile(var0, var1, Arrays.copyOf(var2, var2.length));
      return var3;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun createTempFile(directory: Path?, prefix: String?, suffix: String?, vararg attributes: FileAttribute<*>): Path {
      if (var0 != null) {
         var0 = Files.createTempFile(var0, var1, var2, Arrays.copyOf(var3, var3.length));
      } else {
         var0 = Files.createTempFile(var1, var2, Arrays.copyOf(var3, var3.length));
      }

      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.deleteExisting() {
      Files.delete(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.deleteIfExists(): Boolean {
      return Files.deleteIfExists(var0);
   }

   @JvmStatic
   public inline operator fun Path.div(other: String): Path {
      var0 = var0.resolve(var1);
      return var0;
   }

   @JvmStatic
   public inline operator fun Path.div(other: Path): Path {
      var0 = var0.resolve(var1);
      return var0;
   }

   @JvmStatic
   public inline fun Path.exists(vararg options: LinkOption): Boolean {
      return Files.exists(var0, Arrays.copyOf(var1, var1.length));
   }

   @JvmStatic
   internal fun fileAttributeViewNotAvailable(path: Path, attributeViewClass: Class<*>): Nothing {
      var var2: StringBuilder = new StringBuilder();
      var2.append("The desired attribute view type ");
      var2.append(var1);
      var2.append(" is not available for the file ");
      var2.append(var0);
      var2.append('.');
      throw new UnsupportedOperationException(var2.toString());
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.fileSize(): Long {
      return Files.size(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.fileStore(): FileStore {
      var var1: FileStore = Files.getFileStore(var0);
      return var1;
   }

   @JvmStatic
   public fun fileVisitor(builderAction: (FileVisitorBuilder) -> Unit): FileVisitor<Path> {
      contract {
         callsInPlace(builderAction, InvocationKind.EXACTLY_ONCE)
      }

      var var1: FileVisitorBuilderImpl = new FileVisitorBuilderImpl();
      var0.invoke(var1);
      return var1.build();
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.forEachDirectoryEntry(glob: String, action: (Path) -> Unit) {
      label42: {
         var var23: Closeable = Files.newDirectoryStream(var0, var1);

         label43: {
            var var10000: java.lang.Throwable;
            label38: {
               try {
                  var var24: DirectoryStream = var23 as DirectoryStream;
                  var25 = var24.iterator();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label38;
               }

               while (true) {
                  try {
                     if (var25.hasNext()) {
                        var2.invoke(var25.next());
                        continue;
                     }
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break;
                  }

                  try {
                     break label43;
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break;
                  }
               }
            }

            var var27: java.lang.Throwable = var10000;

            try {
               throw var27;
            } catch (java.lang.Throwable var3) {
               InlineMarker.finallyStart(1);
               CloseableKt.closeFinally(var23, var10000);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         CloseableKt.closeFinally(var23, null);
         InlineMarker.finallyEnd(1);
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.getAttribute(attribute: String, vararg options: LinkOption): Any? {
      return Files.getAttribute(var0, var1, Arrays.copyOf(var2, var2.length));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.getLastModifiedTime(vararg options: LinkOption): FileTime {
      var var2: FileTime = Files.getLastModifiedTime(var0, Arrays.copyOf(var1, var1.length));
      return var2;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.getOwner(vararg options: LinkOption): UserPrincipal? {
      return Files.getOwner(var0, Arrays.copyOf(var1, var1.length));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.getPosixFilePermissions(vararg options: LinkOption): Set<PosixFilePermission> {
      var var2: java.util.Set = Files.getPosixFilePermissions(var0, Arrays.copyOf(var1, var1.length));
      return var2;
   }

   @JvmStatic
   public inline fun Path.isDirectory(vararg options: LinkOption): Boolean {
      return Files.isDirectory(var0, Arrays.copyOf(var1, var1.length));
   }

   @JvmStatic
   public inline fun Path.isExecutable(): Boolean {
      return Files.isExecutable(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.isHidden(): Boolean {
      return Files.isHidden(var0);
   }

   @JvmStatic
   public inline fun Path.isReadable(): Boolean {
      return Files.isReadable(var0);
   }

   @JvmStatic
   public inline fun Path.isRegularFile(vararg options: LinkOption): Boolean {
      return Files.isRegularFile(var0, Arrays.copyOf(var1, var1.length));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.isSameFileAs(other: Path): Boolean {
      return Files.isSameFile(var0, var1);
   }

   @JvmStatic
   public inline fun Path.isSymbolicLink(): Boolean {
      return Files.isSymbolicLink(var0);
   }

   @JvmStatic
   public inline fun Path.isWritable(): Boolean {
      return Files.isWritable(var0);
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public fun Path.listDirectoryEntries(glob: String): List<Path> {
      label18: {
         var var9: Closeable = Files.newDirectoryStream(var0, var1);

         try {
            var var10: DirectoryStream = var9 as DirectoryStream;
            var11 = CollectionsKt.toList(var10);
         } catch (java.lang.Throwable var4) {
            var var2: java.lang.Throwable = var4;

            try {
               throw var2;
            } catch (java.lang.Throwable var3) {
               CloseableKt.closeFinally(var9, var4);
            }
         }

         CloseableKt.closeFinally(var9, null);
         return var11;
      }
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.moveTo(target: Path, overwrite: Boolean): Path {
      var var3: Array<CopyOption>;
      if (var2) {
         var3 = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING};
      } else {
         var3 = new CopyOption[0];
      }

      var0 = Files.move(var0, var1, Arrays.copyOf(var3, var3.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.moveTo(target: Path, vararg options: CopyOption): Path {
      var0 = Files.move(var0, var1, Arrays.copyOf(var2, var2.length));
      return var0;
   }

   @JvmStatic
   public inline fun Path.notExists(vararg options: LinkOption): Boolean {
      return Files.notExists(var0, Arrays.copyOf(var1, var1.length));
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.readAttributes(attributes: String, vararg options: LinkOption): Map<String, Any?> {
      var var3: java.util.Map = Files.readAttributes(var0, var1, Arrays.copyOf(var2, var2.length));
      return var3;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.readSymbolicLink(): Path {
      var0 = Files.readSymbolicLink(var0);
      return var0;
   }

   @JvmStatic
   public fun Path.relativeTo(base: Path): Path {
      try {
         return PathRelativizer.INSTANCE.tryRelativeTo(var0, var1);
      } catch (IllegalArgumentException var4) {
         var var2: StringBuilder = new StringBuilder();
         var2.append(var4.getMessage());
         var2.append("\nthis path: ");
         var2.append(var0);
         var2.append("\nbase path: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString(), var4);
      }
   }

   @JvmStatic
   public fun Path.relativeToOrNull(base: Path): Path? {
      try {
         var0 = PathRelativizer.INSTANCE.tryRelativeTo(var0, var1);
      } catch (IllegalArgumentException var2) {
         var0 = null;
      }

      return var0;
   }

   @JvmStatic
   public fun Path.relativeToOrSelf(base: Path): Path {
      var1 = PathsKt.relativeToOrNull(var0, var1);
      if (var1 != null) {
         var0 = var1;
      }

      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.setAttribute(attribute: String, value: Any?, vararg options: LinkOption): Path {
      var0 = Files.setAttribute(var0, var1, var2, Arrays.copyOf(var3, var3.length));
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.setLastModifiedTime(value: FileTime): Path {
      var0 = Files.setLastModifiedTime(var0, var1);
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.setOwner(value: UserPrincipal): Path {
      var0 = Files.setOwner(var0, var1);
      return var0;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun Path.setPosixFilePermissions(value: Set<PosixFilePermission>): Path {
      var0 = Files.setPosixFilePermissions(var0, var1);
      return var0;
   }

   @JvmStatic
   public inline fun URI.toPath(): Path {
      var var1: Path = Paths.get(var0);
      return var1;
   }

   @Throws(java/io/IOException::class)
   @JvmStatic
   public inline fun <T> Path.useDirectoryEntries(glob: String, block: (Sequence<Path>) -> T): T {
      label18: {
         var var9: Closeable = Files.newDirectoryStream(var0, var1);

         try {
            var var11: DirectoryStream = var9 as DirectoryStream;
            var12 = var2.invoke(CollectionsKt.asSequence(var11));
         } catch (java.lang.Throwable var4) {
            var var10: java.lang.Throwable = var4;

            try {
               throw var10;
            } catch (java.lang.Throwable var3) {
               InlineMarker.finallyStart(1);
               CloseableKt.closeFinally(var9, var4);
               InlineMarker.finallyEnd(1);
            }
         }

         InlineMarker.finallyStart(1);
         CloseableKt.closeFinally(var9, null);
         InlineMarker.finallyEnd(1);
         return (T)var12;
      }
   }

   @JvmStatic
   public fun Path.visitFileTree(maxDepth: Int, followLinks: Boolean, builderAction: (FileVisitorBuilder) -> Unit) {
      contract {
         callsInPlace(builderAction, InvocationKind.EXACTLY_ONCE)
      }

      PathsKt.visitFileTree(var0, PathsKt.fileVisitor(var3), var1, var2);
   }

   @JvmStatic
   public fun Path.visitFileTree(visitor: FileVisitor<Path>, maxDepth: Int, followLinks: Boolean) {
      var var4: java.util.Set;
      if (var3) {
         var4 = SetsKt.setOf(FileVisitOption.FOLLOW_LINKS);
      } else {
         var4 = SetsKt.emptySet();
      }

      Files.walkFileTree(var0, var4, var2, var1);
   }

   @JvmStatic
   public fun Path.walk(vararg options: PathWalkOption): Sequence<Path> {
      return new PathTreeWalk(var0, var1);
   }
}
