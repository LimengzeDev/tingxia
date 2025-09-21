package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public final class PackagePartScopeCache {
   private final ConcurrentHashMap<ClassId, MemberScope> cache;
   private final ReflectKotlinClassFinder kotlinClassFinder;
   private final DeserializedDescriptorResolver resolver;

   public PackagePartScopeCache(DeserializedDescriptorResolver var1, ReflectKotlinClassFinder var2) {
      Intrinsics.checkNotNullParameter(var1, "resolver");
      Intrinsics.checkNotNullParameter(var2, "kotlinClassFinder");
      super();
      this.resolver = var1;
      this.kotlinClassFinder = var2;
      this.cache = new ConcurrentHashMap<>();
   }

   public final MemberScope getPackagePartScope(ReflectKotlinClass var1) {
      Intrinsics.checkNotNullParameter(var1, "fileClass");
      ConcurrentMap var4 = this.cache;
      ClassId var3 = var1.getClassId();
      Collection var2 = (Collection)var4.get(var3);
      Object var9;
      if (var2 != null) {
         var9 = var2;
      } else {
         FqName var5 = var1.getClassId().getPackageFqName();
         Intrinsics.checkNotNullExpressionValue(var5, "fileClass.classId.packageFqName");
         if (var1.getClassHeader().getKind() != KotlinClassHeader.Kind.MULTIFILE_CLASS) {
            var2 = CollectionsKt.listOf(var1);
         } else {
            Iterable var6 = var1.getClassHeader().getMultifilePartNames();
            var2 = new ArrayList();
            Iterator var15 = var6.iterator();

            while (var15.hasNext()) {
               ClassId var7 = ClassId.topLevel(JvmClassName.byInternalName((String)var15.next()).getFqNameForTopLevelClassMaybeWithDollars());
               Intrinsics.checkNotNullExpressionValue(var7, "topLevel(JvmClassName.byInternalName(partName).fqNameForTopLevelClassMaybeWithDollars)");
               KotlinJvmBinaryClass var18 = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, var7);
               if (var18 != null) {
                  var2.add(var18);
               }
            }

            var2 = (List)var2;
         }

         EmptyPackageFragmentDescriptor var16 = new EmptyPackageFragmentDescriptor(this.resolver.getComponents().getModuleDescriptor(), var5);
         Iterable var19 = (Iterable)var2;
         var2 = new ArrayList();

         for (KotlinJvmBinaryClass var8 : var19) {
            MemberScope var22 = this.resolver.createKotlinPackagePartScope(var16, var8);
            if (var22 != null) {
               var2.add(var22);
            }
         }

         List var17 = CollectionsKt.toList((List)var2);
         ChainedMemberScope.Companion var21 = ChainedMemberScope.Companion;
         StringBuilder var13 = new StringBuilder();
         var13.append("package ");
         var13.append(var5);
         var13.append(" (");
         var13.append(var1);
         var13.append(')');
         var9 = var21.create(var13.toString(), var17);
         var2 = (Collection)var4.putIfAbsent(var3, var9);
         if (var2 != null) {
            var9 = var2;
         }
      }

      Intrinsics.checkNotNullExpressionValue(
         var9,
         "cache.getOrPut(fileClass.classId) {\n        val fqName = fileClass.classId.packageFqName\n\n        val parts =\n            if (fileClass.classHeader.kind == KotlinClassHeader.Kind.MULTIFILE_CLASS)\n                fileClass.classHeader.multifilePartNames.mapNotNull { partName ->\n                    val classId = ClassId.topLevel(JvmClassName.byInternalName(partName).fqNameForTopLevelClassMaybeWithDollars)\n                    kotlinClassFinder.findKotlinClass(classId)\n                }\n            else listOf(fileClass)\n\n        val packageFragment = EmptyPackageFragmentDescriptor(resolver.components.moduleDescriptor, fqName)\n\n        val scopes = parts.mapNotNull { part ->\n            resolver.createKotlinPackagePartScope(packageFragment, part)\n        }.toList()\n\n        ChainedMemberScope.create(\"package $fqName ($fileClass)\", scopes)\n    }"
      );
      return (MemberScope)var9;
   }
}
