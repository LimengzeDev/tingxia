package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

public class StepCurve extends Easing {
   private static final boolean DEBUG = false;
   MonotonicCurveFit mCurveFit;

   StepCurve(String var1) {
      this.str = var1;
      double[] var5 = new double[this.str.length() / 2];
      int var4 = var1.indexOf(40) + 1;
      int var3 = var1.indexOf(44, var4);

      int var2;
      for (var2 = 0; var3 != -1; var2++) {
         var5[var2] = Double.parseDouble(var1.substring(var4, var3).trim());
         var4 = var3 + 1;
         var3 = var1.indexOf(44, var4);
      }

      var5[var2] = Double.parseDouble(var1.substring(var4, var1.indexOf(41, var4)).trim());
      this.mCurveFit = genSpline(Arrays.copyOf(var5, var2 + 1));
   }

   private static MonotonicCurveFit genSpline(String var0) {
      String[] var4 = var0.split("\\s+");
      int var2 = var4.length;
      double[] var3 = new double[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = Double.parseDouble(var4[var1]);
      }

      return genSpline(var3);
   }

   private static MonotonicCurveFit genSpline(double[] var0) {
      int var7 = var0.length * 3 - 2;
      int var8 = var0.length - 1;
      double var3 = 1.0 / (double)var8;
      double[][] var11 = new double[var7][1];
      double[] var10 = new double[var7];

      for (int var13 = 0; var13 < var0.length; var13++) {
         double var1 = var0[var13];
         int var9 = var13 + var8;
         var11[var9][0] = var1;
         double var5 = (double)var13 * var3;
         var10[var9] = var5;
         if (var13 > 0) {
            var9 = var8 * 2 + var13;
            var11[var9][0] = var1 + 1.0;
            var10[var9] = var5 + 1.0;
            var9 = var13 - 1;
            var11[var9][0] = var1 - 1.0 - var3;
            var10[var9] = var5 - 1.0 - var3;
         }
      }

      MonotonicCurveFit var12 = new MonotonicCurveFit(var10, var11);
      PrintStream var18 = System.out;
      StringBuilder var16 = new StringBuilder();
      var16.append(" 0 ");
      var16.append(var12.getPos(0.0, 0));
      var18.println(var16.toString());
      PrintStream var17 = System.out;
      StringBuilder var19 = new StringBuilder();
      var19.append(" 1 ");
      var19.append(var12.getPos(1.0, 0));
      var17.println(var19.toString());
      return var12;
   }

   @Override
   public double get(double var1) {
      return this.mCurveFit.getPos(var1, 0);
   }

   @Override
   public double getDiff(double var1) {
      return this.mCurveFit.getSlope(var1, 0);
   }
}
