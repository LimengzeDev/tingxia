package kotlin.coroutines.jvm.internal

import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

private class RunSuspend : Continuation<Unit> {
   public open val context: CoroutineContext
      public open get() {
         return EmptyCoroutineContext.INSTANCE;
      }

   public final var result: Result<Unit>?
      internal set


   public fun await() {
      synchronized (this){} // $VF: monitorenter 

      label30: {
         var var10000: java.lang.Throwable;
         while (true) {
            var var1: Result;
            try {
               var1 = this.result;
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break;
            }

            if (var1 == null) {
               try {
                  this.wait();
               } catch (java.lang.Throwable var2) {
                  var10000 = var2;
                  break;
               }
            } else {
               try {
                  ResultKt.throwOnFailure(var1.unbox-impl());
                  break label30;
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   public override fun resumeWith(result: Result<Unit>) {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.result = Result.box-impl(var1);
            this.notifyAll();
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }
}
