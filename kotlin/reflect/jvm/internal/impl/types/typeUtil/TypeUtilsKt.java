package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

public final class TypeUtilsKt {
   public static final TypeProjection asTypeProjection(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new TypeProjectionImpl(var0);
   }

   public static final boolean contains(KotlinType var0, Function1<? super UnwrappedType, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "predicate");
      return TypeUtils.contains(var0, var1);
   }

   public static final boolean containsTypeAliasParameters(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return contains(var0, <unrepresentable>.INSTANCE);
   }

   public static final TypeProjection createProjection(KotlinType var0, Variance var1, TypeParameterDescriptor var2) {
      Intrinsics.checkNotNullParameter(var0, "type");
      Intrinsics.checkNotNullParameter(var1, "projectionKind");
      Variance var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.getVariance();
      }

      Variance var4 = var1;
      if (var3 == var1) {
         var4 = Variance.INVARIANT;
      }

      return new TypeProjectionImpl(var4, var0);
   }

   public static final KotlinBuiltIns getBuiltIns(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KotlinBuiltIns var1 = var0.getConstructor().getBuiltIns();
      Intrinsics.checkNotNullExpressionValue(var1, "constructor.builtIns");
      return var1;
   }

   public static final KotlinType getRepresentativeUpperBound(TypeParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var4 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var4, "upperBounds");
      var4.isEmpty();
      var4 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var4, "upperBounds");
      Iterator var7 = var4.iterator();

      while (true) {
         boolean var3 = var7.hasNext();
         var4 = null;
         Object var5 = null;
         if (!var3) {
            break;
         }

         Object var6 = var7.next();
         ClassifierDescriptor var8 = ((KotlinType)var6).getConstructor().getDeclarationDescriptor();
         ClassDescriptor var13 = (ClassDescriptor)var5;
         if (var8 instanceof ClassDescriptor) {
            var13 = (ClassDescriptor)var8;
         }

         boolean var2 = false;
         boolean var1;
         if (var13 == null) {
            var1 = var2;
         } else {
            var1 = var2;
            if (var13.getKind() != ClassKind.INTERFACE) {
               var1 = var2;
               if (var13.getKind() != ClassKind.ANNOTATION_CLASS) {
                  var1 = true;
               }
            }
         }

         if (var1) {
            var4 = (List)var6;
            break;
         }
      }

      KotlinType var15 = (KotlinType)var4;
      KotlinType var14 = var15;
      if (var15 == null) {
         List var9 = var0.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var9, "upperBounds");
         Object var10 = CollectionsKt.first(var9);
         Intrinsics.checkNotNullExpressionValue(var10, "upperBounds.first()");
         var14 = (KotlinType)var10;
      }

      return var14;
   }

   public static final boolean isSubtypeOf(KotlinType var0, KotlinType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "superType");
      return KotlinTypeChecker.DEFAULT.isSubtypeOf(var0, var1);
   }

   public static final boolean isTypeAliasParameter(ClassifierDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0 instanceof TypeParameterDescriptor && ((TypeParameterDescriptor)var0).getContainingDeclaration() instanceof TypeAliasDescriptor) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isTypeParameter(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeUtils.isTypeParameter(var0);
   }

   public static final KotlinType makeNotNullable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = TypeUtils.makeNotNullable(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "makeNotNullable(this)");
      return var0;
   }

   public static final KotlinType makeNullable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = TypeUtils.makeNullable(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "makeNullable(this)");
      return var0;
   }

   public static final KotlinType replaceAnnotations(KotlinType var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return var0.getAnnotations().isEmpty() && var1.isEmpty() ? var0 : var0.unwrap().replaceAnnotations(var1);
   }

   public static final KotlinType replaceArgumentsWithStarProjections(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var3 = var0.unwrap();
      UnwrappedType var9;
      if (var3 instanceof FlexibleType) {
         KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
         FlexibleType var2 = (FlexibleType)var3;
         SimpleType var1 = var2.getLowerBound();
         SimpleType var6 = var1;
         if (!var1.getConstructor().getParameters().isEmpty()) {
            if (var1.getConstructor().getDeclarationDescriptor() == null) {
               var6 = var1;
            } else {
               List var7 = var1.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var7, "constructor.parameters");
               Iterable var4 = var7;
               Collection var8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
               Iterator var20 = var4.iterator();

               while (var20.hasNext()) {
                  var8.add(new StarProjectionImpl((TypeParameterDescriptor)var20.next()));
               }

               var6 = TypeSubstitutionKt.replace$default(var1, (List)var8, null, 2, null);
            }
         }

         SimpleType var17 = var2.getUpperBound();
         var1 = var17;
         if (!var17.getConstructor().getParameters().isEmpty()) {
            if (var17.getConstructor().getDeclarationDescriptor() == null) {
               var1 = var17;
            } else {
               List var14 = var17.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var14, "constructor.parameters");
               Iterable var21 = var14;
               Collection var15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var21, 10));
               Iterator var22 = var21.iterator();

               while (var22.hasNext()) {
                  var15.add(new StarProjectionImpl((TypeParameterDescriptor)var22.next()));
               }

               var1 = TypeSubstitutionKt.replace$default(var17, (List)var15, null, 2, null);
            }
         }

         var9 = KotlinTypeFactory.flexibleType(var6, var1);
      } else {
         if (!(var3 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         SimpleType var16 = (SimpleType)var3;
         SimpleType var10 = var16;
         if (!var16.getConstructor().getParameters().isEmpty()) {
            if (var16.getConstructor().getDeclarationDescriptor() == null) {
               var10 = var16;
            } else {
               List var11 = var16.getConstructor().getParameters();
               Intrinsics.checkNotNullExpressionValue(var11, "constructor.parameters");
               Iterable var18 = var11;
               Collection var12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10));
               Iterator var19 = var18.iterator();

               while (var19.hasNext()) {
                  var12.add(new StarProjectionImpl((TypeParameterDescriptor)var19.next()));
               }

               var10 = TypeSubstitutionKt.replace$default(var16, (List)var12, null, 2, null);
            }
         }

         var9 = var10;
      }

      return TypeWithEnhancementKt.inheritEnhancement(var9, var3);
   }

   public static final boolean requiresTypeAliasExpansion(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return contains(var0, <unrepresentable>.INSTANCE);
   }

   public static final boolean shouldBeUpdated(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return contains(var0, <unrepresentable>.INSTANCE);
   }
}
