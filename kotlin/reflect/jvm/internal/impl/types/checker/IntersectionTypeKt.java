package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class IntersectionTypeKt {
   public static final UnwrappedType intersectTypes(List<? extends UnwrappedType> var0) {
      Intrinsics.checkNotNullParameter(var0, "types");
      int var1 = var0.size();
      if (var1 == 0) {
         throw (Throwable)(new IllegalStateException("Expected some types".toString()));
      } else if (var1 == 1) {
         return CollectionsKt.single(var0);
      } else {
         Iterable var4 = var0;
         Collection var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
         Iterator var6 = var4.iterator();
         boolean var10 = false;
         boolean var2 = false;

         while (var6.hasNext()) {
            UnwrappedType var3 = (UnwrappedType)var6.next();
            if (!var10 && !KotlinTypeKt.isError(var3)) {
               var10 = false;
            } else {
               var10 = true;
            }

            SimpleType var11;
            if (var3 instanceof SimpleType) {
               var11 = (SimpleType)var3;
            } else {
               if (!(var3 instanceof FlexibleType)) {
                  throw new NoWhenBranchMatchedException();
               }

               if (DynamicTypesKt.isDynamic(var3)) {
                  return var3;
               }

               var11 = ((FlexibleType)var3).getLowerBound();
               var2 = true;
            }

            var5.add(var11);
         }

         List var12 = (List)var5;
         if (var10) {
            SimpleType var9 = ErrorUtils.createErrorType(Intrinsics.stringPlus("Intersection of error types: ", var0));
            Intrinsics.checkNotNullExpressionValue(var9, "createErrorType(\"Intersection of error types: $types\")");
            return var9;
         } else if (!var2) {
            return TypeIntersector.INSTANCE.intersectTypes$descriptors(var12);
         } else {
            Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
            Iterator var13 = var4.iterator();

            while (var13.hasNext()) {
               var7.add(FlexibleTypesKt.upperIfFlexible((UnwrappedType)var13.next()));
            }

            List var14 = (List)var7;
            KotlinTypeFactory var8 = KotlinTypeFactory.INSTANCE;
            return KotlinTypeFactory.flexibleType(
               TypeIntersector.INSTANCE.intersectTypes$descriptors(var12), TypeIntersector.INSTANCE.intersectTypes$descriptors(var14)
            );
         }
      }
   }
}
