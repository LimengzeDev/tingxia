package kotlin.reflect.jvm.internal

import kotlin.jvm.functions.Function0
import kotlin.reflect.KMutableProperty1
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor

internal class KMutableProperty1Impl<T, V> : KProperty1Impl<T, V>, KMutableProperty1<T, V> {
   private final val _setter: LazyVal<KMutableProperty1Impl.Setter<Any, Any>>
   public open val setter: KMutableProperty1Impl.Setter<Any, Any>
      public open get() {
         var var1: Any = this._setter.invoke();
         return var1 as KMutableProperty1Impl.Setter<T, V>;
      }


   public constructor(container: KDeclarationContainerImpl, name: String, signature: String, boundReceiver: Any?) : super(var1, var2, var3, var4) {
      var var5: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KMutableProperty1Impl.Setter<T, V>>(this) {
         final KMutableProperty1Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KMutableProperty1Impl.Setter<T, V> invoke() {
            return new KMutableProperty1Impl.Setter<>(this.this$0);
         }
      }) as Function0<T>);
      this._setter = var5;
   }

   fun KMutableProperty1Impl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      super(var1, var2);
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KMutableProperty1Impl.Setter<T, V>>(this) {
         final KMutableProperty1Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KMutableProperty1Impl.Setter<T, V> invoke() {
            return new KMutableProperty1Impl.Setter<>(this.this$0);
         }
      }) as Function0<T>);
      this._setter = var3;
   }

   public override fun set(receiver: Any, value: Any) {
      this.getSetter().call(new Object[]{var1, var2});
   }

   class Setter<T, V>(property: KMutableProperty1Impl<Any, Any>) : KPropertyImpl.Setter<V>, KMutableProperty1.Setter<T, V> {
      public open val property: KMutableProperty1Impl<Any, Any>

      init {
         this.property = var1;
      }

      public open operator fun invoke(receiver: Any, value: Any) {
         this.getProperty().set((T)var1, (V)var2);
      }
   }
}
