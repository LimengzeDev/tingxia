package kotlinx.coroutines.flow

fun interface SharingStarted {
   @JvmStatic
   SharingStarted.Companion Companion = SharingStarted.Companion.$$INSTANCE;

   public abstract fun command(subscriptionCount: StateFlow<Int>): Flow<SharingCommand> {
   }

   companion object Companion private constructor() {
      @JvmStatic
      SharingStarted.Companion $$INSTANCE = new SharingStarted.Companion();

      public final val Eagerly: SharingStarted = (new StartedEagerly()) as SharingStarted
      public final val Lazily: SharingStarted = (new StartedLazily()) as SharingStarted


      public fun WhileSubscribed(stopTimeoutMillis: Long, replayExpirationMillis: Long): SharingStarted {
         return new StartedWhileSubscribed(var1, var3);
      }
   }
}
