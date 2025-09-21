package kotlin.reflect.jvm.internal

import java.lang.reflect.Constructor
import java.lang.reflect.Method
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.jvm.internal.TypeIntrinsics
import kotlin.reflect.KCallable
import kotlin.reflect.KClass
import kotlin.reflect.KFunction
import kotlin.reflect.KProperty
import kotlin.reflect.KType
import kotlin.reflect.KTypeParameter
import kotlin.reflect.KVisibility
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.Modality
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf
import kotlin.reflect.jvm.internal.impl.name.ClassId
import kotlin.reflect.jvm.internal.impl.name.FqName
import kotlin.reflect.jvm.internal.impl.name.Name
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor

internal class KClassImpl<T>(jClass: Class<Any>) : KDeclarationContainerImpl, KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {
   public open val annotations: List<Annotation>
      public open get() {
         return this.data.invoke().getAnnotations();
      }

   private final val classId: ClassId
   public open val constructorDescriptors: Collection<ConstructorDescriptor>
      public open get() {
         var var1: ClassDescriptor = this.getDescriptor();
         if (var1.getKind() != ClassKind.INTERFACE && var1.getKind() != ClassKind.OBJECT) {
            var var2: java.util.Collection = var1.getConstructors();
            return var2;
         } else {
            return CollectionsKt.emptyList();
         }
      }

   public open val constructors: Collection<KFunction<Any>>
      public open get() {
         return this.data.invoke().getConstructors();
      }

   public final val data: LazyVal<KClassImpl.Data>
   public open val descriptor: ClassDescriptor
   public open val isAbstract: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.ABSTRACT) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val isCompanion: Boolean
      public open get() {
         return this.getDescriptor().isCompanionObject();
      }

   public open val isData: Boolean
      public open get() {
         return this.getDescriptor().isData();
      }

   public open val isFinal: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.FINAL) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val isFun: Boolean
      public open get() {
         return this.getDescriptor().isFun();
      }

   public open val isInner: Boolean
      public open get() {
         return this.getDescriptor().isInner();
      }

   public open val isOpen: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.OPEN) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val isSealed: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.SEALED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val isValue: Boolean
      public open get() {
         return this.getDescriptor().isValue();
      }

   public open val jClass: Class<Any>
   internal final val memberScope: MemberScope
   public open val members: Collection<KCallable<*>>
      public open get() {
         return this.data.invoke().getAllMembers();
      }

   public open val nestedClasses: Collection<KClass<*>>
      public open get() {
         return this.data.invoke().getNestedClasses();
      }

   public open val objectInstance: Any?
      public open get() {
         return (T)this.data.invoke().getObjectInstance();
      }

   public open val qualifiedName: String?
      public open get() {
         return this.data.invoke().getQualifiedName();
      }

   public open val sealedSubclasses: List<KClass<out Any>>
      public open get() {
         return this.data.invoke().getSealedSubclasses();
      }

   public open val simpleName: String?
      public open get() {
         return this.data.invoke().getSimpleName();
      }

   internal final val staticScope: MemberScope
   public open val supertypes: List<KType>
      public open get() {
         return this.data.invoke().getSupertypes();
      }

   public open val typeParameters: List<KTypeParameter>
      public open get() {
         return this.data.invoke().getTypeParameters();
      }

   public open val visibility: KVisibility?
      public open get() {
         var var1: DescriptorVisibility = this.getDescriptor().getVisibility();
         return UtilKt.toKVisibility(var1);
      }


   init {
      this.jClass = var1;
      var var2: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KClassImpl<T>.Data>(this) {
         final KClassImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KClassImpl<T>.Data invoke() {
            return this.this$0.new Data(this.this$0);
         }
      }) as Function0<T>);
      this.data = var2;
   }

   fun getClassId(): ClassId {
      return RuntimeTypeMapper.INSTANCE.mapJvmClassToKotlinClassId(this.getJClass());
   }

   private fun reportUnresolvedClass(): Nothing {
      var var4: KotlinClassHeader.Kind;
      label22: {
         var var1: ReflectKotlinClass = ReflectKotlinClass.Factory.create(this.getJClass());
         if (var1 != null) {
            var var3: KotlinClassHeader = var1.getClassHeader();
            if (var3 != null) {
               var4 = var3.getKind();
               break label22;
            }
         }

         var4 = null;
      }

      if (var4 != null) {
         switch (KClassImpl$WhenMappings.$EnumSwitchMapping$0[var4.ordinal()]) {
            case 1:
            case 2:
            case 3:
               var var7: StringBuilder = new StringBuilder();
               var7.append("Packages and file facades are not yet supported in Kotlin reflection. ");
               var7.append("Meanwhile please use Java reflection to inspect this class: ");
               var7.append(this.getJClass());
               throw (new UnsupportedOperationException(var7.toString())) as java.lang.Throwable;
            case 4:
               var var6: StringBuilder = new StringBuilder();
               var6.append(
                  "This class is an internal synthetic class generated by the Kotlin compiler, such as an anonymous class for a lambda, a SAM wrapper, a callable reference, etc. It's not a Kotlin class or interface, so the reflection "
               );
               var6.append("library has no idea what declarations does it have. Please use Java reflection to inspect this class: ");
               var6.append(this.getJClass());
               throw (new UnsupportedOperationException(var6.toString())) as java.lang.Throwable;
            case 5:
               var var2: StringBuilder = new StringBuilder();
               var2.append("Unknown class: ");
               var2.append(this.getJClass());
               var2.append(" (kind = ");
               var2.append(var4);
               var2.append(')');
               throw (new KotlinReflectionInternalError(var2.toString())) as java.lang.Throwable;
            case 6:
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }

      var var5: StringBuilder = new StringBuilder();
      var5.append("Unresolved class: ");
      var5.append(this.getJClass());
      throw (new KotlinReflectionInternalError(var5.toString())) as java.lang.Throwable;
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is KClassImpl && JvmClassMappingKt.<T>getJavaObjectType(this) == JvmClassMappingKt.getJavaObjectType(var1 as KClass<T>)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   fun getDescriptor(): ClassDescriptor {
      return this.data.invoke().getDescriptor();
   }

   public override fun getFunctions(name: Name): Collection<FunctionDescriptor> {
      return CollectionsKt.plus(
         this.getMemberScope$kotlin_reflection().getContributedFunctions(var1, NoLookupLocation.FROM_REFLECTION),
         this.getStaticScope$kotlin_reflection().getContributedFunctions(var1, NoLookupLocation.FROM_REFLECTION)
      );
   }

   public override fun getLocalProperty(index: Int): PropertyDescriptor? {
      if (this.getJClass().getSimpleName() == "DefaultImpls") {
         var var3: Class = this.getJClass().getDeclaringClass();
         if (var3 != null && var3.isInterface()) {
            var var10: KClass = JvmClassMappingKt.getKotlinClass(var3);
            Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return (var10 as KClassImpl).getLocalProperty(var1);
         }
      }

      var var7: ClassDescriptor = this.getDescriptor();
      if (var7 !is DeserializedClassDescriptor) {
         var7 = null;
      }

      var var5: DeserializedClassDescriptor = var7 as DeserializedClassDescriptor;
      var var8: PropertyDescriptor = null;
      if (var5 != null) {
         var var9: GeneratedMessageLite.ExtendableMessage = var5.getClassProto();
         var var6: GeneratedMessageLite.GeneratedExtension = JvmProtoBuf.classLocalVariable;
         var var11: ProtoBuf.Property = ProtoBufUtilKt.getExtensionOrNull(var9, var6, var1);
         var8 = null;
         if (var11 != null) {
            var8 = UtilKt.deserializeToDescriptor(
               this.getJClass(), var11, var5.getC().getNameResolver(), var5.getC().getTypeTable(), var5.getMetadataVersion(), <unrepresentable>.INSTANCE
            );
         }
      }

      return var8;
   }

   fun `getMemberScope$kotlin_reflection`(): MemberScope {
      return this.getDescriptor().getDefaultType().getMemberScope();
   }

   public override fun getProperties(name: Name): Collection<PropertyDescriptor> {
      return CollectionsKt.plus(
         this.getMemberScope$kotlin_reflection().getContributedVariables(var1, NoLookupLocation.FROM_REFLECTION),
         this.getStaticScope$kotlin_reflection().getContributedVariables(var1, NoLookupLocation.FROM_REFLECTION)
      );
   }

   fun `getStaticScope$kotlin_reflection`(): MemberScope {
      var var1: MemberScope = this.getDescriptor().getStaticScope();
      return var1;
   }

   public override fun hashCode(): Int {
      return JvmClassMappingKt.getJavaObjectType(this).hashCode();
   }

   public override fun isInstance(value: Any?): Boolean {
      var var2: Int = ReflectClassUtilKt.getFunctionClassArity(this.getJClass());
      if (var2 != null) {
         return TypeIntrinsics.isFunctionOfArity(var1, var2.intValue());
      } else {
         var var3: Class = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass());
         if (var3 == null) {
            var3 = this.getJClass();
         }

         return var3.isInstance(var1);
      }
   }

   public override fun toString(): String {
      var var2: StringBuilder = new StringBuilder();
      var2.append("class ");
      var var3: ClassId = this.getClassId();
      var var1: FqName = var3.getPackageFqName();
      var var5: java.lang.String;
      if (var1.isRoot()) {
         var5 = "";
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append(var1.asString());
         var4.append(".");
         var5 = var4.toString();
      }

      var var6: java.lang.String = var3.getRelativeClassName().asString();
      var var7: java.lang.String = StringsKt.replace$default(var6, '.', '$', false, 4, null);
      var var8: StringBuilder = new StringBuilder();
      var8.append(var5);
      var8.append(var7);
      var2.append(var8.toString());
      return var2.toString();
   }

   inner class Data : KDeclarationContainerImpl.Data(var1) {
      @JvmStatic
      KProperty[] $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(KClassImpl.Data::class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")
         ),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "annotations", "getAnnotations()Ljava/util/List;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "simpleName", "getSimpleName()Ljava/lang/String;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "qualifiedName", "getQualifiedName()Ljava/lang/String;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "constructors", "getConstructors()Ljava/util/Collection;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "objectInstance", "getObjectInstance()Ljava/lang/Object;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "typeParameters", "getTypeParameters()Ljava/util/List;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "supertypes", "getSupertypes()Ljava/util/List;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")),
         Reflection.property1(
            new PropertyReference1Impl(KClassImpl.Data::class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")
         ),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")),
         Reflection.property1(
            new PropertyReference1Impl(KClassImpl.Data::class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")
         ),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")),
         Reflection.property1(new PropertyReference1Impl(KClassImpl.Data::class, "allMembers", "getAllMembers()Ljava/util/Collection;"))
      };
      KClassImpl this$0;

      public final val allMembers: Collection<KCallableImpl<*>>
         public final get() {
            return this.allMembers$delegate.getValue(this, $$delegatedProperties[17]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val allNonStaticMembers: Collection<KCallableImpl<*>>
         public final get() {
            return this.allNonStaticMembers$delegate.getValue(this, $$delegatedProperties[14]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val allStaticMembers: Collection<KCallableImpl<*>>
         public final get() {
            return this.allStaticMembers$delegate.getValue(this, $$delegatedProperties[15]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val annotations: List<Annotation>
         public final get() {
            return this.annotations$delegate.getValue(this, $$delegatedProperties[1]) as java.util.List<java.lang.annotation.Annotation>;
         }

      public final val constructors: Collection<KFunction<Any>>
         public final get() {
            return this.constructors$delegate.getValue(this, $$delegatedProperties[4]) as java.util.Collection<KFunction<T>>;
         }

      public final val declaredMembers: Collection<KCallableImpl<*>>
         public final get() {
            return this.declaredMembers$delegate.getValue(this, $$delegatedProperties[16]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val declaredNonStaticMembers: Collection<KCallableImpl<*>>
         public final get() {
            return this.declaredNonStaticMembers$delegate.getValue(this, $$delegatedProperties[10]) as java.util.Collection<KCallableImpl<?>>;
         }

      private final val declaredStaticMembers: Collection<KCallableImpl<*>>
         private final get() {
            return this.declaredStaticMembers$delegate.getValue(this, $$delegatedProperties[11]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val descriptor: ClassDescriptor
      private final val inheritedNonStaticMembers: Collection<KCallableImpl<*>>
         private final get() {
            return this.inheritedNonStaticMembers$delegate.getValue(this, $$delegatedProperties[12]) as java.util.Collection<KCallableImpl<?>>;
         }

      private final val inheritedStaticMembers: Collection<KCallableImpl<*>>
         private final get() {
            return this.inheritedStaticMembers$delegate.getValue(this, $$delegatedProperties[13]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val nestedClasses: Collection<KClass<*>>
         public final get() {
            return this.nestedClasses$delegate.getValue(this, $$delegatedProperties[5]) as java.util.Collection<KClass<?>>;
         }

      public final val objectInstance: Any?
         public final get() {
            return (T)this.objectInstance$delegate.getValue(this, $$delegatedProperties[6]);
         }

      public final val qualifiedName: String?
         public final get() {
            return this.qualifiedName$delegate.getValue(this, $$delegatedProperties[3]) as java.lang.String;
         }

      public final val sealedSubclasses: List<KClass<out Any>>
         public final get() {
            return this.sealedSubclasses$delegate.getValue(this, $$delegatedProperties[9]) as java.util.List<KClass<? extends T>>;
         }

      public final val simpleName: String?
         public final get() {
            return this.simpleName$delegate.getValue(this, $$delegatedProperties[2]) as java.lang.String;
         }

      public final val supertypes: List<KType>
         public final get() {
            return this.supertypes$delegate.getValue(this, $$delegatedProperties[8]) as java.util.List<KType>;
         }

      public final val typeParameters: List<KTypeParameter>
         public final get() {
            return this.typeParameters$delegate.getValue(this, $$delegatedProperties[7]) as java.util.List<KTypeParameter>;
         }



      private fun calculateLocalClassName(jClass: Class<*>): String {
         var var2: java.lang.String = var1.getSimpleName();
         var var3: Method = var1.getEnclosingMethod();
         if (var3 != null) {
            var var5: StringBuilder = new StringBuilder();
            var5.append(var3.getName());
            var5.append("$");
            return StringsKt.substringAfter$default(var2, var5.toString(), null, 2, null);
         } else {
            var var4: Constructor = var1.getEnclosingConstructor();
            if (var4 != null) {
               var var6: StringBuilder = new StringBuilder();
               var6.append(var4.getName());
               var6.append("$");
               return StringsKt.substringAfter$default(var2, var6.toString(), null, 2, null);
            } else {
               return StringsKt.substringAfter$default(var2, '$', null, 2, null);
            }
         }
      }

      fun getDescriptor(): ClassDescriptor {
         return this.descriptor$delegate.getValue(this, $$delegatedProperties[0]) as ClassDescriptor;
      }
   }
}
