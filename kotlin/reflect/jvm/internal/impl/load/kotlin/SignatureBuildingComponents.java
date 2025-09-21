package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class SignatureBuildingComponents {
   public static final SignatureBuildingComponents INSTANCE = new SignatureBuildingComponents();

   private SignatureBuildingComponents() {
   }

   private final String escapeClassName(String var1) {
      String var2 = var1;
      if (var1.length() > 1) {
         StringBuilder var3 = new StringBuilder();
         var3.append('L');
         var3.append(var1);
         var3.append(';');
         var2 = var3.toString();
      }

      return var2;
   }

   public final String[] constructors(String... var1) {
      Intrinsics.checkNotNullParameter(var1, "signatures");
      Collection var4 = new ArrayList(var1.length);

      for (String var5 : var1) {
         StringBuilder var6 = new StringBuilder();
         var6.append("<init>(");
         var6.append(var5);
         var6.append(")V");
         var4.add(var6.toString());
      }

      Object[] var7 = ((List)var4).toArray(new String[0]);
      Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.Array<T>");
      return (String[])var7;
   }

   public final Set<String> inClass(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "internalName");
      Intrinsics.checkNotNullParameter(var2, "signatures");
      Collection var7 = new LinkedHashSet();

      for (String var6 : var2) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append('.');
         var5.append(var6);
         var7.add(var5.toString());
      }

      return (Set<String>)var7;
   }

   public final Set<String> inJavaLang(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "signatures");
      var1 = this.javaLang(var1);
      String[] var3 = new String[var2.length];
      System.arraycopy(var2, 0, var3, 0, var2.length);
      return this.inClass(var1, var3);
   }

   public final Set<String> inJavaUtil(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "signatures");
      String var3 = this.javaUtil(var1);
      String[] var4 = new String[var2.length];
      System.arraycopy(var2, 0, var4, 0, var2.length);
      return this.inClass(var3, var4);
   }

   public final String javaFunction(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return Intrinsics.stringPlus("java/util/function/", var1);
   }

   public final String javaLang(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return Intrinsics.stringPlus("java/lang/", var1);
   }

   public final String javaUtil(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return Intrinsics.stringPlus("java/util/", var1);
   }

   public final String jvmDescriptor(String var1, List<String> var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "parameters");
      Intrinsics.checkNotNullParameter(var3, "ret");
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append('(');
      var4.append(CollectionsKt.joinToString$default(var2, "", null, null, 0, null, <unrepresentable>.INSTANCE, 30, null));
      var4.append(')');
      var4.append(this.escapeClassName(var3));
      return var4.toString();
   }

   public final String signature(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "internalName");
      Intrinsics.checkNotNullParameter(var2, "jvmDescriptor");
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append('.');
      var3.append(var2);
      return var3.toString();
   }
}
