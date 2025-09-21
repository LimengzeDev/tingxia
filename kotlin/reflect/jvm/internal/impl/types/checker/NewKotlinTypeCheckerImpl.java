package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker {
   private final KotlinTypeRefiner kotlinTypeRefiner;
   private final OverridingUtil overridingUtil;

   public NewKotlinTypeCheckerImpl(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      super();
      this.kotlinTypeRefiner = var1;
      OverridingUtil var2 = OverridingUtil.createWithTypeRefiner(this.getKotlinTypeRefiner());
      Intrinsics.checkNotNullExpressionValue(var2, "createWithTypeRefiner(kotlinTypeRefiner)");
      this.overridingUtil = var2;
   }

   @Override
   public boolean equalTypes(KotlinType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      return this.equalTypes(new ClassicTypeCheckerContext(false, false, false, this.getKotlinTypeRefiner(), 6, null), var1.unwrap(), var2.unwrap());
   }

   public final boolean equalTypes(ClassicTypeCheckerContext var1, UnwrappedType var2, UnwrappedType var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "a");
      Intrinsics.checkNotNullParameter(var3, "b");
      return AbstractTypeChecker.INSTANCE.equalTypes(var1, var2, var3);
   }

   @Override
   public KotlinTypeRefiner getKotlinTypeRefiner() {
      return this.kotlinTypeRefiner;
   }

   @Override
   public OverridingUtil getOverridingUtil() {
      return this.overridingUtil;
   }

   @Override
   public boolean isSubtypeOf(KotlinType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "subtype");
      Intrinsics.checkNotNullParameter(var2, "supertype");
      return this.isSubtypeOf(new ClassicTypeCheckerContext(true, false, false, this.getKotlinTypeRefiner(), 6, null), var1.unwrap(), var2.unwrap());
   }

   public final boolean isSubtypeOf(ClassicTypeCheckerContext var1, UnwrappedType var2, UnwrappedType var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      return AbstractTypeChecker.isSubtypeOf$default(AbstractTypeChecker.INSTANCE, var1, var2, var3, false, 8, null);
   }

   public final SimpleType transformToNewType(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      TypeConstructor var9 = var1.getConstructor();
      boolean var4 = var9 instanceof CapturedTypeConstructorImpl;
      boolean var2 = true;
      boolean var3 = false;
      CapturedTypeConstructorImpl var7 = null;
      Object var8 = null;
      Collection var6 = null;
      if (var4) {
         var7 = (CapturedTypeConstructorImpl)var9;
         TypeProjection var17 = var7.getProjection();
         if (var17.getProjectionKind() != Variance.IN_VARIANCE) {
            var2 = false;
         }

         if (!var2) {
            var17 = null;
         }

         UnwrappedType var18;
         if (var17 == null) {
            var18 = var6;
         } else {
            KotlinType var19 = var17.getType();
            if (var19 == null) {
               var18 = var6;
            } else {
               var18 = var19.unwrap();
            }
         }

         if (var7.getNewTypeConstructor() == null) {
            var8 = var7.getProjection();
            Iterable var33 = var7.getSupertypes();
            var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var33, 10));
            Iterator var34 = var33.iterator();

            while (var34.hasNext()) {
               var6.add(((KotlinType)var34.next()).unwrap());
            }

            var7.setNewTypeConstructor(new NewCapturedTypeConstructor((TypeProjection)var8, (List)var6, null, 4, null));
         }

         CaptureStatus var28 = CaptureStatus.FOR_SUBTYPING;
         NewCapturedTypeConstructor var31 = var7.getNewTypeConstructor();
         Intrinsics.checkNotNull(var31);
         return new NewCapturedType(var28, var31, var18, var1.getAnnotations(), var1.isMarkedNullable(), false, 32, null);
      } else if (var9 instanceof IntegerValueTypeConstructor) {
         Iterable var24 = ((IntegerValueTypeConstructor)var9).getSupertypes();
         Collection var15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var24, 10));
         Iterator var29 = var24.iterator();

         while (var29.hasNext()) {
            KotlinType var25 = TypeUtils.makeNullableAsSpecified((KotlinType)var29.next(), var1.isMarkedNullable());
            Intrinsics.checkNotNullExpressionValue(var25, "makeNullableAsSpecified(it, type.isMarkedNullable)");
            var15.add(var25);
         }

         IntersectionTypeConstructor var16 = new IntersectionTypeConstructor(var15);
         KotlinTypeFactory var26 = KotlinTypeFactory.INSTANCE;
         return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var1.getAnnotations(), var16, CollectionsKt.emptyList(), false, var1.getMemberScope());
      } else {
         SimpleType var20 = var1;
         if (var9 instanceof IntersectionTypeConstructor) {
            var20 = var1;
            if (var1.isMarkedNullable()) {
               IntersectionTypeConstructor var5 = (IntersectionTypeConstructor)var9;
               Iterable var21 = var5.getSupertypes();
               Collection var10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var21, 10));
               Iterator var22 = var21.iterator();

               for (var2 = var3; var22.hasNext(); var2 = true) {
                  var10.add(TypeUtilsKt.makeNullable((KotlinType)var22.next()));
               }

               List var23 = (List)var10;
               IntersectionTypeConstructor var11;
               if (!var2) {
                  var11 = (IntersectionTypeConstructor)var8;
               } else {
                  KotlinType var12 = var5.getAlternativeType();
                  KotlinType var13;
                  if (var12 == null) {
                     var13 = var7;
                  } else {
                     var13 = TypeUtilsKt.makeNullable(var12);
                  }

                  var11 = new IntersectionTypeConstructor(var23).setAlternative(var13);
               }

               if (var11 == null) {
                  var11 = var5;
               }

               var20 = var11.createType();
            }
         }

         return var20;
      }
   }

   public UnwrappedType transformToNewType(UnwrappedType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      UnwrappedType var2;
      if (var1 instanceof SimpleType) {
         var2 = this.transformToNewType((SimpleType)var1);
      } else {
         if (!(var1 instanceof FlexibleType)) {
            throw new NoWhenBranchMatchedException();
         }

         FlexibleType var4 = (FlexibleType)var1;
         SimpleType var3 = this.transformToNewType(var4.getLowerBound());
         SimpleType var5 = this.transformToNewType(var4.getUpperBound());
         if (var3 == var4.getLowerBound() && var5 == var4.getUpperBound()) {
            var2 = var1;
         } else {
            KotlinTypeFactory var6 = KotlinTypeFactory.INSTANCE;
            var2 = KotlinTypeFactory.flexibleType(var3, var5);
         }
      }

      return TypeWithEnhancementKt.inheritEnhancement(var2, var1);
   }
}
