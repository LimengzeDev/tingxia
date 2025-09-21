package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public final class TypeAliasExpansion {
   public static final TypeAliasExpansion.Companion Companion = new TypeAliasExpansion.Companion(null);
   private final List<TypeProjection> arguments;
   private final TypeAliasDescriptor descriptor;
   private final Map<TypeParameterDescriptor, TypeProjection> mapping;
   private final TypeAliasExpansion parent;

   private TypeAliasExpansion(
      TypeAliasExpansion var1, TypeAliasDescriptor var2, List<? extends TypeProjection> var3, Map<TypeParameterDescriptor, ? extends TypeProjection> var4
   ) {
      this.parent = var1;
      this.descriptor = var2;
      this.arguments = var3;
      this.mapping = var4;
   }

   public final List<TypeProjection> getArguments() {
      return this.arguments;
   }

   public final TypeAliasDescriptor getDescriptor() {
      return this.descriptor;
   }

   public final TypeProjection getReplacement(TypeConstructor var1) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      ClassifierDescriptor var2 = var1.getDeclarationDescriptor();
      TypeProjection var3;
      if (var2 instanceof TypeParameterDescriptor) {
         var3 = this.mapping.get(var2);
      } else {
         var3 = null;
      }

      return var3;
   }

   public final boolean isRecursion(TypeAliasDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      boolean var2 = Intrinsics.areEqual(this.descriptor, var1);
      boolean var3 = false;
      if (!var2) {
         TypeAliasExpansion var4 = this.parent;
         if (var4 == null) {
            var2 = false;
         } else {
            var2 = var4.isRecursion(var1);
         }

         if (!var2) {
            return var3;
         }
      }

      return true;
   }

   public static final class Companion {
      private Companion() {
      }

      public final TypeAliasExpansion create(TypeAliasExpansion var1, TypeAliasDescriptor var2, List<? extends TypeProjection> var3) {
         Intrinsics.checkNotNullParameter(var2, "typeAliasDescriptor");
         Intrinsics.checkNotNullParameter(var3, "arguments");
         List var4 = var2.getTypeConstructor().getParameters();
         Intrinsics.checkNotNullExpressionValue(var4, "typeAliasDescriptor.typeConstructor.parameters");
         Iterable var5 = var4;
         Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10));
         Iterator var7 = var5.iterator();

         while (var7.hasNext()) {
            var6.add(((TypeParameterDescriptor)var7.next()).getOriginal());
         }

         return new TypeAliasExpansion(var1, var2, var3, MapsKt.toMap(CollectionsKt.zip((List)var6, var3)), null);
      }
   }
}
