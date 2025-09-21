package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class AbstractTypeParameterDescriptor extends DeclarationDescriptorNonRootImpl implements TypeParameterDescriptor {
   private final NotNullLazyValue<SimpleType> defaultType;
   private final int index;
   private final boolean reified;
   private final StorageManager storageManager;
   private final NotNullLazyValue<TypeConstructor> typeConstructor;
   private final Variance variance;

   protected AbstractTypeParameterDescriptor(
      StorageManager var1,
      DeclarationDescriptor var2,
      Annotations var3,
      Name var4,
      Variance var5,
      boolean var6,
      int var7,
      SourceElement var8,
      SupertypeLoopChecker var9
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var8 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var2, var3, var4, var8);
      this.variance = var5;
      this.reified = var6;
      this.index = var7;
      this.typeConstructor = var1.createLazyValue(new Function0<TypeConstructor>(this, var1, var9) {
         final AbstractTypeParameterDescriptor this$0;
         final StorageManager val$storageManager;
         final SupertypeLoopChecker val$supertypeLoopChecker;

         {
            this.this$0 = var1;
            this.val$storageManager = var2;
            this.val$supertypeLoopChecker = var3;
         }

         public TypeConstructor invoke() {
            return this.this$0.new TypeParameterTypeConstructor(this.this$0, this.val$storageManager, this.val$supertypeLoopChecker);
         }
      });
      this.defaultType = var1.createLazyValue(
         new Function0<SimpleType>(this, var4) {
            final AbstractTypeParameterDescriptor this$0;
            final Name val$name;

            {
               this.this$0 = var1;
               this.val$name = var2;
            }

            public SimpleType invoke() {
               return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(
                  Annotations.Companion.getEMPTY(),
                  this.this$0.getTypeConstructor(),
                  Collections.emptyList(),
                  false,
                  new LazyScopeAdapter(new Function0<MemberScope>(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public MemberScope invoke() {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("Scope for type parameter ");
                        var1.append(this.this$1.val$name.asString());
                        return TypeIntersectionScope.create(var1.toString(), this.this$1.this$0.getUpperBounds());
                     }
                  })
               );
            }
         }
      );
      this.storageManager = var1;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitTypeParameterDescriptor(this, var2);
   }

   @Override
   public SimpleType getDefaultType() {
      SimpleType var1 = this.defaultType.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   @Override
   public int getIndex() {
      return this.index;
   }

   @Override
   public TypeParameterDescriptor getOriginal() {
      TypeParameterDescriptor var1 = (TypeParameterDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   @Override
   public StorageManager getStorageManager() {
      StorageManager var1 = this.storageManager;
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return var1;
   }

   @Override
   public final TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   @Override
   public List<KotlinType> getUpperBounds() {
      List var1 = ((AbstractTypeParameterDescriptor.TypeParameterTypeConstructor)this.getTypeConstructor()).getSupertypes();
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   @Override
   public Variance getVariance() {
      Variance var1 = this.variance;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   @Override
   public boolean isCapturedFromOuterDeclaration() {
      return false;
   }

   @Override
   public boolean isReified() {
      return this.reified;
   }

   protected List<KotlinType> processBoundsWithoutCycles(List<KotlinType> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   protected abstract void reportSupertypeLoopError(KotlinType var1);

   protected abstract List<KotlinType> resolveUpperBounds();

   private class TypeParameterTypeConstructor extends AbstractTypeConstructor {
      private final SupertypeLoopChecker supertypeLoopChecker;
      final AbstractTypeParameterDescriptor this$0;

      public TypeParameterTypeConstructor(AbstractTypeParameterDescriptor var1, StorageManager var2, SupertypeLoopChecker var3) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         this.this$0 = var1;
         super(var2);
         this.supertypeLoopChecker = var3;
      }

      @Override
      protected Collection<KotlinType> computeSupertypes() {
         List var1 = this.this$0.resolveUpperBounds();
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }

      @Override
      protected KotlinType defaultSupertypeIfEmpty() {
         return ErrorUtils.createErrorType("Cyclic upper bounds");
      }

      @Override
      public KotlinBuiltIns getBuiltIns() {
         KotlinBuiltIns var1 = DescriptorUtilsKt.getBuiltIns(this.this$0);
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return var1;
      }

      @Override
      public ClassifierDescriptor getDeclarationDescriptor() {
         AbstractTypeParameterDescriptor var1 = this.this$0;
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return var1;
      }

      @Override
      public List<TypeParameterDescriptor> getParameters() {
         List var1 = Collections.emptyList();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      }

      @Override
      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         SupertypeLoopChecker var1 = this.supertypeLoopChecker;
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      @Override
      public boolean isDenotable() {
         return true;
      }

      @Override
      protected boolean isSameClassifier(ClassifierDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         boolean var3 = var1 instanceof TypeParameterDescriptor;
         boolean var2 = true;
         if (!var3 || !DescriptorEquivalenceForOverrides.INSTANCE.areTypeParametersEquivalent(this.this$0, (TypeParameterDescriptor)var1, true)) {
            var2 = false;
         }

         return var2;
      }

      @Override
      protected List<KotlinType> processSupertypesWithoutCycles(List<KotlinType> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         var1 = this.this$0.processBoundsWithoutCycles(var1);
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         return var1;
      }

      @Override
      protected void reportSupertypeLoopError(KotlinType var1) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         this.this$0.reportSupertypeLoopError(var1);
      }

      @Override
      public String toString() {
         return this.this$0.getName().toString();
      }
   }
}
