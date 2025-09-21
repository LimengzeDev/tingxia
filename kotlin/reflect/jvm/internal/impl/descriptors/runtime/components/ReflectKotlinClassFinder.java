package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsResourceLoader;

public final class ReflectKotlinClassFinder implements KotlinClassFinder {
   private final BuiltInsResourceLoader builtInsResourceLoader;
   private final ClassLoader classLoader;

   public ReflectKotlinClassFinder(ClassLoader var1) {
      Intrinsics.checkNotNullParameter(var1, "classLoader");
      super();
      this.classLoader = var1;
      this.builtInsResourceLoader = new BuiltInsResourceLoader();
   }

   private final KotlinClassFinder.Result findKotlinClass(String var1) {
      Class var2 = ReflectJavaClassFinderKt.tryLoadClass(this.classLoader, var1);
      KotlinClassFinder.Result.KotlinClass var3 = null;
      if (var2 != null) {
         ReflectKotlinClass var4 = ReflectKotlinClass.Factory.create(var2);
         if (var4 != null) {
            var3 = new KotlinClassFinder.Result.KotlinClass(var4, null, 2, null);
         }
      }

      return var3;
   }

   @Override
   public InputStream findBuiltInsData(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      return !var1.startsWith(StandardNames.BUILT_INS_PACKAGE_NAME)
         ? null
         : this.builtInsResourceLoader.loadResource(BuiltInSerializerProtocol.INSTANCE.getBuiltInsFilePath(var1));
   }

   @Override
   public KotlinClassFinder.Result findKotlinClassOrContent(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      FqName var2 = var1.getFqName();
      String var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.asString();
      }

      return var3 == null ? null : this.findKotlinClass(var3);
   }

   @Override
   public KotlinClassFinder.Result findKotlinClassOrContent(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      return this.findKotlinClass(ReflectKotlinClassFinderKt.access$toRuntimeFqName(var1));
   }
}
