package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.widget.VirtualLayout;

public class MotionPlaceholder extends VirtualLayout {
   private static final String TAG = "MotionPlaceholder";
   Placeholder mPlaceholder;

   public MotionPlaceholder(Context var1) {
      super(var1);
   }

   public MotionPlaceholder(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public MotionPlaceholder(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public MotionPlaceholder(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3);
   }

   @Override
   protected void init(AttributeSet var1) {
      super.init(var1);
      this.mHelperWidget = new Placeholder();
      this.validateParams();
   }

   @Override
   protected void onMeasure(int var1, int var2) {
      this.onMeasure(this.mPlaceholder, var1, var2);
   }

   @Override
   public void onMeasure(androidx.constraintlayout.core.widgets.VirtualLayout var1, int var2, int var3) {
      int var4 = MeasureSpec.getMode(var2);
      int var5 = MeasureSpec.getSize(var2);
      var2 = MeasureSpec.getMode(var3);
      var3 = MeasureSpec.getSize(var3);
      if (var1 != null) {
         var1.measure(var4, var5, var2, var3);
         this.setMeasuredDimension(var1.getMeasuredWidth(), var1.getMeasuredHeight());
      } else {
         this.setMeasuredDimension(0, 0);
      }
   }

   @Override
   public void updatePreLayout(ConstraintWidgetContainer var1, Helper var2, SparseArray<ConstraintWidget> var3) {
   }
}
