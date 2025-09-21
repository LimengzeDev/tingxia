package kotlinx.coroutines

import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext

data class CoroutineName(name: String) : AbstractCoroutineContextElement(Key) {
   @JvmStatic
   public CoroutineName.Key Key = new CoroutineName.Key(null);

   public final val name: String

   init {
      this.name = var1;
   }

   public operator fun component1(): String {
      return this.name;
   }

   public fun copy(name: String): CoroutineName {
      return new CoroutineName(var1);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is CoroutineName) {
         return false;
      } else {
         return this.name == (var1 as CoroutineName).name;
      }
   }

   public override fun hashCode(): Int {
      return this.name.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("CoroutineName(");
      var1.append(this.name);
      var1.append(')');
      return var1.toString();
   }

   companion object Key private constructor() : CoroutineContext.Key<CoroutineName> {
   }
}
