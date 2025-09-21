package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt;

public final class FindClassInModuleKt {
   public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      ClassifierDescriptor var2 = findClassifierAcrossModuleDependencies(var0, var1);
      ClassDescriptor var3;
      if (var2 instanceof ClassDescriptor) {
         var3 = (ClassDescriptor)var2;
      } else {
         var3 = null;
      }

      return var3;
   }

   public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      ModuleDescriptor var2 = ResolutionAnchorProviderKt.getResolutionAnchorIfAny(var0);
      Object var4 = null;
      ClassifierDescriptor var7;
      if (var2 == null) {
         FqName var21 = var1.getPackageFqName();
         Intrinsics.checkNotNullExpressionValue(var21, "classId.packageFqName");
         PackageViewDescriptor var22 = var0.getPackage(var21);
         List var6 = var1.getRelativeClassName().pathSegments();
         Intrinsics.checkNotNullExpressionValue(var6, "classId.relativeClassName.pathSegments()");
         MemberScope var23 = var22.getMemberScope();
         MemberScope var15 = CollectionsKt.first(var6);
         Intrinsics.checkNotNullExpressionValue(var15, "segments.first()");
         var15 = var23.getContributedClassifier((Name)var15, NoLookupLocation.FROM_DESERIALIZATION);
         if (var15 == null) {
            var7 = (ClassifierDescriptor)var4;
         } else {
            Iterator var24 = var6.subList(1, var6.size()).iterator();

            while (true) {
               var7 = (ClassifierDescriptor)var15;
               if (!var24.hasNext()) {
                  break;
               }

               Name var8 = (Name)var24.next();
               if (!(var15 instanceof ClassDescriptor)) {
                  var7 = (ClassifierDescriptor)var4;
                  break;
               }

               var15 = ((ClassDescriptor)var15).getUnsubstitutedInnerClassesScope();
               Intrinsics.checkNotNullExpressionValue(var8, "name");
               ClassifierDescriptor var9 = var15.getContributedClassifier(var8, NoLookupLocation.FROM_DESERIALIZATION);
               ClassDescriptor var10;
               if (var9 instanceof ClassDescriptor) {
                  var10 = (ClassDescriptor)var9;
               } else {
                  var10 = null;
               }

               if (var10 == null) {
                  var7 = (ClassifierDescriptor)var4;
                  break;
               }

               var15 = var10;
            }
         }
      } else {
         ClassifierDescriptor var36;
         label72: {
            FqName var3 = var1.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var3, "classId.packageFqName");
            PackageViewDescriptor var25 = var2.getPackage(var3);
            List var35 = var1.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(var35, "classId.relativeClassName.pathSegments()");
            MemberScope var26 = var25.getMemberScope();
            Iterator var5 = CollectionsKt.first(var35);
            Intrinsics.checkNotNullExpressionValue(var5, "segments.first()");
            ClassifierDescriptor var27 = var26.getContributedClassifier((Name)var5, NoLookupLocation.FROM_DESERIALIZATION);
            if (var27 != null) {
               var5 = var35.subList(1, var35.size()).iterator();

               while (true) {
                  var36 = var27;
                  if (!var5.hasNext()) {
                     break label72;
                  }

                  Name var37 = (Name)var5.next();
                  if (!(var27 instanceof ClassDescriptor)) {
                     break;
                  }

                  MemberScope var28 = ((ClassDescriptor)var27).getUnsubstitutedInnerClassesScope();
                  Intrinsics.checkNotNullExpressionValue(var37, "name");
                  ClassifierDescriptor var29 = var28.getContributedClassifier(var37, NoLookupLocation.FROM_DESERIALIZATION);
                  ClassDescriptor var30;
                  if (var29 instanceof ClassDescriptor) {
                     var30 = (ClassDescriptor)var29;
                  } else {
                     var30 = null;
                  }

                  if (var30 == null) {
                     break;
                  }

                  var27 = var30;
               }
            }

            var36 = null;
         }

         if (var36 == null) {
            FqName var31 = var1.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var31, "classId.packageFqName");
            PackageViewDescriptor var32 = var0.getPackage(var31);
            List var11 = var1.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(var11, "classId.relativeClassName.pathSegments()");
            MemberScope var18 = var32.getMemberScope();
            Iterator var33 = CollectionsKt.first(var11);
            Intrinsics.checkNotNullExpressionValue(var33, "segments.first()");
            ClassifierDescriptor var19 = var18.getContributedClassifier((Name)var33, NoLookupLocation.FROM_DESERIALIZATION);
            if (var19 == null) {
               var7 = (ClassifierDescriptor)var4;
            } else {
               var33 = var11.subList(1, var11.size()).iterator();

               while (true) {
                  var7 = var19;
                  if (!var33.hasNext()) {
                     break;
                  }

                  Name var12 = (Name)var33.next();
                  if (!(var19 instanceof ClassDescriptor)) {
                     var7 = (ClassifierDescriptor)var4;
                     break;
                  }

                  MemberScope var20 = ((ClassDescriptor)var19).getUnsubstitutedInnerClassesScope();
                  Intrinsics.checkNotNullExpressionValue(var12, "name");
                  ClassifierDescriptor var13 = var20.getContributedClassifier(var12, NoLookupLocation.FROM_DESERIALIZATION);
                  ClassDescriptor var14;
                  if (var13 instanceof ClassDescriptor) {
                     var14 = (ClassDescriptor)var13;
                  } else {
                     var14 = null;
                  }

                  if (var14 == null) {
                     var7 = (ClassifierDescriptor)var4;
                     break;
                  }

                  var19 = var14;
               }
            }
         } else {
            var7 = var36;
         }
      }

      return var7;
   }

   public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor var0, ClassId var1, NotFoundClasses var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      ClassDescriptor var3 = findClassAcrossModuleDependencies(var0, var1);
      return var3 != null
         ? var3
         : var2.getClass(var1, SequencesKt.toList(SequencesKt.map(SequencesKt.generateSequence(var1, <unrepresentable>.INSTANCE), <unrepresentable>.INSTANCE)));
   }

   public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      ClassifierDescriptor var2 = findClassifierAcrossModuleDependencies(var0, var1);
      TypeAliasDescriptor var3;
      if (var2 instanceof TypeAliasDescriptor) {
         var3 = (TypeAliasDescriptor)var2;
      } else {
         var3 = null;
      }

      return var3;
   }
}
