package kotlinx.coroutines.internal

internal object ExceptionSuccessfullyProcessed private constructor() : Exception {
   @JvmStatic
   public ExceptionSuccessfullyProcessed INSTANCE = new ExceptionSuccessfullyProcessed();

}
