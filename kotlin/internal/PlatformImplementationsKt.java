package kotlin.internal

import kotlin.jvm.internal.Intrinsics

internal final val IMPLEMENTATIONS: PlatformImplementations

internal fun apiVersionIsAtLeast(major: Int, minor: Int, patch: Int): Boolean {
   return KotlinVersion.CURRENT.isAtLeast(var0, var1, var2);
}

@JvmSynthetic
private inline fun <reified T : Any> castToBaseType(instance: Any): T {
   try {
      Intrinsics.reifiedOperationMarker(1, "T");
      return (T)(var0 as Object);
   } catch (ClassCastException var4) {
      var var2: ClassLoader = var0.getClass().getClassLoader();
      Intrinsics.reifiedOperationMarker(4, "T");
      var var3: ClassLoader = Object::class.java.getClassLoader();
      if (!(var2 == var3)) {
         var0 = new StringBuilder();
         var0.append("Instance class was loaded from a different classloader: ");
         var0.append(var2);
         var0.append(", base type classloader: ");
         var0.append(var3);
         throw new ClassNotFoundException(var0.toString(), var4);
      } else {
         throw var4;
      }
   }
}

