package kotlin.reflect.jvm.internal

import kotlin.jvm.functions.Function0
import kotlin.reflect.KMutableProperty2
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor

internal class KMutableProperty2Impl<D, E, V> : KProperty2Impl<D, E, V>, KMutableProperty2<D, E, V> {
   private final val _setter: LazyVal<KMutableProperty2Impl.Setter<Any, Any, Any>>
   public open val setter: KMutableProperty2Impl.Setter<Any, Any, Any>
      public open get() {
         var var1: Any = this._setter.invoke();
         return var1 as KMutableProperty2Impl.Setter<D, E, V>;
      }


   public constructor(container: KDeclarationContainerImpl, name: String, signature: String) : super(var1, var2, var3) {
      var var4: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KMutableProperty2Impl.Setter<D, E, V>>(this) {
         final KMutableProperty2Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KMutableProperty2Impl.Setter<D, E, V> invoke() {
            return new KMutableProperty2Impl.Setter<>(this.this$0);
         }
      }) as Function0);
      this._setter = var4;
   }

   fun KMutableProperty2Impl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      super(var1, var2);
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KMutableProperty2Impl.Setter<D, E, V>>(this) {
         final KMutableProperty2Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KMutableProperty2Impl.Setter<D, E, V> invoke() {
            return new KMutableProperty2Impl.Setter<>(this.this$0);
         }
      }) as Function0);
      this._setter = var3;
   }

   public override fun set(receiver1: Any, receiver2: Any, value: Any) {
      this.getSetter().call(new Object[]{var1, var2, var3});
   }

   class Setter<D, E, V>(property: KMutableProperty2Impl<Any, Any, Any>) : KPropertyImpl.Setter<V>, KMutableProperty2.Setter<D, E, V> {
      public open val property: KMutableProperty2Impl<Any, Any, Any>

      init {
         this.property = var1;
      }

      public open operator fun invoke(receiver1: Any, receiver2: Any, value: Any) {
         this.getProperty().set((D)var1, (E)var2, (V)var3);
      }
   }
}
