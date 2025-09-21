package kotlinx.coroutines

private object Active private constructor() : NotCompleted {
   @JvmStatic
   public Active INSTANCE = new Active();


   public override fun toString(): String {
      return "Active";
   }
}
