package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.ValueParameterData;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public final class LazyJavaClassMemberScope extends LazyJavaScope {
   private final NotNullLazyValue<List<ClassConstructorDescriptor>> constructors;
   private final NotNullLazyValue<Map<Name, JavaField>> enumEntryIndex;
   private final JavaClass jClass;
   private final NotNullLazyValue<Set<Name>> nestedClassIndex;
   private final MemoizedFunctionToNullable<Name, ClassDescriptorBase> nestedClasses;
   private final ClassDescriptor ownerDescriptor;
   private final boolean skipRefinement;

   public LazyJavaClassMemberScope(LazyJavaResolverContext var1, ClassDescriptor var2, JavaClass var3, boolean var4, LazyJavaClassMemberScope var5) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "ownerDescriptor");
      Intrinsics.checkNotNullParameter(var3, "jClass");
      super(var1, var5);
      this.ownerDescriptor = var2;
      this.jClass = var3;
      this.skipRefinement = var4;
      this.constructors = var1.getStorageManager()
         .createLazyValue(
            (Function0<? extends List<ClassConstructorDescriptor>>)(
               new Function0<List<? extends ClassConstructorDescriptor>>(this, var1) {
                  final LazyJavaResolverContext $c;
                  final LazyJavaClassMemberScope this$0;

                  {
                     this.this$0 = var1;
                     this.$c = var2;
                  }

                  public final List<ClassConstructorDescriptor> invoke() {
                     Collection var3 = this.this$0.jClass.getConstructors();
                     ArrayList var2 = new ArrayList(var3.size());

                     for (JavaConstructor var4 : var3) {
                        var2.add(this.this$0.resolveConstructor(var4));
                     }

                     if (this.this$0.jClass.isRecord()) {
                        boolean var1;
                        label46: {
                           var9 = this.this$0.createDefaultRecordConstructor();
                           FunctionDescriptor var11 = var9;
                           var1 = false;
                           String var12 = MethodSignatureMappingKt.computeJvmDescriptor$default(var11, false, false, 2, null);
                           Iterable var5 = var2;
                           if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
                              Iterator var14 = var5.iterator();

                              while (var14.hasNext()) {
                                 if (Intrinsics.areEqual(
                                    MethodSignatureMappingKt.computeJvmDescriptor$default((ClassConstructorDescriptor)var14.next(), false, false, 2, null),
                                    var12
                                 )) {
                                    break label46;
                                 }
                              }
                           }

                           var1 = true;
                        }

                        if (var1) {
                           var2.add(var9);
                           this.$c.getComponents().getJavaResolverCache().recordConstructor(this.this$0.jClass, var9);
                        }
                     }

                     SignatureEnhancement var15 = this.$c.getComponents().getSignatureEnhancement();
                     LazyJavaResolverContext var13 = this.$c;
                     var3 = var2;
                     LazyJavaClassMemberScope var6 = this.this$0;
                     Collection var7 = var3;
                     if (var3.isEmpty()) {
                        var7 = CollectionsKt.listOfNotNull(var6.createDefaultConstructor());
                     }

                     return CollectionsKt.toList(var15.enhanceSignatures(var13, var7));
                  }
               }
            )
         );
      this.nestedClassIndex = var1.getStorageManager().createLazyValue((Function0<? extends Set<Name>>)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaClassMemberScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return CollectionsKt.toSet(this.this$0.jClass.getInnerClassNames());
         }
      }));
      this.enumEntryIndex = var1.getStorageManager()
         .createLazyValue((Function0<? extends Map<Name, JavaField>>)(new Function0<Map<Name, ? extends JavaField>>(this) {
            final LazyJavaClassMemberScope this$0;

            {
               this.this$0 = var1;
            }

            public final Map<Name, JavaField> invoke() {
               Iterable var2 = this.this$0.jClass.getFields();
               Collection var1 = new ArrayList();

               for (var2 : var2) {
                  if (((JavaField)var2).isEnumEntry()) {
                     var1.add(var2);
                  }
               }

               var2 = (List)var1;
               Map var4 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var2, 10)), 16));

               for (var2 : var2) {
                  var4.put(((JavaField)var2).getName(), var2);
               }

               return var4;
            }
         }));
      this.nestedClasses = var1.getStorageManager()
         .createMemoizedFunctionWithNullableValues(
            (Function1<? super Name, ? extends ClassDescriptorBase>)(
               new Function1<Name, ClassDescriptorBase>(this, var1) {
                  final LazyJavaResolverContext $c;
                  final LazyJavaClassMemberScope this$0;

                  {
                     this.this$0 = var1;
                     this.$c = var2;
                  }

                  public final ClassDescriptorBase invoke(Name var1) {
                     Intrinsics.checkNotNullParameter(var1, "name");
                     boolean var2 = this.this$0.nestedClassIndex.invoke().contains(var1);
                     Object var3 = null;
                     JavaClassFinder var4 = null;
                     ClassDescriptorBase var6;
                     if (!var2) {
                        JavaField var5 = this.this$0.enumEntryIndex.invoke().get(var1);
                        var3 = var4;
                        if (var5 != null) {
                           var3 = this.$c.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this.this$0) {
                              final LazyJavaClassMemberScope this$0;

                              {
                                 this.this$0 = var1;
                              }

                              public final Set<Name> invoke() {
                                 return SetsKt.plus(this.this$0.getFunctionNames(), this.this$0.getVariableNames());
                              }
                           }));
                           var3 = EnumEntrySyntheticClassDescriptor.create(
                              this.$c.getStorageManager(),
                              this.this$0.getOwnerDescriptor(),
                              var1,
                              (NotNullLazyValue<Set<Name>>)var3,
                              LazyJavaAnnotationsKt.resolveAnnotations(this.$c, var5),
                              this.$c.getComponents().getSourceElementFactory().source(var5)
                           );
                        }

                        var6 = (ClassDescriptorBase)var3;
                     } else {
                        var4 = this.$c.getComponents().getFinder();
                        ClassId var14 = DescriptorUtilsKt.getClassId(this.this$0.getOwnerDescriptor());
                        Intrinsics.checkNotNull(var14);
                        ClassId var7 = var14.createNestedClassId(var1);
                        Intrinsics.checkNotNullExpressionValue(var7, "ownerDescriptor.classId!!.createNestedClassId(name)");
                        JavaClass var8 = var4.findClass(new JavaClassFinder.Request(var7, null, this.this$0.jClass, 2, null));
                        LazyJavaClassDescriptor var9;
                        if (var8 == null) {
                           var9 = (LazyJavaClassDescriptor)var3;
                        } else {
                           var3 = this.$c;
                           var9 = new LazyJavaClassDescriptor((LazyJavaResolverContext)var3, this.this$0.getOwnerDescriptor(), var8, null, 8, null);
                           ((LazyJavaResolverContext)var3).getComponents().getJavaClassesTracker().reportClass(var9);
                        }

                        var6 = var9;
                     }

                     return var6;
                  }
               }
            )
         );
   }

   private final void addAnnotationValueParameter(
      List<ValueParameterDescriptor> var1, ConstructorDescriptor var2, int var3, JavaMethod var4, KotlinType var5, KotlinType var6
   ) {
      CallableDescriptor var8 = var2;
      Annotations var10 = Annotations.Companion.getEMPTY();
      Name var9 = var4.getName();
      var5 = TypeUtils.makeNotNullable(var5);
      Intrinsics.checkNotNullExpressionValue(var5, "makeNotNullable(returnType)");
      boolean var7 = var4.getHasAnnotationParameterDefaultValue();
      KotlinType var11;
      if (var6 == null) {
         var11 = null;
      } else {
         var11 = TypeUtils.makeNotNullable(var6);
      }

      var1.add(
         new ValueParameterDescriptorImpl(
            var8, null, var3, var10, var9, var5, var7, false, false, var11, this.getC().getComponents().getSourceElementFactory().source(var4)
         )
      );
   }

   private final void addFunctionFromSupertypes(
      Collection<SimpleFunctionDescriptor> var1, Name var2, Collection<? extends SimpleFunctionDescriptor> var3, boolean var4
   ) {
      Collection var8 = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(
         var2,
         var3,
         var1,
         this.getOwnerDescriptor(),
         this.getC().getComponents().getErrorReporter(),
         this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil()
      );
      Intrinsics.checkNotNullExpressionValue(
         var8,
         "resolveOverridesForNonStaticMembers(\n            name, functionsFromSupertypes, result, ownerDescriptor, c.components.errorReporter,\n            c.components.kotlinTypeChecker.overridingUtil\n        )"
      );
      if (!var4) {
         var1.addAll(var8);
      } else {
         Iterable var9 = var8;
         List var5 = CollectionsKt.plus(var1, var9);
         var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));

         for (SimpleFunctionDescriptor var10 : var9) {
            SimpleFunctionDescriptor var7 = SpecialBuiltinMembers.getOverriddenSpecialBuiltin(var10);
            if (var7 == null) {
               Intrinsics.checkNotNullExpressionValue(var10, "resolvedOverride");
            } else {
               Intrinsics.checkNotNullExpressionValue(var10, "resolvedOverride");
               var10 = this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(var10, var7, var5);
            }

            var3.add(var10);
         }

         var1.addAll((List)var3);
      }
   }

   private final void addOverriddenSpecialMethods(
      Name var1,
      Collection<? extends SimpleFunctionDescriptor> var2,
      Collection<? extends SimpleFunctionDescriptor> var3,
      Collection<SimpleFunctionDescriptor> var4,
      Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var5
   ) {
      for (SimpleFunctionDescriptor var7 : var3) {
         kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.obtainOverrideForBuiltinWithDifferentJvmName(var7, var5, var1, var2));
         kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.obtainOverrideForBuiltInWithErasedValueParametersInJava(var7, var5, var2));
         kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var4, this.obtainOverrideForSuspend(var7, var5));
      }
   }

   private final void addPropertyOverrideByMethod(
      Set<? extends PropertyDescriptor> var1,
      Collection<PropertyDescriptor> var2,
      Set<PropertyDescriptor> var3,
      Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var4
   ) {
      for (PropertyDescriptor var7 : var1) {
         JavaPropertyDescriptor var5 = this.createPropertyDescriptorByMethods(var7, var4);
         if (var5 != null) {
            var2.add(var5);
            if (var3 != null) {
               var3.add(var7);
            }
            break;
         }
      }
   }

   private final void computeAnnotationProperties(Name var1, Collection<PropertyDescriptor> var2) {
      JavaMethod var3 = CollectionsKt.singleOrNull(this.getDeclaredMemberIndex().invoke().findMethodsByName(var1));
      if (var3 != null) {
         var2.add(createPropertyDescriptorWithDefaultGetter$default(this, var3, null, Modality.FINAL, 2, null));
      }
   }

   private final Collection<KotlinType> computeSupertypes() {
      if (this.skipRefinement) {
         Collection var1 = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
         Intrinsics.checkNotNullExpressionValue(var1, "ownerDescriptor.typeConstructor.supertypes");
         return var1;
      } else {
         return this.getC().getComponents().getKotlinTypeChecker().getKotlinTypeRefiner().refineSupertypes(this.getOwnerDescriptor());
      }
   }

   private final List<ValueParameterDescriptor> createAnnotationConstructorParameters(ClassConstructorDescriptorImpl var1) {
      Collection var4 = this.jClass.getMethods();
      ArrayList var5 = new ArrayList(var4.size());
      TypeUsage var6 = TypeUsage.COMMON;
      byte var2 = 1;
      JavaTypeAttributes var16 = JavaTypeResolverKt.toAttributes$default(var6, true, null, 2, null);
      Iterable var8 = var4;
      ArrayList var10 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (Object var9 : var8) {
         if (Intrinsics.areEqual(((JavaMethod)var9).getName(), JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
            var10.add(var9);
         } else {
            var7.add(var9);
         }
      }

      Pair var17 = new Pair<>(var10, var7);
      List var11 = (List)var17.component1();
      List var18 = (List)var17.component2();
      var11.size();
      JavaMethod var21 = CollectionsKt.firstOrNull(var11);
      if (var21 != null) {
         JavaType var23 = var21.getReturnType();
         Pair var13;
         if (var23 instanceof JavaArrayType) {
            JavaTypeResolver var12 = this.getC().getTypeResolver();
            JavaArrayType var24 = (JavaArrayType)var23;
            var13 = new Pair<>(var12.transformArrayType(var24, var16, true), this.getC().getTypeResolver().transformJavaType(var24.getComponentType(), var16));
         } else {
            var13 = new Pair<>(this.getC().getTypeResolver().transformJavaType(var23, var16), null);
         }

         KotlinType var25 = (KotlinType)var13.component1();
         KotlinType var14 = (KotlinType)var13.component2();
         this.addAnnotationValueParameter(var5, var1, 0, var21, var25, var14);
      }

      int var3 = 0;
      if (var21 == null) {
         var2 = 0;
      }

      for (JavaMethod var22 : var18) {
         KotlinType var19 = this.getC().getTypeResolver().transformJavaType(var22.getReturnType(), var16);
         this.addAnnotationValueParameter(var5, var1, var3 + var2, var22, var19, null);
         var3++;
      }

      return var5;
   }

   private final ClassConstructorDescriptor createDefaultConstructor() {
      boolean var1 = this.jClass.isAnnotationType();
      if ((this.jClass.isInterface() || !this.jClass.hasDefaultConstructor()) && !var1) {
         return null;
      } else {
         ClassDescriptor var3 = this.getOwnerDescriptor();
         JavaClassConstructorDescriptor var4 = JavaClassConstructorDescriptor.createJavaConstructor(
            var3, Annotations.Companion.getEMPTY(), true, this.getC().getComponents().getSourceElementFactory().source(this.jClass)
         );
         Intrinsics.checkNotNullExpressionValue(
            var4,
            "createJavaConstructor(\n            classDescriptor, Annotations.EMPTY, /* isPrimary = */ true, c.components.sourceElementFactory.source(jClass)\n        )"
         );
         List var2;
         if (var1) {
            var2 = this.createAnnotationConstructorParameters(var4);
         } else {
            var2 = Collections.emptyList();
         }

         var4.setHasSynthesizedParameterNames(false);
         var4.initialize(var2, this.getConstructorVisibility(var3));
         var4.setHasStableParameterNames(true);
         var4.setReturnType(var3.getDefaultType());
         this.getC().getComponents().getJavaResolverCache().recordConstructor(this.jClass, var4);
         return var4;
      }
   }

   private final ClassConstructorDescriptor createDefaultRecordConstructor() {
      ClassDescriptor var2 = this.getOwnerDescriptor();
      JavaClassConstructorDescriptor var1 = JavaClassConstructorDescriptor.createJavaConstructor(
         var2, Annotations.Companion.getEMPTY(), true, this.getC().getComponents().getSourceElementFactory().source(this.jClass)
      );
      Intrinsics.checkNotNullExpressionValue(
         var1,
         "createJavaConstructor(\n            classDescriptor, Annotations.EMPTY, /* isPrimary = */ true, c.components.sourceElementFactory.source(jClass)\n        )"
      );
      List var3 = this.createRecordConstructorParameters(var1);
      var1.setHasSynthesizedParameterNames(false);
      var1.initialize(var3, this.getConstructorVisibility(var2));
      var1.setHasStableParameterNames(false);
      var1.setReturnType(var2.getDefaultType());
      return var1;
   }

   private final SimpleFunctionDescriptor createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(
      SimpleFunctionDescriptor var1, CallableDescriptor var2, Collection<? extends SimpleFunctionDescriptor> var3
   ) {
      boolean var10;
      label46: {
         Iterable var8 = var3;
         boolean var6 = var8 instanceof Collection;
         boolean var5 = false;
         if (!var6 || !((Collection)var8).isEmpty()) {
            for (SimpleFunctionDescriptor var7 : var8) {
               if (!Intrinsics.areEqual(var1, var7) && var7.getInitialSignatureDescriptor() == null && this.doesOverride(var7, var2)) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               if (var10) {
                  var10 = var5;
                  break label46;
               }
            }
         }

         var10 = true;
      }

      if (!var10) {
         var1 = var1.newCopyBuilder().setHiddenToOvercomeSignatureClash().build();
         Intrinsics.checkNotNull(var1);
      }

      return var1;
   }

   private final SimpleFunctionDescriptor createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(
      FunctionDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "overridden.name");
      Iterator var5 = ((Iterable)var2.invoke(var4)).iterator();

      do {
         boolean var3 = var5.hasNext();
         var4 = null;
         if (!var3) {
            var10 = null;
            break;
         }

         var10 = var5.next();
      } while (!this.hasSameJvmDescriptorButDoesNotOverride((SimpleFunctionDescriptor)var10, var1));

      SimpleFunctionDescriptor var16 = (SimpleFunctionDescriptor)var10;
      SimpleFunctionDescriptor var9;
      if (var16 == null) {
         var9 = var4;
      } else {
         FunctionDescriptor.CopyBuilder var11 = var16.newCopyBuilder();
         List var13 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var13, "overridden.valueParameters");
         Iterable var6 = var13;
         Collection var14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10));

         for (ValueParameterDescriptor var7 : var6) {
            KotlinType var18 = var7.getType();
            Intrinsics.checkNotNullExpressionValue(var18, "it.type");
            var14.add(new ValueParameterData(var18, var7.declaresDefaultValue()));
         }

         Collection var15 = (List)var14;
         List var17 = var16.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var17, "override.valueParameters");
         var11.setValueParameters(UtilKt.copyValueParameters(var15, var17, var1));
         var11.setSignatureChange();
         var11.setPreserveSourceElement();
         var9 = (SimpleFunctionDescriptor)var11.build();
      }

      return var9;
   }

   private final JavaPropertyDescriptor createPropertyDescriptorByMethods(
      PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      boolean var3 = this.doesClassOverridesProperty(var1, var2);
      Object var4 = null;
      if (!var3) {
         return null;
      } else {
         SimpleFunctionDescriptor var5 = this.findGetterOverride(var1, var2);
         Intrinsics.checkNotNull(var5);
         SimpleFunctionDescriptor var13;
         if (var1.isVar()) {
            var13 = this.findSetterOverride(var1, var2);
            Intrinsics.checkNotNull(var13);
         } else {
            var13 = null;
         }

         if (var13 != null) {
            var13.getModality();
            var5.getModality();
         }

         JavaForKotlinOverridePropertyDescriptor var6 = new JavaForKotlinOverridePropertyDescriptor(this.getOwnerDescriptor(), var5, var13, var1);
         KotlinType var9 = var5.getReturnType();
         Intrinsics.checkNotNull(var9);
         var6.setType(var9, CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null);
         PropertyDescriptor var8 = var6;
         PropertyGetterDescriptorImpl var7 = DescriptorFactory.createGetter(var8, var5.getAnnotations(), false, false, false, var5.getSource());
         var7.setInitialSignatureDescriptor(var5);
         var7.initialize(var6.getType());
         Intrinsics.checkNotNullExpressionValue(
            var7,
            "createGetter(\n            propertyDescriptor, getterMethod.annotations, /* isDefault = */false,\n            /* isExternal = */ false, /* isInline = */ false, getterMethod.source\n        ).apply {\n            initialSignatureDescriptor = getterMethod\n            initialize(propertyDescriptor.type)\n        }"
         );
         PropertySetterDescriptorImpl var10 = (PropertySetterDescriptorImpl)var4;
         if (var13 != null) {
            List var11 = var13.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var11, "setterMethod.valueParameters");
            ValueParameterDescriptor var12 = CollectionsKt.firstOrNull(var11);
            if (var12 == null) {
               throw new AssertionError(Intrinsics.stringPlus("No parameter found for ", var13));
            }

            var10 = DescriptorFactory.createSetter(
               var8, var13.getAnnotations(), var12.getAnnotations(), false, false, false, var13.getVisibility(), var13.getSource()
            );
            var10.setInitialSignatureDescriptor(var13);
         }

         var6.initialize(var7, var10);
         return var6;
      }
   }

   private final JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter(JavaMethod var1, KotlinType var2, Modality var3) {
      Annotations var4 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), var1);
      JavaPropertyDescriptor var5 = JavaPropertyDescriptor.create(
         this.getOwnerDescriptor(),
         var4,
         var3,
         UtilsKt.toDescriptorVisibility(var1.getVisibility()),
         false,
         var1.getName(),
         this.getC().getComponents().getSourceElementFactory().source(var1),
         false
      );
      Intrinsics.checkNotNullExpressionValue(
         var5,
         "create(\n            ownerDescriptor, annotations, modality, method.visibility.toDescriptorVisibility(),\n            /* isVar = */ false, method.name, c.components.sourceElementFactory.source(method),\n            /* isStaticFinal = */ false\n        )"
      );
      PropertyGetterDescriptorImpl var7 = DescriptorFactory.createDefaultGetter(var5, Annotations.Companion.getEMPTY());
      Intrinsics.checkNotNullExpressionValue(var7, "createDefaultGetter(propertyDescriptor, Annotations.EMPTY)");
      var5.initialize(var7, null);
      KotlinType var6 = var2;
      if (var2 == null) {
         var6 = this.computeMethodReturnType(var1, ContextKt.childForMethod$default(this.getC(), var5, var1, 0, 4, null));
      }

      var5.setType(var6, CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null);
      var7.initialize(var6);
      return var5;
   }

   private final List<ValueParameterDescriptor> createRecordConstructorParameters(ClassConstructorDescriptorImpl var1) {
      Collection var3 = this.jClass.getRecordComponents();
      ArrayList var4 = new ArrayList(var3.size());
      JavaTypeAttributes var5 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 2, null);
      Iterator var8 = var3.iterator();

      for (int var2 = 0; var8.hasNext(); var2++) {
         JavaRecordComponent var6 = (JavaRecordComponent)var8.next();
         KotlinType var7 = this.getC().getTypeResolver().transformJavaType(var6.getType(), var5);
         KotlinType var9;
         if (var6.isVararg()) {
            var9 = this.getC().getComponents().getModule().getBuiltIns().getArrayElementType(var7);
         } else {
            var9 = null;
         }

         var4.add(
            new ValueParameterDescriptorImpl(
               var1,
               null,
               var2,
               Annotations.Companion.getEMPTY(),
               var6.getName(),
               var7,
               false,
               false,
               false,
               var9,
               this.getC().getComponents().getSourceElementFactory().source(var6)
            )
         );
      }

      return var4;
   }

   private final SimpleFunctionDescriptor createRenamedCopy(SimpleFunctionDescriptor var1, Name var2) {
      FunctionDescriptor.CopyBuilder var3 = var1.newCopyBuilder();
      var3.setName(var2);
      var3.setSignatureChange();
      var3.setPreserveSourceElement();
      var1 = (SimpleFunctionDescriptor)var3.build();
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   private final SimpleFunctionDescriptor createSuspendView(SimpleFunctionDescriptor var1) {
      ValueParameterDescriptor var9;
      label41: {
         List var2 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var2, "valueParameters");
         ValueParameterDescriptor var3 = CollectionsKt.lastOrNull(var2);
         if (var3 != null) {
            ClassifierDescriptor var6 = var3.getType().getConstructor().getDeclarationDescriptor();
            FqNameUnsafe var7;
            if (var6 == null) {
               var7 = null;
            } else {
               var7 = DescriptorUtilsKt.getFqNameUnsafe(var6);
            }

            label37: {
               if (var7 != null) {
                  if (!var7.isSafe()) {
                     var7 = null;
                  }

                  if (var7 != null) {
                     var8 = var7.toSafe();
                     break label37;
                  }
               }

               var8 = null;
            }

            if (SuspendFunctionTypesKt.isContinuation(var8, this.getC().getComponents().getSettings().isReleaseCoroutines())) {
               var9 = var3;
               break label41;
            }
         }

         var9 = null;
      }

      if (var9 == null) {
         return null;
      } else {
         FunctionDescriptor.CopyBuilder var11 = var1.newCopyBuilder();
         List var4 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var4, "valueParameters");
         SimpleFunctionDescriptor var10 = (SimpleFunctionDescriptor)var11.setValueParameters(CollectionsKt.dropLast(var4, 1))
            .setReturnType(var9.getType().getArguments().get(0).getType())
            .build();
         SimpleFunctionDescriptorImpl var5 = (SimpleFunctionDescriptorImpl)var10;
         if (var5 != null) {
            var5.setSuspend(true);
         }

         return var10;
      }
   }

   private final boolean doesClassOverridesProperty(
      PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      boolean var3 = JavaDescriptorUtilKt.isJavaField(var1);
      boolean var4 = false;
      if (var3) {
         return false;
      } else {
         SimpleFunctionDescriptor var5 = this.findGetterOverride(var1, var2);
         SimpleFunctionDescriptor var6 = this.findSetterOverride(var1, var2);
         if (var5 == null) {
            return false;
         } else if (!var1.isVar()) {
            return true;
         } else {
            var3 = var4;
            if (var6 != null) {
               var3 = var4;
               if (var6.getModality() == var5.getModality()) {
                  var3 = true;
               }
            }

            return var3;
         }
      }
   }

   private final boolean doesOverride(CallableDescriptor var1, CallableDescriptor var2) {
      OverridingUtil var4 = OverridingUtil.DEFAULT;
      boolean var3 = true;
      OverridingUtil.OverrideCompatibilityInfo.Result var5 = var4.isOverridableByWithoutExternalConditions(var2, var1, true).getResult();
      Intrinsics.checkNotNullExpressionValue(var5, "DEFAULT.isOverridableByWithoutExternalConditions(superDescriptor, this, true).result");
      if (var5 != OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE
         || JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(var2, var1)) {
         var3 = false;
      }

      return var3;
   }

   private final boolean doesOverrideRenamedBuiltins(SimpleFunctionDescriptor var1) {
      BuiltinMethodsWithDifferentJvmName var5 = BuiltinMethodsWithDifferentJvmName.INSTANCE;
      Name var6 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var6, "name");
      Iterable var10 = var5.getBuiltinFunctionNamesByJvmName(var6);
      boolean var4 = var10 instanceof Collection;
      boolean var3 = true;
      if (!var4 || !((Collection)var10).isEmpty()) {
         for (Name var12 : var10) {
            Iterable var8 = this.getFunctionsFromSupertypes(var12);
            Collection var7 = new ArrayList();

            for (Object var9 : var8) {
               if (SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName((SimpleFunctionDescriptor)var9)) {
                  var7.add(var9);
               }
            }

            boolean var2;
            label47: {
               List var14 = (List)var7;
               if (!var14.isEmpty()) {
                  SimpleFunctionDescriptor var13 = this.createRenamedCopy(var1, var12);
                  Iterable var15 = var14;
                  if (!(var15 instanceof Collection) || !((Collection)var15).isEmpty()) {
                     Iterator var16 = var15.iterator();

                     while (var16.hasNext()) {
                        if (this.doesOverrideRenamedDescriptor((SimpleFunctionDescriptor)var16.next(), var13)) {
                           var2 = true;
                           break label47;
                        }
                     }
                  }
               }

               var2 = false;
            }

            if (var2) {
               return var3;
            }
         }
      }

      return false;
   }

   private final boolean doesOverrideRenamedDescriptor(SimpleFunctionDescriptor var1, FunctionDescriptor var2) {
      FunctionDescriptor var3 = var2;
      if (BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(var1)) {
         var3 = var2.getOriginal();
      }

      Intrinsics.checkNotNullExpressionValue(var3, "if (superDescriptor.isRemoveAtByIndex) subDescriptor.original else subDescriptor");
      return this.doesOverride(var3, var1);
   }

   private final boolean doesOverrideSuspendFunction(SimpleFunctionDescriptor var1) {
      SimpleFunctionDescriptor var5 = this.createSuspendView(var1);
      boolean var4 = false;
      if (var5 == null) {
         return false;
      } else {
         Name var7 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var7, "name");
         Iterable var8 = this.getFunctionsFromSupertypes(var7);
         boolean var3;
         if (var8 instanceof Collection && ((Collection)var8).isEmpty()) {
            var3 = var4;
         } else {
            Iterator var9 = var8.iterator();

            while (true) {
               var3 = var4;
               if (!var9.hasNext()) {
                  break;
               }

               SimpleFunctionDescriptor var6 = (SimpleFunctionDescriptor)var9.next();
               boolean var2;
               if (var6.isSuspend() && this.doesOverride(var5, var6)) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  var3 = true;
                  break;
               }
            }
         }

         return var3;
      }
   }

   private final SimpleFunctionDescriptor findGetterByName(
      PropertyDescriptor var1, String var2, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var3
   ) {
      Name var8 = Name.identifier(var2);
      Intrinsics.checkNotNullExpressionValue(var8, "identifier(getterName)");
      Iterator var6 = ((Iterable)var3.invoke(var8)).iterator();

      do {
         boolean var4 = var6.hasNext();
         var9 = null;
         Object var11 = null;
         if (!var4) {
            break;
         }

         SimpleFunctionDescriptor var5 = (SimpleFunctionDescriptor)var6.next();
         if (var5.getValueParameters().size() != 0) {
            var9 = (SimpleFunctionDescriptor)var11;
         } else {
            KotlinTypeChecker var7 = KotlinTypeChecker.DEFAULT;
            KotlinType var10 = var5.getReturnType();
            if (var10 == null) {
               var4 = false;
            } else {
               var4 = var7.isSubtypeOf(var10, var1.getType());
            }

            var9 = (SimpleFunctionDescriptor)var11;
            if (var4) {
               var9 = var5;
            }
         }
      } while (var9 == null);

      return var9;
   }

   private final SimpleFunctionDescriptor findGetterOverride(
      PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      PropertyGetterDescriptor var3 = var1.getGetter();
      String var4 = null;
      if (var3 == null) {
         var3 = null;
      } else {
         var3 = SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(var3);
      }

      if (var3 != null) {
         var4 = ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(var3);
      }

      if (var4 != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(this.getOwnerDescriptor(), var3)) {
         return this.findGetterByName(var1, var4, var2);
      } else {
         JvmAbi var6 = JvmAbi.INSTANCE;
         String var7 = var1.getName().asString();
         Intrinsics.checkNotNullExpressionValue(var7, "name.asString()");
         return this.findGetterByName(var1, JvmAbi.getterName(var7), var2);
      }
   }

   private final SimpleFunctionDescriptor findSetterOverride(
      PropertyDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      JvmAbi var4 = JvmAbi.INSTANCE;
      String var11 = var1.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var11, "name.asString()");
      Name var12 = Name.identifier(JvmAbi.setterName(var11));
      Intrinsics.checkNotNullExpressionValue(var12, "identifier(JvmAbi.setterName(name.asString()))");
      Iterator var6 = ((Iterable)var2.invoke(var12)).iterator();

      do {
         boolean var3 = var6.hasNext();
         var9 = null;
         var4 = null;
         if (!var3) {
            break;
         }

         SimpleFunctionDescriptor var5 = (SimpleFunctionDescriptor)var6.next();
         if (var5.getValueParameters().size() != 1) {
            var9 = var4;
         } else {
            KotlinType var10 = var5.getReturnType();
            if (var10 == null) {
               var9 = var4;
            } else if (!KotlinBuiltIns.isUnit(var10)) {
               var9 = var4;
            } else {
               KotlinTypeChecker var7 = KotlinTypeChecker.DEFAULT;
               List var8 = var5.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var8, "descriptor.valueParameters");
               var9 = var4;
               if (var7.equalTypes(CollectionsKt.<ValueParameterDescriptor>single(var8).getType(), var1.getType())) {
                  var9 = var5;
               }
            }
         }
      } while (var9 == null);

      return var9;
   }

   private final DescriptorVisibility getConstructorVisibility(ClassDescriptor var1) {
      DescriptorVisibility var2 = var1.getVisibility();
      Intrinsics.checkNotNullExpressionValue(var2, "classDescriptor.visibility");
      DescriptorVisibility var3 = var2;
      if (Intrinsics.areEqual(var2, JavaDescriptorVisibilities.PROTECTED_STATIC_VISIBILITY)) {
         var3 = JavaDescriptorVisibilities.PROTECTED_AND_PACKAGE;
         Intrinsics.checkNotNullExpressionValue(var3, "PROTECTED_AND_PACKAGE");
      }

      return var3;
   }

   private final Set<SimpleFunctionDescriptor> getFunctionsFromSupertypes(Name var1) {
      Iterable var3 = this.computeSupertypes();
      Collection var2 = new LinkedHashSet();
      Iterator var4 = var3.iterator();

      while (var4.hasNext()) {
         CollectionsKt.addAll(var2, ((KotlinType)var4.next()).getMemberScope().getContributedFunctions(var1, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
      }

      return (Set<SimpleFunctionDescriptor>)var2;
   }

   private final Set<PropertyDescriptor> getPropertiesFromSupertypes(Name var1) {
      Iterable var3 = this.computeSupertypes();
      Collection var2 = new ArrayList();
      Iterator var4 = var3.iterator();

      while (var4.hasNext()) {
         Iterable var5 = ((KotlinType)var4.next()).getMemberScope().getContributedVariables(var1, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
         Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10));
         Iterator var7 = var5.iterator();

         while (var7.hasNext()) {
            var6.add((PropertyDescriptor)var7.next());
         }

         CollectionsKt.addAll(var2, (List)var6);
      }

      return CollectionsKt.toSet(var2);
   }

   private final boolean hasSameJvmDescriptorButDoesNotOverride(SimpleFunctionDescriptor var1, FunctionDescriptor var2) {
      FunctionDescriptor var5 = var1;
      boolean var4 = false;
      String var6 = MethodSignatureMappingKt.computeJvmDescriptor$default(var5, false, false, 2, null);
      var5 = var2.getOriginal();
      Intrinsics.checkNotNullExpressionValue(var5, "builtinWithErasedParameters.original");
      boolean var3 = var4;
      if (Intrinsics.areEqual(var6, MethodSignatureMappingKt.computeJvmDescriptor$default(var5, false, false, 2, null))) {
         var3 = var4;
         if (!this.doesOverride(var1, var2)) {
            var3 = true;
         }
      }

      return var3;
   }

   private final boolean isVisibleAsFunctionInCurrentClass(SimpleFunctionDescriptor var1) {
      boolean var3;
      boolean var9;
      label83: {
         Name var5 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "function.name");
         Iterable var10 = PropertiesConventionUtilKt.getPropertyNamesCandidatesByAccessorName(var5);
         boolean var4 = var10 instanceof Collection;
         var3 = true;
         if (!var4 || !((Collection)var10).isEmpty()) {
            Iterator var11 = var10.iterator();

            while (var11.hasNext()) {
               label84: {
                  Iterable var6 = this.getPropertiesFromSupertypes((Name)var11.next());
                  if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
                     for (PropertyDescriptor var7 : var6) {
                        label53: {
                           label52: {
                              if (this.doesClassOverridesProperty(
                                 var7,
                                 (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)(
                                    new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(var1, this) {
                                       final SimpleFunctionDescriptor $function;
                                       final LazyJavaClassMemberScope this$0;

                                       {
                                          this.$function = var1;
                                          this.this$0 = var2;
                                       }

                                       public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                                          Intrinsics.checkNotNullParameter(var1, "accessorName");
                                          Collection var2;
                                          if (Intrinsics.areEqual(this.$function.getName(), var1)) {
                                             var2 = CollectionsKt.listOf(this.$function);
                                          } else {
                                             var2 = CollectionsKt.plus(
                                                this.this$0.searchMethodsByNameWithoutBuiltinMagic(var1),
                                                this.this$0.searchMethodsInSupertypesWithoutBuiltinMagic(var1)
                                             );
                                          }

                                          return var2;
                                       }
                                    }
                                 )
                              )) {
                                 if (var7.isVar()) {
                                    break label52;
                                 }

                                 JvmAbi var13 = JvmAbi.INSTANCE;
                                 String var14 = var1.getName().asString();
                                 Intrinsics.checkNotNullExpressionValue(var14, "function.name.asString()");
                                 if (!JvmAbi.isSetterName(var14)) {
                                    break label52;
                                 }
                              }

                              var9 = false;
                              break label53;
                           }

                           var9 = true;
                        }

                        if (var9) {
                           var9 = true;
                           break label84;
                        }
                     }
                  }

                  var9 = false;
               }

               if (var9) {
                  var9 = true;
                  break label83;
               }
            }
         }

         var9 = false;
      }

      if (var9) {
         return false;
      } else {
         if (this.doesOverrideRenamedBuiltins(var1)
            || this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(var1)
            || this.doesOverrideSuspendFunction(var1)) {
            var3 = false;
         }

         return var3;
      }
   }

   private final SimpleFunctionDescriptor obtainOverrideForBuiltInWithErasedValueParametersInJava(
      SimpleFunctionDescriptor var1,
      Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2,
      Collection<? extends SimpleFunctionDescriptor> var3
   ) {
      BuiltinMethodsWithSpecialGenericSignature var4 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
      FunctionDescriptor var5 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(var1);
      var4 = null;
      if (var5 == null) {
         return null;
      } else {
         var1 = this.createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(var5, var2);
         if (var1 == null) {
            var1 = var4;
         } else {
            if (!this.isVisibleAsFunctionInCurrentClass(var1)) {
               var1 = null;
            }

            if (var1 == null) {
               var1 = var4;
            } else {
               var1 = this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(var1, var5, var3);
            }
         }

         return var1;
      }
   }

   private final SimpleFunctionDescriptor obtainOverrideForBuiltinWithDifferentJvmName(
      SimpleFunctionDescriptor var1,
      Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2,
      Name var3,
      Collection<? extends SimpleFunctionDescriptor> var4
   ) {
      var1 = SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(var1);
      if (var1 == null) {
         return null;
      } else {
         String var5 = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(var1);
         Intrinsics.checkNotNull(var5);
         Name var8 = Name.identifier(var5);
         Intrinsics.checkNotNullExpressionValue(var8, "identifier(nameInJava)");
         Iterator var9 = ((Collection)var2.invoke(var8)).iterator();

         while (var9.hasNext()) {
            SimpleFunctionDescriptor var7 = this.createRenamedCopy((SimpleFunctionDescriptor)var9.next(), var3);
            if (this.doesOverrideRenamedDescriptor(var1, var7)) {
               return this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(var7, var1, var4);
            }
         }

         return null;
      }
   }

   private final SimpleFunctionDescriptor obtainOverrideForSuspend(
      SimpleFunctionDescriptor var1, Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> var2
   ) {
      boolean var3 = var1.isSuspend();
      Object var4 = null;
      if (!var3) {
         return null;
      } else {
         Name var5 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "descriptor.name");
         Iterator var7 = ((Iterable)var2.invoke(var5)).iterator();

         do {
            var6 = (SimpleFunctionDescriptor)var4;
            if (!var7.hasNext()) {
               break;
            }

            var6 = this.createSuspendView((SimpleFunctionDescriptor)var7.next());
            if (var6 == null || !this.doesOverride(var6, var1)) {
               var6 = null;
            }
         } while (var6 == null);

         return var6;
      }
   }

   private final JavaClassConstructorDescriptor resolveConstructor(JavaConstructor var1) {
      ClassDescriptor var2 = this.getOwnerDescriptor();
      Annotations var4 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), var1);
      JavaSourceElementFactory var5 = this.getC().getComponents().getSourceElementFactory();
      JavaElement var3 = var1;
      JavaClassConstructorDescriptor var12 = JavaClassConstructorDescriptor.createJavaConstructor(var2, var4, false, var5.source(var3));
      Intrinsics.checkNotNullExpressionValue(
         var12,
         "createJavaConstructor(\n            classDescriptor,\n            c.resolveAnnotations(constructor), /* isPrimary = */\n            false,\n            c.components.sourceElementFactory.source(constructor)\n        )"
      );
      LazyJavaResolverContext var11 = ContextKt.childForMethod(this.getC(), var12, var1, var2.getDeclaredTypeParameters().size());
      LazyJavaScope.ResolvedValueParameters var6 = this.resolveValueParameters(var11, var12, var1.getValueParameters());
      List var7 = var2.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var7, "classDescriptor.declaredTypeParameters");
      Collection var8 = var7;
      Iterable var9 = var1.getTypeParameters();
      Collection var13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));

      for (JavaTypeParameter var10 : var9) {
         TypeParameterDescriptor var16 = var11.getTypeParameterResolver().resolveTypeParameter(var10);
         Intrinsics.checkNotNull(var16);
         var13.add(var16);
      }

      var7 = CollectionsKt.plus(var8, (List)var13);
      var12.initialize(var6.getDescriptors(), UtilsKt.toDescriptorVisibility(var1.getVisibility()), var7);
      var12.setHasStableParameterNames(false);
      var12.setHasSynthesizedParameterNames(var6.getHasSynthesizedNames());
      var12.setReturnType(var2.getDefaultType());
      var11.getComponents().getJavaResolverCache().recordConstructor(var3, var12);
      return var12;
   }

   private final JavaMethodDescriptor resolveRecordComponentToFunctionDescriptor(JavaRecordComponent var1) {
      Annotations var2 = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), var1);
      JavaMethodDescriptor var4 = JavaMethodDescriptor.createJavaMethod(
         this.getOwnerDescriptor(), var2, var1.getName(), this.getC().getComponents().getSourceElementFactory().source(var1), true
      );
      Intrinsics.checkNotNullExpressionValue(
         var4,
         "createJavaMethod(\n            ownerDescriptor, annotations, recordComponent.name, c.components.sourceElementFactory.source(recordComponent), true\n        )"
      );
      JavaTypeAttributes var3 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 2, null);
      KotlinType var5 = this.getC().getTypeResolver().transformJavaType(var1.getType(), var3);
      var4.initialize(
         null,
         this.getDispatchReceiverParameter(),
         CollectionsKt.emptyList(),
         CollectionsKt.emptyList(),
         var5,
         Modality.Companion.convertFromFlags(false, false, true),
         DescriptorVisibilities.PUBLIC,
         null
      );
      var4.setParameterNamesStatus(false, false);
      this.getC().getComponents().getJavaResolverCache().recordMethod(var1, var4);
      return var4;
   }

   private final Collection<SimpleFunctionDescriptor> searchMethodsByNameWithoutBuiltinMagic(Name var1) {
      Iterable var2 = this.getDeclaredMemberIndex().invoke().findMethodsByName(var1);
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         var3.add(this.resolveMethodToFunctionDescriptor((JavaMethod)var4.next()));
      }

      return var3;
   }

   private final Collection<SimpleFunctionDescriptor> searchMethodsInSupertypesWithoutBuiltinMagic(Name var1) {
      Iterable var3 = this.getFunctionsFromSupertypes(var1);
      Collection var7 = new ArrayList();

      for (Object var4 : var3) {
         boolean var2;
         label20: {
            SimpleFunctionDescriptor var5 = (SimpleFunctionDescriptor)var4;
            if (!SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName(var5)) {
               BuiltinMethodsWithSpecialGenericSignature var6 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
               if (BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(var5) == null) {
                  var2 = false;
                  break label20;
               }
            }

            var2 = true;
         }

         if (!var2) {
            var7.add(var4);
         }
      }

      return var7;
   }

   private final boolean shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(SimpleFunctionDescriptor var1) {
      BuiltinMethodsWithSpecialGenericSignature var4 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
      Name var5 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var5, "name");
      boolean var2 = var4.getSameAsBuiltinMethodWithErasedValueParameters(var5);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Name var9 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var9, "name");
         Iterable var13 = this.getFunctionsFromSupertypes(var9);
         Collection var10 = new ArrayList();

         for (SimpleFunctionDescriptor var6 : var13) {
            BuiltinMethodsWithSpecialGenericSignature var7 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
            FunctionDescriptor var15 = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(var6);
            if (var15 != null) {
               var10.add(var15);
            }
         }

         Iterable var11 = (List)var10;
         if (var11 instanceof Collection && ((Collection)var11).isEmpty()) {
            var2 = var3;
         } else {
            Iterator var12 = var11.iterator();

            while (true) {
               var2 = var3;
               if (!var12.hasNext()) {
                  break;
               }

               if (this.hasSameJvmDescriptorButDoesNotOverride(var1, (FunctionDescriptor)var12.next())) {
                  var2 = true;
                  break;
               }
            }
         }

         return var2;
      }
   }

   @Override
   protected Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.plus(this.nestedClassIndex.invoke(), this.enumEntryIndex.invoke().keySet());
   }

   protected LinkedHashSet<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Collection var3 = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
      Intrinsics.checkNotNullExpressionValue(var3, "ownerDescriptor.typeConstructor.supertypes");
      Iterable var4 = var3;
      var3 = new LinkedHashSet();
      Iterator var7 = var4.iterator();

      while (var7.hasNext()) {
         CollectionsKt.addAll(var3, ((KotlinType)var7.next()).getMemberScope().getFunctionNames());
      }

      LinkedHashSet var6 = (LinkedHashSet)var3;
      var6.addAll(this.getDeclaredMemberIndex().invoke().getMethodNames());
      var6.addAll(this.getDeclaredMemberIndex().invoke().getRecordComponentNames());
      var6.addAll(this.computeClassNames(var1, var2));
      return var6;
   }

   @Override
   protected void computeImplicitlyDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      if (this.jClass.isRecord() && this.getDeclaredMemberIndex().invoke().findRecordComponentByName(var2) != null) {
         Iterable var6 = var1;
         boolean var5 = ((Collection)var6).isEmpty();
         boolean var4 = true;
         boolean var3;
         if (var5) {
            var3 = var4;
         } else {
            Iterator var8 = var6.iterator();

            while (true) {
               var3 = var4;
               if (!var8.hasNext()) {
                  break;
               }

               if (((SimpleFunctionDescriptor)var8.next()).getValueParameters().isEmpty()) {
                  var3 = false;
                  break;
               }
            }
         }

         if (var3) {
            JavaRecordComponent var7 = this.getDeclaredMemberIndex().invoke().findRecordComponentByName(var2);
            Intrinsics.checkNotNull(var7);
            var1.add(this.resolveRecordComponentToFunctionDescriptor(var7));
         }
      }
   }

   protected ClassDeclaredMemberIndex computeMemberIndex() {
      return new ClassDeclaredMemberIndex(this.jClass, <unrepresentable>.INSTANCE);
   }

   @Override
   protected void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      Set var5 = this.getFunctionsFromSupertypes(var2);
      if (!BuiltinMethodsWithDifferentJvmName.INSTANCE.getSameAsRenamedInJvmBuiltin(var2)
         && !BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(var2)) {
         boolean var3;
         Iterable var6;
         label54: {
            var6 = var5;
            if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
               Iterator var4 = var6.iterator();

               while (var4.hasNext()) {
                  if (((FunctionDescriptor)var4.next()).isSuspend()) {
                     var3 = false;
                     break label54;
                  }
               }
            }

            var3 = true;
         }

         if (var3) {
            Collection var9 = new ArrayList();

            for (Object var15 : var6) {
               if (this.isVisibleAsFunctionInCurrentClass((SimpleFunctionDescriptor)var15)) {
                  var9.add(var15);
               }
            }

            this.addFunctionFromSupertypes(var1, var2, var9, false);
            return;
         }
      }

      SmartSet var8 = SmartSet.Companion.create();
      Collection var12 = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(
         var2,
         var5,
         CollectionsKt.emptyList(),
         this.getOwnerDescriptor(),
         ErrorReporter.DO_NOTHING,
         this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil()
      );
      Intrinsics.checkNotNullExpressionValue(
         var12,
         "resolveOverridesForNonStaticMembers(\n            name, functionsFromSupertypes, emptyList(), ownerDescriptor, ErrorReporter.DO_NOTHING,\n            c.components.kotlinTypeChecker.overridingUtil\n        )"
      );
      this.addOverriddenSpecialMethods(
         var2,
         var1,
         var12,
         var1,
         (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)(
            new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
               @Override
               public final String getName() {
                  return "searchMethodsByNameWithoutBuiltinMagic";
               }

               @Override
               public final KDeclarationContainer getOwner() {
                  return Reflection.getOrCreateKotlinClass(LazyJavaClassMemberScope.class);
               }

               @Override
               public final String getSignature() {
                  return "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
               }

               public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                  Intrinsics.checkNotNullParameter(var1, "p0");
                  return ((LazyJavaClassMemberScope)this.receiver).searchMethodsByNameWithoutBuiltinMagic(var1);
               }
            }
         )
      );
      this.addOverriddenSpecialMethods(
         var2,
         var1,
         var12,
         var8,
         (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)(
            new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
               @Override
               public final String getName() {
                  return "searchMethodsInSupertypesWithoutBuiltinMagic";
               }

               @Override
               public final KDeclarationContainer getOwner() {
                  return Reflection.getOrCreateKotlinClass(LazyJavaClassMemberScope.class);
               }

               @Override
               public final String getSignature() {
                  return "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;";
               }

               public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                  Intrinsics.checkNotNullParameter(var1, "p0");
                  return ((LazyJavaClassMemberScope)this.receiver).searchMethodsInSupertypesWithoutBuiltinMagic(var1);
               }
            }
         )
      );
      Iterable var13 = var5;
      Collection var10 = new ArrayList();

      for (Object var7 : var13) {
         if (this.isVisibleAsFunctionInCurrentClass((SimpleFunctionDescriptor)var7)) {
            var10.add(var7);
         }
      }

      this.addFunctionFromSupertypes(var1, var2, CollectionsKt.plus(var10, var8), true);
   }

   @Override
   protected void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "result");
      if (this.jClass.isAnnotationType()) {
         this.computeAnnotationProperties(var1, var2);
      }

      Set var3 = this.getPropertiesFromSupertypes(var1);
      if (!var3.isEmpty()) {
         SmartSet var4 = SmartSet.Companion.create();
         SmartSet var5 = SmartSet.Companion.create();
         this.addPropertyOverrideByMethod(
            var3,
            var2,
            var4,
            (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)(
               new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
                  final LazyJavaClassMemberScope this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     return this.this$0.searchMethodsByNameWithoutBuiltinMagic(var1);
                  }
               }
            )
         );
         this.addPropertyOverrideByMethod(
            SetsKt.minus(var3, var4),
            var5,
            null,
            (Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>>)(
               new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
                  final LazyJavaClassMemberScope this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                     Intrinsics.checkNotNullParameter(var1, "it");
                     return this.this$0.searchMethodsInSupertypesWithoutBuiltinMagic(var1);
                  }
               }
            )
         );
         Collection var6 = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(
            var1,
            SetsKt.plus(var3, var5),
            var2,
            this.getOwnerDescriptor(),
            this.getC().getComponents().getErrorReporter(),
            this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil()
         );
         Intrinsics.checkNotNullExpressionValue(
            var6,
            "resolveOverridesForNonStaticMembers(\n                name,\n                propertiesFromSupertypes + propertiesOverridesFromSuperTypes,\n                result,\n                ownerDescriptor,\n                c.components.errorReporter,\n                c.components.kotlinTypeChecker.overridingUtil\n            )"
         );
         var2.addAll(var6);
      }
   }

   @Override
   protected Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      if (this.jClass.isAnnotationType()) {
         return this.getFunctionNames();
      } else {
         LinkedHashSet var4 = new LinkedHashSet<>(this.getDeclaredMemberIndex().invoke().getFieldNames());
         Collection var5 = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
         Intrinsics.checkNotNullExpressionValue(var5, "ownerDescriptor.typeConstructor.supertypes");
         Iterator var6 = var5.iterator();

         while (var6.hasNext()) {
            Iterable var3 = ((KotlinType)var6.next()).getMemberScope().getVariableNames();
            CollectionsKt.addAll(var4, var3);
         }

         return var4;
      }
   }

   public final NotNullLazyValue<List<ClassConstructorDescriptor>> getConstructors$descriptors_jvm() {
      return this.constructors;
   }

   @Override
   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      LazyJavaClassMemberScope var3 = (LazyJavaClassMemberScope)this.getMainScope();
      ClassDescriptorBase var5 = null;
      if (var3 != null) {
         MemoizedFunctionToNullable var6 = var3.nestedClasses;
         if (var6 != null) {
            var5 = (ClassDescriptorBase)var6.invoke(var1);
         }
      }

      ClassifierDescriptor var4;
      if (var5 == null) {
         var4 = this.nestedClasses.invoke(var1);
      } else {
         var4 = var5;
      }

      return var4;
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
   protected ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return DescriptorUtils.getDispatchReceiverParameterIfNeeded(this.getOwnerDescriptor());
   }

   protected ClassDescriptor getOwnerDescriptor() {
      return this.ownerDescriptor;
   }

   @Override
   protected boolean isVisibleAsFunction(JavaMethodDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return this.jClass.isAnnotationType() ? false : this.isVisibleAsFunctionInCurrentClass(var1);
   }

   @Override
   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      kotlin.reflect.jvm.internal.impl.incremental.UtilsKt.record(this.getC().getComponents().getLookupTracker(), var2, this.getOwnerDescriptor(), var1);
   }

   @Override
   protected LazyJavaScope.MethodSignatureData resolveMethodSignature(
      JavaMethod var1, List<? extends TypeParameterDescriptor> var2, KotlinType var3, List<? extends ValueParameterDescriptor> var4
   ) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Intrinsics.checkNotNullParameter(var2, "methodTypeParameters");
      Intrinsics.checkNotNullParameter(var3, "returnType");
      Intrinsics.checkNotNullParameter(var4, "valueParameters");
      SignaturePropagator.PropagatedSignature var6 = this.getC()
         .getComponents()
         .getSignaturePropagator()
         .resolvePropagatedSignature(var1, this.getOwnerDescriptor(), var3, null, var4, var2);
      Intrinsics.checkNotNullExpressionValue(
         var6,
         "c.components.signaturePropagator.resolvePropagatedSignature(\n            method, ownerDescriptor, returnType, null, valueParameters, methodTypeParameters\n        )"
      );
      KotlinType var8 = var6.getReturnType();
      Intrinsics.checkNotNullExpressionValue(var8, "propagated.returnType");
      KotlinType var7 = var6.getReceiverType();
      List var9 = var6.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var9, "propagated.valueParameters");
      var4 = var6.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "propagated.typeParameters");
      boolean var5 = var6.hasStableParameterNames();
      List var11 = var6.getErrors();
      Intrinsics.checkNotNullExpressionValue(var11, "propagated.errors");
      return new LazyJavaScope.MethodSignatureData(var8, var7, var9, var4, var5, var11);
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("Lazy Java member scope for ", this.jClass.getFqName());
   }
}
