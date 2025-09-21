package kotlinx.coroutines.android

import android.os.Handler
import android.os.Looper
import android.os.Build.VERSION
import android.os.Handler.Callback
import android.view.Choreographer
import java.lang.reflect.Constructor
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.CancellableContinuationImpl
import kotlinx.coroutines.Dispatchers

private const val MAX_DELAY: Long = 4611686018427387903L
internal final val Main: HandlerDispatcher?
private final var choreographer: Choreographer?

@JvmSynthetic
fun `$r8$lambda$JvkVT-pCVfLu3tzMCeYQAqDm6wU`(var0: CancellableContinuation, var1: Long) {
   postFrameCallback$lambda$6(var0, var1);
}

@JvmSynthetic
fun `access$awaitFrameSlowPath`(var0: Continuation): Any {
   return awaitFrameSlowPath(var0);
}

@JvmSynthetic
fun `access$postFrameCallback`(var0: Choreographer, var1: CancellableContinuation) {
   postFrameCallback(var0, var1);
}

@JvmSynthetic
fun `access$updateChoreographerAndPostFrameCallback`(var0: CancellableContinuation) {
   updateChoreographerAndPostFrameCallback(var0);
}

internal fun Looper.asHandler(async: Boolean): Handler {
   if (!var1 || VERSION.SDK_INT < 16) {
      return new Handler(var0);
   } else if (VERSION.SDK_INT >= 28) {
      var var4: Any = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, var0);
      return var4 as Handler;
   } else {
      var var2: Constructor;
      try {
         var2 = Handler.class.getDeclaredConstructor(Looper.class, Callback.class, boolean.class);
      } catch (NoSuchMethodException var3) {
         return new Handler(var0);
      }

      return var2.newInstance(var0, null, true) as Handler;
   }
}

public suspend fun awaitFrame(): Long {
   var var1: Choreographer = choreographer;
   if (choreographer != null) {
      var var2: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var0), 1);
      var2.initCancellability();
      access$postFrameCallback(var1, var2);
      var1 = (Choreographer)var2.getResult();
      if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var0);
      }

      return var1;
   } else {
      return awaitFrameSlowPath(var0);
   }
}

private suspend fun awaitFrameSlowPath(): Long {
   var var2: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var0), 1);
   var2.initCancellability();
   var var1: CancellableContinuation = var2;
   if (Looper.myLooper() === Looper.getMainLooper()) {
      access$updateChoreographerAndPostFrameCallback(var1);
   } else {
      Dispatchers.getMain().dispatch(var1.getContext(), new Runnable(var1) {
         final CancellableContinuation $cont$inlined;

         {
            this.$cont$inlined = var1;
         }

         @Override
         public final void run() {
            HandlerDispatcherKt.access$updateChoreographerAndPostFrameCallback(this.$cont$inlined);
         }
      });
   }

   var1 = (CancellableContinuation)var2.getResult();
   if (var1 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
      DebugProbesKt.probeCoroutineSuspended(var0);
   }

   return var1;
}

fun from(var0: Handler): HandlerDispatcher {
   return from$default(var0, null, 1, null);
}

public fun Handler.asCoroutineDispatcher(name: String?): HandlerDispatcher {
   return new HandlerContext(var0, var1);
}

@JvmSynthetic
fun `from$default`(var0: Handler, var1: java.lang.String, var2: Int, var3: Any): HandlerDispatcher {
   if ((var2 and 1) != 0) {
      var1 = null;
   }

   return from(var0, var1);
}

@Deprecated(level = DeprecationLevel.HIDDEN, message = "Use Dispatchers.Main instead")
@JvmSynthetic
fun `getMain$annotations`() {
}

private fun postFrameCallback(choreographer: Choreographer, cont: CancellableContinuation<Long>) {
   var0.postFrameCallback(new HandlerDispatcherKt$$ExternalSyntheticLambda0(var1));
}

fun `postFrameCallback$lambda$6`(var0: CancellableContinuation, var1: Long) {
   var0.resumeUndispatched(Dispatchers.getMain(), var1);
}

private fun updateChoreographerAndPostFrameCallback(cont: CancellableContinuation<Long>) {
   var var1: Choreographer = choreographer;
   if (choreographer == null) {
      var1 = Choreographer.getInstance();
      choreographer = var1;
   }

   postFrameCallback(var1, var0);
}

