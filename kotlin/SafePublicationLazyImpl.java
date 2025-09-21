package kotlin

import java.io.Serializable
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater

private class SafePublicationLazyImpl<T>(initializer: () -> Any) : Lazy<T>, Serializable {
   @JvmStatic
   public SafePublicationLazyImpl.Companion Companion = new SafePublicationLazyImpl.Companion(null);
   @JvmStatic
   private AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> valueUpdater = AtomicReferenceFieldUpdater.newUpdater(
      SafePublicationLazyImpl.class, Object.class, "_value"
   );

   private final var _value: Any?
   private final val final: Any
   private final var initializer: (() -> Any)?
      private set
   public open val value: Any
      public open get() {
         if (this._value != UNINITIALIZED_VALUE.INSTANCE) {
            return (T)this._value;
         } else {
            if (this.initializer != null) {
               var var3: Any = this.initializer.invoke();
               if (valueUpdater.compareAndSet(this, UNINITIALIZED_VALUE.INSTANCE, var3)) {
                  this.initializer = null;
                  return (T)var3;
               }
            }

            return (T)this._value;
         }
      }


   init {
      this.initializer = var1;
      this._value = UNINITIALIZED_VALUE.INSTANCE;
      this.final = UNINITIALIZED_VALUE.INSTANCE;
   }

   private fun writeReplace(): Any {
      return new InitializedLazyImpl(this.getValue());
   }

   public override fun isInitialized(): Boolean {
      var var1: Boolean;
      if (this._value != UNINITIALIZED_VALUE.INSTANCE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun toString(): String {
      var var1: java.lang.String;
      if (this.isInitialized()) {
         var1 = java.lang.String.valueOf(this.getValue());
      } else {
         var1 = "Lazy value not initialized yet.";
      }

      return var1;
   }

   companion object Companion private constructor() {
      private final val valueUpdater: AtomicReferenceFieldUpdater<SafePublicationLazyImpl<*>, Any>

   }
}
