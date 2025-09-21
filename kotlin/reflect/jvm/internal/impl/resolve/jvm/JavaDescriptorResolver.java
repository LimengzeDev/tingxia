package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class JavaDescriptorResolver {
   private final JavaResolverCache javaResolverCache;
   private final LazyJavaPackageFragmentProvider packageFragmentProvider;

   public JavaDescriptorResolver(LazyJavaPackageFragmentProvider var1, JavaResolverCache var2) {
      Intrinsics.checkNotNullParameter(var1, "packageFragmentProvider");
      Intrinsics.checkNotNullParameter(var2, "javaResolverCache");
      super();
      this.packageFragmentProvider = var1;
      this.javaResolverCache = var2;
   }

   public final LazyJavaPackageFragmentProvider getPackageFragmentProvider() {
      return this.packageFragmentProvider;
   }

   public final ClassDescriptor resolveClass(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      FqName var4 = var1.getFqName();
      if (var4 != null && var1.getLightClassOriginKind() == LightClassOriginKind.SOURCE) {
         return this.javaResolverCache.getClassResolvedFromSource(var4);
      } else {
         JavaClass var5 = var1.getOuterClass();
         LazyJavaPackageFragment var3 = null;
         ClassDescriptor var2 = null;
         if (var5 == null) {
            if (var4 == null) {
               return null;
            } else {
               var3 = this.packageFragmentProvider;
               var4 = var4.parent();
               Intrinsics.checkNotNullExpressionValue(var4, "fqName.parent()");
               var3 = CollectionsKt.firstOrNull(((LazyJavaPackageFragmentProvider)var3).getPackageFragments(var4));
               ClassDescriptor var7;
               if (var3 == null) {
                  var7 = var2;
               } else {
                  var7 = var3.findClassifierByJavaClass$descriptors_jvm(var1);
               }

               return var7;
            }
         } else {
            var2 = this.resolveClass(var5);
            MemberScope var9;
            if (var2 == null) {
               var9 = null;
            } else {
               var9 = var2.getUnsubstitutedInnerClassesScope();
            }

            ClassifierDescriptor var6;
            if (var9 == null) {
               var6 = null;
            } else {
               var6 = var9.getContributedClassifier(var1.getName(), NoLookupLocation.FROM_JAVA_LOADER);
            }

            var2 = var3;
            if (var6 instanceof ClassDescriptor) {
               var2 = (ClassDescriptor)var6;
            }

            return var2;
         }
      }
   }
}
