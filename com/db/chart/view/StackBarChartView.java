package com.db.chart.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import com.db.chart.model.Bar;
import com.db.chart.model.BarSet;
import com.db.chart.model.ChartSet;
import java.util.ArrayList;

public class StackBarChartView extends BaseStackBarChartView {
   public StackBarChartView(Context var1) {
      super(var1);
      this.setOrientation(ChartView.Orientation.VERTICAL);
      this.setMandatoryBorderSpacing();
   }

   public StackBarChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOrientation(ChartView.Orientation.VERTICAL);
      this.setMandatoryBorderSpacing();
   }

   @Override
   public ArrayList<ArrayList<Region>> defineRegions(ArrayList<ChartSet> var1) {
      int var10 = var1.size();
      int var12 = ((ChartSet)var1.get(0)).size();
      ArrayList var14 = new ArrayList(var10);

      for (int var9 = 0; var9 < var10; var9++) {
         var14.add(new ArrayList(var12));
      }

      float var6 = this.getZeroPosition();

      for (int var17 = 0; var17 < var12; var17++) {
         float var2 = var6;
         float var3 = var6;
         int var11 = 0;
         float var5 = 0.0F;

         for (float var4 = 0.0F; var11 < var10; var11++) {
            BarSet var13 = (BarSet)var1.get(var11);
            Bar var15 = (Bar)var13.getEntry(var17);
            float var8 = Math.abs(var6 - var15.getY());
            if (var13.isVisible() && var15.getValue() != 0.0F && !(var8 < 2.0F)) {
               if (var15.getValue() > 0.0F) {
                  float var7 = var6 - (var8 + var4);
                  ((ArrayList)var14.get(var11))
                     .add(new Region((int)(var15.getX() - this.barWidth / 2.0F), (int)var7, (int)(var15.getX() + this.barWidth / 2.0F), (int)var3));
                  var4 += var8 + 2.0F;
                  var3 = var7;
               } else {
                  float var16 = var8 - var5 + var6;
                  ((ArrayList)var14.get(var11))
                     .add(new Region((int)(var15.getX() - this.barWidth / 2.0F), (int)var2, (int)(var15.getX() + this.barWidth / 2.0F), (int)var16));
                  var5 -= var8;
                  var2 = var16;
               }
            }
         }
      }

      return var14;
   }

   @Override
   public void onDrawChart(Canvas var1, ArrayList<ChartSet> var2) {
      int var16 = var2.size();
      int var14 = ((ChartSet)var2.get(0)).size();
      float var4 = this.getZeroPosition();
      int var13 = 0;

      while (var13 < var14) {
         if (this.style.hasBarBackground) {
            this.drawBarBackground(
               var1,
               (float)((int)(((ChartSet)var2.get(0)).getEntry(var13).getX() - this.barWidth / 2.0F)),
               (float)((int)this.getInnerChartTop()),
               (float)((int)(((ChartSet)var2.get(0)).getEntry(var13).getX() + this.barWidth / 2.0F)),
               (float)((int)this.getInnerChartBottom())
            );
         }

         int var19 = discoverBottomSet(var13, var2);
         int var18 = discoverTopSet(var13, var2);
         float var6 = var4;
         int var17 = 0;
         float var3 = 0.0F;
         float var5 = 0.0F;
         int var15 = var13;
         float var8 = var4;
         var13 = var16;
         var16 = var18;
         var4 = var4;

         while (var17 < var13) {
            float var29;
            label67: {
               BarSet var23 = (BarSet)var2.get(var17);
               Bar var22 = (Bar)var23.getEntry(var15);
               float var10 = Math.abs(var8 - var22.getY());
               if (var23.isVisible() && var22.getValue() != 0.0F && !(var10 < 2.0F)) {
                  this.style.barPaint.setColor(var22.getColor());
                  this.style.barPaint.setAlpha((int)(var23.getAlpha() * 255.0F));
                  this.applyShadow(this.style.barPaint, var23.getAlpha(), var22);
                  float var12 = var22.getX() - this.barWidth / 2.0F;
                  float var11 = var22.getX() + this.barWidth / 2.0F;
                  if (var22.getValue() > 0.0F) {
                     var29 = var8 - (var10 + var5);
                     if (var17 == var19) {
                        int var50 = (int)var12;
                        var12 = (float)var50;
                        var18 = (int)var29;
                        float var31 = (float)var18;
                        int var47 = (int)var11;
                        this.drawBar(var1, var12, var31, (float)var47, (float)((int)var6));
                        if (var19 != var16 && this.style.cornerRadius != 0.0F) {
                           var1.drawRect(new Rect(var50, var18, var47, (int)((var6 - var29) / 2.0F + var29)), this.style.barPaint);
                        }
                     } else if (var17 == var16) {
                        int var48 = (int)var12;
                        var12 = (float)var48;
                        float var32 = (float)((int)var29);
                        var18 = (int)var11;
                        var11 = (float)var18;
                        int var51 = (int)var6;
                        this.drawBar(var1, var12, var32, var11, (float)var51);
                        var1.drawRect(new Rect(var48, (int)(var6 - (var6 - var29) / 2.0F), var18, var51), this.style.barPaint);
                     } else {
                        var1.drawRect(new Rect((int)var12, (int)var29, (int)var11, (int)var6), this.style.barPaint);
                     }

                     var6 = var5;
                     if (var10 != 0.0F) {
                        var6 = var5 + var10 + 2.0F;
                     }

                     var5 = var29;
                     var29 = var6;
                     break label67;
                  }

                  float var9 = var8 + (var10 - var3);
                  if (var17 == var19) {
                     int var21 = (int)var12;
                     var12 = (float)var21;
                     var18 = (int)var4;
                     var29 = (float)var18;
                     int var20 = (int)var11;
                     this.drawBar(var1, var12, var29, (float)var20, (float)((int)var9));
                     if (var19 != var16 && this.style.cornerRadius != 0.0F) {
                        var1.drawRect(new Rect(var21, var18, var20, (int)(var4 + (var9 - var4) / 2.0F)), this.style.barPaint);
                     }
                  } else if (var17 == var16) {
                     var18 = (int)var12;
                     var12 = (float)var18;
                     var29 = (float)((int)var4);
                     int var46 = (int)var11;
                     var11 = (float)var46;
                     int var49 = (int)var9;
                     this.drawBar(var1, var12, var29, var11, (float)var49);
                     var1.drawRect(new Rect(var18, (int)(var9 - (var9 - var4) / 2.0F), var46, var49), this.style.barPaint);
                  } else {
                     var1.drawRect(new Rect((int)var12, (int)var4, (int)var11, (int)var9), this.style.barPaint);
                  }

                  var29 = var3;
                  if (var10 != 0.0F) {
                     var29 = var3 - var10;
                  }

                  var4 = var9;
                  var3 = var29;
               }

               var29 = var5;
               var5 = var6;
            }

            var17++;
            var6 = var5;
            var5 = var29;
         }

         var15++;
         var16 = var13;
         var4 = var8;
         var13 = var15;
      }
   }

   @Override
   public void onPreDrawChart(ArrayList<ChartSet> var1) {
      if (((ChartSet)var1.get(0)).size() == 1) {
         this.barWidth = this.getInnerChartRight() - this.getInnerChartLeft() - this.getBorderSpacing() * 2.0F;
      } else {
         this.calculateBarsWidth(-1, ((ChartSet)var1.get(0)).getEntry(0).getX(), ((ChartSet)var1.get(0)).getEntry(1).getX());
      }
   }
}
