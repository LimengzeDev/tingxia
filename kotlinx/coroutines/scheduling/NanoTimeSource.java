package kotlinx.coroutines.scheduling

internal object NanoTimeSource private constructor() : SchedulerTimeSource {
   @JvmStatic
   public NanoTimeSource INSTANCE = new NanoTimeSource();


   public override fun nanoTime(): Long {
      return System.nanoTime();
   }
}
