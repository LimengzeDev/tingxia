package com.db.chart.view;

import android.content.Context;
import android.util.AttributeSet;
import com.db.chart.model.Bar;
import com.db.chart.model.BarSet;
import com.db.chart.model.ChartSet;
import java.util.ArrayList;

public abstract class BaseStackBarChartView extends BaseBarChartView {
   private boolean mCalcMaxValue = true;

   public BaseStackBarChartView(Context var1) {
      super(var1);
   }

   public BaseStackBarChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   private void calculateMaxStackBarValue() {
      int var11 = this.data.size();
      int var10 = this.data.get(0).size();
      int var7 = 0;
      int var6 = 0;
      int var5 = 0;

      while (true) {
         int var8 = var6;
         if (var7 >= var10) {
            while (true) {
               var6 = var5;
               if (var8 % this.getStep() == 0) {
                  while (var6 % this.getStep() != 0) {
                     var6--;
                  }

                  super.setAxisBorderValues(var6, var8, this.getStep());
                  return;
               }

               var8++;
            }
         }

         var8 = 0;
         float var4 = 0.0F;

         float var3;
         for (var3 = 0.0F; var8 < var11; var8++) {
            Bar var12 = (Bar)((BarSet)this.data.get(var8)).getEntry(var7);
            if (var12.getValue() >= 0.0F) {
               var4 += var12.getValue();
            } else {
               var3 += var12.getValue();
            }
         }

         double var1 = (double)var4;
         var8 = var6;
         if (var6 < (int)Math.ceil(var1)) {
            var8 = (int)Math.ceil(var1);
         }

         var1 = (double)(var3 * -1.0F);
         int var9 = var5;
         if (var5 > (int)Math.ceil(var1) * -1) {
            var9 = (int)Math.ceil(var1) * -1;
         }

         var7++;
         var6 = var8;
         var5 = var9;
      }
   }

   static int discoverBottomSet(int var0, ArrayList<ChartSet> var1) {
      int var5 = var1.size();
      byte var4 = 0;
      int var2 = 0;

      boolean var3;
      while (true) {
         if (var2 >= var5) {
            var3 = 0;
            break;
         }

         if (((ChartSet)var1.get(var2)).getEntry(var0).getValue() < 0.0F) {
            var3 = 1;
            break;
         }

         var2++;
      }

      var2 = var4;
      if (var3) {
         var2 = var5 - 1;

         while (true) {
            var3 = var2;
            if (var2 < 0) {
               break;
            }

            if (((ChartSet)var1.get(var2)).getEntry(var0).getValue() < 0.0F) {
               var3 = var2;
               break;
            }

            var2--;
         }
      } else {
         while (var2 < var5 && ((ChartSet)var1.get(var2)).getEntry(var0).getValue() == 0.0F) {
            var2++;
         }

         var3 = var2;
      }

      return var3;
   }

   static int discoverTopSet(int var0, ArrayList<ChartSet> var1) {
      int var5 = var1.size();
      byte var4 = 0;
      int var2 = 0;

      boolean var3;
      while (true) {
         if (var2 >= var5) {
            var3 = 0;
            break;
         }

         if (((ChartSet)var1.get(var2)).getEntry(var0).getValue() > 0.0F) {
            var3 = 1;
            break;
         }

         var2++;
      }

      var2 = var4;
      if (var3) {
         var2 = var5 - 1;

         while (true) {
            var3 = var2;
            if (var2 < 0) {
               break;
            }

            if (((ChartSet)var1.get(var2)).getEntry(var0).getValue() > 0.0F) {
               var3 = var2;
               break;
            }

            var2--;
         }
      } else {
         while (var2 < var5 && ((ChartSet)var1.get(var2)).getEntry(var0).getValue() == 0.0F) {
            var2++;
         }

         var3 = var2;
      }

      return var3;
   }

   @Override
   void calculateBarsWidth(int var1, float var2, float var3) {
      this.barWidth = var3 - var2 - this.style.barSpacing;
   }

   @Override
   public ChartView setAxisBorderValues(int var1, int var2, int var3) {
      this.mCalcMaxValue = false;
      return super.setAxisBorderValues(var1, var2, var3);
   }

   @Override
   public void show() {
      if (this.mCalcMaxValue) {
         this.calculateMaxStackBarValue();
      }

      super.show();
   }
}
