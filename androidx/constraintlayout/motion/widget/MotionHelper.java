package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;

public class MotionHelper extends ConstraintHelper implements MotionHelperInterface {
   private float mProgress;
   private boolean mUseOnHide;
   private boolean mUseOnShow = false;
   protected View[] views;

   public MotionHelper(Context var1) {
      super(var1);
      this.mUseOnHide = false;
   }

   public MotionHelper(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mUseOnHide = false;
      this.init(var2);
   }

   public MotionHelper(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mUseOnHide = false;
      this.init(var2);
   }

   @Override
   public float getProgress() {
      return this.mProgress;
   }

   @Override
   protected void init(AttributeSet var1) {
      super.init(var1);
      if (var1 != null) {
         TypedArray var5 = this.getContext().obtainStyledAttributes(var1, R.styleable.MotionHelper);
         int var3 = var5.getIndexCount();

         for (int var2 = 0; var2 < var3; var2++) {
            int var4 = var5.getIndex(var2);
            if (var4 == R.styleable.MotionHelper_onShow) {
               this.mUseOnShow = var5.getBoolean(var4, this.mUseOnShow);
            } else if (var4 == R.styleable.MotionHelper_onHide) {
               this.mUseOnHide = var5.getBoolean(var4, this.mUseOnHide);
            }
         }

         var5.recycle();
      }
   }

   @Override
   public boolean isDecorator() {
      return false;
   }

   @Override
   public boolean isUseOnHide() {
      return this.mUseOnHide;
   }

   @Override
   public boolean isUsedOnShow() {
      return this.mUseOnShow;
   }

   @Override
   public void onFinishedMotionScene(MotionLayout var1) {
   }

   @Override
   public void onPostDraw(Canvas var1) {
   }

   @Override
   public void onPreDraw(Canvas var1) {
   }

   @Override
   public void onPreSetup(MotionLayout var1, HashMap<View, MotionController> var2) {
   }

   @Override
   public void onTransitionChange(MotionLayout var1, int var2, int var3, float var4) {
   }

   @Override
   public void onTransitionCompleted(MotionLayout var1, int var2) {
   }

   @Override
   public void onTransitionStarted(MotionLayout var1, int var2, int var3) {
   }

   @Override
   public void onTransitionTrigger(MotionLayout var1, int var2, boolean var3, float var4) {
   }

   @Override
   public void setProgress(float var1) {
      this.mProgress = var1;
      int var4 = this.mCount;
      int var2 = 0;
      byte var3 = 0;
      if (var4 > 0) {
         this.views = this.getViews((ConstraintLayout)this.getParent());

         for (int var7 = var3; var7 < this.mCount; var7++) {
            this.setProgress(this.views[var7], var1);
         }
      } else {
         ViewGroup var6 = (ViewGroup)this.getParent();

         for (int var8 = var6.getChildCount(); var2 < var8; var2++) {
            View var5 = var6.getChildAt(var2);
            if (!(var5 instanceof MotionHelper)) {
               this.setProgress(var5, var1);
            }
         }
      }
   }

   public void setProgress(View var1, float var2) {
   }
}
