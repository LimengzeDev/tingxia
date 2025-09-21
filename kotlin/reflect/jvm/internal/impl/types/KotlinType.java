package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.StrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public abstract class KotlinType implements Annotated, KotlinTypeMarker {
   private int cachedHashCode;

   private KotlinType() {
   }

   private final int computeHashCode() {
      return KotlinTypeKt.isError(this)
         ? super.hashCode()
         : (this.getConstructor().hashCode() * 31 + this.getArguments().hashCode()) * 31 + this.isMarkedNullable();
   }

   @Override
   public final boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof KotlinType)) {
         return false;
      } else {
         boolean var3 = this.isMarkedNullable();
         var1 = var1;
         if (var3 != var1.isMarkedNullable() || !StrictEqualityTypeChecker.INSTANCE.strictEqualTypes(this.unwrap(), var1.unwrap())) {
            var2 = false;
         }

         return var2;
      }
   }

   public abstract List<TypeProjection> getArguments();

   public abstract TypeConstructor getConstructor();

   public abstract MemberScope getMemberScope();

   @Override
   public final int hashCode() {
      int var1 = this.cachedHashCode;
      if (var1 != 0) {
         return var1;
      } else {
         var1 = this.computeHashCode();
         this.cachedHashCode = var1;
         return var1;
      }
   }

   public abstract boolean isMarkedNullable();

   public abstract KotlinType refine(KotlinTypeRefiner var1);

   public abstract UnwrappedType unwrap();
}
