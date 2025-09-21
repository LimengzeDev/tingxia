package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class ClassMapperLite {
   public static final ClassMapperLite INSTANCE = new ClassMapperLite();
   private static final String kotlin = CollectionsKt.joinToString$default(
      CollectionsKt.listOf(new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), "", null, null, 0, null, null, 62, null
   );
   private static final Map<String, String> map;

   static {
      int var1 = 0;
      Map var4 = new LinkedHashMap();
      List var5 = CollectionsKt.listOf(
         new String[]{"Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D"}
      );
      int var2 = ProgressionUtilKt.getProgressionLastElement(0, var5.size() - 1, 2);
      if (var2 >= 0) {
         byte var0 = 0;

         while (true) {
            StringBuilder var7 = new StringBuilder();
            String var6 = kotlin;
            var7.append(var6);
            var7.append('/');
            var7.append((String)var5.get(var0));
            String var19 = var7.toString();
            int var3 = var0 + 1;
            var4.put(var19, var5.get(var3));
            var7 = new StringBuilder();
            var7.append(var6);
            var7.append('/');
            var7.append((String)var5.get(var0));
            var7.append("Array");
            var4.put(var7.toString(), Intrinsics.stringPlus("[", var5.get(var3)));
            if (var0 == var2) {
               break;
            }

            var0 += 2;
         }
      }

      var4.put(Intrinsics.stringPlus(kotlin, "/Unit"), "V");
      map$lambda-0$add(var4, "Any", "java/lang/Object");
      map$lambda-0$add(var4, "Nothing", "java/lang/Void");
      map$lambda-0$add(var4, "Annotation", "java/lang/annotation/Annotation");

      for (String var11 : CollectionsKt.listOf(new String[]{"String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum"})) {
         map$lambda-0$add(var4, var11, Intrinsics.stringPlus("java/lang/", var11));
      }

      for (String var16 : CollectionsKt.listOf(new String[]{"Iterator", "Collection", "List", "Set", "Map", "ListIterator"})) {
         map$lambda-0$add(var4, Intrinsics.stringPlus("collections/", var16), Intrinsics.stringPlus("java/util/", var16));
         map$lambda-0$add(var4, Intrinsics.stringPlus("collections/Mutable", var16), Intrinsics.stringPlus("java/util/", var16));
      }

      map$lambda-0$add(var4, "collections/Iterable", "java/lang/Iterable");
      map$lambda-0$add(var4, "collections/MutableIterable", "java/lang/Iterable");
      map$lambda-0$add(var4, "collections/Map.Entry", "java/util/Map$Entry");
      map$lambda-0$add(var4, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
      int var9 = var1;

      while (true) {
         var1 = var9 + 1;
         String var21 = Intrinsics.stringPlus("Function", var9);
         StringBuilder var13 = new StringBuilder();
         String var17 = kotlin;
         var13.append(var17);
         var13.append("/jvm/functions/Function");
         var13.append(var9);
         map$lambda-0$add(var4, var21, var13.toString());
         map$lambda-0$add(var4, Intrinsics.stringPlus("reflect/KFunction", var9), Intrinsics.stringPlus(var17, "/reflect/KFunction"));
         if (var1 > 22) {
            for (String var22 : CollectionsKt.listOf(new String[]{"Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum"})) {
               var17 = Intrinsics.stringPlus(var22, ".Companion");
               StringBuilder var8 = new StringBuilder();
               var8.append(kotlin);
               var8.append("/jvm/internal/");
               var8.append(var22);
               var8.append("CompanionObject");
               map$lambda-0$add(var4, var17, var8.toString());
            }

            map = var4;
            return;
         }

         var9 = var1;
      }
   }

   private ClassMapperLite() {
   }

   private static final void map$lambda_0$add/* $VF was: map$lambda-0$add*/(Map<String, String> var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(kotlin);
      var3.append('/');
      var3.append(var1);
      String var5 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append('L');
      var4.append(var2);
      var4.append(';');
      var0.put(var5, var4.toString());
   }

   @JvmStatic
   public static final String mapClass(String var0) {
      Intrinsics.checkNotNullParameter(var0, "classId");
      String var2 = map.get(var0);
      String var1 = var2;
      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append('L');
         var3.append(StringsKt.replace$default(var0, '.', '$', false, 4, null));
         var3.append(';');
         var1 = var3.toString();
      }

      return var1;
   }
}
