package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public abstract class TypeConstructorSubstitution extends TypeSubstitution {
   public static final TypeConstructorSubstitution.Companion Companion = new TypeConstructorSubstitution.Companion(null);

   @JvmStatic
   public static final TypeSubstitution create(TypeConstructor var0, List<? extends TypeProjection> var1) {
      return Companion.create(var0, var1);
   }

   @JvmStatic
   public static final TypeConstructorSubstitution createByConstructorsMap(Map<TypeConstructor, ? extends TypeProjection> var0) {
      return Companion.createByConstructorsMap(var0);
   }

   @Override
   public TypeProjection get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return this.get(var1.getConstructor());
   }

   public abstract TypeProjection get(TypeConstructor var1);

   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final TypeSubstitution create(KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "kotlinType");
         return this.create(var1.getConstructor(), var1.getArguments());
      }

      @JvmStatic
      public final TypeSubstitution create(TypeConstructor var1, List<? extends TypeProjection> var2) {
         Intrinsics.checkNotNullParameter(var1, "typeConstructor");
         Intrinsics.checkNotNullParameter(var2, "arguments");
         List var4 = var1.getParameters();
         Intrinsics.checkNotNullExpressionValue(var4, "typeConstructor.parameters");
         TypeParameterDescriptor var3 = CollectionsKt.lastOrNull(var4);
         Boolean var7;
         if (var3 == null) {
            var7 = null;
         } else {
            var7 = var3.isCapturedFromOuterDeclaration();
         }

         if (!Intrinsics.areEqual(var7, true)) {
            return new IndexedParametersSubstitution(var4, var2);
         } else {
            List var5 = var1.getParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "typeConstructor.parameters");
            Iterable var8 = var5;
            Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));
            Iterator var9 = var8.iterator();

            while (var9.hasNext()) {
               var6.add(((TypeParameterDescriptor)var9.next()).getTypeConstructor());
            }

            return createByConstructorsMap$default(this, MapsKt.toMap(CollectionsKt.zip((List)var6, var2)), false, 2, null);
         }
      }

      @JvmStatic
      public final TypeConstructorSubstitution createByConstructorsMap(Map<TypeConstructor, ? extends TypeProjection> var1) {
         Intrinsics.checkNotNullParameter(var1, "map");
         return createByConstructorsMap$default(this, var1, false, 2, null);
      }

      @JvmStatic
      public final TypeConstructorSubstitution createByConstructorsMap(Map<TypeConstructor, ? extends TypeProjection> var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "map");
         return new TypeConstructorSubstitution(var1, var2) {
            final boolean $approximateCapturedTypes;
            final Map<TypeConstructor, TypeProjection> $map;

            {
               this.$map = var1;
               this.$approximateCapturedTypes = var2;
            }

            @Override
            public boolean approximateCapturedTypes() {
               return this.$approximateCapturedTypes;
            }

            @Override
            public TypeProjection get(TypeConstructor var1) {
               Intrinsics.checkNotNullParameter(var1, "key");
               return this.$map.get(var1);
            }

            @Override
            public boolean isEmpty() {
               return this.$map.isEmpty();
            }
         };
      }
   }
}
