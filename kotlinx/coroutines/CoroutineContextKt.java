package kotlinx.coroutines

import kotlin.coroutines.Continuation
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.jvm.internal.CoroutineStackFrame
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.InlineMarker
import kotlin.jvm.internal.Ref
import kotlinx.coroutines.internal.ThreadContextKt

private const val DEBUG_THREAD_NAME_SEPARATOR: String = " @"
internal final val coroutineName: String?
   internal final get() {
      if (!DebugKt.getDEBUG()) {
         return null;
      } else {
         var var2: CoroutineId = var0.get(CoroutineId.Key);
         if (var2 == null) {
            return null;
         } else {
            label16: {
               var var3: CoroutineName = var0.get(CoroutineName.Key);
               if (var3 != null) {
                  var var1: java.lang.String = var3.getName();
                  var4 = var1;
                  if (var1 != null) {
                     break label16;
                  }
               }

               var4 = "coroutine";
            }

            var var5: StringBuilder = new StringBuilder();
            var5.append(var4);
            var5.append('#');
            var5.append(var2.getId());
            return var5.toString();
         }
      }
   }


private fun foldCopies(originalContext: CoroutineContext, appendContext: CoroutineContext, isNewCoroutine: Boolean): CoroutineContext {
   var var3: Boolean = hasCopyableElements(var0);
   var var4: Boolean = hasCopyableElements(var1);
   if (!var3 && !var4) {
      return var0.plus(var1);
   } else {
      var var5: Ref.ObjectRef = new Ref.ObjectRef();
      var5.element = (T)var1;
      var0 = var0.fold(EmptyCoroutineContext.INSTANCE, (new Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext>(var5, var2) {
         final boolean $isNewCoroutine;
         final Ref.ObjectRef<CoroutineContext> $leftoverContext;

         {
            super(2);
            this.$leftoverContext = var1;
            this.$isNewCoroutine = var2;
         }

         public final CoroutineContext invoke(CoroutineContext var1, CoroutineContext.Element var2) {
            if (var2 !is CopyableThreadContextElement) {
               return var1.plus(var2);
            } else {
               var var5: CoroutineContext.Element = this.$leftoverContext.element.get((CoroutineContext.Key<CoroutineContext.Element>)var2.getKey());
               if (var5 == null) {
                  var var7: CopyableThreadContextElement = var2 as CopyableThreadContextElement;
                  var var6: CopyableThreadContextElement = var2 as CopyableThreadContextElement;
                  if (this.$isNewCoroutine) {
                     var6 = var7.copyForChild();
                  }

                  return var1.plus(var6);
               } else {
                  this.$leftoverContext.element = this.$leftoverContext.element.minusKey(var2.getKey());
                  return var1.plus((var2 as CopyableThreadContextElement).mergeForChild(var5));
               }
            }
         }
      }) as Function2<? super CoroutineContext, ? super CoroutineContext.Element, ? extends CoroutineContext>);
      if (var4) {
         var5.element = (T)(var5.element as CoroutineContext).fold(EmptyCoroutineContext.INSTANCE, <unrepresentable>.INSTANCE);
      }

      return var0.plus(var5.element as CoroutineContext);
   }
}

private fun CoroutineContext.hasCopyableElements(): Boolean {
   return var0.fold(false, <unrepresentable>.INSTANCE);
}

public fun CoroutineContext.newCoroutineContext(addedContext: CoroutineContext): CoroutineContext {
   return if (!hasCopyableElements(var1)) var0.plus(var1) else foldCopies(var0, var1, false);
}

public fun CoroutineScope.newCoroutineContext(context: CoroutineContext): CoroutineContext {
   var var2: CoroutineContext = foldCopies(var0.getCoroutineContext(), var1, true);
   var var3: CoroutineContext;
   if (DebugKt.getDEBUG()) {
      var3 = var2.plus(new CoroutineId(DebugKt.getCOROUTINE_ID().incrementAndGet()));
   } else {
      var3 = var2;
   }

   var1 = var3;
   if (var2 != Dispatchers.getDefault()) {
      var1 = var3;
      if (var2.get(ContinuationInterceptor.Key) == null) {
         var1 = var3.plus(Dispatchers.getDefault());
      }
   }

   return var1;
}

internal tailrec fun CoroutineStackFrame.undispatchedCompletion(): UndispatchedCoroutine<*>? {
   while (!(var0 instanceof DispatchedCoroutine)) {
      var var1: CoroutineStackFrame = var0.getCallerFrame();
      if (var1 == null) {
         return null;
      }

      var0 = var1;
      if (var1 is UndispatchedCoroutine) {
         return var1 as UndispatchedCoroutine<?>;
      }
   }

   return null;
}

internal fun Continuation<*>.updateUndispatchedCompletion(context: CoroutineContext, oldValue: Any?): UndispatchedCoroutine<*>? {
   if (var0 !is CoroutineStackFrame) {
      return null;
   } else {
      var var3: Boolean;
      if (var1.get(UndispatchedMarker.INSTANCE) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         return null;
      } else {
         var var4: UndispatchedCoroutine = undispatchedCompletion(var0 as CoroutineStackFrame);
         if (var4 != null) {
            var4.saveThreadContext(var1, var2);
         }

         return var4;
      }
   }
}

internal inline fun <T> withContinuationContext(continuation: Continuation<*>, countOrElement: Any?, block: () -> T): T {
   label46: {
      var var3: CoroutineContext = var0.getContext();
      var1 = ThreadContextKt.updateThreadContext(var3, var1);
      var var6: UndispatchedCoroutine;
      if (var1 != ThreadContextKt.NO_THREAD_ELEMENTS) {
         var6 = updateUndispatchedCompletion(var0, var3, var1);
      } else {
         var6 = null;
      }

      try {
         var var8: Any = var2.invoke();
      } catch (java.lang.Throwable var4) {
         InlineMarker.finallyStart(1);
         if (var6 == null || var6.clearThreadContext()) {
            ThreadContextKt.restoreThreadContext(var3, var1);
         }

         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      if (var6 == null || var6.clearThreadContext()) {
         ThreadContextKt.restoreThreadContext(var3, var1);
      }

      InlineMarker.finallyEnd(1);
   }
}

internal inline fun <T> withCoroutineContext(context: CoroutineContext, countOrElement: Any?, block: () -> T): T {
   label13: {
      var1 = ThreadContextKt.updateThreadContext(var0, var1);

      try {
         var var6: Any = var2.invoke();
      } catch (java.lang.Throwable var3) {
         InlineMarker.finallyStart(1);
         ThreadContextKt.restoreThreadContext(var0, var1);
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      ThreadContextKt.restoreThreadContext(var0, var1);
      InlineMarker.finallyEnd(1);
   }
}

