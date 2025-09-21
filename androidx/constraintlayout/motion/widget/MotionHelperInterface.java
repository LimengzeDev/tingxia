package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.view.View;
import java.util.HashMap;

public interface MotionHelperInterface extends Animatable, MotionLayout.TransitionListener {
   boolean isDecorator();

   boolean isUseOnHide();

   boolean isUsedOnShow();

   void onFinishedMotionScene(MotionLayout var1);

   void onPostDraw(Canvas var1);

   void onPreDraw(Canvas var1);

   void onPreSetup(MotionLayout var1, HashMap<View, MotionController> var2);
}
