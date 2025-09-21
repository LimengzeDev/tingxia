package kotlinx.coroutines

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl

public suspend fun <T> Collection<Deferred<T>>.awaitAll(): List<T> {
   return if (var0.isEmpty()) CollectionsKt.emptyList() else new AwaitAll(var0.toArray(new Deferred[0])).await(var1);
}

public suspend fun <T> awaitAll(vararg deferreds: Deferred<T>): List<T> {
   var var2: Boolean;
   if (var0.length == 0) {
      var2 = true;
   } else {
      var2 = false;
   }

   return if (var2) CollectionsKt.emptyList() else new AwaitAll(var0).await(var1);
}

public suspend fun Collection<Job>.joinAll() {
   label28: {
      if (var1 is <unrepresentable>) {
         var var3: <unrepresentable> = var1 as <unrepresentable>;
         if ((var1.label and Integer.MIN_VALUE) != 0) {
            var3.label += Integer.MIN_VALUE;
            var1 = var3;
            break label28;
         }
      }

      var1 = new ContinuationImpl(var1) {
         Object L$0;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return AwaitKt.joinAll(null, this);
         }
      };
   }

   var var4: Any = var1.result;
   var var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var5: java.util.Iterator;
   if (var1.label != 0) {
      if (var1.label != 1) {
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var5 = var1.L$0 as java.util.Iterator;
      ResultKt.throwOnFailure(var4);
   } else {
      ResultKt.throwOnFailure(var4);
      var5 = var0.iterator();
   }

   while (var5.hasNext()) {
      var4 = var5.next() as Job;
      var1.L$0 = var5;
      var1.label = 1;
      if (((Job)var4).join(var1) === var7) {
         return var7;
      }
   }

   return Unit.INSTANCE;
}

public suspend fun joinAll(vararg jobs: Job) {
   label26: {
      if (var1 is <unrepresentable>) {
         var var4: <unrepresentable> = var1 as <unrepresentable>;
         if ((var1.label and Integer.MIN_VALUE) != 0) {
            var4.label += Integer.MIN_VALUE;
            var1 = var4;
            break label26;
         }
      }

      var1 = new ContinuationImpl(var1) {
         int I$0;
         int I$1;
         Object L$0;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return AwaitKt.joinAll(null, this);
         }
      };
   }

   var var6: Any = var1.result;
   var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var3: Int;
   var var7: Any;
   var var9: Int;
   var var11: Array<Job>;
   if (var1.label != 0) {
      if (var1.label != 1) {
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var3 = var1.I$1;
      var9 = var1.I$0;
      var11 = var1.L$0 as Job[];
      ResultKt.throwOnFailure(var6);
      var9++;
      var7 = var1;
   } else {
      ResultKt.throwOnFailure(var6);
      var3 = var0.length;
      var9 = 0;
      var11 = var0;
      var7 = var1;
   }

   while (var9 < var3) {
      var6 = var11[var9];
      ((<unrepresentable>)var7).L$0 = var11;
      ((<unrepresentable>)var7).I$0 = var9;
      ((<unrepresentable>)var7).I$1 = var3;
      ((<unrepresentable>)var7).label = 1;
      if (((Job)var6).join((Continuation<? super Unit>)var7) === var5) {
         return var5;
      }

      var9++;
      var7 = var7;
   }

   return Unit.INSTANCE;
}

