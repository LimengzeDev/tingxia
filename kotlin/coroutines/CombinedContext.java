package kotlin.coroutines

import java.io.Serializable
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref

internal class CombinedContext(left: CoroutineContext, element: Element) : CoroutineContext, Serializable {
   private final val element: Element
   private final val left: CoroutineContext

   init {
      this.left = var1;
      this.element = var2;
   }

   private fun contains(element: Element): Boolean {
      return this.get(var1.getKey()) == var1;
   }

   private fun containsAll(context: CombinedContext): Boolean {
      while (this.contains(var1.element)) {
         var var2: CoroutineContext = var1.left;
         if (var1.left !is CombinedContext) {
            return this.contains(var2 as CoroutineContext.Element);
         }

         var1 = var1.left as CombinedContext;
      }

      return false;
   }

   private fun size(): Int {
      var var1: Int = 2;
      var var2: CombinedContext = this;

      while (true) {
         if (var2.left is CombinedContext) {
            var2 = var2.left as CombinedContext;
         } else {
            var2 = null;
         }

         if (var2 == null) {
            return var1;
         }

         var1++;
      }
   }

   private fun writeReplace(): Any {
      var var1: Int = this.size();
      var var3: Array<CoroutineContext> = new CoroutineContext[var1];
      var var2: Ref.IntRef = new Ref.IntRef();
      this.fold(Unit.INSTANCE, (new Function2<Unit, CoroutineContext.Element, Unit>(var3, var2) {
         final CoroutineContext[] $elements;
         final Ref.IntRef $index;

         {
            super(2);
            this.$elements = var1;
            this.$index = var2;
         }

         public final void invoke(Unit var1, CoroutineContext.Element var2) {
            this.$elements[this.$index.element++] = var2;
         }
      }) as Function2<? super Unit, ? super CoroutineContext.Element, ? extends Unit>);
      var var4: Boolean;
      if (var2.element == var1) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         return new CombinedContext.Serialized(var3);
      } else {
         throw new IllegalStateException("Check failed.".toString());
      }
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this != var1) {
         if (var1 !is CombinedContext) {
            return false;
         }

         if ((var1 as CombinedContext).size() != this.size() || !(var1 as CombinedContext).containsAll(this)) {
            return false;
         }
      }

      return true;
   }

   public override fun <R> fold(initial: R, operation: (R, Element) -> R): R {
      return (R)var2.invoke(this.left.fold(var1, var2), this.element);
   }

   public override operator fun <E : Element> get(key: Key<E>): E? {
      var var2: CombinedContext = this;

      while (true) {
         var var3: CoroutineContext.Element = var2.element.get(var1);
         if (var3 != null) {
            return (E)var3;
         }

         if (var2.left !is CombinedContext) {
            return (E)var2.left.get(var1);
         }

         var2 = var2.left as CombinedContext;
      }
   }

   public override fun hashCode(): Int {
      return this.left.hashCode() + this.element.hashCode();
   }

   public override fun minusKey(key: Key<*>): CoroutineContext {
      if (this.element.get(var1) != null) {
         return this.left;
      } else {
         var var2: CoroutineContext = this.left.minusKey(var1);
         var var3: CoroutineContext;
         if (var2 === this.left) {
            var3 = this;
         } else if (var2 === EmptyCoroutineContext.INSTANCE) {
            var3 = this.element;
         } else {
            var3 = new CombinedContext(var2, this.element);
         }

         return var3;
      }
   }

   override fun plus(var1: CoroutineContext): CoroutineContext {
      return CoroutineContext.DefaultImpls.plus(this, var1);
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append('[');
      var1.append(this.fold("", <unrepresentable>.INSTANCE));
      var1.append(']');
      return var1.toString();
   }

   private class Serialized(vararg elements: Any) : Serializable {
      @JvmStatic
      public CombinedContext.Serialized.Companion Companion = new CombinedContext.Serialized.Companion(null);
      @JvmStatic
      private long serialVersionUID = 0L;
      private CoroutineContext[] elements;

      public final val elements: Array<CoroutineContext>

      init {
         this.elements = var1;
      }

      private fun readResolve(): Any {
         var var4: Array<CoroutineContext> = this.elements;
         var var3: Any = EmptyCoroutineContext.INSTANCE;
         var var2: Int = this.elements.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3 = (var3 as CoroutineContext).plus(var4[var1]);
         }

         return var3;
      }

      companion object Companion private constructor() {
         private const val serialVersionUID: Long

      }
   }
}
