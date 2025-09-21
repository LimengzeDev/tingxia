package kotlinx.coroutines.flow

private object EmptyFlow private constructor() : Flow {
   @JvmStatic
   public EmptyFlow INSTANCE = new EmptyFlow();


   public override suspend fun collect(collector: FlowCollector<Nothing>) {
      return Unit.INSTANCE;
   }
}
