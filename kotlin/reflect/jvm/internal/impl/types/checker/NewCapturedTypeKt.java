package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NewCapturedTypeKt {
   private static final List<TypeProjection> captureArguments(UnwrappedType var0, CaptureStatus var1) {
      if (var0.getArguments().size() != var0.getConstructor().getParameters().size()) {
         return null;
      } else {
         List var8 = var0.getArguments();
         Iterable var6 = var8;
         boolean var5 = var6 instanceof Collection;
         int var3 = 0;
         int var4 = 1;
         boolean var2;
         if (var5 && ((Collection)var6).isEmpty()) {
            var2 = var4;
         } else {
            Iterator var7 = var6.iterator();

            while (true) {
               var2 = var4;
               if (!var7.hasNext()) {
                  break;
               }

               if (((TypeProjection)var7.next()).getProjectionKind() == Variance.INVARIANT) {
                  var2 = (boolean)1;
               } else {
                  var2 = (boolean)0;
               }

               if (!var2) {
                  var2 = 0;
                  break;
               }
            }
         }

         if (var2) {
            return null;
         } else {
            List var23 = var0.getConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var23, "type.constructor.parameters");
            var6 = CollectionsKt.zip(var6, var23);
            Collection var9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10));

            for (Pair var19 : var6) {
               TypeProjection var24 = (TypeProjection)var19.component1();
               TypeParameterDescriptor var11 = (TypeParameterDescriptor)var19.component2();
               TypeProjection var20;
               if (var24.getProjectionKind() == Variance.INVARIANT) {
                  var20 = var24;
               } else {
                  UnwrappedType var21;
                  if (!var24.isStarProjection() && var24.getProjectionKind() == Variance.IN_VARIANCE) {
                     var21 = var24.getType().unwrap();
                  } else {
                     var21 = (UnwrappedType)null;
                  }

                  Intrinsics.checkNotNullExpressionValue(var11, "parameter");
                  var20 = TypeUtilsKt.asTypeProjection(new NewCapturedType(var1, var21, var24, var11));
               }

               var9.add(var20);
            }

            List var22 = (List)var9;
            TypeSubstitutor var25 = TypeConstructorSubstitution.Companion.create(var0.getConstructor(), var22).buildSubstitutor();
            var4 = var8.size() - 1;
            if (var4 >= 0) {
               var2 = var3;

               while (true) {
                  var3 = var2 + 1;
                  TypeProjection var13 = (TypeProjection)var8.get(var2);
                  TypeProjection var26 = (TypeProjection)var22.get(var2);
                  if (var13.getProjectionKind() != Variance.INVARIANT) {
                     List var27 = var0.getConstructor().getParameters().get(var2).getUpperBounds();
                     Intrinsics.checkNotNullExpressionValue(var27, "type.constructor.parameters[index].upperBounds");
                     Iterable var30 = var27;
                     Collection var28 = new ArrayList();

                     for (KotlinType var31 : var30) {
                        var28.add(NewKotlinTypeChecker.Companion.getDefault().transformToNewType(var25.safeSubstitute(var31, Variance.INVARIANT).unwrap()));
                     }

                     var27 = (List)var28;
                     if (!var13.isStarProjection() && var13.getProjectionKind() == Variance.OUT_VARIANCE) {
                        var27.add(NewKotlinTypeChecker.Companion.getDefault().transformToNewType(var13.getType().unwrap()));
                     }

                     ((NewCapturedType)var26.getType()).getConstructor().initializeSupertypes(var27);
                  }

                  if (var3 > var4) {
                     break;
                  }

                  var2 = var3;
               }
            }

            return var22;
         }
      }
   }

   public static final SimpleType captureFromArguments(SimpleType var0, CaptureStatus var1) {
      Intrinsics.checkNotNullParameter(var0, "type");
      Intrinsics.checkNotNullParameter(var1, "status");
      UnwrappedType var2 = var0;
      List var4 = captureArguments(var2, var1);
      if (var4 == null) {
         var0 = null;
      } else {
         var0 = replaceArguments(var2, var4);
      }

      return var0;
   }

   private static final SimpleType replaceArguments(UnwrappedType var0, List<? extends TypeProjection> var1) {
      KotlinTypeFactory var2 = KotlinTypeFactory.INSTANCE;
      return KotlinTypeFactory.simpleType$default(var0.getAnnotations(), var0.getConstructor(), var1, var0.isMarkedNullable(), null, 16, null);
   }
}
