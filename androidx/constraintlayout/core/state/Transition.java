package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.Motion;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.key.MotionKeyAttributes;
import androidx.constraintlayout.core.motion.key.MotionKeyCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.HashMap;

public class Transition implements TypedValues {
   static final int ANTICIPATE = 6;
   static final int BOUNCE = 4;
   static final int EASE_IN = 1;
   static final int EASE_IN_OUT = 0;
   static final int EASE_OUT = 2;
   public static final int END = 1;
   public static final int INTERPOLATED = 2;
   private static final int INTERPOLATOR_REFERENCE_ID = -2;
   static final int LINEAR = 3;
   static final int OVERSHOOT = 5;
   private static final int SPLINE_STRING = -1;
   public static final int START = 0;
   HashMap<Integer, HashMap<String, Transition.KeyPosition>> keyPositions = new HashMap<>();
   private int mAutoTransition;
   TypedBundle mBundle;
   private int mDefaultInterpolator;
   private String mDefaultInterpolatorString;
   private int mDuration;
   private Easing mEasing;
   private float mStagger;
   private HashMap<String, Transition.WidgetState> state = new HashMap<>();

   public Transition() {
      this.mBundle = new TypedBundle();
      this.mDefaultInterpolator = 0;
      this.mDefaultInterpolatorString = null;
      this.mEasing = null;
      this.mAutoTransition = 0;
      this.mDuration = 400;
      this.mStagger = 0.0F;
   }

   public static Interpolator getInterpolator(int var0, String var1) {
      switch (var0) {
         case -1:
            return new Transition$$ExternalSyntheticLambda0(var1);
         case 0:
            return Transition$$ExternalSyntheticLambda1.INSTANCE;
         case 1:
            return Transition$$ExternalSyntheticLambda2.INSTANCE;
         case 2:
            return Transition$$ExternalSyntheticLambda3.INSTANCE;
         case 3:
            return Transition$$ExternalSyntheticLambda4.INSTANCE;
         case 4:
            return Transition$$ExternalSyntheticLambda7.INSTANCE;
         case 5:
            return Transition$$ExternalSyntheticLambda6.INSTANCE;
         case 6:
            return Transition$$ExternalSyntheticLambda5.INSTANCE;
         default:
            return null;
      }
   }

   private Transition.WidgetState getWidgetState(String var1) {
      return this.state.get(var1);
   }

   private Transition.WidgetState getWidgetState(String var1, ConstraintWidget var2, int var3) {
      Transition.WidgetState var5 = this.state.get(var1);
      Transition.WidgetState var4 = var5;
      if (var5 == null) {
         var5 = new Transition.WidgetState();
         this.mBundle.applyDelta(var5.motionControl);
         this.state.put(var1, var5);
         var4 = var5;
         if (var2 != null) {
            var5.update(var2, var3);
            var4 = var5;
         }
      }

      return var4;
   }

   public void addCustomColor(int var1, String var2, String var3, int var4) {
      this.getWidgetState(var2, null, var1).getFrame(var1).addCustomColor(var3, var4);
   }

   public void addCustomFloat(int var1, String var2, String var3, float var4) {
      this.getWidgetState(var2, null, var1).getFrame(var1).addCustomFloat(var3, var4);
   }

   public void addKeyAttribute(String var1, TypedBundle var2) {
      this.getWidgetState(var1, null, 0).setKeyAttribute(var2);
   }

   public void addKeyCycle(String var1, TypedBundle var2) {
      this.getWidgetState(var1, null, 0).setKeyCycle(var2);
   }

   public void addKeyPosition(String var1, int var2, int var3, float var4, float var5) {
      TypedBundle var6 = new TypedBundle();
      var6.add(510, 2);
      var6.add(100, var2);
      var6.add(506, var4);
      var6.add(507, var5);
      this.getWidgetState(var1, null, 0).setKeyPosition(var6);
      Transition.KeyPosition var8 = new Transition.KeyPosition(var1, var2, var3, var4, var5);
      HashMap var7 = this.keyPositions.get(var2);
      HashMap var9 = var7;
      if (var7 == null) {
         var9 = new HashMap();
         this.keyPositions.put(var2, var9);
      }

      var9.put(var1, var8);
   }

   public void addKeyPosition(String var1, TypedBundle var2) {
      this.getWidgetState(var1, null, 0).setKeyPosition(var2);
   }

   public void clear() {
      this.state.clear();
   }

   public boolean contains(String var1) {
      return this.state.containsKey(var1);
   }

   public void fillKeyPositions(WidgetFrame var1, float[] var2, float[] var3, float[] var4) {
      int var5 = 0;
      int var7 = 0;

      while (var5 <= 100) {
         HashMap var8 = this.keyPositions.get(var5);
         int var6 = var7;
         if (var8 != null) {
            Transition.KeyPosition var9 = (Transition.KeyPosition)var8.get(var1.widget.stringId);
            var6 = var7;
            if (var9 != null) {
               var2[var7] = var9.x;
               var3[var7] = var9.y;
               var4[var7] = (float)var9.frame;
               var6 = var7 + 1;
            }
         }

         var5++;
         var7 = var6;
      }
   }

   public Transition.KeyPosition findNextPosition(String var1, int var2) {
      while (var2 <= 100) {
         HashMap var3 = this.keyPositions.get(var2);
         if (var3 != null) {
            Transition.KeyPosition var4 = (Transition.KeyPosition)var3.get(var1);
            if (var4 != null) {
               return var4;
            }
         }

         var2++;
      }

      return null;
   }

   public Transition.KeyPosition findPreviousPosition(String var1, int var2) {
      while (var2 >= 0) {
         HashMap var3 = this.keyPositions.get(var2);
         if (var3 != null) {
            Transition.KeyPosition var4 = (Transition.KeyPosition)var3.get(var1);
            if (var4 != null) {
               return var4;
            }
         }

         var2--;
      }

      return null;
   }

   public int getAutoTransition() {
      return this.mAutoTransition;
   }

   public WidgetFrame getEnd(ConstraintWidget var1) {
      return this.getWidgetState(var1.stringId, null, 1).end;
   }

   public WidgetFrame getEnd(String var1) {
      Transition.WidgetState var2 = this.state.get(var1);
      return var2 == null ? null : var2.end;
   }

   @Override
   public int getId(String var1) {
      return 0;
   }

   public WidgetFrame getInterpolated(ConstraintWidget var1) {
      return this.getWidgetState(var1.stringId, null, 2).interpolated;
   }

   public WidgetFrame getInterpolated(String var1) {
      Transition.WidgetState var2 = this.state.get(var1);
      return var2 == null ? null : var2.interpolated;
   }

   public Interpolator getInterpolator() {
      return getInterpolator(this.mDefaultInterpolator, this.mDefaultInterpolatorString);
   }

   public int getKeyFrames(String var1, float[] var2, int[] var3, int[] var4) {
      return this.state.get(var1).motionControl.buildKeyFrames(var2, var3, var4);
   }

   public Motion getMotion(String var1) {
      return this.getWidgetState(var1, null, 0).motionControl;
   }

   public int getNumberKeyPositions(WidgetFrame var1) {
      int var2 = 0;
      int var4 = 0;

      while (var2 <= 100) {
         HashMap var5 = this.keyPositions.get(var2);
         int var3 = var4;
         if (var5 != null) {
            var3 = var4;
            if ((Transition.KeyPosition)var5.get(var1.widget.stringId) != null) {
               var3 = var4 + 1;
            }
         }

         var2++;
         var4 = var3;
      }

      return var4;
   }

   public float[] getPath(String var1) {
      Transition.WidgetState var3 = this.state.get(var1);
      float[] var2 = new float[124];
      var3.motionControl.buildPath(var2, 62);
      return var2;
   }

   public WidgetFrame getStart(ConstraintWidget var1) {
      return this.getWidgetState(var1.stringId, null, 0).start;
   }

   public WidgetFrame getStart(String var1) {
      Transition.WidgetState var2 = this.state.get(var1);
      return var2 == null ? null : var2.start;
   }

   public boolean hasPositionKeyframes() {
      boolean var1;
      if (this.keyPositions.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void interpolate(int var1, int var2, float var3) {
      Easing var5 = this.mEasing;
      float var4 = var3;
      if (var5 != null) {
         var4 = (float)var5.get((double)var3);
      }

      for (String var7 : this.state.keySet()) {
         this.state.get(var7).interpolate(var1, var2, var4, this);
      }
   }

   public boolean isEmpty() {
      return this.state.isEmpty();
   }

   public void setTransitionProperties(TypedBundle var1) {
      var1.applyDelta(this.mBundle);
      var1.applyDelta(this);
   }

   @Override
   public boolean setValue(int var1, float var2) {
      if (var1 == 706) {
         this.mStagger = var2;
      }

      return false;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      return false;
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (var1 == 705) {
         this.mDefaultInterpolatorString = var2;
         this.mEasing = Easing.getInterpolator(var2);
      }

      return false;
   }

   @Override
   public boolean setValue(int var1, boolean var2) {
      return false;
   }

   public void updateFrom(ConstraintWidgetContainer var1, int var2) {
      ArrayList var5 = var1.getChildren();
      int var4 = var5.size();

      for (int var3 = 0; var3 < var4; var3++) {
         ConstraintWidget var6 = (ConstraintWidget)var5.get(var3);
         this.getWidgetState(var6.stringId, null, var2).update(var6, var2);
      }
   }

   static class KeyPosition {
      int frame;
      String target;
      int type;
      float x;
      float y;

      public KeyPosition(String var1, int var2, int var3, float var4, float var5) {
         this.target = var1;
         this.frame = var2;
         this.type = var3;
         this.x = var4;
         this.y = var5;
      }
   }

   static class WidgetState {
      WidgetFrame end;
      WidgetFrame interpolated;
      Motion motionControl;
      MotionWidget motionWidgetEnd;
      MotionWidget motionWidgetInterpolated;
      MotionWidget motionWidgetStart;
      KeyCache myKeyCache = new KeyCache();
      int myParentHeight = -1;
      int myParentWidth = -1;
      WidgetFrame start = new WidgetFrame();

      public WidgetState() {
         this.end = new WidgetFrame();
         this.interpolated = new WidgetFrame();
         this.motionWidgetStart = new MotionWidget(this.start);
         this.motionWidgetEnd = new MotionWidget(this.end);
         this.motionWidgetInterpolated = new MotionWidget(this.interpolated);
         Motion var1 = new Motion(this.motionWidgetStart);
         this.motionControl = var1;
         var1.setStart(this.motionWidgetStart);
         this.motionControl.setEnd(this.motionWidgetEnd);
      }

      public WidgetFrame getFrame(int var1) {
         if (var1 == 0) {
            return this.start;
         } else {
            return var1 == 1 ? this.end : this.interpolated;
         }
      }

      public void interpolate(int var1, int var2, float var3, Transition var4) {
         this.myParentHeight = var2;
         this.myParentWidth = var1;
         this.motionControl.setup(var1, var2, 1.0F, System.nanoTime());
         WidgetFrame.interpolate(var1, var2, this.interpolated, this.start, this.end, var4, var3);
         this.interpolated.interpolatedPos = var3;
         this.motionControl.interpolate(this.motionWidgetInterpolated, var3, System.nanoTime(), this.myKeyCache);
      }

      public void setKeyAttribute(TypedBundle var1) {
         MotionKeyAttributes var2 = new MotionKeyAttributes();
         var1.applyDelta(var2);
         this.motionControl.addKey(var2);
      }

      public void setKeyCycle(TypedBundle var1) {
         MotionKeyCycle var2 = new MotionKeyCycle();
         var1.applyDelta(var2);
         this.motionControl.addKey(var2);
      }

      public void setKeyPosition(TypedBundle var1) {
         MotionKeyPosition var2 = new MotionKeyPosition();
         var1.applyDelta(var2);
         this.motionControl.addKey(var2);
      }

      public void update(ConstraintWidget var1, int var2) {
         if (var2 == 0) {
            this.start.update(var1);
            this.motionControl.setStart(this.motionWidgetStart);
         } else if (var2 == 1) {
            this.end.update(var1);
            this.motionControl.setEnd(this.motionWidgetEnd);
         }

         this.myParentWidth = -1;
      }
   }
}
