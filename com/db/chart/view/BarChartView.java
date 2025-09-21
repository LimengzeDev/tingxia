package com.db.chart.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Region;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import com.db.chart.model.Bar;
import com.db.chart.model.BarSet;
import com.db.chart.model.ChartSet;
import java.util.ArrayList;

public class BarChartView extends BaseBarChartView {
   public BarChartView(Context var1) {
      super(var1);
      this.setOrientation(ChartView.Orientation.VERTICAL);
      this.setMandatoryBorderSpacing();
   }

   public BarChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOrientation(ChartView.Orientation.VERTICAL);
      this.setMandatoryBorderSpacing();
   }

   @Override
   public ArrayList<ArrayList<Region>> defineRegions(ArrayList<ChartSet> var1) {
      int var6 = var1.size();
      int var7 = ((ChartSet)var1.get(0)).size();
      ArrayList var11 = new ArrayList(var6);

      for (int var4 = 0; var4 < var6; var4++) {
         var11.add(new ArrayList(var7));
      }

      for (int var13 = 0; var13 < var7; var13++) {
         float var2 = ((ChartSet)var1.get(0)).getEntry(var13).getX() - this.drawingOffset;

         for (int var5 = 0; var5 < var6; var5++) {
            Bar var10 = (Bar)((BarSet)var1.get(var5)).getEntry(var13);
            float var3;
            if (var10.getValue() > 0.0F) {
               ArrayList var12 = (ArrayList)var11.get(var5);
               int var9 = (int)var2;
               int var8 = (int)var10.getY();
               var3 = var2 + this.barWidth;
               var12.add(new Region(var9, var8, (int)var3, (int)this.getZeroPosition()));
            } else {
               ArrayList var16 = (ArrayList)var11.get(var5);
               int var15 = (int)var2;
               int var14 = (int)this.getZeroPosition();
               var3 = var2 + this.barWidth;
               var16.add(new Region(var15, var14, (int)var3, (int)var10.getY()));
            }

            var2 = var3;
            if (var5 != var6 - 1) {
               var2 = var3 + this.style.setSpacing;
            }
         }
      }

      return var11;
   }

   @Override
   public void onDrawChart(Canvas var1, ArrayList<ChartSet> var2) {
      int var8 = var2.size();
      int var7 = ((ChartSet)var2.get(0)).size();

      for (int var5 = 0; var5 < var7; var5++) {
         float var4 = ((ChartSet)var2.get(0)).getEntry(var5).getX() - this.drawingOffset;
         int var6 = 0;

         while (var6 < var8) {
            BarSet var10 = (BarSet)var2.get(var6);
            Bar var9 = (Bar)var10.getEntry(var5);
            float var3 = var4;
            if (var10.isVisible()) {
               if (var9.getValue() == 0.0F) {
                  var3 = var4;
               } else {
                  if (!var9.hasGradientColor()) {
                     this.style.barPaint.setColor(var9.getColor());
                  } else {
                     this.style
                        .barPaint
                        .setShader(
                           new LinearGradient(
                              var9.getX(),
                              this.getZeroPosition(),
                              var9.getX(),
                              var9.getY(),
                              var9.getGradientColors(),
                              var9.getGradientPositions(),
                              TileMode.MIRROR
                           )
                        );
                  }

                  this.style.barPaint.setAlpha((int)(var10.getAlpha() * 255.0F));
                  this.applyShadow(this.style.barPaint, var10.getAlpha(), var9);
                  if (this.style.hasBarBackground) {
                     this.drawBarBackground(var1, var4, this.getInnerChartTop(), var4 + this.barWidth, this.getInnerChartBottom());
                  }

                  if (var9.getValue() > 0.0F) {
                     this.drawBar(var1, var4, var9.getY(), var4 + this.barWidth, this.getZeroPosition());
                  } else {
                     this.drawBar(var1, var4, this.getZeroPosition(), var4 + this.barWidth, var9.getY());
                  }

                  var4 += this.barWidth;
                  var3 = var4;
                  if (var6 != var8 - 1) {
                     var3 = var4 + this.style.setSpacing;
                  }
               }
            }

            var6++;
            var4 = var3;
         }
      }
   }

   @Override
   protected void onPreDrawChart(ArrayList<ChartSet> var1) {
      if (((ChartSet)var1.get(0)).size() == 1) {
         this.style.barSpacing = 0.0F;
         this.calculateBarsWidth(var1.size(), 0.0F, this.getInnerChartRight() - this.getInnerChartLeft() - this.getBorderSpacing() * 2.0F);
      } else {
         this.calculateBarsWidth(var1.size(), ((ChartSet)var1.get(0)).getEntry(0).getX(), ((ChartSet)var1.get(0)).getEntry(1).getX());
      }

      this.calculatePositionOffset(var1.size());
   }
}
