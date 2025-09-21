package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class AbstractTypeAliasDescriptor extends DeclarationDescriptorNonRootImpl implements TypeAliasDescriptor {
   private List<? extends TypeParameterDescriptor> declaredTypeParametersImpl;
   private final <unrepresentable> typeConstructor;
   private final DescriptorVisibility visibilityImpl;

   public AbstractTypeAliasDescriptor(DeclarationDescriptor var1, Annotations var2, Name var3, SourceElement var4, DescriptorVisibility var5) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "name");
      Intrinsics.checkNotNullParameter(var4, "sourceElement");
      Intrinsics.checkNotNullParameter(var5, "visibilityImpl");
      super(var1, var2, var3, var4);
      this.visibilityImpl = var5;
      this.typeConstructor = new TypeConstructor(this) {
         final AbstractTypeAliasDescriptor this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public KotlinBuiltIns getBuiltIns() {
            return DescriptorUtilsKt.getBuiltIns(this.getDeclarationDescriptor());
         }

         public TypeAliasDescriptor getDeclarationDescriptor() {
            return this.this$0;
         }

         @Override
         public List<TypeParameterDescriptor> getParameters() {
            return this.this$0.getTypeConstructorTypeParameters();
         }

         @Override
         public Collection<KotlinType> getSupertypes() {
            Collection var1 = this.getDeclarationDescriptor().getUnderlyingType().getConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var1, "declarationDescriptor.underlyingType.constructor.supertypes");
            return var1;
         }

         @Override
         public boolean isDenotable() {
            return true;
         }

         @Override
         public TypeConstructor refine(KotlinTypeRefiner var1) {
            Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
            return this;
         }

         @Override
         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("[typealias ");
            var1.append(this.getDeclarationDescriptor().getName().asString());
            var1.append(']');
            return var1.toString();
         }
      };
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return (R)var1.visitTypeAliasDescriptor(this, var2);
   }

   protected final SimpleType computeDefaultType() {
      ClassifierDescriptor var3 = this;
      ClassDescriptor var1 = this.getClassDescriptor();
      MemberScope var4;
      if (var1 == null) {
         var4 = null;
      } else {
         var4 = var1.getUnsubstitutedMemberScope();
      }

      MemberScope var2 = var4;
      if (var4 == null) {
         var2 = MemberScope.Empty.INSTANCE;
      }

      SimpleType var5 = TypeUtils.makeUnsubstitutedType(
         var3, var2, (Function1<KotlinTypeRefiner, SimpleType>)(new Function1<KotlinTypeRefiner, SimpleType>(this) {
            final AbstractTypeAliasDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public final SimpleType invoke(KotlinTypeRefiner var1) {
               ClassifierDescriptor var2 = var1.refineDescriptor(this.this$0);
               SimpleType var3;
               if (var2 == null) {
                  var3 = null;
               } else {
                  var3 = var2.getDefaultType();
               }

               return var3;
            }
         })
      );
      Intrinsics.checkNotNullExpressionValue(
         var5,
         "@OptIn(TypeRefinement::class)\n    protected fun computeDefaultType(): SimpleType =\n        TypeUtils.makeUnsubstitutedType(this, classDescriptor?.unsubstitutedMemberScope ?: MemberScope.Empty) { kotlinTypeRefiner ->\n            kotlinTypeRefiner.refineDescriptor(this)?.defaultType\n        }"
      );
      return var5;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = this.declaredTypeParametersImpl;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("declaredTypeParametersImpl");
         throw null;
      }
   }

   @Override
   public Modality getModality() {
      return Modality.FINAL;
   }

   public TypeAliasDescriptor getOriginal() {
      return (TypeAliasDescriptor)super.getOriginal();
   }

   protected abstract StorageManager getStorageManager();

   public final Collection<TypeAliasConstructorDescriptor> getTypeAliasConstructors() {
      ClassDescriptor var1 = this.getClassDescriptor();
      if (var1 == null) {
         return CollectionsKt.emptyList();
      } else {
         Collection var7 = var1.getConstructors();
         Intrinsics.checkNotNullExpressionValue(var7, "classDescriptor.constructors");
         Iterable var2 = var7;
         Collection var8 = new ArrayList();

         for (ClassConstructorDescriptor var4 : var2) {
            TypeAliasConstructorDescriptorImpl.Companion var5 = TypeAliasConstructorDescriptorImpl.Companion;
            StorageManager var3 = this.getStorageManager();
            TypeAliasDescriptor var6 = this;
            Intrinsics.checkNotNullExpressionValue(var4, "it");
            TypeAliasConstructorDescriptor var10 = var5.createIfAvailable(var3, var6, var4);
            if (var10 != null) {
               var8.add(var10);
            }
         }

         return var8;
      }
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      return this.typeConstructor;
   }

   protected abstract List<TypeParameterDescriptor> getTypeConstructorTypeParameters();

   @Override
   public DescriptorVisibility getVisibility() {
      return this.visibilityImpl;
   }

   public final void initialize(List<? extends TypeParameterDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var1, "declaredTypeParameters");
      this.declaredTypeParametersImpl = var1;
   }

   @Override
   public boolean isActual() {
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
   public boolean isInner() {
      return TypeUtils.contains(this.getUnderlyingType(), (Function1<UnwrappedType, Boolean>)(new Function1<UnwrappedType, Boolean>(this) {
         final AbstractTypeAliasDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke(UnwrappedType var1) {
            Intrinsics.checkNotNullExpressionValue(var1, "type");
            boolean var4 = KotlinTypeKt.isError(var1);
            boolean var3 = true;
            if (!var4) {
               AbstractTypeAliasDescriptor var5 = this.this$0;
               ClassifierDescriptor var6 = var1.getConstructor().getDeclarationDescriptor();
               boolean var2;
               if (var6 instanceof TypeParameterDescriptor && !Intrinsics.areEqual(((TypeParameterDescriptor)var6).getContainingDeclaration(), var5)) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  return var3;
               }
            }

            var3 = false;
            return var3;
         }
      }));
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("typealias ", this.getName().asString());
   }
}
