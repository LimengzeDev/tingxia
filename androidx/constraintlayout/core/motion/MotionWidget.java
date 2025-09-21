package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.motion.utils.TypedValues$AttributesType$-CC;
import androidx.constraintlayout.core.motion.utils.TypedValues$MotionType$-CC;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Set;

public class MotionWidget implements TypedValues {
   public static final int FILL_PARENT = -1;
   public static final int GONE_UNSET = Integer.MIN_VALUE;
   private static final int INTERNAL_MATCH_CONSTRAINT = -3;
   private static final int INTERNAL_MATCH_PARENT = -1;
   private static final int INTERNAL_WRAP_CONTENT = -2;
   private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
   public static final int INVISIBLE = 0;
   public static final int MATCH_CONSTRAINT = 0;
   public static final int MATCH_CONSTRAINT_WRAP = 1;
   public static final int MATCH_PARENT = -1;
   public static final int PARENT_ID = 0;
   public static final int ROTATE_LEFT_OF_PORTRATE = 4;
   public static final int ROTATE_NONE = 0;
   public static final int ROTATE_PORTRATE_OF_LEFT = 2;
   public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
   public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
   public static final int UNSET = -1;
   public static final int VISIBILITY_MODE_IGNORE = 1;
   public static final int VISIBILITY_MODE_NORMAL = 0;
   public static final int VISIBLE = 4;
   public static final int WRAP_CONTENT = -2;
   private float mProgress;
   float mTransitionPathRotate;
   MotionWidget.Motion motion;
   MotionWidget.PropertySet propertySet;
   WidgetFrame widgetFrame = new WidgetFrame();

   public MotionWidget() {
      this.motion = new MotionWidget.Motion();
      this.propertySet = new MotionWidget.PropertySet();
   }

   public MotionWidget(WidgetFrame var1) {
      this.motion = new MotionWidget.Motion();
      this.propertySet = new MotionWidget.PropertySet();
      this.widgetFrame = var1;
   }

   public MotionWidget findViewById(int var1) {
      return null;
   }

   public float getAlpha() {
      return this.propertySet.alpha;
   }

   public int getBottom() {
      return this.widgetFrame.bottom;
   }

   public CustomVariable getCustomAttribute(String var1) {
      return this.widgetFrame.getCustomAttribute(var1);
   }

   public Set<String> getCustomAttributeNames() {
      return this.widgetFrame.getCustomAttributeNames();
   }

   public int getHeight() {
      return this.widgetFrame.bottom - this.widgetFrame.top;
   }

   @Override
   public int getId(String var1) {
      int var2 = TypedValues$AttributesType$-CC.getId(var1);
      return var2 != -1 ? var2 : TypedValues$MotionType$-CC.getId(var1);
   }

   public int getLeft() {
      return this.widgetFrame.left;
   }

   public String getName() {
      return this.widgetFrame.getId();
   }

   public MotionWidget getParent() {
      return null;
   }

   public float getPivotX() {
      return this.widgetFrame.pivotX;
   }

   public float getPivotY() {
      return this.widgetFrame.pivotY;
   }

   public int getRight() {
      return this.widgetFrame.right;
   }

   public float getRotationX() {
      return this.widgetFrame.rotationX;
   }

   public float getRotationY() {
      return this.widgetFrame.rotationY;
   }

   public float getRotationZ() {
      return this.widgetFrame.rotationZ;
   }

   public float getScaleX() {
      return this.widgetFrame.scaleX;
   }

   public float getScaleY() {
      return this.widgetFrame.scaleY;
   }

   public int getTop() {
      return this.widgetFrame.top;
   }

   public float getTranslationX() {
      return this.widgetFrame.translationX;
   }

   public float getTranslationY() {
      return this.widgetFrame.translationY;
   }

   public float getTranslationZ() {
      return this.widgetFrame.translationZ;
   }

   public float getValueAttributes(int var1) {
      switch (var1) {
         case 303:
            return this.widgetFrame.alpha;
         case 304:
            return this.widgetFrame.translationX;
         case 305:
            return this.widgetFrame.translationY;
         case 306:
            return this.widgetFrame.translationZ;
         case 307:
         default:
            return Float.NaN;
         case 308:
            return this.widgetFrame.rotationX;
         case 309:
            return this.widgetFrame.rotationY;
         case 310:
            return this.widgetFrame.rotationZ;
         case 311:
            return this.widgetFrame.scaleX;
         case 312:
            return this.widgetFrame.scaleY;
         case 313:
            return this.widgetFrame.pivotX;
         case 314:
            return this.widgetFrame.pivotY;
         case 315:
            return this.mProgress;
         case 316:
            return this.mTransitionPathRotate;
      }
   }

   public int getVisibility() {
      return this.propertySet.visibility;
   }

   public WidgetFrame getWidgetFrame() {
      return this.widgetFrame;
   }

   public int getWidth() {
      return this.widgetFrame.right - this.widgetFrame.left;
   }

   public int getX() {
      return this.widgetFrame.left;
   }

   public int getY() {
      return this.widgetFrame.top;
   }

   public void layout(int var1, int var2, int var3, int var4) {
      this.setBounds(var1, var2, var3, var4);
   }

   public void setBounds(int var1, int var2, int var3, int var4) {
      if (this.widgetFrame == null) {
         this.widgetFrame = new WidgetFrame((ConstraintWidget)null);
      }

      this.widgetFrame.top = var2;
      this.widgetFrame.left = var1;
      this.widgetFrame.right = var3;
      this.widgetFrame.bottom = var4;
   }

   public void setCustomAttribute(String var1, int var2, float var3) {
      this.widgetFrame.setCustomAttribute(var1, var2, var3);
   }

   public void setCustomAttribute(String var1, int var2, int var3) {
      this.widgetFrame.setCustomAttribute(var1, var2, var3);
   }

   public void setCustomAttribute(String var1, int var2, String var3) {
      this.widgetFrame.setCustomAttribute(var1, var2, var3);
   }

   public void setCustomAttribute(String var1, int var2, boolean var3) {
      this.widgetFrame.setCustomAttribute(var1, var2, var3);
   }

   public void setInterpolatedValue(CustomAttribute var1, float[] var2) {
      this.widgetFrame.setCustomAttribute(var1.mName, 901, var2[0]);
   }

   public void setPivotX(float var1) {
      this.widgetFrame.pivotX = var1;
   }

   public void setPivotY(float var1) {
      this.widgetFrame.pivotY = var1;
   }

   public void setRotationX(float var1) {
      this.widgetFrame.rotationX = var1;
   }

   public void setRotationY(float var1) {
      this.widgetFrame.rotationY = var1;
   }

   public void setRotationZ(float var1) {
      this.widgetFrame.rotationZ = var1;
   }

   public void setScaleX(float var1) {
      this.widgetFrame.scaleX = var1;
   }

   public void setScaleY(float var1) {
      this.widgetFrame.scaleY = var1;
   }

   public void setTranslationX(float var1) {
      this.widgetFrame.translationX = var1;
   }

   public void setTranslationY(float var1) {
      this.widgetFrame.translationY = var1;
   }

   public void setTranslationZ(float var1) {
      this.widgetFrame.translationZ = var1;
   }

   @Override
   public boolean setValue(int var1, float var2) {
      return this.setValueAttributes(var1, var2) ? true : this.setValueMotion(var1, var2);
   }

   @Override
   public boolean setValue(int var1, int var2) {
      return this.setValueAttributes(var1, (float)var2);
   }

   @Override
   public boolean setValue(int var1, String var2) {
      return this.setValueMotion(var1, var2);
   }

   @Override
   public boolean setValue(int var1, boolean var2) {
      return false;
   }

   public boolean setValueAttributes(int var1, float var2) {
      switch (var1) {
         case 303:
            this.widgetFrame.alpha = var2;
            break;
         case 304:
            this.widgetFrame.translationX = var2;
            break;
         case 305:
            this.widgetFrame.translationY = var2;
            break;
         case 306:
            this.widgetFrame.translationZ = var2;
            break;
         case 307:
         default:
            return false;
         case 308:
            this.widgetFrame.rotationX = var2;
            break;
         case 309:
            this.widgetFrame.rotationY = var2;
            break;
         case 310:
            this.widgetFrame.rotationZ = var2;
            break;
         case 311:
            this.widgetFrame.scaleX = var2;
            break;
         case 312:
            this.widgetFrame.scaleY = var2;
            break;
         case 313:
            this.widgetFrame.pivotX = var2;
            break;
         case 314:
            this.widgetFrame.pivotY = var2;
            break;
         case 315:
            this.mProgress = var2;
            break;
         case 316:
            this.mTransitionPathRotate = var2;
      }

      return true;
   }

   public boolean setValueMotion(int var1, float var2) {
      switch (var1) {
         case 600:
            this.motion.mMotionStagger = var2;
            break;
         case 601:
            this.motion.mPathRotate = var2;
            break;
         case 602:
            this.motion.mQuantizeMotionPhase = var2;
            break;
         default:
            return false;
      }

      return true;
   }

   public boolean setValueMotion(int var1, int var2) {
      switch (var1) {
         case 605:
            this.motion.mAnimateRelativeTo = var2;
            break;
         case 606:
            this.motion.mAnimateCircleAngleTo = var2;
            break;
         case 607:
            this.motion.mPathMotionArc = var2;
            break;
         case 608:
            this.motion.mDrawPath = var2;
            break;
         case 609:
            this.motion.mPolarRelativeTo = var2;
            break;
         case 610:
            this.motion.mQuantizeMotionSteps = var2;
            break;
         case 611:
            this.motion.mQuantizeInterpolatorType = var2;
            break;
         case 612:
            this.motion.mQuantizeInterpolatorID = var2;
            break;
         default:
            return false;
      }

      return true;
   }

   public boolean setValueMotion(int var1, String var2) {
      if (var1 != 603) {
         if (var1 != 604) {
            return false;
         }

         this.motion.mQuantizeInterpolatorString = var2;
      } else {
         this.motion.mTransitionEasing = var2;
      }

      return true;
   }

   public void setVisibility(int var1) {
      this.propertySet.visibility = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.widgetFrame.left);
      var1.append(", ");
      var1.append(this.widgetFrame.top);
      var1.append(", ");
      var1.append(this.widgetFrame.right);
      var1.append(", ");
      var1.append(this.widgetFrame.bottom);
      return var1.toString();
   }

   public static class Motion {
      private static final int INTERPOLATOR_REFERENCE_ID = -2;
      private static final int INTERPOLATOR_UNDEFINED = -3;
      private static final int SPLINE_STRING = -1;
      public int mAnimateCircleAngleTo;
      public int mAnimateRelativeTo = -1;
      public int mDrawPath;
      public float mMotionStagger;
      public int mPathMotionArc;
      public float mPathRotate;
      public int mPolarRelativeTo;
      public int mQuantizeInterpolatorID;
      public String mQuantizeInterpolatorString;
      public int mQuantizeInterpolatorType;
      public float mQuantizeMotionPhase;
      public int mQuantizeMotionSteps;
      public String mTransitionEasing;

      public Motion() {
         this.mAnimateCircleAngleTo = 0;
         this.mTransitionEasing = null;
         this.mPathMotionArc = -1;
         this.mDrawPath = 0;
         this.mMotionStagger = Float.NaN;
         this.mPolarRelativeTo = -1;
         this.mPathRotate = Float.NaN;
         this.mQuantizeMotionPhase = Float.NaN;
         this.mQuantizeMotionSteps = -1;
         this.mQuantizeInterpolatorString = null;
         this.mQuantizeInterpolatorType = -3;
         this.mQuantizeInterpolatorID = -1;
      }
   }

   public static class PropertySet {
      public float alpha;
      public float mProgress;
      public int mVisibilityMode;
      public int visibility = 4;

      public PropertySet() {
         this.mVisibilityMode = 0;
         this.alpha = 1.0F;
         this.mProgress = Float.NaN;
      }
   }
}
