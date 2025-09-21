package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.Reference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Guideline;

public class GuidelineReference implements Facade, Reference {
   private Object key;
   private int mEnd;
   private Guideline mGuidelineWidget;
   private int mOrientation;
   private float mPercent;
   private int mStart = -1;
   final State mState;

   public GuidelineReference(State var1) {
      this.mEnd = -1;
      this.mPercent = 0.0F;
      this.mState = var1;
   }

   @Override
   public void apply() {
      this.mGuidelineWidget.setOrientation(this.mOrientation);
      int var1 = this.mStart;
      if (var1 != -1) {
         this.mGuidelineWidget.setGuideBegin(var1);
      } else {
         var1 = this.mEnd;
         if (var1 != -1) {
            this.mGuidelineWidget.setGuideEnd(var1);
         } else {
            this.mGuidelineWidget.setGuidePercent(this.mPercent);
         }
      }
   }

   public GuidelineReference end(Object var1) {
      this.mStart = -1;
      this.mEnd = this.mState.convertDimension(var1);
      this.mPercent = 0.0F;
      return this;
   }

   @Override
   public ConstraintWidget getConstraintWidget() {
      if (this.mGuidelineWidget == null) {
         this.mGuidelineWidget = new Guideline();
      }

      return this.mGuidelineWidget;
   }

   @Override
   public Facade getFacade() {
      return null;
   }

   @Override
   public Object getKey() {
      return this.key;
   }

   public int getOrientation() {
      return this.mOrientation;
   }

   public GuidelineReference percent(float var1) {
      this.mStart = -1;
      this.mEnd = -1;
      this.mPercent = var1;
      return this;
   }

   @Override
   public void setConstraintWidget(ConstraintWidget var1) {
      if (var1 instanceof Guideline) {
         this.mGuidelineWidget = (Guideline)var1;
      } else {
         this.mGuidelineWidget = null;
      }
   }

   @Override
   public void setKey(Object var1) {
      this.key = var1;
   }

   public void setOrientation(int var1) {
      this.mOrientation = var1;
   }

   public GuidelineReference start(Object var1) {
      this.mStart = this.mState.convertDimension(var1);
      this.mEnd = -1;
      this.mPercent = 0.0F;
      return this;
   }
}
