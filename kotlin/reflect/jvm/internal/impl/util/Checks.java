package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

public final class Checks {
   private final Function1<FunctionDescriptor, String> additionalCheck;
   private final Check[] checks;
   private final Name name;
   private final Collection<Name> nameList;
   private final Regex regex;

   public Checks(Collection<Name> var1, Check[] var2, Function1<? super FunctionDescriptor, String> var3) {
      Intrinsics.checkNotNullParameter(var1, "nameList");
      Intrinsics.checkNotNullParameter(var2, "checks");
      Intrinsics.checkNotNullParameter(var3, "additionalChecks");
      Check[] var4 = new Check[var2.length];
      System.arraycopy(var2, 0, var4, 0, var2.length);
      this(null, null, var1, var3, var4);
   }

   private Checks(Name var1, Regex var2, Collection<Name> var3, Function1<? super FunctionDescriptor, String> var4, Check... var5) {
      super();
      this.name = var1;
      this.regex = var2;
      this.nameList = var3;
      this.additionalCheck = var4;
      this.checks = var5;
   }

   public Checks(Name var1, Check[] var2, Function1<? super FunctionDescriptor, String> var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "checks");
      Intrinsics.checkNotNullParameter(var3, "additionalChecks");
      Check[] var4 = new Check[var2.length];
      System.arraycopy(var2, 0, var4, 0, var2.length);
      this(var1, null, null, var3, var4);
   }

   public Checks(Regex var1, Check[] var2, Function1<? super FunctionDescriptor, String> var3) {
      Intrinsics.checkNotNullParameter(var1, "regex");
      Intrinsics.checkNotNullParameter(var2, "checks");
      Intrinsics.checkNotNullParameter(var3, "additionalChecks");
      Check[] var4 = new Check[var2.length];
      System.arraycopy(var2, 0, var4, 0, var2.length);
      this(null, var1, null, var3, var4);
   }

   public final CheckResult checkAll(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      Check[] var4 = this.checks;
      int var3 = var4.length;
      int var2 = 0;

      while (var2 < var3) {
         Check var5 = var4[var2];
         var2++;
         String var7 = var5.invoke(var1);
         if (var7 != null) {
            return new CheckResult.IllegalSignature(var7);
         }
      }

      String var6 = this.additionalCheck.invoke(var1);
      return var6 != null ? new CheckResult.IllegalSignature(var6) : CheckResult.SuccessCheck.INSTANCE;
   }

   public final boolean isApplicable(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      if (this.name != null && !Intrinsics.areEqual(var1.getName(), this.name)) {
         return false;
      } else {
         if (this.regex != null) {
            String var2 = var1.getName().asString();
            Intrinsics.checkNotNullExpressionValue(var2, "functionDescriptor.name.asString()");
            CharSequence var3 = var2;
            if (!this.regex.matches(var3)) {
               return false;
            }
         }

         Collection var4 = this.nameList;
         return var4 == null || var4.contains(var1.getName());
      }
   }
}
