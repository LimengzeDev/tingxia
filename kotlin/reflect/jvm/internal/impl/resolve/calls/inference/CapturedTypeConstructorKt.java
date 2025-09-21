package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.IndexedParametersSubstitution;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class CapturedTypeConstructorKt {
   private static final TypeProjection createCapturedIfNeeded(TypeProjection var0, TypeParameterDescriptor var1) {
      if (var1 == null || var0.getProjectionKind() == Variance.INVARIANT) {
         return var0;
      } else if (var1.getVariance() == var0.getProjectionKind()) {
         if (var0.isStarProjection()) {
            StorageManager var3 = LockBasedStorageManager.NO_LOCKS;
            Intrinsics.checkNotNullExpressionValue(var3, "NO_LOCKS");
            var0 = new TypeProjectionImpl(new LazyWrappedType(var3, (Function0<? extends KotlinType>)(new Function0<KotlinType>(var0) {
               final TypeProjection $this_createCapturedIfNeeded;

               {
                  this.$this_createCapturedIfNeeded = var1;
               }

               public final KotlinType invoke() {
                  KotlinType var1 = this.$this_createCapturedIfNeeded.getType();
                  Intrinsics.checkNotNullExpressionValue(var1, "this@createCapturedIfNeeded.type");
                  return var1;
               }
            })));
         } else {
            var0 = new TypeProjectionImpl(var0.getType());
         }

         return var0;
      } else {
         return new TypeProjectionImpl(createCapturedType(var0));
      }
   }

   public static final KotlinType createCapturedType(TypeProjection var0) {
      Intrinsics.checkNotNullParameter(var0, "typeProjection");
      return new CapturedType(var0, null, false, null, 14, null);
   }

   public static final boolean isCaptured(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getConstructor() instanceof CapturedTypeConstructor;
   }

   public static final TypeSubstitution wrapWithCapturingSubstitution(TypeSubstitution var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof IndexedParametersSubstitution) {
         IndexedParametersSubstitution var2 = (IndexedParametersSubstitution)var0;
         TypeParameterDescriptor[] var5 = var2.getParameters();
         Iterable var3 = ArraysKt.zip(var2.getArguments(), var2.getParameters());
         Collection var7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));

         for (Pair var9 : var3) {
            var7.add(createCapturedIfNeeded((TypeProjection)var9.getFirst(), (TypeParameterDescriptor)var9.getSecond()));
         }

         Object[] var8 = ((List)var7).toArray(new TypeProjection[0]);
         Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<T>");
         var0 = new IndexedParametersSubstitution(var5, (TypeProjection[])var8, var1);
      } else {
         var0 = new DelegatedTypeSubstitution(var1, var0) {
            final boolean $needApproximation;
            final TypeSubstitution $this_wrapWithCapturingSubstitution;

            {
               this.$needApproximation = var1;
               this.$this_wrapWithCapturingSubstitution = var2;
            }

            @Override
            public boolean approximateContravariantCapturedTypes() {
               return this.$needApproximation;
            }

            @Override
            public TypeProjection get(KotlinType var1) {
               Intrinsics.checkNotNullParameter(var1, "key");
               TypeProjection var4 = super.get(var1);
               Object var3 = null;
               Object var2 = null;
               TypeProjection var5;
               if (var4 == null) {
                  var5 = (TypeProjection)var3;
               } else {
                  var3 = var1.getConstructor().getDeclarationDescriptor();
                  TypeParameterDescriptor var6 = (TypeParameterDescriptor)var2;
                  if (var3 instanceof TypeParameterDescriptor) {
                     var6 = (TypeParameterDescriptor)var3;
                  }

                  var5 = CapturedTypeConstructorKt.createCapturedIfNeeded(var4, var6);
               }

               return var5;
            }
         };
      }

      return var0;
   }
}
