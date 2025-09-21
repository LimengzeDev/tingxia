package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class DescriptorUtilKt {
   public static final ClassDescriptor resolveClassByFqName(ModuleDescriptor var0, FqName var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "lookupLocation");
      boolean var3 = var1.isRoot();
      Object var5 = null;
      if (var3) {
         return null;
      } else {
         FqName var4 = var1.parent();
         Intrinsics.checkNotNullExpressionValue(var4, "fqName.parent()");
         MemberScope var6 = var0.getPackage(var4).getMemberScope();
         Name var12 = var1.shortName();
         Intrinsics.checkNotNullExpressionValue(var12, "fqName.shortName()");
         ClassifierDescriptor var13 = var6.getContributedClassifier(var12, var2);
         ClassDescriptor var14;
         if (var13 instanceof ClassDescriptor) {
            var14 = (ClassDescriptor)var13;
         } else {
            var14 = null;
         }

         if (var14 != null) {
            return var14;
         } else {
            label27: {
               var4 = var1.parent();
               Intrinsics.checkNotNullExpressionValue(var4, "fqName.parent()");
               ClassDescriptor var7 = resolveClassByFqName(var0, var4, var2);
               if (var7 != null) {
                  MemberScope var8 = var7.getUnsubstitutedInnerClassesScope();
                  if (var8 != null) {
                     Name var10 = var1.shortName();
                     Intrinsics.checkNotNullExpressionValue(var10, "fqName.shortName()");
                     var9 = var8.getContributedClassifier(var10, var2);
                     break label27;
                  }
               }

               var9 = null;
            }

            ClassDescriptor var11 = (ClassDescriptor)var5;
            if (var9 instanceof ClassDescriptor) {
               var11 = (ClassDescriptor)var9;
            }

            return var11;
         }
      }
   }
}
