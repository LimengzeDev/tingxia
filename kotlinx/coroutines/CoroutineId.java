package kotlinx.coroutines

import com.drake.net.tag.NetTag.CacheValidTime..ExternalSyntheticBackport0
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext

internal data class CoroutineId(id: Long) : AbstractCoroutineContextElement(Key), ThreadContextElement<java.lang.String> {
   @JvmStatic
   public CoroutineId.Key Key = new CoroutineId.Key(null);

   public final val id: Long

   init {
      this.id = var1;
   }

   public operator fun component1(): Long {
      return this.id;
   }

   public fun copy(id: Long): CoroutineId {
      return new CoroutineId(var1);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is CoroutineId) {
         return false;
      } else {
         return this.id == (var1 as CoroutineId).id;
      }
   }

   public override fun hashCode(): Int {
      return ExternalSyntheticBackport0.m(this.id);
   }

   public open fun restoreThreadContext(context: CoroutineContext, oldState: String) {
      Thread.currentThread().setName(var2);
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("CoroutineId(");
      var1.append(this.id);
      var1.append(')');
      return var1.toString();
   }

   public open fun updateThreadContext(context: CoroutineContext): String {
      label15: {
         var var8: CoroutineName = var1.get(CoroutineName.Key);
         if (var8 != null) {
            var var4: java.lang.String = var8.getName();
            var9 = var4;
            if (var4 != null) {
               break label15;
            }
         }

         var9 = "coroutine";
      }

      var var11: Thread = Thread.currentThread();
      var var5: java.lang.String = var11.getName();
      var var3: Int = StringsKt.lastIndexOf$default(var5, " @", 0, false, 6, null);
      var var2: Int = var3;
      if (var3 < 0) {
         var2 = var5.length();
      }

      var var6: StringBuilder = new StringBuilder(var9.length() + var2 + 10);
      var var7: java.lang.String = var5.substring(0, var2);
      var6.append(var7);
      var6.append(" @");
      var6.append(var9);
      var6.append('#');
      var6.append(this.id);
      var var10: java.lang.String = var6.toString();
      var11.setName(var10);
      return var5;
   }

   companion object Key private constructor() : CoroutineContext.Key<CoroutineId> {
   }
}
