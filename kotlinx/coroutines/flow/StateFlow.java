package kotlinx.coroutines.flow

interface StateFlow<T> : SharedFlow<T> {
   public val value: Any
}
