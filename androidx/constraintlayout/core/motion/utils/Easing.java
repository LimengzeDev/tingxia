package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

public class Easing {
   private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
   private static final String ACCELERATE_NAME = "accelerate";
   private static final String ANTICIPATE = "cubic(0.36, 0, 0.66, -0.56)";
   private static final String ANTICIPATE_NAME = "anticipate";
   private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
   private static final String DECELERATE_NAME = "decelerate";
   private static final String LINEAR = "cubic(1, 1, 0, 0)";
   private static final String LINEAR_NAME = "linear";
   public static String[] NAMED_EASING = new String[]{"standard", "accelerate", "decelerate", "linear"};
   private static final String OVERSHOOT = "cubic(0.34, 1.56, 0.64, 1)";
   private static final String OVERSHOOT_NAME = "overshoot";
   private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
   private static final String STANDARD_NAME = "standard";
   static Easing sDefault = new Easing();
   String str = "identity";

   public static Easing getInterpolator(String var0) {
      if (var0 == null) {
         return null;
      } else if (var0.startsWith("cubic")) {
         return new Easing.CubicEasing(var0);
      } else if (var0.startsWith("spline")) {
         return new StepCurve(var0);
      } else if (var0.startsWith("Schlick")) {
         return new Schlick(var0);
      } else {
         var0.hashCode();
         switch (var0) {
            case "accelerate":
               return new Easing.CubicEasing("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
               return new Easing.CubicEasing("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
               return new Easing.CubicEasing("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
               return new Easing.CubicEasing("cubic(1, 1, 0, 0)");
            case "overshoot":
               return new Easing.CubicEasing("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
               return new Easing.CubicEasing("cubic(0.4, 0.0, 0.2, 1)");
            default:
               PrintStream var3 = System.err;
               StringBuilder var2 = new StringBuilder();
               var2.append("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or ");
               var2.append(Arrays.toString((Object[])NAMED_EASING));
               var3.println(var2.toString());
               return sDefault;
         }
      }
   }

   public double get(double var1) {
      return var1;
   }

   public double getDiff(double var1) {
      return 1.0;
   }

   @Override
   public String toString() {
      return this.str;
   }

   static class CubicEasing extends Easing {
      private static double d_error;
      private static double error;
      double x1;
      double x2;
      double y1;
      double y2;

      public CubicEasing(double var1, double var3, double var5, double var7) {
         this.setup(var1, var3, var5, var7);
      }

      CubicEasing(String var1) {
         this.str = var1;
         int var2 = var1.indexOf(40);
         int var3 = var1.indexOf(44, var2);
         this.x1 = Double.parseDouble(var1.substring(var2 + 1, var3).trim());
         var2 = var1.indexOf(44, ++var3);
         this.y1 = Double.parseDouble(var1.substring(var3, var2).trim());
         var3 = var2 + 1;
         var2 = var1.indexOf(44, var3);
         this.x2 = Double.parseDouble(var1.substring(var3, var2).trim());
         this.y2 = Double.parseDouble(var1.substring(++var2, var1.indexOf(41, var2)).trim());
      }

      private double getDiffX(double var1) {
         double var3 = 1.0 - var1;
         double var5 = this.x1;
         double var7 = this.x2;
         return var3 * 3.0 * var3 * var5 + var3 * 6.0 * var1 * (var7 - var5) + 3.0 * var1 * var1 * (1.0 - var7);
      }

      private double getDiffY(double var1) {
         double var5 = 1.0 - var1;
         double var3 = this.y1;
         double var7 = this.y2;
         return var5 * 3.0 * var5 * var3 + var5 * 6.0 * var1 * (var7 - var3) + 3.0 * var1 * var1 * (1.0 - var7);
      }

      private double getX(double var1) {
         double var5 = 1.0 - var1;
         double var3 = 3.0 * var5;
         return this.x1 * var5 * var3 * var1 + this.x2 * var3 * var1 * var1 + var1 * var1 * var1;
      }

      private double getY(double var1) {
         double var3 = 1.0 - var1;
         double var5 = 3.0 * var3;
         return this.y1 * var3 * var5 * var1 + this.y2 * var5 * var1 * var1 + var1 * var1 * var1;
      }

      @Override
      public double get(double var1) {
         if (var1 <= 0.0) {
            return 0.0;
         } else if (var1 >= 1.0) {
            return 1.0;
         } else {
            double var5 = 0.5;
            double var3 = 0.5;

            while (var5 > error) {
               double var7 = this.getX(var3);
               var5 *= 0.5;
               if (var7 < var1) {
                  var3 += var5;
               } else {
                  var3 -= var5;
               }
            }

            double var9 = var3 - var5;
            double var13 = this.getX(var9);
            var5 = var3 + var5;
            var3 = this.getX(var5);
            var9 = this.getY(var9);
            return (this.getY(var5) - var9) * (var1 - var13) / (var3 - var13) + var9;
         }
      }

      @Override
      public double getDiff(double var1) {
         double var5 = 0.5;
         double var3 = 0.5;

         while (var5 > d_error) {
            double var7 = this.getX(var3);
            var5 *= 0.5;
            if (var7 < var1) {
               var3 += var5;
            } else {
               var3 -= var5;
            }
         }

         double var12 = var3 - var5;
         var1 = this.getX(var12);
         var5 = var3 + var5;
         var3 = this.getX(var5);
         var12 = this.getY(var12);
         return (this.getY(var5) - var12) / (var3 - var1);
      }

      void setup(double var1, double var3, double var5, double var7) {
         this.x1 = var1;
         this.y1 = var3;
         this.x2 = var5;
         this.y2 = var7;
      }
   }
}
