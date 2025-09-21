package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

public class ErrorSimpleFunctionDescriptorImpl extends SimpleFunctionDescriptorImpl {
   private final ErrorUtils.ErrorScope ownerScope;

   public ErrorSimpleFunctionDescriptorImpl(ClassDescriptor var1, ErrorUtils.ErrorScope var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super(var1, null, Annotations.Companion.getEMPTY(), Name.special("<ERROR FUNCTION>"), CallableMemberDescriptor.Kind.DECLARATION, SourceElement.NO_SOURCE);
      this.ownerScope = var2;
   }

   @Override
   public SimpleFunctionDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      return this;
   }

   @Override
   protected FunctionDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var6 == null) {
         $$$reportNull$$$0(5);
      }

      return this;
   }

   @Override
   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      return null;
   }

   @Override
   public boolean isSuspend() {
      return false;
   }

   @Override
   public FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder() {
      return new FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor>(this) {
         final ErrorSimpleFunctionDescriptorImpl this$0;

         {
            this.this$0 = var1;
         }

         public SimpleFunctionDescriptor build() {
            return this.this$0;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setAdditionalAnnotations(Annotations var1) {
            if (var1 == null) {
               $$$reportNull$$$0(29);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setCopyOverrides(boolean var1) {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setDispatchReceiverParameter(ReceiverParameterDescriptor var1) {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setDropOriginalInContainingParts() {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setExtensionReceiverParameter(ReceiverParameterDescriptor var1) {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setHiddenForResolutionEverywhereBesideSupercalls() {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setHiddenToOvercomeSignatureClash() {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setKind(CallableMemberDescriptor.Kind var1) {
            if (var1 == null) {
               $$$reportNull$$$0(6);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setModality(Modality var1) {
            if (var1 == null) {
               $$$reportNull$$$0(2);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setName(Name var1) {
            if (var1 == null) {
               $$$reportNull$$$0(9);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setOriginal(CallableMemberDescriptor var1) {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setOwner(DeclarationDescriptor var1) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setPreserveSourceElement() {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setReturnType(KotlinType var1) {
            if (var1 == null) {
               $$$reportNull$$$0(19);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setSignatureChange() {
            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setSubstitution(TypeSubstitution var1) {
            if (var1 == null) {
               $$$reportNull$$$0(13);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setTypeParameters(List<TypeParameterDescriptor> var1) {
            if (var1 == null) {
               $$$reportNull$$$0(17);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setValueParameters(List<ValueParameterDescriptor> var1) {
            if (var1 == null) {
               $$$reportNull$$$0(11);
            }

            return this;
         }

         @Override
         public FunctionDescriptor.CopyBuilder<SimpleFunctionDescriptor> setVisibility(DescriptorVisibility var1) {
            if (var1 == null) {
               $$$reportNull$$$0(4);
            }

            return this;
         }
      };
   }

   @Override
   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }
   }
}
