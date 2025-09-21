package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

public final class SimpleClassicTypeSystemContext implements ClassicTypeSystemContext {
   public static final SimpleClassicTypeSystemContext INSTANCE = new SimpleClassicTypeSystemContext();

   private SimpleClassicTypeSystemContext() {
   }

   @Override
   public boolean areEqualTypeConstructors(TypeConstructorMarker var1, TypeConstructorMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.areEqualTypeConstructors(this, var1, var2);
   }

   @Override
   public int argumentsCount(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.argumentsCount(this, var1);
   }

   @Override
   public TypeArgumentListMarker asArgumentList(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asArgumentList(this, var1);
   }

   @Override
   public CapturedTypeMarker asCapturedType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asCapturedType(this, var1);
   }

   @Override
   public DefinitelyNotNullTypeMarker asDefinitelyNotNullType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asDefinitelyNotNullType(this, var1);
   }

   @Override
   public DynamicTypeMarker asDynamicType(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asDynamicType(this, var1);
   }

   @Override
   public FlexibleTypeMarker asFlexibleType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asFlexibleType(this, var1);
   }

   @Override
   public SimpleTypeMarker asSimpleType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asSimpleType(this, var1);
   }

   @Override
   public TypeArgumentMarker asTypeArgument(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.asTypeArgument(this, var1);
   }

   @Override
   public SimpleTypeMarker captureFromArguments(SimpleTypeMarker var1, CaptureStatus var2) {
      return ClassicTypeSystemContext.DefaultImpls.captureFromArguments(this, var1, var2);
   }

   @Override
   public CaptureStatus captureStatus(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.captureStatus(this, var1);
   }

   @Override
   public KotlinTypeMarker createFlexibleType(SimpleTypeMarker var1, SimpleTypeMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.createFlexibleType(this, var1, var2);
   }

   @Override
   public boolean doesFormSelfType(TypeParameterMarker var1, TypeConstructorMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.doesFormSelfType(this, var1, var2);
   }

   @Override
   public TypeArgumentMarker get(TypeArgumentListMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.get(this, var1, var2);
   }

   @Override
   public TypeArgumentMarker getArgument(KotlinTypeMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.getArgument(this, var1, var2);
   }

   @Override
   public FqNameUnsafe getClassFqNameUnsafe(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getClassFqNameUnsafe(this, var1);
   }

   @Override
   public TypeParameterMarker getParameter(TypeConstructorMarker var1, int var2) {
      return ClassicTypeSystemContext.DefaultImpls.getParameter(this, var1, var2);
   }

   @Override
   public PrimitiveType getPrimitiveArrayType(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getPrimitiveArrayType(this, var1);
   }

   @Override
   public PrimitiveType getPrimitiveType(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getPrimitiveType(this, var1);
   }

   @Override
   public KotlinTypeMarker getRepresentativeUpperBound(TypeParameterMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getRepresentativeUpperBound(this, var1);
   }

   @Override
   public KotlinTypeMarker getSubstitutedUnderlyingType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getSubstitutedUnderlyingType(this, var1);
   }

   @Override
   public KotlinTypeMarker getType(TypeArgumentMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getType(this, var1);
   }

   @Override
   public TypeParameterMarker getTypeParameter(TypeVariableTypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getTypeParameter(this, var1);
   }

   @Override
   public TypeParameterMarker getTypeParameterClassifier(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getTypeParameterClassifier(this, var1);
   }

   @Override
   public TypeVariance getVariance(TypeArgumentMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getVariance(this, var1);
   }

   @Override
   public TypeVariance getVariance(TypeParameterMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.getVariance(this, var1);
   }

   @Override
   public boolean hasAnnotation(KotlinTypeMarker var1, FqName var2) {
      return ClassicTypeSystemContext.DefaultImpls.hasAnnotation(this, var1, var2);
   }

   @Override
   public boolean identicalArguments(SimpleTypeMarker var1, SimpleTypeMarker var2) {
      return ClassicTypeSystemContext.DefaultImpls.identicalArguments(this, var1, var2);
   }

   @Override
   public KotlinTypeMarker intersectTypes(List<? extends KotlinTypeMarker> var1) {
      return ClassicTypeSystemContext.DefaultImpls.intersectTypes(this, var1);
   }

   @Override
   public boolean isAnyConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isAnyConstructor(this, var1);
   }

   @Override
   public boolean isClassTypeConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isClassTypeConstructor(this, var1);
   }

   @Override
   public boolean isCommonFinalClassConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isCommonFinalClassConstructor(this, var1);
   }

   @Override
   public boolean isDenotable(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isDenotable(this, var1);
   }

   @Override
   public boolean isError(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isError(this, var1);
   }

   @Override
   public boolean isInlineClass(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isInlineClass(this, var1);
   }

   @Override
   public boolean isIntegerLiteralTypeConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isIntegerLiteralTypeConstructor(this, var1);
   }

   @Override
   public boolean isIntersection(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isIntersection(this, var1);
   }

   @Override
   public boolean isMarkedNullable(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isMarkedNullable(this, var1);
   }

   @Override
   public boolean isMarkedNullable(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isMarkedNullable(this, var1);
   }

   @Override
   public boolean isNothingConstructor(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isNothingConstructor(this, var1);
   }

   @Override
   public boolean isNullableType(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isNullableType(this, var1);
   }

   @Override
   public boolean isPrimitiveType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isPrimitiveType(this, var1);
   }

   @Override
   public boolean isProjectionNotNull(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isProjectionNotNull(this, var1);
   }

   @Override
   public boolean isSingleClassifierType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isSingleClassifierType(this, var1);
   }

   @Override
   public boolean isStarProjection(TypeArgumentMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isStarProjection(this, var1);
   }

   @Override
   public boolean isStubType(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isStubType(this, var1);
   }

   @Override
   public boolean isUnderKotlinPackage(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.isUnderKotlinPackage(this, var1);
   }

   @Override
   public SimpleTypeMarker lowerBound(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.lowerBound(this, var1);
   }

   @Override
   public SimpleTypeMarker lowerBoundIfFlexible(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.lowerBoundIfFlexible(this, var1);
   }

   @Override
   public KotlinTypeMarker lowerType(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.lowerType(this, var1);
   }

   @Override
   public KotlinTypeMarker makeDefinitelyNotNullOrNotNull(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.makeDefinitelyNotNullOrNotNull(this, var1);
   }

   @Override
   public KotlinTypeMarker makeNullable(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.makeNullable(this, var1);
   }

   public AbstractTypeCheckerContext newBaseTypeCheckerContext(boolean var1, boolean var2) {
      return ClassicTypeSystemContext.DefaultImpls.newBaseTypeCheckerContext(this, var1, var2);
   }

   @Override
   public SimpleTypeMarker original(DefinitelyNotNullTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.original(this, var1);
   }

   @Override
   public int parametersCount(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.parametersCount(this, var1);
   }

   @Override
   public Collection<KotlinTypeMarker> possibleIntegerTypes(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.possibleIntegerTypes(this, var1);
   }

   @Override
   public TypeArgumentMarker projection(CapturedTypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.projection(this, var1);
   }

   @Override
   public int size(TypeArgumentListMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.size(this, var1);
   }

   @Override
   public Collection<KotlinTypeMarker> supertypes(TypeConstructorMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.supertypes(this, var1);
   }

   @Override
   public CapturedTypeConstructorMarker typeConstructor(CapturedTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, var1);
   }

   @Override
   public TypeConstructorMarker typeConstructor(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, var1);
   }

   @Override
   public TypeConstructorMarker typeConstructor(SimpleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, var1);
   }

   @Override
   public SimpleTypeMarker upperBound(FlexibleTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.upperBound(this, var1);
   }

   @Override
   public SimpleTypeMarker upperBoundIfFlexible(KotlinTypeMarker var1) {
      return ClassicTypeSystemContext.DefaultImpls.upperBoundIfFlexible(this, var1);
   }

   @Override
   public KotlinTypeMarker withNullability(KotlinTypeMarker var1, boolean var2) {
      return ClassicTypeSystemContext.DefaultImpls.withNullability(this, var1, var2);
   }

   @Override
   public SimpleTypeMarker withNullability(SimpleTypeMarker var1, boolean var2) {
      return ClassicTypeSystemContext.DefaultImpls.withNullability(this, var1, var2);
   }
}
