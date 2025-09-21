package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor {
   static final boolean $assertionsDisabled = false;
   protected final NotNullLazyValue<SimpleType> defaultType;
   private final Name name;
   private final NotNullLazyValue<ReceiverParameterDescriptor> thisAsReceiverParameter;
   private final NotNullLazyValue<MemberScope> unsubstitutedInnerClassesScope;

   public AbstractClassDescriptor(StorageManager var1, Name var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super();
      this.name = var2;
      this.defaultType = var1.createLazyValue(
         new Function0<SimpleType>(this) {
            final AbstractClassDescriptor this$0;

            {
               this.this$0 = var1;
            }

            public SimpleType invoke() {
               AbstractClassDescriptor var1 = this.this$0;
               return TypeUtils.makeUnsubstitutedType(
                  var1,
                  var1.getUnsubstitutedMemberScope(),
                  new Function1<KotlinTypeRefiner, SimpleType>(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public SimpleType invoke(KotlinTypeRefiner var1) {
                        ClassifierDescriptor var2 = var1.refineDescriptor(this.this$1.this$0);
                        if (var2 == null) {
                           return this.this$1.this$0.defaultType.invoke();
                        } else if (var2 instanceof TypeAliasDescriptor) {
                           return KotlinTypeFactory.computeExpandedType(
                              (TypeAliasDescriptor)var2, TypeUtils.getDefaultTypeProjections(var2.getTypeConstructor().getParameters())
                           );
                        } else {
                           return var2 instanceof ModuleAwareClassDescriptor
                              ? TypeUtils.makeUnsubstitutedType(
                                 var2.getTypeConstructor().refine(var1), ((ModuleAwareClassDescriptor)var2).getUnsubstitutedMemberScope(var1), this
                              )
                              : var2.getDefaultType();
                        }
                     }
                  }
               );
            }
         }
      );
      this.unsubstitutedInnerClassesScope = var1.createLazyValue(new Function0<MemberScope>(this) {
         final AbstractClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public MemberScope invoke() {
            return new InnerClassesScopeWrapper(this.this$0.getUnsubstitutedMemberScope());
         }
      });
      this.thisAsReceiverParameter = var1.createLazyValue(new Function0<ReceiverParameterDescriptor>(this) {
         final AbstractClassDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public ReceiverParameterDescriptor invoke() {
            return new LazyClassReceiverParameterDescriptor(this.this$0);
         }
      });
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitClassDescriptor(this, var2);
   }

   @Override
   public SimpleType getDefaultType() {
      SimpleType var1 = this.defaultType.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   @Override
   public MemberScope getMemberScope(TypeSubstitution var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      MemberScope var2 = this.getMemberScope(var1, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      return var2;
   }

   @Override
   public MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      if (var2 == null) {
         $$$reportNull$$$0(10);
      }

      if (var1.isEmpty()) {
         MemberScope var4 = this.getUnsubstitutedMemberScope(var2);
         if (var4 == null) {
            $$$reportNull$$$0(11);
         }

         return var4;
      } else {
         TypeSubstitutor var3 = TypeSubstitutor.create(var1);
         return new SubstitutingScope(this.getUnsubstitutedMemberScope(var2), var3);
      }
   }

   @Override
   public Name getName() {
      Name var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getOriginal() {
      return this;
   }

   @Override
   public ReceiverParameterDescriptor getThisAsReceiverParameter() {
      ReceiverParameterDescriptor var1 = this.thisAsReceiverParameter.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedInnerClassesScope() {
      MemberScope var1 = this.unsubstitutedInnerClassesScope.invoke();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedMemberScope() {
      MemberScope var1 = this.getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   public ClassDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return (ClassDescriptor)(var1.isEmpty() ? this : new LazySubstitutingClassDescriptor(this, var1));
   }
}
