package com.db.chart.view;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import com.db.chart.Tools;
import com.db.chart.model.ChartEntry;
import com.db.chart.model.ChartSet;
import com.db.williamchart.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class AxisController {
   private static final int DEFAULT_STEP = 1;
   float axisPosition;
   float borderSpacing;
   final ChartView chartView;
   int distLabelToAxis;
   boolean handleValues;
   boolean hasAxis;
   DecimalFormat labelFormat;
   private int labelHeight;
   ArrayList<String> labels;
   ArrayList<Float> labelsPos;
   AxisController.LabelPosition labelsPositioning;
   float labelsStaticPos;
   ArrayList<Integer> labelsValues;
   float mandatoryBorderSpacing;
   int maxLabelValue;
   int minLabelValue;
   int nLabels;
   float screenStep;
   int step;
   float topSpacing;

   AxisController(ChartView var1) {
      this.chartView = var1;
      this.reset();
   }

   AxisController(ChartView var1, TypedArray var2) {
      this(var1);
   }

   private float[] calcBorderValues() {
      Iterator var5 = this.chartView.data.iterator();
      float var4 = -2.1474836E9F;
      float var3 = 2.1474836E9F;

      while (var5.hasNext()) {
         Iterator var7 = ((ChartSet)var5.next()).getEntries().iterator();
         float var2 = var3;
         float var1 = var4;

         while (true) {
            var4 = var1;
            var3 = var2;
            if (!var7.hasNext()) {
               break;
            }

            ChartEntry var6 = (ChartEntry)var7.next();
            var3 = var1;
            if (var6.getValue() >= var1) {
               var3 = var6.getValue();
            }

            var1 = var3;
            if (var6.getValue() <= var2) {
               var2 = var6.getValue();
               var1 = var3;
            }
         }
      }

      return new float[]{var3, var4};
   }

   private ArrayList<Integer> calcLabels() {
      float[] var6 = this.calcBorderValues();
      float var1 = var6[0];
      float var2 = var6[1];
      if (this.minLabelValue == 0 && this.maxLabelValue == 0) {
         if (var2 < 0.0F) {
            this.maxLabelValue = 0;
         } else {
            this.maxLabelValue = (int)Math.ceil((double)var2);
         }

         if (var1 > 0.0F) {
            this.minLabelValue = 0;
         } else {
            this.minLabelValue = (int)Math.floor((double)var1);
         }

         while (true) {
            int var3 = this.maxLabelValue;
            int var4 = this.minLabelValue;
            int var5 = this.step;
            if ((var3 - var4) % var5 == 0) {
               if (var4 == var3) {
                  this.maxLabelValue = var3 + var5;
               }
               break;
            }

            this.maxLabelValue = var3 + 1;
         }
      }

      ArrayList var10 = new ArrayList();

      for (int var7 = this.minLabelValue; var7 <= this.maxLabelValue; var7 += this.step) {
         var10.add(var7);
      }

      int var9 = (Integer)var10.get(var10.size() - 1);
      int var8 = this.maxLabelValue;
      if (var9 < var8) {
         var10.add(var8);
      }

      return var10;
   }

   private ArrayList<String> getLabelsFromData() {
      int var2 = this.chartView.data.get(0).size();
      ArrayList var3 = new ArrayList(var2);

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(this.chartView.data.get(0).getLabel(var1));
      }

      return var3;
   }

   private ArrayList<String> getLabelsFromValues() {
      int var2 = this.labelsValues.size();
      ArrayList var3 = new ArrayList(var2);

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(this.labelFormat.format(this.labelsValues.get(var1)));
      }

      return var3;
   }

   protected abstract void defineAxisPosition();

   void defineLabels() {
      if (this.handleValues) {
         this.labelsValues = this.calcLabels();
         this.labels = this.getLabelsFromValues();
      } else {
         this.labels = this.getLabelsFromData();
      }

      this.nLabels = this.labels.size();
   }

   void defineLabelsPosition(float var1, float var2) {
      this.labelsPos = new ArrayList<>(this.nLabels);
      float var5 = this.topSpacing;
      float var4 = this.borderSpacing;
      float var3 = this.mandatoryBorderSpacing;
      this.screenStep = (var2 - var1 - var5 - var4 * 2.0F - 2.0F * var3) / (float)(this.nLabels - 1);
      var1 = var1 + var4 + var3;

      for (int var6 = 0; var6 < this.nLabels; var6++) {
         this.labelsPos.add(var1);
         var1 += this.screenStep;
      }
   }

   void defineMandatoryBorderSpacing(float var1, float var2) {
      if (this.mandatoryBorderSpacing == 1.0F) {
         this.mandatoryBorderSpacing = (var2 - var1 - this.borderSpacing * 2.0F) / (float)this.nLabels / 2.0F;
      }
   }

   protected abstract void defineStaticLabelsPosition();

   void dispose() {
      this.defineAxisPosition();
      this.defineStaticLabelsPosition();
   }

   protected abstract void draw(Canvas var1);

   int getLabelsMaxHeight() {
      if (this.labelHeight == -1) {
         this.labelHeight = (int)(this.chartView.style.labelsPaint.descent() - this.chartView.style.labelsPaint.ascent());
      }

      return this.labelHeight;
   }

   void init() {
      this.defineLabels();
   }

   void reset() {
      this.distLabelToAxis = (int)this.chartView.getResources().getDimension(R.dimen.axis_dist_from_label);
      this.mandatoryBorderSpacing = 0.0F;
      this.borderSpacing = 0.0F;
      this.topSpacing = 0.0F;
      this.step = 1;
      this.labelsStaticPos = 0.0F;
      this.labelsPositioning = AxisController.LabelPosition.OUTSIDE;
      this.labelFormat = new DecimalFormat();
      this.axisPosition = 0.0F;
      this.minLabelValue = 0;
      this.maxLabelValue = 0;
      this.labelHeight = -1;
      this.hasAxis = true;
      this.handleValues = false;
   }

   public void setAxisLabelsSpacing(float var1) {
      this.distLabelToAxis = (int)var1;
   }

   public void setBorderValues(int var1, int var2) {
      if (var1 > 0) {
         this.step = Tools.GCD(var1, var2);
      }

      this.maxLabelValue = var2;
      this.minLabelValue = var1;
   }

   public void setBorderValues(int var1, int var2, int var3) {
      if ((var2 - var1) % var3 == 0) {
         this.step = var3;
         this.maxLabelValue = var2;
         this.minLabelValue = var1;
      } else {
         throw new IllegalArgumentException("Step value must be a divisor of distance between minValue and maxValue");
      }
   }

   public static enum LabelPosition {
      INSIDE,
      NONE,
      OUTSIDE;
      private static final AxisController.LabelPosition[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AxisController.LabelPosition var1 = new AxisController.LabelPosition();
         NONE = var1;
         AxisController.LabelPosition var0 = new AxisController.LabelPosition();
         OUTSIDE = var0;
         AxisController.LabelPosition var2 = new AxisController.LabelPosition();
         INSIDE = var2;
         $VALUES = new AxisController.LabelPosition[]{var1, var0, var2};
      }
   }
}
