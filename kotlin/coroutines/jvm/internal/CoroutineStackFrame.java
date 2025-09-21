package kotlin.coroutines.jvm.internal

interface CoroutineStackFrame {
   public val callerFrame: CoroutineStackFrame?

   public abstract fun getStackTraceElement(): StackTraceElement? {
   }
}
