package com.db.chart.view.animation;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.db.chart.model.ChartSet;
import com.db.chart.view.ChartView;
import com.db.chart.view.animation.easing.BaseEasingMethod;
import com.db.chart.view.animation.easing.QuintEase;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Animation {
   private static final int DEFAULT_ALPHA_OFF = -1;
   private static final int DEFAULT_DURATION = 1000;
   private static final float DEFAULT_OVERLAP_FACTOR = 1.0F;
   private static final long DELAY_BETWEEN_UPDATES = 20L;
   private static final String TAG = "animation.Animation";
   private int mAlphaSpeed;
   private final Runnable mAnimator = new Runnable(this) {
      final Animation this$0;

      {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         if (this.this$0.mChartView.canIPleaseAskYouToDraw()) {
            ChartView var1 = this.this$0.mChartView;
            Animation var2 = this.this$0;
            var1.addData(var2.getUpdate(var2.mChartView.getData()));
            this.this$0.mChartView.postInvalidate();
         }
      }
   };
   private boolean mCancelled;
   private ChartView mChartView;
   private long[] mCurrentDuration;
   private long mCurrentGlobalDuration;
   private int mDuration;
   private BaseEasingMethod mEasing;
   private long mGlobalDuration;
   private long mGlobalInitTime;
   private long[] mInitTime;
   private int[] mOrder;
   private float mOverlapingFactor;
   private PathMeasure[][] mPathMeasures;
   private boolean mPlaying;
   private Runnable mRunnable;
   private float[] mSetsAlpha;
   private float mStartXFactor;
   private float mStartYFactor;

   public Animation() {
      this.init(1000);
   }

   public Animation(int var1) {
      this.init(var1);
   }

   private boolean getEntryUpdate(int var1, int var2, float var3, float[] var4) {
      PathMeasure[][] var5 = this.mPathMeasures;
      return var5[var1][var2].getPosTan(var5[var1][var2].getLength() * this.mEasing.next(var3), var4, null);
   }

   private ArrayList<ChartSet> getUpdate(ArrayList<ChartSet> var1) {
      int var5 = var1.size();
      int var6 = ((ChartSet)var1.get(0)).size();
      long var7 = System.currentTimeMillis();
      this.mCurrentGlobalDuration = var7 - this.mGlobalInitTime;

      for (int var3 = 0; var3 < var6; var3++) {
         long var9 = var7 - this.mInitTime[var3];
         if (var9 < 0L) {
            this.mCurrentDuration[var3] = 0L;
         } else {
            this.mCurrentDuration[var3] = var9;
         }
      }

      long var14 = this.mCurrentGlobalDuration;
      var7 = this.mGlobalDuration;
      if (var14 > var7) {
         this.mCurrentGlobalDuration = var7;
      }

      float[] var11 = new float[2];

      for (int var12 = 0; var12 < var5; var12++) {
         for (int var4 = 0; var4 < var6; var4++) {
            float var2 = this.normalizeTime(var4);
            if (this.mAlphaSpeed != -1 && this.mEasing.getState() != 1) {
               ((ChartSet)var1.get(var12)).setAlpha(this.mEasing.next(var2) * (float)this.mAlphaSpeed * this.mSetsAlpha[var12]);
            }

            if (!this.getEntryUpdate(var12, var4, var2, var11)) {
               var11[0] = ((ChartSet)var1.get(var12)).getEntry(var4).getX();
               var11[1] = ((ChartSet)var1.get(var12)).getEntry(var4).getY();
            }

            ((ChartSet)var1.get(var12)).getEntry(var4).setCoordinates(var11[0], var11[1]);
         }
      }

      if (this.mCurrentGlobalDuration < this.mGlobalDuration && !this.mCancelled) {
         this.mChartView.postDelayed(this.mAnimator, 20L);
         this.mCurrentGlobalDuration += 20L;
      } else {
         this.mCurrentGlobalDuration = 0L;
         this.mGlobalInitTime = 0L;
         Runnable var15 = this.mRunnable;
         if (var15 != null) {
            var15.run();
         }

         this.mPlaying = false;
      }

      return var1;
   }

   private void init(int var1) {
      this.mGlobalDuration = (long)var1;
      this.mOverlapingFactor = 1.0F;
      this.mAlphaSpeed = -1;
      this.mEasing = new QuintEase();
      this.mStartXFactor = -1.0F;
      this.mStartYFactor = -1.0F;
      this.mPlaying = false;
      this.mCurrentGlobalDuration = 0L;
      this.mGlobalInitTime = 0L;
   }

   private float normalizeTime(int var1) {
      return (float)this.mCurrentDuration[var1] / (float)this.mDuration;
   }

   private ArrayList<ChartSet> prepareAnimation(ChartView var1) {
      Class var8 = float.class;
      ArrayList var12 = var1.getData();
      float var2;
      if (this.mStartXFactor != -1.0F) {
         var2 = var1.getInnerChartLeft() + (var1.getInnerChartRight() - var1.getInnerChartLeft()) * this.mStartXFactor;
      } else {
         var2 = var1.getZeroPosition();
      }

      float var3;
      if (this.mStartYFactor != -1.0F) {
         var3 = var1.getInnerChartBottom() - (var1.getInnerChartBottom() - var1.getInnerChartTop()) * this.mStartYFactor;
      } else {
         var3 = var1.getZeroPosition();
      }

      int var6 = var12.size();
      int var7 = ((ChartSet)var12.get(0)).size();
      this.mSetsAlpha = new float[var6];
      ArrayList var9 = new ArrayList(var6);
      ArrayList var10 = new ArrayList(var6);

      for (int var4 = 0; var4 < var6; var4++) {
         this.mSetsAlpha[var4] = ((ChartSet)var12.get(var4)).getAlpha();
         float[][] var13 = (float[][])Array.newInstance(var8, var7, 2);
         float[][] var11 = (float[][])Array.newInstance(var8, var7, 2);

         for (int var5 = 0; var5 < var7; var5++) {
            if (this.mStartXFactor == -1.0F && var1.getOrientation() == ChartView.Orientation.VERTICAL) {
               var13[var5][0] = ((ChartSet)var12.get(var4)).getEntry(var5).getX();
            } else {
               var13[var5][0] = var2;
            }

            if (this.mStartYFactor == -1.0F && var1.getOrientation() == ChartView.Orientation.HORIZONTAL) {
               var13[var5][1] = ((ChartSet)var12.get(var4)).getEntry(var5).getY();
            } else {
               var13[var5][1] = var3;
            }

            var11[var5][0] = ((ChartSet)var12.get(var4)).getEntry(var5).getX();
            var11[var5][1] = ((ChartSet)var12.get(var4)).getEntry(var5).getY();
         }

         var9.add(var13);
         var10.add(var11);
      }

      return this.mEasing.getState() == 0 ? this.prepareAnimation(var1, var9, var10) : this.prepareAnimation(var1, var10, var9);
   }

   private ArrayList<ChartSet> prepareAnimation(ChartView var1, ArrayList<float[][]> var2, ArrayList<float[][]> var3) {
      int var9 = var2.size();
      byte var7 = 0;
      int var8 = ((float[][])var2.get(0)).length;
      this.mChartView = var1;
      this.mCurrentDuration = new long[var8];
      int[] var16 = this.mOrder;
      if (var16 == null) {
         this.mOrder = new int[var8];
         int var5 = 0;

         while (true) {
            int[] var17 = this.mOrder;
            if (var5 >= var17.length) {
               break;
            }

            var17[var5] = var5++;
         }
      } else if (var16.length != var8) {
         throw new IllegalArgumentException("Size of overlap order different than set's entries size.");
      }

      long var12 = this.mGlobalDuration;
      long var10 = (long)var8;
      float var4 = (float)(var12 / var10);
      this.mDuration = (int)(var4 + ((float)var12 - var4) * this.mOverlapingFactor);
      this.mPathMeasures = new PathMeasure[var9][var8];

      for (int var19 = 0; var19 < var9; var19++) {
         for (int var6 = 0; var6 < var8; var6++) {
            Path var18 = new Path();
            var18.moveTo(((float[][])var2.get(var19))[var6][0], ((float[][])var2.get(var19))[var6][1]);
            var18.lineTo(((float[][])var3.get(var19))[var6][0], ((float[][])var3.get(var19))[var6][1]);
            this.mPathMeasures[var19][var6] = new PathMeasure(var18, false);
         }
      }

      this.mInitTime = new long[var8];
      this.mGlobalInitTime = System.currentTimeMillis();

      for (int var20 = var7; var20 < var8; var20++) {
         long var14 = this.mGlobalInitTime;
         var12 = (long)var20 * (this.mGlobalDuration / var10) + var14;
         this.mInitTime[this.mOrder[var20]] = var12 - (long)(this.mOverlapingFactor * (float)(var12 - var14));
      }

      this.mPlaying = true;
      return this.getUpdate(this.mChartView.getData());
   }

   private Animation setOverlap(float var1) {
      if (!(var1 > 1.0F) && !(var1 < 0.0F)) {
         this.mOverlapingFactor = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Overlap factor must be between 0 and 1, the current defined is ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void cancel() {
      this.mCancelled = true;
   }

   public Runnable getEndAction() {
      return this.mRunnable;
   }

   public boolean isPlaying() {
      return this.mPlaying;
   }

   public ArrayList<ChartSet> prepareEnterAnimation(ChartView var1) {
      this.mEasing.setState(0);
      return this.prepareAnimation(var1);
   }

   public ArrayList<ChartSet> prepareExitAnimation(ChartView var1) {
      this.mEasing.setState(2);
      return this.prepareAnimation(var1);
   }

   public ArrayList<ChartSet> prepareUpdateAnimation(ChartView var1, ArrayList<float[][]> var2, ArrayList<float[][]> var3) {
      this.mEasing.setState(1);
      return this.prepareAnimation(var1, var2, var3);
   }

   public Animation setAlpha(int var1) {
      this.mAlphaSpeed = var1;
      return this;
   }

   public Animation setDuration(int var1) {
      this.mGlobalDuration = (long)var1;
      return this;
   }

   public Animation setEasing(BaseEasingMethod var1) {
      this.mEasing = var1;
      return this;
   }

   public Animation setEndAction(Runnable var1) {
      this.mRunnable = var1;
      return this;
   }

   public Animation setOverlap(float var1, int[] var2) {
      this.setOverlap(var1);
      this.mOrder = var2;
      return this;
   }

   public Animation setStartPoint(float var1, float var2) {
      this.mStartXFactor = var1;
      this.mStartYFactor = var2;
      return this;
   }
}
