package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public abstract class LazyJavaScope extends MemberScopeImpl {
   static final KProperty<Object>[] $$delegatedProperties;
   private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
   private final LazyJavaResolverContext c;
   private final NotNullLazyValue classNamesLazy$delegate;
   private final MemoizedFunctionToNullable<Name, PropertyDescriptor> declaredField;
   private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> declaredFunctions;
   private final NotNullLazyValue<DeclaredMemberIndex> declaredMemberIndex;
   private final NotNullLazyValue functionNamesLazy$delegate;
   private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
   private final LazyJavaScope mainScope;
   private final MemoizedFunctionToNotNull<Name, List<PropertyDescriptor>> properties;
   private final NotNullLazyValue propertyNamesLazy$delegate;

   static {
      Class<LazyJavaScope> var0 = LazyJavaScope.class;
      $$delegatedProperties = new KProperty[]{
         Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")),
         Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")),
         Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(var0), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))
      };
   }

   public LazyJavaScope(LazyJavaResolverContext var1, LazyJavaScope var2) {
      Intrinsics.checkNotNullParameter(var1, "c");
      super();
      this.c = var1;
      this.mainScope = var2;
      this.allDescriptors = var1.getStorageManager()
         .createRecursionTolerantLazyValue(
            (Function0<? extends List<DeclarationDescriptor>>)(new Function0<Collection<? extends DeclarationDescriptor>>(this) {
               final LazyJavaScope this$0;

               {
                  this.this$0 = var1;
               }

               public final Collection<DeclarationDescriptor> invoke() {
                  return this.this$0.computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER());
               }
            }), CollectionsKt.emptyList()
         );
      this.declaredMemberIndex = var1.getStorageManager().createLazyValue((Function0<? extends DeclaredMemberIndex>)(new Function0<DeclaredMemberIndex>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final DeclaredMemberIndex invoke() {
            return this.this$0.computeMemberIndex();
         }
      }));
      this.declaredFunctions = var1.getStorageManager()
         .createMemoizedFunction(
            (Function1<? super Name, ? extends Collection<SimpleFunctionDescriptor>>)(
               new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
                  final LazyJavaScope this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                     Intrinsics.checkNotNullParameter(var1, "name");
                     if (this.this$0.getMainScope() != null) {
                        return this.this$0.getMainScope().declaredFunctions.invoke(var1);
                     } else {
                        List var2 = new ArrayList();

                        for (JavaMethod var4 : this.this$0.getDeclaredMemberIndex().invoke().findMethodsByName(var1)) {
                           JavaMethodDescriptor var3 = this.this$0.resolveMethodToFunctionDescriptor(var4);
                           if (this.this$0.isVisibleAsFunction(var3)) {
                              this.this$0.getC().getComponents().getJavaResolverCache().recordMethod(var4, var3);
                              var2.add(var3);
                           }
                        }

                        LazyJavaScope var7 = this.this$0;
                        Collection var6 = var2;
                        var7.computeImplicitlyDeclaredFunctions(var6, var1);
                        return var6;
                     }
                  }
               }
            )
         );
      this.declaredField = var1.getStorageManager()
         .createMemoizedFunctionWithNullableValues((Function1<? super Name, ? extends PropertyDescriptor>)(new Function1<Name, PropertyDescriptor>(this) {
            final LazyJavaScope this$0;

            {
               this.this$0 = var1;
            }

            public final PropertyDescriptor invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "name");
               if (this.this$0.getMainScope() != null) {
                  return this.this$0.getMainScope().declaredField.invoke(var1);
               } else {
                  JavaField var2 = this.this$0.getDeclaredMemberIndex().invoke().findFieldByName(var1);
                  PropertyDescriptor var3;
                  if (var2 != null && !var2.isEnumEntry()) {
                     var3 = this.this$0.resolveProperty(var2);
                  } else {
                     var3 = null;
                  }

                  return var3;
               }
            }
         }));
      this.functions = var1.getStorageManager()
         .createMemoizedFunction(
            (Function1<? super Name, ? extends Collection<SimpleFunctionDescriptor>>)(
               new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>(this) {
                  final LazyJavaScope this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Collection<SimpleFunctionDescriptor> invoke(Name var1) {
                     Intrinsics.checkNotNullParameter(var1, "name");
                     LinkedHashSet var3 = new LinkedHashSet<>(this.this$0.declaredFunctions.invoke(var1));
                     this.this$0.retainMostSpecificMethods(var3);
                     LazyJavaScope var2 = this.this$0;
                     Collection var4 = var3;
                     var2.computeNonDeclaredFunctions(var4, var1);
                     return CollectionsKt.toList(this.this$0.getC().getComponents().getSignatureEnhancement().enhanceSignatures(this.this$0.getC(), var4));
                  }
               }
            )
         );
      this.functionNamesLazy$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return this.this$0.computeFunctionNames(DescriptorKindFilter.FUNCTIONS, null);
         }
      }));
      this.propertyNamesLazy$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return this.this$0.computePropertyNames(DescriptorKindFilter.VARIABLES, null);
         }
      }));
      this.classNamesLazy$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<Set<? extends Name>>(this) {
         final LazyJavaScope this$0;

         {
            this.this$0 = var1;
         }

         public final Set<Name> invoke() {
            return this.this$0.computeClassNames(DescriptorKindFilter.CLASSIFIERS, null);
         }
      }));
      this.properties = var1.getStorageManager()
         .createMemoizedFunction((Function1<? super Name, ? extends List<PropertyDescriptor>>)(new Function1<Name, List<? extends PropertyDescriptor>>(this) {
            final LazyJavaScope this$0;

            {
               this.this$0 = var1;
            }

            public final List<PropertyDescriptor> invoke(Name var1) {
               Intrinsics.checkNotNullParameter(var1, "name");
               ArrayList var3 = new ArrayList();
               Collection var2 = var3;
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var2, this.this$0.declaredField.invoke(var1));
               this.this$0.computeNonDeclaredProperties(var1, var2);
               List var4;
               if (DescriptorUtils.isAnnotationClass(this.this$0.getOwnerDescriptor())) {
                  var4 = CollectionsKt.toList(var3);
               } else {
                  var4 = CollectionsKt.toList(this.this$0.getC().getComponents().getSignatureEnhancement().enhanceSignatures(this.this$0.getC(), var2));
               }

               return var4;
            }
         }));
   }

   private final PropertyDescriptorImpl createPropertyDescriptor(JavaField var1) {
      boolean var2 = var1.isFinal();
      Annotations var3 = LazyJavaAnnotationsKt.resolveAnnotations(this.c, var1);
      JavaPropertyDescriptor var4 = JavaPropertyDescriptor.create(
         this.getOwnerDescriptor(),
         var3,
         Modality.FINAL,
         UtilsKt.toDescriptorVisibility(var1.getVisibility()),
         var2 ^ true,
         var1.getName(),
         this.c.getComponents().getSourceElementFactory().source(var1),
         this.isFinalStatic(var1)
      );
      Intrinsics.checkNotNullExpressionValue(
         var4,
         "create(\n            ownerDescriptor, annotations, Modality.FINAL, field.visibility.toDescriptorVisibility(), isVar, field.name,\n            c.components.sourceElementFactory.source(field), /* isConst = */ field.isFinalStatic\n        )"
      );
      return var4;
   }

   private final Set<Name> getClassNamesLazy() {
      return StorageKt.getValue(this.classNamesLazy$delegate, this, $$delegatedProperties[2]);
   }

   private final Set<Name> getFunctionNamesLazy() {
      return StorageKt.getValue(this.functionNamesLazy$delegate, this, $$delegatedProperties[0]);
   }

   private final Set<Name> getPropertyNamesLazy() {
      return StorageKt.getValue(this.propertyNamesLazy$delegate, this, $$delegatedProperties[1]);
   }

   private final KotlinType getPropertyType(JavaField var1) {
      boolean var2;
      KotlinType var8;
      label19: {
         JavaTypeResolver var4 = this.c.getTypeResolver();
         JavaType var5 = var1.getType();
         TypeUsage var6 = TypeUsage.COMMON;
         boolean var3 = false;
         var8 = var4.transformJavaType(var5, JavaTypeResolverKt.toAttributes$default(var6, false, null, 3, null));
         if (!KotlinBuiltIns.isPrimitiveType(var8)) {
            var2 = var3;
            if (!KotlinBuiltIns.isString(var8)) {
               break label19;
            }
         }

         var2 = var3;
         if (this.isFinalStatic(var1)) {
            var2 = var3;
            if (var1.getHasConstantNotNullInitializer()) {
               var2 = true;
            }
         }
      }

      if (var2) {
         KotlinType var7 = TypeUtils.makeNotNullable(var8);
         Intrinsics.checkNotNullExpressionValue(var7, "makeNotNullable(propertyType)");
         return var7;
      } else {
         return var8;
      }
   }

   private final boolean isFinalStatic(JavaField var1) {
      boolean var2;
      if (var1.isFinal() && var1.isStatic()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final PropertyDescriptor resolveProperty(JavaField var1) {
      PropertyDescriptorImpl var3 = this.createPropertyDescriptor(var1);
      var3.initialize(null, null, null, null);
      var3.setType(this.getPropertyType(var1), CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null);
      if (DescriptorUtils.shouldRecordInitializerForProperty(var3, var3.getType())) {
         var3.setCompileTimeInitializer(
            this.c.getStorageManager().createNullableLazyValue((Function0<? extends ConstantValue<?>>)(new Function0<ConstantValue<?>>(this, var1, var3) {
               final JavaField $field;
               final PropertyDescriptorImpl $propertyDescriptor;
               final LazyJavaScope this$0;

               {
                  this.this$0 = var1;
                  this.$field = var2;
                  this.$propertyDescriptor = var3;
               }

               public final ConstantValue<?> invoke() {
                  return this.this$0.getC().getComponents().getJavaPropertyInitializerEvaluator().getInitializerConstant(this.$field, this.$propertyDescriptor);
               }
            }))
         );
      }

      JavaResolverCache var2 = this.c.getComponents().getJavaResolverCache();
      PropertyDescriptor var4 = var3;
      var2.recordField(var1, var4);
      return var4;
   }

   private final void retainMostSpecificMethods(Set<SimpleFunctionDescriptor> var1) {
      Iterable var2 = var1;
      Map var4 = new LinkedHashMap();

      for (Object var6 : var2) {
         String var5 = MethodSignatureMappingKt.computeJvmDescriptor$default((SimpleFunctionDescriptor)var6, false, false, 2, null);
         Object var3 = var4.get(var5);
         var2 = (Iterable)var3;
         if (var3 == null) {
            var2 = new ArrayList();
            var4.put(var5, var2);
         }

         ((List)var2).add(var6);
      }

      for (List var10 : var4.values()) {
         if (var10.size() != 1) {
            Collection var12 = var10;
            Collection var11 = OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(var12, <unrepresentable>.INSTANCE);
            var1.removeAll(var12);
            var1.addAll(var11);
         }
      }
   }

   protected abstract Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   protected final List<DeclarationDescriptor> computeDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      NoLookupLocation var4 = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
      LinkedHashSet var3 = new LinkedHashSet();
      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
         for (Name var5 : this.computeClassNames(var1, var2)) {
            if ((Boolean)var2.invoke(var5)) {
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var3, this.getContributedClassifier(var5, var4));
            }
         }
      }

      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK()) && !var1.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
         for (Name var10 : this.computeFunctionNames(var1, var2)) {
            if ((Boolean)var2.invoke(var10)) {
               var3.addAll(this.getContributedFunctions(var10, var4));
            }
         }
      }

      if (var1.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK()) && !var1.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
         for (Name var9 : this.computePropertyNames(var1, var2)) {
            if ((Boolean)var2.invoke(var9)) {
               var3.addAll(this.getContributedVariables(var9, var4));
            }
         }
      }

      return CollectionsKt.toList(var3);
   }

   protected abstract Set<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   protected void computeImplicitlyDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
   }

   protected abstract DeclaredMemberIndex computeMemberIndex();

   protected final KotlinType computeMethodReturnType(JavaMethod var1, LazyJavaResolverContext var2) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Intrinsics.checkNotNullParameter(var2, "c");
      boolean var3 = var1.getContainingClass().isAnnotationType();
      JavaTypeAttributes var4 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, var3, null, 2, null);
      return var2.getTypeResolver().transformJavaType(var1.getReturnType(), var4);
   }

   protected abstract void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2);

   protected abstract void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2);

   protected abstract Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   protected final NotNullLazyValue<Collection<DeclarationDescriptor>> getAllDescriptors() {
      return this.allDescriptors;
   }

   protected final LazyJavaResolverContext getC() {
      return this.c;
   }

   @Override
   public Set<Name> getClassifierNames() {
      return this.getClassNamesLazy();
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
      return (Collection<SimpleFunctionDescriptor>)(!this.getFunctionNames().contains(var1) ? CollectionsKt.emptyList() : this.functions.invoke(var1));
   }

   @Override
   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return !this.getVariableNames().contains(var1) ? CollectionsKt.emptyList() : this.properties.invoke(var1);
   }

   protected final NotNullLazyValue<DeclaredMemberIndex> getDeclaredMemberIndex() {
      return this.declaredMemberIndex;
   }

   protected abstract ReceiverParameterDescriptor getDispatchReceiverParameter();

   @Override
   public Set<Name> getFunctionNames() {
      return this.getFunctionNamesLazy();
   }

   protected final LazyJavaScope getMainScope() {
      return this.mainScope;
   }

   protected abstract DeclarationDescriptor getOwnerDescriptor();

   @Override
   public Set<Name> getVariableNames() {
      return this.getPropertyNamesLazy();
   }

   protected boolean isVisibleAsFunction(JavaMethodDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return true;
   }

   protected abstract LazyJavaScope.MethodSignatureData resolveMethodSignature(
      JavaMethod var1, List<? extends TypeParameterDescriptor> var2, KotlinType var3, List<? extends ValueParameterDescriptor> var4
   );

   protected final JavaMethodDescriptor resolveMethodToFunctionDescriptor(JavaMethod var1) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Annotations var4 = LazyJavaAnnotationsKt.resolveAnnotations(this.c, var1);
      DeclarationDescriptor var6 = this.getOwnerDescriptor();
      Name var5 = var1.getName();
      SourceElement var3 = this.c.getComponents().getSourceElementFactory().source(var1);
      boolean var2;
      if (this.declaredMemberIndex.invoke().findRecordComponentByName(var1.getName()) != null && var1.getValueParameters().isEmpty()) {
         var2 = true;
      } else {
         var2 = false;
      }

      JavaMethodDescriptor var20 = JavaMethodDescriptor.createJavaMethod(var6, var4, var5, var3, var2);
      Intrinsics.checkNotNullExpressionValue(
         var20,
         "createJavaMethod(\n            ownerDescriptor, annotations, method.name, c.components.sourceElementFactory.source(method),\n            declaredMemberIndex().findRecordComponentByName(method.name) != null && method.valueParameters.isEmpty()\n        )"
      );
      LazyJavaResolverContext var19 = ContextKt.childForMethod$default(this.c, var20, var1, 0, 4, null);
      Iterable var21 = var1.getTypeParameters();
      Collection var15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var21, 10));

      for (JavaTypeParameter var7 : var21) {
         TypeParameterDescriptor var24 = var19.getTypeParameterResolver().resolveTypeParameter(var7);
         Intrinsics.checkNotNull(var24);
         var15.add(var24);
      }

      List var16 = (List)var15;
      LazyJavaScope.ResolvedValueParameters var23 = this.resolveValueParameters(var19, var20, var1.getValueParameters());
      LazyJavaScope.MethodSignatureData var25 = this.resolveMethodSignature(var1, var16, this.computeMethodReturnType(var1, var19), var23.getDescriptors());
      KotlinType var17 = var25.getReceiverType();
      ReceiverParameterDescriptor var18;
      if (var17 == null) {
         var18 = null;
      } else {
         var18 = DescriptorFactory.createExtensionReceiverParameterForCallable(var20, var17, Annotations.Companion.getEMPTY());
      }

      ReceiverParameterDescriptor var10 = this.getDispatchReceiverParameter();
      List var8 = var25.getTypeParameters();
      List var9 = var25.getValueParameters();
      KotlinType var11 = var25.getReturnType();
      Modality var12 = Modality.Companion.convertFromFlags(false, var1.isAbstract(), var1.isFinal() ^ true);
      DescriptorVisibility var13 = UtilsKt.toDescriptorVisibility(var1.getVisibility());
      Map var14;
      if (var25.getReceiverType() != null) {
         var14 = MapsKt.mapOf(TuplesKt.to(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER, CollectionsKt.first(var23.getDescriptors())));
      } else {
         var14 = MapsKt.emptyMap();
      }

      var20.initialize(var18, var10, var8, var9, var11, var12, var13, var14);
      var20.setParameterNamesStatus(var25.getHasStableParameterNames(), var23.getHasSynthesizedNames());
      if (var25.getErrors().isEmpty() ^ true) {
         var19.getComponents().getSignaturePropagator().reportSignatureErrors(var20, var25.getErrors());
      }

      return var20;
   }

   protected final LazyJavaScope.ResolvedValueParameters resolveValueParameters(
      LazyJavaResolverContext var1, FunctionDescriptor var2, List<? extends JavaValueParameter> var3
   ) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "function");
      Intrinsics.checkNotNullParameter(var3, "jValueParameters");
      Iterable var7 = CollectionsKt.withIndex(var3);
      Collection var9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));
      Iterator var10 = var7.iterator();
      boolean var5 = false;

      while (var10.hasNext()) {
         IndexedValue var15 = (IndexedValue)var10.next();
         int var4 = var15.component1();
         JavaValueParameter var12 = (JavaValueParameter)var15.component2();
         Annotations var11 = LazyJavaAnnotationsKt.resolveAnnotations(var1, var12);
         TypeUsage var8 = TypeUsage.COMMON;
         JavaArrayType var16 = null;
         JavaTypeAttributes var20 = JavaTypeResolverKt.toAttributes$default(var8, false, null, 3, null);
         Pair var18;
         if (var12.isVararg()) {
            JavaType var13 = var12.getType();
            if (var13 instanceof JavaArrayType) {
               var16 = (JavaArrayType)var13;
            }

            if (var16 == null) {
               throw new AssertionError(Intrinsics.stringPlus("Vararg parameter should be an array: ", var12));
            }

            KotlinType var17 = var1.getTypeResolver().transformArrayType(var16, var20, true);
            var18 = TuplesKt.to(var17, var1.getModule().getBuiltIns().getArrayElementType(var17));
         } else {
            var18 = TuplesKt.to(var1.getTypeResolver().transformJavaType(var12.getType(), var20), null);
         }

         KotlinType var22 = (KotlinType)var18.component1();
         KotlinType var14 = (KotlinType)var18.component2();
         boolean var6;
         Name var19;
         if (Intrinsics.areEqual(var2.getName().asString(), "equals")
            && var3.size() == 1
            && Intrinsics.areEqual(var1.getModule().getBuiltIns().getNullableAnyType(), var22)) {
            var19 = Name.identifier("other");
            var6 = var5;
         } else {
            Name var21 = var12.getName();
            if (var21 == null) {
               var5 = true;
            }

            var6 = var5;
            var19 = var21;
            if (var21 == null) {
               var19 = Name.identifier(Intrinsics.stringPlus("p", var4));
               Intrinsics.checkNotNullExpressionValue(var19, "identifier(\"p$index\")");
               var6 = var5;
            }
         }

         Intrinsics.checkNotNullExpressionValue(
            var19,
            "if (function.name.asString() == \"equals\" &&\n                jValueParameters.size == 1 &&\n                c.module.builtIns.nullableAnyType == outType\n            ) {\n                // This is a hack to prevent numerous warnings on Kotlin classes that inherit Java classes: if you override \"equals\" in such\n                // class without this hack, you'll be warned that in the superclass the name is \"p0\" (regardless of the fact that it's\n                // \"other\" in Any)\n                // TODO: fix Java parameter name loading logic somehow (don't always load \"p0\", \"p1\", etc.)\n                Name.identifier(\"other\")\n            } else {\n                // TODO: parameter names may be drawn from attached sources, which is slow; it's better to make them lazy\n                val javaName = javaParameter.name\n                if (javaName == null) synthesizedNames = true\n                javaName ?: Name.identifier(\"p$index\")\n            }"
         );
         var9.add(
            new ValueParameterDescriptorImpl(
               var2, null, var4, var11, var19, var22, false, false, false, var14, var1.getComponents().getSourceElementFactory().source(var12)
            )
         );
         var5 = var6;
      }

      return new LazyJavaScope.ResolvedValueParameters(CollectionsKt.toList(var9), var5);
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("Lazy scope for ", this.getOwnerDescriptor());
   }

   protected static final class MethodSignatureData {
      private final List<String> errors;
      private final boolean hasStableParameterNames;
      private final KotlinType receiverType;
      private final KotlinType returnType;
      private final List<TypeParameterDescriptor> typeParameters;
      private final List<ValueParameterDescriptor> valueParameters;

      public MethodSignatureData(
         KotlinType var1,
         KotlinType var2,
         List<? extends ValueParameterDescriptor> var3,
         List<? extends TypeParameterDescriptor> var4,
         boolean var5,
         List<String> var6
      ) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var3, "valueParameters");
         Intrinsics.checkNotNullParameter(var4, "typeParameters");
         Intrinsics.checkNotNullParameter(var6, "errors");
         super();
         this.returnType = var1;
         this.receiverType = var2;
         this.valueParameters = var3;
         this.typeParameters = var4;
         this.hasStableParameterNames = var5;
         this.errors = var6;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof LazyJavaScope.MethodSignatureData)) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.areEqual(this.returnType, var1.returnType)) {
               return false;
            } else if (!Intrinsics.areEqual(this.receiverType, var1.receiverType)) {
               return false;
            } else if (!Intrinsics.areEqual(this.valueParameters, var1.valueParameters)) {
               return false;
            } else if (!Intrinsics.areEqual(this.typeParameters, var1.typeParameters)) {
               return false;
            } else {
               return this.hasStableParameterNames != var1.hasStableParameterNames ? false : Intrinsics.areEqual(this.errors, var1.errors);
            }
         }
      }

      public final List<String> getErrors() {
         return this.errors;
      }

      public final boolean getHasStableParameterNames() {
         return this.hasStableParameterNames;
      }

      public final KotlinType getReceiverType() {
         return this.receiverType;
      }

      public final KotlinType getReturnType() {
         return this.returnType;
      }

      public final List<TypeParameterDescriptor> getTypeParameters() {
         return this.typeParameters;
      }

      public final List<ValueParameterDescriptor> getValueParameters() {
         return this.valueParameters;
      }

      @Override
      public int hashCode() {
         int var4 = this.returnType.hashCode();
         KotlinType var7 = this.receiverType;
         int var1;
         if (var7 == null) {
            var1 = 0;
         } else {
            var1 = var7.hashCode();
         }

         int var5 = this.valueParameters.hashCode();
         int var6 = this.typeParameters.hashCode();
         byte var3 = this.hasStableParameterNames;
         byte var2 = var3;
         if (var3 != 0) {
            var2 = 1;
         }

         return ((((var4 * 31 + var1) * 31 + var5) * 31 + var6) * 31 + var2) * 31 + this.errors.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("MethodSignatureData(returnType=");
         var1.append(this.returnType);
         var1.append(", receiverType=");
         var1.append(this.receiverType);
         var1.append(", valueParameters=");
         var1.append(this.valueParameters);
         var1.append(", typeParameters=");
         var1.append(this.typeParameters);
         var1.append(", hasStableParameterNames=");
         var1.append(this.hasStableParameterNames);
         var1.append(", errors=");
         var1.append(this.errors);
         var1.append(')');
         return var1.toString();
      }
   }

   protected static final class ResolvedValueParameters {
      private final List<ValueParameterDescriptor> descriptors;
      private final boolean hasSynthesizedNames;

      public ResolvedValueParameters(List<? extends ValueParameterDescriptor> var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptors");
         super();
         this.descriptors = var1;
         this.hasSynthesizedNames = var2;
      }

      public final List<ValueParameterDescriptor> getDescriptors() {
         return this.descriptors;
      }

      public final boolean getHasSynthesizedNames() {
         return this.hasSynthesizedNames;
      }
   }
}
