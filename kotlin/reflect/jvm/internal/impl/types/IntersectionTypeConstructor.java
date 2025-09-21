package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;

public final class IntersectionTypeConstructor implements TypeConstructor, IntersectionTypeConstructorMarker {
   private KotlinType alternative;
   private final int hashCode;
   private final LinkedHashSet<KotlinType> intersectedTypes;

   public IntersectionTypeConstructor(Collection<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "typesToIntersect");
      super();
      var1.isEmpty();
      LinkedHashSet var2 = new LinkedHashSet(var1);
      this.intersectedTypes = var2;
      this.hashCode = var2.hashCode();
   }

   private IntersectionTypeConstructor(Collection<? extends KotlinType> var1, KotlinType var2) {
      this(var1);
      this.alternative = var2;
   }

   private final String makeDebugNameForIntersectionType(Iterable<? extends KotlinType> var1) {
      return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(var1, new Comparator<T>() {
         @Override
         public final int compare(T var1, T var2) {
            return ComparisonsKt.compareValues(((KotlinType)var1).toString(), ((KotlinType)var2).toString());
         }
      }), " & ", "{", "}", 0, null, null, 56, null);
   }

   public final MemberScope createScopeForKotlinType() {
      return TypeIntersectionScope.Companion.create("member scope for intersection type", this.intersectedTypes);
   }

   public final SimpleType createType() {
      KotlinTypeFactory var1 = KotlinTypeFactory.INSTANCE;
      return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(
         Annotations.Companion.getEMPTY(),
         this,
         CollectionsKt.emptyList(),
         false,
         this.createScopeForKotlinType(),
         (Function1<? super KotlinTypeRefiner, ? extends SimpleType>)(new Function1<KotlinTypeRefiner, SimpleType>(this) {
            final IntersectionTypeConstructor this$0;

            {
               this.this$0 = var1;
            }

            public final SimpleType invoke(KotlinTypeRefiner var1) {
               Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
               return this.this$0.refine(var1).createType();
            }
         })
      );
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof IntersectionTypeConstructor)
            ? false
            : Intrinsics.areEqual(this.intersectedTypes, ((IntersectionTypeConstructor)var1).intersectedTypes);
      }
   }

   public final KotlinType getAlternativeType() {
      return this.alternative;
   }

   @Override
   public KotlinBuiltIns getBuiltIns() {
      KotlinBuiltIns var1 = this.intersectedTypes.iterator().next().getConstructor().getBuiltIns();
      Intrinsics.checkNotNullExpressionValue(var1, "intersectedTypes.iterator().next().constructor.builtIns");
      return var1;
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
   public Collection<KotlinType> getSupertypes() {
      return this.intersectedTypes;
   }

   @Override
   public int hashCode() {
      return this.hashCode;
   }

   @Override
   public boolean isDenotable() {
      return false;
   }

   public IntersectionTypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      Iterable var4 = this.getSupertypes();
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
      Iterator var10 = var4.iterator();

      boolean var2;
      for (var2 = false; var10.hasNext(); var2 = true) {
         var3.add(((KotlinType)var10.next()).refine(var1));
      }

      List var5 = (List)var3;
      KotlinType var11 = null;
      IntersectionTypeConstructor var8 = null;
      IntersectionTypeConstructor var6;
      if (!var2) {
         var6 = var11;
      } else {
         var11 = this.getAlternativeType();
         KotlinType var7;
         if (var11 == null) {
            var7 = var8;
         } else {
            var7 = var11.refine(var1);
         }

         var6 = new IntersectionTypeConstructor(var5).setAlternative(var7);
      }

      var8 = var6;
      if (var6 == null) {
         var8 = this;
      }

      return var8;
   }

   public final IntersectionTypeConstructor setAlternative(KotlinType var1) {
      return new IntersectionTypeConstructor(this.intersectedTypes, var1);
   }

   @Override
   public String toString() {
      return this.makeDebugNameForIntersectionType(this.intersectedTypes);
   }
}
