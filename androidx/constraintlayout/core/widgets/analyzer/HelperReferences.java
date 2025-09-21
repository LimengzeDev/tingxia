package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Iterator;

class HelperReferences extends WidgetRun {
   public HelperReferences(ConstraintWidget var1) {
      super(var1);
   }

   private void addDependency(DependencyNode var1) {
      this.start.dependencies.add(var1);
      var1.targets.add(this.start);
   }

   @Override
   void apply() {
      if (this.widget instanceof Barrier) {
         this.start.delegateToWidgetRun = true;
         Barrier var7 = (Barrier)this.widget;
         int var5 = var7.getBarrierType();
         boolean var6 = var7.getAllowsGoneWidget();
         byte var2 = 0;
         int var1 = 0;
         byte var4 = 0;
         byte var3 = 0;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 == 3) {
                     this.start.type = DependencyNode.Type.BOTTOM;

                     for (int var9 = var3; var9 < var7.mWidgetsCount; var9++) {
                        ConstraintWidget var8 = var7.mWidgets[var9];
                        if (var6 || var8.getVisibility() != 8) {
                           DependencyNode var12 = var8.verticalRun.end;
                           var12.dependencies.add(this.start);
                           this.start.targets.add(var12);
                        }
                     }

                     this.addDependency(this.widget.verticalRun.start);
                     this.addDependency(this.widget.verticalRun.end);
                  }
               } else {
                  this.start.type = DependencyNode.Type.TOP;

                  for (int var10 = var2; var10 < var7.mWidgetsCount; var10++) {
                     ConstraintWidget var13 = var7.mWidgets[var10];
                     if (var6 || var13.getVisibility() != 8) {
                        DependencyNode var14 = var13.verticalRun.start;
                        var14.dependencies.add(this.start);
                        this.start.targets.add(var14);
                     }
                  }

                  this.addDependency(this.widget.verticalRun.start);
                  this.addDependency(this.widget.verticalRun.end);
               }
            } else {
               for (this.start.type = DependencyNode.Type.RIGHT; var1 < var7.mWidgetsCount; var1++) {
                  ConstraintWidget var15 = var7.mWidgets[var1];
                  if (var6 || var15.getVisibility() != 8) {
                     DependencyNode var16 = var15.horizontalRun.end;
                     var16.dependencies.add(this.start);
                     this.start.targets.add(var16);
                  }
               }

               this.addDependency(this.widget.horizontalRun.start);
               this.addDependency(this.widget.horizontalRun.end);
            }
         } else {
            this.start.type = DependencyNode.Type.LEFT;

            for (int var11 = var4; var11 < var7.mWidgetsCount; var11++) {
               ConstraintWidget var17 = var7.mWidgets[var11];
               if (var6 || var17.getVisibility() != 8) {
                  DependencyNode var18 = var17.horizontalRun.start;
                  var18.dependencies.add(this.start);
                  this.start.targets.add(var18);
               }
            }

            this.addDependency(this.widget.horizontalRun.start);
            this.addDependency(this.widget.horizontalRun.end);
         }
      }
   }

   @Override
   public void applyToWidget() {
      if (this.widget instanceof Barrier) {
         int var1 = ((Barrier)this.widget).getBarrierType();
         if (var1 != 0 && var1 != 1) {
            this.widget.setY(this.start.value);
         } else {
            this.widget.setX(this.start.value);
         }
      }
   }

   @Override
   void clear() {
      this.runGroup = null;
      this.start.clear();
   }

   @Override
   void reset() {
      this.start.resolved = false;
   }

   @Override
   boolean supportsWrapComputation() {
      return false;
   }

   @Override
   public void update(Dependency var1) {
      Barrier var7 = (Barrier)this.widget;
      int var6 = var7.getBarrierType();
      Iterator var8 = this.start.targets.iterator();
      int var5 = 0;
      int var2 = -1;

      while (var8.hasNext()) {
         int var3;
         int var4;
         label28: {
            var4 = ((DependencyNode)var8.next()).value;
            if (var2 != -1) {
               var3 = var2;
               if (var4 >= var2) {
                  break label28;
               }
            }

            var3 = var4;
         }

         var2 = var3;
         if (var5 < var4) {
            var5 = var4;
            var2 = var3;
         }
      }

      if (var6 != 0 && var6 != 2) {
         this.start.resolve(var5 + var7.getMargin());
      } else {
         this.start.resolve(var2 + var7.getMargin());
      }
   }
}
