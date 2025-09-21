package kotlin.reflect.jvm.internal

import java.lang.reflect.Method
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt

private final val signature: String
   private final get() {
      var var1: StringBuilder = new StringBuilder();
      var1.append(var0.getName());
      var var2: Array<Class> = var0.getParameterTypes();
      var1.append(ArraysKt.joinToString$default(var2, "", "(", ")", 0, null, <unrepresentable>.INSTANCE, 24, null));
      var var3: Class = var0.getReturnType();
      var1.append(ReflectClassUtilKt.getDesc(var3));
      return var1.toString();
   }

@JvmSynthetic
fun `access$getSignature$p`(var0: Method): java.lang.String {
   return getSignature(var0);
}

