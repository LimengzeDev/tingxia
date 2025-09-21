package kotlinx.coroutines.channels

import kotlin.contracts.InvocationKind
import kotlin.jvm.functions.Function1

@Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
@JvmSynthetic
public fun <E> Channel(capacity: Int): Channel<E> {
   return Channel$default(var0, null, null, 6, null);
}

public fun <E> Channel(capacity: Int, onBufferOverflow: BufferOverflow, onUndeliveredElement: ((E) -> Unit)?): Channel<E> {
   var var6: Channel;
   if (var0 != -2) {
      if (var0 != -1) {
         if (var0 != 0) {
            if (var0 != Integer.MAX_VALUE) {
               var var5: BufferedChannel;
               if (var1 === BufferOverflow.SUSPEND) {
                  var5 = new BufferedChannel(var0, var2);
               } else {
                  var5 = new ConflatedBufferedChannel(var0, var1, var2);
               }

               var6 = var5;
            } else {
               var6 = new BufferedChannel(Integer.MAX_VALUE, var2);
            }
         } else {
            var var7: BufferedChannel;
            if (var1 === BufferOverflow.SUSPEND) {
               var7 = new BufferedChannel(0, var2);
            } else {
               var7 = new ConflatedBufferedChannel(1, var1, var2);
            }

            var6 = var7;
         }
      } else {
         var var4: Boolean = false;
         if (var1 === BufferOverflow.SUSPEND) {
            var4 = true;
         }

         if (!var4) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
         }

         var6 = new ConflatedBufferedChannel(1, BufferOverflow.DROP_OLDEST, var2);
      }
   } else {
      var var8: BufferedChannel;
      if (var1 === BufferOverflow.SUSPEND) {
         var8 = new BufferedChannel(Channel.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core(), var2);
      } else {
         var8 = new ConflatedBufferedChannel(1, var1, var2);
      }

      var6 = var8;
   }

   return var6;
}

@JvmSynthetic
fun `Channel$default`(var0: Int, var1: Int, var2: Any): Channel {
   if ((var1 and 1) != 0) {
      var0 = 0;
   }

   return Channel(var0);
}

@JvmSynthetic
fun `Channel$default`(var0: Int, var1: BufferOverflow, var2: Function1, var3: Int, var4: Any): Channel {
   if ((var3 and 1) != 0) {
      var0 = 0;
   }

   if ((var3 and 2) != 0) {
      var1 = BufferOverflow.SUSPEND;
   }

   if ((var3 and 4) != 0) {
      var2 = null;
   }

   return Channel(var0, var1, var2);
}

public inline fun <T> ChannelResult<T>.getOrElse(onFailure: (Throwable?) -> T): T {
   contract {
      callsInPlace(onFailure, InvocationKind.AT_MOST_ONCE)
   }

   var var2: Any = var0;
   if (var0 is ChannelResult.Failed) {
      var2 = var1.invoke(ChannelResult.exceptionOrNull-impl(var0));
   }

   return (T)var2;
}

public inline fun <T> ChannelResult<T>.onClosed(action: (Throwable?) -> Unit): ChannelResult<T> {
   contract {
      callsInPlace(action, InvocationKind.AT_MOST_ONCE)
   }

   if (var0 is ChannelResult.Closed) {
      var1.invoke(ChannelResult.exceptionOrNull-impl(var0));
   }

   return var0;
}

public inline fun <T> ChannelResult<T>.onFailure(action: (Throwable?) -> Unit): ChannelResult<T> {
   contract {
      callsInPlace(action, InvocationKind.AT_MOST_ONCE)
   }

   if (var0 is ChannelResult.Failed) {
      var1.invoke(ChannelResult.exceptionOrNull-impl(var0));
   }

   return var0;
}

public inline fun <T> ChannelResult<T>.onSuccess(action: (T) -> Unit): ChannelResult<T> {
   contract {
      callsInPlace(action, InvocationKind.AT_MOST_ONCE)
   }

   if (var0 !is ChannelResult.Failed) {
      var1.invoke(var0);
   }

   return var0;
}

