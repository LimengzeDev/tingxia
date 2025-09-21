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

public class HorizontalStackBarChartView extends BaseStackBarChartView {
   public HorizontalStackBarChartView(Context var1) {
      super(var1);
      this.setOrientation(ChartView.Orientation.HORIZONTAL);
      this.setMandatoryBorderSpacing();
   }

   public HorizontalStackBarChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOrientation(ChartView.Orientation.HORIZONTAL);
      this.setMandatoryBorderSpacing();
   }

   @Override
   public ArrayList<ArrayList<Region>> defineRegions(ArrayList<ChartSet> var1) {
      int var10 = var1.size();
      int var12 = ((ChartSet)var1.get(0)).size();
      ArrayList var13 = new ArrayList(var10);

      for (int var9 = 0; var9 < var10; var9++) {
         var13.add(new ArrayList(var12));
      }

      float var6 = this.getZeroPosition();

      for (int var17 = 0; var17 < var12; var17++) {
         float var2 = var6;
         float var3 = var6;
         int var11 = 0;
         float var5 = 0.0F;

         for (float var4 = 0.0F; var11 < var10; var11++) {
            BarSet var14 = (BarSet)var1.get(var11);
            Bar var15 = (Bar)var14.getEntry(var17);
            float var8 = Math.abs(var6 - var15.getX());
            if (var14.isVisible() && var15.getValue() != 0.0F && !(var8 < 2.0F)) {
               if (var15.getValue() > 0.0F) {
                  float var7 = var6 + (var8 - var4);
                  ((ArrayList)var13.get(var11))
                     .add(new Region((int)var3, (int)(var15.getY() - this.barWidth / 2.0F), (int)var7, (int)(var15.getY() + this.barWidth / 2.0F)));
                  var4 -= var8 - 2.0F;
                  var3 = var7;
               } else {
                  var5 += var8;
                  float var16 = var6 - var5;
                  ((ArrayList)var13.get(var11))
                     .add(new Region((int)var16, (int)(var15.getY() - this.barWidth / 2.0F), (int)var2, (int)(var15.getY() + this.barWidth / 2.0F)));
                  var2 = var16;
               }
            }
         }
      }

      return var13;
   }

   @Override
   public void onDrawChart(Canvas var1, ArrayList<ChartSet> var2) {
      int var17 = var2.size();
      int var18 = ((ChartSet)var2.get(0)).size();
      float var3 = this.getZeroPosition();
      int var15 = 0;

      while (var15 < var18) {
         if (this.style.hasBarBackground) {
            this.drawBarBackground(
               var1,
               (float)((int)this.getInnerChartLeft()),
               (float)((int)(((ChartSet)var2.get(0)).getEntry(var15).getY() - this.barWidth / 2.0F)),
               (float)((int)this.getInnerChartRight()),
               (float)((int)(((ChartSet)var2.get(0)).getEntry(var15).getY() + this.barWidth / 2.0F))
            );
         }

         int var21 = discoverBottomSet(var15, var2);
         int var20 = discoverTopSet(var15, var2);
         float var4 = var3;
         int var19 = 0;
         float var8 = 0.0F;
         float var5 = 0.0F;
         int var16 = var15;
         float var7 = var3;
         var18 = var20;
         var3 = var3;

         while (var19 < var17) {
            BarSet var24 = (BarSet)var2.get(var19);
            Bar var25 = (Bar)var24.getEntry(var16);
            float var12 = Math.abs(var7 - var25.getX());
            float var6;
            if (var24.isVisible() && var25.getValue() != 0.0F && !(var12 < 2.0F)) {
               this.style.barPaint.setColor(var25.getColor());
               this.style.barPaint.setAlpha((int)(var24.getAlpha() * 255.0F));
               this.applyShadow(this.style.barPaint, var24.getAlpha(), var25);
               float var10 = var25.getY() - this.barWidth / 2.0F;
               var6 = var25.getY() + this.barWidth / 2.0F;
               if (var25.getValue() > 0.0F) {
                  float var9 = var7 + (var12 - var5);
                  if (var19 == var21) {
                     float var11 = (float)((int)var4);
                     var20 = (int)var10;
                     float var13 = (float)var20;
                     int var23 = (int)var9;
                     var10 = (float)var23;
                     int var22 = (int)var6;
                     this.drawBar(var1, var11, var13, var10, (float)var22);
                     if (var21 != var18 && this.style.cornerRadius != 0.0F) {
                        var1.drawRect(new Rect((int)(var9 - (var9 - var4) / 2.0F), var20, var23, var22), this.style.barPaint);
                     }
                  } else if (var19 == var18) {
                     int var47 = (int)var4;
                     float var34 = (float)var47;
                     int var50 = (int)var10;
                     float var36 = (float)var50;
                     var10 = (float)((int)var9);
                     var20 = (int)var6;
                     this.drawBar(var1, var34, var36, var10, (float)var20);
                     var1.drawRect(new Rect(var47, var50, (int)(var4 + (var9 - var4) / 2.0F), var20), this.style.barPaint);
                  } else {
                     var1.drawRect(new Rect((int)var4, (int)var10, (int)var9, (int)var6), this.style.barPaint);
                  }

                  var6 = var5;
                  if (var12 != 0.0F) {
                     var6 = var5 - (var12 - 0.0F);
                  }

                  var4 = var9;
               } else {
                  float var35 = var12 + var8;
                  float var28 = var7 - var35;
                  if (var19 == var21) {
                     float var37 = (float)((int)var28);
                     int var48 = (int)var10;
                     float var14 = (float)var48;
                     int var51 = (int)var3;
                     var10 = (float)var51;
                     var20 = (int)var6;
                     this.drawBar(var1, var37, var14, var10, (float)var20);
                     if (var21 != var18 && this.style.cornerRadius != 0.0F) {
                        var1.drawRect(new Rect((int)(var3 - (var3 - var28) / 2.0F), var48, var51, var20), this.style.barPaint);
                     }
                  } else if (var19 == var18) {
                     var20 = (int)var28;
                     float var38 = (float)var20;
                     int var52 = (int)var10;
                     float var39 = (float)var52;
                     var10 = (float)((int)var3);
                     int var49 = (int)var6;
                     this.drawBar(var1, var38, var39, var10, (float)var49);
                     var1.drawRect(new Rect(var20, var52, (int)((var3 - var28) / 2.0F + var28), var49), this.style.barPaint);
                  } else {
                     var1.drawRect(new Rect((int)var28, (int)var10, (int)var3, (int)var6), this.style.barPaint);
                  }

                  var10 = var4;
                  var4 = var4;
                  var3 = var28;
                  var6 = var5;
                  if (var12 != 0.0F) {
                     var8 = var35;
                     var4 = var10;
                     var3 = var28;
                     var6 = var5;
                  }
               }
            } else {
               var6 = var5;
            }

            var19++;
            var5 = var6;
         }

         var16++;
         var18 = var18;
         var3 = var7;
         var15 = var16;
      }
   }

   @Override
   public void onPreDrawChart(ArrayList<ChartSet> var1) {
      if (((ChartSet)var1.get(0)).size() == 1) {
         this.barWidth = this.getInnerChartBottom() - this.getInnerChartTop() - this.getBorderSpacing() * 2.0F;
      } else {
         this.calculateBarsWidth(-1, ((ChartSet)var1.get(0)).getEntry(1).getY(), ((ChartSet)var1.get(0)).getEntry(0).getY());
      }
   }
}
