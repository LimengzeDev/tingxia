package kotlin.reflect.jvm.internal

import java.lang.reflect.Type
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KParameter
import kotlin.reflect.KProperty
import kotlin.reflect.KType
import kotlin.reflect.KParameter.Kind
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor
import kotlin.reflect.jvm.internal.impl.name.Name
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt
import kotlin.reflect.jvm.internal.impl.types.KotlinType

internal class KParameterImpl(callable: KCallableImpl<*>, index: Int, kind: Kind, computeDescriptor: () -> ParameterDescriptor) : KParameter {
   @JvmStatic
   KProperty[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(KParameterImpl::class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")
      ),
      Reflection.property1(new PropertyReference1Impl(KParameterImpl::class, "annotations", "getAnnotations()Ljava/util/List;"))
   };

   public open val annotations: List<Annotation>
      public open get() {
         return this.annotations$delegate.getValue(this, $$delegatedProperties[1]) as java.util.List<java.lang.annotation.Annotation>;
      }

   public final val callable: KCallableImpl<*>
   private final val descriptor: ParameterDescriptor
   public open val index: Int
   public open val isOptional: Boolean
      public open get() {
         var var3: ParameterDescriptor = this.getDescriptor();
         var var2: ParameterDescriptor = var3;
         if (var3 !is ValueParameterDescriptor) {
            var2 = null;
         }

         var var4: ValueParameterDescriptor = var2 as ValueParameterDescriptor;
         var var1: Boolean;
         if (var2 as ValueParameterDescriptor != null) {
            var1 = DescriptorUtilsKt.declaresOrInheritsDefaultValue(var4);
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val isVararg: Boolean
      public open get() {
         var var2: ParameterDescriptor = this.getDescriptor();
         var var1: Boolean;
         if (var2 is ValueParameterDescriptor && (var2 as ValueParameterDescriptor).getVarargElementType() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val kind: Kind
   public open val name: String?
      public open get() {
         var var2: ParameterDescriptor = this.getDescriptor();
         if (var2 !is ValueParameterDescriptor) {
            var2 = null;
         }

         var var4: ValueParameterDescriptor = var2 as ValueParameterDescriptor;
         var var5: java.lang.String = null;
         if (var4 != null) {
            if (var4.getContainingDeclaration().hasSynthesizedParameterNames()) {
               return null;
            }

            var var6: Name = var4.getName();
            if (var6.isSpecial()) {
               var5 = null;
            } else {
               var5 = var6.asString();
            }
         }

         return var5;
      }

   public open val type: KType
      public open get() {
         var var1: KotlinType = this.getDescriptor().getType();
         return new KTypeImpl(
            var1,
            (
               new Function0<Type>(this) {
                  final KParameterImpl this$0;

                  {
                     super(0);
                     this.this$0 = var1;
                  }

                  public final Type invoke() {
                     var var1: ParameterDescriptor = KParameterImpl.access$getDescriptor$p(this.this$0);
                     var var3: Type;
                     if (var1 is ReceiverParameterDescriptor
                        && UtilKt.getInstanceReceiverParameter(this.this$0.getCallable().getDescriptor()) == var1
                        && this.this$0.getCallable().getDescriptor().getKind() === CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                        var var2: DeclarationDescriptor = this.this$0.getCallable().getDescriptor().getContainingDeclaration();
                        Objects.requireNonNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        var var4: Class = UtilKt.toJavaClass(var2 as ClassDescriptor);
                        if (var4 == null) {
                           var var5: StringBuilder = new StringBuilder();
                           var5.append("Cannot determine receiver Java type of inherited declaration: ");
                           var5.append(var1);
                           throw (new KotlinReflectionInternalError(var5.toString())) as java.lang.Throwable;
                        }

                        var3 = var4;
                     } else {
                        var3 = this.this$0.getCallable().getCaller().getParameterTypes().get(this.this$0.getIndex());
                     }

                     return var3;
                  }
               }
            ) as Function0<? extends Type>
         );
      }


   init {
      this.callable = var1;
      this.index = var2;
      this.kind = var3;
      this.descriptor$delegate = ReflectProperties.lazySoft(var4);
      this.annotations$delegate = ReflectProperties.lazySoft((new Function0<java.util.List<? extends java.lang.annotation.Annotation>>(this) {
         final KParameterImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final java.util.List<java.lang.annotation.Annotation> invoke() {
            return UtilKt.computeAnnotations(KParameterImpl.access$getDescriptor$p(this.this$0));
         }
      }) as Function0);
   }

   fun getDescriptor(): ParameterDescriptor {
      return this.descriptor$delegate.getValue(this, $$delegatedProperties[0]) as ParameterDescriptor;
   }

   public override operator fun equals(other: Any?): Boolean {
      return var1 is KParameterImpl && this.callable == (var1 as KParameterImpl).callable && this.getIndex() == (var1 as KParameterImpl).getIndex();
   }

   public override fun hashCode(): Int {
      return this.callable.hashCode() * 31 + Integer.valueOf(this.getIndex()).hashCode();
   }

   public override fun toString(): String {
      return ReflectionObjectRenderer.INSTANCE.renderParameter(this);
   }
}
