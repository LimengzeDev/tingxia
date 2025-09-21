package com.airbnb.lottie;

import android.util.Log;
import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import com.airbnb.lottie.utils.MeanCalculator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class PerformanceTracker {
   private boolean enabled = false;
   private final Comparator<Pair<String, Float>> floatComparator;
   private final Set<PerformanceTracker.FrameListener> frameListeners = new ArraySet<>();
   private final Map<String, MeanCalculator> layerRenderTimes = new HashMap<>();

   public PerformanceTracker() {
      this.floatComparator = new Comparator<Pair<String, Float>>(this) {
         final PerformanceTracker this$0;

         {
            this.this$0 = var1;
         }

         public int compare(Pair<String, Float> var1, Pair<String, Float> var2) {
            float var3 = (Float)var1.second;
            float var4 = (Float)var2.second;
            if (var4 > var3) {
               return 1;
            } else {
               return var3 > var4 ? -1 : 0;
            }
         }
      };
   }

   public void addFrameListener(PerformanceTracker.FrameListener var1) {
      this.frameListeners.add(var1);
   }

   public void clearRenderTimes() {
      this.layerRenderTimes.clear();
   }

   public List<Pair<String, Float>> getSortedRenderTimes() {
      if (!this.enabled) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList(this.layerRenderTimes.size());

         for (Entry var2 : this.layerRenderTimes.entrySet()) {
            var1.add(new Pair<>((String)var2.getKey(), ((MeanCalculator)var2.getValue()).getMean()));
         }

         Collections.sort(var1, this.floatComparator);
         return var1;
      }
   }

   public void logRenderTimes() {
      if (this.enabled) {
         List var2 = this.getSortedRenderTimes();
         Log.d("LOTTIE", "Render times:");

         for (int var1 = 0; var1 < var2.size(); var1++) {
            Pair var3 = (Pair)var2.get(var1);
            Log.d("LOTTIE", String.format("\t\t%30s:%.2f", var3.first, var3.second));
         }
      }
   }

   public void recordRenderTime(String var1, float var2) {
      if (this.enabled) {
         MeanCalculator var4 = this.layerRenderTimes.get(var1);
         MeanCalculator var3 = var4;
         if (var4 == null) {
            var3 = new MeanCalculator();
            this.layerRenderTimes.put(var1, var3);
         }

         var3.add(var2);
         if (var1.equals("__container")) {
            Iterator var5 = this.frameListeners.iterator();

            while (var5.hasNext()) {
               ((PerformanceTracker.FrameListener)var5.next()).onFrameRendered(var2);
            }
         }
      }
   }

   public void removeFrameListener(PerformanceTracker.FrameListener var1) {
      this.frameListeners.remove(var1);
   }

   void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public interface FrameListener {
      void onFrameRendered(float var1);
   }
}
