package kotlin.io.path

import java.io.Closeable
import java.io.IOException
import java.nio.file.CopyOption
import java.nio.file.DirectoryStream
import java.nio.file.FileSystemException
import java.nio.file.FileVisitResult
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.NoSuchFileException
import java.nio.file.Path
import java.nio.file.SecureDirectoryStream
import java.nio.file.StandardCopyOption
import java.nio.file.attribute.BasicFileAttributeView
import java.nio.file.attribute.BasicFileAttributes
import java.util.Arrays
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.SpreadBuilder

// $VF: Class flags could not be determined
internal class PathsKt__PathRecursiveFunctionsKt : PathsKt__PathReadWriteKt {
   open fun PathsKt__PathRecursiveFunctionsKt() {
   }

   @JvmStatic
   private inline fun collectIfThrows(collector: ExceptionsCollector, function: () -> Unit) {
      try {
         var1.invoke();
      } catch (Exception var2) {
         var0.collect(var2);
      }
   }

   @JvmStatic
   public fun Path.copyToRecursively(
      target: Path,
      onError: (Path, Path, Exception) -> OnErrorResult,
      followLinks: Boolean,
      copyAction: (CopyActionContext, Path, Path) -> CopyActionResult
   ): Path {
      var var8: Array<LinkOption> = LinkFollowing.INSTANCE.toLinkOptions(var3);
      var8 = Arrays.copyOf(var8, var8.length);
      if (!Files.exists(var0, Arrays.copyOf(var8, var8.length))) {
         throw new NoSuchFileException(var0.toString(), var1.toString(), "The source file doesn't exist.");
      } else {
         if (Files.exists(var0, Arrays.copyOf(new LinkOption[0], 0)) && (var3 || !Files.isSymbolicLink(var0))) {
            var var5: Boolean;
            if (Files.exists(var1, Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(var1)) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (!var5 || !Files.isSameFile(var0, var1)) {
               var var6: Boolean;
               if (!(var0.getFileSystem() == var1.getFileSystem())) {
                  var6 = false;
               } else if (var5) {
                  var6 = var1.toRealPath().startsWith(var0.toRealPath());
               } else {
                  var var10: Path = var1.getParent();
                  var6 = false;
                  if (var10 != null) {
                     var6 = false;
                     if (Files.exists(var10, Arrays.copyOf(new LinkOption[0], 0))) {
                        var6 = false;
                        if (var10.toRealPath().startsWith(var0.toRealPath())) {
                           var6 = true;
                        }
                     }
                  }
               }

               if (var6) {
                  throw new FileSystemException(var0.toString(), var1.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
               }
            }
         }

         PathsKt.visitFileTree$default(
            var0,
            0,
            var3,
            (
               new Function1<FileVisitorBuilder, Unit>(var4, var0, var1, var2) {
                  final Function3<CopyActionContext, Path, Path, CopyActionResult> $copyAction;
                  final Function3<Path, Path, Exception, OnErrorResult> $onError;
                  final Path $target;
                  final Path $this_copyToRecursively;

                  {
                     super(1);
                     this.$copyAction = var1;
                     this.$this_copyToRecursively = var2;
                     this.$target = var3;
                     this.$onError = var4;
                  }

                  public final void invoke(FileVisitorBuilder var1) {
                     var1.onPreVisitDirectory(
                        (
                           new Function2<Path, BasicFileAttributes, FileVisitResult>(
                              this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError
                           ) {
                              final Function3<CopyActionContext, Path, Path, CopyActionResult> $copyAction;
                              final Function3<Path, Path, Exception, OnErrorResult> $onError;
                              final Path $target;
                              final Path $this_copyToRecursively;

                              {
                                 super(
                                    2,
                                    Intrinsics.Kotlin::class.java,
                                    "copy",
                                    "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;",
                                    0
                                 );
                                 this.$copyAction = var1;
                                 this.$this_copyToRecursively = var2;
                                 this.$target = var3;
                                 this.$onError = var4;
                              }

                              public final FileVisitResult invoke(Path var1, BasicFileAttributes var2) {
                                 return PathsKt__PathRecursiveFunctionsKt.access$copyToRecursively$copy(
                                    this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError, var1, var2
                                 );
                              }
                           }
                        ) as Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult>
                     );
                     var1.onVisitFile(
                        (
                           new Function2<Path, BasicFileAttributes, FileVisitResult>(
                              this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError
                           ) {
                              final Function3<CopyActionContext, Path, Path, CopyActionResult> $copyAction;
                              final Function3<Path, Path, Exception, OnErrorResult> $onError;
                              final Path $target;
                              final Path $this_copyToRecursively;

                              {
                                 super(
                                    2,
                                    Intrinsics.Kotlin::class.java,
                                    "copy",
                                    "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;",
                                    0
                                 );
                                 this.$copyAction = var1;
                                 this.$this_copyToRecursively = var2;
                                 this.$target = var3;
                                 this.$onError = var4;
                              }

                              public final FileVisitResult invoke(Path var1, BasicFileAttributes var2) {
                                 return PathsKt__PathRecursiveFunctionsKt.access$copyToRecursively$copy(
                                    this.$copyAction, this.$this_copyToRecursively, this.$target, this.$onError, var1, var2
                                 );
                              }
                           }
                        ) as Function2<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult>
                     );
                     var1.onVisitFileFailed(
                        (
                           new Function2<Path, Exception, FileVisitResult>(this.$onError, this.$this_copyToRecursively, this.$target) {
                              final Function3<Path, Path, Exception, OnErrorResult> $onError;
                              final Path $target;
                              final Path $this_copyToRecursively;

                              {
                                 super(
                                    2,
                                    Intrinsics.Kotlin::class.java,
                                    "error",
                                    "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;",
                                    0
                                 );
                                 this.$onError = var1;
                                 this.$this_copyToRecursively = var2;
                                 this.$target = var3;
                              }

                              public final FileVisitResult invoke(Path var1, Exception var2) {
                                 return PathsKt__PathRecursiveFunctionsKt.access$copyToRecursively$error(
                                    this.$onError, this.$this_copyToRecursively, this.$target, var1, var2
                                 );
                              }
                           }
                        ) as Function2<? super Path, ? super IOException, ? extends FileVisitResult>
                     );
                     var1.onPostVisitDirectory(
                        (
                           new Function2<Path, IOException, FileVisitResult>(this.$onError, this.$this_copyToRecursively, this.$target) {
                              final Function3<Path, Path, Exception, OnErrorResult> $onError;
                              final Path $target;
                              final Path $this_copyToRecursively;

                              {
                                 super(2);
                                 this.$onError = var1;
                                 this.$this_copyToRecursively = var2;
                                 this.$target = var3;
                              }

                              public final FileVisitResult invoke(Path var1, IOException var2) {
                                 var var3: FileVisitResult;
                                 if (var2 == null) {
                                    var3 = FileVisitResult.CONTINUE;
                                 } else {
                                    var3 = PathsKt__PathRecursiveFunctionsKt.access$copyToRecursively$error(
                                       this.$onError, this.$this_copyToRecursively, this.$target, var1, var2
                                    );
                                 }

                                 return var3;
                              }
                           }
                        ) as Function2<? super Path, ? super IOException, ? extends FileVisitResult>
                     );
                  }
               }
            ) as Function1,
            1,
            null
         );
         return var1;
      }
   }

   @JvmStatic
   public fun Path.copyToRecursively(target: Path, onError: (Path, Path, Exception) -> OnErrorResult, followLinks: Boolean, overwrite: Boolean): Path {
      if (var4) {
         var0 = PathsKt.copyToRecursively(var0, var1, var2, var3, (new Function3<CopyActionContext, Path, Path, CopyActionResult>(var3) {
            final boolean $followLinks;

            {
               super(3);
               this.$followLinks = var1;
            }

            public final CopyActionResult invoke(CopyActionContext var1, Path var2, Path var3) {
               var var6: Array<LinkOption> = LinkFollowing.INSTANCE.toLinkOptions(this.$followLinks);
               var var4: Boolean = Files.isDirectory(var3, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
               var var5: Array<LinkOption> = Arrays.copyOf(var6, var6.length);
               if (!Files.isDirectory(var2, Arrays.copyOf(var5, var5.length)) || !var4) {
                  if (var4) {
                     PathsKt.deleteRecursively(var3);
                  }

                  var var8: SpreadBuilder = new SpreadBuilder(2);
                  var8.addSpread(var6);
                  var8.add(StandardCopyOption.REPLACE_EXISTING);
                  var var7: Array<CopyOption> = var8.toArray(new CopyOption[var8.size()]) as CopyOption[];
               }

               return CopyActionResult.CONTINUE;
            }
         }) as Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult>);
      } else {
         var0 = PathsKt.copyToRecursively$default(var0, var1, var2, var3, null, 8, null);
      }

      return var0;
   }

   @JvmStatic
   fun `copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt`(
      var0: (CopyActionContext?, Path?, Path?) -> CopyActionResult,
      var1: Path,
      var2: Path,
      var3: (Path?, Path?, Exception?) -> OnErrorResult,
      var4: Path,
      var5: BasicFileAttributes
   ): FileVisitResult {
      try {
         var7 = toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(
            var0.invoke(DefaultCopyActionContext.INSTANCE, var4, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(var1, var2, var4)) as CopyActionResult
         );
      } catch (Exception var6) {
         var7 = copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(var3, var1, var2, var4, var6);
      }

      return var7;
   }

   @JvmStatic
   fun `copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt`(var0: Path, var1: Path, var2: Path): Path {
      var0 = var1.resolve(PathsKt.relativeTo(var2, var0).toString());
      return var0;
   }

   @JvmStatic
   fun `copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt`(
      var0: (Path?, Path?, Exception?) -> OnErrorResult, var1: Path, var2: Path, var3: Path, var4: Exception
   ): FileVisitResult {
      return toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(
         var0.invoke(var3, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(var1, var2, var3), var4) as OnErrorResult
      );
   }

   @JvmStatic
   public fun Path.deleteRecursively() {
      var var1: java.util.List = deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(var0);
      if (var1.isEmpty() xor true) {
         var var3: FileSystemException = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");

         for (Exception var4 : var1) {
            ExceptionsKt.addSuppressed(var3, var4);
         }

         throw var3 as java.lang.Throwable;
      }
   }

   @JvmStatic
   private fun Path.deleteRecursivelyImpl(): List<Exception> {
      label207: {
         var var5: ExceptionsCollector = new ExceptionsCollector(0, 1, null);
         var var6: Path = var0.getParent();
         var var1: Boolean = true;
         if (var6 != null) {
            var var4: DirectoryStream;
            label55:
            try {
               var4 = Files.newDirectoryStream(var6);
            } catch (java.lang.Throwable var11) {
               break label55;
            }

            var1 = true;
            if (var4 != null) {
               var var28: Closeable = var4;

               label61: {
                  var var10000: java.lang.Throwable;
                  label50: {
                     label49: {
                        label48: {
                           try {
                              var var7: DirectoryStream = var28 as DirectoryStream;
                              if (var28 as DirectoryStream is SecureDirectoryStream) {
                                 var5.setPath(var6);
                                 var var30: SecureDirectoryStream = var7 as SecureDirectoryStream;
                                 var var32: Path = var0.getFileName();
                                 handleEntry$PathsKt__PathRecursiveFunctionsKt(var30, var32, var5);
                                 break label48;
                              }
                           } catch (java.lang.Throwable var10) {
                              var10000 = var10;
                              break label50;
                           }

                           var1 = true;
                           break label49;
                        }

                        var1 = false;
                     }

                     label40:
                     try {
                        break label61;
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break label40;
                     }
                  }

                  var var29: java.lang.Throwable = var10000;

                  try {
                     throw var29;
                  } catch (java.lang.Throwable var8) {
                     CloseableKt.closeFinally(var4, var10000);
                  }
               }

               CloseableKt.closeFinally(var4, null);
            }
         }

         if (var1) {
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(var0, var5);
         }

         return var5.getCollectedExceptions();
      }
   }

   @JvmStatic
   private fun SecureDirectoryStream<Path>.enterDirectory(name: Path, collector: ExceptionsCollector) {
      label271: {
         var var10000: Exception;
         label82: {
            label78: {
               try {
                  try {
                     var0 = var0.newDirectoryStream(var1, LinkOption.NOFOLLOW_LINKS);
                     break label78;
                  } catch (NoSuchFileException var12) {
                  }
               } catch (Exception var13) {
                  var10000 = var13;
                  break label82;
               }

               var0 = null;
            }

            if (var0 == null) {
               return;
            }

            try {
               var51 = var0;
            } catch (Exception var11) {
               var10000 = var11;
               break label82;
            }

            label83: {
               label66: {
                  var var4: SecureDirectoryStream;
                  try {
                     var4 = var51 as SecureDirectoryStream;
                     var53 = (var51 as SecureDirectoryStream).iterator();
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label66;
                  }

                  while (true) {
                     try {
                        if (var53.hasNext()) {
                           var var55: Path = (var53.next() as Path).getFileName();
                           handleEntry$PathsKt__PathRecursiveFunctionsKt(var4, var55, var2);
                           continue;
                        }
                     } catch (java.lang.Throwable var10) {
                        var10000 = var10;
                        break;
                     }

                     try {
                        break label83;
                     } catch (java.lang.Throwable var8) {
                        var10000 = var8;
                        break;
                     }
                  }
               }

               var var3: java.lang.Throwable = var10000;

               try {
                  throw var3;
               } catch (java.lang.Throwable var6) {
                  try {
                     CloseableKt.closeFinally(var51, var3);
                  } catch (Exception var5) {
                     var10000 = var5;
                     break label82;
                  }
               }
            }

            try {
               CloseableKt.closeFinally(var51, null);
               return;
            } catch (Exception var7) {
               var10000 = var7;
            }
         }

         var2.collect(var10000);
      }
   }

   @JvmStatic
   private fun SecureDirectoryStream<Path>.handleEntry(name: Path, collector: ExceptionsCollector) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 00: aload 2
      // 01: aload 1
      // 02: invokevirtual kotlin/io/path/ExceptionsCollector.enterEntry (Ljava/nio/file/Path;)V
      // 05: aload 0
      // 06: aload 1
      // 07: bipush 1
      // 08: anewarray 163
      // 0b: dup
      // 0c: bipush 0
      // 0d: getstatic java/nio/file/LinkOption.NOFOLLOW_LINKS Ljava/nio/file/LinkOption;
      // 10: aastore
      // 11: invokestatic kotlin/io/path/PathsKt__PathRecursiveFunctionsKt.isDirectory$PathsKt__PathRecursiveFunctionsKt (Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 14: ifeq 3c
      // 17: aload 2
      // 18: invokevirtual kotlin/io/path/ExceptionsCollector.getTotalExceptions ()I
      // 1b: istore 3
      // 1c: aload 0
      // 1d: aload 1
      // 1e: aload 2
      // 1f: invokestatic kotlin/io/path/PathsKt__PathRecursiveFunctionsKt.enterDirectory$PathsKt__PathRecursiveFunctionsKt (Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V
      // 22: aload 2
      // 23: invokevirtual kotlin/io/path/ExceptionsCollector.getTotalExceptions ()I
      // 26: istore 4
      // 28: iload 3
      // 29: iload 4
      // 2b: if_icmpne 50
      // 2e: aload 0
      // 2f: aload 1
      // 30: invokeinterface java/nio/file/SecureDirectoryStream.deleteDirectory (Ljava/lang/Object;)V 2
      // 35: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 38: astore 0
      // 39: goto 50
      // 3c: aload 0
      // 3d: aload 1
      // 3e: invokeinterface java/nio/file/SecureDirectoryStream.deleteFile (Ljava/lang/Object;)V 2
      // 43: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 46: astore 0
      // 47: goto 50
      // 4a: astore 0
      // 4b: aload 2
      // 4c: aload 0
      // 4d: invokevirtual kotlin/io/path/ExceptionsCollector.collect (Ljava/lang/Exception;)V
      // 50: aload 2
      // 51: aload 1
      // 52: invokevirtual kotlin/io/path/ExceptionsCollector.exitEntry (Ljava/nio/file/Path;)V
      // 55: return
      // 56: astore 0
      // 57: goto 50
   }

   @JvmStatic
   private fun insecureEnterDirectory(path: Path, collector: ExceptionsCollector) {
      label271: {
         var var10000: Exception;
         label82: {
            label78: {
               try {
                  try {
                     var49 = Files.newDirectoryStream(var0);
                     break label78;
                  } catch (NoSuchFileException var11) {
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  break label82;
               }

               var49 = null;
            }

            if (var49 == null) {
               return;
            }

            try {
               var50 = var49;
            } catch (Exception var10) {
               var10000 = var10;
               break label82;
            }

            label83: {
               label66: {
                  var var3: java.util.Iterator;
                  try {
                     var3 = (var50 as DirectoryStream).iterator();
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break label66;
                  }

                  while (true) {
                     try {
                        if (var3.hasNext()) {
                           var var53: Path = var3.next() as Path;
                           insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(var53, var1);
                           continue;
                        }
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break;
                     }

                     try {
                        break label83;
                     } catch (java.lang.Throwable var7) {
                        var10000 = var7;
                        break;
                     }
                  }
               }

               var var2: java.lang.Throwable = var10000;

               try {
                  throw var2;
               } catch (java.lang.Throwable var5) {
                  try {
                     CloseableKt.closeFinally(var50, var2);
                  } catch (Exception var4) {
                     var10000 = var4;
                     break label82;
                  }
               }
            }

            try {
               CloseableKt.closeFinally(var50, null);
               return;
            } catch (Exception var6) {
               var10000 = var6;
            }
         }

         var1.collect(var10000);
      }
   }

   @JvmStatic
   private fun insecureHandleEntry(entry: Path, collector: ExceptionsCollector) {
      try {
         if (Files.isDirectory(var0, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            var var2: Int = var1.getTotalExceptions();
            insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(var0, var1);
            if (var2 == var1.getTotalExceptions()) {
               Files.deleteIfExists(var0);
            }
         } else {
            Files.deleteIfExists(var0);
         }
      } catch (Exception var3) {
         var1.collect(var3);
      }
   }

   @JvmStatic
   private fun SecureDirectoryStream<Path>.isDirectory(entryName: Path, vararg options: LinkOption): Boolean {
      try {
         var5 = var0.getFileAttributeView(var1, BasicFileAttributeView.class, Arrays.copyOf(var2, var2.length)).readAttributes().isDirectory();
      } catch (NoSuchFileException var4) {
         var5 = null;
      }

      var var3: Boolean;
      if (var5 != null) {
         var3 = var5;
      } else {
         var3 = false;
      }

      return var3;
   }

   @JvmStatic
   private fun CopyActionResult.toFileVisitResult(): FileVisitResult {
      var var1: Int = PathsKt__PathRecursiveFunctionsKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()];
      var var2: FileVisitResult;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var2 = FileVisitResult.SKIP_SUBTREE;
         } else {
            var2 = FileVisitResult.TERMINATE;
         }
      } else {
         var2 = FileVisitResult.CONTINUE;
      }

      return var2;
   }

   @JvmStatic
   private fun OnErrorResult.toFileVisitResult(): FileVisitResult {
      var var1: Int = PathsKt__PathRecursiveFunctionsKt.WhenMappings.$EnumSwitchMapping$1[var0.ordinal()];
      var var2: FileVisitResult;
      if (var1 != 1) {
         if (var1 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         var2 = FileVisitResult.SKIP_SUBTREE;
      } else {
         var2 = FileVisitResult.TERMINATE;
      }

      return var2;
   }

   @JvmStatic
   private inline fun <R> tryIgnoreNoSuchFileException(function: () -> R): R? {
      try {
         var2 = var0.invoke();
      } catch (NoSuchFileException var1) {
         var2 = null;
      }

      return (R)var2;
   }
}
