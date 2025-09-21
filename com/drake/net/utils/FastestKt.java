package com.drake.net.utils

import com.drake.net.Net
import com.drake.net.transform.DeferredTransform
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CompletableDeferredKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.Job.DefaultImpls
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.MutexKt

public suspend fun <T> fastest(listDeferred: List<Deferred<T>>, group: Any?): T {
   return CoroutineScopeKt.coroutineScope(
      (
         new Function2<CoroutineScope, Continuation<? super T>, Object>(var0, var1, null) {
            final Object $group;
            final java.util.List<Deferred<T>> $listDeferred;
            private Object L$0;
            int label;

            {
               super(2, var3);
               this.$listDeferred = var1;
               this.$group = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$listDeferred, this.$group, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super T> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  var var3: CoroutineScope = this.L$0 as CoroutineScope;
                  var1 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                  var var11: Boolean;
                  if (this.$listDeferred as java.util.Collection != null && !this.$listDeferred.isEmpty()) {
                     var11 = false;
                  } else {
                     var11 = true;
                  }

                  if (var11) {
                     var1.completeExceptionally(new IllegalArgumentException("Fastest is null or empty"));
                  }

                  var var14: Mutex = MutexKt.Mutex$default(false, 1, null);
                  var var6: java.util.List = this.$listDeferred;
                  var var8: java.lang.Iterable = this.$listDeferred;
                  var var7: Any = this.$group;

                  for (Deferred var9 : var8) {
                     BuildersKt.launch$default(
                        var3,
                        Dispatchers.getIO() as CoroutineContext,
                        null,
                        (
                           new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var9, var14, var6, var1, var7, null) {
                              final CompletableDeferred<T> $deferred;
                              final Object $group;
                              final Deferred<T> $it;
                              final java.util.List<Deferred<T>> $listDeferred;
                              final Mutex $mutex;
                              Object L$0;
                              Object L$1;
                              Object L$2;
                              Object L$3;
                              int label;

                              {
                                 super(2, var6);
                                 this.$it = var1;
                                 this.$mutex = var2;
                                 this.$listDeferred = var3;
                                 this.$deferred = var4;
                                 this.$group = var5;
                              }

                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 return (new <anonymous constructor>(this.$it, this.$mutex, this.$listDeferred, this.$deferred, this.$group, var2)) as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                              public final Object invokeSuspend(Object var1) {
                                 label161: {
                                    var var3: Boolean;
                                    var var10000: Exception;
                                    label99: {
                                       var var4: Mutex;
                                       var var5: Any;
                                       var var6: CompletableDeferred;
                                       label100: {
                                          var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          var3 = true;
                                          if (this.label != 0) {
                                             if (this.label != 1) {
                                                if (this.label != 2) {
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }

                                                var6 = this.L$3 as CompletableDeferred;
                                                var5 = this.L$2;
                                                var4 = this.L$1 as Mutex;
                                                var7 = this.L$0;

                                                try {
                                                   ResultKt.throwOnFailure(var1);
                                                } catch (Exception var15) {
                                                   var10000 = var15;
                                                   break label99;
                                                }

                                                var1 = (Deferred)var7;
                                                break label100;
                                             }

                                             try {
                                                ResultKt.throwOnFailure(var1);
                                             } catch (Exception var14) {
                                                var10000 = var14;
                                                break label99;
                                             }
                                          } else {
                                             ResultKt.throwOnFailure(var1);

                                             try {
                                                var1 = this.$it;
                                                var var25: Continuation = this as Continuation;
                                                this.label = 1;
                                                var26 = var1.await(var25);
                                             } catch (Exception var13) {
                                                var10000 = var13;
                                                break label99;
                                             }

                                             var1 = (Deferred)var26;
                                             if (var26 === var7) {
                                                return var7;
                                             }
                                          }

                                          var var30: Any;
                                          try {
                                             var4 = this.$mutex;
                                             var5 = this.$group;
                                             var6 = this.$deferred;
                                             var30 = this as Continuation;
                                             this.L$0 = var1;
                                             this.L$1 = var4;
                                             this.L$2 = var5;
                                             this.L$3 = var6;
                                             this.label = 2;
                                             var30 = var4.lock(null, (Continuation)var30);
                                          } catch (Exception var12) {
                                             var10000 = var12;
                                             break label99;
                                          }

                                          if (var30 === var7) {
                                             return var7;
                                          }
                                       }

                                       try {
                                          Net.cancelGroup(var5);
                                          var6.complete(var1);
                                       } catch (java.lang.Throwable var11) {
                                          try {
                                             var4.unlock(null);
                                          } catch (Exception var9) {
                                             var10000 = var9;
                                             break label99;
                                          }
                                       }

                                       try {
                                          var4.unlock(null);
                                          return Unit.INSTANCE;
                                       } catch (Exception var10) {
                                          var10000 = var10;
                                       }
                                    }

                                    DefaultImpls.cancel$default(this.$it as Job, null, 1, null);
                                    var var27: java.lang.Iterable = this.$listDeferred;
                                    var var24: Boolean;
                                    if (this.$listDeferred is java.util.Collection && this.$listDeferred.isEmpty()) {
                                       var24 = true;
                                    } else {
                                       var var28: java.util.Iterator = var27.iterator();

                                       while (true) {
                                          var24 = var3;
                                          if (!var28.hasNext()) {
                                             break;
                                          }

                                          if (!(var28.next() as Deferred).isCancelled()) {
                                             var24 = false;
                                             break;
                                          }
                                       }
                                    }

                                    if (var24) {
                                       this.$deferred.completeExceptionally(var10000);
                                    } else if (var10000 !is CancellationException) {
                                       Net.debug(var10000);
                                    }

                                    return Unit.INSTANCE;
                                 }
                              }
                           }
                        ) as Function2,
                        2,
                        null
                     );
                  }

                  var var12: Continuation = this as Continuation;
                  this.label = 1;
                  var3 = (CoroutineScope)var1.await(var12);
                  var1 = var3;
                  if (var3 === var4) {
                     return var4;
                  }
               }

               return var1;
            }
         }
      ) as Function2,
      var2
   );
}

@JvmSynthetic
fun `fastest$default`(var0: java.util.List, var1: Any, var2: Continuation, var3: Int, var4: Any): Any {
   if ((var3 and 2) != 0) {
      var1 = null;
   }

   return fastest(var0, var1, var2);
}

public suspend fun <T, R> fastest(listDeferred: List<DeferredTransform<T, R>>?, group: Any?): R {
   return CoroutineScopeKt.coroutineScope(
      (
         new Function2<CoroutineScope, Continuation<? super R>, Object>(var0, var1, null) {
            final Object $group;
            final java.util.List<DeferredTransform<T, R>> $listDeferred;
            private Object L$0;
            int label;

            {
               super(2, var3);
               this.$listDeferred = var1;
               this.$group = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(this.$listDeferred, this.$group, var2);
               var3.L$0 = var1;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super R> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  var var3: CoroutineScope = this.L$0 as CoroutineScope;
                  var1 = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                  var var11: Boolean;
                  if (this.$listDeferred as java.util.Collection != null && !this.$listDeferred.isEmpty()) {
                     var11 = false;
                  } else {
                     var11 = true;
                  }

                  if (var11) {
                     var1.completeExceptionally(new IllegalArgumentException("Fastest is null or empty"));
                  }

                  var var7: Mutex = MutexKt.Mutex$default(false, 1, null);
                  var var14: java.util.List = this.$listDeferred;
                  if (this.$listDeferred != null) {
                     var var8: java.lang.Iterable = this.$listDeferred;
                     var var6: Any = this.$group;

                     for (DeferredTransform var15 : var8) {
                        BuildersKt.launch$default(
                           var3,
                           Dispatchers.getIO() as CoroutineContext,
                           null,
                           (
                              new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var15, var7, var14, var1, var6, null) {
                                 final CompletableDeferred<R> $deferred;
                                 final Object $group;
                                 final DeferredTransform<T, R> $it;
                                 final java.util.List<DeferredTransform<T, R>> $listDeferred;
                                 final Mutex $mutex;
                                 Object L$0;
                                 Object L$1;
                                 Object L$2;
                                 Object L$3;
                                 Object L$4;
                                 int label;

                                 {
                                    super(2, var6);
                                    this.$it = var1;
                                    this.$mutex = var2;
                                    this.$listDeferred = var3;
                                    this.$deferred = var4;
                                    this.$group = var5;
                                 }

                                 public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                    return (new <anonymous constructor>(this.$it, this.$mutex, this.$listDeferred, this.$deferred, this.$group, var2)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                    return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }

                                 // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                                 // $VF: Could not inline inconsistent finally blocks
                                 // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                                 public final Object invokeSuspend(Object var1) {
                                    var var3: Boolean;
                                    var var10000: Exception;
                                    label115: {
                                       var var4: DeferredTransform;
                                       var var5: CompletableDeferred;
                                       var var6: Any;
                                       var var44: Any;
                                       label116: {
                                          var44 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          var3 = true;
                                          if (this.label != 0) {
                                             if (this.label != 1) {
                                                if (this.label != 2) {
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }

                                                var4 = this.L$4 as DeferredTransform;
                                                var5 = this.L$3 as CompletableDeferred;
                                                var6 = this.L$2;
                                                var var8: Mutex = this.L$1 as Mutex;
                                                var44 = this.L$0;

                                                try {
                                                   ResultKt.throwOnFailure(var1);
                                                } catch (Exception var17) {
                                                   var10000 = var17;
                                                   break label115;
                                                }

                                                var1 = var8;
                                                break label116;
                                             }

                                             try {
                                                ResultKt.throwOnFailure(var1);
                                             } catch (Exception var16) {
                                                var10000 = var16;
                                                break label115;
                                             }
                                          } else {
                                             ResultKt.throwOnFailure(var1);

                                             try {
                                                var var38: Deferred = this.$it.getDeferred();
                                                var var35: Continuation = this as Continuation;
                                                this.label = 1;
                                                var4 = (DeferredTransform)var38.await(var35);
                                             } catch (Exception var15) {
                                                var10000 = var15;
                                                break label115;
                                             }

                                             var1 = var4;
                                             if (var4 === var44) {
                                                return var44;
                                             }
                                          }

                                          var var45: Mutex;
                                          var var46: Any;
                                          try {
                                             var45 = this.$mutex;
                                             var6 = this.$group;
                                             var5 = this.$deferred;
                                             var4 = this.$it;
                                             var46 = this as Continuation;
                                             this.L$0 = var1;
                                             this.L$1 = var45;
                                             this.L$2 = var6;
                                             this.L$3 = var5;
                                             this.L$4 = var4;
                                             this.label = 2;
                                             var46 = var45.lock(null, (Continuation)var46);
                                          } catch (Exception var14) {
                                             var10000 = var14;
                                             break label115;
                                          }

                                          if (var46 === var44) {
                                             return var44;
                                          }

                                          var44 = var1;
                                          var1 = var45;
                                       }

                                       label120: {
                                          label91: {
                                             try {
                                                Net.cancelGroup(var6);
                                                if (!var5.isCompleted()) {
                                                   var5.complete(var4.getBlock().invoke(var44));
                                                }
                                             } catch (java.lang.Throwable var13) {
                                                var10000 = var13;
                                                break label91;
                                             }

                                             label88:
                                             try {
                                                break label120;
                                             } catch (java.lang.Throwable var12) {
                                                var10000 = var12;
                                                break label88;
                                             }
                                          }

                                          var var40: java.lang.Throwable = var10000;

                                          try {
                                             var1.unlock(null);
                                             throw var40;
                                          } catch (Exception var10) {
                                             var10000 = var10;
                                             break label115;
                                          }
                                       }

                                       try {
                                          var1.unlock(null);
                                          return Unit.INSTANCE;
                                       } catch (Exception var11) {
                                          var10000 = var11;
                                       }
                                    }

                                    DefaultImpls.cancel$default(this.$it.getDeferred() as Job, null, 1, null);
                                    var var42: java.lang.Iterable = this.$listDeferred;
                                    var var37: Boolean;
                                    if (this.$listDeferred is java.util.Collection && this.$listDeferred.isEmpty()) {
                                       var37 = true;
                                    } else {
                                       var var43: java.util.Iterator = var42.iterator();

                                       while (true) {
                                          var37 = var3;
                                          if (!var43.hasNext()) {
                                             break;
                                          }

                                          if (!(var43.next() as DeferredTransform).getDeferred().isCancelled()) {
                                             var37 = false;
                                             break;
                                          }
                                       }
                                    }

                                    if (var37) {
                                       this.$deferred.completeExceptionally(var10000);
                                    } else if (var10000 !is CancellationException) {
                                       Net.debug(var10000);
                                    }

                                    return Unit.INSTANCE;
                                 }
                              }
                           ) as Function2,
                           2,
                           null
                        );
                     }
                  }

                  var var12: Continuation = this as Continuation;
                  this.label = 1;
                  var3 = (CoroutineScope)var1.await(var12);
                  var1 = var3;
                  if (var3 === var4) {
                     return var4;
                  }
               }

               return var1;
            }
         }
      ) as Function2,
      var2
   );
}

@JvmSynthetic
fun `fastestTransform$default`(var0: java.util.List, var1: Any, var2: Continuation, var3: Int, var4: Any): Any {
   if ((var3 and 2) != 0) {
      var1 = null;
   }

   return fastestTransform(var0, var1, var2);
}

