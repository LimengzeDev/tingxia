package kotlinx.coroutines

object NonDisposableHandle private constructor() : DisposableHandle, ChildHandle {
   @JvmStatic
   public NonDisposableHandle INSTANCE = new NonDisposableHandle();

   public open val parent: Job?
      public open get() {
         return null;
      }



   public override fun childCancelled(cause: Throwable): Boolean {
      return false;
   }

   public override fun dispose() {
   }

   public override fun toString(): String {
      return "NonDisposableHandle";
   }
}
