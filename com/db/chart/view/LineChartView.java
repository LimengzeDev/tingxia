package com.db.chart.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import com.db.chart.Tools;
import com.db.chart.model.ChartEntry;
import com.db.chart.model.ChartSet;
import com.db.chart.model.LineSet;
import com.db.chart.model.Point;
import com.db.williamchart.R;
import java.util.ArrayList;

public class LineChartView extends ChartView {
   private float mClickableRadius;
   private final LineChartView.Style mStyle;

   public LineChartView(Context var1) {
      super(var1);
      this.setOrientation(ChartView.Orientation.VERTICAL);
      this.mStyle = new LineChartView.Style(this);
      this.mClickableRadius = this.getResources().getDimension(R.dimen.dot_region_radius);
   }

   public LineChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOrientation(ChartView.Orientation.VERTICAL);
      this.mStyle = new LineChartView.Style(this, var1.getTheme().obtainStyledAttributes(var2, R.styleable.ChartAttrs, 0, 0));
      this.mClickableRadius = this.getResources().getDimension(R.dimen.dot_region_radius);
   }

   private void applyShadow(Paint var1, LineSet var2) {
      var1.setAlpha((int)(var2.getAlpha() * 255.0F));
      float var5 = var2.getShadowRadius();
      float var4 = var2.getShadowDx();
      float var3 = var2.getShadowDy();
      int var6;
      if ((int)(var2.getAlpha() * 255.0F) < var2.getShadowColor()[0]) {
         var6 = (int)(var2.getAlpha() * 255.0F);
      } else {
         var6 = var2.getShadowColor()[0];
      }

      var1.setShadowLayer(var5, var4, var3, Color.argb(var6, var2.getShadowColor()[1], var2.getShadowColor()[2], var2.getShadowColor()[3]));
   }

   private void drawBackground(Canvas var1, Path var2, LineSet var3, float var4) {
      float var5 = super.getInnerChartBottom();
      this.mStyle.mFillPaint.setAlpha((int)(var3.getAlpha() * 255.0F));
      if (var3.hasFill()) {
         this.mStyle.mFillPaint.setColor(var3.getFillColor());
      }

      if (var3.hasGradientFill()) {
         this.mStyle
            .mFillPaint
            .setShader(
               new LinearGradient(
                  super.getInnerChartLeft(), var4, super.getInnerChartLeft(), var5, var3.getGradientColors(), var3.getGradientPositions(), TileMode.MIRROR
               )
            );
      }

      var2.lineTo(var3.getEntry(var3.getEnd() - 1).getX(), var5);
      var2.lineTo(var3.getEntry(var3.getBegin()).getX(), var5);
      var2.close();
      var1.drawPath(var2, this.mStyle.mFillPaint);
   }

   private void drawLine(Canvas var1, LineSet var2) {
      float var3 = this.getInnerChartBottom();
      Path var11 = new Path();
      Path var10 = new Path();
      int var8 = var2.getBegin();
      int var9 = var2.getEnd();
      int var7 = var8;

      while (var7 < var9) {
         float var6 = var2.getEntry(var7).getX();
         float var5 = var2.getEntry(var7).getY();
         float var4 = var3;
         if (var5 < var3) {
            var4 = var5;
         }

         if (var7 == var8) {
            var11.moveTo(var6, var5);
            var10.moveTo(var6, var5);
         } else {
            var11.lineTo(var6, var5);
            var10.lineTo(var6, var5);
         }

         var7++;
         var3 = var4;
      }

      if (var2.hasFill() || var2.hasGradientFill()) {
         this.drawBackground(var1, var10, var2, var3);
      }

      var1.drawPath(var11, this.mStyle.mLinePaint);
   }

   private void drawPoints(Canvas var1, LineSet var2) {
      int var3 = var2.getBegin();

      for (int var4 = var2.getEnd(); var3 < var4; var3++) {
         Point var5 = (Point)var2.getEntry(var3);
         if (var5.isVisible()) {
            this.mStyle.mDotsPaint.setColor(var5.getColor());
            this.mStyle.mDotsPaint.setAlpha((int)(var2.getAlpha() * 255.0F));
            this.applyShadow(this.mStyle.mDotsPaint, var2.getAlpha(), var5);
            var1.drawCircle(var5.getX(), var5.getY(), var5.getRadius(), this.mStyle.mDotsPaint);
            if (var5.hasStroke()) {
               this.mStyle.mDotsStrokePaint.setStrokeWidth(var5.getStrokeThickness());
               this.mStyle.mDotsStrokePaint.setColor(var5.getStrokeColor());
               this.mStyle.mDotsStrokePaint.setAlpha((int)(var2.getAlpha() * 255.0F));
               this.applyShadow(this.mStyle.mDotsStrokePaint, var2.getAlpha(), var5);
               var1.drawCircle(var5.getX(), var5.getY(), var5.getRadius(), this.mStyle.mDotsStrokePaint);
            }

            if (var5.getDrawable() != null) {
               Bitmap var6 = Tools.drawableToBitmap(var5.getDrawable());
               var1.drawBitmap(var6, var5.getX() - (float)(var6.getWidth() / 2), var5.getY() - (float)(var6.getHeight() / 2), this.mStyle.mDotsPaint);
            }
         }
      }
   }

   private void drawSmoothLine(Canvas var1, LineSet var2) {
      float var4 = this.getInnerChartBottom();
      Path var18 = new Path();
      var18.moveTo(var2.getEntry(var2.getBegin()).getX(), var2.getEntry(var2.getBegin()).getY());
      Path var17 = new Path();
      var17.moveTo(var2.getEntry(var2.getBegin()).getX(), var2.getEntry(var2.getBegin()).getY());
      int var12 = var2.getBegin();
      int var14 = var2.getEnd();

      while (var12 < var14 - 1) {
         float var7 = var2.getEntry(var12).getX();
         float var5 = var2.getEntry(var12).getY();
         float var3 = var4;
         if (var5 < var4) {
            var3 = var5;
         }

         int var13 = var12 + 1;
         float var6 = var2.getEntry(var13).getX();
         var4 = var2.getEntry(var13).getY();
         int var16 = var2.size();
         int var15 = var12 - 1;
         float var8 = var2.getEntry(si(var16, var15)).getX();
         float var10 = var2.getEntry(si(var2.size(), var15)).getY();
         var15 = var2.size();
         var12 += 2;
         float var11 = var2.getEntry(si(var15, var12)).getX();
         float var9 = var2.getEntry(si(var2.size(), var12)).getY();
         var8 = var7 + (var6 - var8) * 0.15F;
         var10 = var5 + (var4 - var10) * 0.15F;
         var7 = var6 - (var11 - var7) * 0.15F;
         var5 = var4 - (var9 - var5) * 0.15F;
         var18.cubicTo(var8, var10, var7, var5, var6, var4);
         var12 = var13;
         var17.cubicTo(var8, var10, var7, var5, var6, var4);
         var4 = var3;
      }

      if (var2.hasFill() || var2.hasGradientFill()) {
         this.drawBackground(var1, var17, var2, var4);
      }

      var1.drawPath(var18, this.mStyle.mLinePaint);
   }

   private static int si(int var0, int var1) {
      if (var1 > --var0) {
         return var0;
      } else {
         return var1 < 0 ? 0 : var1;
      }
   }

   @Override
   public ArrayList<ArrayList<Region>> defineRegions(ArrayList<ChartSet> var1) {
      ArrayList var5 = new ArrayList(var1.size());

      for (ChartSet var7 : var1) {
         ArrayList var6 = new ArrayList(var7.size());

         for (ChartEntry var10 : var7.getEntries()) {
            float var3 = var10.getX();
            float var2 = var10.getY();
            float var4 = this.mClickableRadius;
            var6.add(new Region((int)(var3 - var4), (int)(var2 - var4), (int)(var3 + var4), (int)(var2 + var4)));
         }

         var5.add(var6);
      }

      return var5;
   }

   @Override
   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.mStyle.init();
   }

   @Override
   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.mStyle.clean();
   }

   @Override
   public void onDrawChart(Canvas var1, ArrayList<ChartSet> var2) {
      for (LineSet var4 : var2) {
         if (var4.isVisible()) {
            this.mStyle.mLinePaint.setColor(var4.getColor());
            this.mStyle.mLinePaint.setStrokeWidth(var4.getThickness());
            this.applyShadow(this.mStyle.mLinePaint, var4);
            if (var4.isDashed()) {
               this.mStyle.mLinePaint.setPathEffect(new DashPathEffect(var4.getDashedIntervals(), (float)var4.getDashedPhase()));
            } else {
               this.mStyle.mLinePaint.setPathEffect(null);
            }

            if (!var4.isSmooth()) {
               this.drawLine(var1, var4);
            } else {
               this.drawSmoothLine(var1, var4);
            }

            this.drawPoints(var1, var4);
         }
      }
   }

   public LineChartView setClickablePointRadius(float var1) {
      this.mClickableRadius = var1;
      return this;
   }

   class Style {
      private Paint mDotsPaint;
      private Paint mDotsStrokePaint;
      private Paint mFillPaint;
      private Paint mLinePaint;
      final LineChartView this$0;

      Style(LineChartView var1) {
         this.this$0 = var1;
      }

      Style(LineChartView var1, TypedArray var2) {
         this.this$0 = var1;
      }

      private void clean() {
         this.mLinePaint = null;
         this.mFillPaint = null;
         this.mDotsPaint = null;
      }

      private void init() {
         Paint var1 = new Paint();
         this.mDotsPaint = var1;
         var1.setStyle(android.graphics.Paint.Style.FILL_AND_STROKE);
         this.mDotsPaint.setAntiAlias(true);
         var1 = new Paint();
         this.mDotsStrokePaint = var1;
         var1.setStyle(android.graphics.Paint.Style.STROKE);
         this.mDotsStrokePaint.setAntiAlias(true);
         var1 = new Paint();
         this.mLinePaint = var1;
         var1.setStyle(android.graphics.Paint.Style.STROKE);
         this.mLinePaint.setAntiAlias(true);
         var1 = new Paint();
         this.mFillPaint = var1;
         var1.setStyle(android.graphics.Paint.Style.FILL);
      }
   }
}
