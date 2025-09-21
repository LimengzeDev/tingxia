package kotlin.reflect.jvm.internal

import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KCallable
import kotlin.reflect.KProperty
import kotlin.reflect.jvm.internal.ReflectProperties.LazyVal
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil
import kotlin.reflect.jvm.internal.impl.name.Name
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope

internal class KPackageImpl(jClass: Class<*>, usageModuleName: String?) : KDeclarationContainerImpl {
   public open val constructorDescriptors: Collection<ConstructorDescriptor>
      public open get() {
         return CollectionsKt.emptyList();
      }

   private final val data: LazyVal<KPackageImpl.Data>
   public open val jClass: Class<*>
   public open val members: Collection<KCallable<*>>
      public open get() {
         return this.data.invoke().getMembers();
      }

   protected open val methodOwner: Class<*>
      protected open get() {
         var var1: Class = this.data.invoke().getMultifileFacade();
         if (var1 == null) {
            var1 = this.getJClass();
         }

         return var1;
      }

   private final val scope: MemberScope
   public final val usageModuleName: String?

   init {
      this.jClass = var1;
      this.usageModuleName = var2;
      var var3: ReflectProperties.LazyVal = ReflectProperties.lazy((new Function0<KPackageImpl.Data>(this) {
         final KPackageImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KPackageImpl.Data invoke() {
            return this.this$0.new Data(this.this$0);
         }
      }) as Function0);
      this.data = var3;
   }

   fun getScope(): MemberScope {
      return this.data.invoke().getScope();
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is KPackageImpl && this.getJClass() == (var1 as KPackageImpl).getJClass()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override fun getFunctions(name: Name): Collection<FunctionDescriptor> {
      return this.getScope().getContributedFunctions(var1, NoLookupLocation.FROM_REFLECTION);
   }

   public override fun getLocalProperty(index: Int): PropertyDescriptor? {
      var var4: Triple = this.data.invoke().getMetadata();
      var var2: PropertyDescriptor = null;
      if (var4 != null) {
         var var6: JvmNameResolver = var4.component1() as JvmNameResolver;
         var var5: ProtoBuf.Package = var4.component2() as ProtoBuf.Package;
         var var11: JvmMetadataVersion = var4.component3() as JvmMetadataVersion;
         var var8: GeneratedMessageLite.ExtendableMessage = var5;
         var var7: GeneratedMessageLite.GeneratedExtension = JvmProtoBuf.packageLocalVariable;
         var var14: ProtoBuf.Property = ProtoBufUtilKt.getExtensionOrNull(var8, var7, var1);
         var2 = null;
         if (var14 != null) {
            var var9: Class = this.getJClass();
            var var10: MessageLite = var14;
            var var13: NameResolver = var6;
            var var12: ProtoBuf.TypeTable = var5.getTypeTable();
            var2 = UtilKt.deserializeToDescriptor(var9, var10, var13, new TypeTable(var12), var11, <unrepresentable>.INSTANCE);
         }
      }

      return var2;
   }

   public override fun getProperties(name: Name): Collection<PropertyDescriptor> {
      return this.getScope().getContributedVariables(var1, NoLookupLocation.FROM_REFLECTION);
   }

   public override fun hashCode(): Int {
      return this.getJClass().hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("file class ");
      var1.append(ReflectClassUtilKt.getClassId(this.getJClass()).asSingleFqName());
      return var1.toString();
   }

   private inner class Data : KDeclarationContainerImpl.Data(var1) {
      @JvmStatic
      KProperty[] $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(
               KPackageImpl.Data::class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;"
            )
         ),
         Reflection.property1(new PropertyReference1Impl(KPackageImpl.Data::class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")),
         Reflection.property1(new PropertyReference1Impl(KPackageImpl.Data::class, "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")),
         Reflection.property1(new PropertyReference1Impl(KPackageImpl.Data::class, "metadata", "getMetadata()Lkotlin/Triple;")),
         Reflection.property1(new PropertyReference1Impl(KPackageImpl.Data::class, "members", "getMembers()Ljava/util/Collection;"))
      };
      KPackageImpl this$0;

      private final val kotlinClass: ReflectKotlinClass?
      public final val members: Collection<KCallableImpl<*>>
         public final get() {
            return this.members$delegate.getValue(this, $$delegatedProperties[4]) as java.util.Collection<KCallableImpl<?>>;
         }

      public final val metadata: Triple<JvmNameResolver, Package, JvmMetadataVersion>?
         public final get() {
            return this.metadata$delegate.getValue(this, $$delegatedProperties[3]) as Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion>;
         }

      public final val multifileFacade: Class<*>?
         public final get() {
            return this.multifileFacade$delegate.getValue(this, $$delegatedProperties[2]) as Class<*>;
         }

      public final val scope: MemberScope

      init {
         this.this$0 = var1;
         this.kotlinClass$delegate = ReflectProperties.lazySoft((new Function0<ReflectKotlinClass>(this) {
            final KPackageImpl.Data this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final ReflectKotlinClass invoke() {
               return ReflectKotlinClass.Factory.create(this.this$0.this$0.getJClass());
            }
         }) as Function0);
         this.scope$delegate = ReflectProperties.lazySoft((new Function0<MemberScope>(this) {
            final KPackageImpl.Data this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final MemberScope invoke() {
               var var1: ReflectKotlinClass = KPackageImpl.Data.access$getKotlinClass$p(this.this$0);
               var var2: MemberScope;
               if (var1 != null) {
                  var2 = this.this$0.getModuleData().getPackagePartScopeCache().getPackagePartScope(var1);
               } else {
                  var2 = MemberScope.Empty.INSTANCE;
               }

               return var2;
            }
         }) as Function0);
         this.multifileFacade$delegate = ReflectProperties.lazy((new Function0<Class<?>>(this) {
            final KPackageImpl.Data this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final Class<?> invoke() {
               var var3: java.lang.String;
               label23: {
                  var var2: ReflectKotlinClass = KPackageImpl.Data.access$getKotlinClass$p(this.this$0);
                  if (var2 != null) {
                     var var5: KotlinClassHeader = var2.getClassHeader();
                     if (var5 != null) {
                        var3 = var5.getMultifileClassName();
                        break label23;
                     }
                  }

                  var3 = null;
               }

               var var6: Class = null;
               if (var3 != null) {
                  var var1: Boolean;
                  if (var3.length() > 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  var6 = null;
                  if (var1) {
                     var6 = this.this$0.this$0.getJClass().getClassLoader().loadClass(StringsKt.replace$default(var3, '/', '.', false, 4, null));
                  }
               }

               return var6;
            }
         }) as Function0);
         this.metadata$delegate = ReflectProperties.lazy(
            (new Function0<Triple<? extends JvmNameResolver, ? extends ProtoBuf.Package, ? extends JvmMetadataVersion>>(this) {
               final KPackageImpl.Data this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final Triple<JvmNameResolver, ProtoBuf.Package, JvmMetadataVersion> invoke() {
                  var var3: ReflectKotlinClass = KPackageImpl.Data.access$getKotlinClass$p(this.this$0);
                  var var1: Triple = null;
                  if (var3 != null) {
                     var var7: KotlinClassHeader = var3.getClassHeader();
                     var1 = null;
                     if (var7 != null) {
                        var var5: Array<java.lang.String> = var7.getData();
                        var var4: Array<java.lang.String> = var7.getStrings();
                        var1 = null;
                        if (var5 != null) {
                           var1 = null;
                           if (var4 != null) {
                              var var6: Pair = JvmProtoBufUtil.readPackageDataFrom(var5, var4);
                              var1 = new Triple<>(var6.component1() as JvmNameResolver, var6.component2() as ProtoBuf.Package, var7.getMetadataVersion());
                           }
                        }
                     }
                  }

                  return var1;
               }
            }) as Function0
         );
         this.members$delegate = ReflectProperties.lazySoft((new Function0<java.util.Collection<? extends KCallableImpl<?>>>(this) {
            final KPackageImpl.Data this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final java.util.Collection<KCallableImpl<?>> invoke() {
               return this.this$0.this$0.getMembers(this.this$0.getScope(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
         }) as Function0);
      }

      fun getKotlinClass(): ReflectKotlinClass {
         return this.kotlinClass$delegate.getValue(this, $$delegatedProperties[0]) as ReflectKotlinClass;
      }

      fun getScope(): MemberScope {
         return this.scope$delegate.getValue(this, $$delegatedProperties[1]) as MemberScope;
      }
   }
}
