package kotlinx.coroutines.flow

fun interface FlowCollector<T> {
   public abstract suspend fun emit(value: Any) {
   }
}
