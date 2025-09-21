package com.drake.net.scope

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Lifecycle.Event
import com.drake.net.Net
import com.drake.net.NetConfig
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorKt

open class NetCoroutineScope(lifecycleOwner: LifecycleOwner?, lifeEvent: Event, dispatcher: CoroutineDispatcher) : AndroidScope(var1, var2, var3) {
   protected final var preview: ((CoroutineScope, Continuation<Unit>) -> Any?)?
      internal set
   protected final var previewBreakError: Boolean
      protected final get() {
         var var1: Boolean;
         if (this.getPreviewSucceed()) {
            var1 = this.previewBreakError;
         } else {
            var1 = false;
         }

         return var1;
      }

      internal set
   protected final var previewBreakLoading: Boolean
      internal set
   protected final var previewEnabled: Boolean = true
      internal set
   protected final var previewSucceed: Boolean
      protected final get() {
         var var1: Boolean;
         if (this.preview != null) {
            var1 = this.previewSucceed;
         } else {
            var1 = false;
         }

         return var1;
      }

      internal set

   open fun NetCoroutineScope() {
      this(null, null, null, 7, null);
   }

   init {
      this.previewBreakLoading = true;
   }

   public override fun cancel(cause: CancellationException?) {
      Net.cancelGroup(this.getScopeGroup());
      super.cancel(var1);
   }

   protected override fun catch(e: Throwable) {
      var var2: Function2 = this.getCatch();
      var var3: Unit;
      if (var2 != null) {
         var2.invoke(this, var1);
         var3 = Unit.INSTANCE;
      } else {
         var3 = null;
      }

      if (var3 == null && !this.getPreviewBreakError()) {
         this.handleError(var1);
      }
   }

   public override fun handleError(e: Throwable) {
      NetConfig.INSTANCE.getErrorHandler().onError(var1);
   }

   public open fun launch(block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
      BuildersKt.launch$default(
            this,
            EmptyCoroutineContext.INSTANCE as CoroutineContext,
            null,
            (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, null) {
               final Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
               private Object L$0;
               int label;
               final NetCoroutineScope this$0;

               {
                  super(2, var3);
                  this.this$0 = var1;
                  this.$block = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.this$0, this.$block, var2);
                  var3.L$0 = var1;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     var var3: CoroutineScope = this.L$0 as CoroutineScope;
                     ResultKt.throwOnFailure(var1);
                     var1 = var3;
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var var8: CoroutineScope = this.L$0 as CoroutineScope;
                     this.this$0.start();
                     var1 = var8;
                     if (this.this$0.getPreview() != null) {
                        var1 = var8;
                        if (this.this$0.getPreviewEnabled()) {
                           var var5: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                              private Object L$0;
                              Object L$1;
                              int label;
                              final NetCoroutineScope this$0;

                              {
                                 super(2, var2);
                                 this.this$0 = var1;
                              }

                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 var var3: Function2 = new <anonymous constructor>(this.this$0, var2);
                                 var3.L$0 = var1;
                                 return var3 as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                              public final Object invokeSuspend(Object var1) {
                                 var var3: Boolean;
                                 var var5: NetCoroutineScope;
                                 label73: {
                                    label72: {
                                       var var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       label71:
                                       if (this.label != 0) {
                                          if (this.label != 1) {
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }

                                          var6 = this.L$1 as NetCoroutineScope;
                                          var5 = this.L$0 as NetCoroutineScope;

                                          try {
                                             ResultKt.throwOnFailure(var1);
                                          } catch (Exception var9) {
                                             break label71;
                                          }

                                          var1 = (NetCoroutineScope)var6;
                                          break label72;
                                       } else {
                                          label77: {
                                             ResultKt.throwOnFailure(var1);
                                             var var8: CoroutineScope = this.L$0 as CoroutineScope;
                                             var1 = this.this$0;
                                             var5 = this.this$0;

                                             var var7: Function2;
                                             try {
                                                var7 = var1.getPreview();
                                             } catch (Exception var14) {
                                                break label77;
                                             }

                                             var5 = var1;
                                             var3 = true;
                                             if (var7 == null) {
                                                break label73;
                                             }

                                             var5 = var1;

                                             try {
                                                this.L$0 = var1;
                                             } catch (Exception var13) {
                                                break label77;
                                             }

                                             var5 = var1;

                                             try {
                                                this.L$1 = var1;
                                             } catch (Exception var12) {
                                                break label77;
                                             }

                                             var5 = var1;

                                             try {
                                                this.label = 1;
                                             } catch (Exception var11) {
                                                break label77;
                                             }

                                             var5 = var1;

                                             try {
                                                var18 = var7.invoke(var8, this);
                                             } catch (Exception var10) {
                                                break label77;
                                             }

                                             if (var18 === var6) {
                                                return var6;
                                             }
                                             break label72;
                                          }
                                       }

                                       var3 = false;
                                       break label73;
                                    }

                                    var5 = var1;
                                    var3 = true;
                                 }

                                 var5.setPreviewSucceed(var3);
                                 this.this$0.previewFinish(this.this$0.getPreviewSucceed());
                                 return Unit.INSTANCE;
                              }
                           }) as Function2;
                           var var6: Continuation = this as Continuation;
                           this.L$0 = var8;
                           this.label = 1;
                           var1 = var8;
                           if (SupervisorKt.supervisorScope(var5, var6) === var4) {
                              return var4;
                           }
                        }
                     }
                  }

                  var var9: Function2 = this.$block;
                  this.L$0 = null;
                  this.label = 2;
                  return if (var9.invoke(var1, this) === var4) var4 else Unit.INSTANCE;
               }
            }) as Function2,
            2,
            null
         )
         .invokeOnCompletion((new Function1<java.lang.Throwable, Unit>(this) {
            final NetCoroutineScope this$0;

            {
               super(1);
               this.this$0 = var1;
            }

            public final void invoke(java.lang.Throwable var1) {
               this.this$0.finally(var1);
            }
         }) as Function1);
      return this;
   }

   public fun preview(breakError: Boolean, breakLoading: Boolean, block: (CoroutineScope, Continuation<Unit>) -> Any?): AndroidScope {
      this.previewBreakError = var1;
      this.previewBreakLoading = var2;
      this.preview = var3;
      return this;
   }

   protected open fun previewFinish(succeed: Boolean) {
      this.previewEnabled = false;
   }

   protected open fun start() {
   }
}
