package kotlinx.coroutines.channels

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope

@JvmSynthetic
// $VF: Class flags could not be determined
internal class ChannelsKt__ChannelsKt {
   @JvmStatic
   public fun <E> SendChannel<E>.trySendBlocking(element: E): ChannelResult<Unit> {
      var var2: Any = var0.trySend-JP2dKIU(var1);
      if (var2 !is ChannelResult.Failed) {
         var var3: Unit = var2 as Unit;
         return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
      } else {
         return (BuildersKt.runBlocking$default(
               null,
               (
                  new Function2<CoroutineScope, Continuation<? super ChannelResult<? extends Unit>>, Object>(var0, var1, null) {
                     final E $element;
                     final SendChannel<E> $this_trySendBlocking;
                     private Object L$0;
                     int label;

                     {
                        super(2, var3);
                        this.$this_trySendBlocking = var1;
                        this.$element = (E)var2;
                     }

                     @Override
                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        var var3: Function2 = new <anonymous constructor>(this.$this_trySendBlocking, this.$element, var2);
                        var3.L$0 = var1;
                        return var3 as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super ChannelResult<Unit>> var2) {
                        return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }

                     // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                     // $VF: Could not inline inconsistent finally blocks
                     // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                     @Override
                     public final Object invokeSuspend(Object var1) {
                        label42: {
                           var var10000: java.lang.Throwable;
                           label41: {
                              var var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label != 0) {
                                 if (this.label != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 try {
                                    ResultKt.throwOnFailure(var1);
                                 } catch (java.lang.Throwable var8) {
                                    var10000 = var8;
                                    break label41;
                                 }
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 var1 = this.L$0 as CoroutineScope;
                                 var var5: SendChannel = this.$this_trySendBlocking;
                                 var var4: Any = this.$element;

                                 try {
                                    var1 = Result.Companion;
                                    this.label = 1;
                                    if (var5.send(var4, this) === var3) {
                                       return var3;
                                    }
                                 } catch (java.lang.Throwable var7) {
                                    var10000 = var7;
                                    break label41;
                                 }
                              }

                              label33:
                              try {
                                 var1 = Result.constructor-impl(Unit.INSTANCE);
                                 break label42;
                              } catch (java.lang.Throwable var6) {
                                 var10000 = var6;
                                 break label33;
                              }
                           }

                           var var23: Result.Companion = Result.Companion;
                           var1 = Result.constructor-impl(ResultKt.createFailure(var10000));
                        }

                        if (Result.isSuccess-impl(var1)) {
                           var1 = ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
                        } else {
                           var1 = ChannelResult.Companion.closed-JP2dKIU(Result.exceptionOrNull-impl(var1));
                        }

                        return ChannelResult.box-impl(var1);
                     }
                  }
               ) as Function2,
               1,
               null
            ) as ChannelResult)
            .unbox-impl();
      }
   }
}
