package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public abstract class TypeSubstitution {
   public static final TypeSubstitution.Companion Companion = new TypeSubstitution.Companion(null);
   public static final TypeSubstitution EMPTY = new TypeSubstitution() {
      public Void get(KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "key");
         return null;
      }

      @Override
      public boolean isEmpty() {
         return true;
      }

      @Override
      public String toString() {
         return "Empty TypeSubstitution";
      }
   };

   public boolean approximateCapturedTypes() {
      return false;
   }

   public boolean approximateContravariantCapturedTypes() {
      return false;
   }

   public final TypeSubstitutor buildSubstitutor() {
      TypeSubstitutor var1 = TypeSubstitutor.create(this);
      Intrinsics.checkNotNullExpressionValue(var1, "create(this)");
      return var1;
   }

   public Annotations filterAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      return var1;
   }

   public abstract TypeProjection get(KotlinType var1);

   public boolean isEmpty() {
      return false;
   }

   public KotlinType prepareTopLevelType(KotlinType var1, Variance var2) {
      Intrinsics.checkNotNullParameter(var1, "topLevelType");
      Intrinsics.checkNotNullParameter(var2, "position");
      return var1;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
