package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.HashSet;

public abstract class MotionKey implements TypedValues {
   public static final String ALPHA = "alpha";
   public static final String CUSTOM = "CUSTOM";
   public static final String ELEVATION = "elevation";
   public static final String ROTATION = "rotationZ";
   public static final String ROTATION_X = "rotationX";
   public static final String SCALE_X = "scaleX";
   public static final String SCALE_Y = "scaleY";
   public static final String TRANSITION_PATH_ROTATE = "transitionPathRotate";
   public static final String TRANSLATION_X = "translationX";
   public static final String TRANSLATION_Y = "translationY";
   public static int UNSET;
   public static final String VISIBILITY = "visibility";
   public HashMap<String, CustomVariable> mCustom;
   public int mFramePosition;
   int mTargetId;
   String mTargetString;
   public int mType;

   public MotionKey() {
      int var1 = UNSET;
      this.mFramePosition = var1;
      this.mTargetId = var1;
      this.mTargetString = null;
   }

   public abstract void addValues(HashMap<String, SplineSet> var1);

   public abstract MotionKey clone();

   public MotionKey copy(MotionKey var1) {
      this.mFramePosition = var1.mFramePosition;
      this.mTargetId = var1.mTargetId;
      this.mTargetString = var1.mTargetString;
      this.mType = var1.mType;
      return this;
   }

   public abstract void getAttributeNames(HashSet<String> var1);

   public int getFramePosition() {
      return this.mFramePosition;
   }

   boolean matches(String var1) {
      String var2 = this.mTargetString;
      return var2 != null && var1 != null ? var1.matches(var2) : false;
   }

   public void setCustomAttribute(String var1, int var2, float var3) {
      this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
   }

   public void setCustomAttribute(String var1, int var2, int var3) {
      this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
   }

   public void setCustomAttribute(String var1, int var2, String var3) {
      this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
   }

   public void setCustomAttribute(String var1, int var2, boolean var3) {
      this.mCustom.put(var1, new CustomVariable(var1, var2, var3));
   }

   public void setFramePosition(int var1) {
      this.mFramePosition = var1;
   }

   public void setInterpolation(HashMap<String, Integer> var1) {
   }

   @Override
   public boolean setValue(int var1, float var2) {
      return false;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 100) {
         return false;
      } else {
         this.mFramePosition = var2;
         return true;
      }
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (var1 != 101) {
         return false;
      } else {
         this.mTargetString = var2;
         return true;
      }
   }

   @Override
   public boolean setValue(int var1, boolean var2) {
      return false;
   }

   public MotionKey setViewId(int var1) {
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
