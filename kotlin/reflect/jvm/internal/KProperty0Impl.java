package kotlin.reflect.jvm.internal

import kotlin.jvm.functions.Function0
import kotlin.reflect.KProperty0
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor

internal open class KProperty0Impl<V> : KPropertyImpl<V>, KProperty0<V> {
   private final val _getter: LazyVal<KProperty0Impl.Getter<Any>>
   private final val delegateFieldValue: Lazy<Any?>
   public open val getter: KProperty0Impl.Getter<Any>
      public open get() {
         var var1: Any = this._getter.invoke();
         return var1 as KProperty0Impl.Getter<V>;
      }


   public constructor(container: KDeclarationContainerImpl, name: String, signature: String, boundReceiver: Any?) : super(var1, var2, var3, var4) {
      var var5: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KProperty0Impl.Getter<? extends V>>(this) {
         final KProperty0Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KProperty0Impl.Getter<V> invoke() {
            return new KProperty0Impl.Getter<>(this.this$0);
         }
      }) as Function0);
      this._getter = var5;
      this.delegateFieldValue = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<Object>(this) {
         final KProperty0Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         @Override
         public final Object invoke() {
            return this.this$0.getDelegate(this.this$0.computeDelegateField(), this.this$0.getBoundReceiver());
         }
      }) as Function0<? extends Object>);
   }

   open fun KProperty0Impl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      super(var1, var2);
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KProperty0Impl.Getter<? extends V>>(this) {
         final KProperty0Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KProperty0Impl.Getter<V> invoke() {
            return new KProperty0Impl.Getter<>(this.this$0);
         }
      }) as Function0);
      this._getter = var3;
      this.delegateFieldValue = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<Object>(this) {
         final KProperty0Impl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         @Override
         public final Object invoke() {
            return this.this$0.getDelegate(this.this$0.computeDelegateField(), this.this$0.getBoundReceiver());
         }
      }) as Function0<? extends Object>);
   }

   public override fun get(): Any {
      return this.getGetter().call(new Object[0]);
   }

   public override fun getDelegate(): Any? {
      return this.delegateFieldValue.getValue();
   }

   public override operator fun invoke(): Any {
      return this.get();
   }

   class Getter<R>(property: KProperty0Impl<Any>) : KPropertyImpl.Getter<R>, KProperty0.Getter<R> {
      public open val property: KProperty0Impl<Any>

      init {
         this.property = var1;
      }

      public override operator fun invoke(): Any {
         return this.getProperty().get();
      }
   }
}
