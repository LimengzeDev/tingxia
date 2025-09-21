package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class IntegerLiteralTypeConstructor implements TypeConstructor {
   public static final IntegerLiteralTypeConstructor.Companion Companion = new IntegerLiteralTypeConstructor.Companion(null);
   private final ModuleDescriptor module;
   private final Set<KotlinType> possibleTypes;
   private final Lazy supertypes$delegate;
   private final SimpleType type;
   private final long value;

   private IntegerLiteralTypeConstructor(long var1, ModuleDescriptor var3, Set<? extends KotlinType> var4) {
      KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
      this.type = KotlinTypeFactory.integerLiteralType(Annotations.Companion.getEMPTY(), this, false);
      this.supertypes$delegate = LazyKt.lazy(
         (Function0)(
            new Function0<List<SimpleType>>(this) {
               final IntegerLiteralTypeConstructor this$0;

               {
                  this.this$0 = var1;
               }

               public final List<SimpleType> invoke() {
                  SimpleType var1 = this.this$0.getBuiltIns().getComparable().getDefaultType();
                  Intrinsics.checkNotNullExpressionValue(var1, "builtIns.comparable.defaultType");
                  List var2 = CollectionsKt.mutableListOf(
                     new SimpleType[]{
                        TypeSubstitutionKt.replace$default(
                           var1, CollectionsKt.listOf(new TypeProjectionImpl(Variance.IN_VARIANCE, this.this$0.type)), null, 2, null
                        )
                     }
                  );
                  if (!this.this$0.isContainsOnlyUnsignedTypes()) {
                     var2.add(this.this$0.getBuiltIns().getNumberType());
                  }

                  return var2;
               }
            }
         )
      );
      this.value = var1;
      this.module = var3;
      this.possibleTypes = var4;
   }

   private final List<KotlinType> getSupertypes() {
      return (List<KotlinType>)this.supertypes$delegate.getValue();
   }

   private final boolean isContainsOnlyUnsignedTypes() {
      Iterable var3 = PrimitiveTypeUtilKt.getAllSignedLiteralTypes(this.module);
      boolean var1 = var3 instanceof Collection;
      boolean var2 = true;
      if (var1 && ((Collection)var3).isEmpty()) {
         var1 = var2;
      } else {
         Iterator var6 = var3.iterator();

         while (true) {
            var1 = var2;
            if (!var6.hasNext()) {
               break;
            }

            KotlinType var4 = (KotlinType)var6.next();
            if (!(this.getPossibleTypes().contains(var4) ^ true)) {
               var1 = false;
               break;
            }
         }
      }

      return var1;
   }

   private final String valueToString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('[');
      var1.append(CollectionsKt.joinToString$default(this.possibleTypes, ",", null, null, 0, null, <unrepresentable>.INSTANCE, 30, null));
      var1.append(']');
      return var1.toString();
   }

   public final boolean checkConstructor(TypeConstructor var1) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Iterable var4 = this.possibleTypes;
      boolean var2 = var4 instanceof Collection;
      boolean var3 = false;
      if (var2 && ((Collection)var4).isEmpty()) {
         var2 = var3;
      } else {
         Iterator var6 = var4.iterator();

         while (true) {
            var2 = var3;
            if (!var6.hasNext()) {
               break;
            }

            if (Intrinsics.areEqual(((KotlinType)var6.next()).getConstructor(), var1)) {
               var2 = true;
               break;
            }
         }
      }

      return var2;
   }

   @Override
   public KotlinBuiltIns getBuiltIns() {
      return this.module.getBuiltIns();
   }

   @Override
   public ClassifierDescriptor getDeclarationDescriptor() {
      return null;
   }

   @Override
   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   public final Set<KotlinType> getPossibleTypes() {
      return this.possibleTypes;
   }

   @Override
   public Collection<KotlinType> getSupertypes() {
      return this.getSupertypes();
   }

   @Override
   public boolean isDenotable() {
      return false;
   }

   @Override
   public TypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("IntegerLiteralType", this.valueToString());
   }

   public static final class Companion {
      private Companion() {
      }

      private final SimpleType findCommonSuperTypeOrIntersectionType(Collection<? extends SimpleType> var1, IntegerLiteralTypeConstructor.Companion.Mode var2) {
         if (var1.isEmpty()) {
            return null;
         } else {
            Iterator var3 = var1.iterator();
            if (!var3.hasNext()) {
               throw (Throwable)(new UnsupportedOperationException("Empty collection can't be reduced."));
            } else {
               Object var5 = var3.next();

               while (var3.hasNext()) {
                  SimpleType var4 = (SimpleType)var3.next();
                  var5 = (SimpleType)var5;
                  var5 = IntegerLiteralTypeConstructor.Companion.fold((SimpleType)var5, var4, var2);
               }

               return (SimpleType)var5;
            }
         }
      }

      private final SimpleType fold(IntegerLiteralTypeConstructor var1, IntegerLiteralTypeConstructor var2, IntegerLiteralTypeConstructor.Companion.Mode var3) {
         int var4 = IntegerLiteralTypeConstructor.Companion.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
         Set var6;
         if (var4 != 1) {
            if (var4 != 2) {
               throw new NoWhenBranchMatchedException();
            }

            var6 = CollectionsKt.union(var1.getPossibleTypes(), var2.getPossibleTypes());
         } else {
            var6 = CollectionsKt.intersect(var1.getPossibleTypes(), var2.getPossibleTypes());
         }

         var2 = new IntegerLiteralTypeConstructor(var1.value, var1.module, var6, null);
         KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
         return KotlinTypeFactory.integerLiteralType(Annotations.Companion.getEMPTY(), var2, false);
      }

      private final SimpleType fold(IntegerLiteralTypeConstructor var1, SimpleType var2) {
         if (!var1.getPossibleTypes().contains(var2)) {
            var2 = null;
         }

         return var2;
      }

      private final SimpleType fold(SimpleType var1, SimpleType var2, IntegerLiteralTypeConstructor.Companion.Mode var3) {
         Object var6 = null;
         SimpleType var5 = (SimpleType)var6;
         if (var1 != null) {
            if (var2 == null) {
               var5 = (SimpleType)var6;
            } else {
               TypeConstructor var8 = var1.getConstructor();
               TypeConstructor var7 = var2.getConstructor();
               boolean var4 = var8 instanceof IntegerLiteralTypeConstructor;
               if (var4 && var7 instanceof IntegerLiteralTypeConstructor) {
                  var5 = this.fold((IntegerLiteralTypeConstructor)var8, (IntegerLiteralTypeConstructor)var7, var3);
               } else if (var4) {
                  var5 = this.fold((IntegerLiteralTypeConstructor)var8, var2);
               } else {
                  var5 = (SimpleType)var6;
                  if (var7 instanceof IntegerLiteralTypeConstructor) {
                     var5 = this.fold((IntegerLiteralTypeConstructor)var7, var1);
                  }
               }
            }
         }

         return var5;
      }

      public final SimpleType findIntersectionType(Collection<? extends SimpleType> var1) {
         Intrinsics.checkNotNullParameter(var1, "types");
         return this.findCommonSuperTypeOrIntersectionType(var1, IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE);
      }

      private static enum Mode {
         COMMON_SUPER_TYPE,
         INTERSECTION_TYPE;
         private static final IntegerLiteralTypeConstructor.Companion.Mode[] $VALUES = $values();
      }
   }
}
