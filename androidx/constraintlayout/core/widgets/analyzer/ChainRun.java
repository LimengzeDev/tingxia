package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

public class ChainRun extends WidgetRun {
   private int chainStyle;
   ArrayList<WidgetRun> widgets = new ArrayList<>();

   public ChainRun(ConstraintWidget var1, int var2) {
      super(var1);
      this.orientation = var2;
      this.build();
   }

   private void build() {
      ConstraintWidget var3 = this.widget;
      ConstraintWidget var2 = var3.getPreviousChainMember(this.orientation);

      while (var2 != null) {
         ConstraintWidget var4 = var2.getPreviousChainMember(this.orientation);
         var3 = var2;
         var2 = var4;
      }

      this.widget = var3;
      this.widgets.add(var3.getRun(this.orientation));

      for (ConstraintWidget var6 = var3.getNextChainMember(this.orientation); var6 != null; var6 = var6.getNextChainMember(this.orientation)) {
         this.widgets.add(var6.getRun(this.orientation));
      }

      for (WidgetRun var9 : this.widgets) {
         if (this.orientation == 0) {
            var9.widget.horizontalChainRun = this;
         } else if (this.orientation == 1) {
            var9.widget.verticalChainRun = this;
         }
      }

      boolean var1;
      if (this.orientation == 0 && ((ConstraintWidgetContainer)this.widget.getParent()).isRtl()) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      if (var1 && this.widgets.size() > 1) {
         ArrayList var8 = this.widgets;
         this.widget = ((WidgetRun)var8.get(var8.size() - 1)).widget;
      }

      if (this.orientation == 0) {
         var1 = this.widget.getHorizontalChainStyle();
      } else {
         var1 = this.widget.getVerticalChainStyle();
      }

      this.chainStyle = var1;
   }

   private ConstraintWidget getFirstVisibleWidget() {
      for (int var1 = 0; var1 < this.widgets.size(); var1++) {
         WidgetRun var2 = this.widgets.get(var1);
         if (var2.widget.getVisibility() != 8) {
            return var2.widget;
         }
      }

      return null;
   }

   private ConstraintWidget getLastVisibleWidget() {
      for (int var1 = this.widgets.size() - 1; var1 >= 0; var1--) {
         WidgetRun var2 = this.widgets.get(var1);
         if (var2.widget.getVisibility() != 8) {
            return var2.widget;
         }
      }

      return null;
   }

   @Override
   void apply() {
      Iterator var2 = this.widgets.iterator();

      while (var2.hasNext()) {
         ((WidgetRun)var2.next()).apply();
      }

      int var1 = this.widgets.size();
      if (var1 >= 1) {
         ConstraintWidget var3 = this.widgets.get(0).widget;
         ConstraintWidget var9 = this.widgets.get(var1 - 1).widget;
         if (this.orientation == 0) {
            ConstraintAnchor var4 = var3.mLeft;
            ConstraintAnchor var10 = var9.mRight;
            DependencyNode var14 = this.getTarget(var4, 0);
            var1 = var4.getMargin();
            ConstraintWidget var18 = this.getFirstVisibleWidget();
            if (var18 != null) {
               var1 = var18.mLeft.getMargin();
            }

            if (var14 != null) {
               this.addTarget(this.start, var14, var1);
            }

            DependencyNode var15 = this.getTarget(var10, 0);
            var1 = var10.getMargin();
            ConstraintWidget var11 = this.getLastVisibleWidget();
            if (var11 != null) {
               var1 = var11.mRight.getMargin();
            }

            if (var15 != null) {
               this.addTarget(this.end, var15, -var1);
            }
         } else {
            ConstraintAnchor var19 = var3.mTop;
            ConstraintAnchor var12 = var9.mBottom;
            DependencyNode var16 = this.getTarget(var19, 1);
            var1 = var19.getMargin();
            ConstraintWidget var20 = this.getFirstVisibleWidget();
            if (var20 != null) {
               var1 = var20.mTop.getMargin();
            }

            if (var16 != null) {
               this.addTarget(this.start, var16, var1);
            }

            DependencyNode var17 = this.getTarget(var12, 1);
            var1 = var12.getMargin();
            ConstraintWidget var13 = this.getLastVisibleWidget();
            if (var13 != null) {
               var1 = var13.mBottom.getMargin();
            }

            if (var17 != null) {
               this.addTarget(this.end, var17, -var1);
            }
         }

         this.start.updateDelegate = this;
         this.end.updateDelegate = this;
      }
   }

   @Override
   public void applyToWidget() {
      for (int var1 = 0; var1 < this.widgets.size(); var1++) {
         this.widgets.get(var1).applyToWidget();
      }
   }

   @Override
   void clear() {
      this.runGroup = null;
      Iterator var1 = this.widgets.iterator();

      while (var1.hasNext()) {
         ((WidgetRun)var1.next()).clear();
      }
   }

   @Override
   public long getWrapDimension() {
      int var2 = this.widgets.size();
      long var3 = 0L;

      for (int var1 = 0; var1 < var2; var1++) {
         WidgetRun var5 = this.widgets.get(var1);
         var3 = var3 + (long)var5.start.margin + var5.getWrapDimension() + (long)var5.end.margin;
      }

      return var3;
   }

   @Override
   void reset() {
      this.start.resolved = false;
      this.end.resolved = false;
   }

   @Override
   boolean supportsWrapComputation() {
      int var2 = this.widgets.size();

      for (int var1 = 0; var1 < var2; var1++) {
         if (!this.widgets.get(var1).supportsWrapComputation()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder("ChainRun ");
      String var1;
      if (this.orientation == 0) {
         var1 = "horizontal : ";
      } else {
         var1 = "vertical : ";
      }

      var2.append(var1);

      for (WidgetRun var4 : this.widgets) {
         var2.append("<");
         var2.append(var4);
         var2.append("> ");
      }

      return var2.toString();
   }

   @Override
   public void update(Dependency var1) {
      if (this.start.resolved && this.end.resolved) {
         ConstraintWidget var22 = this.widget.getParent();
         boolean var21;
         if (var22 instanceof ConstraintWidgetContainer) {
            var21 = ((ConstraintWidgetContainer)var22).isRtl();
         } else {
            var21 = false;
         }

         int var20 = this.end.value - this.start.value;
         int var19 = this.widgets.size();
         int var5 = 0;

         byte var6;
         int var13;
         while (true) {
            var6 = -1;
            if (var5 >= var19) {
               var13 = -1;
               break;
            }

            var13 = var5;
            if (this.widgets.get(var5).widget.getVisibility() != 8) {
               break;
            }

            var5++;
         }

         int var18 = var19 - 1;
         var5 = var18;

         int var14;
         while (true) {
            var14 = var6;
            if (var5 < 0) {
               break;
            }

            if (this.widgets.get(var5).widget.getVisibility() != 8) {
               var14 = var5;
               break;
            }

            var5--;
         }

         int var9 = 0;

         float var2;
         int var7;
         int var87;
         while (true) {
            if (var9 >= 2) {
               var87 = 0;
               var7 = 0;
               var6 = 0;
               var2 = 0.0F;
               break;
            }

            int var10 = 0;
            var7 = 0;
            var5 = 0;
            int var8 = 0;
            var2 = 0.0F;

            while (var10 < var19) {
               WidgetRun var23 = this.widgets.get(var10);
               int var11;
               if (var23.widget.getVisibility() == 8) {
                  var6 = var7;
                  var11 = var5;
               } else {
                  int var16 = var8 + 1;
                  var6 = var7;
                  if (var10 > 0) {
                     var6 = var7;
                     if (var10 >= var13) {
                        var6 = var7 + var23.start.margin;
                     }
                  }

                  var11 = var23.dimension.value;
                  boolean var69;
                  if (var23.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var69 = 1;
                  } else {
                     var69 = 0;
                  }

                  int var12;
                  boolean var15;
                  if (var69) {
                     if (this.orientation == 0 && !var23.widget.horizontalRun.dimension.resolved) {
                        return;
                     }

                     var15 = (boolean)var69;
                     var12 = var11;
                     var7 = var5;
                     if (this.orientation == 1) {
                        var15 = (boolean)var69;
                        var12 = var11;
                        var7 = var5;
                        if (!var23.widget.verticalRun.dimension.resolved) {
                           return;
                        }
                     }
                  } else {
                     label482: {
                        if (var23.matchConstraintsType == 1 && var9 == 0) {
                           var69 = var23.dimension.wrapValue;
                           var7 = var5 + 1;
                           var5 = var69;
                        } else {
                           var15 = (boolean)var69;
                           var12 = var11;
                           var7 = var5;
                           if (!var23.dimension.resolved) {
                              break label482;
                           }

                           var7 = var5;
                           var5 = var11;
                        }

                        var15 = true;
                        var12 = var5;
                     }
                  }

                  float var3;
                  if (!var15) {
                     var69 = var7 + 1;
                     float var4 = var23.widget.mWeight[this.orientation];
                     var5 = var6;
                     var7 = var69;
                     var3 = var2;
                     if (var4 >= 0.0F) {
                        var3 = var2 + var4;
                        var5 = var6;
                        var7 = var69;
                     }
                  } else {
                     var5 = var6 + var12;
                     var3 = var2;
                  }

                  var6 = var5;
                  var11 = var7;
                  var8 = var16;
                  var2 = var3;
                  if (var10 < var18) {
                     var6 = var5;
                     var11 = var7;
                     var8 = var16;
                     var2 = var3;
                     if (var10 < var14) {
                        var6 = var5 + -var23.end.margin;
                        var2 = var3;
                        var8 = var16;
                        var11 = var7;
                     }
                  }
               }

               var10++;
               var7 = var6;
               var5 = var11;
            }

            if (var7 < var20 || var5 == 0) {
               var87 = var8;
               var6 = var5;
               break;
            }

            var9++;
         }

         int var72 = this.start.value;
         if (var21) {
            var72 = this.end.value;
         }

         var5 = var72;
         if (var7 > var20) {
            if (var21) {
               var5 = var72 + (int)((float)(var7 - var20) / 2.0F + 0.5F);
            } else {
               var5 = var72 - (int)((float)(var7 - var20) / 2.0F + 0.5F);
            }
         }

         int var81;
         if (var6 <= 0) {
            var81 = var6;
         } else {
            float var30 = (float)(var20 - var7);
            var81 = (int)(var30 / (float)var6 + 0.5F);
            int var88 = 0;

            for (var72 = 0; var88 < var19; var88++) {
               WidgetRun var24 = this.widgets.get(var88);
               if (var24.widget.getVisibility() != 8
                  && var24.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && !var24.dimension.resolved) {
                  if (var2 > 0.0F) {
                     var5 = (int)(var24.widget.mWeight[this.orientation] * var30 / var2 + 0.5F);
                  } else {
                     var5 = var81;
                  }

                  int var83;
                  int var85;
                  if (this.orientation == 0) {
                     var85 = var24.widget.mMatchConstraintMaxWidth;
                     var83 = var24.widget.mMatchConstraintMinWidth;
                  } else {
                     var85 = var24.widget.mMatchConstraintMaxHeight;
                     var83 = var24.widget.mMatchConstraintMinHeight;
                  }

                  int var17;
                  if (var24.matchConstraintsType == 1) {
                     var17 = Math.min(var5, var24.dimension.wrapValue);
                  } else {
                     var17 = var5;
                  }

                  var17 = Math.max(var83, var17);
                  var83 = var17;
                  if (var85 > 0) {
                     var83 = Math.min(var85, var17);
                  }

                  var17 = var5;
                  var85 = var72;
                  if (var83 != var5) {
                     var85 = var72 + 1;
                     var17 = var83;
                  }

                  var24.dimension.resolve(var17);
                  var72 = var85;
               }
            }

            if (var72 > 0) {
               var81 = var6 - var72;
               var6 = 0;

               for (var5 = 0; var6 < var19; var6++) {
                  WidgetRun var25 = this.widgets.get(var6);
                  if (var25.widget.getVisibility() != 8) {
                     var7 = var5;
                     if (var6 > 0) {
                        var7 = var5;
                        if (var6 >= var13) {
                           var7 = var5 + var25.start.margin;
                        }
                     }

                     var7 += var25.dimension.value;
                     var5 = var7;
                     if (var6 < var18) {
                        var5 = var7;
                        if (var6 < var14) {
                           var5 = var7 + -var25.end.margin;
                        }
                     }
                  }
               }

               var6 = var81;
            } else {
               var5 = var7;
            }

            if (this.chainStyle == 2 && var72 == 0) {
               this.chainStyle = 0;
               var7 = var5;
               var81 = var6;
               var5 = var5;
            } else {
               var7 = var5;
               var81 = var6;
               var5 = var5;
            }
         }

         if (var7 > var20) {
            this.chainStyle = 2;
         }

         if (var87 > 0 && var81 == 0 && var13 == var14) {
            this.chainStyle = 2;
         }

         var6 = this.chainStyle;
         if (var6 == 1) {
            if (var87 > 1) {
               var6 = (var20 - var7) / (var87 - 1);
            } else if (var87 == 1) {
               var6 = (var20 - var7) / 2;
            } else {
               var6 = 0;
            }

            var72 = var6;
            if (var81 > 0) {
               var72 = 0;
            }

            var6 = 0;
            var7 = var5;

            while (var6 < var19) {
               if (var21) {
                  var5 = var19 - (var6 + 1);
               } else {
                  var5 = var6;
               }

               WidgetRun var26 = this.widgets.get(var5);
               if (var26.widget.getVisibility() == 8) {
                  var26.start.resolve(var7);
                  var26.end.resolve(var7);
                  var5 = var7;
               } else {
                  var5 = var7;
                  if (var6 > 0) {
                     if (var21) {
                        var5 = var7 - var72;
                     } else {
                        var5 = var7 + var72;
                     }
                  }

                  var7 = var5;
                  if (var6 > 0) {
                     var7 = var5;
                     if (var6 >= var13) {
                        if (var21) {
                           var7 = var5 - var26.start.margin;
                        } else {
                           var7 = var5 + var26.start.margin;
                        }
                     }
                  }

                  if (var21) {
                     var26.end.resolve(var7);
                  } else {
                     var26.start.resolve(var7);
                  }

                  var9 = var26.dimension.value;
                  var5 = var9;
                  if (var26.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var5 = var9;
                     if (var26.matchConstraintsType == 1) {
                        var5 = var26.dimension.wrapValue;
                     }
                  }

                  if (var21) {
                     var7 -= var5;
                  } else {
                     var7 += var5;
                  }

                  if (var21) {
                     var26.start.resolve(var7);
                  } else {
                     var26.end.resolve(var7);
                  }

                  var26.resolved = true;
                  var5 = var7;
                  if (var6 < var18) {
                     var5 = var7;
                     if (var6 < var14) {
                        if (var21) {
                           var5 = var7 - -var26.end.margin;
                        } else {
                           var5 = var7 + -var26.end.margin;
                        }
                     }
                  }
               }

               var6++;
               var7 = var5;
            }
         } else if (var6 == 0) {
            var72 = (var20 - var7) / (var87 + 1);
            if (var81 > 0) {
               var72 = 0;
            }

            for (int var53 = 0; var53 < var19; var53++) {
               if (var21) {
                  var7 = var19 - (var53 + 1);
               } else {
                  var7 = var53;
               }

               WidgetRun var27 = this.widgets.get(var7);
               if (var27.widget.getVisibility() == 8) {
                  var27.start.resolve(var5);
                  var27.end.resolve(var5);
               } else {
                  if (var21) {
                     var7 = var5 - var72;
                  } else {
                     var7 = var5 + var72;
                  }

                  var5 = var7;
                  if (var53 > 0) {
                     var5 = var7;
                     if (var53 >= var13) {
                        if (var21) {
                           var5 = var7 - var27.start.margin;
                        } else {
                           var5 = var7 + var27.start.margin;
                        }
                     }
                  }

                  if (var21) {
                     var27.end.resolve(var5);
                  } else {
                     var27.start.resolve(var5);
                  }

                  var9 = var27.dimension.value;
                  var7 = var9;
                  if (var27.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var7 = var9;
                     if (var27.matchConstraintsType == 1) {
                        var7 = Math.min(var9, var27.dimension.wrapValue);
                     }
                  }

                  if (var21) {
                     var7 = var5 - var7;
                  } else {
                     var7 = var5 + var7;
                  }

                  if (var21) {
                     var27.start.resolve(var7);
                  } else {
                     var27.end.resolve(var7);
                  }

                  var5 = var7;
                  if (var53 < var18) {
                     var5 = var7;
                     if (var53 < var14) {
                        if (var21) {
                           var5 = var7 - -var27.end.margin;
                        } else {
                           var5 = var7 + -var27.end.margin;
                        }
                     }
                  }
               }
            }
         } else if (var6 == 2) {
            if (this.orientation == 0) {
               var2 = this.widget.getHorizontalBiasPercent();
            } else {
               var2 = this.widget.getVerticalBiasPercent();
            }

            float var31 = var2;
            if (var21) {
               var31 = 1.0F - var2;
            }

            var6 = (int)((float)(var20 - var7) * var31 + 0.5F);
            if (var6 < 0 || var81 > 0) {
               var6 = 0;
            }

            if (var21) {
               var5 -= var6;
            } else {
               var5 += var6;
            }

            for (int var55 = 0; var55 < var19; var55++) {
               if (var21) {
                  var7 = var19 - (var55 + 1);
               } else {
                  var7 = var55;
               }

               WidgetRun var28 = this.widgets.get(var7);
               if (var28.widget.getVisibility() == 8) {
                  var28.start.resolve(var5);
                  var28.end.resolve(var5);
               } else {
                  var7 = var5;
                  if (var55 > 0) {
                     var7 = var5;
                     if (var55 >= var13) {
                        if (var21) {
                           var7 = var5 - var28.start.margin;
                        } else {
                           var7 = var5 + var28.start.margin;
                        }
                     }
                  }

                  if (var21) {
                     var28.end.resolve(var7);
                  } else {
                     var28.start.resolve(var7);
                  }

                  var5 = var28.dimension.value;
                  if (var28.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var28.matchConstraintsType == 1) {
                     var5 = var28.dimension.wrapValue;
                  }

                  if (var21) {
                     var7 -= var5;
                  } else {
                     var7 += var5;
                  }

                  if (var21) {
                     var28.start.resolve(var7);
                  } else {
                     var28.end.resolve(var7);
                  }

                  var5 = var7;
                  if (var55 < var18) {
                     var5 = var7;
                     if (var55 < var14) {
                        if (var21) {
                           var5 = var7 - -var28.end.margin;
                        } else {
                           var5 = var7 + -var28.end.margin;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
