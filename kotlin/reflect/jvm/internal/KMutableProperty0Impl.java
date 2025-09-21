package kotlin.reflect.jvm.internal

import kotlin.jvm.functions.Function0
import kotlin.reflect.KMutableProperty0
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor

internal class KMutableProperty0Impl<V> : KProperty0Impl<V>, KMutableProperty0<V> {
   private final val _setter: LazyVal<KMutableProperty0Impl.Setter<Any>>
   public open val setter: KMutableProperty0Impl.Setter<Any>
      public open get() {
         var var1: Any = this._setter.invoke();
         return var1 as KMutableProperty0Impl.Setter<V>;
      }


   public constructor(container: KDeclarationContainerImpl, name: String, signature: String, boundReceiver: Any?) : super(var1, var2, var3, var4) {
      var var5: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KMutableProperty0Impl.Setter<V>>(this) {
         final KMutableProperty0Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KMutableProperty0Impl.Setter<V> invoke() {
            return new KMutableProperty0Impl.Setter<>(this.this$0);
         }
      }) as Function0);
      this._setter = var5;
   }

   fun KMutableProperty0Impl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      super(var1, var2);
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KMutableProperty0Impl.Setter<V>>(this) {
         final KMutableProperty0Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KMutableProperty0Impl.Setter<V> invoke() {
            return new KMutableProperty0Impl.Setter<>(this.this$0);
         }
      }) as Function0);
      this._setter = var3;
   }

   public override fun set(value: Any) {
      this.getSetter().call(new Object[]{var1});
   }

   class Setter<R>(property: KMutableProperty0Impl<Any>) : KPropertyImpl.Setter<R>, KMutableProperty0.Setter<R> {
      public open val property: KMutableProperty0Impl<Any>

      init {
         this.property = var1;
      }

      public open operator fun invoke(value: Any) {
         this.getProperty().set((R)var1);
      }
   }
}
