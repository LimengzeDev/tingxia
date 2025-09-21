package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NewCapturedTypeConstructor implements CapturedTypeConstructor {
   private final Lazy _supertypes$delegate;
   private final NewCapturedTypeConstructor original;
   private final TypeProjection projection;
   private Function0<? extends List<? extends UnwrappedType>> supertypesComputation;
   private final TypeParameterDescriptor typeParameter;

   public NewCapturedTypeConstructor(TypeProjection var1, List<? extends UnwrappedType> var2, NewCapturedTypeConstructor var3) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      Intrinsics.checkNotNullParameter(var2, "supertypes");
      this(var1, (Function0)(new Function0<List<? extends UnwrappedType>>(var2) {
         final List<UnwrappedType> $supertypes;

         {
            this.$supertypes = var1;
         }

         public final List<UnwrappedType> invoke() {
            return this.$supertypes;
         }
      }), var3, null, 8, null);
   }

   public NewCapturedTypeConstructor(
      TypeProjection var1, Function0<? extends List<? extends UnwrappedType>> var2, NewCapturedTypeConstructor var3, TypeParameterDescriptor var4
   ) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      super();
      this.projection = var1;
      this.supertypesComputation = var2;
      this.original = var3;
      this.typeParameter = var4;
      this._supertypes$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<List<? extends UnwrappedType>>(this) {
         final NewCapturedTypeConstructor this$0;

         {
            this.this$0 = var1;
         }

         public final List<UnwrappedType> invoke() {
            Function0 var1 = this.this$0.supertypesComputation;
            List var2;
            if (var1 == null) {
               var2 = null;
            } else {
               var2 = (List)var1.invoke();
            }

            return var2;
         }
      }));
   }

   private final List<UnwrappedType> get_supertypes() {
      return (List<UnwrappedType>)this._supertypes$delegate.getValue();
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else {
         Class var4 = this.getClass();
         Class var3;
         if (var1 == null) {
            var3 = null;
         } else {
            var3 = var1.getClass();
         }

         if (!Intrinsics.areEqual(var4, var3)) {
            return false;
         } else {
            Objects.requireNonNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
            NewCapturedTypeConstructor var6 = var1;
            NewCapturedTypeConstructor var7 = this.original;
            var1 = var7;
            if (var7 == null) {
               var1 = this;
            }

            NewCapturedTypeConstructor var8 = var6.original;
            if (var8 != null) {
               var6 = var8;
            }

            if (var1 != var6) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   @Override
   public KotlinBuiltIns getBuiltIns() {
      KotlinType var1 = this.getProjection().getType();
      Intrinsics.checkNotNullExpressionValue(var1, "projection.type");
      return TypeUtilsKt.getBuiltIns(var1);
   }

   @Override
   public ClassifierDescriptor getDeclarationDescriptor() {
      return null;
   }

   @Override
   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   @Override
   public TypeProjection getProjection() {
      return this.projection;
   }

   public List<UnwrappedType> getSupertypes() {
      List var2 = this.get_supertypes();
      List var1 = var2;
      if (var2 == null) {
         var1 = CollectionsKt.emptyList();
      }

      return var1;
   }

   @Override
   public int hashCode() {
      NewCapturedTypeConstructor var2 = this.original;
      int var1;
      if (var2 == null) {
         var1 = super.hashCode();
      } else {
         var1 = var2.hashCode();
      }

      return var1;
   }

   public final void initializeSupertypes(List<? extends UnwrappedType> var1) {
      Intrinsics.checkNotNullParameter(var1, "supertypes");
      this.supertypesComputation = (Function0<? extends List<? extends UnwrappedType>>)(new Function0<List<? extends UnwrappedType>>(var1) {
         final List<UnwrappedType> $supertypes;

         {
            this.$supertypes = var1;
         }

         public final List<UnwrappedType> invoke() {
            return this.$supertypes;
         }
      });
   }

   @Override
   public boolean isDenotable() {
      return false;
   }

   public NewCapturedTypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      TypeProjection var4 = this.getProjection().refine(var1);
      Intrinsics.checkNotNullExpressionValue(var4, "projection.refine(kotlinTypeRefiner)");
      Function0 var5;
      if (this.supertypesComputation == null) {
         var5 = null;
      } else {
         var5 = (Function0)(new Function0<List<? extends UnwrappedType>>(this, var1) {
            final KotlinTypeRefiner $kotlinTypeRefiner;
            final NewCapturedTypeConstructor this$0;

            {
               this.this$0 = var1;
               this.$kotlinTypeRefiner = var2;
            }

            public final List<UnwrappedType> invoke() {
               Iterable var3 = this.this$0.getSupertypes();
               KotlinTypeRefiner var2 = this.$kotlinTypeRefiner;
               Collection var1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
               Iterator var4 = var3.iterator();

               while (var4.hasNext()) {
                  var1.add(((UnwrappedType)var4.next()).refine(var2));
               }

               return (List<UnwrappedType>)var1;
            }
         });
      }

      NewCapturedTypeConstructor var3 = this.original;
      NewCapturedTypeConstructor var2 = var3;
      if (var3 == null) {
         var2 = this;
      }

      return new NewCapturedTypeConstructor(var4, var5, var2, this.typeParameter);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CapturedType(");
      var1.append(this.getProjection());
      var1.append(')');
      return var1.toString();
   }
}
