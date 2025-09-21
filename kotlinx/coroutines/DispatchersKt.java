package kotlinx.coroutines

public const val IO_PARALLELISM_PROPERTY_NAME: String = "kotlinx.coroutines.io.parallelism"
public final val IO: CoroutineDispatcher
   public final get() {
      return Dispatchers.getIO();
   }


@Deprecated(level = DeprecationLevel.HIDDEN, message = "Should not be used directly")
@JvmSynthetic
fun `getIO$annotations`(var0: Dispatchers) {
}

