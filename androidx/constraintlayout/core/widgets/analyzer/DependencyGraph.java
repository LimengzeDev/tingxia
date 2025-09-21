package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class DependencyGraph {
   private static final boolean USE_GROUPS = true;
   private ConstraintWidgetContainer container;
   private ConstraintWidgetContainer mContainer;
   ArrayList<RunGroup> mGroups;
   private BasicMeasure.Measure mMeasure;
   private BasicMeasure.Measurer mMeasurer;
   private boolean mNeedBuildGraph = true;
   private boolean mNeedRedoMeasures = true;
   private ArrayList<WidgetRun> mRuns = new ArrayList<>();
   private ArrayList<RunGroup> runGroups = new ArrayList<>();

   public DependencyGraph(ConstraintWidgetContainer var1) {
      this.mMeasurer = null;
      this.mMeasure = new BasicMeasure.Measure();
      this.mGroups = new ArrayList<>();
      this.container = var1;
      this.mContainer = var1;
   }

   private void applyGroup(DependencyNode var1, int var2, int var3, DependencyNode var4, ArrayList<RunGroup> var5, RunGroup var6) {
      WidgetRun var7 = var1.run;
      if (var7.runGroup == null && var7 != this.container.horizontalRun && var7 != this.container.verticalRun) {
         RunGroup var11 = var6;
         if (var6 == null) {
            var11 = new RunGroup(var7, var3);
            var5.add(var11);
         }

         var7.runGroup = var11;
         var11.add(var7);

         for (Dependency var8 : var7.start.dependencies) {
            if (var8 instanceof DependencyNode) {
               this.applyGroup((DependencyNode)var8, var2, 0, var4, var5, var11);
            }
         }

         for (Dependency var13 : var7.end.dependencies) {
            if (var13 instanceof DependencyNode) {
               this.applyGroup((DependencyNode)var13, var2, 1, var4, var5, var11);
            }
         }

         if (var2 == 1 && var7 instanceof VerticalWidgetRun) {
            for (Dependency var14 : ((VerticalWidgetRun)var7).baseline.dependencies) {
               if (var14 instanceof DependencyNode) {
                  this.applyGroup((DependencyNode)var14, var2, 2, var4, var5, var11);
               }
            }
         }

         for (DependencyNode var21 : var7.start.targets) {
            if (var21 == var4) {
               var11.dual = true;
            }

            this.applyGroup(var21, var2, 0, var4, var5, var11);
         }

         for (DependencyNode var16 : var7.end.targets) {
            if (var16 == var4) {
               var11.dual = true;
            }

            this.applyGroup(var16, var2, 1, var4, var5, var11);
         }

         if (var2 == 1 && var7 instanceof VerticalWidgetRun) {
            for (DependencyNode var18 : ((VerticalWidgetRun)var7).baseline.targets) {
               try {
                  this.applyGroup(var18, var2, 2, var4, var5, var11);
               } finally {
                  ;
               }
            }
         }
      }
   }

   private boolean basicMeasureWidgets(ConstraintWidgetContainer var1) {
      for (ConstraintWidget var11 : var1.mChildren) {
         ConstraintWidget.DimensionBehaviour var9 = var11.mListDimensionBehaviors[0];
         ConstraintWidget.DimensionBehaviour var10 = var11.mListDimensionBehaviors[1];
         if (var11.getVisibility() == 8) {
            var11.measured = true;
         } else {
            if (var11.mMatchConstraintPercentWidth < 1.0F && var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var11.mMatchConstraintDefaultWidth = 2;
            }

            if (var11.mMatchConstraintPercentHeight < 1.0F && var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var11.mMatchConstraintDefaultHeight = 2;
            }

            if (var11.getDimensionRatio() > 0.0F) {
               if (var9 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  || var10 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && var10 != ConstraintWidget.DimensionBehaviour.FIXED) {
                  if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     || var9 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && var9 != ConstraintWidget.DimensionBehaviour.FIXED) {
                     if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        if (var11.mMatchConstraintDefaultWidth == 0) {
                           var11.mMatchConstraintDefaultWidth = 3;
                        }

                        if (var11.mMatchConstraintDefaultHeight == 0) {
                           var11.mMatchConstraintDefaultHeight = 3;
                        }
                     }
                  } else {
                     var11.mMatchConstraintDefaultHeight = 3;
                  }
               } else {
                  var11.mMatchConstraintDefaultWidth = 3;
               }
            }

            ConstraintWidget.DimensionBehaviour var8 = var9;
            if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var8 = var9;
               label204:
               if (var11.mMatchConstraintDefaultWidth == 1) {
                  if (var11.mLeft.mTarget != null) {
                     var8 = var9;
                     if (var11.mRight.mTarget != null) {
                        break label204;
                     }
                  }

                  var8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
               }
            }

            var9 = var8;
            if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
               || var11.mMatchConstraintDefaultHeight != 1
               || var11.mTop.mTarget != null && var11.mBottom.mTarget != null) {
               var8 = var10;
            } else {
               var8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            }

            var11.horizontalRun.dimensionBehavior = var8;
            var11.horizontalRun.matchConstraintsType = var11.mMatchConstraintDefaultWidth;
            var11.verticalRun.dimensionBehavior = var8;
            var11.verticalRun.matchConstraintsType = var11.mMatchConstraintDefaultHeight;
            if (var8 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT
                  && var8 != ConstraintWidget.DimensionBehaviour.FIXED
                  && var8 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
               || var8 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT
                  && var8 != ConstraintWidget.DimensionBehaviour.FIXED
                  && var8 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var8 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                  if (var11.mMatchConstraintDefaultWidth == 3) {
                     if (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        this.measure(var11, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                     }

                     int var28 = var11.getHeight();
                     int var21 = (int)((float)var28 * var11.mDimensionRatio + 0.5F);
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.FIXED, var21, ConstraintWidget.DimensionBehaviour.FIXED, var28);
                     var11.horizontalRun.dimension.resolve(var11.getWidth());
                     var11.verticalRun.dimension.resolve(var11.getHeight());
                     var11.measured = true;
                     continue;
                  }

                  if (var11.mMatchConstraintDefaultWidth == 1) {
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, var8, 0);
                     var11.horizontalRun.dimension.wrapValue = var11.getWidth();
                     continue;
                  }

                  if (var11.mMatchConstraintDefaultWidth == 2) {
                     if (var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED
                        || var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        int var24 = (int)(var11.mMatchConstraintPercentWidth * (float)var1.getWidth() + 0.5F);
                        int var17 = var11.getHeight();
                        this.measure(var11, ConstraintWidget.DimensionBehaviour.FIXED, var24, var8, var17);
                        var11.horizontalRun.dimension.resolve(var11.getWidth());
                        var11.verticalRun.dimension.resolve(var11.getHeight());
                        var11.measured = true;
                        continue;
                     }
                  } else if (var11.mListAnchors[0].mTarget == null || var11.mListAnchors[1].mTarget == null) {
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, var8, 0);
                     var11.horizontalRun.dimension.resolve(var11.getWidth());
                     var11.verticalRun.dimension.resolve(var11.getHeight());
                     var11.measured = true;
                     continue;
                  }
               }

               if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var8 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                  if (var11.mMatchConstraintDefaultHeight == 3) {
                     if (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                        this.measure(var11, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                     }

                     int var20 = var11.getWidth();
                     float var15 = var11.mDimensionRatio;
                     float var14 = var15;
                     if (var11.getDimensionRatioSide() == -1) {
                        var14 = 1.0F / var15;
                     }

                     int var27 = (int)((float)var20 * var14 + 0.5F);
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.FIXED, var20, ConstraintWidget.DimensionBehaviour.FIXED, var27);
                     var11.horizontalRun.dimension.resolve(var11.getWidth());
                     var11.verticalRun.dimension.resolve(var11.getHeight());
                     var11.measured = true;
                     continue;
                  }

                  if (var11.mMatchConstraintDefaultHeight == 1) {
                     this.measure(var11, var8, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                     var11.verticalRun.dimension.wrapValue = var11.getHeight();
                     continue;
                  }

                  if (var11.mMatchConstraintDefaultHeight == 2) {
                     if (var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED
                        || var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        float var2 = var11.mMatchConstraintPercentHeight;
                        int var18 = var11.getWidth();
                        int var25 = (int)(var2 * (float)var1.getHeight() + 0.5F);
                        this.measure(var11, var8, var18, ConstraintWidget.DimensionBehaviour.FIXED, var25);
                        var11.horizontalRun.dimension.resolve(var11.getWidth());
                        var11.verticalRun.dimension.resolve(var11.getHeight());
                        var11.measured = true;
                        continue;
                     }
                  } else if (var11.mListAnchors[2].mTarget == null || var11.mListAnchors[3].mTarget == null) {
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, var8, 0);
                     var11.horizontalRun.dimension.resolve(var11.getWidth());
                     var11.verticalRun.dimension.resolve(var11.getHeight());
                     var11.measured = true;
                     continue;
                  }
               }

               if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  if (var11.mMatchConstraintDefaultWidth == 1 || var11.mMatchConstraintDefaultHeight == 1) {
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                     var11.horizontalRun.dimension.wrapValue = var11.getWidth();
                     var11.verticalRun.dimension.wrapValue = var11.getHeight();
                  } else if (var11.mMatchConstraintDefaultHeight == 2
                     && var11.mMatchConstraintDefaultWidth == 2
                     && var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED
                     && var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                     float var3 = var11.mMatchConstraintPercentWidth;
                     float var13 = var11.mMatchConstraintPercentHeight;
                     int var19 = (int)(var3 * (float)var1.getWidth() + 0.5F);
                     int var26 = (int)(var13 * (float)var1.getHeight() + 0.5F);
                     this.measure(var11, ConstraintWidget.DimensionBehaviour.FIXED, var19, ConstraintWidget.DimensionBehaviour.FIXED, var26);
                     var11.horizontalRun.dimension.resolve(var11.getWidth());
                     var11.verticalRun.dimension.resolve(var11.getHeight());
                     var11.measured = true;
                  }
               }
            } else {
               int var4 = var11.getWidth();
               if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  int var5 = var1.getWidth();
                  int var6 = var11.mLeft.mMargin;
                  var4 = var11.mRight.mMargin;
                  var9 = ConstraintWidget.DimensionBehaviour.FIXED;
                  var4 = var5 - var6 - var4;
               }

               int var22 = var11.getHeight();
               if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  var22 = var1.getHeight();
                  int var29 = var11.mTop.mMargin;
                  int var7 = var11.mBottom.mMargin;
                  var8 = ConstraintWidget.DimensionBehaviour.FIXED;
                  var22 = var22 - var29 - var7;
               }

               this.measure(var11, var9, var4, var8, var22);
               var11.horizontalRun.dimension.resolve(var11.getWidth());
               var11.verticalRun.dimension.resolve(var11.getHeight());
               var11.measured = true;
            }
         }
      }

      return false;
   }

   private int computeWrap(ConstraintWidgetContainer var1, int var2) {
      int var4 = this.mGroups.size();
      long var5 = 0L;

      for (int var3 = 0; var3 < var4; var3++) {
         var5 = Math.max(var5, this.mGroups.get(var3).computeWrapSize(var1, var2));
      }

      return (int)var5;
   }

   private void displayGraph() {
      Iterator var2 = this.mRuns.iterator();
      String var1 = "digraph {\n";

      while (var2.hasNext()) {
         var1 = this.generateDisplayGraph((WidgetRun)var2.next(), var1);
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append("\n}\n");
      var1 = var5.toString();
      PrintStream var6 = System.out;
      StringBuilder var3 = new StringBuilder();
      var3.append("content:<<\n");
      var3.append(var1);
      var3.append("\n>>");
      var6.println(var3.toString());
   }

   private void findGroup(WidgetRun var1, int var2, ArrayList<RunGroup> var3) {
      for (Dependency var5 : var1.start.dependencies) {
         if (var5 instanceof DependencyNode) {
            this.applyGroup((DependencyNode)var5, var2, 0, var1.end, var3, null);
         } else if (var5 instanceof WidgetRun) {
            this.applyGroup(((WidgetRun)var5).start, var2, 0, var1.end, var3, null);
         }
      }

      for (Dependency var7 : var1.end.dependencies) {
         if (var7 instanceof DependencyNode) {
            this.applyGroup((DependencyNode)var7, var2, 1, var1.start, var3, null);
         } else if (var7 instanceof WidgetRun) {
            this.applyGroup(((WidgetRun)var7).end, var2, 1, var1.start, var3, null);
         }
      }

      if (var2 == 1) {
         for (Dependency var8 : ((VerticalWidgetRun)var1).baseline.dependencies) {
            if (var8 instanceof DependencyNode) {
               this.applyGroup((DependencyNode)var8, var2, 2, null, var3, null);
            }
         }
      }
   }

   private String generateChainDisplayGraph(ChainRun var1, String var2) {
      int var3 = var1.orientation;
      StringBuilder var4 = new StringBuilder("subgraph ");
      var4.append("cluster_");
      var4.append(var1.widget.getDebugName());
      if (var3 == 0) {
         var4.append("_h");
      } else {
         var4.append("_v");
      }

      var4.append(" {\n");
      Iterator var5 = var1.widgets.iterator();
      String var7 = "";

      while (var5.hasNext()) {
         WidgetRun var6 = (WidgetRun)var5.next();
         var4.append(var6.widget.getDebugName());
         if (var3 == 0) {
            var4.append("_HORIZONTAL");
         } else {
            var4.append("_VERTICAL");
         }

         var4.append(";\n");
         var7 = this.generateDisplayGraph(var6, var7);
      }

      var4.append("}\n");
      StringBuilder var8 = new StringBuilder();
      var8.append(var2);
      var8.append(var7);
      var8.append((Object)var4);
      return var8.toString();
   }

   private String generateDisplayGraph(WidgetRun var1, String var2) {
      DependencyNode var6 = var1.start;
      DependencyNode var7 = var1.end;
      StringBuilder var8 = new StringBuilder(var2);
      if (!(var1 instanceof HelperReferences) && var6.dependencies.isEmpty() && var7.dependencies.isEmpty() & var6.targets.isEmpty() && var7.targets.isEmpty()) {
         return var2;
      } else {
         var8.append(this.nodeDefinition(var1));
         boolean var4 = this.isCenteredConnection(var6, var7);
         String var5 = this.generateDisplayNode(var7, var4, this.generateDisplayNode(var6, var4, var2));
         boolean var3 = var1 instanceof VerticalWidgetRun;
         var2 = var5;
         if (var3) {
            var2 = this.generateDisplayNode(((VerticalWidgetRun)var1).baseline, var4, var5);
         }

         if (!(var1 instanceof HorizontalWidgetRun)) {
            var4 = var1 instanceof ChainRun;
            if (!var4 || ((ChainRun)var1).orientation != 0) {
               if (!var3 && (!var4 || ((ChainRun)var1).orientation != 1)) {
                  return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var8.toString();
               }

               ConstraintWidget.DimensionBehaviour var12 = var1.widget.getVerticalDimensionBehaviour();
               if (var12 != ConstraintWidget.DimensionBehaviour.FIXED && var12 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  if (var12 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var1.widget.getDimensionRatio() > 0.0F) {
                     var8.append("\n");
                     var8.append(var1.widget.getDebugName());
                     var8.append("_VERTICAL -> ");
                     var8.append(var1.widget.getDebugName());
                     var8.append("_HORIZONTAL;\n");
                  }

                  return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var8.toString();
               }

               if (!var6.targets.isEmpty() && var7.targets.isEmpty()) {
                  var8.append("\n");
                  var8.append(var7.name());
                  var8.append(" -> ");
                  var8.append(var6.name());
                  var8.append("\n");
                  return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var8.toString();
               }

               if (var6.targets.isEmpty() && !var7.targets.isEmpty()) {
                  var8.append("\n");
                  var8.append(var6.name());
                  var8.append(" -> ");
                  var8.append(var7.name());
                  var8.append("\n");
               }

               return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var8.toString();
            }
         }

         ConstraintWidget.DimensionBehaviour var11 = var1.widget.getHorizontalDimensionBehaviour();
         if (var11 != ConstraintWidget.DimensionBehaviour.FIXED && var11 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if (var11 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var1.widget.getDimensionRatio() > 0.0F) {
               var8.append("\n");
               var8.append(var1.widget.getDebugName());
               var8.append("_HORIZONTAL -> ");
               var8.append(var1.widget.getDebugName());
               var8.append("_VERTICAL;\n");
            }
         } else if (!var6.targets.isEmpty() && var7.targets.isEmpty()) {
            var8.append("\n");
            var8.append(var7.name());
            var8.append(" -> ");
            var8.append(var6.name());
            var8.append("\n");
         } else if (var6.targets.isEmpty() && !var7.targets.isEmpty()) {
            var8.append("\n");
            var8.append(var6.name());
            var8.append(" -> ");
            var8.append(var7.name());
            var8.append("\n");
         }

         return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var8.toString();
      }
   }

   private String generateDisplayNode(DependencyNode var1, boolean var2, String var3) {
      StringBuilder var6 = new StringBuilder(var3);

      for (DependencyNode var8 : var1.targets) {
         label38: {
            StringBuilder var4 = new StringBuilder();
            var4.append("\n");
            var4.append(var1.name());
            String var7 = var4.toString();
            var4 = new StringBuilder();
            var4.append(var7);
            var4.append(" -> ");
            var4.append(var8.name());
            String var17 = var4.toString();
            if (var1.margin <= 0 && !var2) {
               var3 = var17;
               if (!(var1.run instanceof HelperReferences)) {
                  break label38;
               }
            }

            StringBuilder var10 = new StringBuilder();
            var10.append(var17);
            var10.append("[");
            String var18 = var10.toString();
            var3 = var18;
            if (var1.margin > 0) {
               StringBuilder var12 = new StringBuilder();
               var12.append(var18);
               var12.append("label=\"");
               var12.append(var1.margin);
               var12.append("\"");
               String var19 = var12.toString();
               var3 = var19;
               if (var2) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append(var19);
                  var13.append(",");
                  var3 = var13.toString();
               }
            }

            String var20 = var3;
            if (var2) {
               var4 = new StringBuilder();
               var4.append(var3);
               var4.append(" style=dashed ");
               var20 = var4.toString();
            }

            var3 = var20;
            if (var1.run instanceof HelperReferences) {
               StringBuilder var15 = new StringBuilder();
               var15.append(var20);
               var15.append(" style=bold,color=gray ");
               var3 = var15.toString();
            }

            var4 = new StringBuilder();
            var4.append(var3);
            var4.append("]");
            var3 = var4.toString();
         }

         StringBuilder var23 = new StringBuilder();
         var23.append(var3);
         var23.append("\n");
         var6.append(var23.toString());
      }

      return var6.toString();
   }

   private boolean isCenteredConnection(DependencyNode var1, DependencyNode var2) {
      Iterator var7 = var1.targets.iterator();
      boolean var6 = false;
      int var3 = 0;

      while (var7.hasNext()) {
         if ((DependencyNode)var7.next() != var2) {
            var3++;
         }
      }

      Iterator var8 = var2.targets.iterator();
      int var4 = 0;

      while (var8.hasNext()) {
         if ((DependencyNode)var8.next() != var1) {
            var4++;
         }
      }

      boolean var5 = var6;
      if (var3 > 0) {
         var5 = var6;
         if (var4 > 0) {
            var5 = true;
         }
      }

      return var5;
   }

   private void measure(ConstraintWidget var1, ConstraintWidget.DimensionBehaviour var2, int var3, ConstraintWidget.DimensionBehaviour var4, int var5) {
      this.mMeasure.horizontalBehavior = var2;
      this.mMeasure.verticalBehavior = var4;
      this.mMeasure.horizontalDimension = var3;
      this.mMeasure.verticalDimension = var5;
      this.mMeasurer.measure(var1, this.mMeasure);
      var1.setWidth(this.mMeasure.measuredWidth);
      var1.setHeight(this.mMeasure.measuredHeight);
      var1.setHasBaseline(this.mMeasure.measuredHasBaseline);
      var1.setBaselineDistance(this.mMeasure.measuredBaseline);
   }

   private String nodeDefinition(WidgetRun var1) {
      boolean var2 = var1 instanceof VerticalWidgetRun;
      String var4 = var1.widget.getDebugName();
      StringBuilder var5 = new StringBuilder(var4);
      ConstraintWidget var3 = var1.widget;
      ConstraintWidget.DimensionBehaviour var7;
      if (!var2) {
         var7 = var3.getHorizontalDimensionBehaviour();
      } else {
         var7 = var3.getVerticalDimensionBehaviour();
      }

      RunGroup var6 = var1.runGroup;
      if (!var2) {
         var5.append("_HORIZONTAL");
      } else {
         var5.append("_VERTICAL");
      }

      var5.append(" [shape=none, label=<");
      var5.append("<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">");
      var5.append("  <TR>");
      if (!var2) {
         var5.append("    <TD ");
         if (var1.start.resolved) {
            var5.append(" BGCOLOR=\"green\"");
         }

         var5.append(" PORT=\"LEFT\" BORDER=\"1\">L</TD>");
      } else {
         var5.append("    <TD ");
         if (var1.start.resolved) {
            var5.append(" BGCOLOR=\"green\"");
         }

         var5.append(" PORT=\"TOP\" BORDER=\"1\">T</TD>");
      }

      var5.append("    <TD BORDER=\"1\" ");
      if (var1.dimension.resolved && !var1.widget.measured) {
         var5.append(" BGCOLOR=\"green\" ");
      } else if (var1.dimension.resolved) {
         var5.append(" BGCOLOR=\"lightgray\" ");
      } else if (var1.widget.measured) {
         var5.append(" BGCOLOR=\"yellow\" ");
      }

      if (var7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var5.append("style=\"dashed\"");
      }

      var5.append(">");
      var5.append(var4);
      if (var6 != null) {
         var5.append(" [");
         var5.append(var6.groupIndex + 1);
         var5.append("/");
         var5.append(RunGroup.index);
         var5.append("]");
      }

      var5.append(" </TD>");
      if (!var2) {
         var5.append("    <TD ");
         if (var1.end.resolved) {
            var5.append(" BGCOLOR=\"green\"");
         }

         var5.append(" PORT=\"RIGHT\" BORDER=\"1\">R</TD>");
      } else {
         var5.append("    <TD ");
         if (((VerticalWidgetRun)var1).baseline.resolved) {
            var5.append(" BGCOLOR=\"green\"");
         }

         var5.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>");
         var5.append("    <TD ");
         if (var1.end.resolved) {
            var5.append(" BGCOLOR=\"green\"");
         }

         var5.append(" PORT=\"BOTTOM\" BORDER=\"1\">B</TD>");
      }

      var5.append("  </TR></TABLE>");
      var5.append(">];\n");
      return var5.toString();
   }

   public void buildGraph() {
      this.buildGraph(this.mRuns);
      this.mGroups.clear();
      RunGroup.index = 0;
      this.findGroup(this.container.horizontalRun, 0, this.mGroups);
      this.findGroup(this.container.verticalRun, 1, this.mGroups);
      this.mNeedBuildGraph = false;
   }

   public void buildGraph(ArrayList<WidgetRun> var1) {
      var1.clear();
      this.mContainer.horizontalRun.clear();
      this.mContainer.verticalRun.clear();
      var1.add(this.mContainer.horizontalRun);
      var1.add(this.mContainer.verticalRun);
      Iterator var4 = this.mContainer.mChildren.iterator();
      HashSet var2 = null;

      while (var4.hasNext()) {
         ConstraintWidget var5 = (ConstraintWidget)var4.next();
         if (var5 instanceof Guideline) {
            var1.add(new GuidelineReference(var5));
         } else {
            if (var5.isInHorizontalChain()) {
               if (var5.horizontalChainRun == null) {
                  var5.horizontalChainRun = new ChainRun(var5, 0);
               }

               HashSet var3 = var2;
               if (var2 == null) {
                  var3 = new HashSet();
               }

               var3.add(var5.horizontalChainRun);
               var2 = var3;
            } else {
               var1.add(var5.horizontalRun);
            }

            HashSet var9;
            if (var5.isInVerticalChain()) {
               if (var5.verticalChainRun == null) {
                  var5.verticalChainRun = new ChainRun(var5, 1);
               }

               var9 = var2;
               if (var2 == null) {
                  var9 = new HashSet();
               }

               var9.add(var5.verticalChainRun);
            } else {
               var1.add(var5.verticalRun);
               var9 = var2;
            }

            var2 = var9;
            if (var5 instanceof HelperWidget) {
               var1.add(new HelperReferences(var5));
               var2 = var9;
            }
         }
      }

      if (var2 != null) {
         var1.addAll(var2);
      }

      Iterator var7 = var1.iterator();

      while (var7.hasNext()) {
         ((WidgetRun)var7.next()).clear();
      }

      for (WidgetRun var6 : var1) {
         if (var6.widget != this.mContainer) {
            var6.apply();
         }
      }
   }

   public void defineTerminalWidgets(ConstraintWidget.DimensionBehaviour var1, ConstraintWidget.DimensionBehaviour var2) {
      if (this.mNeedBuildGraph) {
         this.buildGraph();
         Iterator var6 = this.container.mChildren.iterator();
         boolean var3 = false;

         while (var6.hasNext()) {
            ConstraintWidget var7 = (ConstraintWidget)var6.next();
            var7.isTerminalWidget[0] = true;
            var7.isTerminalWidget[1] = true;
            if (var7 instanceof Barrier) {
               var3 = true;
            }
         }

         if (!var3) {
            for (RunGroup var9 : this.mGroups) {
               boolean var4;
               if (var1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               boolean var5;
               if (var2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               var9.defineTerminalWidgets(var4, var5);
            }
         }
      }
   }

   public boolean directMeasure(boolean var1) {
      boolean var6 = true;
      boolean var3 = var1 & true;
      if (this.mNeedBuildGraph || this.mNeedRedoMeasures) {
         for (ConstraintWidget var7 : this.container.mChildren) {
            var7.ensureWidgetRuns();
            var7.measured = false;
            var7.horizontalRun.reset();
            var7.verticalRun.reset();
         }

         this.container.ensureWidgetRuns();
         this.container.measured = false;
         this.container.horizontalRun.reset();
         this.container.verticalRun.reset();
         this.mNeedRedoMeasures = false;
      }

      if (this.basicMeasureWidgets(this.mContainer)) {
         return false;
      } else {
         this.container.setX(0);
         this.container.setY(0);
         ConstraintWidget.DimensionBehaviour var15 = this.container.getDimensionBehaviour(0);
         ConstraintWidget.DimensionBehaviour var16 = this.container.getDimensionBehaviour(1);
         if (this.mNeedBuildGraph) {
            this.buildGraph();
         }

         int var5 = this.container.getX();
         int var4 = this.container.getY();
         this.container.horizontalRun.start.resolve(var5);
         this.container.verticalRun.start.resolve(var4);
         this.measureWidgets();
         if (var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var16 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            boolean var2 = var3;
            if (var3) {
               Iterator var9 = this.mRuns.iterator();

               while (true) {
                  var2 = var3;
                  if (!var9.hasNext()) {
                     break;
                  }

                  if (!((WidgetRun)var9.next()).supportsWrapComputation()) {
                     var2 = false;
                     break;
                  }
               }
            }

            if (var2 && var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               this.container.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               ConstraintWidgetContainer var17 = this.container;
               var17.setWidth(this.computeWrap(var17, 0));
               this.container.horizontalRun.dimension.resolve(this.container.getWidth());
            }

            if (var2 && var16 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               this.container.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               ConstraintWidgetContainer var18 = this.container;
               var18.setHeight(this.computeWrap(var18, 1));
               this.container.verticalRun.dimension.resolve(this.container.getHeight());
            }
         }

         boolean var14;
         if (this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.FIXED
            && this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            var14 = 0;
         } else {
            var14 = this.container.getWidth() + var5;
            this.container.horizontalRun.end.resolve(var14);
            this.container.horizontalRun.dimension.resolve(var14 - var5);
            this.measureWidgets();
            if (this.container.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED
               || this.container.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
               var14 = this.container.getHeight() + var4;
               this.container.verticalRun.end.resolve(var14);
               this.container.verticalRun.dimension.resolve(var14 - var4);
            }

            this.measureWidgets();
            var14 = 1;
         }

         for (WidgetRun var19 : this.mRuns) {
            if (var19.widget != this.container || var19.resolved) {
               var19.applyToWidget();
            }
         }

         Iterator var20 = this.mRuns.iterator();

         while (true) {
            var1 = var6;
            if (!var20.hasNext()) {
               break;
            }

            WidgetRun var21 = (WidgetRun)var20.next();
            if ((var14 || var21.widget != this.container)
               && (
                  !var21.start.resolved
                     || !var21.end.resolved && !(var21 instanceof GuidelineReference)
                     || !var21.dimension.resolved && !(var21 instanceof ChainRun) && !(var21 instanceof GuidelineReference)
               )) {
               var1 = false;
               break;
            }
         }

         this.container.setHorizontalDimensionBehaviour(var15);
         this.container.setVerticalDimensionBehaviour(var16);
         return var1;
      }
   }

   public boolean directMeasureSetup(boolean var1) {
      if (this.mNeedBuildGraph) {
         for (ConstraintWidget var3 : this.container.mChildren) {
            var3.ensureWidgetRuns();
            var3.measured = false;
            var3.horizontalRun.dimension.resolved = false;
            var3.horizontalRun.resolved = false;
            var3.horizontalRun.reset();
            var3.verticalRun.dimension.resolved = false;
            var3.verticalRun.resolved = false;
            var3.verticalRun.reset();
         }

         this.container.ensureWidgetRuns();
         this.container.measured = false;
         this.container.horizontalRun.dimension.resolved = false;
         this.container.horizontalRun.resolved = false;
         this.container.horizontalRun.reset();
         this.container.verticalRun.dimension.resolved = false;
         this.container.verticalRun.resolved = false;
         this.container.verticalRun.reset();
         this.buildGraph();
      }

      if (this.basicMeasureWidgets(this.mContainer)) {
         return false;
      } else {
         this.container.setX(0);
         this.container.setY(0);
         this.container.horizontalRun.start.resolve(0);
         this.container.verticalRun.start.resolve(0);
         return true;
      }
   }

   public boolean directMeasureWithOrientation(boolean var1, int var2) {
      boolean var7 = true;
      boolean var4 = var1 & true;
      ConstraintWidget.DimensionBehaviour var8 = this.container.getDimensionBehaviour(0);
      ConstraintWidget.DimensionBehaviour var9 = this.container.getDimensionBehaviour(1);
      int var6 = this.container.getX();
      int var5 = this.container.getY();
      if (var4 && (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
         Iterator var11 = this.mRuns.iterator();

         boolean var3;
         while (true) {
            var3 = var4;
            if (!var11.hasNext()) {
               break;
            }

            WidgetRun var10 = (WidgetRun)var11.next();
            if (var10.orientation == var2 && !var10.supportsWrapComputation()) {
               var3 = false;
               break;
            }
         }

         if (var2 == 0) {
            if (var3 && var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               this.container.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               ConstraintWidgetContainer var16 = this.container;
               var16.setWidth(this.computeWrap(var16, 0));
               this.container.horizontalRun.dimension.resolve(this.container.getWidth());
            }
         } else if (var3 && var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            this.container.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            ConstraintWidgetContainer var17 = this.container;
            var17.setHeight(this.computeWrap(var17, 1));
            this.container.verticalRun.dimension.resolve(this.container.getHeight());
         }
      }

      int var15;
      label93: {
         label92: {
            if (var2 == 0) {
               if (this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.FIXED
                  && this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  break label92;
               }

               var15 = this.container.getWidth() + var6;
               this.container.horizontalRun.end.resolve(var15);
               this.container.horizontalRun.dimension.resolve(var15 - var6);
            } else {
               if (this.container.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.FIXED
                  && this.container.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  break label92;
               }

               var15 = this.container.getHeight() + var5;
               this.container.verticalRun.end.resolve(var15);
               this.container.verticalRun.dimension.resolve(var15 - var5);
            }

            var15 = 1;
            break label93;
         }

         var15 = 0;
      }

      this.measureWidgets();

      for (WidgetRun var20 : this.mRuns) {
         if (var20.orientation == var2 && (var20.widget != this.container || var20.resolved)) {
            var20.applyToWidget();
         }
      }

      Iterator var19 = this.mRuns.iterator();

      while (true) {
         var1 = var7;
         if (!var19.hasNext()) {
            break;
         }

         WidgetRun var21 = (WidgetRun)var19.next();
         if (var21.orientation == var2
            && (var15 || var21.widget != this.container)
            && (!var21.start.resolved || !var21.end.resolved || !(var21 instanceof ChainRun) && !var21.dimension.resolved)) {
            var1 = false;
            break;
         }
      }

      this.container.setHorizontalDimensionBehaviour(var8);
      this.container.setVerticalDimensionBehaviour(var9);
      return var1;
   }

   public void invalidateGraph() {
      this.mNeedBuildGraph = true;
   }

   public void invalidateMeasures() {
      this.mNeedRedoMeasures = true;
   }

   public void measureWidgets() {
      for (ConstraintWidget var8 : this.container.mChildren) {
         if (!var8.measured) {
            ConstraintWidget.DimensionBehaviour[] var9 = var8.mListDimensionBehaviors;
            boolean var3 = false;
            ConstraintWidget.DimensionBehaviour var10 = var9[0];
            ConstraintWidget.DimensionBehaviour var12 = var8.mListDimensionBehaviors[1];
            int var1 = var8.mMatchConstraintDefaultWidth;
            int var4 = var8.mMatchConstraintDefaultHeight;
            boolean var11;
            if (var10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var1 == 1) {
               var11 = true;
            } else {
               var11 = false;
            }

            boolean var2;
            label57: {
               if (var12 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var2 = var3;
                  if (var12 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     break label57;
                  }

                  var2 = var3;
                  if (var4 != 1) {
                     break label57;
                  }
               }

               var2 = true;
            }

            boolean var5 = var8.horizontalRun.dimension.resolved;
            boolean var6 = var8.verticalRun.dimension.resolved;
            if (var5 && var6) {
               this.measure(
                  var8,
                  ConstraintWidget.DimensionBehaviour.FIXED,
                  var8.horizontalRun.dimension.value,
                  ConstraintWidget.DimensionBehaviour.FIXED,
                  var8.verticalRun.dimension.value
               );
               var8.measured = true;
            } else if (var5 && var2) {
               this.measure(
                  var8,
                  ConstraintWidget.DimensionBehaviour.FIXED,
                  var8.horizontalRun.dimension.value,
                  ConstraintWidget.DimensionBehaviour.WRAP_CONTENT,
                  var8.verticalRun.dimension.value
               );
               if (var12 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var8.verticalRun.dimension.wrapValue = var8.getHeight();
               } else {
                  var8.verticalRun.dimension.resolve(var8.getHeight());
                  var8.measured = true;
               }
            } else if (var6 && var11) {
               this.measure(
                  var8,
                  ConstraintWidget.DimensionBehaviour.WRAP_CONTENT,
                  var8.horizontalRun.dimension.value,
                  ConstraintWidget.DimensionBehaviour.FIXED,
                  var8.verticalRun.dimension.value
               );
               if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var8.horizontalRun.dimension.wrapValue = var8.getWidth();
               } else {
                  var8.horizontalRun.dimension.resolve(var8.getWidth());
                  var8.measured = true;
               }
            }

            if (var8.measured && var8.verticalRun.baselineDimension != null) {
               var8.verticalRun.baselineDimension.resolve(var8.getBaselineDistance());
            }
         }
      }
   }

   public void setMeasurer(BasicMeasure.Measurer var1) {
      this.mMeasurer = var1;
   }
}
