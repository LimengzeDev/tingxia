package kotlinx.coroutines.flow

interface MutableStateFlow<T> : StateFlow<T>, MutableSharedFlow<T> {
   public var value: Any
      internal final set

   public abstract fun compareAndSet(expect: Any, update: Any): Boolean {
   }
}
