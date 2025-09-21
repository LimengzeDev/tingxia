package kotlin.io

import java.io.Closeable
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.util.ArrayList
import kotlin.jvm.functions.Function2

// $VF: Class flags could not be determined
internal class FilesKt__UtilsKt : FilesKt__FileTreeWalkKt {
   public final val extension: String
      public final get() {
         var var1: java.lang.String = var0.getName();
         return StringsKt.substringAfterLast(var1, '.', "");
      }

   public final val invariantSeparatorsPath: String
      public final get() {
         var var2: java.lang.String;
         if (File.separatorChar != '/') {
            var var1: java.lang.String = var0.getPath();
            var2 = StringsKt.replace$default(var1, File.separatorChar, '/', false, 4, null);
         } else {
            var2 = var0.getPath();
         }

         return var2;
      }

   public final val nameWithoutExtension: String
      public final get() {
         var var1: java.lang.String = var0.getName();
         return StringsKt.substringBeforeLast$default(var1, ".", null, 2, null);
      }


   open fun FilesKt__UtilsKt() {
   }

   @JvmStatic
   public fun File.copyRecursively(target: File, overwrite: Boolean, onError: (File, IOException) -> OnErrorAction): Boolean {
      if (!var0.exists()) {
         if (var3.invoke(var0, new NoSuchFileException(var0, null, "The source file doesn't exist.", 2, null)) != OnErrorAction.TERMINATE) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         var var20: java.util.Iterator;
         try {
            var20 = FilesKt.walkTopDown(var0).onFail((new Function2<File, IOException, Unit>(var3) {
               final Function2<File, IOException, OnErrorAction> $onError;

               {
                  super(2);
                  this.$onError = var1;
               }

               public final void invoke(File var1, IOException var2) {
                  if (this.$onError.invoke(var1, var2) === OnErrorAction.TERMINATE) {
                     throw new TerminateException(var1);
                  }
               }
            }) as Function2<? super File, ? super IOException, Unit>).iterator();
         } catch (TerminateException var18) {
            return false;
         }

         while (true) {
            var var21: File;
            try {
               while (true) {
                  if (!var20.hasNext()) {
                     return true;
                  }

                  var21 = var20.next() as File;
                  if (var21.exists()) {
                     break;
                  }

                  if (var3.invoke(var21, new NoSuchFileException(var21, null, "The source file doesn't exist.", 2, null)) === OnErrorAction.TERMINATE) {
                     return false;
                  }
               }
            } catch (TerminateException var13) {
               break;
            }

            var var23: File;
            label119: {
               try {
                  var23 = new File(var1, FilesKt.toRelativeString(var21, var0));
                  if (!var23.exists() || var21.isDirectory() && var23.isDirectory()) {
                     break label119;
                  }
               } catch (TerminateException var17) {
                  break;
               }

               var var4: Boolean;
               label126: {
                  label87:
                  if (var2) {
                     label93: {
                        try {
                           if (var23.isDirectory()) {
                              if (!FilesKt.deleteRecursively(var23)) {
                                 break label87;
                              }
                              break label93;
                           }
                        } catch (TerminateException var16) {
                           break;
                        }

                        try {
                           if (!var23.delete()) {
                              break label87;
                           }
                        } catch (TerminateException var15) {
                           break;
                        }
                     }

                     var4 = false;
                     break label126;
                  }

                  var4 = true;
               }

               if (var4) {
                  try {
                     if (var3.invoke(var23, new FileAlreadyExistsException(var21, var23, "The destination file already exists.")) === OnErrorAction.TERMINATE) {
                        return false;
                     }
                     continue;
                  } catch (TerminateException var11) {
                     break;
                  }
               }
            }

            try {
               if (var21.isDirectory()) {
                  var23.mkdirs();
                  continue;
               }
            } catch (TerminateException var14) {
               break;
            }

            try {
               if (FilesKt.copyTo$default(var21, var23, var2, 0, 4, null).length() == var21.length()) {
                  continue;
               }

               var25 = var3.invoke(var21, new IOException("Source file wasn't copied completely, length of destination file differs."));
               var22 = OnErrorAction.TERMINATE;
            } catch (TerminateException var12) {
               break;
            }

            if (var25 === var22) {
               return false;
            }
         }

         return false;
      }
   }

   @JvmStatic
   public fun File.copyTo(target: File, overwrite: Boolean, bufferSize: Int): File {
      label73:
      if (var0.exists()) {
         if (var1.exists()) {
            if (!var2) {
               throw new FileAlreadyExistsException(var0, var1, "The destination file already exists.");
            }

            if (!var1.delete()) {
               throw new FileAlreadyExistsException(var0, var1, "Tried to overwrite the destination, but failed to delete it.");
            }
         }

         if (var0.isDirectory()) {
            if (!var1.mkdirs()) {
               throw new FileSystemException(var0, var1, "Failed to create target directory.");
            }
         } else {
            var var4: File = var1.getParentFile();
            if (var4 != null) {
               var4.mkdirs();
            }

            var var49: Closeable = new FileInputStream(var0);

            label77: {
               var var10000: java.lang.Throwable;
               label78: {
                  var var5: FileInputStream;
                  try {
                     var5 = var49 as FileInputStream;
                     var52 = new FileOutputStream(var1);
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label78;
                  }

                  try {
                     ByteStreamsKt.copyTo(var5, var52 as FileOutputStream, var3);
                  } catch (java.lang.Throwable var11) {
                     var var53: java.lang.Throwable = var11;

                     try {
                        throw var53;
                     } catch (java.lang.Throwable var9) {
                        try {
                           CloseableKt.closeFinally(var52, var53);
                        } catch (java.lang.Throwable var8) {
                           var10000 = var8;
                           break label78;
                        }
                     }
                  }

                  label58:
                  try {
                     CloseableKt.closeFinally(var52, null);
                     break label77;
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label58;
                  }
               }

               var var50: java.lang.Throwable = var10000;

               try {
                  throw var50;
               } catch (java.lang.Throwable var7) {
                  CloseableKt.closeFinally(var49, var10000);
               }
            }

            CloseableKt.closeFinally(var49, null);
         }

         return var1;
      } else {
         throw new NoSuchFileException(var0, null, "The source file doesn't exist.", 2, null);
      }
   }

   @Deprecated(message = "Avoid creating temporary directories in the default temp location with this function due to too wide permissions on the newly created directory. Use kotlin.io.path.createTempDirectory instead.")
   @JvmStatic
   public fun createTempDir(prefix: String, suffix: String?, directory: File?): File {
      var var4: File = File.createTempFile(var0, var1, var2);
      var4.delete();
      if (var4.mkdir()) {
         return var4;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Unable to create temporary directory ");
         var3.append(var4);
         var3.append('.');
         throw new IOException(var3.toString());
      }
   }

   @Deprecated(message = "Avoid creating temporary files in the default temp location with this function due to too wide permissions on the newly created file. Use kotlin.io.path.createTempFile instead or resort to java.io.File.createTempFile.")
   @JvmStatic
   public fun createTempFile(prefix: String, suffix: String?, directory: File?): File {
      var var3: File = File.createTempFile(var0, var1, var2);
      return var3;
   }

   @JvmStatic
   public fun File.deleteRecursively(): Boolean {
      var var3: java.util.Iterator = FilesKt.walkBottomUp(var0).iterator();

      label25:
      while (true) {
         var var1: Boolean;
         for (var1 = true; var3.hasNext(); var1 = false) {
            var var2: File = var3.next() as File;
            if ((var2.delete() || !var2.exists()) && var1) {
               continue label25;
            }
         }

         return var1;
      }
   }

   @JvmStatic
   public fun File.endsWith(other: File): Boolean {
      var var5: FilePathComponents = FilesKt.toComponents(var0);
      var var4: FilePathComponents = FilesKt.toComponents(var1);
      if (var4.isRooted()) {
         return var0 == var1;
      } else {
         var var2: Int = var5.getSize() - var4.getSize();
         var var3: Boolean;
         if (var2 < 0) {
            var3 = false;
         } else {
            var3 = var5.getSegments().subList(var2, var5.getSize()).equals(var4.getSegments());
         }

         return var3;
      }
   }

   @JvmStatic
   public fun File.endsWith(other: String): Boolean {
      return FilesKt.endsWith(var0, new File(var1));
   }

   @JvmStatic
   public fun File.normalize(): File {
      var var1: FilePathComponents = FilesKt.toComponents(var0);
      var0 = var1.getRoot();
      var var4: java.lang.Iterable = normalize$FilesKt__UtilsKt(var1.getSegments());
      var var2: java.lang.String = File.separator;
      return FilesKt.resolve(var0, CollectionsKt.joinToString$default(var4, var2, null, null, 0, null, null, 62, null));
   }

   @JvmStatic
   private fun List<File>.normalize(): List<File> {
      var var1: java.util.List = new ArrayList(var0.size());

      for (File var2 : var0) {
         var var3: java.lang.String = var2.getName();
         if (!(var3 == ".")) {
            if (var3 == "..") {
               if (!var1.isEmpty() && !(CollectionsKt.<File>last(var1).getName() == "..")) {
                  var1.remove(var1.size() - 1);
               } else {
                  var1.add(var2);
               }
            } else {
               var1.add(var2);
            }
         }
      }

      return var1;
   }

   @JvmStatic
   private fun FilePathComponents.normalize(): FilePathComponents {
      return new FilePathComponents(var0.getRoot(), normalize$FilesKt__UtilsKt(var0.getSegments()));
   }

   @JvmStatic
   public fun File.relativeTo(base: File): File {
      return new File(FilesKt.toRelativeString(var0, var1));
   }

   @JvmStatic
   public fun File.relativeToOrNull(base: File): File? {
      var var2: java.lang.String = toRelativeStringOrNull$FilesKt__UtilsKt(var0, var1);
      if (var2 != null) {
         var0 = new File(var2);
      } else {
         var0 = null;
      }

      return var0;
   }

   @JvmStatic
   public fun File.relativeToOrSelf(base: File): File {
      var var2: java.lang.String = toRelativeStringOrNull$FilesKt__UtilsKt(var0, var1);
      if (var2 != null) {
         var0 = new File(var2);
      }

      return var0;
   }

   @JvmStatic
   public fun File.resolve(relative: File): File {
      if (FilesKt.isRooted(var1)) {
         return var1;
      } else {
         var var4: java.lang.String = var0.toString();
         var var3: java.lang.CharSequence = var4;
         var var2: Boolean;
         if (var4.length() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2 && !StringsKt.endsWith$default(var3, File.separatorChar, false, 2, null)) {
            var var7: StringBuilder = new StringBuilder();
            var7.append(var4);
            var7.append(File.separatorChar);
            var7.append(var1);
            var0 = new File(var7.toString());
         } else {
            var var6: StringBuilder = new StringBuilder();
            var6.append(var4);
            var6.append(var1);
            var0 = new File(var6.toString());
         }

         return var0;
      }
   }

   @JvmStatic
   public fun File.resolve(relative: String): File {
      return FilesKt.resolve(var0, new File(var1));
   }

   @JvmStatic
   public fun File.resolveSibling(relative: File): File {
      var var2: FilePathComponents = FilesKt.toComponents(var0);
      if (var2.getSize() == 0) {
         var0 = new File("..");
      } else {
         var0 = var2.subPath(0, var2.getSize() - 1);
      }

      return FilesKt.resolve(FilesKt.resolve(var2.getRoot(), var0), var1);
   }

   @JvmStatic
   public fun File.resolveSibling(relative: String): File {
      return FilesKt.resolveSibling(var0, new File(var1));
   }

   @JvmStatic
   public fun File.startsWith(other: File): Boolean {
      var var4: FilePathComponents = FilesKt.toComponents(var0);
      var var5: FilePathComponents = FilesKt.toComponents(var1);
      var var3: Boolean = var4.getRoot() == var5.getRoot();
      var var2: Boolean = false;
      if (!var3) {
         return false;
      } else {
         if (var4.getSize() >= var5.getSize()) {
            var2 = var4.getSegments().subList(0, var5.getSize()).equals(var5.getSegments());
         }

         return var2;
      }
   }

   @JvmStatic
   public fun File.startsWith(other: String): Boolean {
      return FilesKt.startsWith(var0, new File(var1));
   }

   @JvmStatic
   public fun File.toRelativeString(base: File): String {
      var var2: java.lang.String = toRelativeStringOrNull$FilesKt__UtilsKt(var0, var1);
      if (var2 != null) {
         return var2;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("this and base files have different roots: ");
         var3.append(var0);
         var3.append(" and ");
         var3.append(var1);
         var3.append('.');
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @JvmStatic
   private fun File.toRelativeStringOrNull(base: File): String? {
      var var6: FilePathComponents = normalize$FilesKt__UtilsKt(FilesKt.toComponents(var0));
      var var9: FilePathComponents = normalize$FilesKt__UtilsKt(FilesKt.toComponents(var1));
      if (!(var6.getRoot() == var9.getRoot())) {
         return null;
      } else {
         var var5: Int = var9.getSize();
         var var4: Int = var6.getSize();
         var var2: Int = 0;
         var var3: Int = Math.min(var4, var5);

         while (var2 < var3 && var6.getSegments().get(var2) == var9.getSegments().get(var2)) {
            var2++;
         }

         var var8: StringBuilder = new StringBuilder();
         var3 = var5 - 1;
         if (var2 <= var5 - 1) {
            while (true) {
               if (var9.getSegments().get(var3).getName() == "..") {
                  return null;
               }

               var8.append("..");
               if (var3 != var2) {
                  var8.append(File.separatorChar);
               }

               if (var3 == var2) {
                  break;
               }

               var3--;
            }
         }

         if (var2 < var4) {
            if (var2 < var5) {
               var8.append(File.separatorChar);
            }

            var var12: java.lang.Iterable = CollectionsKt.drop(var6.getSegments(), var2);
            var var7: Appendable = var8;
            var var10: java.lang.String = File.separator;
            CollectionsKt.joinTo$default(var12, var7, var10, null, null, 0, null, null, 124, null);
         }

         return var8.toString();
      }
   }
}
