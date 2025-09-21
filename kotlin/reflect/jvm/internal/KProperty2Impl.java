package kotlin.reflect.jvm.internal

import java.lang.reflect.Field
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.CallableReference
import kotlin.reflect.KProperty2
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor

internal open class KProperty2Impl<D, E, V> : KPropertyImpl<V>, KProperty2<D, E, V> {
   private final val _getter: LazyVal<KProperty2Impl.Getter<Any, Any, Any>>
   private final val delegateField: Lazy<Field?>
   public open val getter: KProperty2Impl.Getter<Any, Any, Any>
      public open get() {
         var var1: Any = this._getter.invoke();
         return var1 as KProperty2Impl.Getter<D, E, V>;
      }


   public constructor(container: KDeclarationContainerImpl, name: String, signature: String) : super(var1, var2, var3, CallableReference.NO_RECEIVER) {
      var var4: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KProperty2Impl.Getter<D, E, ? extends V>>(this) {
         final KProperty2Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KProperty2Impl.Getter<D, E, V> invoke() {
            return new KProperty2Impl.Getter<>(this.this$0);
         }
      }) as Function0);
      this._getter = var4;
      this.delegateField = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<Field>(this) {
         final KProperty2Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final Field invoke() {
            return this.this$0.computeDelegateField();
         }
      }) as Function0<? extends Field>);
   }

   open fun KProperty2Impl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      super(var1, var2);
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KProperty2Impl.Getter<D, E, ? extends V>>(this) {
         final KProperty2Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KProperty2Impl.Getter<D, E, V> invoke() {
            return new KProperty2Impl.Getter<>(this.this$0);
         }
      }) as Function0);
      this._getter = var3;
      this.delegateField = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<Field>(this) {
         final KProperty2Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final Field invoke() {
            return this.this$0.computeDelegateField();
         }
      }) as Function0<? extends Field>);
   }

   public override fun get(receiver1: Any, receiver2: Any): Any {
      return this.getGetter().call(new Object[]{var1, var2});
   }

   public override fun getDelegate(receiver1: Any, receiver2: Any): Any? {
      return this.getDelegate(this.delegateField.getValue(), var1);
   }

   public override operator fun invoke(receiver1: Any, receiver2: Any): Any {
      return this.get((D)var1, (E)var2);
   }

   class Getter<D, E, V>(property: KProperty2Impl<Any, Any, Any>) : KPropertyImpl.Getter<V>, KProperty2.Getter<D, E, V> {
      public open val property: KProperty2Impl<Any, Any, Any>

      init {
         this.property = var1;
      }

      public override operator fun invoke(receiver1: Any, receiver2: Any): Any {
         return this.getProperty().get((D)var1, (E)var2);
      }
   }
}
