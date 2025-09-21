package kotlin.io.path

import java.nio.file.FileSystemLoopException
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.Path
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.InlineMarker

internal class PathTreeWalk(start: Path, vararg options: Any) : Sequence<Path> {
   private PathWalkOption[] options;

   private final val followLinks: Boolean
      private final get() {
         return ArraysKt.contains(this.options, PathWalkOption.FOLLOW_LINKS);
      }

   private final val includeDirectories: Boolean
      private final get() {
         return ArraysKt.contains(this.options, PathWalkOption.INCLUDE_DIRECTORIES);
      }

   private final val isBFS: Boolean
      private final get() {
         return ArraysKt.contains(this.options, PathWalkOption.BREADTH_FIRST);
      }

   private final val linkOptions: Array<LinkOption>
      private final get() {
         return LinkFollowing.INSTANCE.toLinkOptions(this.getFollowLinks());
      }

   private final val options: Array<out PathWalkOption>
   private final val start: Path

   init {
      this.start = var1;
      this.options = var2;
   }

   private fun bfsIterator(): Iterator<Path> {
      return SequencesKt.iterator(
         (
            new Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object>(this, null) {
               private Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               Object L$4;
               Object L$5;
               int label;
               final PathTreeWalk this$0;

               {
                  super(2, var2);
                  this.this$0 = var1;
               }

               @Override
               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.this$0, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(SequenceScope<? super Path> var1, Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object var1) {
                  var var16: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var3: ArrayDeque;
                  var var4: SequenceScope;
                  var var5: DirectoryEntriesReader;
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var5 = this.L$2 as DirectoryEntriesReader;
                        var3 = this.L$1 as ArrayDeque;
                        var4 = this.L$0 as SequenceScope;
                        ResultKt.throwOnFailure(var1);
                        var1 = this;
                        if (!(var3.isEmpty() xor true)) {
                           return Unit.INSTANCE;
                        }
                     } else {
                        var var8: Path = this.L$5 as Path;
                        var var21: PathTreeWalk = this.L$4 as PathTreeWalk;
                        var var6: PathNode = this.L$3 as PathNode;
                        var var7: DirectoryEntriesReader = this.L$2 as DirectoryEntriesReader;
                        var3 = this.L$1 as ArrayDeque;
                        var var23: SequenceScope = this.L$0 as SequenceScope;
                        ResultKt.throwOnFailure(var1);
                        var var18: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var21);
                        var var31: Array<LinkOption> = Arrays.copyOf(var18, var18.length);
                        var5 = var7;
                        var3 = var3;
                        var4 = var23;
                        var1 = this;
                        if (Files.isDirectory(var8, Arrays.copyOf(var31, var31.length))) {
                           var3.addAll(var7.readEntries(var6));
                           var5 = var7;
                           var3 = var3;
                           var4 = var23;
                           var1 = this;
                        }

                        if (!(var3.isEmpty() xor true)) {
                           return Unit.INSTANCE;
                        }
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var4 = this.L$0 as SequenceScope;
                     var3 = new ArrayDeque();
                     var5 = new DirectoryEntriesReader(PathTreeWalk.access$getFollowLinks(this.this$0));
                     var3.addLast(
                        new PathNode(
                           PathTreeWalk.access$getStart$p(this.this$0),
                           PathTreeWalkKt.access$keyOf(PathTreeWalk.access$getStart$p(this.this$0), PathTreeWalk.access$getLinkOptions(this.this$0)),
                           null
                        )
                     );
                     var1 = this;
                     if (!(var3.isEmpty() xor true)) {
                        return Unit.INSTANCE;
                     }
                  }

                  while (true) {
                     var var9: PathNode = var3.removeFirst() as PathNode;
                     var var32: PathTreeWalk = var1.this$0;
                     var var10: Path = var9.getPath();
                     var var25: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var32);
                     var25 = Arrays.copyOf(var25, var25.length);
                     if (Files.isDirectory(var10, Arrays.copyOf(var25, var25.length))) {
                        if (PathTreeWalkKt.access$createsCycle(var9)) {
                           throw new FileSystemLoopException(var10.toString());
                        }

                        var var38: DirectoryEntriesReader = var5;
                        var var37: ArrayDeque = var3;
                        var var36: SequenceScope = var4;
                        var var11: PathNode = var9;
                        var var13: PathTreeWalk = var32;
                        var var35: Path = var10;
                        var var28: <unrepresentable> = var1;
                        if (PathTreeWalk.access$getIncludeDirectories(var32)) {
                           var var29: Continuation = var1;
                           var1.L$0 = var4;
                           var1.L$1 = var3;
                           var1.L$2 = var5;
                           var1.L$3 = var9;
                           var1.L$4 = var32;
                           var1.L$5 = var10;
                           var1.label = 1;
                           if (var4.yield(var10, var29) === var16) {
                              return var16;
                           }

                           var35 = var10;
                           var11 = var9;
                           var28 = var1;
                           var13 = var32;
                           var36 = var4;
                           var37 = var3;
                           var38 = var5;
                        }

                        var var19: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var13);
                        var var34: Array<LinkOption> = Arrays.copyOf(var19, var19.length);
                        var5 = var38;
                        var3 = var37;
                        var4 = var36;
                        var1 = var28;
                        if (Files.isDirectory(var35, Arrays.copyOf(var34, var34.length))) {
                           var37.addAll(var38.readEntries(var11));
                           var5 = var38;
                           var3 = var37;
                           var4 = var36;
                           var1 = var28;
                        }

                        if (!(var3.isEmpty() xor true)) {
                           return Unit.INSTANCE;
                        }
                     } else {
                        if (Files.exists(var10, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                           var var27: Continuation = var1;
                           var1.L$0 = var4;
                           var1.L$1 = var3;
                           var1.L$2 = var5;
                           var1.L$3 = null;
                           var1.L$4 = null;
                           var1.L$5 = null;
                           var1.label = 2;
                           if (var4.yield(var10, var27) === var16) {
                              return var16;
                           }
                        }

                        if (!(var3.isEmpty() xor true)) {
                           return Unit.INSTANCE;
                        }
                     }
                  }
               }
            }
         ) as Function2<? super SequenceScope<? super Path>, ? super Continuation<? super Unit>, ? extends Object>
      );
   }

   private fun dfsIterator(): Iterator<Path> {
      return SequencesKt.iterator(
         (
            new Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object>(this, null) {
               private Object L$0;
               Object L$1;
               Object L$2;
               Object L$3;
               Object L$4;
               Object L$5;
               int label;
               final PathTreeWalk this$0;

               {
                  super(2, var2);
                  this.this$0 = var1;
               }

               @Override
               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.this$0, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(SequenceScope<? super Path> var1, Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               @Override
               public final Object invokeSuspend(Object var1) {
                  var var16: Any;
                  var var23: ArrayDeque;
                  var var26: SequenceScope;
                  var var31: DirectoryEntriesReader;
                  label100: {
                     var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var9: PathTreeWalk;
                     var var12: Path;
                     var var13: PathNode;
                     var var38: SequenceScope;
                     var var46: ArrayDeque;
                     if (this.label != 0) {
                        if (this.label != 1) {
                           if (this.label != 2) {
                              if (this.label != 3) {
                                 if (this.label != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var31 = this.L$2 as DirectoryEntriesReader;
                                 var23 = this.L$1 as ArrayDeque;
                                 var26 = this.L$0 as SequenceScope;
                                 ResultKt.throwOnFailure(var1);
                                 var1 = this;
                              } else {
                                 var var54: Path = this.L$5 as Path;
                                 var var27: PathTreeWalk = this.L$4 as PathTreeWalk;
                                 var var39: PathNode = this.L$3 as PathNode;
                                 var var47: DirectoryEntriesReader = this.L$2 as DirectoryEntriesReader;
                                 var23 = this.L$1 as ArrayDeque;
                                 var var32: SequenceScope = this.L$0 as SequenceScope;
                                 ResultKt.throwOnFailure(var1);
                                 var var18: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var27);
                                 var var40: Array<LinkOption> = Arrays.copyOf(var18, var18.length);
                                 var31 = var47;
                                 var23 = var23;
                                 var26 = var32;
                                 var1 = this;
                                 if (Files.isDirectory(var54, Arrays.copyOf(var40, var40.length))) {
                                    var39.setContentIterator(var47.readEntries(var39).iterator());
                                    var23.addLast(var39);
                                    var31 = var47;
                                    var23 = var23;
                                    var26 = var32;
                                    var1 = this;
                                 }
                              }
                           } else {
                              var31 = this.L$2 as DirectoryEntriesReader;
                              var23 = this.L$1 as ArrayDeque;
                              var26 = this.L$0 as SequenceScope;
                              ResultKt.throwOnFailure(var1);
                              var1 = this;
                           }
                           break label100;
                        }

                        var var7: Path = this.L$5 as Path;
                        var var3: PathTreeWalk = this.L$4 as PathTreeWalk;
                        var var5: PathNode = this.L$3 as PathNode;
                        var var8: DirectoryEntriesReader = this.L$2 as DirectoryEntriesReader;
                        var var6: ArrayDeque = this.L$1 as ArrayDeque;
                        var26 = this.L$0 as SequenceScope;
                        ResultKt.throwOnFailure(var1);
                        var12 = var7;
                        var46 = var6;
                        var9 = var3;
                        var13 = var5;
                        var31 = var8;
                        var38 = var26;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var26 = this.L$0 as SequenceScope;
                        var23 = new ArrayDeque();
                        var var19: DirectoryEntriesReader = new DirectoryEntriesReader(PathTreeWalk.access$getFollowLinks(this.this$0));
                        var var56: PathNode = new PathNode(
                           PathTreeWalk.access$getStart$p(this.this$0),
                           PathTreeWalkKt.access$keyOf(PathTreeWalk.access$getStart$p(this.this$0), PathTreeWalk.access$getLinkOptions(this.this$0)),
                           null
                        );
                        var var10: PathTreeWalk = this.this$0;
                        var var11: Path = var56.getPath();
                        var var33: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var10);
                        var var34: Array<LinkOption> = Arrays.copyOf(var33, var33.length);
                        if (!Files.isDirectory(var11, Arrays.copyOf(var34, var34.length))) {
                           var var67: ArrayDeque = var23;
                           var var58: SequenceScope = var26;
                           var var64: DirectoryEntriesReader = var19;
                           if (Files.exists(var11, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                              var var36: Continuation = this;
                              this.L$0 = var26;
                              this.L$1 = var23;
                              this.L$2 = var19;
                              this.label = 2;
                              var67 = var23;
                              var58 = var26;
                              var64 = var19;
                              if (var26.yield(var11, var36) === var16) {
                                 return var16;
                              }
                           }

                           var23 = var67;
                           var31 = var64;
                           var26 = var58;
                           var1 = this;
                           break label100;
                        }

                        if (PathTreeWalkKt.access$createsCycle(var56)) {
                           throw new FileSystemLoopException(var11.toString());
                        }

                        var46 = var23;
                        var38 = var26;
                        var31 = var19;
                        var13 = var56;
                        var9 = var10;
                        var12 = var11;
                        if (PathTreeWalk.access$getIncludeDirectories(var10)) {
                           var var35: Continuation = this;
                           this.L$0 = var26;
                           this.L$1 = var23;
                           this.L$2 = var19;
                           this.L$3 = var56;
                           this.L$4 = var10;
                           this.L$5 = var11;
                           this.label = 1;
                           if (var26.yield(var11, var35) === var16) {
                              return var16;
                           }

                           var12 = var11;
                           var46 = var23;
                           var9 = var10;
                           var13 = var56;
                           var31 = var19;
                           var38 = var26;
                        }
                     }

                     var var20: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var9);
                     var var21: Array<LinkOption> = Arrays.copyOf(var20, var20.length);
                     var var66: ArrayDeque = var46;
                     var var57: SequenceScope = var38;
                     var var63: DirectoryEntriesReader = var31;
                     if (Files.isDirectory(var12, Arrays.copyOf(var21, var21.length))) {
                        var13.setContentIterator(var31.readEntries(var13).iterator());
                        var46.addLast(var13);
                        var66 = var46;
                        var57 = var38;
                        var63 = var31;
                     }

                     var23 = var66;
                     var31 = var63;
                     var26 = var57;
                     var1 = this;
                  }

                  while (var23.isEmpty() ^ true) {
                     var var41: java.util.Iterator = (var23.last() as PathNode).getContentIterator();
                     if (var41.hasNext()) {
                        var var59: PathNode = var41.next() as PathNode;
                        var var42: PathTreeWalk = var1.this$0;
                        var var68: Path = var59.getPath();
                        var var49: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var42);
                        var49 = Arrays.copyOf(var49, var49.length);
                        if (Files.isDirectory(var68, Arrays.copyOf(var49, var49.length))) {
                           if (PathTreeWalkKt.access$createsCycle(var59)) {
                              throw new FileSystemLoopException(var68.toString());
                           }

                           var var15: DirectoryEntriesReader = var31;
                           var var73: ArrayDeque = var23;
                           var var72: SequenceScope = var26;
                           var var70: <unrepresentable> = var1;
                           var var65: PathNode = var59;
                           var var69: PathTreeWalk = var42;
                           var var51: Path = var68;
                           if (PathTreeWalk.access$getIncludeDirectories(var42)) {
                              var var52: Continuation = var1;
                              var1.L$0 = var26;
                              var1.L$1 = var23;
                              var1.L$2 = var31;
                              var1.L$3 = var59;
                              var1.L$4 = var42;
                              var1.L$5 = var68;
                              var1.label = 3;
                              if (var26.yield(var68, var52) === var16) {
                                 return var16;
                              }

                              var51 = var68;
                              var69 = var42;
                              var65 = var59;
                              var70 = var1;
                              var72 = var26;
                              var73 = var23;
                              var15 = var31;
                           }

                           var var22: Array<LinkOption> = PathTreeWalk.access$getLinkOptions(var69);
                           var var44: Array<LinkOption> = Arrays.copyOf(var22, var22.length);
                           var31 = var15;
                           var23 = var73;
                           var26 = var72;
                           var1 = var70;
                           if (Files.isDirectory(var51, Arrays.copyOf(var44, var44.length))) {
                              var65.setContentIterator(var15.readEntries(var65).iterator());
                              var73.addLast(var65);
                              var31 = var15;
                              var23 = var73;
                              var26 = var72;
                              var1 = var70;
                           }
                        } else if (Files.exists(var68, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                           var var45: Continuation = var1;
                           var1.L$0 = var26;
                           var1.L$1 = var23;
                           var1.L$2 = var31;
                           var1.L$3 = null;
                           var1.L$4 = null;
                           var1.L$5 = null;
                           var1.label = 4;
                           if (var26.yield(var68, var45) === var16) {
                              return var16;
                           }
                        }
                     } else {
                        var23.removeLast();
                     }
                  }

                  return Unit.INSTANCE;
               }
            }
         ) as Function2<? super SequenceScope<? super Path>, ? super Continuation<? super Unit>, ? extends Object>
      );
   }

   private suspend inline fun SequenceScope<Path>.yieldIfNeeded(node: PathNode, entriesReader: DirectoryEntriesReader, entriesAction: (List<PathNode>) -> Unit) {
      var var6: Path = var2.getPath();
      var var7: Array<LinkOption> = access$getLinkOptions(this);
      var7 = Arrays.copyOf(var7, var7.length);
      if (Files.isDirectory(var6, Arrays.copyOf(var7, var7.length))) {
         if (PathTreeWalkKt.access$createsCycle(var2)) {
            throw new FileSystemLoopException(var6.toString());
         }

         if (access$getIncludeDirectories(this)) {
            InlineMarker.mark(0);
            var1.yield(var6, var5);
            InlineMarker.mark(1);
         }

         var var8: Array<LinkOption> = access$getLinkOptions(this);
         var var9: Array<LinkOption> = Arrays.copyOf(var8, var8.length);
         if (Files.isDirectory(var6, Arrays.copyOf(var9, var9.length))) {
            var4.invoke(var3.readEntries(var2));
         }
      } else if (Files.exists(var6, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
         InlineMarker.mark(0);
         var1.yield(var6, var5);
         InlineMarker.mark(1);
         return Unit.INSTANCE;
      }

      return Unit.INSTANCE;
   }

   public override operator fun iterator(): Iterator<Path> {
      var var1: java.util.Iterator;
      if (this.isBFS()) {
         var1 = this.bfsIterator();
      } else {
         var1 = this.dfsIterator();
      }

      return var1;
   }
}
