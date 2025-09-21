package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.StringsKt;

public final class ReflectJavaClassFinder implements JavaClassFinder {
   private final ClassLoader classLoader;

   public ReflectJavaClassFinder(ClassLoader var1) {
      Intrinsics.checkNotNullParameter(var1, "classLoader");
      super();
      this.classLoader = var1;
   }

   @Override
   public JavaClass findClass(JavaClassFinder.Request var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      ClassId var4 = var1.getClassId();
      FqName var2 = var4.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var2, "classId.packageFqName");
      String var5 = var4.getRelativeClassName().asString();
      Intrinsics.checkNotNullExpressionValue(var5, "classId.relativeClassName.asString()");
      String var6 = StringsKt.replace$default(var5, '.', '$', false, 4, null);
      if (!var2.isRoot()) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2.asString());
         var3.append('.');
         var3.append(var6);
         var6 = var3.toString();
      }

      Class var7 = ReflectJavaClassFinderKt.tryLoadClass(this.classLoader, var6);
      JavaClass var8;
      if (var7 != null) {
         var8 = new ReflectJavaClass(var7);
      } else {
         var8 = null;
      }

      return var8;
   }

   @Override
   public JavaPackage findPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return new ReflectJavaPackage(var1);
   }

   @Override
   public Set<String> knownClassNamesInPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      return null;
   }
}
