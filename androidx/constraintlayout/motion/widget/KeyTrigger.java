package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class KeyTrigger extends Key {
   public static final String CROSS = "CROSS";
   public static final int KEY_TYPE = 5;
   static final String NAME = "KeyTrigger";
   public static final String NEGATIVE_CROSS = "negativeCross";
   public static final String POSITIVE_CROSS = "positiveCross";
   public static final String POST_LAYOUT = "postLayout";
   private static final String TAG = "KeyTrigger";
   public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
   public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
   public static final String TRIGGER_ID = "triggerID";
   public static final String TRIGGER_RECEIVER = "triggerReceiver";
   public static final String TRIGGER_SLACK = "triggerSlack";
   public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
   public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
   public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
   RectF mCollisionRect;
   private String mCross;
   private int mCurveFit = -1;
   private boolean mFireCrossReset;
   private float mFireLastPos;
   private boolean mFireNegativeReset;
   private boolean mFirePositiveReset;
   private float mFireThreshold;
   HashMap<String, Method> mMethodHashMap;
   private String mNegativeCross;
   private String mPositiveCross;
   private boolean mPostLayout;
   RectF mTargetRect;
   private int mTriggerCollisionId;
   private View mTriggerCollisionView;
   private int mTriggerID;
   private int mTriggerReceiver;
   float mTriggerSlack;
   int mViewTransitionOnCross;
   int mViewTransitionOnNegativeCross;
   int mViewTransitionOnPositiveCross;

   public KeyTrigger() {
      this.mCross = null;
      this.mTriggerReceiver = UNSET;
      this.mNegativeCross = null;
      this.mPositiveCross = null;
      this.mTriggerID = UNSET;
      this.mTriggerCollisionId = UNSET;
      this.mTriggerCollisionView = null;
      this.mTriggerSlack = 0.1F;
      this.mFireCrossReset = true;
      this.mFireNegativeReset = true;
      this.mFirePositiveReset = true;
      this.mFireThreshold = Float.NaN;
      this.mPostLayout = false;
      this.mViewTransitionOnNegativeCross = UNSET;
      this.mViewTransitionOnPositiveCross = UNSET;
      this.mViewTransitionOnCross = UNSET;
      this.mCollisionRect = new RectF();
      this.mTargetRect = new RectF();
      this.mMethodHashMap = new HashMap<>();
      this.mType = 5;
      this.mCustomConstraints = new HashMap<>();
   }

   private void fire(String var1, View var2) {
      if (var1 != null) {
         if (var1.startsWith(".")) {
            this.fireCustom(var1, var2);
         } else {
            Method var3;
            if (this.mMethodHashMap.containsKey(var1)) {
               Method var4 = this.mMethodHashMap.get(var1);
               var3 = var4;
               if (var4 == null) {
                  return;
               }
            } else {
               var3 = null;
            }

            Method var9 = var3;
            if (var3 == null) {
               try {
                  var9 = var2.getClass().getMethod(var1);
                  this.mMethodHashMap.put(var1, var9);
               } catch (NoSuchMethodException var6) {
                  this.mMethodHashMap.put(var1, null);
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Could not find method \"");
                  var8.append(var1);
                  var8.append("\"on class ");
                  var8.append(var2.getClass().getSimpleName());
                  var8.append(" ");
                  var8.append(Debug.getName(var2));
                  Log.e("KeyTrigger", var8.toString());
                  return;
               }
            }

            try {
               var9.invoke(var2);
            } catch (Exception var5) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Exception in call \"");
               var7.append(this.mCross);
               var7.append("\"on class ");
               var7.append(var2.getClass().getSimpleName());
               var7.append(" ");
               var7.append(Debug.getName(var2));
               Log.e("KeyTrigger", var7.toString());
            }
         }
      }
   }

   private void fireCustom(String var1, View var2) {
      boolean var3;
      if (var1.length() == 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var4 = var1;
      if (!var3) {
         var4 = var1.substring(1).toLowerCase(Locale.ROOT);
      }

      for (String var5 : this.mCustomConstraints.keySet()) {
         String var6 = var5.toLowerCase(Locale.ROOT);
         if (var3 || var6.matches(var4)) {
            ConstraintAttribute var8 = this.mCustomConstraints.get(var5);
            if (var8 != null) {
               var8.applyCustom(var2);
            }
         }
      }
   }

   private void setUpRect(RectF var1, View var2, boolean var3) {
      var1.top = (float)var2.getTop();
      var1.bottom = (float)var2.getBottom();
      var1.left = (float)var2.getLeft();
      var1.right = (float)var2.getRight();
      if (var3) {
         var2.getMatrix().mapRect(var1);
      }
   }

   @Override
   public void addValues(HashMap<String, ViewSpline> var1) {
   }

   @Override
   public Key clone() {
      return new KeyTrigger().copy(this);
   }

   public void conditionallyFire(float var1, View var2) {
      boolean var5;
      boolean var6;
      boolean var7;
      label124: {
         if (this.mTriggerCollisionId != UNSET) {
            if (this.mTriggerCollisionView == null) {
               this.mTriggerCollisionView = ((ViewGroup)var2.getParent()).findViewById(this.mTriggerCollisionId);
            }

            this.setUpRect(this.mCollisionRect, this.mTriggerCollisionView, this.mPostLayout);
            this.setUpRect(this.mTargetRect, var2, this.mPostLayout);
            if (this.mCollisionRect.intersect(this.mTargetRect)) {
               if (this.mFireCrossReset) {
                  this.mFireCrossReset = false;
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (this.mFirePositiveReset) {
                  this.mFirePositiveReset = false;
                  var7 = true;
               } else {
                  var7 = false;
               }

               this.mFireNegativeReset = true;
               var6 = false;
               break label124;
            }

            if (!this.mFireCrossReset) {
               this.mFireCrossReset = true;
               var5 = true;
            } else {
               var5 = false;
            }

            if (this.mFireNegativeReset) {
               this.mFireNegativeReset = false;
               var6 = true;
            } else {
               var6 = false;
            }

            this.mFirePositiveReset = true;
         } else {
            label121: {
               if (this.mFireCrossReset) {
                  float var3 = this.mFireThreshold;
                  if ((var1 - var3) * (this.mFireLastPos - var3) < 0.0F) {
                     this.mFireCrossReset = false;
                     var5 = true;
                     break label121;
                  }
               } else if (Math.abs(var1 - this.mFireThreshold) > this.mTriggerSlack) {
                  this.mFireCrossReset = true;
               }

               var5 = false;
            }

            label116: {
               if (this.mFireNegativeReset) {
                  float var10 = this.mFireThreshold;
                  float var4 = var1 - var10;
                  if ((this.mFireLastPos - var10) * var4 < 0.0F && var4 < 0.0F) {
                     this.mFireNegativeReset = false;
                     var6 = true;
                     break label116;
                  }
               } else if (Math.abs(var1 - this.mFireThreshold) > this.mTriggerSlack) {
                  this.mFireNegativeReset = true;
               }

               var6 = false;
            }

            if (this.mFirePositiveReset) {
               float var12 = this.mFireThreshold;
               float var11 = var1 - var12;
               if ((this.mFireLastPos - var12) * var11 < 0.0F && var11 > 0.0F) {
                  this.mFirePositiveReset = false;
                  var7 = true;
               } else {
                  var7 = false;
               }
               break label124;
            }

            if (Math.abs(var1 - this.mFireThreshold) > this.mTriggerSlack) {
               this.mFirePositiveReset = true;
            }
         }

         var7 = false;
      }

      this.mFireLastPos = var1;
      if (var6 || var5 || var7) {
         ((MotionLayout)var2.getParent()).fireTrigger(this.mTriggerID, var7, var1);
      }

      View var8;
      if (this.mTriggerReceiver == UNSET) {
         var8 = var2;
      } else {
         var8 = ((MotionLayout)var2.getParent()).findViewById(this.mTriggerReceiver);
      }

      if (var6) {
         String var9 = this.mNegativeCross;
         if (var9 != null) {
            this.fire(var9, var8);
         }

         if (this.mViewTransitionOnNegativeCross != UNSET) {
            ((MotionLayout)var2.getParent()).viewTransition(this.mViewTransitionOnNegativeCross, var8);
         }
      }

      if (var7) {
         String var13 = this.mPositiveCross;
         if (var13 != null) {
            this.fire(var13, var8);
         }

         if (this.mViewTransitionOnPositiveCross != UNSET) {
            ((MotionLayout)var2.getParent()).viewTransition(this.mViewTransitionOnPositiveCross, var8);
         }
      }

      if (var5) {
         String var14 = this.mCross;
         if (var14 != null) {
            this.fire(var14, var8);
         }

         if (this.mViewTransitionOnCross != UNSET) {
            ((MotionLayout)var2.getParent()).viewTransition(this.mViewTransitionOnCross, var8);
         }
      }
   }

   @Override
   public Key copy(Key var1) {
      super.copy(var1);
      KeyTrigger var2 = (KeyTrigger)var1;
      this.mCurveFit = var2.mCurveFit;
      this.mCross = var2.mCross;
      this.mTriggerReceiver = var2.mTriggerReceiver;
      this.mNegativeCross = var2.mNegativeCross;
      this.mPositiveCross = var2.mPositiveCross;
      this.mTriggerID = var2.mTriggerID;
      this.mTriggerCollisionId = var2.mTriggerCollisionId;
      this.mTriggerCollisionView = var2.mTriggerCollisionView;
      this.mTriggerSlack = var2.mTriggerSlack;
      this.mFireCrossReset = var2.mFireCrossReset;
      this.mFireNegativeReset = var2.mFireNegativeReset;
      this.mFirePositiveReset = var2.mFirePositiveReset;
      this.mFireThreshold = var2.mFireThreshold;
      this.mFireLastPos = var2.mFireLastPos;
      this.mPostLayout = var2.mPostLayout;
      this.mCollisionRect = var2.mCollisionRect;
      this.mTargetRect = var2.mTargetRect;
      this.mMethodHashMap = var2.mMethodHashMap;
      return this;
   }

   @Override
   public void getAttributeNames(HashSet<String> var1) {
   }

   int getCurveFit() {
      return this.mCurveFit;
   }

   @Override
   public void load(Context var1, AttributeSet var2) {
      KeyTrigger.Loader.read(this, var1.obtainStyledAttributes(var2, R.styleable.KeyTrigger), var1);
   }

   @Override
   public void setValue(String var1, Object var2) {
      var1.hashCode();
      int var4 = var1.hashCode();
      byte var3 = -1;
      switch (var4) {
         case -1594793529:
            if (var1.equals("positiveCross")) {
               var3 = 0;
            }
            break;
         case -966421266:
            if (var1.equals("viewTransitionOnPositiveCross")) {
               var3 = 1;
            }
            break;
         case -786670827:
            if (var1.equals("triggerCollisionId")) {
               var3 = 2;
            }
            break;
         case -648752941:
            if (var1.equals("triggerID")) {
               var3 = 3;
            }
            break;
         case -638126837:
            if (var1.equals("negativeCross")) {
               var3 = 4;
            }
            break;
         case -76025313:
            if (var1.equals("triggerCollisionView")) {
               var3 = 5;
            }
            break;
         case -9754574:
            if (var1.equals("viewTransitionOnNegativeCross")) {
               var3 = 6;
            }
            break;
         case 64397344:
            if (var1.equals("CROSS")) {
               var3 = 7;
            }
            break;
         case 364489912:
            if (var1.equals("triggerSlack")) {
               var3 = 8;
            }
            break;
         case 1301930599:
            if (var1.equals("viewTransitionOnCross")) {
               var3 = 9;
            }
            break;
         case 1401391082:
            if (var1.equals("postLayout")) {
               var3 = 10;
            }
            break;
         case 1535404999:
            if (var1.equals("triggerReceiver")) {
               var3 = 11;
            }
      }

      switch (var3) {
         case 0:
            this.mPositiveCross = var2.toString();
            break;
         case 1:
            this.mViewTransitionOnPositiveCross = this.toInt(var2);
            break;
         case 2:
            this.mTriggerCollisionId = this.toInt(var2);
            break;
         case 3:
            this.mTriggerID = this.toInt(var2);
            break;
         case 4:
            this.mNegativeCross = var2.toString();
            break;
         case 5:
            this.mTriggerCollisionView = (View)var2;
            break;
         case 6:
            this.mViewTransitionOnNegativeCross = this.toInt(var2);
            break;
         case 7:
            this.mCross = var2.toString();
            break;
         case 8:
            this.mTriggerSlack = this.toFloat(var2);
            break;
         case 9:
            this.mViewTransitionOnCross = this.toInt(var2);
            break;
         case 10:
            this.mPostLayout = this.toBoolean(var2);
            break;
         case 11:
            this.mTriggerReceiver = this.toInt(var2);
      }
   }

   private static class Loader {
      private static final int COLLISION = 9;
      private static final int CROSS = 4;
      private static final int FRAME_POS = 8;
      private static final int NEGATIVE_CROSS = 1;
      private static final int POSITIVE_CROSS = 2;
      private static final int POST_LAYOUT = 10;
      private static final int TARGET_ID = 7;
      private static final int TRIGGER_ID = 6;
      private static final int TRIGGER_RECEIVER = 11;
      private static final int TRIGGER_SLACK = 5;
      private static final int VT_CROSS = 12;
      private static final int VT_NEGATIVE_CROSS = 13;
      private static final int VT_POSITIVE_CROSS = 14;
      private static SparseIntArray mAttrMap;

      static {
         SparseIntArray var0 = new SparseIntArray();
         mAttrMap = var0;
         var0.append(R.styleable.KeyTrigger_framePosition, 8);
         mAttrMap.append(R.styleable.KeyTrigger_onCross, 4);
         mAttrMap.append(R.styleable.KeyTrigger_onNegativeCross, 1);
         mAttrMap.append(R.styleable.KeyTrigger_onPositiveCross, 2);
         mAttrMap.append(R.styleable.KeyTrigger_motionTarget, 7);
         mAttrMap.append(R.styleable.KeyTrigger_triggerId, 6);
         mAttrMap.append(R.styleable.KeyTrigger_triggerSlack, 5);
         mAttrMap.append(R.styleable.KeyTrigger_motion_triggerOnCollision, 9);
         mAttrMap.append(R.styleable.KeyTrigger_motion_postLayoutCollision, 10);
         mAttrMap.append(R.styleable.KeyTrigger_triggerReceiver, 11);
         mAttrMap.append(R.styleable.KeyTrigger_viewTransitionOnCross, 12);
         mAttrMap.append(R.styleable.KeyTrigger_viewTransitionOnNegativeCross, 13);
         mAttrMap.append(R.styleable.KeyTrigger_viewTransitionOnPositiveCross, 14);
      }

      public static void read(KeyTrigger var0, TypedArray var1, Context var2) {
         int var4 = var1.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var1.getIndex(var3);
            switch (mAttrMap.get(var5)) {
               case 1:
                  var0.mNegativeCross = var1.getString(var5);
                  break;
               case 2:
                  var0.mPositiveCross = var1.getString(var5);
                  break;
               case 3:
               default:
                  StringBuilder var6 = new StringBuilder();
                  var6.append("unused attribute 0x");
                  var6.append(Integer.toHexString(var5));
                  var6.append("   ");
                  var6.append(mAttrMap.get(var5));
                  Log.e("KeyTrigger", var6.toString());
                  break;
               case 4:
                  var0.mCross = var1.getString(var5);
                  break;
               case 5:
                  var0.mTriggerSlack = var1.getFloat(var5, var0.mTriggerSlack);
                  break;
               case 6:
                  var0.mTriggerID = var1.getResourceId(var5, var0.mTriggerID);
                  break;
               case 7:
                  if (MotionLayout.IS_IN_EDIT_MODE) {
                     var0.mTargetId = var1.getResourceId(var5, var0.mTargetId);
                     if (var0.mTargetId == -1) {
                        var0.mTargetString = var1.getString(var5);
                     }
                  } else if (var1.peekValue(var5).type == 3) {
                     var0.mTargetString = var1.getString(var5);
                  } else {
                     var0.mTargetId = var1.getResourceId(var5, var0.mTargetId);
                  }
                  break;
               case 8:
                  var0.mFramePosition = var1.getInteger(var5, var0.mFramePosition);
                  var0.mFireThreshold = ((float)var0.mFramePosition + 0.5F) / 100.0F;
                  break;
               case 9:
                  var0.mTriggerCollisionId = var1.getResourceId(var5, var0.mTriggerCollisionId);
                  break;
               case 10:
                  var0.mPostLayout = var1.getBoolean(var5, var0.mPostLayout);
                  break;
               case 11:
                  var0.mTriggerReceiver = var1.getResourceId(var5, var0.mTriggerReceiver);
                  break;
               case 12:
                  var0.mViewTransitionOnCross = var1.getResourceId(var5, var0.mViewTransitionOnCross);
                  break;
               case 13:
                  var0.mViewTransitionOnNegativeCross = var1.getResourceId(var5, var0.mViewTransitionOnNegativeCross);
                  break;
               case 14:
                  var0.mViewTransitionOnPositiveCross = var1.getResourceId(var5, var0.mViewTransitionOnPositiveCross);
            }
         }
      }
   }
}
