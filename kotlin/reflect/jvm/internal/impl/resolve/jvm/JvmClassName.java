package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public class JvmClassName {
   private FqName fqName;
   private final String internalName;

   private JvmClassName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      super();
      this.internalName = var1;
   }

   public static JvmClassName byClassId(ClassId var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      FqName var1 = var0.getPackageFqName();
      String var3 = var0.getRelativeClassName().asString().replace('.', '$');
      JvmClassName var4;
      if (var1.isRoot()) {
         var4 = new JvmClassName(var3);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.asString().replace('.', '/'));
         var2.append("/");
         var2.append(var3);
         var4 = new JvmClassName(var2.toString());
      }

      return var4;
   }

   public static JvmClassName byFqNameWithoutInnerClasses(FqName var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      JvmClassName var1 = new JvmClassName(var0.asString().replace('.', '/'));
      var1.fqName = var0;
      return var1;
   }

   public static JvmClassName byInternalName(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new JvmClassName(var0);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass() ? this.internalName.equals(((JvmClassName)var1).internalName) : false;
      }
   }

   public FqName getFqNameForTopLevelClassMaybeWithDollars() {
      return new FqName(this.internalName.replace('/', '.'));
   }

   public String getInternalName() {
      String var1 = this.internalName;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public FqName getPackageFqName() {
      int var1 = this.internalName.lastIndexOf("/");
      if (var1 == -1) {
         FqName var2 = FqName.ROOT;
         if (var2 == null) {
            $$$reportNull$$$0(7);
         }

         return var2;
      } else {
         return new FqName(this.internalName.substring(0, var1).replace('/', '.'));
      }
   }

   @Override
   public int hashCode() {
      return this.internalName.hashCode();
   }

   @Override
   public String toString() {
      return this.internalName;
   }
}
