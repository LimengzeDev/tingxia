package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.HashSet;

public abstract class Key {
   public static final String ALPHA = "alpha";
   public static final String CURVEFIT = "curveFit";
   public static final String CUSTOM = "CUSTOM";
   public static final String ELEVATION = "elevation";
   public static final String MOTIONPROGRESS = "motionProgress";
   public static final String PIVOT_X = "transformPivotX";
   public static final String PIVOT_Y = "transformPivotY";
   public static final String PROGRESS = "progress";
   public static final String ROTATION = "rotation";
   public static final String ROTATION_X = "rotationX";
   public static final String ROTATION_Y = "rotationY";
   public static final String SCALE_X = "scaleX";
   public static final String SCALE_Y = "scaleY";
   public static final String TRANSITIONEASING = "transitionEasing";
   public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
   public static final String TRANSLATION_X = "translationX";
   public static final String TRANSLATION_Y = "translationY";
   public static final String TRANSLATION_Z = "translationZ";
   public static int UNSET;
   public static final String VISIBILITY = "visibility";
   public static final String WAVE_OFFSET = "waveOffset";
   public static final String WAVE_PERIOD = "wavePeriod";
   public static final String WAVE_PHASE = "wavePhase";
   public static final String WAVE_VARIES_BY = "waveVariesBy";
   HashMap<String, ConstraintAttribute> mCustomConstraints;
   int mFramePosition;
   int mTargetId;
   String mTargetString;
   protected int mType;

   public Key() {
      int var1 = UNSET;
      this.mFramePosition = var1;
      this.mTargetId = var1;
      this.mTargetString = null;
   }

   public abstract void addValues(HashMap<String, ViewSpline> var1);

   public abstract Key clone();

   public Key copy(Key var1) {
      this.mFramePosition = var1.mFramePosition;
      this.mTargetId = var1.mTargetId;
      this.mTargetString = var1.mTargetString;
      this.mType = var1.mType;
      this.mCustomConstraints = var1.mCustomConstraints;
      return this;
   }

   abstract void getAttributeNames(HashSet<String> var1);

   public int getFramePosition() {
      return this.mFramePosition;
   }

   abstract void load(Context var1, AttributeSet var2);

   boolean matches(String var1) {
      String var2 = this.mTargetString;
      return var2 != null && var1 != null ? var1.matches(var2) : false;
   }

   public void setFramePosition(int var1) {
      this.mFramePosition = var1;
   }

   public void setInterpolation(HashMap<String, Integer> var1) {
   }

   public abstract void setValue(String var1, Object var2);

   public Key setViewId(int var1) {
      this.mTargetId = var1;
      return this;
   }

   boolean toBoolean(Object var1) {
      boolean var2;
      if (var1 instanceof Boolean) {
         var2 = (Boolean)var1;
      } else {
         var2 = Boolean.parseBoolean(var1.toString());
      }

      return var2;
   }

   float toFloat(Object var1) {
      float var2;
      if (var1 instanceof Float) {
         var2 = (Float)var1;
      } else {
         var2 = Float.parseFloat(var1.toString());
      }

      return var2;
   }

   int toInt(Object var1) {
      int var2;
      if (var1 instanceof Integer) {
         var2 = (Integer)var1;
      } else {
         var2 = Integer.parseInt(var1.toString());
      }

      return var2;
   }
}
