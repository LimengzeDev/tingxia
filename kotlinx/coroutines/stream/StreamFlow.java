package kotlinx.coroutines.stream

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.stream.Stream
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlinx.atomicfu.AtomicBoolean
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector

private class StreamFlow<T>(stream: Stream<Any>) : Flow<T> {
   @JvmStatic
   private AtomicIntegerFieldUpdater consumed$FU = AtomicIntegerFieldUpdater.newUpdater(StreamFlow.class, "consumed");
   @Volatile
   @Volatile
   private int consumed;

   private final val consumed: AtomicBoolean
   private final val stream: Stream<Any>

   init {
      this.stream = var1;
      this.consumed = 0;
   }

   public override suspend fun collect(collector: FlowCollector<Any>) {
      var var4: Any;
      label104: {
         if (var2 is <unrepresentable>) {
            var4 = var2 as <unrepresentable>;
            if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               ((<unrepresentable>)var4).label += Integer.MIN_VALUE;
               break label104;
            }
         }

         var4 = new ContinuationImpl(this, (Continuation<? super <unrepresentable>>)var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;
            final StreamFlow<T> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Override
            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.collect(null, this);
            }
         };
      }

      label98: {
         var var10000: java.lang.Throwable;
         label97: {
            var var8: Any = ((<unrepresentable>)var4).result;
            var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var5: Any;
            var var6: java.util.Iterator;
            var var99: StreamFlow;
            if (((<unrepresentable>)var4).label != 0) {
               if (((<unrepresentable>)var4).label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var6 = ((<unrepresentable>)var4).L$2 as java.util.Iterator;
               var5 = ((<unrepresentable>)var4).L$1 as FlowCollector;
               var99 = ((<unrepresentable>)var4).L$0 as StreamFlow;
               var1 = ((<unrepresentable>)var4).L$0 as StreamFlow;

               try {
                  ResultKt.throwOnFailure(var8);
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label97;
               }
            } else {
               ResultKt.throwOnFailure(var8);
               if (!consumed$FU.compareAndSet(this, 0, 1)) {
                  throw new IllegalStateException("Stream.consumeAsFlow can be collected only once".toString());
               }

               try {
                  var6 = this.stream.iterator();
               } catch (java.lang.Throwable var16) {
                  break label98;
               }

               var99 = this;
               var5 = var1;
            }

            while (true) {
               var1 = var99;

               label110: {
                  try {
                     if (!var6.hasNext()) {
                        break label110;
                     }
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break;
                  }

                  var1 = var99;

                  try {
                     var8 = var6.next();
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break;
                  }

                  var1 = var99;

                  try {
                     ((<unrepresentable>)var4).L$0 = var99;
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break;
                  }

                  var1 = var99;

                  try {
                     ((<unrepresentable>)var4).L$1 = var5;
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break;
                  }

                  var1 = var99;

                  try {
                     ((<unrepresentable>)var4).L$2 = var6;
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break;
                  }

                  var1 = var99;

                  try {
                     ((<unrepresentable>)var4).label = 1;
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break;
                  }

                  var1 = var99;

                  try {
                     var8 = ((FlowCollector<Object>)var5).emit(var8, (Continuation<? super Unit>)var4);
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break;
                  }

                  if (var8 === var7) {
                     return var7;
                  }
                  continue;
               }

               var99.stream.close();
               return Unit.INSTANCE;
            }
         }

         var2 = var10000;
      }

      ((StreamFlow)var1).stream.close();
      throw var2;
   }
}
