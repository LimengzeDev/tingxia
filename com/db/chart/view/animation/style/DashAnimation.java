package com.db.chart.view.animation.style;

import com.db.chart.model.ChartSet;
import com.db.chart.model.LineSet;

public class DashAnimation extends BaseStyleAnimation {
   @Override
   public void nextUpdate(ChartSet var1) {
      LineSet var2 = (LineSet)var1;
      var2.setDashedPhase(var2.getDashedPhase() - 4);
   }
}
