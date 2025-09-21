package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.sequences.SequencesKt;

public final class TypeParameterUtilsKt {
   public static final PossiblyInnerType buildPossiblyInnerType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      ClassifierDescriptorWithTypeParameters var2;
      if (var1 instanceof ClassifierDescriptorWithTypeParameters) {
         var2 = (ClassifierDescriptorWithTypeParameters)var1;
      } else {
         var2 = null;
      }

      return buildPossiblyInnerType(var0, var2, 0);
   }

   private static final PossiblyInnerType buildPossiblyInnerType(KotlinType var0, ClassifierDescriptorWithTypeParameters var1, int var2) {
      ClassifierDescriptorWithTypeParameters var4 = null;
      if (var1 != null) {
         DeclarationDescriptor var5 = var1;
         if (!ErrorUtils.isError(var5)) {
            int var3 = var1.getDeclaredTypeParameters().size() + var2;
            if (!var1.isInner()) {
               if (var3 != var0.getArguments().size()) {
                  DescriptorUtils.isLocal(var5);
               }

               return new PossiblyInnerType(var1, var0.getArguments().subList(var2, var0.getArguments().size()), null);
            }

            List var7 = var0.getArguments().subList(var2, var3);
            DeclarationDescriptor var6 = var1.getContainingDeclaration();
            if (var6 instanceof ClassifierDescriptorWithTypeParameters) {
               var4 = (ClassifierDescriptorWithTypeParameters)var6;
            }

            return new PossiblyInnerType(var1, var7, buildPossiblyInnerType(var0, var4, var3));
         }
      }

      return null;
   }

   private static final CapturedTypeParameterDescriptor capturedCopyForInnerDeclaration(TypeParameterDescriptor var0, DeclarationDescriptor var1, int var2) {
      return new CapturedTypeParameterDescriptor(var0, var1, var2);
   }

   public static final List<TypeParameterDescriptor> computeConstructorTypeParameters(ClassifierDescriptorWithTypeParameters var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var4 = var0.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "declaredTypeParameters");
      if (!var0.isInner() && !(var0.getContainingDeclaration() instanceof CallableDescriptor)) {
         return var4;
      } else {
         DeclarationDescriptor var5 = var0;
         List var6 = SequencesKt.toList(
            SequencesKt.flatMap(
               SequencesKt.filter(SequencesKt.takeWhile(DescriptorUtilsKt.getParents(var5), <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE),
               <unrepresentable>.INSTANCE
            )
         );
         Iterator var7 = DescriptorUtilsKt.getParents(var5).iterator();

         Object var2;
         Object var3;
         do {
            boolean var1 = var7.hasNext();
            var3 = null;
            if (!var1) {
               var2 = null;
               break;
            }

            var2 = (ClassDescriptor)var7.next();
         } while (!(var2 instanceof ClassDescriptor));

         var2 = var2;
         List var12;
         if (var2 == null) {
            var12 = (List)var3;
         } else {
            TypeConstructor var13 = var2.getTypeConstructor();
            if (var13 == null) {
               var12 = (List)var3;
            } else {
               var12 = var13.getParameters();
            }
         }

         if (var12 == null) {
            var12 = CollectionsKt.emptyList();
         }

         if (var6.isEmpty() && var12.isEmpty()) {
            List var10 = var0.getDeclaredTypeParameters();
            Intrinsics.checkNotNullExpressionValue(var10, "declaredTypeParameters");
            return var10;
         } else {
            Iterable var14 = CollectionsKt.plus(var6, var12);
            Collection var8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10));

            for (TypeParameterDescriptor var15 : var14) {
               Intrinsics.checkNotNullExpressionValue(var15, "it");
               var8.add(capturedCopyForInnerDeclaration(var15, var5, var4.size()));
            }

            List var9 = (List)var8;
            return CollectionsKt.plus(var4, var9);
         }
      }
   }
}
