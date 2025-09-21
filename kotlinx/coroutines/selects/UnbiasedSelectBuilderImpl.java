package kotlinx.coroutines.selects

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.CoroutineStart

internal class UnbiasedSelectBuilderImpl<R>(uCont: Continuation<Any>) : UnbiasedSelectImplementation(var1.getContext()) {
   private final val cont: CancellableContinuationImpl<Any>

   init {
      this.cont = new CancellableContinuationImpl<>(IntrinsicsKt.intercepted(var1), 1);
   }

   internal fun handleBuilderException(e: Throwable) {
      var var2: Continuation = this.cont;
      var var3: Result.Companion = Result.Companion;
      var2.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1)));
   }

   internal fun initSelectResult(): Any? {
      if (this.cont.isCompleted()) {
         return this.cont.getResult();
      } else {
         BuildersKt.launch$default(
            CoroutineScopeKt.CoroutineScope(this.getContext()),
            null,
            CoroutineStart.UNDISPATCHED,
            (
               new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
                  int label;
                  final UnbiasedSelectBuilderImpl<R> this$0;

                  {
                     super(2, var2);
                     this.this$0 = var1;
                  }

                  @Override
                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return new <anonymous constructor>(this.this$0, var2);
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public final Object invokeSuspend(Object var1) {
                     label33: {
                        var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000: java.lang.Throwable;
                        if (this.label != 0) {
                           if (this.label != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           label26:
                           try {
                              ResultKt.throwOnFailure(var1);
                              break label33;
                           } catch (java.lang.Throwable var5) {
                              var10000 = var5;
                              break label26;
                           }
                        } else {
                           label36: {
                              ResultKt.throwOnFailure(var1);

                              var var13: UnbiasedSelectBuilderImpl;
                              try {
                                 var13 = this.this$0;
                                 var1 = this;
                                 this.label = 1;
                                 var13 = (UnbiasedSelectBuilderImpl)var13.doSelect(var1);
                              } catch (java.lang.Throwable var6) {
                                 var10000 = var6;
                                 break label36;
                              }

                              var1 = var13;
                              if (var13 === var4) {
                                 return var4;
                              }
                              break label33;
                           }
                        }

                        SelectOldKt.access$resumeUndispatchedWithException(UnbiasedSelectBuilderImpl.access$getCont$p(this.this$0), var10000);
                        return Unit.INSTANCE;
                     }

                     SelectOldKt.access$resumeUndispatched(UnbiasedSelectBuilderImpl.access$getCont$p(this.this$0), var1);
                     return Unit.INSTANCE;
                  }
               }
            ) as Function2,
            1,
            null
         );
         return this.cont.getResult();
      }
   }
}
