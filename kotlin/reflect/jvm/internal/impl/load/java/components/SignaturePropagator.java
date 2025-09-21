package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface SignaturePropagator {
   SignaturePropagator DO_NOTHING = new SignaturePropagator() {
      @Override
      public void reportSignatureErrors(CallableMemberDescriptor var1, List<String> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

         throw new UnsupportedOperationException("Should not be called");
      }

      @Override
      public SignaturePropagator.PropagatedSignature resolvePropagatedSignature(
         JavaMethod var1, ClassDescriptor var2, KotlinType var3, KotlinType var4, List<ValueParameterDescriptor> var5, List<TypeParameterDescriptor> var6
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

         if (var5 == null) {
            $$$reportNull$$$0(3);
         }

         if (var6 == null) {
            $$$reportNull$$$0(4);
         }

         return new SignaturePropagator.PropagatedSignature(var3, var4, var5, var6, Collections.emptyList(), false);
      }
   };

   void reportSignatureErrors(CallableMemberDescriptor var1, List<String> var2);

   SignaturePropagator.PropagatedSignature resolvePropagatedSignature(
      JavaMethod var1, ClassDescriptor var2, KotlinType var3, KotlinType var4, List<ValueParameterDescriptor> var5, List<TypeParameterDescriptor> var6
   );

   public static class PropagatedSignature {
      private final boolean hasStableParameterNames;
      private final KotlinType receiverType;
      private final KotlinType returnType;
      private final List<String> signatureErrors;
      private final List<TypeParameterDescriptor> typeParameters;
      private final List<ValueParameterDescriptor> valueParameters;

      public PropagatedSignature(
         KotlinType var1, KotlinType var2, List<ValueParameterDescriptor> var3, List<TypeParameterDescriptor> var4, List<String> var5, boolean var6
      ) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var3 == null) {
            $$$reportNull$$$0(1);
         }

         if (var4 == null) {
            $$$reportNull$$$0(2);
         }

         if (var5 == null) {
            $$$reportNull$$$0(3);
         }

         super();
         this.returnType = var1;
         this.receiverType = var2;
         this.valueParameters = var3;
         this.typeParameters = var4;
         this.signatureErrors = var5;
         this.hasStableParameterNames = var6;
      }

      public List<String> getErrors() {
         List var1 = this.signatureErrors;
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         return var1;
      }

      public KotlinType getReceiverType() {
         return this.receiverType;
      }

      public KotlinType getReturnType() {
         KotlinType var1 = this.returnType;
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return var1;
      }

      public List<TypeParameterDescriptor> getTypeParameters() {
         List var1 = this.typeParameters;
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         return var1;
      }

      public List<ValueParameterDescriptor> getValueParameters() {
         List var1 = this.valueParameters;
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      public boolean hasStableParameterNames() {
         return this.hasStableParameterNames;
      }
   }
}
