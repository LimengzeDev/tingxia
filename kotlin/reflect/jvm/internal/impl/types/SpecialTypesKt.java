package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;

public final class SpecialTypesKt {
   public static final AbbreviatedType getAbbreviatedType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      AbbreviatedType var2;
      if (var1 instanceof AbbreviatedType) {
         var2 = (AbbreviatedType)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final SimpleType getAbbreviation(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      AbbreviatedType var1 = getAbbreviatedType(var0);
      SimpleType var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.getAbbreviation();
      }

      return var2;
   }

   public static final boolean isDefinitelyNotNullType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.unwrap() instanceof DefinitelyNotNullType;
   }

   private static final IntersectionTypeConstructor makeDefinitelyNotNullOrNotNull(IntersectionTypeConstructor var0) {
      Iterable var3 = var0.getSupertypes();
      Collection var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
      Iterator var6 = var3.iterator();
      boolean var1 = false;

      while (true) {
         boolean var2 = var6.hasNext();
         Object var4 = null;
         Object var9 = null;
         if (!var2) {
            List var13 = (List)var5;
            if (!var1) {
               var0 = (IntersectionTypeConstructor)var4;
            } else {
               var4 = var0.getAlternativeType();
               KotlinType var8;
               if (var4 == null) {
                  var8 = (KotlinType)var9;
               } else {
                  var8 = (KotlinType)var4;
                  if (TypeUtils.isNullableType((KotlinType)var4)) {
                     var8 = makeDefinitelyNotNullOrNotNull$default(((KotlinType)var4).unwrap(), false, 1, null);
                  }
               }

               var0 = new IntersectionTypeConstructor(var13).setAlternative(var8);
            }

            return var0;
         }

         var4 = (KotlinType)var6.next();
         var9 = var4;
         if (TypeUtils.isNullableType((KotlinType)var4)) {
            var9 = makeDefinitelyNotNullOrNotNull$default(((KotlinType)var4).unwrap(), false, 1, null);
            var1 = true;
         }

         var5.add(var9);
      }
   }

   public static final UnwrappedType makeDefinitelyNotNullOrNotNull(UnwrappedType var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DefinitelyNotNullType var3 = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors(var0, var1);
      Object var2 = var3;
      if (var3 == null) {
         SimpleType var5 = makeIntersectionTypeDefinitelyNotNullOrNotNull(var0);
         var2 = var5;
         if (var5 == null) {
            return var0.makeNullableAsSpecified(false);
         }
      }

      return (UnwrappedType)var2;
   }

   private static final SimpleType makeIntersectionTypeDefinitelyNotNullOrNotNull(KotlinType var0) {
      TypeConstructor var1 = var0.getConstructor();
      IntersectionTypeConstructor var2;
      if (var1 instanceof IntersectionTypeConstructor) {
         var2 = (IntersectionTypeConstructor)var1;
      } else {
         var2 = null;
      }

      if (var2 == null) {
         return null;
      } else {
         IntersectionTypeConstructor var3 = makeDefinitelyNotNullOrNotNull(var2);
         return var3 == null ? null : var3.createType();
      }
   }

   public static final SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull(SimpleType var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DefinitelyNotNullType var2 = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors(var0, var1);
      SimpleType var4;
      if (var2 == null) {
         SimpleType var3 = makeIntersectionTypeDefinitelyNotNullOrNotNull(var0);
         var4 = var3;
         if (var3 == null) {
            var4 = var0.makeNullableAsSpecified(false);
         }
      } else {
         var4 = var2;
      }

      return var4;
   }

   public static final SimpleType withAbbreviation(SimpleType var0, SimpleType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "abbreviatedType");
      return KotlinTypeKt.isError(var0) ? var0 : new AbbreviatedType(var0, var1);
   }

   public static final NewCapturedType withNotNullProjection(NewCapturedType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new NewCapturedType(var0.getCaptureStatus(), var0.getConstructor(), var0.getLowerType(), var0.getAnnotations(), var0.isMarkedNullable(), true);
   }
}
