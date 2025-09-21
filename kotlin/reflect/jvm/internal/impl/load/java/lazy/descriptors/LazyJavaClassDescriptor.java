package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.MappingUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.FakePureImplementationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class LazyJavaClassDescriptor extends ClassDescriptorBase implements JavaClassDescriptor {
   public static final LazyJavaClassDescriptor.Companion Companion = new LazyJavaClassDescriptor.Companion(null);
   private static final Set<String> PUBLIC_METHOD_NAMES_IN_OBJECT = SetsKt.setOf(
      new String[]{"equals", "hashCode", "getClass", "wait", "notify", "notifyAll", "toString"}
   );
   private final ClassDescriptor additionalSupertypeClassDescriptor;
   private final Annotations annotations;
   private final LazyJavaResolverContext c;
   private final NotNullLazyValue<List<TypeParameterDescriptor>> declaredParameters;
   private final InnerClassesScopeWrapper innerClassesScope;
   private final boolean isInner;
   private final JavaClass jClass;
   private final ClassKind kind;
   private final Modality modality;
   private final LazyJavaResolverContext outerContext;
   private final ScopesHolderForClass<LazyJavaClassMemberScope> scopeHolder;
   private final LazyJavaStaticClassScope staticScope;
   private final LazyJavaClassDescriptor.LazyJavaClassTypeConstructor typeConstructor;
   private final LazyJavaClassMemberScope unsubstitutedMemberScope;
   private final Visibility visibility;

   public LazyJavaClassDescriptor(LazyJavaResolverContext var1, DeclarationDescriptor var2, JavaClass var3, ClassDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "outerContext");
      Intrinsics.checkNotNullParameter(var2, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "jClass");
      super(var1.getStorageManager(), var2, var3.getName(), var1.getComponents().getSourceElementFactory().source(var3), false);
      this.outerContext = var1;
      this.jClass = var3;
      this.additionalSupertypeClassDescriptor = var4;
      LazyJavaResolverContext var12 = ContextKt.childForClassOrPackage$default(var1, this, var3, 0, 4, null);
      this.c = var12;
      JavaResolverCache var7 = var12.getComponents().getJavaResolverCache();
      ClassDescriptor var6 = this;
      var7.recordClass(var3, var6);
      var3.getLightClassOriginKind();
      ClassKind var8;
      if (var3.isAnnotationType()) {
         var8 = ClassKind.ANNOTATION_CLASS;
      } else if (var3.isInterface()) {
         var8 = ClassKind.INTERFACE;
      } else if (var3.isEnum()) {
         var8 = ClassKind.ENUM_CLASS;
      } else {
         var8 = ClassKind.CLASS;
      }

      this.kind = var8;
      Modality var9;
      if (!var3.isAnnotationType() && !var3.isEnum()) {
         Modality.Companion var10 = Modality.Companion;
         boolean var5;
         if (!var3.isSealed() && !var3.isAbstract() && !var3.isInterface()) {
            var5 = false;
         } else {
            var5 = true;
         }

         var9 = var10.convertFromFlags(false, var5, var3.isFinal() ^ true);
      } else {
         var9 = Modality.FINAL;
      }

      this.modality = var9;
      this.visibility = var3.getVisibility();
      boolean var13;
      if (var3.getOuterClass() != null && !var3.isStatic()) {
         var13 = true;
      } else {
         var13 = false;
      }

      this.isInner = var13;
      this.typeConstructor = new LazyJavaClassDescriptor.LazyJavaClassTypeConstructor(this);
      if (var4 != null) {
         var13 = true;
      } else {
         var13 = false;
      }

      LazyJavaClassMemberScope var11 = new LazyJavaClassMemberScope(var12, var6, var3, var13, null, 16, null);
      this.unsubstitutedMemberScope = var11;
      this.scopeHolder = ScopesHolderForClass.Companion
         .create(
            var6,
            var12.getStorageManager(),
            var12.getComponents().getKotlinTypeChecker().getKotlinTypeRefiner(),
            (Function1<? super KotlinTypeRefiner, ? extends LazyJavaClassMemberScope>)(new Function1<KotlinTypeRefiner, LazyJavaClassMemberScope>(this) {
               final LazyJavaClassDescriptor this$0;

               {
                  this.this$0 = var1;
               }

               public final LazyJavaClassMemberScope invoke(KotlinTypeRefiner var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  LazyJavaResolverContext var3 = this.this$0.c;
                  LazyJavaClassDescriptor var4 = this.this$0;
                  ClassDescriptor var5 = var4;
                  JavaClass var6 = var4.getJClass();
                  boolean var2;
                  if (this.this$0.additionalSupertypeClassDescriptor != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return new LazyJavaClassMemberScope(var3, var5, var6, var2, this.this$0.unsubstitutedMemberScope);
               }
            })
         );
      this.innerClassesScope = new InnerClassesScopeWrapper(var11);
      this.staticScope = new LazyJavaStaticClassScope(var12, var3, this);
      this.annotations = LazyJavaAnnotationsKt.resolveAnnotations(var12, var3);
      this.declaredParameters = var12.getStorageManager()
         .createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)(new Function0<List<? extends TypeParameterDescriptor>>(this) {
            final LazyJavaClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final List<TypeParameterDescriptor> invoke() {
               Iterable var2 = this.this$0.getJClass().getTypeParameters();
               LazyJavaClassDescriptor var1 = this.this$0;
               Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

               for (JavaTypeParameter var6 : var2) {
                  TypeParameterDescriptor var5 = var1.c.getTypeParameterResolver().resolveTypeParameter(var6);
                  if (var5 == null) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Parameter ");
                     var7.append(var6);
                     var7.append(" surely belongs to class ");
                     var7.append(var1.getJClass());
                     var7.append(", so it must be resolved");
                     throw new AssertionError(var7.toString());
                  }

                  var3.add(var5);
               }

               return (List<TypeParameterDescriptor>)var3;
            }
         }));
   }

   public final LazyJavaClassDescriptor copy$descriptors_jvm(JavaResolverCache var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "javaResolverCache");
      LazyJavaResolverContext var3 = this.c;
      var3 = ContextKt.replaceComponents(var3, var3.getComponents().replace(var1));
      DeclarationDescriptor var4 = this.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var4, "containingDeclaration");
      return new LazyJavaClassDescriptor(var3, var4, this.jClass, var2);
   }

   @Override
   public Annotations getAnnotations() {
      return this.annotations;
   }

   @Override
   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   public List<ClassConstructorDescriptor> getConstructors() {
      return this.unsubstitutedMemberScope.getConstructors$descriptors_jvm().invoke();
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      return this.declaredParameters.invoke();
   }

   public final JavaClass getJClass() {
      return this.jClass;
   }

   @Override
   public ClassKind getKind() {
      return this.kind;
   }

   @Override
   public Modality getModality() {
      return this.modality;
   }

   @Override
   public Collection<ClassDescriptor> getSealedSubclasses() {
      Collection var8;
      if (this.modality == Modality.SEALED) {
         JavaTypeAttributes var2 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null);
         Iterable var1 = this.jClass.getPermittedTypes();
         Collection var3 = new ArrayList();

         for (JavaClassifierType var5 : var1) {
            ClassifierDescriptor var6 = this.c.getTypeResolver().transformJavaType(var5, var2).getConstructor().getDeclarationDescriptor();
            ClassDescriptor var7;
            if (var6 instanceof ClassDescriptor) {
               var7 = (ClassDescriptor)var6;
            } else {
               var7 = null;
            }

            if (var7 != null) {
               var3.add(var7);
            }
         }

         var8 = (List)var3;
      } else {
         var8 = CollectionsKt.emptyList();
      }

      return var8;
   }

   @Override
   public MemberScope getStaticScope() {
      return this.staticScope;
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      return this.typeConstructor;
   }

   @Override
   public MemberScope getUnsubstitutedInnerClassesScope() {
      return this.innerClassesScope;
   }

   public LazyJavaClassMemberScope getUnsubstitutedMemberScope() {
      return (LazyJavaClassMemberScope)super.getUnsubstitutedMemberScope();
   }

   protected LazyJavaClassMemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this.scopeHolder.getScope(var1);
   }

   @Override
   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return null;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1;
      if (Intrinsics.areEqual(this.visibility, DescriptorVisibilities.PRIVATE) && this.jClass.getOuterClass() == null) {
         var1 = JavaDescriptorVisibilities.PACKAGE_VISIBILITY;
         Intrinsics.checkNotNullExpressionValue(var1, "{\n            JavaDescriptorVisibilities.PACKAGE_VISIBILITY\n        }");
      } else {
         var1 = UtilsKt.toDescriptorVisibility(this.visibility);
      }

      return var1;
   }

   @Override
   public boolean isActual() {
      return false;
   }

   @Override
   public boolean isCompanionObject() {
      return false;
   }

   @Override
   public boolean isData() {
      return false;
   }

   @Override
   public boolean isExpect() {
      return false;
   }

   @Override
   public boolean isFun() {
      return false;
   }

   @Override
   public boolean isInline() {
      return false;
   }

   @Override
   public boolean isInner() {
      return this.isInner;
   }

   @Override
   public boolean isValue() {
      return false;
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("Lazy Java class ", DescriptorUtilsKt.getFqNameUnsafe(this));
   }

   public static final class Companion {
      private Companion() {
      }
   }

   private final class LazyJavaClassTypeConstructor extends AbstractClassTypeConstructor {
      private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
      final LazyJavaClassDescriptor this$0;

      public LazyJavaClassTypeConstructor(LazyJavaClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super(var1.c.getStorageManager());
         this.parameters = var1.c
            .getStorageManager()
            .createLazyValue((Function0<? extends List<TypeParameterDescriptor>>)(new Function0<List<? extends TypeParameterDescriptor>>(var1) {
               final LazyJavaClassDescriptor this$0;

               {
                  this.this$0 = var1;
               }

               public final List<TypeParameterDescriptor> invoke() {
                  return TypeParameterUtilsKt.computeConstructorTypeParameters(this.this$0);
               }
            }));
      }

      private final KotlinType getPurelyImplementedSupertype() {
         FqName var3;
         label65: {
            var3 = this.getPurelyImplementsFqNameFromAnnotation();
            if (var3 != null) {
               boolean var1;
               if (!var3.isRoot() && var3.startsWith(StandardNames.BUILT_INS_PACKAGE_NAME)) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (var1) {
                  break label65;
               }
            }

            var3 = null;
         }

         FqName var4;
         if (var3 == null) {
            FqName var5 = FakePureImplementationsProvider.INSTANCE.getPurelyImplementedInterface(DescriptorUtilsKt.getFqNameSafe(this.this$0));
            var4 = var5;
            if (var5 == null) {
               return null;
            }
         } else {
            var4 = var3;
         }

         ClassDescriptor var11 = DescriptorUtilsKt.resolveTopLevelClass(this.this$0.c.getModule(), var4, NoLookupLocation.FROM_JAVA_LOADER);
         if (var11 == null) {
            return null;
         } else {
            int var7 = var11.getTypeConstructor().getParameters().size();
            List var12 = this.this$0.getTypeConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var12, "getTypeConstructor().parameters");
            int var2 = var12.size();
            List var9;
            if (var2 == var7) {
               Iterable var14 = var12;
               Collection var10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10));

               for (TypeParameterDescriptor var15 : var14) {
                  var10.add(new TypeProjectionImpl(Variance.INVARIANT, var15.getDefaultType()));
               }

               var9 = (List)var10;
            } else {
               if (var2 != 1 || var7 <= 1 || var3 != null) {
                  return null;
               }

               TypeProjectionImpl var13 = new TypeProjectionImpl(Variance.INVARIANT, CollectionsKt.<TypeParameterDescriptor>single(var12).getDefaultType());
               Iterable var6 = new IntRange(1, var7);
               Collection var8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10));
               Iterator var17 = var6.iterator();

               while (var17.hasNext()) {
                  ((IntIterator)var17).nextInt();
                  var8.add(var13);
               }

               var9 = (List)var8;
            }

            KotlinTypeFactory var16 = KotlinTypeFactory.INSTANCE;
            return KotlinTypeFactory.simpleNotNullType(Annotations.Companion.getEMPTY(), var11, var9);
         }
      }

      private final FqName getPurelyImplementsFqNameFromAnnotation() {
         Annotations var1 = this.this$0.getAnnotations();
         FqName var2 = JvmAnnotationNames.PURELY_IMPLEMENTS_ANNOTATION;
         Intrinsics.checkNotNullExpressionValue(var2, "PURELY_IMPLEMENTS_ANNOTATION");
         AnnotationDescriptor var3 = var1.findAnnotation(var2);
         if (var3 == null) {
            return null;
         } else {
            StringValue var4 = CollectionsKt.singleOrNull(var3.getAllValueArguments().values());
            if (var4 instanceof StringValue) {
               var4 = var4;
            } else {
               var4 = null;
            }

            String var6;
            if (var4 == null) {
               var6 = null;
            } else {
               var6 = var4.getValue();
            }

            if (var6 == null) {
               return null;
            } else {
               return !FqNamesUtilKt.isValidJavaFqName(var6) ? null : new FqName(var6);
            }
         }
      }

      @Override
      protected Collection<KotlinType> computeSupertypes() {
         Collection var2 = this.this$0.getJClass().getSupertypes();
         ArrayList var5 = new ArrayList(var2.size());
         ArrayList var6 = new ArrayList(0);
         KotlinType var7 = this.getPurelyImplementedSupertype();
         Iterator var8 = var2.iterator();

         while (true) {
            boolean var1 = var8.hasNext();
            KotlinType var10 = null;
            TypeConstructor var3 = null;
            if (!var1) {
               Collection var14 = var5;
               ClassDescriptor var16 = this.this$0.additionalSupertypeClassDescriptor;
               if (var16 != null) {
                  var10 = MappingUtilKt.createMappedTypeParametersSubstitution(var16, this.this$0)
                     .buildSubstitutor()
                     .substitute(var16.getDefaultType(), Variance.INVARIANT);
               }

               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var14, var10);
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var14, var7);
               if (var6.isEmpty() ^ true) {
                  ErrorReporter var12 = this.this$0.c.getComponents().getErrorReporter();
                  var16 = this.getDeclarationDescriptor();
                  Iterable var19 = var6;
                  Collection var18 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10));
                  Iterator var20 = var19.iterator();

                  while (var20.hasNext()) {
                     var18.add(((JavaClassifierType)((JavaType)var20.next())).getPresentableText());
                  }

                  var12.reportIncompleteHierarchy(var16, (List<String>)var18);
               }

               List var13;
               if (var14.isEmpty() ^ true) {
                  var13 = CollectionsKt.toList(var5);
               } else {
                  var13 = CollectionsKt.listOf(this.this$0.c.getModule().getBuiltIns().getAnyType());
               }

               return var13;
            }

            JavaClassifierType var9 = (JavaClassifierType)var8.next();
            KotlinType var4 = this.this$0
               .c
               .getTypeResolver()
               .transformJavaType(var9, JavaTypeResolverKt.toAttributes$default(TypeUsage.SUPERTYPE, false, null, 3, null));
            KotlinType var11 = var4;
            if (this.this$0.c.getComponents().getSettings().getTypeEnhancementImprovementsInStrictMode()) {
               var11 = this.this$0.c.getComponents().getSignatureEnhancement().enhanceSuperType(var4, this.this$0.c);
            }

            if (var11.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses.MockClassDescriptor) {
               var6.add(var9);
            }

            TypeConstructor var15 = var11.getConstructor();
            if (var7 != null) {
               var3 = var7.getConstructor();
            }

            if (!Intrinsics.areEqual(var15, var3) && !KotlinBuiltIns.isAnyOrNullableAny(var11)) {
               var5.add(var11);
            }
         }
      }

      @Override
      public ClassDescriptor getDeclarationDescriptor() {
         return this.this$0;
      }

      @Override
      public List<TypeParameterDescriptor> getParameters() {
         return this.parameters.invoke();
      }

      @Override
      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         return this.this$0.c.getComponents().getSupertypeLoopChecker();
      }

      @Override
      public boolean isDenotable() {
         return true;
      }

      @Override
      public String toString() {
         String var1 = this.this$0.getName().asString();
         Intrinsics.checkNotNullExpressionValue(var1, "name.asString()");
         return var1;
      }
   }
}
