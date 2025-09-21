package kotlin.reflect.jvm.internal

import java.lang.reflect.Field
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.CallableReference
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KFunction
import kotlin.reflect.KMutableProperty
import kotlin.reflect.KProperty
import kotlin.reflect.full.IllegalPropertyDelegateAccessException
import kotlin.reflect.jvm.internal.ReflectProperties.LazySoftVal
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.calls.Caller
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
import kotlin.reflect.jvm.internal.impl.load.java.DescriptorsJvmAbiUtil
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory

internal abstract class KPropertyImpl<V> : KCallableImpl<V>, KProperty<V> {
   @JvmStatic
   public KPropertyImpl.Companion Companion = new KPropertyImpl.Companion(null);
   @JvmStatic
   private Object EXTENSION_PROPERTY_DELEGATE = new Object();

   private final val _descriptor: LazySoftVal<PropertyDescriptor>
   private final val _javaField: LazyVal<Field?>
   public final val boundReceiver: Any?
      public final get() {
         return InlineClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, this.getDescriptor());
      }

   public open val caller: Caller<*>
      public open get() {
         return this.getGetter().getCaller();
      }

   public open val container: KDeclarationContainerImpl
   public open val defaultCaller: Caller<*>?
      public open get() {
         return this.getGetter().getDefaultCaller();
      }

   public open val descriptor: PropertyDescriptor
   public abstract val getter: KPropertyImpl.Getter<Any>
   public open val isBound: Boolean
      public open get() {
         return this.rawBoundReceiver == CallableReference.NO_RECEIVER xor true;
      }

   public open val isConst: Boolean
      public open get() {
         return this.getDescriptor().isConst();
      }

   public open val isLateinit: Boolean
      public open get() {
         return this.getDescriptor().isLateInit();
      }

   public open val isSuspend: Boolean
      public open get() {
         return false;
      }

   public final val javaField: Field?
      public final get() {
         return this._javaField.invoke();
      }

   public open val name: String
   private final val rawBoundReceiver: Any?
   public final val signature: String

   open fun KPropertyImpl(var1: KDeclarationContainerImpl, var2: java.lang.String, var3: java.lang.String, var4: Any) {
      this(var1, var2, var3, null, var4);
   }

   fun KPropertyImpl(var1: KDeclarationContainerImpl, var2: java.lang.String, var3: java.lang.String, var4: PropertyDescriptor, var5: Any) {
      this.container = var1;
      this.name = var2;
      this.signature = var3;
      this.rawBoundReceiver = var5;
      var var6: ReflectProperties.LazyVal = ReflectProperties.lazy(
         (
            new Function0<Field>(this) {
               final KPropertyImpl this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final Field invoke() {
                  var var2: JvmPropertySignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature(this.this$0.getDescriptor());
                  var var8: Field;
                  if (var2 is JvmPropertySignature.KotlinProperty) {
                     var var6: JvmPropertySignature.KotlinProperty = var2 as JvmPropertySignature.KotlinProperty;
                     var var3: PropertyDescriptor = (var2 as JvmPropertySignature.KotlinProperty).getDescriptor();
                     var var5: JvmMemberSignature.Field = JvmProtoBufUtil.getJvmFieldSignature$default(
                        JvmProtoBufUtil.INSTANCE,
                        (var2 as JvmPropertySignature.KotlinProperty).getProto(),
                        (var2 as JvmPropertySignature.KotlinProperty).getNameResolver(),
                        (var2 as JvmPropertySignature.KotlinProperty).getTypeTable(),
                        false,
                        8,
                        null
                     );
                     var8 = null;
                     if (var5 != null) {
                        var var10: Class;
                        if (!DescriptorsJvmAbiUtil.isPropertyWithBackingFieldInOuterClass(var3)
                           && !JvmProtoBufUtil.isMovedFromInterfaceCompanion(var6.getProto())) {
                           var var9: DeclarationDescriptor = var3.getContainingDeclaration();
                           if (var9 is ClassDescriptor) {
                              var10 = UtilKt.toJavaClass(var9 as ClassDescriptor);
                           } else {
                              var10 = this.this$0.getContainer().getJClass();
                           }
                        } else {
                           var10 = this.this$0.getContainer().getJClass().getEnclosingClass();
                        }

                        var8 = null;
                        if (var10 != null) {
                           try {
                              var8 = var10.getDeclaredField(var5.getName());
                           } catch (NoSuchFieldException var7) {
                              var8 = null;
                           }
                        }
                     }
                  } else if (var2 is JvmPropertySignature.JavaField) {
                     var8 = (var2 as JvmPropertySignature.JavaField).getField();
                  } else if (var2 is JvmPropertySignature.JavaMethodProperty) {
                     var8 = null;
                  } else {
                     if (var2 !is JvmPropertySignature.MappedKotlinProperty) {
                        throw new NoWhenBranchMatchedException();
                     }

                     var8 = null;
                  }

                  return var8;
               }
            }
         ) as Function0
      );
      this._javaField = var6;
      var var7: ReflectProperties.LazySoftVal = ReflectProperties.lazySoft(var4, (new Function0<PropertyDescriptor>(this) {
         final KPropertyImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final PropertyDescriptor invoke() {
            return this.this$0.getContainer().findPropertyDescriptor(this.this$0.getName(), this.this$0.getSignature());
         }
      }) as Function0<PropertyDescriptor>);
      this._descriptor = var7;
   }

   open fun KPropertyImpl(var1: KDeclarationContainerImpl, var2: PropertyDescriptor) {
      var var3: java.lang.String = var2.getName().asString();
      this(var1, var3, RuntimeTypeMapper.INSTANCE.mapPropertySignature(var2).asString(), var2, CallableReference.NO_RECEIVER);
   }

   protected fun computeDelegateField(): Field? {
      var var1: Field;
      if (this.getDescriptor().isDelegated()) {
         var1 = this.getJavaField();
      } else {
         var1 = null;
      }

      return var1;
   }

   public override operator fun equals(other: Any?): Boolean {
      var1 = UtilKt.asKPropertyImpl(var1);
      var var2: Boolean = false;
      if (var1 != null) {
         var2 = false;
         if (this.getContainer() == var1.getContainer()) {
            var2 = false;
            if (this.getName() == var1.getName()) {
               var2 = false;
               if (this.signature == var1.signature) {
                  var2 = false;
                  if (this.rawBoundReceiver == var1.rawBoundReceiver) {
                     var2 = true;
                  }
               }
            }
         }
      }

      return var2;
   }

   protected fun getDelegate(field: Field?, receiver: Any?): Any? {
      var var10000: IllegalAccessException;
      label35: {
         label37: {
            try {
               if (var2 === EXTENSION_PROPERTY_DELEGATE && this.getDescriptor().getExtensionReceiverParameter() == null) {
                  break label37;
               }
            } catch (IllegalAccessException var5) {
               var10000 = var5;
               break label35;
            }

            var var6: Any;
            if (var1 != null) {
               try {
                  var6 = var1.get(var2);
               } catch (IllegalAccessException var4) {
                  var10000 = var4;
                  break label35;
               }
            } else {
               var6 = null;
            }

            return var6;
         }

         try {
            var2 = new StringBuilder();
            var2.append('\'');
            var2.append(this);
            var2.append("' is not an extension property and thus getExtensionDelegate() ");
            var2.append("is not going to work, use getDelegate() instead");
            throw (new RuntimeException(var2.toString())) as java.lang.Throwable;
         } catch (IllegalAccessException var3) {
            var10000 = var3;
         }
      }

      throw (new IllegalPropertyDelegateAccessException(var10000)) as java.lang.Throwable;
   }

   open fun getDescriptor(): PropertyDescriptor {
      var var1: Any = this._descriptor.invoke();
      return var1 as PropertyDescriptor;
   }

   public override fun hashCode(): Int {
      return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
   }

   public override fun toString(): String {
      return ReflectionObjectRenderer.INSTANCE.renderProperty(this.getDescriptor());
   }

   abstract class Accessor<PropertyType, ReturnType> : KCallableImpl<ReturnType>, KFunction<ReturnType>, KProperty.Accessor<PropertyType> {
      public open val container: KDeclarationContainerImpl
         public open get() {
            return this.getProperty().getContainer();
         }

      public open val defaultCaller: Caller<*>?
         public open get() {
            return null;
         }

      public abstract val descriptor: PropertyAccessorDescriptor
      public open val isBound: Boolean
         public open get() {
            return this.getProperty().isBound();
         }

      public open val isExternal: Boolean
         public open get() {
            return this.getDescriptor().isExternal();
         }

      public open val isInfix: Boolean
         public open get() {
            return this.getDescriptor().isInfix();
         }

      public open val isInline: Boolean
         public open get() {
            return this.getDescriptor().isInline();
         }

      public open val isOperator: Boolean
         public open get() {
            return this.getDescriptor().isOperator();
         }

      public open val isSuspend: Boolean
         public open get() {
            return this.getDescriptor().isSuspend();
         }

      public abstract val property: KPropertyImpl<Any>

      abstract fun getDescriptor(): PropertyAccessorDescriptor
   }

   companion object Companion private constructor() {
      public final val EXTENSION_PROPERTY_DELEGATE: Any

   }

   abstract class Getter<V> : KPropertyImpl.Accessor<V, V>, KProperty.Getter<V> {
      @JvmStatic
      KProperty[] $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(KPropertyImpl.Getter::class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;")
         ),
         Reflection.property1(new PropertyReference1Impl(KPropertyImpl.Getter::class, "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))
      };

      public open val caller: Caller<*>
         public open get() {
            return this.caller$delegate.getValue(this, $$delegatedProperties[1]) as Caller<?>;
         }

      public open val descriptor: PropertyGetterDescriptor by ReflectProperties.lazySoft((new Function0<PropertyGetterDescriptor>(this) {
         final KPropertyImpl.Getter this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final PropertyGetterDescriptor invoke() {
            var var1: PropertyGetterDescriptor = this.this$0.getProperty().getDescriptor().getGetter();
            if (var1 == null) {
               var1 = DescriptorFactory.createDefaultGetter(this.this$0.getProperty().getDescriptor(), Annotations.Companion.getEMPTY());
            }

            return var1;
         }
      }) as Function0)
      public open val name: String
         public open get() {
            var var1: StringBuilder = new StringBuilder();
            var1.append("<get-");
            var1.append(this.getProperty().getName());
            var1.append('>');
            return var1.toString();
         }


      open fun Getter() {
         this.caller$delegate = ReflectProperties.lazy((new Function0<Caller<?>>(this) {
            final KPropertyImpl.Getter this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final Caller<?> invoke() {
               return KPropertyImplKt.access$computeCallerForAccessor(this.this$0, true);
            }
         }) as Function0);
      }

      open fun getDescriptor(): PropertyGetterDescriptor {
         return this.descriptor$delegate.getValue(this, $$delegatedProperties[0]) as PropertyGetterDescriptor;
      }
   }

   abstract class Setter<V> : KPropertyImpl.Accessor<V, Unit>, KMutableProperty.Setter<V> {
      @JvmStatic
      KProperty[] $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(KPropertyImpl.Setter::class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;")
         ),
         Reflection.property1(new PropertyReference1Impl(KPropertyImpl.Setter::class, "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))
      };

      public open val caller: Caller<*>
         public open get() {
            return this.caller$delegate.getValue(this, $$delegatedProperties[1]) as Caller<?>;
         }

      public open val descriptor: PropertySetterDescriptor by ReflectProperties.lazySoft(
         (
            new Function0<PropertySetterDescriptor>(this) {
               final KPropertyImpl.Setter this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final PropertySetterDescriptor invoke() {
                  var var1: PropertySetterDescriptor = this.this$0.getProperty().getDescriptor().getSetter();
                  if (var1 == null) {
                     var1 = DescriptorFactory.createDefaultSetter(
                        this.this$0.getProperty().getDescriptor(), Annotations.Companion.getEMPTY(), Annotations.Companion.getEMPTY()
                     );
                  }

                  return var1;
               }
            }
         ) as Function0
      )
      public open val name: String
         public open get() {
            var var1: StringBuilder = new StringBuilder();
            var1.append("<set-");
            var1.append(this.getProperty().getName());
            var1.append('>');
            return var1.toString();
         }


      open fun Setter() {
         this.caller$delegate = ReflectProperties.lazy((new Function0<Caller<?>>(this) {
            final KPropertyImpl.Setter this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final Caller<?> invoke() {
               return KPropertyImplKt.access$computeCallerForAccessor(this.this$0, false);
            }
         }) as Function0);
      }

      open fun getDescriptor(): PropertySetterDescriptor {
         return this.descriptor$delegate.getValue(this, $$delegatedProperties[0]) as PropertySetterDescriptor;
      }
   }
}
