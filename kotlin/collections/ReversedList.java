package kotlin.collections

private class ReversedList<T>(delegate: MutableList<Any>) : AbstractMutableList<T> {
   private final val delegate: MutableList<Any>
   public open val size: Int
      public open get() {
         return this.delegate.size();
      }


   init {
      this.delegate = var1;
   }

   public override fun add(index: Int, element: Any) {
      this.delegate.add(CollectionsKt__ReversedViewsKt.access$reversePositionIndex(this, var1), (T)var2);
   }

   public override fun clear() {
      this.delegate.clear();
   }

   public override operator fun get(index: Int): Any {
      return this.delegate.get(CollectionsKt__ReversedViewsKt.access$reverseElementIndex(this, var1));
   }

   public override fun removeAt(index: Int): Any {
      return this.delegate.remove(CollectionsKt__ReversedViewsKt.access$reverseElementIndex(this, var1));
   }

   public override operator fun set(index: Int, element: Any): Any {
      return this.delegate.set(CollectionsKt__ReversedViewsKt.access$reverseElementIndex(this, var1), (T)var2);
   }
}
