package kotlinx.coroutines.selects

import java.util.ArrayList
import java.util.Collections
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function3
import kotlinx.coroutines.selects.SelectImplementation.ClauseData

internal open class UnbiasedSelectImplementation<R>(context: CoroutineContext) : SelectImplementation(var1) {
   private final val clausesToRegister: MutableList<ClauseData> = (new ArrayList()) as java.util.List


   private fun shuffleAndRegisterClauses() {
      label25: {
         var var10000: java.lang.Throwable;
         label24: {
            var var1: java.util.Iterator;
            try {
               Collections.shuffle(this.clausesToRegister);
               var1 = this.clausesToRegister.iterator();
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label24;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     break label25;
                  }

                  SelectImplementation.register$default(this, var1.next() as SelectImplementation.ClauseData, false, 1, null);
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break;
               }
            }
         }

         this.clausesToRegister.clear();
         throw var10000;
      }

      this.clausesToRegister.clear();
   }

   internal override suspend fun doSelect(): Any {
      return doSelect$suspendImpl(this, var1);
   }

   public override operator fun SelectClause0.invoke(block: (Continuation<Any>) -> Any?) {
      this.clausesToRegister
         .add(
            this as SelectImplementation.new ClauseData(
               this,
               (Function3<Object, ? super SelectInstance<?>, Object, Unit>)var1.getClauseObject(),
               var1.getRegFunc(),
               var1.getProcessResFunc(),
               SelectKt.getPARAM_CLAUSE_0(),
               var2,
               var1.getOnCancellationConstructor()
            )
         );
   }

   public override operator fun <Q> SelectClause1<Q>.invoke(block: (Q, Continuation<Any>) -> Any?) {
      this.clausesToRegister
         .add(
            this as SelectImplementation.new ClauseData(
               this,
               (Function3<Object, ? super SelectInstance<?>, Object, Unit>)var1.getClauseObject(),
               var1.getRegFunc(),
               var1.getProcessResFunc(),
               null,
               var2,
               var1.getOnCancellationConstructor()
            )
         );
   }

   public override operator fun <P, Q> SelectClause2<P, Q>.invoke(param: P, block: (Q, Continuation<Any>) -> Any?) {
      this.clausesToRegister
         .add(
            this as SelectImplementation.new ClauseData(
               this,
               (Function3<Object, ? super SelectInstance<?>, Object, Unit>)var1.getClauseObject(),
               var1.getRegFunc(),
               var1.getProcessResFunc(),
               var2,
               var3,
               var1.getOnCancellationConstructor()
            )
         );
   }
}
