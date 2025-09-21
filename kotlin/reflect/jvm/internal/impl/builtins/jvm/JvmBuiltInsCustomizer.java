package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {
   static final KProperty<Object>[] $$delegatedProperties;
   private final NotNullLazyValue cloneableType$delegate;
   private final JavaToKotlinClassMapper j2kClassMapper;
   private final CacheWithNotNullValues<FqName, ClassDescriptor> javaAnalogueClassesWithCustomSupertypeCache;
   private final KotlinType mockSerializableType;
   private final ModuleDescriptor moduleDescriptor;
   private final NotNullLazyValue notConsideredDeprecation$delegate;
   private final NotNullLazyValue settings$delegate;

   static {
      Class<JvmBuiltInsCustomizer> var0 = JvmBuiltInsCustomizer.class;
      $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;"
            )
         ),
         Reflection.property1(
            new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")
         ),
         Reflection.property1(
            new PropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(var0),
               "notConsideredDeprecation",
               "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"
            )
         )
      };
   }

   public JvmBuiltInsCustomizer(ModuleDescriptor var1, StorageManager var2, Function0<JvmBuiltIns.Settings> var3) {
      Intrinsics.checkNotNullParameter(var1, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "settingsComputation");
      super();
      this.moduleDescriptor = var1;
      this.j2kClassMapper = JavaToKotlinClassMapper.INSTANCE;
      this.settings$delegate = var2.createLazyValue(var3);
      this.mockSerializableType = this.createMockJavaIoSerializableType(var2);
      this.cloneableType$delegate = var2.createLazyValue(
         (Function0)(
            new Function0<SimpleType>(this, var2) {
               final StorageManager $storageManager;
               final JvmBuiltInsCustomizer this$0;

               {
                  this.this$0 = var1;
                  this.$storageManager = var2;
               }

               public final SimpleType invoke() {
                  return FindClassInModuleKt.findNonGenericClassAcrossDependencies(
                        this.this$0.getSettings().getOwnerModuleDescriptor(),
                        JvmBuiltInClassDescriptorFactory.Companion.getCLONEABLE_CLASS_ID(),
                        new NotFoundClasses(this.$storageManager, this.this$0.getSettings().getOwnerModuleDescriptor())
                     )
                     .getDefaultType();
               }
            }
         )
      );
      this.javaAnalogueClassesWithCustomSupertypeCache = var2.createCacheWithNotNullValues();
      this.notConsideredDeprecation$delegate = var2.createLazyValue(
         (Function0)(
            new Function0<Annotations>(this) {
               final JvmBuiltInsCustomizer this$0;

               {
                  this.this$0 = var1;
               }

               public final Annotations invoke() {
                  AnnotationDescriptor var1 = AnnotationUtilKt.createDeprecatedAnnotation$default(
                     this.this$0.moduleDescriptor.getBuiltIns(),
                     "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version",
                     null,
                     null,
                     6,
                     null
                  );
                  return Annotations.Companion.create(CollectionsKt.listOf(var1));
               }
            }
         )
      );
   }

   private final SimpleFunctionDescriptor createCloneForArray(DeserializedClassDescriptor var1, SimpleFunctionDescriptor var2) {
      FunctionDescriptor.CopyBuilder var4 = var2.newCopyBuilder();
      var4.setOwner(var1);
      var4.setVisibility(DescriptorVisibilities.PUBLIC);
      var4.setReturnType(var1.getDefaultType());
      var4.setDispatchReceiverParameter(var1.getThisAsReceiverParameter());
      SimpleFunctionDescriptor var3 = (SimpleFunctionDescriptor)var4.build();
      Intrinsics.checkNotNull(var3);
      return var3;
   }

   private final KotlinType createMockJavaIoSerializableType(StorageManager var1) {
      PackageFragmentDescriptorImpl var3 = new PackageFragmentDescriptorImpl(this.moduleDescriptor, new FqName("java.io")) {
         public MemberScope.Empty getMemberScope() {
            return MemberScope.Empty.INSTANCE;
         }
      };
      List var2 = CollectionsKt.listOf(new LazyWrappedType(var1, (Function0<? extends KotlinType>)(new Function0<KotlinType>(this) {
         final JvmBuiltInsCustomizer this$0;

         {
            this.this$0 = var1;
         }

         public final KotlinType invoke() {
            SimpleType var1 = this.this$0.moduleDescriptor.getBuiltIns().getAnyType();
            Intrinsics.checkNotNullExpressionValue(var1, "moduleDescriptor.builtIns.anyType");
            return var1;
         }
      })));
      ClassDescriptorImpl var4 = new ClassDescriptorImpl(
         var3, Name.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, var2, SourceElement.NO_SOURCE, false, var1
      );
      var4.initialize(MemberScope.Empty.INSTANCE, SetsKt.emptySet(), null);
      SimpleType var5 = var4.getDefaultType();
      Intrinsics.checkNotNullExpressionValue(var5, "mockSerializableClass.defaultType");
      return var5;
   }

   private final Collection<SimpleFunctionDescriptor> getAdditionalFunctions(
      ClassDescriptor var1, Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      LazyJavaClassDescriptor var8 = this.getJavaAnalogue(var1);
      if (var8 == null) {
         return CollectionsKt.emptyList();
      } else {
         JavaToKotlinClassMapper var6 = this.j2kClassMapper;
         DeclarationDescriptor var7 = var8;
         Iterable var11 = var6.mapPlatformClass(DescriptorUtilsKt.getFqNameSafe(var7), FallbackBuiltIns.Companion.getInstance());
         ClassDescriptor var9 = CollectionsKt.lastOrNull(var11);
         if (var9 == null) {
            return CollectionsKt.emptyList();
         } else {
            SmartSet.Companion var10 = SmartSet.Companion;
            Collection var17 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10));
            Iterator var27 = var11.iterator();

            while (var27.hasNext()) {
               var17.add(DescriptorUtilsKt.getFqNameSafe((ClassDescriptor)var27.next()));
            }

            SmartSet var18 = var10.create((List)var17);
            boolean var5 = this.j2kClassMapper.isMutable(var1);
            MemberScope var12 = this.javaAnalogueClassesWithCustomSupertypeCache
               .computeIfAbsent(DescriptorUtilsKt.getFqNameSafe(var7), (Function0<? extends ClassDescriptor>)(new Function0<ClassDescriptor>(var8, var9) {
                  final LazyJavaClassDescriptor $javaAnalogueDescriptor;
                  final ClassDescriptor $kotlinMutableClassIfContainer;

                  {
                     this.$javaAnalogueDescriptor = var1;
                     this.$kotlinMutableClassIfContainer = var2;
                  }

                  public final ClassDescriptor invoke() {
                     LazyJavaClassDescriptor var2 = this.$javaAnalogueDescriptor;
                     JavaResolverCache var1 = JavaResolverCache.EMPTY;
                     Intrinsics.checkNotNullExpressionValue(var1, "EMPTY");
                     return var2.copy$descriptors_jvm(var1, this.$kotlinMutableClassIfContainer);
                  }
               }))
               .getUnsubstitutedMemberScope();
            Intrinsics.checkNotNullExpressionValue(var12, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
            Iterable var14 = (Iterable)var2.invoke(var12);
            Collection var13 = new ArrayList();

            for (Object var19 : var14) {
               boolean var16;
               label54: {
                  SimpleFunctionDescriptor var15 = (SimpleFunctionDescriptor)var19;
                  CallableMemberDescriptor.Kind var21 = var15.getKind();
                  CallableMemberDescriptor.Kind var25 = CallableMemberDescriptor.Kind.DECLARATION;
                  boolean var4 = true;
                  if (var21 == var25 && var15.getVisibility().isPublicAPI() && !KotlinBuiltIns.isDeprecated(var15)) {
                     label49: {
                        Collection var22 = var15.getOverriddenDescriptors();
                        Intrinsics.checkNotNullExpressionValue(var22, "analogueMember.overriddenDescriptors");
                        Iterable var23 = var22;
                        if (!((Collection)var23).isEmpty()) {
                           Iterator var24 = var23.iterator();

                           while (var24.hasNext()) {
                              DeclarationDescriptor var26 = ((FunctionDescriptor)var24.next()).getContainingDeclaration();
                              Intrinsics.checkNotNullExpressionValue(var26, "it.containingDeclaration");
                              if (var18.contains(DescriptorUtilsKt.getFqNameSafe(var26))) {
                                 var16 = true;
                                 break label49;
                              }
                           }
                        }

                        var16 = false;
                     }

                     if (!var16 && !this.isMutabilityViolation(var15, var5)) {
                        var16 = var4;
                        break label54;
                     }
                  }

                  var16 = false;
               }

               if (var16) {
                  var13.add(var19);
               }
            }

            return var13;
         }
      }
   }

   private final SimpleType getCloneableType() {
      return StorageKt.getValue(this.cloneableType$delegate, this, $$delegatedProperties[1]);
   }

   private static final boolean getConstructors$isEffectivelyTheSameAs(ConstructorDescriptor var0, TypeSubstitutor var1, ConstructorDescriptor var2) {
      boolean var3;
      if (OverridingUtil.getBothWaysOverridability(var0, var2.substitute(var1)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private final LazyJavaClassDescriptor getJavaAnalogue(ClassDescriptor var1) {
      boolean var2 = KotlinBuiltIns.isAny(var1);
      Object var3 = null;
      if (var2) {
         return null;
      } else {
         DeclarationDescriptor var5 = var1;
         if (!KotlinBuiltIns.isUnderKotlinPackage(var5)) {
            return null;
         } else {
            FqNameUnsafe var6 = DescriptorUtilsKt.getFqNameUnsafe(var5);
            if (!var6.isSafe()) {
               return null;
            } else {
               ClassId var7 = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(var6);
               FqName var8;
               if (var7 == null) {
                  var8 = null;
               } else {
                  var8 = var7.asSingleFqName();
               }

               if (var8 == null) {
                  return null;
               } else {
                  ClassDescriptor var4 = DescriptorUtilKt.resolveClassByFqName(
                     this.getSettings().getOwnerModuleDescriptor(), var8, NoLookupLocation.FROM_BUILTINS
                  );
                  LazyJavaClassDescriptor var9 = (LazyJavaClassDescriptor)var3;
                  if (var4 instanceof LazyJavaClassDescriptor) {
                     var9 = (LazyJavaClassDescriptor)var4;
                  }

                  return var9;
               }
            }
         }
      }
   }

   private final JvmBuiltInsCustomizer.JDKMemberStatus getJdkMethodStatus(FunctionDescriptor var1) {
      ClassDescriptor var2 = (ClassDescriptor)var1.getContainingDeclaration();
      String var3 = MethodSignatureMappingKt.computeJvmDescriptor$default(var1, false, false, 3, null);
      Ref.ObjectRef var4 = new Ref.ObjectRef();
      Object var5 = DFS.dfs(CollectionsKt.listOf(var2), new DFS.Neighbors<ClassDescriptor>(this) {
         final JvmBuiltInsCustomizer this$0;

         {
            this.this$0 = var1;
         }

         public final Iterable<ClassDescriptor> getNeighbors(ClassDescriptor var1) {
            Collection var6 = var1.getTypeConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var6, "it.typeConstructor.supertypes");
            Iterable var7 = var6;
            JvmBuiltInsCustomizer var4 = this.this$0;
            Collection var3 = new ArrayList();
            Iterator var5 = var7.iterator();

            while (var5.hasNext()) {
               ClassifierDescriptor var8 = ((KotlinType)var5.next()).getConstructor().getDeclarationDescriptor();
               Object var2 = null;
               ClassifierDescriptor var9;
               if (var8 == null) {
                  var9 = null;
               } else {
                  var9 = var8.getOriginal();
               }

               if (var9 instanceof ClassDescriptor) {
                  var1 = (ClassDescriptor)var9;
               } else {
                  var1 = null;
               }

               LazyJavaClassDescriptor var11;
               if (var1 == null) {
                  var11 = (LazyJavaClassDescriptor)var2;
               } else {
                  var11 = var4.getJavaAnalogue(var1);
               }

               if (var11 != null) {
                  var3.add(var11);
               }
            }

            return var3;
         }
      }, new DFS.AbstractNodeHandler<ClassDescriptor, JvmBuiltInsCustomizer.JDKMemberStatus>(var3, var4) {
         final String $jvmDescriptor;
         final Ref.ObjectRef<JvmBuiltInsCustomizer.JDKMemberStatus> $result;

         {
            this.$jvmDescriptor = var1;
            this.$result = var2;
         }

         public boolean beforeChildren(ClassDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "javaClassDescriptor");
            String var3 = MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, var1, this.$jvmDescriptor);
            if (JvmBuiltInsSignatures.INSTANCE.getHIDDEN_METHOD_SIGNATURES().contains(var3)) {
               this.$result.element = JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN;
            } else if (JvmBuiltInsSignatures.INSTANCE.getVISIBLE_METHOD_SIGNATURES().contains(var3)) {
               this.$result.element = JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE;
            } else if (JvmBuiltInsSignatures.INSTANCE.getDROP_LIST_METHOD_SIGNATURES().contains(var3)) {
               this.$result.element = JvmBuiltInsCustomizer.JDKMemberStatus.DROP;
            }

            boolean var2;
            if (this.$result.element == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public JvmBuiltInsCustomizer.JDKMemberStatus result() {
            JvmBuiltInsCustomizer.JDKMemberStatus var2 = this.$result.element;
            JvmBuiltInsCustomizer.JDKMemberStatus var1 = var2;
            if (var2 == null) {
               var1 = JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED;
            }

            return var1;
         }
      });
      Intrinsics.checkNotNullExpressionValue(
         var5,
         "private fun FunctionDescriptor.getJdkMethodStatus(): JDKMemberStatus {\n        val owner = containingDeclaration as ClassDescriptor\n        val jvmDescriptor = computeJvmDescriptor()\n        var result: JDKMemberStatus? = null\n        return DFS.dfs<ClassDescriptor, JDKMemberStatus>(\n            listOf(owner),\n            {\n                // Search through mapped supertypes to determine that Set.toArray should be invisible, while we have only\n                // Collection.toArray there explicitly\n                // Note, that we can't find j.u.Collection.toArray within overriddenDescriptors of j.u.Set.toArray\n                it.typeConstructor.supertypes.mapNotNull {\n                    (it.constructor.declarationDescriptor?.original as? ClassDescriptor)?.getJavaAnalogue()\n                }\n            },\n            object : DFS.AbstractNodeHandler<ClassDescriptor, JDKMemberStatus>() {\n                override fun beforeChildren(javaClassDescriptor: ClassDescriptor): Boolean {\n                    val signature = SignatureBuildingComponents.signature(javaClassDescriptor, jvmDescriptor)\n                    when (signature) {\n                        in HIDDEN_METHOD_SIGNATURES -> result = JDKMemberStatus.HIDDEN\n                        in VISIBLE_METHOD_SIGNATURES -> result = JDKMemberStatus.VISIBLE\n                        in DROP_LIST_METHOD_SIGNATURES -> result = JDKMemberStatus.DROP\n                    }\n\n                    return result == null\n                }\n\n                override fun result() = result ?: JDKMemberStatus.NOT_CONSIDERED\n            })\n    }"
      );
      return (JvmBuiltInsCustomizer.JDKMemberStatus)var5;
   }

   private final Annotations getNotConsideredDeprecation() {
      return StorageKt.getValue(this.notConsideredDeprecation$delegate, this, $$delegatedProperties[2]);
   }

   private final JvmBuiltIns.Settings getSettings() {
      return StorageKt.getValue(this.settings$delegate, this, $$delegatedProperties[0]);
   }

   private final boolean isMutabilityViolation(SimpleFunctionDescriptor var1, boolean var2) {
      ClassDescriptor var3 = (ClassDescriptor)var1.getContainingDeclaration();
      String var4 = MethodSignatureMappingKt.computeJvmDescriptor$default(var1, false, false, 3, null);
      if (var2
         ^ JvmBuiltInsSignatures.INSTANCE
            .getMUTABLE_METHOD_SIGNATURES()
            .contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, var3, var4))) {
         return true;
      } else {
         Boolean var5 = DFS.ifAny(
            CollectionsKt.listOf(var1),
            <unrepresentable>.INSTANCE,
            (Function1<CallableMemberDescriptor, Boolean>)(
               new Function1<CallableMemberDescriptor, Boolean>(this) {
                  final JvmBuiltInsCustomizer this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Boolean invoke(CallableMemberDescriptor var1) {
                     boolean var2;
                     if (var1.getKind() == CallableMemberDescriptor.Kind.DECLARATION
                        && this.this$0.j2kClassMapper.isMutable((ClassDescriptor)var1.getContainingDeclaration())) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }
               }
            )
         );
         Intrinsics.checkNotNullExpressionValue(
            var5,
            "private fun SimpleFunctionDescriptor.isMutabilityViolation(isMutable: Boolean): Boolean {\n        val owner = containingDeclaration as ClassDescriptor\n        val jvmDescriptor = computeJvmDescriptor()\n\n        if ((SignatureBuildingComponents.signature(owner, jvmDescriptor) in MUTABLE_METHOD_SIGNATURES) xor isMutable) return true\n\n        return DFS.ifAny<CallableMemberDescriptor>(\n            listOf(this),\n            { it.original.overriddenDescriptors }\n        ) { overridden ->\n            overridden.kind == CallableMemberDescriptor.Kind.DECLARATION &&\n                    j2kClassMapper.isMutable(overridden.containingDeclaration as ClassDescriptor)\n        }\n    }"
         );
         return var5;
      }
   }

   private final boolean isTrivialCopyConstructorFor(ConstructorDescriptor var1, ClassDescriptor var2) {
      int var3 = var1.getValueParameters().size();
      boolean var4 = true;
      if (var3 == 1) {
         List var5 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "valueParameters");
         ClassifierDescriptor var6 = CollectionsKt.<ValueParameterDescriptor>single(var5).getType().getConstructor().getDeclarationDescriptor();
         FqNameUnsafe var7;
         if (var6 == null) {
            var7 = null;
         } else {
            var7 = DescriptorUtilsKt.getFqNameUnsafe(var6);
         }

         if (Intrinsics.areEqual(var7, DescriptorUtilsKt.getFqNameUnsafe(var2))) {
            return var4;
         }
      }

      return false;
   }

   @Override
   public Collection<ClassConstructorDescriptor> getConstructors(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      if (var1.getKind() == ClassKind.CLASS && this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         LazyJavaClassDescriptor var9 = this.getJavaAnalogue(var1);
         if (var9 == null) {
            return CollectionsKt.emptyList();
         } else {
            ClassDescriptor var8 = JavaToKotlinClassMapper.mapJavaToKotlin$default(
               this.j2kClassMapper, DescriptorUtilsKt.getFqNameSafe(var9), FallbackBuiltIns.Companion.getInstance(), null, 4, null
            );
            if (var8 == null) {
               return CollectionsKt.emptyList();
            } else {
               ClassDescriptor var7 = var9;
               TypeSubstitutor var6 = MappingUtilKt.createMappedTypeParametersSubstitution(var8, var7).buildSubstitutor();
               Iterable var10 = var9.getConstructors();
               Collection var16 = new ArrayList();
               Iterator var11 = var10.iterator();

               while (true) {
                  boolean var5 = var11.hasNext();
                  boolean var4 = false;
                  if (!var5) {
                     Iterable var17 = (List)var16;
                     Collection var15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10));

                     for (ClassConstructorDescriptor var20 : var17) {
                        FunctionDescriptor.CopyBuilder var22 = var20.newCopyBuilder();
                        var22.setOwner(var1);
                        var22.setReturnType(var1.getDefaultType());
                        var22.setPreserveSourceElement();
                        var22.setSubstitution(var6.getSubstitution());
                        if (!JvmBuiltInsSignatures.INSTANCE
                           .getVISIBLE_CONSTRUCTOR_SIGNATURES()
                           .contains(
                              MethodSignatureBuildingUtilsKt.signature(
                                 SignatureBuildingComponents.INSTANCE,
                                 var7,
                                 MethodSignatureMappingKt.computeJvmDescriptor$default(var20, false, false, 3, null)
                              )
                           )) {
                           var22.setAdditionalAnnotations(this.getNotConsideredDeprecation());
                        }

                        FunctionDescriptor var21 = var22.build();
                        Objects.requireNonNull(var21, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                        var15.add((ClassConstructorDescriptor)var21);
                     }

                     return var15;
                  }

                  Object var12 = var11.next();
                  ClassConstructorDescriptor var19 = (ClassConstructorDescriptor)var12;
                  boolean var3 = var4;
                  if (var19.getVisibility().isPublicAPI()) {
                     boolean var2;
                     label61: {
                        Collection var13 = var8.getConstructors();
                        Intrinsics.checkNotNullExpressionValue(var13, "defaultKotlinVersion.constructors");
                        Iterable var23 = var13;
                        if (!((Collection)var23).isEmpty()) {
                           for (ClassConstructorDescriptor var14 : var23) {
                              Intrinsics.checkNotNullExpressionValue(var14, "it");
                              if (getConstructors$isEffectivelyTheSameAs(var14, var6, var19)) {
                                 var2 = false;
                                 break label61;
                              }
                           }
                        }

                        var2 = true;
                     }

                     var3 = var4;
                     if (var2) {
                        var3 = var4;
                        if (!this.isTrivialCopyConstructorFor(var19, var1)) {
                           var3 = var4;
                           if (!KotlinBuiltIns.isDeprecated(var19)) {
                              var3 = var4;
                              if (!JvmBuiltInsSignatures.INSTANCE
                                 .getHIDDEN_CONSTRUCTOR_SIGNATURES()
                                 .contains(
                                    MethodSignatureBuildingUtilsKt.signature(
                                       SignatureBuildingComponents.INSTANCE,
                                       var7,
                                       MethodSignatureMappingKt.computeJvmDescriptor$default(var19, false, false, 3, null)
                                    )
                                 )) {
                                 var3 = true;
                              }
                           }
                        }
                     }
                  }

                  if (var3) {
                     var16.add(var12);
                  }
               }
            }
         }
      } else {
         return CollectionsKt.emptyList();
      }
   }

   @Override
   public Collection<SimpleFunctionDescriptor> getFunctions(Name var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "classDescriptor");
      boolean var4 = Intrinsics.areEqual(var1, CloneableClassScope.Companion.getCLONE_NAME());
      int var3 = 1;
      if (var4 && var2 instanceof DeserializedClassDescriptor && KotlinBuiltIns.isArrayOrPrimitiveArray(var2)) {
         DeserializedClassDescriptor var12 = (DeserializedClassDescriptor)var2;
         List var14 = var12.getClassProto().getFunctionList();
         Intrinsics.checkNotNullExpressionValue(var14, "classDescriptor.classProto.functionList");
         Iterable var15 = var14;
         if (!(var15 instanceof Collection) || !((Collection)var15).isEmpty()) {
            for (ProtoBuf.Function var17 : var15) {
               if (Intrinsics.areEqual(
                  NameResolverUtilKt.getName(var12.getC().getNameResolver(), var17.getName()), CloneableClassScope.Companion.getCLONE_NAME()
               )) {
                  return var3
                     ? CollectionsKt.emptyList()
                     : CollectionsKt.listOf(
                        this.createCloneForArray(
                           var12, CollectionsKt.single(this.getCloneableType().getMemberScope().getContributedFunctions(var1, NoLookupLocation.FROM_BUILTINS))
                        )
                     );
               }
            }
         }

         var3 = (boolean)0;
         return var3
            ? CollectionsKt.emptyList()
            : CollectionsKt.listOf(
               this.createCloneForArray(
                  var12, CollectionsKt.single(this.getCloneableType().getMemberScope().getContributedFunctions(var1, NoLookupLocation.FROM_BUILTINS))
               )
            );
      } else if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         return CollectionsKt.emptyList();
      } else {
         Iterable var8 = this.getAdditionalFunctions(
            var2,
            (Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>>)(
               new Function1<MemberScope, Collection<? extends SimpleFunctionDescriptor>>(var1) {
                  final Name $name;

                  {
                     this.$name = var1;
                  }

                  public final Collection<SimpleFunctionDescriptor> invoke(MemberScope var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     return var1.getContributedFunctions(this.$name, NoLookupLocation.FROM_BUILTINS);
                  }
               }
            )
         );
         Collection var5 = new ArrayList();

         for (SimpleFunctionDescriptor var9 : var8) {
            label62: {
               FunctionDescriptor var7 = var9.substitute(
                  MappingUtilKt.createMappedTypeParametersSubstitution((ClassDescriptor)var9.getContainingDeclaration(), var2).buildSubstitutor()
               );
               Objects.requireNonNull(var7, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
               FunctionDescriptor.CopyBuilder var18 = ((SimpleFunctionDescriptor)var7).newCopyBuilder();
               var18.setOwner(var2);
               var18.setDispatchReceiverParameter(var2.getThisAsReceiverParameter());
               var18.setPreserveSourceElement();
               JvmBuiltInsCustomizer.JDKMemberStatus var10 = this.getJdkMethodStatus(var9);
               var3 = JvmBuiltInsCustomizer.WhenMappings.$EnumSwitchMapping$0[var10.ordinal()];
               var11 = null;
               if (var3 != 1) {
                  if (var3 != 2) {
                     if (var3 == 3) {
                        break label62;
                     }
                  } else {
                     var18.setAdditionalAnnotations(this.getNotConsideredDeprecation());
                  }
               } else {
                  if (ModalityUtilsKt.isFinalClass(var2)) {
                     break label62;
                  }

                  var18.setHiddenForResolutionEverywhereBesideSupercalls();
               }

               var11 = (SimpleFunctionDescriptor)var18.build();
               Intrinsics.checkNotNull(var11);
            }

            if (var11 != null) {
               var5.add(var11);
            }
         }

         return var5;
      }
   }

   public Set<Name> getFunctionsNames(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         return SetsKt.emptySet();
      } else {
         LazyJavaClassDescriptor var2 = this.getJavaAnalogue(var1);
         Set var3 = null;
         if (var2 != null) {
            LazyJavaClassMemberScope var4 = var2.getUnsubstitutedMemberScope();
            if (var4 != null) {
               var3 = var4.getFunctionNames();
            }
         }

         Set var5 = var3;
         if (var3 == null) {
            var5 = SetsKt.emptySet();
         }

         return var5;
      }
   }

   @Override
   public Collection<KotlinType> getSupertypes(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      FqNameUnsafe var2 = DescriptorUtilsKt.getFqNameUnsafe(var1);
      Collection var4;
      if (JvmBuiltInsSignatures.INSTANCE.isArrayOrPrimitiveArray(var2)) {
         SimpleType var3 = this.getCloneableType();
         Intrinsics.checkNotNullExpressionValue(var3, "cloneableType");
         var4 = CollectionsKt.listOf(new KotlinType[]{var3, this.mockSerializableType});
      } else if (JvmBuiltInsSignatures.INSTANCE.isSerializableInJava(var2)) {
         var4 = CollectionsKt.listOf(this.mockSerializableType);
      } else {
         var4 = CollectionsKt.emptyList();
      }

      return var4;
   }

   @Override
   public boolean isFunctionAvailable(ClassDescriptor var1, SimpleFunctionDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      Intrinsics.checkNotNullParameter(var2, "functionDescriptor");
      LazyJavaClassDescriptor var4 = this.getJavaAnalogue(var1);
      boolean var3 = true;
      if (var4 == null) {
         return true;
      } else if (!var2.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME())) {
         return true;
      } else if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
         return false;
      } else {
         String var5 = MethodSignatureMappingKt.computeJvmDescriptor$default(var2, false, false, 3, null);
         LazyJavaClassMemberScope var9 = var4.getUnsubstitutedMemberScope();
         Name var6 = var2.getName();
         Intrinsics.checkNotNullExpressionValue(var6, "functionDescriptor.name");
         Iterable var7 = var9.getContributedFunctions(var6, NoLookupLocation.FROM_BUILTINS);
         if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
            Iterator var8 = var7.iterator();

            while (var8.hasNext()) {
               if (Intrinsics.areEqual(
                  MethodSignatureMappingKt.computeJvmDescriptor$default((SimpleFunctionDescriptor)var8.next(), false, false, 3, null), var5
               )) {
                  return var3;
               }
            }
         }

         return false;
      }
   }

   private static enum JDKMemberStatus {
      DROP,
      HIDDEN,
      NOT_CONSIDERED,
      VISIBLE;
      private static final JvmBuiltInsCustomizer.JDKMemberStatus[] $VALUES = $values();
   }
}
