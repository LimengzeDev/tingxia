package kotlin.collections

private open class ReversedListReadOnly<T>(delegate: List<Any>) : AbstractList<T> {
   private final val delegate: List<Any>
   public open val size: Int
      public open get() {
         return this.delegate.size();
      }


   init {
      this.delegate = var1;
   }

   public override operator fun get(index: Int): Any {
      return this.delegate.get(CollectionsKt__ReversedViewsKt.access$reverseElementIndex(this, var1));
   }
}
