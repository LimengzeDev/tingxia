package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

public class Guideline extends ConstraintWidget {
   public static final int HORIZONTAL = 0;
   public static final int RELATIVE_BEGIN = 1;
   public static final int RELATIVE_END = 2;
   public static final int RELATIVE_PERCENT = 0;
   public static final int RELATIVE_UNKNOWN = -1;
   public static final int VERTICAL = 1;
   protected boolean guidelineUseRtl;
   private ConstraintAnchor mAnchor;
   private int mMinimumPosition;
   private int mOrientation;
   protected int mRelativeBegin;
   protected int mRelativeEnd;
   protected float mRelativePercent = -1.0F;
   private boolean resolved;

   public Guideline() {
      this.mRelativeBegin = -1;
      this.mRelativeEnd = -1;
      this.guidelineUseRtl = true;
      this.mAnchor = this.mTop;
      int var1 = 0;
      this.mOrientation = 0;
      this.mMinimumPosition = 0;
      this.mAnchors.clear();
      this.mAnchors.add(this.mAnchor);

      for (int var2 = this.mListAnchors.length; var1 < var2; var1++) {
         this.mListAnchors[var1] = this.mAnchor;
      }
   }

   @Override
   public void addToSolver(LinearSystem var1, boolean var2) {
      ConstraintWidgetContainer var7 = (ConstraintWidgetContainer)this.getParent();
      if (var7 != null) {
         ConstraintAnchor var5 = var7.getAnchor(ConstraintAnchor.Type.LEFT);
         ConstraintAnchor var6 = var7.getAnchor(ConstraintAnchor.Type.RIGHT);
         ConstraintWidget var8 = this.mParent;
         boolean var4 = true;
         boolean var3;
         if (var8 != null && this.mParent.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (this.mOrientation == 0) {
            var5 = var7.getAnchor(ConstraintAnchor.Type.TOP);
            var6 = var7.getAnchor(ConstraintAnchor.Type.BOTTOM);
            if (this.mParent != null && this.mParent.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         if (this.resolved && this.mAnchor.hasFinalValue()) {
            SolverVariable var13 = var1.createObjectVariable(this.mAnchor);
            var1.addEquality(var13, this.mAnchor.getFinalValue());
            if (this.mRelativeBegin != -1) {
               if (var3) {
                  var1.addGreaterThan(var1.createObjectVariable(var6), var13, 0, 5);
               }
            } else if (this.mRelativeEnd != -1 && var3) {
               SolverVariable var10 = var1.createObjectVariable(var6);
               var1.addGreaterThan(var13, var1.createObjectVariable(var5), 0, 5);
               var1.addGreaterThan(var10, var13, 0, 5);
            }

            this.resolved = false;
         } else {
            if (this.mRelativeBegin != -1) {
               SolverVariable var11 = var1.createObjectVariable(this.mAnchor);
               var1.addEquality(var11, var1.createObjectVariable(var5), this.mRelativeBegin, 8);
               if (var3) {
                  var1.addGreaterThan(var1.createObjectVariable(var6), var11, 0, 5);
               }
            } else if (this.mRelativeEnd != -1) {
               SolverVariable var12 = var1.createObjectVariable(this.mAnchor);
               SolverVariable var9 = var1.createObjectVariable(var6);
               var1.addEquality(var12, var9, -this.mRelativeEnd, 8);
               if (var3) {
                  var1.addGreaterThan(var12, var1.createObjectVariable(var5), 0, 5);
                  var1.addGreaterThan(var9, var12, 0, 5);
               }
            } else if (this.mRelativePercent != -1.0F) {
               var1.addConstraint(
                  LinearSystem.createRowDimensionPercent(var1, var1.createObjectVariable(this.mAnchor), var1.createObjectVariable(var6), this.mRelativePercent)
               );
            }
         }
      }
   }

   @Override
   public boolean allowedInBarrier() {
      return true;
   }

   @Override
   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      super.copy(var1, var2);
      Guideline var3 = (Guideline)var1;
      this.mRelativePercent = var3.mRelativePercent;
      this.mRelativeBegin = var3.mRelativeBegin;
      this.mRelativeEnd = var3.mRelativeEnd;
      this.guidelineUseRtl = var3.guidelineUseRtl;
      this.setOrientation(var3.mOrientation);
   }

   public void cyclePosition() {
      if (this.mRelativeBegin != -1) {
         this.inferRelativePercentPosition();
      } else if (this.mRelativePercent != -1.0F) {
         this.inferRelativeEndPosition();
      } else if (this.mRelativeEnd != -1) {
         this.inferRelativeBeginPosition();
      }
   }

   public ConstraintAnchor getAnchor() {
      return this.mAnchor;
   }

   @Override
   public ConstraintAnchor getAnchor(ConstraintAnchor.Type var1) {
      int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[var1.ordinal()];
      if (var2 != 1 && var2 != 2) {
         if ((var2 == 3 || var2 == 4) && this.mOrientation == 0) {
            return this.mAnchor;
         }
      } else if (this.mOrientation == 1) {
         return this.mAnchor;
      }

      return null;
   }

   public int getOrientation() {
      return this.mOrientation;
   }

   public int getRelativeBegin() {
      return this.mRelativeBegin;
   }

   public int getRelativeBehaviour() {
      if (this.mRelativePercent != -1.0F) {
         return 0;
      } else if (this.mRelativeBegin != -1) {
         return 1;
      } else {
         return this.mRelativeEnd != -1 ? 2 : -1;
      }
   }

   public int getRelativeEnd() {
      return this.mRelativeEnd;
   }

   public float getRelativePercent() {
      return this.mRelativePercent;
   }

   @Override
   public String getType() {
      return "Guideline";
   }

   void inferRelativeBeginPosition() {
      int var1 = this.getX();
      if (this.mOrientation == 0) {
         var1 = this.getY();
      }

      this.setGuideBegin(var1);
   }

   void inferRelativeEndPosition() {
      int var1 = this.getParent().getWidth() - this.getX();
      if (this.mOrientation == 0) {
         var1 = this.getParent().getHeight() - this.getY();
      }

      this.setGuideEnd(var1);
   }

   void inferRelativePercentPosition() {
      float var1 = (float)this.getX() / (float)this.getParent().getWidth();
      if (this.mOrientation == 0) {
         var1 = (float)this.getY() / (float)this.getParent().getHeight();
      }

      this.setGuidePercent(var1);
   }

   public boolean isPercent() {
      boolean var1;
      if (this.mRelativePercent != -1.0F && this.mRelativeBegin == -1 && this.mRelativeEnd == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isResolvedHorizontally() {
      return this.resolved;
   }

   @Override
   public boolean isResolvedVertically() {
      return this.resolved;
   }

   public void setFinalValue(int var1) {
      this.mAnchor.setFinalValue(var1);
      this.resolved = true;
   }

   public void setGuideBegin(int var1) {
      if (var1 > -1) {
         this.mRelativePercent = -1.0F;
         this.mRelativeBegin = var1;
         this.mRelativeEnd = -1;
      }
   }

   public void setGuideEnd(int var1) {
      if (var1 > -1) {
         this.mRelativePercent = -1.0F;
         this.mRelativeBegin = -1;
         this.mRelativeEnd = var1;
      }
   }

   public void setGuidePercent(float var1) {
      if (var1 > -1.0F) {
         this.mRelativePercent = var1;
         this.mRelativeBegin = -1;
         this.mRelativeEnd = -1;
      }
   }

   public void setGuidePercent(int var1) {
      this.setGuidePercent((float)var1 / 100.0F);
   }

   public void setMinimumPosition(int var1) {
      this.mMinimumPosition = var1;
   }

   public void setOrientation(int var1) {
      if (this.mOrientation != var1) {
         this.mOrientation = var1;
         this.mAnchors.clear();
         if (this.mOrientation == 1) {
            this.mAnchor = this.mLeft;
         } else {
            this.mAnchor = this.mTop;
         }

         this.mAnchors.add(this.mAnchor);
         int var2 = this.mListAnchors.length;

         for (int var3 = 0; var3 < var2; var3++) {
            this.mListAnchors[var3] = this.mAnchor;
         }
      }
   }

   @Override
   public void updateFromSolver(LinearSystem var1, boolean var2) {
      if (this.getParent() != null) {
         int var3 = var1.getObjectVariableValue(this.mAnchor);
         if (this.mOrientation == 1) {
            this.setX(var3);
            this.setY(0);
            this.setHeight(this.getParent().getHeight());
            this.setWidth(0);
         } else {
            this.setX(0);
            this.setY(var3);
            this.setWidth(this.getParent().getWidth());
            this.setHeight(0);
         }
      }
   }
}
