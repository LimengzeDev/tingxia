package kotlinx.coroutines.flow

import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl
import kotlinx.coroutines.flow.internal.FusibleFlow

@JvmSynthetic
// $VF: Class flags could not be determined
internal class FlowKt__ContextKt {
   @JvmStatic
   public fun <T> Flow<T>.buffer(capacity: Int, onBufferOverflow: BufferOverflow): Flow<T> {
      var var3: Boolean;
      if (var1 < 0 && var1 != -2 && var1 != -1) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (var3) {
         var3 = true;
         if (var1 == -1) {
            if (var2 === BufferOverflow.SUSPEND) {
               var3 = true;
            } else {
               var3 = false;
            }
         }

         if (var3) {
            if (var1 == -1) {
               var2 = BufferOverflow.DROP_OLDEST;
               var1 = 0;
            }

            if (var0 is FusibleFlow) {
               var0 = FusibleFlow.DefaultImpls.fuse$default(var0 as FusibleFlow, null, var1, var2, 1, null);
            } else {
               var0 = new ChannelFlowOperatorImpl(var0, null, var1, var2, 2, null);
            }

            return var0;
         } else {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
         }
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ");
         var5.append(var1);
         throw new IllegalArgumentException(var5.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.cancellable(): Flow<T> {
      if (var0 !is CancellableFlow) {
         var0 = new CancellableFlowImpl(var0);
      }

      return var0;
   }

   @JvmStatic
   private fun checkFlowContext(context: CoroutineContext) {
      var var1: Boolean;
      if (var0.get(Job.Key) == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("Flow context cannot contain job in it. Had ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString().toString());
      }
   }

   @JvmStatic
   public fun <T> Flow<T>.conflate(): Flow<T> {
      return FlowKt.buffer$default(var0, -1, null, 2, null);
   }

   @JvmStatic
   public fun <T> Flow<T>.flowOn(context: CoroutineContext): Flow<T> {
      checkFlowContext$FlowKt__ContextKt(var1);
      if (!(var1 == EmptyCoroutineContext.INSTANCE)) {
         if (var0 is FusibleFlow) {
            var0 = FusibleFlow.DefaultImpls.fuse$default(var0 as FusibleFlow, var1, 0, null, 6, null);
         } else {
            var0 = new ChannelFlowOperatorImpl(var0, var1, 0, null, 12, null);
         }
      }

      return var0;
   }
}
