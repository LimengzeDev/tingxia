package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

class RunGroup {
   public static final int BASELINE = 2;
   public static final int END = 1;
   public static final int START = 0;
   public static int index;
   int direction;
   public boolean dual;
   WidgetRun firstRun;
   int groupIndex;
   WidgetRun lastRun;
   public int position = 0;
   ArrayList<WidgetRun> runs;

   public RunGroup(WidgetRun var1, int var2) {
      this.dual = false;
      this.firstRun = null;
      this.lastRun = null;
      this.runs = new ArrayList<>();
      this.groupIndex = 0;
      int var3 = index;
      this.groupIndex = var3;
      index = var3 + 1;
      this.firstRun = var1;
      this.lastRun = var1;
      this.direction = var2;
   }

   private boolean defineTerminalWidget(WidgetRun var1, int var2) {
      if (!var1.widget.isTerminalWidget[var2]) {
         return false;
      } else {
         for (Dependency var4 : var1.start.dependencies) {
            if (var4 instanceof DependencyNode) {
               DependencyNode var7 = (DependencyNode)var4;
               if (var7.run != var1 && var7 == var7.run.start) {
                  if (var1 instanceof ChainRun) {
                     Iterator var5 = ((ChainRun)var1).widgets.iterator();

                     while (var5.hasNext()) {
                        this.defineTerminalWidget((WidgetRun)var5.next(), var2);
                     }
                  } else if (!(var1 instanceof HelperReferences)) {
                     var1.widget.isTerminalWidget[var2] = false;
                  }

                  this.defineTerminalWidget(var7.run, var2);
               }
            }
         }

         for (Dependency var8 : var1.end.dependencies) {
            if (var8 instanceof DependencyNode) {
               DependencyNode var10 = (DependencyNode)var8;
               if (var10.run != var1 && var10 == var10.run.start) {
                  if (var1 instanceof ChainRun) {
                     Iterator var9 = ((ChainRun)var1).widgets.iterator();

                     while (var9.hasNext()) {
                        this.defineTerminalWidget((WidgetRun)var9.next(), var2);
                     }
                  } else if (!(var1 instanceof HelperReferences)) {
                     var1.widget.isTerminalWidget[var2] = false;
                  }

                  this.defineTerminalWidget(var10.run, var2);
               }
            }
         }

         return false;
      }
   }

   private long traverseEnd(DependencyNode var1, long var2) {
      WidgetRun var10 = var1.run;
      if (var10 instanceof HelperReferences) {
         return var2;
      } else {
         int var5 = var1.dependencies.size();
         int var4 = 0;
         long var6 = var2;

         while (var4 < var5) {
            Dependency var11 = var1.dependencies.get(var4);
            long var8 = var6;
            if (var11 instanceof DependencyNode) {
               DependencyNode var16 = (DependencyNode)var11;
               if (var16.run == var10) {
                  var8 = var6;
               } else {
                  var8 = Math.min(var6, this.traverseEnd(var16, (long)var16.margin + var2));
               }
            }

            var4++;
            var6 = var8;
         }

         long var14 = var6;
         if (var1 == var10.end) {
            var14 = var10.getWrapDimension();
            var1 = var10.start;
            var2 -= var14;
            var14 = Math.min(Math.min(var6, this.traverseEnd(var1, var2)), var2 - (long)var10.start.margin);
         }

         return var14;
      }
   }

   private long traverseStart(DependencyNode var1, long var2) {
      WidgetRun var10 = var1.run;
      if (var10 instanceof HelperReferences) {
         return var2;
      } else {
         int var5 = var1.dependencies.size();
         int var4 = 0;
         long var6 = var2;

         while (var4 < var5) {
            Dependency var11 = var1.dependencies.get(var4);
            long var8 = var6;
            if (var11 instanceof DependencyNode) {
               DependencyNode var16 = (DependencyNode)var11;
               if (var16.run == var10) {
                  var8 = var6;
               } else {
                  var8 = Math.max(var6, this.traverseStart(var16, (long)var16.margin + var2));
               }
            }

            var4++;
            var6 = var8;
         }

         long var14 = var6;
         if (var1 == var10.start) {
            var14 = var10.getWrapDimension();
            var1 = var10.end;
            var2 += var14;
            var14 = Math.max(Math.max(var6, this.traverseStart(var1, var2)), var2 - (long)var10.end.margin);
         }

         return var14;
      }
   }

   public void add(WidgetRun var1) {
      this.runs.add(var1);
      this.lastRun = var1;
   }

   public long computeWrapSize(ConstraintWidgetContainer var1, int var2) {
      WidgetRun var17 = this.firstRun;
      boolean var15 = var17 instanceof ChainRun;
      long var9 = 0L;
      if (var15) {
         if (((ChainRun)var17).orientation != var2) {
            return 0L;
         }
      } else if (var2 == 0) {
         if (!(var17 instanceof HorizontalWidgetRun)) {
            return 0L;
         }
      } else if (!(var17 instanceof VerticalWidgetRun)) {
         return 0L;
      }

      DependencyNode var30;
      if (var2 == 0) {
         var30 = var1.horizontalRun.start;
      } else {
         var30 = var1.verticalRun.start;
      }

      DependencyNode var18;
      if (var2 == 0) {
         var18 = var1.horizontalRun.end;
      } else {
         var18 = var1.verticalRun.end;
      }

      boolean var16 = this.firstRun.start.targets.contains(var30);
      var15 = this.firstRun.end.targets.contains(var18);
      long var13 = this.firstRun.getWrapDimension();
      long var5;
      if (var16 && var15) {
         var5 = this.traverseStart(this.firstRun.start, 0L);
         long var11 = this.traverseEnd(this.firstRun.end, 0L);
         long var25 = var5 - var13;
         var5 = var25;
         if (var25 >= (long)(-this.firstRun.end.margin)) {
            var5 = var25 + (long)this.firstRun.end.margin;
         }

         var11 = -var11 - var13 - (long)this.firstRun.start.margin;
         var25 = var11;
         if (var11 >= (long)this.firstRun.start.margin) {
            var25 = var11 - (long)this.firstRun.start.margin;
         }

         float var3 = this.firstRun.widget.getBiasPercent(var2);
         if (var3 > 0.0F) {
            var9 = (long)((float)var25 / var3 + (float)var5 / (1.0F - var3));
         }

         float var4 = (float)var9;
         var25 = (long)(var4 * var3 + 0.5F);
         var5 = (long)(var4 * (1.0F - var3) + 0.5F);
         var5 = (long)this.firstRun.start.margin + var25 + var13 + var5;
         var2 = this.firstRun.end.margin;
      } else {
         if (var16) {
            return Math.max(this.traverseStart(this.firstRun.start, (long)this.firstRun.start.margin), (long)this.firstRun.start.margin + var13);
         }

         if (var15) {
            long var7 = this.traverseEnd(this.firstRun.end, (long)this.firstRun.end.margin);
            var5 = (long)(-this.firstRun.end.margin);
            return Math.max(-var7, var5 + var13);
         }

         var5 = (long)this.firstRun.start.margin + this.firstRun.getWrapDimension();
         var2 = this.firstRun.end.margin;
      }

      return var5 - (long)var2;
   }

   public void defineTerminalWidgets(boolean var1, boolean var2) {
      if (var1) {
         WidgetRun var3 = this.firstRun;
         if (var3 instanceof HorizontalWidgetRun) {
            this.defineTerminalWidget(var3, 0);
         }
      }

      if (var2) {
         WidgetRun var4 = this.firstRun;
         if (var4 instanceof VerticalWidgetRun) {
            this.defineTerminalWidget(var4, 1);
         }
      }
   }
}
