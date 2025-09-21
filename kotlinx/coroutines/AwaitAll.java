package kotlinx.coroutines

import java.util.ArrayList
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlinx.atomicfu.AtomicInt
import kotlinx.atomicfu.AtomicRef

private class AwaitAll<T>(vararg deferreds: Any) {
   @JvmStatic
   private AtomicIntegerFieldUpdater notCompletedCount$FU = AtomicIntegerFieldUpdater.newUpdater(AwaitAll.class, "notCompletedCount");
   private Deferred<T>[] deferreds;
   @Volatile
   @Volatile
   private int notCompletedCount;

   private final val deferreds: Array<out Deferred<Any>>
   private final val notCompletedCount: AtomicInt

   init {
      this.deferreds = var1;
      this.notCompletedCount = var1.length;
   }

   public suspend fun await(): List<Any> {
      var var6: CancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      var6.initCancellability();
      var var5: CancellableContinuation = var6;
      var var4: Int = access$getDeferreds$p(this).length;
      var var7: Array<AwaitAll.AwaitAllNode> = new AwaitAll.AwaitAllNode[var4];

      for (int var2 = 0; var2 < var4; var2++) {
         var var9: Deferred = access$getDeferreds$p(this)[var2];
         var9.start();
         var var8: AwaitAll.AwaitAllNode = new AwaitAll.AwaitAllNode(this, var5);
         var8.setHandle(var9.invokeOnCompletion(var8));
         var7[var2] = var8;
      }

      var var12: AwaitAll.DisposeHandlersOnCancel = new AwaitAll.DisposeHandlersOnCancel(this, var7);

      for (int var10 = 0; var10 < var4; var10++) {
         var7[var10].setDisposer(var12);
      }

      if (var5.isCompleted()) {
         var12.disposeAll();
      } else {
         var5.invokeOnCancellation(var12);
      }

      var var11: Any = var6.getResult();
      if (var11 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var11;
   }

   private inner class AwaitAllNode(continuation: CancellableContinuation<List<Any>>) : JobNode {
      @JvmStatic
      private AtomicReferenceFieldUpdater _disposer$FU = AtomicReferenceFieldUpdater.newUpdater(AwaitAll.AwaitAllNode.class, Object.class, "_disposer");
      @Volatile
      @Volatile
      private Object _disposer;
      AwaitAll<T> this$0;

      private final val _disposer: AtomicRef<kotlinx.coroutines.AwaitAll.DisposeHandlersOnCancel?>
      private final val continuation: CancellableContinuation<List<Any>>
      public final var disposer: kotlinx.coroutines.AwaitAll.DisposeHandlersOnCancel?
         public final get() {
            return _disposer$FU.get(this) as AwaitAll.DisposeHandlersOnCancel;
         }

         public final set(value) {
            _disposer$FU.set(this, var1);
         }

      public final lateinit var handle: DisposableHandle
         internal set

      init {
         this.this$0 = var1;
         this.continuation = var2;
      }

      public override operator fun invoke(cause: Throwable?) {
         if (var1 != null) {
            var var6: AwaitAll.DisposeHandlersOnCancel = (AwaitAll.DisposeHandlersOnCancel)this.continuation.tryResumeWithException(var1);
            if (var6 != null) {
               this.continuation.completeResume(var6);
               var6 = this.getDisposer();
               if (var6 != null) {
                  var6.disposeAll();
               }
            }
         } else if (AwaitAll.access$getNotCompletedCount$FU$p().decrementAndGet(this.this$0) == 0) {
            var var8: Continuation = this.continuation;
            var var4: Array<Deferred> = AwaitAll.access$getDeferreds$p(this.this$0);
            var var5: java.util.Collection = new ArrayList(var4.length);
            var var2: Int = 0;

            for (int var3 = var4.length; var2 < var3; var2++) {
               var5.add(var4[var2].getCompleted());
            }

            var var9: java.util.List = var5 as java.util.List;
            var var10: Result.Companion = Result.Companion;
            var8.resumeWith(Result.constructor-impl(var9));
         }
      }
   }

   private inner class DisposeHandlersOnCancel(vararg nodes: Any) : CancelHandler {
      private AwaitAll<T>.AwaitAllNode[] nodes;
      AwaitAll<T> this$0;

      private final val nodes: Array<kotlinx.coroutines.AwaitAll.AwaitAllNode>

      init {
         this.this$0 = var1;
         this.nodes = var2;
      }

      public fun disposeAll() {
         var var3: Array<AwaitAll.AwaitAllNode> = this.nodes;
         var var2: Int = this.nodes.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3[var1].getHandle().dispose();
         }
      }

      public override operator fun invoke(cause: Throwable?) {
         this.disposeAll();
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("DisposeHandlersOnCancel[");
         var1.append(this.nodes);
         var1.append(']');
         return var1.toString();
      }
   }
}
