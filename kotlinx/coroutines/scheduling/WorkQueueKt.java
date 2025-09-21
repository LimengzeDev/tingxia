package kotlinx.coroutines.scheduling

internal const val BUFFER_CAPACITY: Int = 128
internal const val BUFFER_CAPACITY_BASE: Int = 7
internal const val MASK: Int = 127
internal const val NOTHING_TO_STEAL: Long = -2L
internal const val STEAL_ANY: Int = 3
internal const val STEAL_BLOCKING_ONLY: Int = 1
internal const val STEAL_CPU_ONLY: Int = 2
internal const val TASK_STOLEN: Long = -1L
internal final val maskForStealingMode: Int
   internal final inline get() {
      var var3: Boolean;
      if (var0.taskContext.getTaskMode() == 1) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (var3) {
         var3 = 1;
      } else {
         var3 = 2;
      }

      return var3;
   }


