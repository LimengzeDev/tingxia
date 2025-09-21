package kotlin.reflect.jvm.internal

import java.lang.reflect.Field
import kotlin.jvm.functions.Function0
import kotlin.reflect.KProperty1
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor

internal open class KProperty1Impl<T, V> : KPropertyImpl<V>, KProperty1<T, V> {
   private final val _getter: LazyVal<KProperty1Impl.Getter<Any, Any>>
   private final val delegateField: Lazy<Field?>
   public open val getter: KProperty1Impl.Getter<Any, Any>
      public open get() {
         var var1: Any = this._getter.invoke();
         return var1 as KProperty1Impl.Getter<T, V>;
      }


   public constructor(container: KDeclarationContainerImpl, name: String, signature: String, boundReceiver: Any?) : super(var1, var2, var3, var4) {
      var var5: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KProperty1Impl.Getter<T, ? extends V>>(this) {
         final KProperty1Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KProperty1Impl.Getter<T, V> invoke() {
            return new KProperty1Impl.Getter<>(this.this$0);
         }
      }) as Function0<T>);
      this._getter = var5;
      this.delegateField = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<Field>(this) {
         final KProperty1Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final Field invoke() {
            return this.this$0.computeDelegateField();
         }
      }) as Function0<? extends Field>);
   }

   open fun KProperty1Impl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      super(var1, var2);
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KProperty1Impl.Getter<T, ? extends V>>(this) {
         final KProperty1Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KProperty1Impl.Getter<T, V> invoke() {
            return new KProperty1Impl.Getter<>(this.this$0);
         }
      }) as Function0<T>);
      this._getter = var3;
      this.delegateField = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<Field>(this) {
         final KProperty1Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final Field invoke() {
            return this.this$0.computeDelegateField();
         }
      }) as Function0<? extends Field>);
   }

   public override fun get(receiver: Any): Any {
      return this.getGetter().call(new Object[]{var1});
   }

   public override fun getDelegate(receiver: Any): Any? {
      return this.getDelegate(this.delegateField.getValue(), var1);
   }

   public override operator fun invoke(receiver: Any): Any {
      return this.get((T)var1);
   }

   class Getter<T, V>(property: KProperty1Impl<Any, Any>) : KPropertyImpl.Getter<V>, KProperty1.Getter<T, V> {
      public open val property: KProperty1Impl<Any, Any>

      init {
         this.property = var1;
      }

      public override operator fun invoke(receiver: Any): Any {
         return this.getProperty().get((T)var1);
      }
   }
}
