package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

public final class BuiltInsResourceLoader {
   public final InputStream loadResource(String var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      ClassLoader var2 = this.getClass().getClassLoader();
      InputStream var4;
      if (var2 == null) {
         var4 = null;
      } else {
         var4 = var2.getResourceAsStream(var1);
      }

      InputStream var3 = var4;
      if (var4 == null) {
         var3 = ClassLoader.getSystemResourceAsStream(var1);
      }

      return var3;
   }
}
