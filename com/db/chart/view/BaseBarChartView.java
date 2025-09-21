package com.db.chart.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.db.chart.model.ChartSet;
import com.db.williamchart.R;
import java.util.ArrayList;

public abstract class BaseBarChartView extends ChartView {
   float barWidth;
   float drawingOffset;
   final BaseBarChartView.Style style;

   public BaseBarChartView(Context var1) {
      super(var1);
      this.style = new BaseBarChartView.Style(this);
   }

   public BaseBarChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.style = new BaseBarChartView.Style(this, var1.getTheme().obtainStyledAttributes(var2, R.styleable.ChartAttrs, 0, 0));
   }

   void calculateBarsWidth(int var1, float var2, float var3) {
      this.barWidth = (var3 - var2 - this.style.barSpacing / 2.0F - this.style.setSpacing * (float)(var1 - 1)) / (float)var1;
   }

   void calculatePositionOffset(int var1) {
      if (var1 % 2 == 0) {
         this.drawingOffset = (float)var1 * this.barWidth / 2.0F + (float)(var1 - 1) * (this.style.setSpacing / 2.0F);
      } else {
         this.drawingOffset = (float)var1 * this.barWidth / 2.0F + (float)((var1 - 1) / 2) * this.style.setSpacing;
      }
   }

   void drawBar(Canvas var1, float var2, float var3, float var4, float var5) {
      var1.drawRoundRect(
         new RectF((float)((int)var2), (float)((int)var3), (float)((int)var4), (float)((int)var5)),
         this.style.cornerRadius,
         this.style.cornerRadius,
         this.style.barPaint
      );
   }

   void drawBarBackground(Canvas var1, float var2, float var3, float var4, float var5) {
      var1.drawRoundRect(
         new RectF((float)((int)var2), (float)((int)var3), (float)((int)var4), (float)((int)var5)),
         this.style.cornerRadius,
         this.style.cornerRadius,
         this.style.barBackgroundPaint
      );
   }

   @Override
   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.style.init();
   }

   @Override
   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.style.clean();
   }

   @Override
   protected void onDrawChart(Canvas var1, ArrayList<ChartSet> var2) {
   }

   @Override
   public void reset() {
      super.reset();
      this.setMandatoryBorderSpacing();
   }

   public void setBarBackgroundColor(int var1) {
      this.style.hasBarBackground = true;
      this.style.mBarBackgroundColor = var1;
      if (this.style.barBackgroundPaint != null) {
         this.style.barBackgroundPaint.setColor(this.style.mBarBackgroundColor);
      }
   }

   public void setBarSpacing(float var1) {
      this.style.barSpacing = var1;
   }

   public void setRoundCorners(float var1) {
      this.style.cornerRadius = var1;
   }

   public void setSetSpacing(float var1) {
      this.style.setSpacing = var1;
   }

   public class Style {
      private static final int DEFAULT_COLOR = -16777216;
      Paint barBackgroundPaint;
      Paint barPaint;
      float barSpacing;
      float cornerRadius;
      boolean hasBarBackground;
      private int mBarBackgroundColor;
      float setSpacing;
      final BaseBarChartView this$0;

      Style(BaseBarChartView var1) {
         this.this$0 = var1;
         this.mBarBackgroundColor = -16777216;
         this.hasBarBackground = false;
         this.barSpacing = var1.getResources().getDimension(R.dimen.bar_spacing);
         this.setSpacing = var1.getResources().getDimension(R.dimen.set_spacing);
      }

      Style(BaseBarChartView var1, TypedArray var2) {
         this.this$0 = var1;
         this.mBarBackgroundColor = -16777216;
         this.hasBarBackground = false;
         this.barSpacing = var2.getDimension(R.styleable.BarChartAttrs_chart_barSpacing, var1.getResources().getDimension(R.dimen.bar_spacing));
         this.setSpacing = var2.getDimension(R.styleable.BarChartAttrs_chart_barSpacing, var1.getResources().getDimension(R.dimen.set_spacing));
      }

      private void clean() {
         this.barPaint = null;
         this.barBackgroundPaint = null;
      }

      private void init() {
         Paint var1 = new Paint();
         this.barPaint = var1;
         var1.setStyle(android.graphics.Paint.Style.FILL);
         var1 = new Paint();
         this.barBackgroundPaint = var1;
         var1.setColor(this.mBarBackgroundColor);
         this.barBackgroundPaint.setStyle(android.graphics.Paint.Style.FILL);
      }
   }
}
