package kotlinx.coroutines.internal

interface ThreadSafeHeapNode {
   public var heap: ThreadSafeHeap<*>?
      internal final set
   public var index: Int
      internal final set
}
