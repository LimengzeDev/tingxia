package com.db.chart.view;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Align;

public class XController extends AxisController {
   public XController(ChartView var1) {
      super(var1);
   }

   public XController(ChartView var1, TypedArray var2) {
      super(var1, var2);
   }

   private float measureInnerChartBottom() {
      float var2 = (float)this.chartView.getChartBottom();
      float var1 = var2;
      if (this.hasAxis) {
         var1 = var2 - this.chartView.style.axisThickness;
      }

      var2 = var1;
      if (this.labelsPositioning == AxisController.LabelPosition.OUTSIDE) {
         var2 = var1 - (float)(this.getLabelsMaxHeight() + this.distLabelToAxis);
      }

      return var2;
   }

   @Override
   protected void defineAxisPosition() {
      this.axisPosition = this.chartView.getInnerChartBottom();
      if (this.hasAxis) {
         this.axisPosition = this.axisPosition + this.chartView.style.axisThickness / 2.0F;
      }
   }

   @Override
   protected void defineStaticLabelsPosition() {
      this.labelsStaticPos = this.axisPosition;
      if (this.labelsPositioning == AxisController.LabelPosition.INSIDE) {
         this.labelsStaticPos = this.labelsStaticPos - (float)this.distLabelToAxis;
         this.labelsStaticPos = this.labelsStaticPos - this.chartView.style.labelsPaint.descent();
         if (this.hasAxis) {
            this.labelsStaticPos = this.labelsStaticPos - this.chartView.style.axisThickness / 2.0F;
         }
      } else if (this.labelsPositioning == AxisController.LabelPosition.OUTSIDE) {
         this.labelsStaticPos = this.labelsStaticPos + (float)this.distLabelToAxis;
         this.labelsStaticPos = this.labelsStaticPos + ((float)this.getLabelsMaxHeight() - this.chartView.style.labelsPaint.descent());
         if (this.hasAxis) {
            this.labelsStaticPos = this.labelsStaticPos + this.chartView.style.axisThickness / 2.0F;
         }
      }
   }

   @Override
   void dispose() {
      super.dispose();
      this.defineMandatoryBorderSpacing(this.chartView.getInnerChartLeft(), (float)this.chartView.getChartRight());
      this.defineLabelsPosition(this.chartView.getInnerChartLeft(), this.chartView.getInnerChartRight());
   }

   @Override
   protected void draw(Canvas var1) {
      if (this.hasAxis) {
         var1.drawLine(
            this.chartView.getInnerChartLeft(), this.axisPosition, this.chartView.getInnerChartRight(), this.axisPosition, this.chartView.style.chartPaint
         );
      }

      if (this.labelsPositioning != AxisController.LabelPosition.NONE) {
         this.chartView.style.labelsPaint.setTextAlign(Align.CENTER);

         for (int var2 = 0; var2 < this.nLabels; var2++) {
            var1.drawText(this.labels.get(var2), this.labelsPos.get(var2), this.labelsStaticPos, this.chartView.style.labelsPaint);
         }
      }
   }

   void measure() {
      this.chartView.setInnerChartLeft(this.measureInnerChartLeft());
      this.chartView.setInnerChartRight(this.measureInnerChartRight());
      this.chartView.setInnerChartBottom(this.measureInnerChartBottom());
   }

   public float measureInnerChartLeft() {
      return this.labelsPositioning != AxisController.LabelPosition.NONE ? this.chartView.style.labelsPaint.measureText(this.labels.get(0)) / 2.0F : 0.0F;
   }

   public float measureInnerChartRight() {
      int var6 = this.nLabels;
      float var3 = 0.0F;
      float var2;
      if (var6 > 0) {
         var2 = this.chartView.style.labelsPaint.measureText(this.labels.get(this.nLabels - 1));
      } else {
         var2 = 0.0F;
      }

      float var1 = var3;
      if (this.labelsPositioning != AxisController.LabelPosition.NONE) {
         float var4 = this.borderSpacing;
         float var5 = this.mandatoryBorderSpacing;
         var2 /= 2.0F;
         var1 = var3;
         if (var4 + var5 < var2) {
            var1 = var2 - (this.borderSpacing + this.mandatoryBorderSpacing);
         }
      }

      return (float)this.chartView.getChartRight() - var1;
   }

   float parsePos(int var1, double var2) {
      return this.handleValues
         ? (float)(
            (double)this.chartView.getInnerChartLeft()
               + (var2 - (double)this.minLabelValue) * (double)this.screenStep / (double)(this.labelsValues.get(1) - this.minLabelValue)
         )
         : this.labelsPos.get(var1);
   }
}
