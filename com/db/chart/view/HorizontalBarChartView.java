package com.db.chart.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Region;
import android.util.AttributeSet;
import com.db.chart.model.Bar;
import com.db.chart.model.BarSet;
import com.db.chart.model.ChartSet;
import java.util.ArrayList;

public class HorizontalBarChartView extends BaseBarChartView {
   public HorizontalBarChartView(Context var1) {
      super(var1);
      this.setOrientation(ChartView.Orientation.HORIZONTAL);
      this.setMandatoryBorderSpacing();
   }

   public HorizontalBarChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOrientation(ChartView.Orientation.HORIZONTAL);
      this.setMandatoryBorderSpacing();
   }

   @Override
   public ArrayList<ArrayList<Region>> defineRegions(ArrayList<ChartSet> var1) {
      int var7 = var1.size();
      int var6 = ((ChartSet)var1.get(0)).size();
      ArrayList var8 = new ArrayList(var7);

      for (int var4 = 0; var4 < var7; var4++) {
         var8.add(new ArrayList(var6));
      }

      for (int var10 = 0; var10 < var6; var10++) {
         float var3 = ((ChartSet)var1.get(0)).getEntry(var10).getY() - this.drawingOffset;
         int var5 = 0;

         while (var5 < var7) {
            Bar var9 = (Bar)((BarSet)var1.get(var5)).getEntry(var10);
            if (var9.getValue() > 0.0F) {
               ((ArrayList)var8.get(var5)).add(new Region((int)this.getZeroPosition(), (int)var3, (int)var9.getX(), (int)(this.barWidth + var3)));
            } else {
               ((ArrayList)var8.get(var5)).add(new Region((int)var9.getX(), (int)var3, (int)this.getZeroPosition(), (int)(this.barWidth + var3)));
            }

            float var2 = var3;
            if (var5 != var7 - 1) {
               var2 = var3 + this.style.setSpacing;
            }

            var5++;
            var3 = var2;
         }
      }

      return var8;
   }

   @Override
   public void onDrawChart(Canvas var1, ArrayList<ChartSet> var2) {
      int var8 = var2.size();
      int var7 = ((ChartSet)var2.get(0)).size();

      for (int var5 = 0; var5 < var7; var5++) {
         float var4 = ((ChartSet)var2.get(0)).getEntry(var5).getY() - this.drawingOffset;
         int var6 = 0;

         while (var6 < var8) {
            BarSet var10 = (BarSet)var2.get(var6);
            Bar var9 = (Bar)var10.getEntry(var5);
            float var3 = var4;
            if (var10.isVisible()) {
               if (var9.getValue() == 0.0F) {
                  var3 = var4;
               } else {
                  this.style.barPaint.setColor(var9.getColor());
                  this.style.barPaint.setAlpha((int)(var10.getAlpha() * 255.0F));
                  this.applyShadow(this.style.barPaint, var10.getAlpha(), var9);
                  if (this.style.hasBarBackground) {
                     this.drawBarBackground(var1, this.getInnerChartLeft(), var4, this.getInnerChartRight(), var4 + this.barWidth);
                  }

                  if (var9.getValue() > 0.0F) {
                     this.drawBar(var1, this.getZeroPosition(), var4, var9.getX(), var4 + this.barWidth);
                  } else {
                     this.drawBar(var1, var9.getX(), var4, this.getZeroPosition(), var4 + this.barWidth);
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
         this.calculateBarsWidth(var1.size(), 0.0F, this.getInnerChartBottom() - this.getInnerChartTop() - this.getBorderSpacing() * 2.0F);
      } else {
         this.calculateBarsWidth(var1.size(), ((ChartSet)var1.get(0)).getEntry(1).getY(), ((ChartSet)var1.get(0)).getEntry(0).getY());
      }

      this.calculatePositionOffset(var1.size());
   }
}
