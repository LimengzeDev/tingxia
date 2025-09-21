package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public abstract class AbstractTypeCheckerContext implements TypeSystemContext {
   private int argumentsDepth;
   private ArrayDeque<SimpleTypeMarker> supertypesDeque;
   private boolean supertypesLocked;
   private Set<SimpleTypeMarker> supertypesSet;

   public Boolean addSubtypeConstraint(KotlinTypeMarker var1, KotlinTypeMarker var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "subType");
      Intrinsics.checkNotNullParameter(var2, "superType");
      return null;
   }

   public final void clear() {
      ArrayDeque var1 = this.supertypesDeque;
      Intrinsics.checkNotNull(var1);
      var1.clear();
      Set var2 = this.supertypesSet;
      Intrinsics.checkNotNull(var2);
      var2.clear();
      this.supertypesLocked = false;
   }

   public boolean customIsSubtypeOf(KotlinTypeMarker var1, KotlinTypeMarker var2) {
      Intrinsics.checkNotNullParameter(var1, "subType");
      Intrinsics.checkNotNullParameter(var2, "superType");
      return true;
   }

   public List<SimpleTypeMarker> fastCorrespondingSupertypes(SimpleTypeMarker var1, TypeConstructorMarker var2) {
      return TypeSystemContext.DefaultImpls.fastCorrespondingSupertypes(this, var1, var2);
   }

   @Override
   public TypeArgumentMarker get(TypeArgumentListMarker var1, int var2) {
      return TypeSystemContext.DefaultImpls.get(this, var1, var2);
   }

   public TypeArgumentMarker getArgumentOrNull(SimpleTypeMarker var1, int var2) {
      return TypeSystemContext.DefaultImpls.getArgumentOrNull(this, var1, var2);
   }

   public AbstractTypeCheckerContext.LowerCapturedTypePolicy getLowerCapturedTypePolicy(SimpleTypeMarker var1, CapturedTypeMarker var2) {
      Intrinsics.checkNotNullParameter(var1, "subType");
      Intrinsics.checkNotNullParameter(var2, "superType");
      return AbstractTypeCheckerContext.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
   }

   public final ArrayDeque<SimpleTypeMarker> getSupertypesDeque() {
      return this.supertypesDeque;
   }

   public final Set<SimpleTypeMarker> getSupertypesSet() {
      return this.supertypesSet;
   }

   public boolean hasFlexibleNullability(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.hasFlexibleNullability(this, var1);
   }

   @Override
   public boolean identicalArguments(SimpleTypeMarker var1, SimpleTypeMarker var2) {
      return TypeSystemContext.DefaultImpls.identicalArguments(this, var1, var2);
   }

   public final void initialize() {
      this.supertypesLocked = true;
      if (this.supertypesDeque == null) {
         this.supertypesDeque = new ArrayDeque<>(4);
      }

      if (this.supertypesSet == null) {
         this.supertypesSet = SmartSet.Companion.create();
      }
   }

   public abstract boolean isAllowedTypeVariable(KotlinTypeMarker var1);

   public boolean isClassType(SimpleTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.isClassType(this, var1);
   }

   public boolean isDefinitelyNotNullType(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.isDefinitelyNotNullType(this, var1);
   }

   public boolean isDynamic(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.isDynamic(this, var1);
   }

   public abstract boolean isErrorTypeEqualsToAnything();

   public boolean isIntegerLiteralType(SimpleTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.isIntegerLiteralType(this, var1);
   }

   @Override
   public boolean isMarkedNullable(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.isMarkedNullable(this, var1);
   }

   public boolean isNothing(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.isNothing(this, var1);
   }

   public abstract boolean isStubTypeEqualsToAnything();

   @Override
   public SimpleTypeMarker lowerBoundIfFlexible(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.lowerBoundIfFlexible(this, var1);
   }

   public KotlinTypeMarker prepareType(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return var1;
   }

   public KotlinTypeMarker refineType(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return var1;
   }

   @Override
   public int size(TypeArgumentListMarker var1) {
      return TypeSystemContext.DefaultImpls.size(this, var1);
   }

   public abstract AbstractTypeCheckerContext.SupertypesPolicy substitutionSupertypePolicy(SimpleTypeMarker var1);

   @Override
   public TypeConstructorMarker typeConstructor(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.typeConstructor(this, var1);
   }

   @Override
   public SimpleTypeMarker upperBoundIfFlexible(KotlinTypeMarker var1) {
      return TypeSystemContext.DefaultImpls.upperBoundIfFlexible(this, var1);
   }

   public static enum LowerCapturedTypePolicy {
      CHECK_ONLY_LOWER,
      CHECK_SUBTYPE_AND_LOWER,
      SKIP_LOWER;
      private static final AbstractTypeCheckerContext.LowerCapturedTypePolicy[] $VALUES = $values();
   }

   public abstract static class SupertypesPolicy {
      private SupertypesPolicy() {
      }

      public abstract SimpleTypeMarker transformType(AbstractTypeCheckerContext var1, KotlinTypeMarker var2);

      public abstract static class DoCustomTransform extends AbstractTypeCheckerContext.SupertypesPolicy {
         public DoCustomTransform() {
            super(null);
         }
      }

      public static final class LowerIfFlexible extends AbstractTypeCheckerContext.SupertypesPolicy {
         public static final AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible INSTANCE = new AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible();

         private LowerIfFlexible() {
            super(null);
         }

         @Override
         public SimpleTypeMarker transformType(AbstractTypeCheckerContext var1, KotlinTypeMarker var2) {
            Intrinsics.checkNotNullParameter(var1, "context");
            Intrinsics.checkNotNullParameter(var2, "type");
            return var1.lowerBoundIfFlexible(var2);
         }
      }

      public static final class None extends AbstractTypeCheckerContext.SupertypesPolicy {
         public static final AbstractTypeCheckerContext.SupertypesPolicy.None INSTANCE = new AbstractTypeCheckerContext.SupertypesPolicy.None();

         private None() {
            super(null);
         }

         public Void transformType(AbstractTypeCheckerContext var1, KotlinTypeMarker var2) {
            Intrinsics.checkNotNullParameter(var1, "context");
            Intrinsics.checkNotNullParameter(var2, "type");
            throw new UnsupportedOperationException("Should not be called");
         }
      }

      public static final class UpperIfFlexible extends AbstractTypeCheckerContext.SupertypesPolicy {
         public static final AbstractTypeCheckerContext.SupertypesPolicy.UpperIfFlexible INSTANCE = new AbstractTypeCheckerContext.SupertypesPolicy.UpperIfFlexible();

         private UpperIfFlexible() {
            super(null);
         }

         @Override
         public SimpleTypeMarker transformType(AbstractTypeCheckerContext var1, KotlinTypeMarker var2) {
            Intrinsics.checkNotNullParameter(var1, "context");
            Intrinsics.checkNotNullParameter(var2, "type");
            return var1.upperBoundIfFlexible(var2);
         }
      }
   }
}
