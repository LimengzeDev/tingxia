package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorBase;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class NotFoundClasses {
   private final MemoizedFunctionToNotNull<NotFoundClasses.ClassRequest, ClassDescriptor> classes;
   private final ModuleDescriptor module;
   private final MemoizedFunctionToNotNull<FqName, PackageFragmentDescriptor> packageFragments;
   private final StorageManager storageManager;

   public NotFoundClasses(StorageManager var1, ModuleDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "module");
      super();
      this.storageManager = var1;
      this.module = var2;
      this.packageFragments = var1.createMemoizedFunction(
         (Function1<? super FqName, ? extends PackageFragmentDescriptor>)(new Function1<FqName, PackageFragmentDescriptor>(this) {
            final NotFoundClasses this$0;

            {
               this.this$0 = var1;
            }

            public final PackageFragmentDescriptor invoke(FqName var1) {
               Intrinsics.checkNotNullParameter(var1, "fqName");
               return new EmptyPackageFragmentDescriptor(this.this$0.module, var1);
            }
         })
      );
      this.classes = var1.createMemoizedFunction(
         (Function1<? super NotFoundClasses.ClassRequest, ? extends ClassDescriptor>)(new Function1<NotFoundClasses.ClassRequest, ClassDescriptor>(this) {
            final NotFoundClasses this$0;

            {
               this.this$0 = var1;
            }

            public final ClassDescriptor invoke(NotFoundClasses.ClassRequest var1) {
               Intrinsics.checkNotNullParameter(var1, "$dstr$classId$typeParametersCount");
               ClassId var4 = var1.component1();
               List var5 = var1.component2();
               if (!var4.isLocal()) {
                  ClassId var7 = var4.getOuterClassId();
                  ClassDescriptor var8;
                  if (var7 == null) {
                     var8 = null;
                  } else {
                     var8 = this.this$0.getClass(var7, CollectionsKt.drop(var5, 1));
                  }

                  ClassOrPackageFragmentDescriptor var10;
                  if (var8 == null) {
                     MemoizedFunctionToNotNull var9 = this.this$0.packageFragments;
                     FqName var6 = var4.getPackageFqName();
                     Intrinsics.checkNotNullExpressionValue(var6, "classId.packageFqName");
                     var10 = (ClassOrPackageFragmentDescriptor)var9.invoke(var6);
                  } else {
                     var10 = var8;
                  }

                  boolean var3 = var4.isNestedClass();
                  StorageManager var14 = this.this$0.storageManager;
                  DeclarationDescriptor var11 = var10;
                  Name var12 = var4.getShortClassName();
                  Intrinsics.checkNotNullExpressionValue(var12, "classId.shortClassName");
                  Integer var13 = CollectionsKt.firstOrNull(var5);
                  int var2;
                  if (var13 == null) {
                     var2 = 0;
                  } else {
                     var2 = var13;
                  }

                  return new NotFoundClasses.MockClassDescriptor(var14, var11, var12, var3, var2);
               } else {
                  throw new UnsupportedOperationException(Intrinsics.stringPlus("Unresolved local class: ", var4));
               }
            }
         })
      );
   }

   public final ClassDescriptor getClass(ClassId var1, List<Integer> var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      Intrinsics.checkNotNullParameter(var2, "typeParametersCount");
      return this.classes.invoke(new NotFoundClasses.ClassRequest(var1, var2));
   }

   private static final class ClassRequest {
      private final ClassId classId;
      private final List<Integer> typeParametersCount;

      public ClassRequest(ClassId var1, List<Integer> var2) {
         Intrinsics.checkNotNullParameter(var1, "classId");
         Intrinsics.checkNotNullParameter(var2, "typeParametersCount");
         super();
         this.classId = var1;
         this.typeParametersCount = var2;
      }

      public final ClassId component1() {
         return this.classId;
      }

      public final List<Integer> component2() {
         return this.typeParametersCount;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof NotFoundClasses.ClassRequest)) {
            return false;
         } else {
            var1 = var1;
            return !Intrinsics.areEqual(this.classId, var1.classId) ? false : Intrinsics.areEqual(this.typeParametersCount, var1.typeParametersCount);
         }
      }

      @Override
      public int hashCode() {
         return this.classId.hashCode() * 31 + this.typeParametersCount.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ClassRequest(classId=");
         var1.append(this.classId);
         var1.append(", typeParametersCount=");
         var1.append(this.typeParametersCount);
         var1.append(')');
         return var1.toString();
      }
   }

   public static final class MockClassDescriptor extends ClassDescriptorBase {
      private final List<TypeParameterDescriptor> declaredTypeParameters;
      private final boolean isInner;
      private final ClassTypeConstructorImpl typeConstructor;

      public MockClassDescriptor(StorageManager var1, DeclarationDescriptor var2, Name var3, boolean var4, int var5) {
         Intrinsics.checkNotNullParameter(var1, "storageManager");
         Intrinsics.checkNotNullParameter(var2, "container");
         Intrinsics.checkNotNullParameter(var3, "name");
         super(var1, var2, var3, SourceElement.NO_SOURCE, false);
         this.isInner = var4;
         Iterable var7 = RangesKt.until(0, var5);
         Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));
         Iterator var8 = var7.iterator();

         while (var8.hasNext()) {
            var5 = ((IntIterator)var8).nextInt();
            var6.add(
               TypeParameterDescriptorImpl.createWithDefaultBound(
                  this, Annotations.Companion.getEMPTY(), false, Variance.INVARIANT, Name.identifier(Intrinsics.stringPlus("T", var5)), var5, var1
               )
            );
         }

         this.declaredTypeParameters = (List<TypeParameterDescriptor>)var6;
         this.typeConstructor = new ClassTypeConstructorImpl(
            this, TypeParameterUtilsKt.computeConstructorTypeParameters(this), SetsKt.setOf(DescriptorUtilsKt.getModule(this).getBuiltIns().getAnyType()), var1
         );
      }

      @Override
      public Annotations getAnnotations() {
         return Annotations.Companion.getEMPTY();
      }

      @Override
      public ClassDescriptor getCompanionObjectDescriptor() {
         return null;
      }

      @Override
      public Collection<ClassConstructorDescriptor> getConstructors() {
         return SetsKt.emptySet();
      }

      @Override
      public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
         return this.declaredTypeParameters;
      }

      @Override
      public ClassKind getKind() {
         return ClassKind.CLASS;
      }

      @Override
      public Modality getModality() {
         return Modality.FINAL;
      }

      @Override
      public Collection<ClassDescriptor> getSealedSubclasses() {
         return CollectionsKt.emptyList();
      }

      public MemberScope.Empty getStaticScope() {
         return MemberScope.Empty.INSTANCE;
      }

      public ClassTypeConstructorImpl getTypeConstructor() {
         return this.typeConstructor;
      }

      protected MemberScope.Empty getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
         return MemberScope.Empty.INSTANCE;
      }

      @Override
      public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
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
         return this.isInner;
      }

      @Override
      public boolean isValue() {
         return false;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("class ");
         var1.append(this.getName());
         var1.append(" (not found)");
         return var1.toString();
      }
   }
}
