package kotlinx.coroutines

fun interface DisposableHandle {
   public abstract fun dispose() {
   }
}
