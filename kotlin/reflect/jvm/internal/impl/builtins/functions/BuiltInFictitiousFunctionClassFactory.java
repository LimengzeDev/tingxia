package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionInterfacePackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.text.StringsKt;

public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {
   private final ModuleDescriptor module;
   private final StorageManager storageManager;

   public BuiltInFictitiousFunctionClassFactory(StorageManager var1, ModuleDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "module");
      super();
      this.storageManager = var1;
      this.module = var2;
   }

   @Override
   public ClassDescriptor createClass(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      if (!var1.isLocal() && !var1.isNestedClass()) {
         String var3 = var1.getRelativeClassName().asString();
         Intrinsics.checkNotNullExpressionValue(var3, "classId.relativeClassName.asString()");
         if (!StringsKt.contains$default(var3, "Function", false, 2, null)) {
            return null;
         } else {
            FqName var7 = var1.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var7, "classId.packageFqName");
            FunctionClassKind.Companion.KindWithArity var12 = FunctionClassKind.Companion.parseClassName(var3, var7);
            if (var12 == null) {
               return null;
            } else {
               FunctionClassKind var4 = var12.component1();
               int var2 = var12.component2();
               Iterable var13 = this.module.getPackage(var7).getFragments();
               Collection var8 = new ArrayList();

               for (Object var5 : var13) {
                  if (var5 instanceof BuiltInsPackageFragment) {
                     var8.add(var5);
                  }
               }

               List var18 = (List)var8;
               Iterable var15 = var18;
               Collection var9 = new ArrayList();

               for (Object var16 : var15) {
                  if (var16 instanceof FunctionInterfacePackageFragment) {
                     var9.add(var16);
                  }
               }

               FunctionInterfacePackageFragment var17 = CollectionsKt.firstOrNull((List<? extends FunctionInterfacePackageFragment>)var9);
               Object var10 = var17;
               if (var17 == null) {
                  var10 = CollectionsKt.first(var18);
               }

               var10 = (BuiltInsPackageFragment)var10;
               return new FunctionClassDescriptor(this.storageManager, (PackageFragmentDescriptor)var10, var4, var2);
            }
         }
      } else {
         return null;
      }
   }

   @Override
   public Collection<ClassDescriptor> getAllContributedClassesIfPossible(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      return SetsKt.emptySet();
   }

   @Override
   public boolean shouldCreateClass(FqName var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      Intrinsics.checkNotNullParameter(var2, "name");
      String var5 = var2.asString();
      Intrinsics.checkNotNullExpressionValue(var5, "name.asString()");
      boolean var4 = false;
      if (!StringsKt.startsWith$default(var5, "Function", false, 2, null)
         && !StringsKt.startsWith$default(var5, "KFunction", false, 2, null)
         && !StringsKt.startsWith$default(var5, "SuspendFunction", false, 2, null)
         && !StringsKt.startsWith$default(var5, "KSuspendFunction", false, 2, null)) {
         return var4;
      } else {
         boolean var3 = var4;
         if (FunctionClassKind.Companion.parseClassName(var5, var1) != null) {
            var3 = true;
         }

         return var3;
      }
   }
}
