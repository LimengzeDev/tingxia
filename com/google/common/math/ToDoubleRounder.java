package com.google.common.math;

import com.google.common.base.Preconditions;
import java.math.RoundingMode;

@ElementTypesAreNonnullByDefault
abstract class ToDoubleRounder<X extends Number & Comparable<X>> {
   abstract X minus(X var1, X var2);

   final double roundToDouble(X var1, RoundingMode var2) {
      Preconditions.checkNotNull(var1, "x");
      Preconditions.checkNotNull(var2, "mode");
      double var3 = this.roundToDoubleArbitrarily((X)var1);
      boolean var10 = Double.isInfinite(var3);
      double var5 = Double.NEGATIVE_INFINITY;
      double var7 = Double.POSITIVE_INFINITY;
      if (var10) {
         switch (<unrepresentable>.$SwitchMap$java$math$RoundingMode[var2.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
               return (double)this.sign((X)var1) * (Double.MAX_VALUE);
            case 5:
               if (var3 == Double.POSITIVE_INFINITY) {
                  var5 = Double.MAX_VALUE;
               }

               return var5;
            case 6:
               if (var3 == Double.POSITIVE_INFINITY) {
                  var3 = var7;
               } else {
                  var3 = -Double.MAX_VALUE;
               }

               return var3;
            case 7:
               return var3;
            case 8:
               String var14 = String.valueOf(var1);
               StringBuilder var15 = new StringBuilder(String.valueOf(var14).length() + 44);
               var15.append(var14);
               var15.append(" cannot be represented precisely as a double");
               throw new ArithmeticException(var15.toString());
         }
      }

      Number var12 = this.toX(var3, RoundingMode.UNNECESSARY);
      int var9 = ((Comparable)var1).compareTo(var12);
      switch (<unrepresentable>.$SwitchMap$java$math$RoundingMode[var2.ordinal()]) {
         case 1:
            if (this.sign((X)var1) >= 0) {
               if (var9 < 0) {
                  var3 = DoubleUtils.nextDown(var3);
               }

               return var3;
            }

            if (var9 > 0) {
               var3 = Math.nextUp(var3);
            }

            return var3;
         case 2:
         case 3:
         case 4:
            Number var11;
            if (var9 >= 0) {
               var7 = Math.nextUp(var3);
               if (var7 == Double.POSITIVE_INFINITY) {
                  return var3;
               }

               var11 = this.toX(var7, RoundingMode.CEILING);
               var5 = var3;
               var3 = var7;
            } else {
               var5 = DoubleUtils.nextDown(var3);
               if (var5 == Double.NEGATIVE_INFINITY) {
                  return var3;
               }

               Number var13 = this.toX(var5, RoundingMode.FLOOR);
               var11 = var12;
               var12 = var13;
            }

            var12 = this.minus((X)var1, (X)var12);
            var11 = this.minus((X)var11, (X)var1);
            var9 = ((Comparable)var12).compareTo(var11);
            if (var9 < 0) {
               return var5;
            } else if (var9 > 0) {
               return var3;
            } else {
               var9 = <unrepresentable>.$SwitchMap$java$math$RoundingMode[var2.ordinal()];
               if (var9 != 2) {
                  if (var9 != 3) {
                     if (var9 == 4) {
                        if (this.sign((X)var1) >= 0) {
                           var5 = var3;
                        }

                        return var5;
                     }

                     throw new AssertionError("impossible");
                  }

                  if (this.sign((X)var1) >= 0) {
                     var3 = var5;
                  }

                  return var3;
               }

               if ((Double.doubleToRawLongBits(var5) & 1L) == 0L) {
                  var3 = var5;
               }

               return var3;
            }
         case 5:
            if (var9 < 0) {
               var3 = DoubleUtils.nextDown(var3);
            }

            return var3;
         case 6:
            if (var9 > 0) {
               var3 = Math.nextUp(var3);
            }

            return var3;
         case 7:
            if (this.sign((X)var1) >= 0) {
               if (var9 > 0) {
                  var3 = Math.nextUp(var3);
               }

               return var3;
            }

            if (var9 < 0) {
               var3 = DoubleUtils.nextDown(var3);
            }

            return var3;
         case 8:
            if (var9 == 0) {
               var10 = true;
            } else {
               var10 = false;
            }

            MathPreconditions.checkRoundingUnnecessary(var10);
            return var3;
         default:
            throw new AssertionError("impossible");
      }
   }

   abstract double roundToDoubleArbitrarily(X var1);

   abstract int sign(X var1);

   abstract X toX(double var1, RoundingMode var3);
}
