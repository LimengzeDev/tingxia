package com.db.chart.view;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Paint.Align;
import java.util.Collections;
import java.util.Iterator;

public class YController extends AxisController {
   public YController(ChartView var1) {
      super(var1);
   }

   public YController(ChartView var1, TypedArray var2) {
      super(var1, var2);
   }

   private int getLabelHeight(String var1) {
      Rect var2 = new Rect();
      this.chartView.style.labelsPaint.getTextBounds(var1, 0, var1.length(), var2);
      return var2.height();
   }

   @Override
   protected void defineAxisPosition() {
      this.axisPosition = this.chartView.getInnerChartLeft();
      if (this.hasAxis) {
         this.axisPosition = this.axisPosition - this.chartView.style.axisThickness / 2.0F;
      }
   }

   @Override
   void defineLabelsPosition(float var1, float var2) {
      super.defineLabelsPosition(var1, var2);
      Collections.reverse(this.labelsPos);
   }

   @Override
   protected void defineStaticLabelsPosition() {
      this.labelsStaticPos = this.axisPosition;
      if (this.labelsPositioning == AxisController.LabelPosition.INSIDE) {
         this.labelsStaticPos = this.labelsStaticPos + (float)this.distLabelToAxis;
         if (this.hasAxis) {
            this.labelsStaticPos = this.labelsStaticPos + this.chartView.style.axisThickness / 2.0F;
         }
      } else if (this.labelsPositioning == AxisController.LabelPosition.OUTSIDE) {
         this.labelsStaticPos = this.labelsStaticPos - (float)this.distLabelToAxis;
         if (this.hasAxis) {
            this.labelsStaticPos = this.labelsStaticPos - this.chartView.style.axisThickness / 2.0F;
         }
      }
   }

   @Override
   void dispose() {
      super.dispose();
      this.defineMandatoryBorderSpacing(this.chartView.getInnerChartTop(), (float)this.chartView.getChartBottom());
      this.defineLabelsPosition(this.chartView.getInnerChartTop(), this.chartView.getInnerChartBottom());
   }

   @Override
   protected void draw(Canvas var1) {
      if (this.hasAxis) {
         float var3 = this.chartView.horController.axisPosition;
         float var2 = var3;
         if (this.chartView.horController.hasAxis) {
            var2 = var3 + this.chartView.style.axisThickness / 2.0F;
         }

         var1.drawLine(this.axisPosition, (float)this.chartView.getChartTop(), this.axisPosition, var2, this.chartView.style.chartPaint);
      }

      if (this.labelsPositioning != AxisController.LabelPosition.NONE) {
         Paint var6 = this.chartView.style.labelsPaint;
         Align var5;
         if (this.labelsPositioning == AxisController.LabelPosition.OUTSIDE) {
            var5 = Align.RIGHT;
         } else {
            var5 = Align.LEFT;
         }

         var6.setTextAlign(var5);

         for (int var4 = 0; var4 < this.nLabels; var4++) {
            var1.drawText(
               this.labels.get(var4),
               this.labelsStaticPos,
               this.labelsPos.get(var4) + (float)(this.getLabelHeight(this.labels.get(var4)) / 2),
               this.chartView.style.labelsPaint
            );
         }
      }
   }

   void measure() {
      this.chartView.setInnerChartLeft(this.measureInnerChartLeft());
      this.chartView.setInnerChartBottom(this.measureInnerChartBottom());
   }

   public float measureInnerChartBottom() {
      int var1;
      if (this.labelsPositioning != AxisController.LabelPosition.NONE && this.borderSpacing < (float)(this.getLabelsMaxHeight() / 2)) {
         var1 = this.chartView.getChartBottom() - this.getLabelsMaxHeight() / 2;
      } else {
         var1 = this.chartView.getChartBottom();
      }

      return (float)var1;
   }

   public float measureInnerChartLeft() {
      boolean var4 = this.hasAxis;
      float var3 = 0.0F;
      float var1;
      if (var4) {
         var1 = this.chartView.style.axisThickness / 2.0F + 0.0F;
      } else {
         var1 = 0.0F;
      }

      float var2 = var1 + (float)this.chartView.getChartLeft();
      var1 = var2;
      if (this.hasAxis) {
         var1 = var2 + this.chartView.style.axisThickness / 2.0F;
      }

      var2 = var1;
      if (this.labelsPositioning == AxisController.LabelPosition.OUTSIDE) {
         Iterator var6 = this.labels.iterator();
         var2 = var3;

         while (var6.hasNext()) {
            String var5 = (String)var6.next();
            var3 = this.chartView.style.labelsPaint.measureText(var5);
            if (var3 > var2) {
               var2 = var3;
            }
         }

         var2 = var1 + var2 + (float)this.distLabelToAxis;
      }

      return var2;
   }

   float parsePos(int var1, double var2) {
      return this.handleValues
         ? (float)(
            (double)this.chartView.horController.axisPosition
               - (var2 - (double)this.minLabelValue) * (double)this.screenStep / (double)(this.labelsValues.get(1) - this.minLabelValue)
         )
         : this.labelsPos.get(var1);
   }
}
