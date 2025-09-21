package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeMappingMode {
   public static final TypeMappingMode CLASS_DECLARATION;
   public static final TypeMappingMode.Companion Companion = new TypeMappingMode.Companion(null);
   public static final TypeMappingMode DEFAULT;
   public static final TypeMappingMode DEFAULT_UAST;
   public static final TypeMappingMode GENERIC_ARGUMENT;
   public static final TypeMappingMode GENERIC_ARGUMENT_UAST;
   public static final TypeMappingMode RETURN_TYPE_BOXED = new TypeMappingMode(false, true, false, false, false, null, false, null, null, false, 1021, null);
   public static final TypeMappingMode SUPER_TYPE;
   public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
   public static final TypeMappingMode VALUE_FOR_ANNOTATION;
   private final TypeMappingMode genericArgumentMode;
   private final TypeMappingMode genericContravariantArgumentMode;
   private final TypeMappingMode genericInvariantArgumentMode;
   private final boolean isForAnnotationParameter;
   private final boolean kotlinCollectionsToJavaCollections;
   private final boolean mapTypeAliases;
   private final boolean needInlineClassWrapping;
   private final boolean needPrimitiveBoxing;
   private final boolean skipDeclarationSiteWildcards;
   private final boolean skipDeclarationSiteWildcardsIfPossible;

   static {
      TypeMappingMode var1 = new TypeMappingMode(false, false, false, false, false, null, false, null, null, false, 1023, null);
      GENERIC_ARGUMENT = var1;
      TypeMappingMode var0 = new TypeMappingMode(false, false, false, false, false, null, false, null, null, true, 511, null);
      GENERIC_ARGUMENT_UAST = var0;
      DEFAULT = new TypeMappingMode(false, false, false, false, false, var1, false, null, null, false, 988, null);
      DEFAULT_UAST = new TypeMappingMode(false, false, false, false, false, var0, false, null, null, true, 476, null);
      CLASS_DECLARATION = new TypeMappingMode(false, true, false, false, false, var1, false, null, null, false, 988, null);
      SUPER_TYPE = new TypeMappingMode(false, false, false, true, false, var1, false, null, null, false, 983, null);
      SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(false, false, false, true, false, var1, false, null, null, false, 919, null);
      VALUE_FOR_ANNOTATION = new TypeMappingMode(false, false, true, false, false, var1, false, null, null, false, 984, null);
   }

   public TypeMappingMode() {
      this(false, false, false, false, false, null, false, null, null, false, 1023, null);
   }

   public TypeMappingMode(
      boolean var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      TypeMappingMode var6,
      boolean var7,
      TypeMappingMode var8,
      TypeMappingMode var9,
      boolean var10
   ) {
      this.needPrimitiveBoxing = var1;
      this.needInlineClassWrapping = var2;
      this.isForAnnotationParameter = var3;
      this.skipDeclarationSiteWildcards = var4;
      this.skipDeclarationSiteWildcardsIfPossible = var5;
      this.genericArgumentMode = var6;
      this.kotlinCollectionsToJavaCollections = var7;
      this.genericContravariantArgumentMode = var8;
      this.genericInvariantArgumentMode = var9;
      this.mapTypeAliases = var10;
   }

   public final boolean getKotlinCollectionsToJavaCollections() {
      return this.kotlinCollectionsToJavaCollections;
   }

   public final boolean getMapTypeAliases() {
      return this.mapTypeAliases;
   }

   public final boolean getNeedInlineClassWrapping() {
      return this.needInlineClassWrapping;
   }

   public final boolean getNeedPrimitiveBoxing() {
      return this.needPrimitiveBoxing;
   }

   public final boolean isForAnnotationParameter() {
      return this.isForAnnotationParameter;
   }

   public final TypeMappingMode toGenericArgumentMode(Variance var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "effectiveVariance");
      if (!var2 || !this.isForAnnotationParameter) {
         int var3 = TypeMappingMode.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               TypeMappingMode var4 = this.genericArgumentMode;
               if (var4 != null) {
                  return var4;
               }
            } else {
               TypeMappingMode var6 = this.genericInvariantArgumentMode;
               if (var6 != null) {
                  return var6;
               }
            }
         } else {
            TypeMappingMode var7 = this.genericContravariantArgumentMode;
            if (var7 != null) {
               return var7;
            }
         }
      }

      return this;
   }

   public final TypeMappingMode wrapInlineClassesMode() {
      return new TypeMappingMode(
         this.needPrimitiveBoxing,
         true,
         this.isForAnnotationParameter,
         this.skipDeclarationSiteWildcards,
         this.skipDeclarationSiteWildcardsIfPossible,
         this.genericArgumentMode,
         this.kotlinCollectionsToJavaCollections,
         this.genericContravariantArgumentMode,
         this.genericInvariantArgumentMode,
         false,
         512,
         null
      );
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
