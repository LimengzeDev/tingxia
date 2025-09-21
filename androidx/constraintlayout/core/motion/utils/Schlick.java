package androidx.constraintlayout.core.motion.utils;

public class Schlick extends Easing {
   private static final boolean DEBUG = false;
   double eps;
   double mS;
   double mT;

   Schlick(String var1) {
      this.str = var1;
      int var3 = var1.indexOf(40);
      int var2 = var1.indexOf(44, var3);
      this.mS = Double.parseDouble(var1.substring(var3 + 1, var2).trim());
      this.mT = Double.parseDouble(var1.substring(++var2, var1.indexOf(44, var2)).trim());
   }

   private double dfunc(double var1) {
      double var3 = this.mT;
      if (var1 < var3) {
         double var7 = this.mS;
         return var7 * var3 * var3 / (((var3 - var1) * var7 + var1) * (var7 * (var3 - var1) + var1));
      } else {
         double var5 = this.mS;
         return (var3 - 1.0) * var5 * (var3 - 1.0) / ((-var5 * (var3 - var1) - var1 + 1.0) * (-var5 * (var3 - var1) - var1 + 1.0));
      }
   }

   private double func(double var1) {
      double var3 = this.mT;
      return var1 < var3 ? var3 * var1 / (var1 + this.mS * (var3 - var1)) : (1.0 - var3) * (var1 - 1.0) / (1.0 - var1 - this.mS * (var3 - var1));
   }

   @Override
   public double get(double var1) {
      return this.func(var1);
   }

   @Override
   public double getDiff(double var1) {
      return this.dfunc(var1);
   }
}
