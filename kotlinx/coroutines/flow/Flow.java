package kotlinx.coroutines.flow

interface Flow<T> {
   public abstract suspend fun collect(collector: FlowCollector<Any>) {
   }
}
