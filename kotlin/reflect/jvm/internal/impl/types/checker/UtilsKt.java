package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;

public final class UtilsKt {
   private static final KotlinType approximate(KotlinType var0) {
      return CapturedTypeApproximationKt.approximateCapturedTypes(var0).getUpper();
   }

   private static final String debugInfo(TypeConstructor var0) {
      StringBuilder var1 = new StringBuilder();
      debugInfo$lambda-1$unaryPlus(Intrinsics.stringPlus("type: ", var0), var1);
      debugInfo$lambda-1$unaryPlus(Intrinsics.stringPlus("hashCode: ", var0.hashCode()), var1);
      debugInfo$lambda-1$unaryPlus(Intrinsics.stringPlus("javaClass: ", var0.getClass().getCanonicalName()), var1);

      for (DeclarationDescriptor var2 = var0.getDeclarationDescriptor(); var2 != null; var2 = var2.getContainingDeclaration()) {
         debugInfo$lambda-1$unaryPlus(Intrinsics.stringPlus("fqName: ", DescriptorRenderer.FQ_NAMES_IN_TYPES.render(var2)), var1);
         debugInfo$lambda-1$unaryPlus(Intrinsics.stringPlus("javaClass: ", var2.getClass().getCanonicalName()), var1);
      }

      String var3 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   private static final StringBuilder debugInfo$lambda_1$unaryPlus/* $VF was: debugInfo$lambda-1$unaryPlus*/(String var0, StringBuilder var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var1.append(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "append(value)");
      var1.append('\n');
      Intrinsics.checkNotNullExpressionValue(var1, "append('\\n')");
      return var1;
   }

   public static final boolean doesTypeParameterFormSelfType(TypeParameterDescriptor var0, TypeConstructor var1) {
      Intrinsics.checkNotNullParameter(var0, "typeParameter");
      Intrinsics.checkNotNullParameter(var1, "selfConstructor");
      List var5 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var5, "typeParameter.upperBounds");
      Iterable var7 = var5;
      boolean var4 = var7 instanceof Collection;
      boolean var3 = true;
      if (!var4 || !((Collection)var7).isEmpty()) {
         for (KotlinType var8 : var7) {
            Intrinsics.checkNotNullExpressionValue(var8, "upperBound");
            boolean var2;
            if (TypeUtilsKt.contains(var8, (Function1<? super UnwrappedType, Boolean>)(new Function1<UnwrappedType, Boolean>(var0) {
               final TypeParameterDescriptor $typeParameter;

               {
                  this.$typeParameter = var1;
               }

               public final boolean invoke(UnwrappedType var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  return Intrinsics.areEqual(var1.getConstructor(), this.$typeParameter.getTypeConstructor());
               }
            })) && Intrinsics.areEqual(var8.getConstructor(), var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               return var3;
            }
         }
      }

      return false;
   }

   public static final KotlinType findCorrespondingSupertype(KotlinType var0, KotlinType var1, TypeCheckingProcedureCallbacks var2) {
      Intrinsics.checkNotNullParameter(var0, "subtype");
      Intrinsics.checkNotNullParameter(var1, "supertype");
      Intrinsics.checkNotNullParameter(var2, "typeCheckingProcedureCallbacks");
      ArrayDeque var6 = new ArrayDeque();
      var6.add(new SubtypePathNode(var0, null));
      TypeConstructor var5 = var1.getConstructor();

      while (!var6.isEmpty()) {
         SubtypePathNode var12 = (SubtypePathNode)var6.poll();
         var0 = var12.getType();
         TypeConstructor var7 = var0.getConstructor();
         if (var2.assertEqualTypeConstructors(var7, var5)) {
            boolean var4 = var0.isMarkedNullable();

            for (SubtypePathNode var13 = var12.getPrevious(); var13 != null; var13 = var13.getPrevious()) {
               boolean var15;
               label81: {
                  var16 = var13.getType();
                  Iterable var18 = var16.getArguments();
                  if (!(var18 instanceof Collection) || !((Collection)var18).isEmpty()) {
                     Iterator var19 = var18.iterator();

                     while (var19.hasNext()) {
                        if (((TypeProjection)var19.next()).getProjectionKind() != Variance.INVARIANT) {
                           var15 = true;
                        } else {
                           var15 = false;
                        }

                        if (var15) {
                           var15 = true;
                           break label81;
                        }
                     }
                  }

                  var15 = false;
               }

               if (var15) {
                  var0 = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(TypeConstructorSubstitution.Companion.create(var16), false, 1, null)
                     .buildSubstitutor()
                     .safeSubstitute(var0, Variance.INVARIANT);
                  Intrinsics.checkNotNullExpressionValue(
                     var0,
                     "TypeConstructorSubstitution.create(currentType)\n                            .wrapWithCapturingSubstitution().buildSubstitutor()\n                            .safeSubstitute(substituted, Variance.INVARIANT)"
                  );
                  var0 = approximate(var0);
               } else {
                  var0 = TypeConstructorSubstitution.Companion.create(var16).buildSubstitutor().safeSubstitute(var0, Variance.INVARIANT);
                  Intrinsics.checkNotNullExpressionValue(
                     var0,
                     "{\n                    TypeConstructorSubstitution.create(currentType)\n                            .buildSubstitutor()\n                            .safeSubstitute(substituted, Variance.INVARIANT)\n                }"
                  );
               }

               if (!var4 && !var16.isMarkedNullable()) {
                  var4 = false;
               } else {
                  var4 = true;
               }
            }

            TypeConstructor var14 = var0.getConstructor();
            if (var2.assertEqualTypeConstructors(var14, var5)) {
               return TypeUtils.makeNullableAsSpecified(var0, var4);
            }

            StringBuilder var11 = new StringBuilder();
            var11.append("Type constructors should be equals!\nsubstitutedSuperType: ");
            var11.append(debugInfo(var14));
            var11.append(", \n\nsupertype: ");
            var11.append(debugInfo(var5));
            var11.append(" \n");
            var11.append(var2.assertEqualTypeConstructors(var14, var5));
            throw new AssertionError(var11.toString());
         }

         for (KotlinType var17 : var7.getSupertypes()) {
            Intrinsics.checkNotNullExpressionValue(var17, "immediateSupertype");
            var6.add(new SubtypePathNode(var17, var12));
         }
      }

      return null;
   }
}
