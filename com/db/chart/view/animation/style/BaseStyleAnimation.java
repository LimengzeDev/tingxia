package com.db.chart.view.animation.style;

import com.db.chart.model.ChartSet;
import com.db.chart.view.ChartView;

public abstract class BaseStyleAnimation {
   private static final long DELAY_BETWEEN_UPDATES = 100L;
   private final Runnable mAnimator = new Runnable(this) {
      final BaseStyleAnimation this$0;

      {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         if (this.this$0.mChartView.canIPleaseAskYouToDraw()) {
            this.this$0.mChartView.postInvalidate();
            BaseStyleAnimation var1 = this.this$0;
            var1.getUpdate(var1.mSet);
         }
      }
   };
   private ChartView mChartView;
   private ChartSet mSet;

   private void getUpdate(ChartSet var1) {
      this.nextUpdate(var1);
      this.mChartView.postDelayed(this.mAnimator, 100L);
   }

   protected abstract void nextUpdate(ChartSet var1);

   public void play(ChartView var1, ChartSet var2) {
      this.mChartView = var1;
      this.mSet = var2;
      this.getUpdate(var2);
   }
}
