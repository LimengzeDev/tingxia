package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;

public class ReactiveGuide extends View implements SharedValues.SharedValuesListener {
   private boolean mAnimateChange;
   private boolean mApplyToAllConstraintSets;
   private int mApplyToConstraintSetId;
   private int mAttributeId = -1;

   public ReactiveGuide(Context var1) {
      super(var1);
      this.mAnimateChange = false;
      this.mApplyToConstraintSetId = 0;
      this.mApplyToAllConstraintSets = true;
      super.setVisibility(8);
      this.init(null);
   }

   public ReactiveGuide(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mAnimateChange = false;
      this.mApplyToConstraintSetId = 0;
      this.mApplyToAllConstraintSets = true;
      super.setVisibility(8);
      this.init(var2);
   }

   public ReactiveGuide(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mAnimateChange = false;
      this.mApplyToConstraintSetId = 0;
      this.mApplyToAllConstraintSets = true;
      super.setVisibility(8);
      this.init(var2);
   }

   public ReactiveGuide(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3);
      this.mAnimateChange = false;
      this.mApplyToConstraintSetId = 0;
      this.mApplyToAllConstraintSets = true;
      super.setVisibility(8);
      this.init(var2);
   }

   private void changeValue(int var1, int var2, MotionLayout var3, int var4) {
      ConstraintSet var5 = var3.getConstraintSet(var4);
      var5.setGuidelineEnd(var2, var1);
      var3.updateState(var4, var5);
   }

   private void init(AttributeSet var1) {
      if (var1 != null) {
         TypedArray var5 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_ReactiveGuide);
         int var3 = var5.getIndexCount();

         for (int var2 = 0; var2 < var3; var2++) {
            int var4 = var5.getIndex(var2);
            if (var4 == R.styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_valueId) {
               this.mAttributeId = var5.getResourceId(var4, this.mAttributeId);
            } else if (var4 == R.styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_animateChange) {
               this.mAnimateChange = var5.getBoolean(var4, this.mAnimateChange);
            } else if (var4 == R.styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToConstraintSet) {
               this.mApplyToConstraintSetId = var5.getResourceId(var4, this.mApplyToConstraintSetId);
            } else if (var4 == R.styleable.ConstraintLayout_ReactiveGuide_reactiveGuide_applyToAllConstraintSets) {
               this.mApplyToAllConstraintSets = var5.getBoolean(var4, this.mApplyToAllConstraintSets);
            }
         }

         var5.recycle();
      }

      if (this.mAttributeId != -1) {
         ConstraintLayout.getSharedValues().addListener(this.mAttributeId, this);
      }
   }

   public void draw(Canvas var1) {
   }

   public int getApplyToConstraintSetId() {
      return this.mApplyToConstraintSetId;
   }

   public int getAttributeId() {
      return this.mAttributeId;
   }

   public boolean isAnimatingChange() {
      return this.mAnimateChange;
   }

   protected void onMeasure(int var1, int var2) {
      this.setMeasuredDimension(0, 0);
   }

   @Override
   public void onNewValue(int var1, int var2, int var3) {
      this.setGuidelineBegin(var2);
      int var5 = this.getId();
      if (var5 > 0) {
         if (this.getParent() instanceof MotionLayout) {
            MotionLayout var7 = (MotionLayout)this.getParent();
            var1 = var7.getCurrentState();
            var3 = this.mApplyToConstraintSetId;
            if (var3 != 0) {
               var1 = var3;
            }

            boolean var6 = this.mAnimateChange;
            byte var12 = 0;
            int var4 = 0;
            if (var6) {
               if (this.mApplyToAllConstraintSets) {
                  int[] var8 = var7.getConstraintSetIds();

                  for (int var13 = var4; var13 < var8.length; var13++) {
                     var4 = var8[var13];
                     if (var4 != var1) {
                        this.changeValue(var2, var5, var7, var4);
                     }
                  }
               }

               ConstraintSet var15 = var7.cloneConstraintSet(var1);
               var15.setGuidelineEnd(var5, var2);
               var7.updateStateAnimate(var1, var15, 1000);
            } else if (this.mApplyToAllConstraintSets) {
               int[] var16 = var7.getConstraintSetIds();

               for (int var10 = var12; var10 < var16.length; var10++) {
                  this.changeValue(var2, var5, var7, var16[var10]);
               }
            } else {
               this.changeValue(var2, var5, var7, var1);
            }
         }
      }
   }

   public void setAnimateChange(boolean var1) {
      this.mAnimateChange = var1;
   }

   public void setApplyToConstraintSetId(int var1) {
      this.mApplyToConstraintSetId = var1;
   }

   public void setAttributeId(int var1) {
      SharedValues var3 = ConstraintLayout.getSharedValues();
      int var2 = this.mAttributeId;
      if (var2 != -1) {
         var3.removeListener(var2, this);
      }

      this.mAttributeId = var1;
      if (var1 != -1) {
         var3.addListener(var1, this);
      }
   }

   public void setGuidelineBegin(int var1) {
      ConstraintLayout.LayoutParams var2 = (ConstraintLayout.LayoutParams)this.getLayoutParams();
      var2.guideBegin = var1;
      this.setLayoutParams(var2);
   }

   public void setGuidelineEnd(int var1) {
      ConstraintLayout.LayoutParams var2 = (ConstraintLayout.LayoutParams)this.getLayoutParams();
      var2.guideEnd = var1;
      this.setLayoutParams(var2);
   }

   public void setGuidelinePercent(float var1) {
      ConstraintLayout.LayoutParams var2 = (ConstraintLayout.LayoutParams)this.getLayoutParams();
      var2.guidePercent = var1;
      this.setLayoutParams(var2);
   }

   public void setVisibility(int var1) {
   }
}
