package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final class FunctionsKt {
   private static final Function1<Object, Object> ALWAYS_NULL = <unrepresentable>.INSTANCE;
   private static final Function1<Object, Boolean> ALWAYS_TRUE = <unrepresentable>.INSTANCE;
   private static final Function1<Object, Unit> DO_NOTHING = <unrepresentable>.INSTANCE;
   private static final Function2<Object, Object, Unit> DO_NOTHING_2 = <unrepresentable>.INSTANCE;
   private static final Function3<Object, Object, Object, Unit> DO_NOTHING_3 = <unrepresentable>.INSTANCE;
   private static final Function1<Object, Object> IDENTITY = <unrepresentable>.INSTANCE;

   public static final <T> Function1<T, Boolean> alwaysTrue() {
      return (Function1<T, Boolean>)ALWAYS_TRUE;
   }

   public static final Function3<Object, Object, Object, Unit> getDO_NOTHING_3() {
      return DO_NOTHING_3;
   }
}
