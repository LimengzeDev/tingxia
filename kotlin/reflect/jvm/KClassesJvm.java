package kotlin.reflect.jvm

import kotlin.reflect.jvm.internal.KClassImpl

public final val jvmName: String
   public final get() {
      var var1: java.lang.String = (var0 as KClassImpl).getJClass().getName();
      return var1;
   }

