package kotlin.reflect.jvm.internal

import java.util.ArrayList
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.jvm.internal.TypeParameterReference
import kotlin.reflect.KClass
import kotlin.reflect.KProperty
import kotlin.reflect.KType
import kotlin.reflect.KTypeParameter
import kotlin.reflect.KVariance
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
import kotlin.reflect.jvm.internal.impl.types.KotlinType

internal class KTypeParameterImpl : KTypeParameter, KClassifierImpl {
   @JvmStatic
   KProperty[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(new PropertyReference1Impl(KTypeParameterImpl::class, "upperBounds", "getUpperBounds()Ljava/util/List;"))
   };

   private final val container: KTypeParameterOwnerImpl
   public open val descriptor: TypeParameterDescriptor
   public open val isReified: Boolean
      public open get() {
         return this.getDescriptor().isReified();
      }

   public open val name: String
      public open get() {
         var var1: java.lang.String = this.getDescriptor().getName().asString();
         return var1;
      }

   public open val upperBounds: List<KType>
      public open get() {
         return this.upperBounds$delegate.getValue(this, $$delegatedProperties[0]) as java.util.List<KType>;
      }

   public open val variance: KVariance
      public open get() {
         var var1: Int = KTypeParameterImpl$WhenMappings.$EnumSwitchMapping$0[this.getDescriptor().getVariance().ordinal()];
         var var3: KVariance;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  throw new NoWhenBranchMatchedException();
               }

               var3 = KVariance.OUT;
            } else {
               var3 = KVariance.IN;
            }
         } else {
            var3 = KVariance.INVARIANT;
         }

         return var3;
      }


   fun KTypeParameterImpl(var1: KTypeParameterOwnerImpl, var2: TypeParameterDescriptor) {
      this.descriptor = var2;
      this.upperBounds$delegate = ReflectProperties.lazySoft((new Function0<java.util.List<? extends KTypeImpl>>(this) {
         final KTypeParameterImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final java.util.List<KTypeImpl> invoke() {
            var var1: java.util.List = this.this$0.getDescriptor().getUpperBounds();
            var var3: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));
            var var4: java.util.Iterator = var1.iterator();

            while (var4.hasNext()) {
               var3.add(new KTypeImpl(var4.next() as KotlinType, null, 2, null));
            }

            return var3 as java.util.List<KTypeImpl>;
         }
      }) as Function0);
      if (var1 == null) {
         var var3: KTypeParameterImpl = this;
         var var12: DeclarationDescriptor = this.getDescriptor().getContainingDeclaration();
         var var4: Any;
         if (var12 is ClassDescriptor) {
            var4 = var3.toKClassImpl(var12 as ClassDescriptor);
         } else {
            if (var12 !is CallableMemberDescriptor) {
               var4 = new StringBuilder();
               var4.append("Unknown type parameter container: ");
               var4.append(var12);
               throw (new KotlinReflectionInternalError(var4.toString())) as java.lang.Throwable;
            }

            var var5: DeclarationDescriptor = (var12 as CallableMemberDescriptor).getContainingDeclaration();
            var var6: KClassImpl;
            if (var5 is ClassDescriptor) {
               var6 = var3.toKClassImpl(var5 as ClassDescriptor);
            } else {
               var var7: DeclarationDescriptor;
               if (var12 !is DeserializedMemberDescriptor) {
                  var7 = null;
               } else {
                  var7 = var12;
               }

               var var8: DeserializedMemberDescriptor = var7 as DeserializedMemberDescriptor;
               if (var7 as DeserializedMemberDescriptor == null) {
                  var4 = new StringBuilder();
                  var4.append("Non-class callable descriptor must be deserialized: ");
                  var4.append(var12);
                  throw (new KotlinReflectionInternalError(var4.toString())) as java.lang.Throwable;
               }

               var var9: KClass = JvmClassMappingKt.getKotlinClass(var3.getContainerClass(var8));
               Objects.requireNonNull(var9, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
               var6 = var9 as KClassImpl;
            }

            var4 = var12.accept(new CreateKCallableVisitor(var6), Unit.INSTANCE);
         }

         var1 = var4 as KTypeParameterOwnerImpl;
      }

      this.container = var1;
   }

   private fun DeserializedMemberDescriptor.getContainerClass(): Class<*> {
      var var3: DeserializedContainerSource = var1.getContainerSource();
      if (var3 !is JvmPackagePartSource) {
         var3 = null;
      }

      var var5: JvmPackagePartSource = var3 as JvmPackagePartSource;
      var var6: KotlinJvmBinaryClass;
      if (var3 as JvmPackagePartSource != null) {
         var6 = var5.getKnownJvmBinaryClass();
      } else {
         var6 = null;
      }

      if (var6 !is ReflectKotlinClass) {
         var6 = null;
      }

      var var7: ReflectKotlinClass = var6 as ReflectKotlinClass;
      if (var6 as ReflectKotlinClass != null) {
         var var8: Class = var7.getKlass();
         if (var8 != null) {
            return var8;
         }
      }

      var var9: StringBuilder = new StringBuilder();
      var9.append("Container of deserialized member is not resolved: ");
      var9.append(var1);
      throw (new KotlinReflectionInternalError(var9.toString())) as java.lang.Throwable;
   }

   private fun ClassDescriptor.toKClassImpl(): KClassImpl<*> {
      var var2: Class = UtilKt.toJavaClass(var1);
      var var3: KClass;
      if (var2 != null) {
         var3 = JvmClassMappingKt.getKotlinClass(var2);
      } else {
         var3 = null;
      }

      var var4: KClassImpl = var3 as KClassImpl;
      if (var3 as KClassImpl != null) {
         return var4;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Type parameter container is not resolved: ");
         var5.append(var1.getContainingDeclaration());
         throw (new KotlinReflectionInternalError(var5.toString())) as java.lang.Throwable;
      }
   }

   public override operator fun equals(other: Any?): Boolean {
      return var1 is KTypeParameterImpl && this.container == (var1 as KTypeParameterImpl).container && this.getName() == (var1 as KTypeParameterImpl).getName();
   }

   fun getDescriptor(): TypeParameterDescriptor {
      return this.descriptor;
   }

   public override fun hashCode(): Int {
      return this.container.hashCode() * 31 + this.getName().hashCode();
   }

   public override fun toString(): String {
      return TypeParameterReference.Companion.toString(this);
   }
}
