package _COROUTINE

internal class ArtificialStackFrames {
   public fun coroutineBoundary(): StackTraceElement {
      return CoroutineDebuggingKt.access$artificialFrame(new Exception(), "_BOUNDARY");
   }

   public fun coroutineCreation(): StackTraceElement {
      return CoroutineDebuggingKt.access$artificialFrame(new Exception(), "_CREATION");
   }
}
