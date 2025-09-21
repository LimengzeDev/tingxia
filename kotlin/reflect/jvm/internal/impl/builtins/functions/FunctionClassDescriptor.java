package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class FunctionClassDescriptor extends AbstractClassDescriptor {
   public static final FunctionClassDescriptor.Companion Companion = new FunctionClassDescriptor.Companion(null);
   private static final ClassId functionClassId = new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, Name.identifier("Function"));
   private static final ClassId kFunctionClassId = new ClassId(StandardNames.KOTLIN_REFLECT_FQ_NAME, Name.identifier("KFunction"));
   private final int arity;
   private final PackageFragmentDescriptor containingDeclaration;
   private final FunctionClassKind functionKind;
   private final FunctionClassScope memberScope;
   private final List<TypeParameterDescriptor> parameters;
   private final StorageManager storageManager;
   private final FunctionClassDescriptor.FunctionTypeConstructor typeConstructor;

   public FunctionClassDescriptor(StorageManager var1, PackageFragmentDescriptor var2, FunctionClassKind var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "functionKind");
      super(var1, var3.numberedClassName(var4));
      this.storageManager = var1;
      this.containingDeclaration = var2;
      this.functionKind = var3;
      this.arity = var4;
      this.typeConstructor = new FunctionClassDescriptor.FunctionTypeConstructor(this);
      this.memberScope = new FunctionClassScope(var1, this);
      ArrayList var5 = new ArrayList();
      Iterable var8 = new IntRange(1, var4);
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));
      Iterator var9 = var8.iterator();

      while (var9.hasNext()) {
         var4 = ((IntIterator)var9).nextInt();
         _init_$typeParameter(var5, this, Variance.IN_VARIANCE, Intrinsics.stringPlus("P", var4));
         var6.add(Unit.INSTANCE);
      }

      List var7 = (List)var6;
      _init_$typeParameter(var5, this, Variance.OUT_VARIANCE, "R");
      this.parameters = CollectionsKt.toList(var5);
   }

   private static final void _init_$typeParameter(ArrayList<TypeParameterDescriptor> var0, FunctionClassDescriptor var1, Variance var2, String var3) {
      var0.add(
         TypeParameterDescriptorImpl.createWithDefaultBound(
            var1, Annotations.Companion.getEMPTY(), false, var2, Name.identifier(var3), var0.size(), var1.storageManager
         )
      );
   }

   @Override
   public Annotations getAnnotations() {
      return Annotations.Companion.getEMPTY();
   }

   public final int getArity() {
      return this.arity;
   }

   public Void getCompanionObjectDescriptor() {
      return null;
   }

   public List<ClassConstructorDescriptor> getConstructors() {
      return CollectionsKt.emptyList();
   }

   public PackageFragmentDescriptor getContainingDeclaration() {
      return this.containingDeclaration;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      return this.parameters;
   }

   public final FunctionClassKind getFunctionKind() {
      return this.functionKind;
   }

   @Override
   public ClassKind getKind() {
      return ClassKind.INTERFACE;
   }

   @Override
   public Modality getModality() {
      return Modality.ABSTRACT;
   }

   public List<ClassDescriptor> getSealedSubclasses() {
      return CollectionsKt.emptyList();
   }

   @Override
   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE");
      return var1;
   }

   public MemberScope.Empty getStaticScope() {
      return MemberScope.Empty.INSTANCE;
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      return this.typeConstructor;
   }

   protected FunctionClassScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this.memberScope;
   }

   public Void getUnsubstitutedPrimaryConstructor() {
      return null;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
      Intrinsics.checkNotNullExpressionValue(var1, "PUBLIC");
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
   public boolean isExternal() {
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
      return false;
   }

   @Override
   public boolean isValue() {
      return false;
   }

   @Override
   public String toString() {
      String var1 = this.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var1, "name.asString()");
      return var1;
   }

   public static final class Companion {
      private Companion() {
      }
   }

   private final class FunctionTypeConstructor extends AbstractClassTypeConstructor {
      final FunctionClassDescriptor this$0;

      public FunctionTypeConstructor(FunctionClassDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         this.this$0 = var1;
         super(var1.storageManager);
      }

      @Override
      protected Collection<KotlinType> computeSupertypes() {
         FunctionClassKind var2 = this.this$0.getFunctionKind();
         int var1 = FunctionClassDescriptor.FunctionTypeConstructor.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
         List var8;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var8 = CollectionsKt.listOf(
                     new ClassId[]{
                        FunctionClassDescriptor.kFunctionClassId,
                        new ClassId(
                           StandardNames.COROUTINES_PACKAGE_FQ_NAME_RELEASE, FunctionClassKind.SuspendFunction.numberedClassName(this.this$0.getArity())
                        )
                     }
                  );
               } else {
                  var8 = CollectionsKt.listOf(FunctionClassDescriptor.functionClassId);
               }
            } else {
               var8 = CollectionsKt.listOf(
                  new ClassId[]{
                     FunctionClassDescriptor.kFunctionClassId,
                     new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, FunctionClassKind.Function.numberedClassName(this.this$0.getArity()))
                  }
               );
            }
         } else {
            var8 = CollectionsKt.listOf(FunctionClassDescriptor.functionClassId);
         }

         ModuleDescriptor var3 = this.this$0.containingDeclaration.getContainingDeclaration();
         Iterable var4 = var8;
         Collection var9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));

         for (ClassId var6 : var4) {
            ClassDescriptor var5 = FindClassInModuleKt.findClassAcrossModuleDependencies(var3, var6);
            if (var5 == null) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Built-in class ");
               var10.append(var6);
               var10.append(" not found");
               throw (Throwable)(new IllegalStateException(var10.toString().toString()));
            }

            Iterable var7 = CollectionsKt.takeLast(this.getParameters(), var5.getTypeConstructor().getParameters().size());
            Collection var12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));
            Iterator var14 = var7.iterator();

            while (var14.hasNext()) {
               var12.add(new TypeProjectionImpl(((TypeParameterDescriptor)var14.next()).getDefaultType()));
            }

            List var13 = (List)var12;
            KotlinTypeFactory var15 = KotlinTypeFactory.INSTANCE;
            var9.add(KotlinTypeFactory.simpleNotNullType(Annotations.Companion.getEMPTY(), var5, var13));
         }

         return CollectionsKt.toList(var9);
      }

      public FunctionClassDescriptor getDeclarationDescriptor() {
         return this.this$0;
      }

      @Override
      public List<TypeParameterDescriptor> getParameters() {
         return this.this$0.parameters;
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
         return this.getDeclarationDescriptor().toString();
      }
   }
}
