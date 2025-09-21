package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;

public class DescriptorSubstitutor {
   public static TypeSubstitutor substituteTypeParameters(
      List<TypeParameterDescriptor> var0, TypeSubstitution var1, DeclarationDescriptor var2, List<TypeParameterDescriptor> var3
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      TypeSubstitutor var4 = substituteTypeParameters(var0, var1, var2, var3, null);
      if (var4 != null) {
         if (var4 == null) {
            $$$reportNull$$$0(4);
         }

         return var4;
      } else {
         throw new AssertionError("Substitution failed");
      }
   }

   public static TypeSubstitutor substituteTypeParameters(
      List<TypeParameterDescriptor> var0, TypeSubstitution var1, DeclarationDescriptor var2, List<TypeParameterDescriptor> var3, boolean[] var4
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      if (var2 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      HashMap var7 = new HashMap();
      HashMap var6 = new HashMap();
      Iterator var9 = var0.iterator();

      for (int var5 = 0; var9.hasNext(); var5++) {
         TypeParameterDescriptor var10 = (TypeParameterDescriptor)var9.next();
         TypeParameterDescriptorImpl var8 = TypeParameterDescriptorImpl.createForFurtherModification(
            var2, var10.getAnnotations(), var10.isReified(), var10.getVariance(), var10.getName(), var5, SourceElement.NO_SOURCE, var10.getStorageManager()
         );
         var7.put(var10.getTypeConstructor(), new TypeProjectionImpl(var8.getDefaultType()));
         var6.put(var10, var8);
         var3.add(var8);
      }

      TypeSubstitutor var12 = TypeSubstitutor.createChainedSubstitutor(var1, TypeConstructorSubstitution.createByConstructorsMap(var7));

      for (TypeParameterDescriptor var14 : var0) {
         TypeParameterDescriptorImpl var13 = (TypeParameterDescriptorImpl)var6.get(var14);

         for (KotlinType var17 : var14.getUpperBounds()) {
            KotlinType var16 = var12.substitute(var17, Variance.IN_VARIANCE);
            if (var16 == null) {
               return null;
            }

            if (var16 != var17 && var4 != null) {
               var4[0] = true;
            }

            var13.addUpperBound(var16);
         }

         var13.setInitialized();
      }

      return var12;
   }
}
