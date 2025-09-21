package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

public abstract class WidgetRun implements Dependency {
   DimensionDependency dimension = new DimensionDependency(this);
   protected ConstraintWidget.DimensionBehaviour dimensionBehavior;
   public DependencyNode end;
   protected WidgetRun.RunType mRunType;
   public int matchConstraintsType;
   public int orientation = 0;
   boolean resolved = false;
   RunGroup runGroup;
   public DependencyNode start = new DependencyNode(this);
   ConstraintWidget widget;

   public WidgetRun(ConstraintWidget var1) {
      this.end = new DependencyNode(this);
      this.mRunType = WidgetRun.RunType.NONE;
      this.widget = var1;
   }

   private void resolveDimension(int var1, int var2) {
      int var4 = this.matchConstraintsType;
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 == 3
                  && (
                     this.widget.horizontalRun.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                        || this.widget.horizontalRun.matchConstraintsType != 3
                        || this.widget.verticalRun.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                        || this.widget.verticalRun.matchConstraintsType != 3
                  )) {
                  ConstraintWidget var5 = this.widget;
                  Object var11;
                  if (var1 == 0) {
                     var11 = var5.verticalRun;
                  } else {
                     var11 = var5.horizontalRun;
                  }

                  if (((WidgetRun)var11).dimension.resolved) {
                     float var3 = this.widget.getDimensionRatio();
                     if (var1 == 1) {
                        var1 = (int)((float)((WidgetRun)var11).dimension.value / var3 + 0.5F);
                     } else {
                        var1 = (int)(var3 * (float)((WidgetRun)var11).dimension.value + 0.5F);
                     }

                     this.dimension.resolve(var1);
                  }
               }
            } else {
               ConstraintWidget var12 = this.widget.getParent();
               if (var12 != null) {
                  Object var13;
                  if (var1 == 0) {
                     var13 = var12.horizontalRun;
                  } else {
                     var13 = var12.verticalRun;
                  }

                  if (((WidgetRun)var13).dimension.resolved) {
                     ConstraintWidget var6 = this.widget;
                     float var10;
                     if (var1 == 0) {
                        var10 = var6.mMatchConstraintPercentWidth;
                     } else {
                        var10 = var6.mMatchConstraintPercentHeight;
                     }

                     var2 = (int)((float)((WidgetRun)var13).dimension.value * var10 + 0.5F);
                     this.dimension.resolve(this.getLimitedDimension(var2, var1));
                  }
               }
            }
         } else {
            var1 = this.getLimitedDimension(this.dimension.wrapValue, var1);
            this.dimension.resolve(Math.min(var1, var2));
         }
      } else {
         this.dimension.resolve(this.getLimitedDimension(var2, var1));
      }
   }

   protected final void addTarget(DependencyNode var1, DependencyNode var2, int var3) {
      var1.targets.add(var2);
      var1.margin = var3;
      var2.dependencies.add(var1);
   }

   protected final void addTarget(DependencyNode var1, DependencyNode var2, int var3, DimensionDependency var4) {
      var1.targets.add(var2);
      var1.targets.add(this.dimension);
      var1.marginFactor = var3;
      var1.marginDependency = var4;
      var2.dependencies.add(var1);
      var4.dependencies.add(var1);
   }

   abstract void apply();

   abstract void applyToWidget();

   abstract void clear();

   protected final int getLimitedDimension(int var1, int var2) {
      if (var2 == 0) {
         int var3 = this.widget.mMatchConstraintMaxWidth;
         var2 = Math.max(this.widget.mMatchConstraintMinWidth, var1);
         if (var3 > 0) {
            var2 = Math.min(var3, var1);
         }

         if (var2 == var1) {
            return var1;
         }
      } else {
         int var6 = this.widget.mMatchConstraintMaxHeight;
         var2 = Math.max(this.widget.mMatchConstraintMinHeight, var1);
         if (var6 > 0) {
            var2 = Math.min(var6, var1);
         }

         if (var2 == var1) {
            return var1;
         }
      }

      return var2;
   }

   protected final DependencyNode getTarget(ConstraintAnchor var1) {
      ConstraintAnchor var4 = var1.mTarget;
      Object var3 = null;
      if (var4 == null) {
         return null;
      } else {
         ConstraintWidget var7 = var1.mTarget.mOwner;
         ConstraintAnchor.Type var5 = var1.mTarget.mType;
         int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[var5.ordinal()];
         DependencyNode var6;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     if (var2 != 5) {
                        var6 = (DependencyNode)var3;
                     } else {
                        var6 = var7.verticalRun.end;
                     }
                  } else {
                     var6 = var7.verticalRun.baseline;
                  }
               } else {
                  var6 = var7.verticalRun.start;
               }
            } else {
               var6 = var7.horizontalRun.end;
            }
         } else {
            var6 = var7.horizontalRun.start;
         }

         return var6;
      }
   }

   protected final DependencyNode getTarget(ConstraintAnchor var1, int var2) {
      ConstraintAnchor var3 = var1.mTarget;
      Object var4 = null;
      if (var3 == null) {
         return null;
      } else {
         ConstraintWidget var8 = var1.mTarget.mOwner;
         if (var2 == 0) {
            var3 = var8.horizontalRun;
         } else {
            var3 = var8.verticalRun;
         }

         ConstraintAnchor.Type var5 = var1.mTarget.mType;
         var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[var5.ordinal()];
         if (var2 != 1) {
            if (var2 == 2) {
               return var3.end;
            }

            if (var2 != 3) {
               if (var2 != 5) {
                  return (DependencyNode)var4;
               }

               return var3.end;
            }
         }

         return var3.start;
      }
   }

   public long getWrapDimension() {
      return this.dimension.resolved ? (long)this.dimension.value : 0L;
   }

   public boolean isCenterConnection() {
      int var4 = this.start.targets.size();
      boolean var5 = false;
      int var2 = 0;
      int var1 = 0;

      while (var2 < var4) {
         int var3 = var1;
         if (this.start.targets.get(var2).run != this) {
            var3 = var1 + 1;
         }

         var2++;
         var1 = var3;
      }

      var4 = this.end.targets.size();
      int var8 = 0;
      var2 = var1;
      var1 = var8;

      while (var1 < var4) {
         var8 = var2;
         if (this.end.targets.get(var1).run != this) {
            var8 = var2 + 1;
         }

         var1++;
         var2 = var8;
      }

      if (var2 >= 2) {
         var5 = true;
      }

      return var5;
   }

   public boolean isDimensionResolved() {
      return this.dimension.resolved;
   }

   public boolean isResolved() {
      return this.resolved;
   }

   abstract void reset();

   abstract boolean supportsWrapComputation();

   @Override
   public void update(Dependency var1) {
   }

   protected void updateRunCenter(Dependency var1, ConstraintAnchor var2, ConstraintAnchor var3, int var4) {
      DependencyNode var10 = this.getTarget(var2);
      DependencyNode var9 = this.getTarget(var3);
      if (var10.resolved && var9.resolved) {
         int var6 = var10.value + var2.getMargin();
         int var7 = var9.value - var3.getMargin();
         int var8 = var7 - var6;
         if (!this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.resolveDimension(var4, var8);
         }

         if (!this.dimension.resolved) {
            return;
         }

         if (this.dimension.value == var8) {
            this.start.resolve(var6);
            this.end.resolve(var7);
            return;
         }

         ConstraintWidget var11 = this.widget;
         float var5;
         if (var4 == 0) {
            var5 = var11.getHorizontalBiasPercent();
         } else {
            var5 = var11.getVerticalBiasPercent();
         }

         var4 = var7;
         if (var10 == var9) {
            var6 = var10.value;
            var4 = var9.value;
            var5 = 0.5F;
         }

         var7 = this.dimension.value;
         this.start.resolve((int)((float)var6 + 0.5F + (float)(var4 - var6 - var7) * var5));
         this.end.resolve(this.start.value + this.dimension.value);
      }
   }

   protected void updateRunEnd(Dependency var1) {
   }

   protected void updateRunStart(Dependency var1) {
   }

   public long wrapSize(int var1) {
      if (!this.dimension.resolved) {
         return 0L;
      } else {
         long var2 = (long)this.dimension.value;
         if (this.isCenterConnection()) {
            var1 = this.start.margin - this.end.margin;
         } else {
            if (var1 != 0) {
               return var2 - (long)this.end.margin;
            }

            var1 = this.start.margin;
         }

         return var2 + (long)var1;
      }
   }

   static enum RunType {
      CENTER,
      END,
      NONE,
      START;
      private static final WidgetRun.RunType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         WidgetRun.RunType var0 = new WidgetRun.RunType();
         NONE = var0;
         WidgetRun.RunType var1 = new WidgetRun.RunType();
         START = var1;
         WidgetRun.RunType var2 = new WidgetRun.RunType();
         END = var2;
         WidgetRun.RunType var3 = new WidgetRun.RunType();
         CENTER = var3;
         $VALUES = new WidgetRun.RunType[]{var0, var1, var2, var3};
      }
   }
}
