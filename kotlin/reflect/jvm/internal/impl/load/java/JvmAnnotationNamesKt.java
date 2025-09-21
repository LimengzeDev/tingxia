package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JvmAnnotationNamesKt {
   private static final FqName ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
   private static final FqName ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
   private static final FqName COMPATQUAL_NONNULL_ANNOTATION;
   private static final FqName COMPATQUAL_NULLABLE_ANNOTATION;
   private static final FqName JAVAX_CHECKFORNULL_ANNOTATION = new FqName("javax.annotation.CheckForNull");
   private static final FqName JAVAX_NONNULL_ANNOTATION;
   private static final FqName JSPECIFY_DEFAULT_NOT_NULL;
   private static final FqName JSPECIFY_NULLABLE;
   private static final FqName JSPECIFY_NULLNESS_UNKNOWN;
   private static final List<FqName> MUTABLE_ANNOTATIONS = CollectionsKt.listOf(
      new FqName[]{JvmAnnotationNames.JETBRAINS_MUTABLE_ANNOTATION, JvmAnnotationNames.MUTABLE_ANNOTATION}
   );
   private static final List<FqName> NOT_NULL_ANNOTATIONS;
   private static final Set<FqName> NULLABILITY_ANNOTATIONS;
   private static final List<FqName> NULLABLE_ANNOTATIONS;
   private static final List<FqName> READ_ONLY_ANNOTATIONS = CollectionsKt.listOf(
      new FqName[]{JvmAnnotationNames.JETBRAINS_READONLY_ANNOTATION, JvmAnnotationNames.READONLY_ANNOTATION}
   );

   static {
      FqName var2 = new FqName("org.jspecify.nullness.Nullable");
      JSPECIFY_NULLABLE = var2;
      FqName var7 = new FqName("org.jspecify.nullness.NullnessUnspecified");
      JSPECIFY_NULLNESS_UNKNOWN = var7;
      FqName var0 = new FqName("org.jspecify.nullness.NullMarked");
      JSPECIFY_DEFAULT_NOT_NULL = var0;
      List var4 = CollectionsKt.listOf(
         new FqName[]{
            JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION,
            new FqName("androidx.annotation.Nullable"),
            new FqName("androidx.annotation.Nullable"),
            new FqName("android.annotation.Nullable"),
            new FqName("com.android.annotations.Nullable"),
            new FqName("org.eclipse.jdt.annotation.Nullable"),
            new FqName("org.checkerframework.checker.nullness.qual.Nullable"),
            new FqName("javax.annotation.Nullable"),
            new FqName("javax.annotation.CheckForNull"),
            new FqName("edu.umd.cs.findbugs.annotations.CheckForNull"),
            new FqName("edu.umd.cs.findbugs.annotations.Nullable"),
            new FqName("edu.umd.cs.findbugs.annotations.PossiblyNull"),
            new FqName("io.reactivex.annotations.Nullable")
         }
      );
      NULLABLE_ANNOTATIONS = var4;
      FqName var6 = new FqName("javax.annotation.Nonnull");
      JAVAX_NONNULL_ANNOTATION = var6;
      List var9 = CollectionsKt.listOf(
         new FqName[]{
            JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION,
            new FqName("edu.umd.cs.findbugs.annotations.NonNull"),
            new FqName("androidx.annotation.NonNull"),
            new FqName("androidx.annotation.NonNull"),
            new FqName("android.annotation.NonNull"),
            new FqName("com.android.annotations.NonNull"),
            new FqName("org.eclipse.jdt.annotation.NonNull"),
            new FqName("org.checkerframework.checker.nullness.qual.NonNull"),
            new FqName("lombok.NonNull"),
            new FqName("io.reactivex.annotations.NonNull")
         }
      );
      NOT_NULL_ANNOTATIONS = var9;
      FqName var1 = new FqName("org.checkerframework.checker.nullness.compatqual.NullableDecl");
      COMPATQUAL_NULLABLE_ANNOTATION = var1;
      FqName var3 = new FqName("org.checkerframework.checker.nullness.compatqual.NonNullDecl");
      COMPATQUAL_NONNULL_ANNOTATION = var3;
      FqName var8 = new FqName("androidx.annotation.RecentlyNullable");
      ANDROIDX_RECENTLY_NULLABLE_ANNOTATION = var8;
      FqName var5 = new FqName("androidx.annotation.RecentlyNonNull");
      ANDROIDX_RECENTLY_NON_NULL_ANNOTATION = var5;
      NULLABILITY_ANNOTATIONS = SetsKt.plus(
         SetsKt.plus(
            SetsKt.plus(
               SetsKt.plus(
                  SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(new LinkedHashSet<>(), var4), var6), var9), var1), var3), var8), var5
               ),
               var2
            ),
            var7
         ),
         var0
      );
   }

   public static final FqName getANDROIDX_RECENTLY_NON_NULL_ANNOTATION() {
      return ANDROIDX_RECENTLY_NON_NULL_ANNOTATION;
   }

   public static final FqName getANDROIDX_RECENTLY_NULLABLE_ANNOTATION() {
      return ANDROIDX_RECENTLY_NULLABLE_ANNOTATION;
   }

   public static final FqName getCOMPATQUAL_NONNULL_ANNOTATION() {
      return COMPATQUAL_NONNULL_ANNOTATION;
   }

   public static final FqName getCOMPATQUAL_NULLABLE_ANNOTATION() {
      return COMPATQUAL_NULLABLE_ANNOTATION;
   }

   public static final FqName getJAVAX_CHECKFORNULL_ANNOTATION() {
      return JAVAX_CHECKFORNULL_ANNOTATION;
   }

   public static final FqName getJAVAX_NONNULL_ANNOTATION() {
      return JAVAX_NONNULL_ANNOTATION;
   }

   public static final FqName getJSPECIFY_DEFAULT_NOT_NULL() {
      return JSPECIFY_DEFAULT_NOT_NULL;
   }

   public static final FqName getJSPECIFY_NULLABLE() {
      return JSPECIFY_NULLABLE;
   }

   public static final FqName getJSPECIFY_NULLNESS_UNKNOWN() {
      return JSPECIFY_NULLNESS_UNKNOWN;
   }

   public static final List<FqName> getMUTABLE_ANNOTATIONS() {
      return MUTABLE_ANNOTATIONS;
   }

   public static final List<FqName> getNOT_NULL_ANNOTATIONS() {
      return NOT_NULL_ANNOTATIONS;
   }

   public static final List<FqName> getNULLABLE_ANNOTATIONS() {
      return NULLABLE_ANNOTATIONS;
   }

   public static final List<FqName> getREAD_ONLY_ANNOTATIONS() {
      return READ_ONLY_ANNOTATIONS;
   }
}
