package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Iterator;

public class Grouping {
   private static final boolean DEBUG = false;
   private static final boolean DEBUG_GROUPING = false;

   public static WidgetGroup findDependents(ConstraintWidget var0, int var1, ArrayList<WidgetGroup> var2, WidgetGroup var3) {
      int var4;
      if (var1 == 0) {
         var4 = var0.horizontalGroup;
      } else {
         var4 = var0.verticalGroup;
      }

      byte var6 = 0;
      WidgetGroup var7;
      if (var4 != -1 && (var3 == null || var4 != var3.id)) {
         int var5 = 0;

         while (true) {
            var7 = var3;
            if (var5 >= var2.size()) {
               break;
            }

            var7 = (WidgetGroup)var2.get(var5);
            if (var7.getId() == var4) {
               if (var3 != null) {
                  var3.moveTo(var1, var7);
                  var2.remove(var3);
               }
               break;
            }

            var5++;
         }
      } else {
         var7 = var3;
         if (var4 != -1) {
            return var3;
         }
      }

      var3 = var7;
      if (var7 == null) {
         var3 = var7;
         if (var0 instanceof HelperWidget) {
            int var13 = ((HelperWidget)var0).findGroupInDependents(var1);
            var3 = var7;
            if (var13 != -1) {
               var4 = 0;

               while (true) {
                  var3 = var7;
                  if (var4 >= var2.size()) {
                     break;
                  }

                  var3 = (WidgetGroup)var2.get(var4);
                  if (var3.getId() == var13) {
                     break;
                  }

                  var4++;
               }
            }
         }

         var7 = var3;
         if (var3 == null) {
            var7 = new WidgetGroup(var1);
         }

         var2.add(var7);
         var3 = var7;
      }

      if (var3.add(var0)) {
         if (var0 instanceof Guideline) {
            Guideline var15 = (Guideline)var0;
            ConstraintAnchor var8 = var15.getAnchor();
            byte var12 = var6;
            if (var15.getOrientation() == 0) {
               var12 = 1;
            }

            var8.findDependents(var12, var2, var3);
         }

         if (var1 == 0) {
            var0.horizontalGroup = var3.getId();
            var0.mLeft.findDependents(var1, var2, var3);
            var0.mRight.findDependents(var1, var2, var3);
         } else {
            var0.verticalGroup = var3.getId();
            var0.mTop.findDependents(var1, var2, var3);
            var0.mBaseline.findDependents(var1, var2, var3);
            var0.mBottom.findDependents(var1, var2, var3);
         }

         var0.mCenter.findDependents(var1, var2, var3);
      }

      return var3;
   }

   private static WidgetGroup findGroup(ArrayList<WidgetGroup> var0, int var1) {
      int var3 = var0.size();

      for (int var2 = 0; var2 < var3; var2++) {
         WidgetGroup var4 = (WidgetGroup)var0.get(var2);
         if (var1 == var4.id) {
            return var4;
         }
      }

      return null;
   }

   public static boolean simpleSolvingPass(ConstraintWidgetContainer var0, BasicMeasure.Measurer var1) {
      ArrayList var16 = var0.getChildren();
      int var3 = var16.size();

      for (int var2 = 0; var2 < var3; var2++) {
         ConstraintWidget var5 = (ConstraintWidget)var16.get(var2);
         if (!validInGroup(
            var0.getHorizontalDimensionBehaviour(),
            var0.getVerticalDimensionBehaviour(),
            var5.getHorizontalDimensionBehaviour(),
            var5.getVerticalDimensionBehaviour()
         )) {
            return false;
         }

         if (var5 instanceof Flow) {
            return false;
         }
      }

      if (var0.mMetrics != null) {
         Metrics var48 = var0.mMetrics;
         var48.grouping++;
      }

      int var41 = 0;
      ArrayList var11 = null;
      ArrayList var49 = null;
      ArrayList var7 = null;
      ArrayList var6 = null;
      ArrayList var9 = null;
      ArrayList var8 = null;

      while (var41 < var3) {
         ConstraintWidget var17 = (ConstraintWidget)var16.get(var41);
         if (!validInGroup(
            var0.getHorizontalDimensionBehaviour(),
            var0.getVerticalDimensionBehaviour(),
            var17.getHorizontalDimensionBehaviour(),
            var17.getVerticalDimensionBehaviour()
         )) {
            ConstraintWidgetContainer.measure(0, var17, var1, var0.mMeasure, BasicMeasure.Measure.SELF_DIMENSIONS);
         }

         boolean var4 = var17 instanceof Guideline;
         ArrayList var13 = var11;
         ArrayList var12 = var7;
         if (var4) {
            Guideline var14 = (Guideline)var17;
            ArrayList var10 = var7;
            if (var14.getOrientation() == 0) {
               var10 = var7;
               if (var7 == null) {
                  var10 = new ArrayList();
               }

               var10.add(var14);
            }

            var13 = var11;
            var12 = var10;
            if (var14.getOrientation() == 1) {
               var7 = var11;
               if (var11 == null) {
                  var7 = new ArrayList();
               }

               var7.add(var14);
               var12 = var10;
               var13 = var7;
            }
         }

         var7 = var49;
         ArrayList var64 = var6;
         if (var17 instanceof HelperWidget) {
            if (var17 instanceof Barrier) {
               Barrier var69 = (Barrier)var17;
               var11 = var49;
               if (var69.getOrientation() == 0) {
                  var11 = var49;
                  if (var49 == null) {
                     var11 = new ArrayList();
                  }

                  var11.add(var69);
               }

               var7 = var11;
               var64 = var6;
               if (var69.getOrientation() == 1) {
                  var64 = var6;
                  if (var6 == null) {
                     var64 = new ArrayList();
                  }

                  var64.add(var69);
                  var7 = var11;
               }
            } else {
               HelperWidget var67 = (HelperWidget)var17;
               var7 = var49;
               if (var49 == null) {
                  var7 = new ArrayList();
               }

               var7.add(var67);
               var64 = var6;
               if (var6 == null) {
                  var64 = new ArrayList();
               }

               var64.add(var67);
            }
         }

         ArrayList var70 = var9;
         if (var17.mLeft.mTarget == null) {
            var70 = var9;
            if (var17.mRight.mTarget == null) {
               var70 = var9;
               if (!var4) {
                  var70 = var9;
                  if (!(var17 instanceof Barrier)) {
                     var49 = var9;
                     if (var9 == null) {
                        var49 = new ArrayList();
                     }

                     var49.add(var17);
                     var70 = var49;
                  }
               }
            }
         }

         ArrayList var15 = var8;
         if (var17.mTop.mTarget == null) {
            var15 = var8;
            if (var17.mBottom.mTarget == null) {
               var15 = var8;
               if (var17.mBaseline.mTarget == null) {
                  var15 = var8;
                  if (!var4) {
                     var15 = var8;
                     if (!(var17 instanceof Barrier)) {
                        var49 = var8;
                        if (var8 == null) {
                           var49 = new ArrayList();
                        }

                        var49.add(var17);
                        var15 = var49;
                     }
                  }
               }
            }
         }

         var41++;
         var11 = var13;
         var49 = var7;
         var7 = var12;
         var6 = var64;
         var9 = var70;
         var8 = var15;
      }

      ArrayList var65 = new ArrayList();
      if (var11 != null) {
         Iterator var18 = var11.iterator();

         while (var18.hasNext()) {
            findDependents((Guideline)var18.next(), 0, var65, null);
         }
      }

      if (var49 != null) {
         for (HelperWidget var68 : var49) {
            WidgetGroup var52 = findDependents(var68, 0, var65, null);
            var68.addDependents(var65, 0, var52);
            var52.cleanup(var65);
         }
      }

      ConstraintAnchor var20 = var0.getAnchor(ConstraintAnchor.Type.LEFT);
      if (var20.getDependents() != null) {
         Iterator var21 = var20.getDependents().iterator();

         while (var21.hasNext()) {
            findDependents(((ConstraintAnchor)var21.next()).mOwner, 0, var65, null);
         }
      }

      ConstraintAnchor var22 = var0.getAnchor(ConstraintAnchor.Type.RIGHT);
      if (var22.getDependents() != null) {
         Iterator var23 = var22.getDependents().iterator();

         while (var23.hasNext()) {
            findDependents(((ConstraintAnchor)var23.next()).mOwner, 0, var65, null);
         }
      }

      ConstraintAnchor var24 = var0.getAnchor(ConstraintAnchor.Type.CENTER);
      if (var24.getDependents() != null) {
         Iterator var25 = var24.getDependents().iterator();

         while (var25.hasNext()) {
            findDependents(((ConstraintAnchor)var25.next()).mOwner, 0, var65, null);
         }
      }

      if (var9 != null) {
         Iterator var26 = var9.iterator();

         while (var26.hasNext()) {
            findDependents((ConstraintWidget)var26.next(), 0, var65, null);
         }
      }

      if (var7 != null) {
         Iterator var27 = var7.iterator();

         while (var27.hasNext()) {
            findDependents((Guideline)var27.next(), 1, var65, null);
         }
      }

      if (var6 != null) {
         for (HelperWidget var58 : var6) {
            WidgetGroup var53 = findDependents(var58, 1, var65, null);
            var58.addDependents(var65, 1, var53);
            var53.cleanup(var65);
         }
      }

      ConstraintAnchor var29 = var0.getAnchor(ConstraintAnchor.Type.TOP);
      if (var29.getDependents() != null) {
         Iterator var30 = var29.getDependents().iterator();

         while (var30.hasNext()) {
            findDependents(((ConstraintAnchor)var30.next()).mOwner, 1, var65, null);
         }
      }

      ConstraintAnchor var31 = var0.getAnchor(ConstraintAnchor.Type.BASELINE);
      if (var31.getDependents() != null) {
         Iterator var32 = var31.getDependents().iterator();

         while (var32.hasNext()) {
            findDependents(((ConstraintAnchor)var32.next()).mOwner, 1, var65, null);
         }
      }

      ConstraintAnchor var33 = var0.getAnchor(ConstraintAnchor.Type.BOTTOM);
      if (var33.getDependents() != null) {
         Iterator var34 = var33.getDependents().iterator();

         while (var34.hasNext()) {
            findDependents(((ConstraintAnchor)var34.next()).mOwner, 1, var65, null);
         }
      }

      ConstraintAnchor var35 = var0.getAnchor(ConstraintAnchor.Type.CENTER);
      if (var35.getDependents() != null) {
         Iterator var36 = var35.getDependents().iterator();

         while (var36.hasNext()) {
            findDependents(((ConstraintAnchor)var36.next()).mOwner, 1, var65, null);
         }
      }

      if (var8 != null) {
         Iterator var37 = var8.iterator();

         while (var37.hasNext()) {
            findDependents((ConstraintWidget)var37.next(), 1, var65, null);
         }
      }

      for (int var42 = 0; var42 < var3; var42++) {
         ConstraintWidget var54 = (ConstraintWidget)var16.get(var42);
         if (var54.oppositeDimensionsTied()) {
            WidgetGroup var38 = findGroup(var65, var54.horizontalGroup);
            WidgetGroup var55 = findGroup(var65, var54.verticalGroup);
            if (var38 != null && var55 != null) {
               var38.moveTo(0, var55);
               var55.setOrientation(2);
               var65.remove(var38);
            }
         }
      }

      if (var65.size() <= 1) {
         return false;
      } else {
         label224: {
            if (var0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               Iterator var59 = var65.iterator();
               WidgetGroup var39 = null;
               var41 = 0;

               while (var59.hasNext()) {
                  WidgetGroup var56 = (WidgetGroup)var59.next();
                  if (var56.getOrientation() != 1) {
                     var56.setAuthoritative(false);
                     var3 = var56.measureWrap(var0.getSystem(), 0);
                     if (var3 > var41) {
                        var39 = var56;
                        var41 = var3;
                     }
                  }
               }

               if (var39 != null) {
                  var0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                  var0.setWidth(var41);
                  var39.setAuthoritative(true);
                  var57 = var39;
                  break label224;
               }
            }

            var57 = null;
         }

         label213: {
            if (var0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               Iterator var63 = var65.iterator();
               var40 = null;
               var41 = 0;

               while (var63.hasNext()) {
                  WidgetGroup var60 = (WidgetGroup)var63.next();
                  if (var60.getOrientation() != 0) {
                     var60.setAuthoritative(false);
                     var3 = var60.measureWrap(var0.getSystem(), 1);
                     if (var3 > var41) {
                        var40 = var60;
                        var41 = var3;
                     }
                  }
               }

               if (var40 != null) {
                  var0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                  var0.setHeight(var41);
                  var40.setAuthoritative(true);
                  break label213;
               }
            }

            var40 = null;
         }

         boolean var47;
         if (var57 == null && var40 == null) {
            var47 = false;
         } else {
            var47 = true;
         }

         return var47;
      }
   }

   public static boolean validInGroup(
      ConstraintWidget.DimensionBehaviour var0,
      ConstraintWidget.DimensionBehaviour var1,
      ConstraintWidget.DimensionBehaviour var2,
      ConstraintWidget.DimensionBehaviour var3
   ) {
      boolean var4;
      if (var2 == ConstraintWidget.DimensionBehaviour.FIXED
         || var2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
         || var2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var0 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var5;
      if (var3 == ConstraintWidget.DimensionBehaviour.FIXED
         || var3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
         || var3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var1 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var4 || var5;
   }
}
