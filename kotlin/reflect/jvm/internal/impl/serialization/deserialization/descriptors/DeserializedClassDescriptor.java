package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlagsUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeserializedDescriptor {
   private final Annotations annotations;
   private final DeserializationContext c;
   private final ClassId classId;
   private final ProtoBuf.Class classProto;
   private final NullableLazyValue<ClassDescriptor> companionObjectDescriptor;
   private final NotNullLazyValue<Collection<ClassConstructorDescriptor>> constructors;
   private final DeclarationDescriptor containingDeclaration;
   private final DeserializedClassDescriptor.EnumEntryClassDescriptors enumEntries;
   private final ClassKind kind;
   private final ScopesHolderForClass<DeserializedClassDescriptor.DeserializedClassMemberScope> memberScopeHolder;
   private final BinaryVersion metadataVersion;
   private final Modality modality;
   private final NullableLazyValue<ClassConstructorDescriptor> primaryConstructor;
   private final NotNullLazyValue<Collection<ClassDescriptor>> sealedSubclasses;
   private final SourceElement sourceElement;
   private final MemberScopeImpl staticScope;
   private final ProtoContainer.Class thisAsProtoContainer;
   private final DeserializedClassDescriptor.DeserializedClassTypeConstructor typeConstructor;
   private final DescriptorVisibility visibility;

   public DeserializedClassDescriptor(DeserializationContext var1, ProtoBuf.Class var2, NameResolver var3, BinaryVersion var4, SourceElement var5) {
      Intrinsics.checkNotNullParameter(var1, "outerContext");
      Intrinsics.checkNotNullParameter(var2, "classProto");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Intrinsics.checkNotNullParameter(var4, "metadataVersion");
      Intrinsics.checkNotNullParameter(var5, "sourceElement");
      super(var1.getStorageManager(), NameResolverUtilKt.getClassId(var3, var2.getFqName()).getShortClassName());
      this.classProto = var2;
      this.metadataVersion = var4;
      this.sourceElement = var5;
      this.classId = NameResolverUtilKt.getClassId(var3, var2.getFqName());
      this.modality = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(var2.getFlags()));
      this.visibility = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(var2.getFlags()));
      ClassKind var7 = ProtoEnumFlags.INSTANCE.classKind(Flags.CLASS_KIND.get(var2.getFlags()));
      this.kind = var7;
      DeclarationDescriptor var6 = this;
      List var8 = var2.getTypeParameterList();
      Intrinsics.checkNotNullExpressionValue(var8, "classProto.typeParameterList");
      ProtoBuf.TypeTable var9 = var2.getTypeTable();
      Intrinsics.checkNotNullExpressionValue(var9, "classProto.typeTable");
      TypeTable var11 = new TypeTable(var9);
      VersionRequirementTable.Companion var10 = VersionRequirementTable.Companion;
      ProtoBuf.VersionRequirementTable var23 = var2.getVersionRequirementTable();
      Intrinsics.checkNotNullExpressionValue(var23, "classProto.versionRequirementTable");
      DeserializationContext var21 = var1.childContext(var6, var8, var3, var11, var10.create(var23), var4);
      this.c = var21;
      Object var16;
      if (var7 == ClassKind.ENUM_CLASS) {
         var16 = new StaticScopeForKotlinEnum(var21.getStorageManager(), this);
      } else {
         var16 = MemberScope.Empty.INSTANCE;
      }

      this.staticScope = (MemberScopeImpl)var16;
      this.typeConstructor = new DeserializedClassDescriptor.DeserializedClassTypeConstructor(this);
      this.memberScopeHolder = ScopesHolderForClass.Companion
         .create(
            this,
            var21.getStorageManager(),
            var21.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner(),
            (Function1<? super KotlinTypeRefiner, ? extends DeserializedClassDescriptor.DeserializedClassMemberScope>)(
               new Function1<KotlinTypeRefiner, DeserializedClassDescriptor.DeserializedClassMemberScope>(this) {
                  @Override
                  public final String getName() {
                     return "<init>";
                  }

                  @Override
                  public final KDeclarationContainer getOwner() {
                     return Reflection.getOrCreateKotlinClass(DeserializedClassDescriptor.DeserializedClassMemberScope.class);
                  }

                  @Override
                  public final String getSignature() {
                     return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
                  }

                  public final DeserializedClassDescriptor.DeserializedClassMemberScope invoke(KotlinTypeRefiner var1) {
                     Intrinsics.checkNotNullParameter(var1, "p0");
                     return (DeserializedClassDescriptor)this.receiver.new DeserializedClassMemberScope((DeserializedClassDescriptor)this.receiver, var1);
                  }
               }
            )
         );
      var16 = ClassKind.ENUM_CLASS;
      Object var20 = null;
      if (var7 == var16) {
         var16 = new DeserializedClassDescriptor.EnumEntryClassDescriptors(this);
      } else {
         var16 = null;
      }

      this.enumEntries = (DeserializedClassDescriptor.EnumEntryClassDescriptors)var16;
      DeclarationDescriptor var12 = var1.getContainingDeclaration();
      this.containingDeclaration = var12;
      this.primaryConstructor = var21.getStorageManager()
         .createNullableLazyValue((Function0<? extends ClassConstructorDescriptor>)(new Function0<ClassConstructorDescriptor>(this) {
            final DeserializedClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final ClassConstructorDescriptor invoke() {
               return this.this$0.computePrimaryConstructor();
            }
         }));
      this.constructors = var21.getStorageManager()
         .createLazyValue((Function0<? extends Collection<ClassConstructorDescriptor>>)(new Function0<Collection<? extends ClassConstructorDescriptor>>(this) {
            final DeserializedClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<ClassConstructorDescriptor> invoke() {
               return this.this$0.computeConstructors();
            }
         }));
      this.companionObjectDescriptor = var21.getStorageManager()
         .createNullableLazyValue((Function0<? extends ClassDescriptor>)(new Function0<ClassDescriptor>(this) {
            final DeserializedClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final ClassDescriptor invoke() {
               return this.this$0.computeCompanionObjectDescriptor();
            }
         }));
      this.sealedSubclasses = var21.getStorageManager()
         .createLazyValue((Function0<? extends Collection<ClassDescriptor>>)(new Function0<Collection<? extends ClassDescriptor>>(this) {
            final DeserializedClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final Collection<ClassDescriptor> invoke() {
               return this.this$0.computeSubclassesForSealedClass();
            }
         }));
      NameResolver var22 = var21.getNameResolver();
      var16 = var21.getTypeTable();
      DeserializedClassDescriptor var13;
      if (var12 instanceof DeserializedClassDescriptor) {
         var13 = (DeserializedClassDescriptor)var12;
      } else {
         var13 = null;
      }

      ProtoContainer.Class var14;
      if (var13 == null) {
         var14 = (ProtoContainer.Class)var20;
      } else {
         var14 = var13.thisAsProtoContainer;
      }

      this.thisAsProtoContainer = new ProtoContainer.Class(var2, var22, (TypeTable)var16, var5, var14);
      Annotations var15;
      if (!Flags.HAS_ANNOTATIONS.get(var2.getFlags())) {
         var15 = Annotations.Companion.getEMPTY();
      } else {
         var15 = new NonEmptyDeserializedAnnotations(
            var21.getStorageManager(),
            (Function0<? extends List<? extends AnnotationDescriptor>>)(
               new Function0<List<? extends AnnotationDescriptor>>(this) {
                  final DeserializedClassDescriptor this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final List<AnnotationDescriptor> invoke() {
                     return CollectionsKt.toList(
                        this.this$0
                           .getC()
                           .getComponents()
                           .getAnnotationAndConstantLoader()
                           .loadClassAnnotations(this.this$0.getThisAsProtoContainer$deserialization())
                     );
                  }
               }
            )
         );
      }

      this.annotations = var15;
   }

   private final ClassDescriptor computeCompanionObjectDescriptor() {
      boolean var1 = this.classProto.hasCompanionObjectName();
      ClassDescriptor var2 = null;
      if (!var1) {
         return null;
      } else {
         Name var3 = NameResolverUtilKt.getName(this.c.getNameResolver(), this.classProto.getCompanionObjectName());
         ClassifierDescriptor var4 = this.getMemberScope().getContributedClassifier(var3, NoLookupLocation.FROM_DESERIALIZATION);
         if (var4 instanceof ClassDescriptor) {
            var2 = (ClassDescriptor)var4;
         }

         return var2;
      }
   }

   private final Collection<ClassConstructorDescriptor> computeConstructors() {
      return CollectionsKt.plus(
         CollectionsKt.plus(this.computeSecondaryConstructors(), CollectionsKt.listOfNotNull(this.getUnsubstitutedPrimaryConstructor())),
         this.c.getComponents().getAdditionalClassPartsProvider().getConstructors(this)
      );
   }

   private final ClassConstructorDescriptor computePrimaryConstructor() {
      if (this.kind.isSingleton()) {
         ClassConstructorDescriptorImpl var9 = DescriptorFactory.createPrimaryConstructorForObject(this, SourceElement.NO_SOURCE);
         var9.setReturnType(this.getDefaultType());
         return var9;
      } else {
         List var2 = this.classProto.getConstructorList();
         Intrinsics.checkNotNullExpressionValue(var2, "classProto.constructorList");
         Iterator var5 = var2.iterator();

         Object var3;
         ProtoBuf.Constructor var4;
         do {
            boolean var1 = var5.hasNext();
            var3 = null;
            if (!var1) {
               var2 = null;
               break;
            }

            var2 = (List)var5.next();
            var4 = (ProtoBuf.Constructor)var2;
         } while (!(Flags.IS_SECONDARY.get(var4.getFlags()) ^ true));

         ProtoBuf.Constructor var7 = (ProtoBuf.Constructor)var2;
         ClassConstructorDescriptor var8;
         if (var7 == null) {
            var8 = (ClassConstructorDescriptor)var3;
         } else {
            var8 = this.getC().getMemberDeserializer().loadConstructor(var7, true);
         }

         return var8;
      }
   }

   private final List<ClassConstructorDescriptor> computeSecondaryConstructors() {
      List var1 = this.classProto.getConstructorList();
      Intrinsics.checkNotNullExpressionValue(var1, "classProto.constructorList");
      Iterable var2 = var1;
      Collection var5 = new ArrayList();

      for (var2 : var2) {
         ProtoBuf.Constructor var4 = (ProtoBuf.Constructor)var2;
         Boolean var11 = Flags.IS_SECONDARY.get(var4.getFlags());
         Intrinsics.checkNotNullExpressionValue(var11, "IS_SECONDARY.get(it.flags)");
         if (var11) {
            var5.add(var2);
         }
      }

      var2 = (List)var5;
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

      for (ProtoBuf.Constructor var12 : var2) {
         MemberDeserializer var10 = this.getC().getMemberDeserializer();
         Intrinsics.checkNotNullExpressionValue(var12, "it");
         var6.add(var10.loadConstructor(var12, false));
      }

      return (List<ClassConstructorDescriptor>)var6;
   }

   private final Collection<ClassDescriptor> computeSubclassesForSealedClass() {
      if (this.modality != Modality.SEALED) {
         return CollectionsKt.emptyList();
      } else {
         List var1 = this.classProto.getSealedSubclassFqNameList();
         Intrinsics.checkNotNullExpressionValue(var1, "fqNames");
         if (var1.isEmpty() ^ true) {
            Iterable var2 = var1;
            Collection var6 = new ArrayList();

            for (Integer var5 : var2) {
               DeserializationComponents var3 = this.getC().getComponents();
               NameResolver var4 = this.getC().getNameResolver();
               Intrinsics.checkNotNullExpressionValue(var5, "index");
               ClassDescriptor var8 = var3.deserializeClass(NameResolverUtilKt.getClassId(var4, var5));
               if (var8 != null) {
                  var6.add(var8);
               }
            }

            return var6;
         } else {
            return CliSealedClassInheritorsProvider.INSTANCE.computeSealedSubclasses(this, false);
         }
      }
   }

   private final DeserializedClassDescriptor.DeserializedClassMemberScope getMemberScope() {
      return this.memberScopeHolder.getScope(this.c.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner());
   }

   @Override
   public Annotations getAnnotations() {
      return this.annotations;
   }

   public final DeserializationContext getC() {
      return this.c;
   }

   public final ProtoBuf.Class getClassProto() {
      return this.classProto;
   }

   @Override
   public ClassDescriptor getCompanionObjectDescriptor() {
      return this.companionObjectDescriptor.invoke();
   }

   @Override
   public Collection<ClassConstructorDescriptor> getConstructors() {
      return this.constructors.invoke();
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      return this.containingDeclaration;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      return this.c.getTypeDeserializer().getOwnTypeParameters();
   }

   @Override
   public ClassKind getKind() {
      return this.kind;
   }

   public final BinaryVersion getMetadataVersion() {
      return this.metadataVersion;
   }

   @Override
   public Modality getModality() {
      return this.modality;
   }

   @Override
   public Collection<ClassDescriptor> getSealedSubclasses() {
      return this.sealedSubclasses.invoke();
   }

   @Override
   public SourceElement getSource() {
      return this.sourceElement;
   }

   public MemberScopeImpl getStaticScope() {
      return this.staticScope;
   }

   public final ProtoContainer.Class getThisAsProtoContainer$deserialization() {
      return this.thisAsProtoContainer;
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      return this.typeConstructor;
   }

   @Override
   protected MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this.memberScopeHolder.getScope(var1);
   }

   @Override
   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return this.primaryConstructor.invoke();
   }

   @Override
   public DescriptorVisibility getVisibility() {
      return this.visibility;
   }

   public final boolean hasNestedClass$deserialization(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return this.getMemberScope().getClassNames$deserialization().contains(var1);
   }

   @Override
   public boolean isActual() {
      return false;
   }

   @Override
   public boolean isCompanionObject() {
      boolean var1;
      if (Flags.CLASS_KIND.get(this.classProto.getFlags()) == ProtoBuf.Class.Kind.COMPANION_OBJECT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isData() {
      Boolean var1 = Flags.IS_DATA.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_DATA.get(classProto.flags)");
      return var1;
   }

   @Override
   public boolean isExpect() {
      Boolean var1 = Flags.IS_EXPECT_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_EXPECT_CLASS.get(classProto.flags)");
      return var1;
   }

   @Override
   public boolean isExternal() {
      Boolean var1 = Flags.IS_EXTERNAL_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_EXTERNAL_CLASS.get(classProto.flags)");
      return var1;
   }

   @Override
   public boolean isFun() {
      Boolean var1 = Flags.IS_FUN_INTERFACE.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_FUN_INTERFACE.get(classProto.flags)");
      return var1;
   }

   @Override
   public boolean isInline() {
      Boolean var3 = Flags.IS_INLINE_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var3, "IS_INLINE_CLASS.get(classProto.flags)");
      boolean var2 = var3;
      boolean var1 = true;
      if (!var2 || !this.metadataVersion.isAtMost(1, 4, 1)) {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isInner() {
      Boolean var1 = Flags.IS_INNER.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var1, "IS_INNER.get(classProto.flags)");
      return var1;
   }

   @Override
   public boolean isValue() {
      Boolean var3 = Flags.IS_INLINE_CLASS.get(this.classProto.getFlags());
      Intrinsics.checkNotNullExpressionValue(var3, "IS_INLINE_CLASS.get(classProto.flags)");
      boolean var2 = var3;
      boolean var1 = true;
      if (!var2 || !this.metadataVersion.isAtLeast(1, 4, 2)) {
         var1 = false;
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("deserialized ");
      String var1;
      if (this.isExpect()) {
         var1 = "expect ";
      } else {
         var1 = "";
      }

      var2.append(var1);
      var2.append("class ");
      var2.append(this.getName());
      return var2.toString();
   }

   private final class DeserializedClassMemberScope extends DeserializedMemberScope {
      private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
      private final KotlinTypeRefiner kotlinTypeRefiner;
      private final NotNullLazyValue<Collection<KotlinType>> refinedSupertypes;
      final DeserializedClassDescriptor this$0;

      public DeserializedClassMemberScope(KotlinTypeRefiner var1, KotlinTypeRefiner var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
         this.this$0 = var1;
         DeserializationContext var4 = var1.getC();
         List var5 = var1.getClassProto().getFunctionList();
         Intrinsics.checkNotNullExpressionValue(var5, "classProto.functionList");
         List var6 = var1.getClassProto().getPropertyList();
         Intrinsics.checkNotNullExpressionValue(var6, "classProto.propertyList");
         List var3 = var1.getClassProto().getTypeAliasList();
         Intrinsics.checkNotNullExpressionValue(var3, "classProto.typeAliasList");
         List var7 = var1.getClassProto().getNestedClassNameList();
         Intrinsics.checkNotNullExpressionValue(var7, "classProto.nestedClassNameList");
         Iterable var10 = var7;
         NameResolver var9 = var1.getC().getNameResolver();
         Collection var8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10));
         Iterator var11 = var10.iterator();

         while (var11.hasNext()) {
            var8.add(NameResolverUtilKt.getName(var9, ((Number)var11.next()).intValue()));
         }

         super(var4, var5, var6, var3, (Function0<? extends Collection<Name>>)(new Function0<List<? extends Name>>((List<Name>)var8) {
            final List<Name> $it;

            {
               this.$it = var1;
            }

            public final List<Name> invoke() {
               return this.$it;
            }
         }));
         this.kotlinTypeRefiner = var2;
         this.allDescriptors = this.getC()
            .getStorageManager()
            .createLazyValue(
               (Function0<? extends Collection<DeclarationDescriptor>>)(
                  new Function0<Collection<? extends DeclarationDescriptor>>(this) {
                     final DeserializedClassDescriptor.DeserializedClassMemberScope this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final Collection<DeclarationDescriptor> invoke() {
                        return this.this$0
                           .computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                     }
                  }
               )
            );
         this.refinedSupertypes = this.getC()
            .getStorageManager()
            .createLazyValue((Function0<? extends Collection<KotlinType>>)(new Function0<Collection<? extends KotlinType>>(this) {
               final DeserializedClassDescriptor.DeserializedClassMemberScope this$0;

               {
                  this.this$0 = var1;
               }

               public final Collection<KotlinType> invoke() {
                  return this.this$0.kotlinTypeRefiner.refineSupertypes(this.this$0.getClassDescriptor());
               }
            }));
      }

      private final <D extends CallableMemberDescriptor> void generateFakeOverrides(Name var1, Collection<? extends D> var2, List<D> var3) {
         ArrayList var4 = new ArrayList(var3);
         this.getC()
            .getComponents()
            .getKotlinTypeChecker()
            .getOverridingUtil()
            .generateOverridesInFunctionGroup(var1, var2, var4, this.getClassDescriptor(), new NonReportingOverrideStrategy(var3) {
               final List<D> $result;

               {
                  this.$result = var1;
               }

               @Override
               public void addFakeOverride(CallableMemberDescriptor var1) {
                  Intrinsics.checkNotNullParameter(var1, "fakeOverride");
                  OverridingUtil.resolveUnknownVisibilityForMember(var1, null);
                  this.$result.add((D)var1);
               }

               @Override
               protected void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
                  Intrinsics.checkNotNullParameter(var1, "fromSuper");
                  Intrinsics.checkNotNullParameter(var2, "fromCurrent");
               }
            });
      }

      private final DeserializedClassDescriptor getClassDescriptor() {
         return this.this$0;
      }

      @Override
      protected void addEnumEntryDescriptors(Collection<DeclarationDescriptor> var1, Function1<? super Name, Boolean> var2) {
         Intrinsics.checkNotNullParameter(var1, "result");
         Intrinsics.checkNotNullParameter(var2, "nameFilter");
         DeserializedClassDescriptor.EnumEntryClassDescriptors var3 = this.getClassDescriptor().enumEntries;
         Collection var4;
         if (var3 == null) {
            var4 = null;
         } else {
            var4 = var3.all();
         }

         if (var4 == null) {
            var4 = CollectionsKt.emptyList();
         }

         var1.addAll(var4);
      }

      @Override
      protected void computeNonDeclaredFunctions(Name var1, List<SimpleFunctionDescriptor> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "functions");
         ArrayList var4 = new ArrayList();
         Iterator var3 = this.refinedSupertypes.invoke().iterator();

         while (var3.hasNext()) {
            var4.addAll(((KotlinType)var3.next()).getMemberScope().getContributedFunctions(var1, NoLookupLocation.FOR_ALREADY_TRACKED));
         }

         var2.addAll(this.getC().getComponents().getAdditionalClassPartsProvider().getFunctions(var1, this.this$0));
         this.generateFakeOverrides(var1, var4, var2);
      }

      @Override
      protected void computeNonDeclaredProperties(Name var1, List<PropertyDescriptor> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "descriptors");
         ArrayList var3 = new ArrayList();
         Iterator var4 = this.refinedSupertypes.invoke().iterator();

         while (var4.hasNext()) {
            var3.addAll(((KotlinType)var4.next()).getMemberScope().getContributedVariables(var1, NoLookupLocation.FOR_ALREADY_TRACKED));
         }

         this.generateFakeOverrides(var1, var3, var2);
      }

      @Override
      protected ClassId createClassId(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         ClassId var2 = this.this$0.classId.createNestedClassId(var1);
         Intrinsics.checkNotNullExpressionValue(var2, "classId.createNestedClassId(name)");
         return var2;
      }

      @Override
      public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         this.recordLookup(var1, var2);
         DeserializedClassDescriptor.EnumEntryClassDescriptors var3 = this.getClassDescriptor().enumEntries;
         if (var3 != null) {
            ClassDescriptor var4 = var3.findEnumEntry(var1);
            if (var4 != null) {
               return var4;
            }
         }

         return super.getContributedClassifier(var1, var2);
      }

      @Override
      public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
         Intrinsics.checkNotNullParameter(var1, "kindFilter");
         Intrinsics.checkNotNullParameter(var2, "nameFilter");
         return this.allDescriptors.invoke();
      }

      @Override
      public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         this.recordLookup(var1, var2);
         return super.getContributedFunctions(var1, var2);
      }

      @Override
      public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         this.recordLookup(var1, var2);
         return super.getContributedVariables(var1, var2);
      }

      @Override
      protected Set<Name> getNonDeclaredClassifierNames() {
         Collection var1 = this.getClassDescriptor().typeConstructor.getSupertypes();
         Collection var2 = new LinkedHashSet();
         Iterator var3 = var1.iterator();

         while (true) {
            var1 = var2;
            if (!var3.hasNext()) {
               break;
            }

            Iterable var5 = ((KotlinType)var3.next()).getMemberScope().getClassifierNames();
            if (var5 == null) {
               var1 = null;
               break;
            }

            CollectionsKt.addAll(var2, var5);
         }

         return (Set<Name>)var1;
      }

      @Override
      protected Set<Name> getNonDeclaredFunctionNames() {
         Iterable var2 = this.getClassDescriptor().typeConstructor.getSupertypes();
         Collection var1 = new LinkedHashSet();
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            CollectionsKt.addAll(var1, ((KotlinType)var3.next()).getMemberScope().getFunctionNames());
         }

         DeserializedClassDescriptor var4 = this.this$0;
         ((LinkedHashSet)var1).addAll(this.getC().getComponents().getAdditionalClassPartsProvider().getFunctionsNames(var4));
         return (Set<Name>)var1;
      }

      @Override
      protected Set<Name> getNonDeclaredVariableNames() {
         Iterable var2 = this.getClassDescriptor().typeConstructor.getSupertypes();
         Collection var1 = new LinkedHashSet();
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            CollectionsKt.addAll(var1, ((KotlinType)var3.next()).getMemberScope().getVariableNames());
         }

         return (Set<Name>)var1;
      }

      @Override
      protected boolean isDeclaredFunctionAvailable(SimpleFunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "function");
         return this.getC().getComponents().getPlatformDependentDeclarationFilter().isFunctionAvailable(this.this$0, var1);
      }

      @Override
      public void recordLookup(Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         UtilsKt.record(this.getC().getComponents().getLookupTracker(), var2, this.getClassDescriptor(), var1);
      }
   }

   private final class DeserializedClassTypeConstructor extends AbstractClassTypeConstructor {
      private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
      final DeserializedClassDescriptor this$0;

      public DeserializedClassTypeConstructor(DeserializedClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super(var1.getC().getStorageManager());
         this.parameters = var1.getC()
            .getStorageManager()
            .createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)(new Function0<List<? extends TypeParameterDescriptor>>(var1) {
               final DeserializedClassDescriptor this$0;

               {
                  this.this$0 = var1;
               }

               public final List<TypeParameterDescriptor> invoke() {
                  return TypeParameterUtilsKt.computeConstructorTypeParameters(this.this$0);
               }
            }));
      }

      @Override
      protected Collection<KotlinType> computeSupertypes() {
         Iterable var4 = ProtoTypeTableUtilKt.supertypes(this.this$0.getClassProto(), this.this$0.getC().getTypeTable());
         DeserializedClassDescriptor var2 = this.this$0;
         Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));

         for (ProtoBuf.Type var5 : var4) {
            var3.add(var2.getC().getTypeDeserializer().type(var5));
         }

         var4 = CollectionsKt.plus(var3, this.this$0.getC().getComponents().getAdditionalClassPartsProvider().getSupertypes(this.this$0));
         var3 = new ArrayList();
         Iterator var20 = var4.iterator();

         while (true) {
            boolean var1 = var20.hasNext();
            NotFoundClasses.MockClassDescriptor var10 = null;
            if (!var1) {
               List var11 = (List)var3;
               if (var11.isEmpty() ^ true) {
                  ErrorReporter var22 = this.this$0.getC().getComponents().getErrorReporter();
                  ClassDescriptor var21 = this.this$0;
                  Iterable var12 = var11;
                  Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10));

                  for (NotFoundClasses.MockClassDescriptor var9 : var12) {
                     label35: {
                        ClassId var13 = DescriptorUtilsKt.getClassId(var9);
                        if (var13 != null) {
                           FqName var14 = var13.asSingleFqName();
                           if (var14 != null) {
                              var15 = var14.asString();
                              break label35;
                           }
                        }

                        var15 = null;
                     }

                     String var17 = var15;
                     if (var15 == null) {
                        var17 = var9.getName().asString();
                     }

                     var7.add(var17);
                  }

                  var22.reportIncompleteHierarchy(var21, (List<String>)var7);
               }

               return CollectionsKt.toList(var4);
            }

            ClassifierDescriptor var6 = ((KotlinType)var20.next()).getConstructor().getDeclarationDescriptor();
            if (var6 instanceof NotFoundClasses.MockClassDescriptor) {
               var10 = (NotFoundClasses.MockClassDescriptor)var6;
            }

            if (var10 != null) {
               var3.add(var10);
            }
         }
      }

      public DeserializedClassDescriptor getDeclarationDescriptor() {
         return this.this$0;
      }

      @Override
      public List<TypeParameterDescriptor> getParameters() {
         return this.parameters.invoke();
      }

      @Override
      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         return SupertypeLoopChecker.EMPTY.INSTANCE;
      }

      @Override
      public boolean isDenotable() {
         return true;
      }

      @Override
      public String toString() {
         String var1 = this.this$0.getName().toString();
         Intrinsics.checkNotNullExpressionValue(var1, "name.toString()");
         return var1;
      }
   }

   private final class EnumEntryClassDescriptors {
      private final MemoizedFunctionToNullable<Name, ClassDescriptor> enumEntryByName;
      private final Map<Name, ProtoBuf.EnumEntry> enumEntryProtos;
      private final NotNullLazyValue<Set<Name>> enumMemberNames;
      final DeserializedClassDescriptor this$0;

      public EnumEntryClassDescriptors(DeserializedClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super();
         List var2 = var1.getClassProto().getEnumEntryList();
         Intrinsics.checkNotNullExpressionValue(var2, "classProto.enumEntryList");
         Iterable var3 = var2;
         Map var6 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var3, 10)), 16));

         for (Object var5 : var3) {
            ProtoBuf.EnumEntry var4 = (ProtoBuf.EnumEntry)var5;
            var6.put(NameResolverUtilKt.getName(var1.getC().getNameResolver(), var4.getName()), var5);
         }

         this.enumEntryProtos = var6;
         this.enumEntryByName = this.this$0
            .getC()
            .getStorageManager()
            .createMemoizedFunctionWithNullableValues(
               (Function1<? super Name, ? extends ClassDescriptor>)(
                  new Function1<Name, ClassDescriptor>(this, this.this$0) {
                     final DeserializedClassDescriptor.EnumEntryClassDescriptors this$0;
                     final DeserializedClassDescriptor this$1;

                     {
                        this.this$0 = var1;
                        this.this$1 = var2;
                     }

                     public final ClassDescriptor invoke(Name var1) {
                        Intrinsics.checkNotNullParameter(var1, "name");
                        ProtoBuf.EnumEntry var2 = this.this$0.enumEntryProtos.get(var1);
                        EnumEntrySyntheticClassDescriptor var5;
                        if (var2 == null) {
                           var5 = null;
                        } else {
                           DeserializedClassDescriptor var3 = this.this$1;
                           DeserializedClassDescriptor.EnumEntryClassDescriptors var4 = this.this$0;
                           var5 = EnumEntrySyntheticClassDescriptor.create(
                              var3.getC().getStorageManager(),
                              var3,
                              var1,
                              var4.enumMemberNames,
                              new DeserializedAnnotations(
                                 var3.getC().getStorageManager(),
                                 (Function0<? extends List<? extends AnnotationDescriptor>>)(
                                    new Function0<List<? extends AnnotationDescriptor>>(var3, var2) {
                                       final ProtoBuf.EnumEntry $proto;
                                       final DeserializedClassDescriptor this$0;

                                       {
                                          this.this$0 = var1;
                                          this.$proto = var2;
                                       }

                                       public final List<AnnotationDescriptor> invoke() {
                                          return CollectionsKt.toList(
                                             this.this$0
                                                .getC()
                                                .getComponents()
                                                .getAnnotationAndConstantLoader()
                                                .loadEnumEntryAnnotations(this.this$0.getThisAsProtoContainer$deserialization(), this.$proto)
                                          );
                                       }
                                    }
                                 )
                              ),
                              SourceElement.NO_SOURCE
                           );
                        }

                        return var5;
                     }
                  }
               )
            );
         this.enumMemberNames = this.this$0
            .getC()
            .getStorageManager()
            .createLazyValue((Function0<? extends Set<Name>>)(new Function0<Set<? extends Name>>(this) {
               final DeserializedClassDescriptor.EnumEntryClassDescriptors this$0;

               {
                  this.this$0 = var1;
               }

               public final Set<Name> invoke() {
                  return this.this$0.computeEnumMemberNames();
               }
            }));
      }

      private final Set<Name> computeEnumMemberNames() {
         HashSet var1 = new HashSet();
         Iterator var2 = this.this$0.getTypeConstructor().getSupertypes().iterator();

         while (var2.hasNext()) {
            for (DeclarationDescriptor var4 : ResolutionScope.DefaultImpls.getContributedDescriptors$default(
               ((KotlinType)var2.next()).getMemberScope(), null, null, 3, null
            )) {
               if (var4 instanceof SimpleFunctionDescriptor || var4 instanceof PropertyDescriptor) {
                  var1.add(var4.getName());
               }
            }
         }

         List var7 = this.this$0.getClassProto().getFunctionList();
         Intrinsics.checkNotNullExpressionValue(var7, "classProto.functionList");
         Iterable var10 = var7;
         DeserializedClassDescriptor var8 = this.this$0;

         for (Object var5 : var10) {
            Collection var14 = var1;
            var5 = (ProtoBuf.Function)var5;
            var14.add(NameResolverUtilKt.getName(var8.getC().getNameResolver(), ((ProtoBuf.Function)var5).getName()));
         }

         Collection var9 = var1;
         Set var6 = (Set)var9;
         List var12 = this.this$0.getClassProto().getPropertyList();
         Intrinsics.checkNotNullExpressionValue(var12, "classProto.propertyList");
         Iterable var15 = var12;
         DeserializedClassDescriptor var13 = this.this$0;

         for (ProtoBuf.Property var16 : var15) {
            var9.add(NameResolverUtilKt.getName(var13.getC().getNameResolver(), var16.getName()));
         }

         return SetsKt.plus(var6, var9);
      }

      public final Collection<ClassDescriptor> all() {
         Iterable var2 = this.enumEntryProtos.keySet();
         Collection var1 = new ArrayList();
         Iterator var3 = var2.iterator();

         while (var3.hasNext()) {
            ClassDescriptor var4 = this.findEnumEntry((Name)var3.next());
            if (var4 != null) {
               var1.add(var4);
            }
         }

         return var1;
      }

      public final ClassDescriptor findEnumEntry(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return this.enumEntryByName.invoke(var1);
      }
   }
}
