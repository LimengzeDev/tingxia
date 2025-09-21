package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;

public abstract class JvmMemberSignature {
   private JvmMemberSignature() {
   }

   public abstract String asString();

   public abstract String getDesc();

   public abstract String getName();

   @Override
   public final String toString() {
      return this.asString();
   }

   public static final class Field extends JvmMemberSignature {
      private final String desc;
      private final String name;

      public Field(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "desc");
         super(null);
         this.name = var1;
         this.desc = var2;
      }

      @Override
      public String asString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getName());
         var1.append(':');
         var1.append(this.getDesc());
         return var1.toString();
      }

      public final String component1() {
         return this.getName();
      }

      public final String component2() {
         return this.getDesc();
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof JvmMemberSignature.Field)) {
            return false;
         } else {
            var1 = var1;
            return !Intrinsics.areEqual(this.getName(), var1.getName()) ? false : Intrinsics.areEqual(this.getDesc(), var1.getDesc());
         }
      }

      @Override
      public String getDesc() {
         return this.desc;
      }

      @Override
      public String getName() {
         return this.name;
      }

      @Override
      public int hashCode() {
         return this.getName().hashCode() * 31 + this.getDesc().hashCode();
      }
   }

   public static final class Method extends JvmMemberSignature {
      private final String desc;
      private final String name;

      public Method(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "desc");
         super(null);
         this.name = var1;
         this.desc = var2;
      }

      @Override
      public String asString() {
         return Intrinsics.stringPlus(this.getName(), this.getDesc());
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof JvmMemberSignature.Method)) {
            return false;
         } else {
            var1 = var1;
            return !Intrinsics.areEqual(this.getName(), var1.getName()) ? false : Intrinsics.areEqual(this.getDesc(), var1.getDesc());
         }
      }

      @Override
      public String getDesc() {
         return this.desc;
      }

      @Override
      public String getName() {
         return this.name;
      }

      @Override
      public int hashCode() {
         return this.getName().hashCode() * 31 + this.getDesc().hashCode();
      }
   }
}
