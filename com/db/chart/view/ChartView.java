package com.db.chart.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewTreeObserver.OnPreDrawListener;
import android.widget.RelativeLayout;
import com.db.chart.listener.OnEntryClickListener;
import com.db.chart.model.ChartEntry;
import com.db.chart.model.ChartSet;
import com.db.chart.view.animation.Animation;
import com.db.chart.view.animation.style.BaseStyleAnimation;
import com.db.williamchart.R;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class ChartView extends RelativeLayout {
   private static final int DEFAULT_GRID_COLUMNS = 5;
   private static final int DEFAULT_GRID_ROWS = 5;
   private static final String TAG = "chart.view.ChartView";
   ArrayList<ChartSet> data;
   private final OnPreDrawListener drawListener = new OnPreDrawListener(this) {
      final ChartView this$0;

      {
         this.this$0 = var1;
      }

      public boolean onPreDraw() {
         this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
         this.this$0.style.init();
         ChartView var1 = this.this$0;
         var1.mChartTop = var1.getPaddingTop() + this.this$0.verController.getLabelsMaxHeight() / 2;
         var1 = this.this$0;
         var1.mChartBottom = var1.getMeasuredHeight() - this.this$0.getPaddingBottom();
         var1 = this.this$0;
         var1.mChartLeft = var1.getPaddingLeft();
         var1 = this.this$0;
         var1.mChartRight = var1.getMeasuredWidth() - this.this$0.getPaddingRight();
         var1 = this.this$0;
         var1.mInnerChartTop = (float)var1.mChartTop;
         var1 = this.this$0;
         var1.mInnerChartBottom = (float)var1.mChartBottom;
         var1 = this.this$0;
         var1.mInnerChartLeft = (float)var1.mChartLeft;
         var1 = this.this$0;
         var1.mInnerChartRight = (float)var1.mChartRight;
         this.this$0.verController.init();
         this.this$0.horController.init();
         this.this$0.verController.measure();
         this.this$0.horController.measure();
         this.this$0.verController.dispose();
         this.this$0.horController.dispose();
         if (this.this$0.mHasThresholdValue) {
            var1 = this.this$0;
            var1.mThresholdStartValue = var1.verController.parsePos(0, (double)this.this$0.mThresholdStartValue);
            var1 = this.this$0;
            var1.mThresholdEndValue = var1.verController.parsePos(0, (double)this.this$0.mThresholdEndValue);
         }

         this.this$0.digestData();
         var1 = this.this$0;
         var1.onPreDrawChart(var1.data);
         var1 = this.this$0;
         var1.mRegions = var1.defineRegions(var1.data);
         if (this.this$0.mAnim != null) {
            var1 = this.this$0;
            var1.data = var1.mAnim.prepareEnterAnimation(this.this$0);
         }

         if (VERSION.SDK_INT >= 11) {
            this.this$0.setLayerType(1, null);
         }

         return this.this$0.mReadyToDraw = true;
      }
   };
   final XController horController;
   private Animation mAnim;
   private int mChartBottom;
   private int mChartLeft;
   private OnClickListener mChartListener;
   private int mChartRight;
   private int mChartTop;
   private OnEntryClickListener mEntryListener;
   private int mGridNColumns;
   private int mGridNRows;
   private ChartView.GridType mGridType;
   private boolean mHasThresholdLabel;
   private boolean mHasThresholdValue;
   private int mIndexClicked;
   private float mInnerChartBottom;
   private float mInnerChartLeft;
   private float mInnerChartRight;
   private float mInnerChartTop;
   private boolean mIsDrawing;
   private ChartView.Orientation mOrientation;
   private boolean mReadyToDraw;
   private ArrayList<ArrayList<Region>> mRegions;
   private int mSetClicked;
   private int mThresholdEndLabel;
   private float mThresholdEndValue;
   private int mThresholdStartLabel;
   private float mThresholdStartValue;
   private Tooltip mTooltip;
   final ChartView.Style style;
   final YController verController;

   public ChartView(Context var1) {
      super(var1);
      this.horController = new XController(this);
      this.verController = new YController(this);
      this.style = new ChartView.Style(this);
      this.init();
   }

   public ChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.horController = new XController(this, var1.getTheme().obtainStyledAttributes(var2, R.styleable.ChartAttrs, 0, 0));
      this.verController = new YController(this, var1.getTheme().obtainStyledAttributes(var2, R.styleable.ChartAttrs, 0, 0));
      this.style = new ChartView.Style(this, var1.getTheme().obtainStyledAttributes(var2, R.styleable.ChartAttrs, 0, 0));
      this.init();
   }

   private void addTooltip(Tooltip var1) {
      this.addView(var1);
      var1.setOn(true);
   }

   private void digestData() {
      int var2 = this.data.get(0).size();

      for (ChartSet var4 : this.data) {
         for (int var1 = 0; var1 < var2; var1++) {
            var4.getEntry(var1)
               .setCoordinates(this.horController.parsePos(var1, (double)var4.getValue(var1)), this.verController.parsePos(var1, (double)var4.getValue(var1)));
         }
      }
   }

   private void dismissTooltip(Tooltip var1) {
      this.dismissTooltip(var1, null, 0.0F);
   }

   private void dismissTooltip(Tooltip var1, Rect var2, float var3) {
      if (var1.hasExitAnimation()) {
         var1.animateExit(new Runnable(this, var1, var2, var3) {
            final ChartView this$0;
            final Rect val$rect;
            final Tooltip val$tooltip;
            final float val$value;

            {
               this.this$0 = var1;
               this.val$tooltip = var2;
               this.val$rect = var3;
               this.val$value = var4;
            }

            @Override
            public void run() {
               this.this$0.removeTooltip(this.val$tooltip);
               Rect var1 = this.val$rect;
               if (var1 != null) {
                  this.this$0.toggleTooltip(var1, this.val$value);
               }
            }
         });
      } else {
         this.removeTooltip(var1);
         if (var2 != null) {
            this.toggleTooltip(var2, var3);
         }
      }
   }

   private void display() {
      this.getViewTreeObserver().addOnPreDrawListener(this.drawListener);
      this.postInvalidate();
   }

   private void drawHorizontalGrid(Canvas var1) {
      float var3 = (this.getInnerChartBottom() - this.getInnerChartTop()) / (float)this.mGridNRows;

      for (float var2 = this.getInnerChartTop(); var2 < this.getInnerChartBottom(); var2 += var3) {
         var1.drawLine(this.getInnerChartLeft(), var2, this.getInnerChartRight(), var2, this.style.gridPaint);
      }

      if (!this.horController.hasAxis) {
         var1.drawLine(this.getInnerChartLeft(), this.getInnerChartBottom(), this.getInnerChartRight(), this.getInnerChartBottom(), this.style.gridPaint);
      }
   }

   private void drawThreshold(Canvas var1, float var2, float var3, float var4, float var5) {
      if (var2 != var4 && var3 != var5) {
         var1.drawRect(var2, var3, var4, var5, this.style.thresholdPaint);
      } else {
         var1.drawLine(var2, var3, var4, var5, this.style.thresholdPaint);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void drawVerticalGrid(Canvas var1) {
      float var4 = (this.getInnerChartRight() - this.getInnerChartLeft()) / (float)this.mGridNColumns;
      float var3 = this.getInnerChartLeft();
      float var2 = var3;
      if (this.verController.hasAxis) {
         var2 = var3 + var4;
      }

      while (var2 < this.getInnerChartRight()) {
         var1.drawLine(var2, this.getInnerChartTop(), var2, this.getInnerChartBottom(), this.style.gridPaint);
         var2 += var4;
      }

      var1.drawLine(this.getInnerChartRight(), this.getInnerChartTop(), this.getInnerChartRight(), this.getInnerChartBottom(), this.style.gridPaint);
   }

   private Rect getEntryRect(Region var1) {
      return new Rect(
         var1.getBounds().left - this.getPaddingLeft(),
         var1.getBounds().top - this.getPaddingTop(),
         var1.getBounds().right - this.getPaddingLeft(),
         var1.getBounds().bottom - this.getPaddingTop()
      );
   }

   private void init() {
      this.mReadyToDraw = false;
      this.mSetClicked = -1;
      this.mIndexClicked = -1;
      this.mHasThresholdValue = false;
      this.mHasThresholdLabel = false;
      this.mIsDrawing = false;
      this.data = new ArrayList<>();
      this.mRegions = new ArrayList<>();
      this.mGridType = ChartView.GridType.NONE;
      this.mGridNRows = 5;
      this.mGridNColumns = 5;
   }

   private void removeTooltip(Tooltip var1) {
      this.removeView(var1);
      var1.setOn(false);
   }

   private void toggleTooltip(Rect var1, float var2) {
      if (!this.mTooltip.on()) {
         this.mTooltip.prepare(var1, var2);
         this.showTooltip(this.mTooltip, true);
      } else {
         this.dismissTooltip(this.mTooltip, var1, var2);
      }
   }

   public void addData(ChartSet var1) {
      if (!this.data.isEmpty() && var1.size() != this.data.get(0).size()) {
         Log.e("chart.view.ChartView", "The number of entries between sets doesn't match.", new IllegalArgumentException());
      }

      if (var1 == null) {
         Log.e("chart.view.ChartView", "Chart data set can't be null", new IllegalArgumentException());
      }

      this.data.add(var1);
   }

   public void addData(ArrayList<ChartSet> var1) {
      this.data = var1;
   }

   public void animateSet(int var1, BaseStyleAnimation var2) {
      var2.play(this, this.data.get(var1));
   }

   protected void applyShadow(Paint var1, float var2, ChartEntry var3) {
      float var6 = var3.getShadowRadius();
      float var5 = var3.getShadowDx();
      float var4 = var3.getShadowDy();
      int var7 = (int)(var2 * 255.0F);
      if (var7 >= var3.getShadowColor()[0]) {
         var7 = var3.getShadowColor()[0];
      }

      var1.setShadowLayer(var6, var5, var4, Color.argb(var7, var3.getShadowColor()[1], var3.getShadowColor()[2], var3.getShadowColor()[3]));
   }

   public boolean canIPleaseAskYouToDraw() {
      return this.mIsDrawing ^ true;
   }

   ArrayList<ArrayList<Region>> defineRegions(ArrayList<ChartSet> var1) {
      return this.mRegions;
   }

   public void dismiss() {
      this.dismiss(this.mAnim);
   }

   public void dismiss(int var1) {
      this.data.get(var1).setVisible(false);
      this.invalidate();
   }

   public void dismiss(Animation var1) {
      if (var1 != null) {
         this.mAnim = var1;
         Runnable var2 = var1.getEndAction();
         this.mAnim.setEndAction(new Runnable(this, var2) {
            final ChartView this$0;
            final Runnable val$endAction;

            {
               this.this$0 = var1;
               this.val$endAction = var2;
            }

            @Override
            public void run() {
               Runnable var1 = this.val$endAction;
               if (var1 != null) {
                  var1.run();
               }

               this.this$0.data.clear();
               this.this$0.invalidate();
            }
         });
         this.data = this.mAnim.prepareExitAnimation(this);
      } else {
         this.data.clear();
      }

      this.invalidate();
   }

   public void dismissAllTooltips() {
      this.removeAllViews();
      Tooltip var1 = this.mTooltip;
      if (var1 != null) {
         var1.setOn(false);
      }
   }

   float getBorderSpacing() {
      return this.mOrientation == ChartView.Orientation.VERTICAL ? this.horController.borderSpacing : this.verController.borderSpacing;
   }

   public Animation getChartAnimation() {
      return this.mAnim;
   }

   int getChartBottom() {
      return this.mChartBottom;
   }

   int getChartLeft() {
      return this.mChartLeft;
   }

   int getChartRight() {
      return this.mChartRight;
   }

   int getChartTop() {
      return this.mChartTop;
   }

   public ArrayList<ChartSet> getData() {
      return this.data;
   }

   public ArrayList<Rect> getEntriesArea(int var1) {
      ArrayList var3 = new ArrayList(this.mRegions.get(var1).size());
      Iterator var2 = this.mRegions.get(var1).iterator();

      while (var2.hasNext()) {
         var3.add(this.getEntryRect((Region)var2.next()));
      }

      return var3;
   }

   public float getInnerChartBottom() {
      return this.mInnerChartBottom;
   }

   public float getInnerChartLeft() {
      return this.mInnerChartLeft;
   }

   public float getInnerChartRight() {
      return this.mInnerChartRight;
   }

   public float getInnerChartTop() {
      return (float)this.mChartTop;
   }

   public ChartView.Orientation getOrientation() {
      return this.mOrientation;
   }

   int getStep() {
      return this.mOrientation == ChartView.Orientation.VERTICAL ? this.verController.step : this.horController.step;
   }

   public float getZeroPosition() {
      return this.mOrientation == ChartView.Orientation.VERTICAL ? this.verController.parsePos(0, 0.0) : this.horController.parsePos(0, 0.0);
   }

   public void notifyDataUpdate() {
      Animation var1 = this.mAnim;
      if (var1 != null && !var1.isPlaying() && this.mReadyToDraw || this.mAnim == null && this.mReadyToDraw) {
         ArrayList var4 = new ArrayList(this.data.size());
         ArrayList var2 = new ArrayList(this.data.size());
         Iterator var3 = this.data.iterator();

         while (var3.hasNext()) {
            var4.add(((ChartSet)var3.next()).getScreenPoints());
         }

         this.digestData();
         var3 = this.data.iterator();

         while (var3.hasNext()) {
            var2.add(((ChartSet)var3.next()).getScreenPoints());
         }

         this.mRegions = this.defineRegions(this.data);
         Animation var6 = this.mAnim;
         if (var6 != null) {
            this.data = var6.prepareUpdateAnimation(this, var4, var2);
         }

         this.invalidate();
      } else {
         Log.w("chart.view.ChartView", "Unexpected data update notification. Chart is still not displayed or still displaying.");
      }
   }

   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.setWillNotDraw(false);
      this.style.init();
   }

   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.style.clean();
   }

   protected void onDraw(Canvas var1) {
      this.mIsDrawing = true;
      super.onDraw(var1);
      if (this.mReadyToDraw) {
         if (this.mGridType == ChartView.GridType.FULL || this.mGridType == ChartView.GridType.VERTICAL) {
            this.drawVerticalGrid(var1);
         }

         if (this.mGridType == ChartView.GridType.FULL || this.mGridType == ChartView.GridType.HORIZONTAL) {
            this.drawHorizontalGrid(var1);
         }

         this.verController.draw(var1);
         if (this.mHasThresholdValue) {
            this.drawThreshold(var1, this.getInnerChartLeft(), this.mThresholdStartValue, this.getInnerChartRight(), this.mThresholdEndValue);
         }

         if (this.mHasThresholdLabel) {
            this.drawThreshold(
               var1,
               this.data.get(0).getEntry(this.mThresholdStartLabel).getX(),
               this.getInnerChartTop(),
               this.data.get(0).getEntry(this.mThresholdEndLabel).getX(),
               this.getInnerChartBottom()
            );
         }

         if (!this.data.isEmpty()) {
            this.onDrawChart(var1, this.data);
         }

         this.horController.draw(var1);
      }

      this.mIsDrawing = false;
   }

   protected abstract void onDrawChart(Canvas var1, ArrayList<ChartSet> var2);

   public void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      int var4 = MeasureSpec.getMode(var1);
      int var3 = MeasureSpec.getMode(var2);
      if (var4 == Integer.MIN_VALUE) {
         var1 = 200;
      }

      if (var3 == Integer.MIN_VALUE) {
         var2 = 100;
      }

      this.setMeasuredDimension(var1, var2);
   }

   void onPreDrawChart(ArrayList<ChartSet> var1) {
   }

   public boolean onTouchEvent(MotionEvent var1) {
      Animation var6 = this.mAnim;
      if (var6 == null || !var6.isPlaying()) {
         if (var1.getAction() == 0 && (this.mTooltip != null || this.mEntryListener != null)) {
            ArrayList var11 = this.mRegions;
            if (var11 != null) {
               int var4 = var11.size();
               int var5 = this.mRegions.get(0).size();

               for (int var10 = 0; var10 < var4; var10++) {
                  for (int var3 = 0; var3 < var5; var3++) {
                     if (this.mRegions.get(var10).get(var3).contains((int)var1.getX(), (int)var1.getY())) {
                        this.mSetClicked = var10;
                        this.mIndexClicked = var3;
                     }
                  }
               }

               return true;
            }
         }

         if (var1.getAction() == 1) {
            int var2 = this.mSetClicked;
            if (var2 != -1 && this.mIndexClicked != -1) {
               if (this.mRegions.get(var2).get(this.mIndexClicked).contains((int)var1.getX(), (int)var1.getY())) {
                  OnEntryClickListener var9 = this.mEntryListener;
                  if (var9 != null) {
                     var9.onClick(
                        this.mSetClicked, this.mIndexClicked, new Rect(this.getEntryRect(this.mRegions.get(this.mSetClicked).get(this.mIndexClicked)))
                     );
                  }

                  if (this.mTooltip != null) {
                     this.toggleTooltip(
                        this.getEntryRect(this.mRegions.get(this.mSetClicked).get(this.mIndexClicked)),
                        this.data.get(this.mSetClicked).getValue(this.mIndexClicked)
                     );
                  }
               }

               this.mSetClicked = -1;
               this.mIndexClicked = -1;
            } else {
               OnClickListener var7 = this.mChartListener;
               if (var7 != null) {
                  var7.onClick(this);
               }

               Tooltip var8 = this.mTooltip;
               if (var8 != null && var8.on()) {
                  this.dismissTooltip(this.mTooltip);
               }
            }
         }
      }

      return true;
   }

   public void reset() {
      Animation var1 = this.mAnim;
      if (var1 != null && var1.isPlaying()) {
         this.mAnim.cancel();
      }

      this.init();
      if (this.horController.mandatoryBorderSpacing != 0.0F) {
         this.horController.reset();
      }

      if (this.verController.mandatoryBorderSpacing != 0.0F) {
         this.verController.reset();
      }

      this.mHasThresholdLabel = false;
      this.mHasThresholdValue = false;
      this.style.thresholdPaint = null;
      this.style.gridPaint = null;
   }

   public ChartView setAxisBorderValues(int var1, int var2) {
      if (this.mOrientation == ChartView.Orientation.VERTICAL) {
         this.verController.setBorderValues(var1, var2);
      } else {
         this.horController.setBorderValues(var1, var2);
      }

      return this;
   }

   public ChartView setAxisBorderValues(int var1, int var2, int var3) {
      if (this.mOrientation == ChartView.Orientation.VERTICAL) {
         this.verController.setBorderValues(var1, var2, var3);
      } else {
         this.horController.setBorderValues(var1, var2, var3);
      }

      return this;
   }

   public ChartView setAxisColor(int var1) {
      this.style.axisColor = var1;
      return this;
   }

   public ChartView setAxisLabelsSpacing(float var1) {
      this.horController.setAxisLabelsSpacing(var1);
      this.verController.setAxisLabelsSpacing(var1);
      return this;
   }

   public ChartView setAxisThickness(float var1) {
      this.style.axisThickness = var1;
      return this;
   }

   public ChartView setBorderSpacing(float var1) {
      if (this.mOrientation == ChartView.Orientation.VERTICAL) {
         this.horController.borderSpacing = var1;
      } else {
         this.verController.borderSpacing = var1;
      }

      return this;
   }

   public ChartView setFontSize(int var1) {
      this.style.fontSize = (float)var1;
      return this;
   }

   public ChartView setGrid(ChartView.GridType var1, int var2, int var3, Paint var4) {
      if (var2 >= 1 && var3 >= 1) {
         this.mGridType = var1;
         this.mGridNRows = var2;
         this.mGridNColumns = var3;
         this.style.gridPaint = var4;
         return this;
      } else {
         throw new IllegalArgumentException("Number of rows/columns can't be lesser than 1.");
      }
   }

   public ChartView setGrid(ChartView.GridType var1, Paint var2) {
      this.mGridType = var1;
      this.style.gridPaint = var2;
      return this;
   }

   void setInnerChartBottom(float var1) {
      if (var1 < this.mInnerChartBottom) {
         this.mInnerChartBottom = var1;
      }
   }

   void setInnerChartLeft(float var1) {
      if (var1 > this.mInnerChartLeft) {
         this.mInnerChartLeft = var1;
      }
   }

   void setInnerChartRight(float var1) {
      if (var1 < this.mInnerChartRight) {
         this.mInnerChartRight = var1;
      }
   }

   void setInnerChartTop(float var1) {
      if (var1 > this.mInnerChartTop) {
         this.mInnerChartTop = var1;
      }
   }

   public ChartView setLabelThreshold(int var1, int var2, Paint var3) {
      this.mHasThresholdLabel = true;
      this.mThresholdStartLabel = var1;
      this.mThresholdEndLabel = var2;
      this.style.thresholdPaint = var3;
      return this;
   }

   public ChartView setLabelsColor(int var1) {
      this.style.labelsColor = var1;
      return this;
   }

   public ChartView setLabelsFormat(DecimalFormat var1) {
      if (this.mOrientation == ChartView.Orientation.VERTICAL) {
         this.verController.labelFormat = var1;
      } else {
         this.horController.labelFormat = var1;
      }

      return this;
   }

   void setMandatoryBorderSpacing() {
      if (this.mOrientation == ChartView.Orientation.VERTICAL) {
         this.horController.mandatoryBorderSpacing = 1.0F;
      } else {
         this.verController.mandatoryBorderSpacing = 1.0F;
      }
   }

   public void setOnClickListener(OnClickListener var1) {
      this.mChartListener = var1;
   }

   public void setOnEntryClickListener(OnEntryClickListener var1) {
      this.mEntryListener = var1;
   }

   void setOrientation(ChartView.Orientation var1) {
      this.mOrientation = var1;
      if (var1 == ChartView.Orientation.VERTICAL) {
         this.verController.handleValues = true;
      } else {
         this.horController.handleValues = true;
      }
   }

   public ChartView setStep(int var1) {
      if (var1 > 0) {
         if (this.mOrientation == ChartView.Orientation.VERTICAL) {
            this.verController.step = var1;
         } else {
            this.horController.step = var1;
         }

         return this;
      } else {
         throw new IllegalArgumentException("Step can't be lower or equal to 0");
      }
   }

   public void setTooltips(Tooltip var1) {
      this.mTooltip = var1;
   }

   public ChartView setTopSpacing(float var1) {
      if (this.mOrientation == ChartView.Orientation.VERTICAL) {
         this.verController.topSpacing = var1;
      } else {
         this.horController.borderSpacing = var1;
      }

      return this;
   }

   public ChartView setTypeface(Typeface var1) {
      this.style.typeface = var1;
      return this;
   }

   public ChartView setValueThreshold(float var1, float var2, Paint var3) {
      this.mHasThresholdValue = true;
      this.mThresholdStartValue = var1;
      this.mThresholdEndValue = var2;
      this.style.thresholdPaint = var3;
      return this;
   }

   public ChartView setXAxis(boolean var1) {
      this.horController.hasAxis = var1;
      return this;
   }

   public ChartView setXLabels(AxisController.LabelPosition var1) {
      this.horController.labelsPositioning = var1;
      return this;
   }

   public ChartView setYAxis(boolean var1) {
      this.verController.hasAxis = var1;
      return this;
   }

   public ChartView setYLabels(AxisController.LabelPosition var1) {
      this.verController.labelsPositioning = var1;
      return this;
   }

   public void show() {
      Iterator var1 = this.data.iterator();

      while (var1.hasNext()) {
         ((ChartSet)var1.next()).setVisible(true);
      }

      this.display();
   }

   public void show(int var1) {
      this.data.get(var1).setVisible(true);
      this.display();
   }

   public void show(Animation var1) {
      this.mAnim = var1;
      this.show();
   }

   public void showTooltip(Tooltip var1, boolean var2) {
      if (var2) {
         var1.correctPosition(this.mChartLeft, this.mChartTop, this.mChartRight, this.mChartBottom);
      }

      if (var1.hasEnterAnimation()) {
         var1.animateEnter();
      }

      this.addTooltip(var1);
   }

   public ChartView updateValues(int var1, float[] var2) {
      if (var2.length != this.data.get(var1).size()) {
         Log.e("chart.view.ChartView", "New values size doesn't match current dataset size.", new IllegalArgumentException());
      }

      this.data.get(var1).updateValues(var2);
      return this;
   }

   public static enum GridType {
      FULL,
      HORIZONTAL,
      NONE,
      VERTICAL;
      private static final ChartView.GridType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ChartView.GridType var0 = new ChartView.GridType();
         FULL = var0;
         ChartView.GridType var1 = new ChartView.GridType();
         VERTICAL = var1;
         ChartView.GridType var2 = new ChartView.GridType();
         HORIZONTAL = var2;
         ChartView.GridType var3 = new ChartView.GridType();
         NONE = var3;
         $VALUES = new ChartView.GridType[]{var0, var1, var2, var3};
      }
   }

   public static enum Orientation {
      HORIZONTAL,
      VERTICAL;
      private static final ChartView.Orientation[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ChartView.Orientation var0 = new ChartView.Orientation();
         HORIZONTAL = var0;
         ChartView.Orientation var1 = new ChartView.Orientation();
         VERTICAL = var1;
         $VALUES = new ChartView.Orientation[]{var0, var1};
      }
   }

   class Style {
      private static final int DEFAULT_COLOR = -16777216;
      int axisColor;
      float axisThickness;
      Paint chartPaint;
      float fontSize;
      Paint gridPaint;
      int labelsColor;
      Paint labelsPaint;
      final ChartView this$0;
      Paint thresholdPaint;
      Typeface typeface;

      Style(ChartView var1) {
         this.this$0 = var1;
         this.axisColor = -16777216;
         this.axisThickness = var1.getResources().getDimension(R.dimen.grid_thickness);
         this.labelsColor = -16777216;
         this.fontSize = var1.getResources().getDimension(R.dimen.font_size);
      }

      Style(ChartView var1, TypedArray var2) {
         this.this$0 = var1;
         this.axisColor = var2.getColor(R.styleable.ChartAttrs_chart_axisColor, -16777216);
         this.axisThickness = var2.getDimension(R.styleable.ChartAttrs_chart_axisThickness, var1.getResources().getDimension(R.dimen.axis_thickness));
         this.labelsColor = var2.getColor(R.styleable.ChartAttrs_chart_labelColor, -16777216);
         this.fontSize = var2.getDimension(R.styleable.ChartAttrs_chart_fontSize, var1.getResources().getDimension(R.dimen.font_size));
         String var3 = var2.getString(R.styleable.ChartAttrs_chart_typeface);
         if (var3 != null) {
            this.typeface = Typeface.createFromAsset(var1.getResources().getAssets(), var3);
         }
      }

      private void init() {
         Paint var1 = new Paint();
         this.chartPaint = var1;
         var1.setColor(this.axisColor);
         this.chartPaint.setStyle(android.graphics.Paint.Style.STROKE);
         this.chartPaint.setStrokeWidth(this.axisThickness);
         this.chartPaint.setAntiAlias(true);
         var1 = new Paint();
         this.labelsPaint = var1;
         var1.setColor(this.labelsColor);
         this.labelsPaint.setStyle(android.graphics.Paint.Style.FILL_AND_STROKE);
         this.labelsPaint.setAntiAlias(true);
         this.labelsPaint.setTextSize(this.fontSize);
         this.labelsPaint.setTypeface(this.typeface);
      }

      public void clean() {
         this.chartPaint = null;
         this.labelsPaint = null;
         this.gridPaint = null;
         this.thresholdPaint = null;
      }
   }
}
