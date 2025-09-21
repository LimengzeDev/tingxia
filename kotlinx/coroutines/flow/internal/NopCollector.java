package kotlinx.coroutines.flow.internal

import kotlinx.coroutines.flow.FlowCollector

internal object NopCollector private constructor() : FlowCollector<Object> {
   @JvmStatic
   public NopCollector INSTANCE = new NopCollector();


   public override suspend fun emit(value: Any?) {
      return Unit.INSTANCE;
   }
}
