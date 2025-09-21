package kotlinx.coroutines.flow.internal

import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlinx.coroutines.flow.StateFlow

internal abstract class AbstractSharedFlow<S extends AbstractSharedFlowSlot<?>> {
   private S[] slots;

   private final var _subscriptionCount: SubscriptionCountStateFlow?
   protected final var nCollectors: Int
      private set
   private final var nextIndex: Int
   protected final var slots: Array<Any?>?
      private set
   public final val subscriptionCount: StateFlow<Int>
      public final get() {
         synchronized (this){} // $VF: monitorenter 

         var var1: SubscriptionCountStateFlow;
         label23: {
            var var10000: java.lang.Throwable;
            label27: {
               var var2: SubscriptionCountStateFlow;
               try {
                  var2 = this._subscriptionCount;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break label27;
               }

               var1 = var2;
               if (var2 != null) {
                  break label23;
               }

               label18:
               try {
                  var1 = new SubscriptionCountStateFlow(this.nCollectors);
                  this._subscriptionCount = var1;
                  break label23;
               } catch (java.lang.Throwable var3) {
                  var10000 = var3;
                  break label18;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         return var1;
      }


   protected fun allocateSlot(): Any {
      synchronized (this){} // $VF: monitorenter 

      var var81: SubscriptionCountStateFlow;
      var var82: Array<AbstractSharedFlowSlot>;
      label78: {
         var var10000: java.lang.Throwable;
         label82: {
            try {
               var82 = this.slots;
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label82;
            }

            var var3: Array<AbstractSharedFlowSlot>;
            if (var82 == null) {
               try {
                  var3 = this.createSlotArray(2);
                  this.slots = (S[])var3;
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label82;
               }
            } else {
               var3 = var82;

               try {
                  if (this.nCollectors >= var82.length) {
                     var var79: Array<Any> = Arrays.copyOf(var82, var82.length * 2);
                     this.slots = (S[])var79;
                     var3 = var79 as AbstractSharedFlowSlot[];
                  }
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label82;
               }
            }

            var var2: Int;
            try {
               var2 = this.nextIndex;
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label82;
            }

            while (true) {
               var var5: AbstractSharedFlowSlot = var3[var2];
               var82 = var3[var2];
               if (var5 == null) {
                  try {
                     var82 = this.createSlot();
                  } catch (java.lang.Throwable var8) {
                     var10000 = var8;
                     break;
                  }

                  var3[var2] = var82;
               }

               var var1: Int = ++var2;

               label59: {
                  try {
                     if (var2 < var3.length) {
                        break label59;
                     }
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break;
                  }

                  var1 = 0;
               }

               try {
                  ;
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break;
               }

               var2 = var1;

               try {
                  if (var82.allocateLocked(this)) {
                     this.nextIndex = var1;
                     this.nCollectors++;
                     var81 = this._subscriptionCount;
                     break label78;
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      if (var81 != null) {
         var81.increment(1);
      }

      return (S)var82;
   }

   protected abstract fun createSlot(): Any {
   }

   protected abstract fun createSlotArray(size: Int): Array<Any?> {
   }

   protected inline fun forEachSlotLocked(block: (Any) -> Unit) {
      if (access$getNCollectors(this) != 0) {
         var var5: Array<AbstractSharedFlowSlot> = access$getSlots(this);
         if (var5 != null) {
            for (AbstractSharedFlowSlot var4 : var5) {
               if (var4 != null) {
                  var1.invoke(var4);
               }
            }
         }
      }
   }

   protected fun freeSlot(slot: Any) {
      synchronized (this){} // $VF: monitorenter 

      var var2: Int;
      var var4: SubscriptionCountStateFlow;
      label43: {
         var var10000: java.lang.Throwable;
         label47: {
            var var3: Int;
            try {
               var3 = this.nCollectors - 1;
               this.nCollectors--;
               var4 = this._subscriptionCount;
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label47;
            }

            var2 = 0;
            if (var3 == 0) {
               try {
                  this.nextIndex = 0;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label47;
               }
            }

            label35:
            try {
               var20 = var1.freeLocked(this);
               break label43;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label35;
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit

      for (int var21 = var20.length; var2 < var21; var2++) {
         var var6: Continuation = var20[var2];
         if (var20[var2] != null) {
            var var5: Result.Companion = Result.Companion;
            var6.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      if (var4 != null) {
         var4.increment(-1);
      }
   }
}
