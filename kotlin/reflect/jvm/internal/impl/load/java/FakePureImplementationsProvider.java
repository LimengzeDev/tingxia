package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class FakePureImplementationsProvider {
   public static final FakePureImplementationsProvider INSTANCE;
   private static final HashMap<FqName, FqName> pureImplementations = new HashMap<>();

   static {
      FakePureImplementationsProvider var0 = new FakePureImplementationsProvider();
      INSTANCE = var0;
      var0.implementedWith(StandardNames.FqNames.mutableList, var0.fqNameListOf("java.util.ArrayList", "java.util.LinkedList"));
      var0.implementedWith(StandardNames.FqNames.mutableSet, var0.fqNameListOf("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
      var0.implementedWith(
         StandardNames.FqNames.mutableMap,
         var0.fqNameListOf(
            "java.util.HashMap",
            "java.util.TreeMap",
            "java.util.LinkedHashMap",
            "java.util.concurrent.ConcurrentHashMap",
            "java.util.concurrent.ConcurrentSkipListMap"
         )
      );
      var0.implementedWith(new FqName("java.util.function.Function"), var0.fqNameListOf("java.util.function.UnaryOperator"));
      var0.implementedWith(new FqName("java.util.function.BiFunction"), var0.fqNameListOf("java.util.function.BinaryOperator"));
   }

   private FakePureImplementationsProvider() {
   }

   private final List<FqName> fqNameListOf(String... var1) {
      Collection var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add(new FqName(var1[var2]));
      }

      return (List<FqName>)var4;
   }

   private final void implementedWith(FqName var1, List<FqName> var2) {
      Iterable var3 = var2;
      Map var6 = pureImplementations;

      for (Object var5 : var3) {
         FqName var4 = (FqName)var5;
         var6.put(var5, var1);
      }
   }

   public final FqName getPurelyImplementedInterface(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "classFqName");
      return pureImplementations.get(var1);
   }
}
