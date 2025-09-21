package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class LinearTransformation {
   public static LinearTransformation forNaN() {
      return LinearTransformation.NaNLinearTransformation.INSTANCE;
   }

   public static LinearTransformation horizontal(double var0) {
      Preconditions.checkArgument(DoubleUtils.isFinite(var0));
      return new LinearTransformation.RegularLinearTransformation(0.0, var0);
   }

   public static LinearTransformation.LinearTransformationBuilder mapping(double var0, double var2) {
      boolean var4;
      if (DoubleUtils.isFinite(var0) && DoubleUtils.isFinite(var2)) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      return new LinearTransformation.LinearTransformationBuilder(var0, var2);
   }

   public static LinearTransformation vertical(double var0) {
      Preconditions.checkArgument(DoubleUtils.isFinite(var0));
      return new LinearTransformation.VerticalLinearTransformation(var0);
   }

   public abstract LinearTransformation inverse();

   public abstract boolean isHorizontal();

   public abstract boolean isVertical();

   public abstract double slope();

   public abstract double transform(double var1);

   public static final class LinearTransformationBuilder {
      private final double x1;
      private final double y1;

      private LinearTransformationBuilder(double var1, double var3) {
         this.x1 = var1;
         this.y1 = var3;
      }

      public LinearTransformation and(double var1, double var3) {
         boolean var7 = DoubleUtils.isFinite(var1);
         boolean var8 = true;
         if (var7 && DoubleUtils.isFinite(var3)) {
            var7 = true;
         } else {
            var7 = false;
         }

         Preconditions.checkArgument(var7);
         double var5 = this.x1;
         if (var1 == var5) {
            if (var3 != this.y1) {
               var7 = var8;
            } else {
               var7 = false;
            }

            Preconditions.checkArgument(var7);
            return new LinearTransformation.VerticalLinearTransformation(this.x1);
         } else {
            return this.withSlope((var3 - this.y1) / (var1 - var5));
         }
      }

      public LinearTransformation withSlope(double var1) {
         Preconditions.checkArgument(Double.isNaN(var1) ^ true);
         return (LinearTransformation)(DoubleUtils.isFinite(var1)
            ? new LinearTransformation.RegularLinearTransformation(var1, this.y1 - this.x1 * var1)
            : new LinearTransformation.VerticalLinearTransformation(this.x1));
      }
   }

   private static final class NaNLinearTransformation extends LinearTransformation {
      static final LinearTransformation.NaNLinearTransformation INSTANCE = new LinearTransformation.NaNLinearTransformation();

      @Override
      public LinearTransformation inverse() {
         return this;
      }

      @Override
      public boolean isHorizontal() {
         return false;
      }

      @Override
      public boolean isVertical() {
         return false;
      }

      @Override
      public double slope() {
         return Double.NaN;
      }

      @Override
      public String toString() {
         return "NaN";
      }

      @Override
      public double transform(double var1) {
         return Double.NaN;
      }
   }

   private static final class RegularLinearTransformation extends LinearTransformation {
      @LazyInit
      @CheckForNull
      LinearTransformation inverse;
      final double slope;
      final double yIntercept;

      RegularLinearTransformation(double var1, double var3) {
         this.slope = var1;
         this.yIntercept = var3;
         this.inverse = null;
      }

      RegularLinearTransformation(double var1, double var3, LinearTransformation var5) {
         this.slope = var1;
         this.yIntercept = var3;
         this.inverse = var5;
      }

      private LinearTransformation createInverse() {
         double var1 = this.slope;
         return (LinearTransformation)(var1 != 0.0
            ? new LinearTransformation.RegularLinearTransformation(1.0 / var1, this.yIntercept * -1.0 / var1, this)
            : new LinearTransformation.VerticalLinearTransformation(this.yIntercept, this));
      }

      @Override
      public LinearTransformation inverse() {
         LinearTransformation var2 = this.inverse;
         LinearTransformation var1 = var2;
         if (var2 == null) {
            var1 = this.createInverse();
            this.inverse = var1;
         }

         return var1;
      }

      @Override
      public boolean isHorizontal() {
         boolean var1;
         if (this.slope == 0.0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean isVertical() {
         return false;
      }

      @Override
      public double slope() {
         return this.slope;
      }

      @Override
      public String toString() {
         return String.format("y = %g * x + %g", this.slope, this.yIntercept);
      }

      @Override
      public double transform(double var1) {
         return var1 * this.slope + this.yIntercept;
      }
   }

   private static final class VerticalLinearTransformation extends LinearTransformation {
      @LazyInit
      @CheckForNull
      LinearTransformation inverse;
      final double x;

      VerticalLinearTransformation(double var1) {
         this.x = var1;
         this.inverse = null;
      }

      VerticalLinearTransformation(double var1, LinearTransformation var3) {
         this.x = var1;
         this.inverse = var3;
      }

      private LinearTransformation createInverse() {
         return new LinearTransformation.RegularLinearTransformation(0.0, this.x, this);
      }

      @Override
      public LinearTransformation inverse() {
         LinearTransformation var2 = this.inverse;
         LinearTransformation var1 = var2;
         if (var2 == null) {
            var1 = this.createInverse();
            this.inverse = var1;
         }

         return var1;
      }

      @Override
      public boolean isHorizontal() {
         return false;
      }

      @Override
      public boolean isVertical() {
         return true;
      }

      @Override
      public double slope() {
         throw new IllegalStateException();
      }

      @Override
      public String toString() {
         return String.format("x = %g", this.x);
      }

      @Override
      public double transform(double var1) {
         throw new IllegalStateException();
      }
   }
}
