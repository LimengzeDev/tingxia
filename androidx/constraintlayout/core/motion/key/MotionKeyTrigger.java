package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class MotionKeyTrigger extends MotionKey {
   public static final String CROSS = "CROSS";
   public static final int KEY_TYPE = 5;
   public static final String NEGATIVE_CROSS = "negativeCross";
   public static final String POSITIVE_CROSS = "positiveCross";
   public static final String POST_LAYOUT = "postLayout";
   private static final String TAG = "KeyTrigger";
   public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
   public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
   public static final String TRIGGER_ID = "triggerID";
   public static final String TRIGGER_RECEIVER = "triggerReceiver";
   public static final String TRIGGER_SLACK = "triggerSlack";
   public static final int TYPE_CROSS = 312;
   public static final int TYPE_NEGATIVE_CROSS = 310;
   public static final int TYPE_POSITIVE_CROSS = 309;
   public static final int TYPE_POST_LAYOUT = 304;
   public static final int TYPE_TRIGGER_COLLISION_ID = 307;
   public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
   public static final int TYPE_TRIGGER_ID = 308;
   public static final int TYPE_TRIGGER_RECEIVER = 311;
   public static final int TYPE_TRIGGER_SLACK = 305;
   public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
   public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
   public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
   public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
   public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
   public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
   FloatRect mCollisionRect;
   private String mCross;
   private int mCurveFit = -1;
   private boolean mFireCrossReset;
   private float mFireLastPos;
   private boolean mFireNegativeReset;
   private boolean mFirePositiveReset;
   private float mFireThreshold;
   private String mNegativeCross;
   private String mPositiveCross;
   private boolean mPostLayout;
   FloatRect mTargetRect;
   private int mTriggerCollisionId;
   private int mTriggerID;
   private int mTriggerReceiver;
   float mTriggerSlack;
   int mViewTransitionOnCross;
   int mViewTransitionOnNegativeCross;
   int mViewTransitionOnPositiveCross;

   public MotionKeyTrigger() {
      this.mCross = null;
      this.mTriggerReceiver = UNSET;
      this.mNegativeCross = null;
      this.mPositiveCross = null;
      this.mTriggerID = UNSET;
      this.mTriggerCollisionId = UNSET;
      this.mTriggerSlack = 0.1F;
      this.mFireCrossReset = true;
      this.mFireNegativeReset = true;
      this.mFirePositiveReset = true;
      this.mFireThreshold = Float.NaN;
      this.mPostLayout = false;
      this.mViewTransitionOnNegativeCross = UNSET;
      this.mViewTransitionOnPositiveCross = UNSET;
      this.mViewTransitionOnCross = UNSET;
      this.mCollisionRect = new FloatRect();
      this.mTargetRect = new FloatRect();
      this.mType = 5;
      this.mCustom = new HashMap<>();
   }

   private void fireCustom(String var1, MotionWidget var2) {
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

      for (String var5 : this.mCustom.keySet()) {
         String var6 = var5.toLowerCase(Locale.ROOT);
         if (var3 || var6.matches(var4)) {
            CustomVariable var8 = this.mCustom.get(var5);
            if (var8 != null) {
               var8.applyToWidget(var2);
            }
         }
      }
   }

   @Override
   public void addValues(HashMap<String, SplineSet> var1) {
   }

   @Override
   public MotionKey clone() {
      return new MotionKeyTrigger().copy(this);
   }

   public void conditionallyFire(float var1, MotionWidget var2) {
   }

   public MotionKeyTrigger copy(MotionKey var1) {
      super.copy(var1);
      MotionKeyTrigger var2 = (MotionKeyTrigger)var1;
      this.mCurveFit = var2.mCurveFit;
      this.mCross = var2.mCross;
      this.mTriggerReceiver = var2.mTriggerReceiver;
      this.mNegativeCross = var2.mNegativeCross;
      this.mPositiveCross = var2.mPositiveCross;
      this.mTriggerID = var2.mTriggerID;
      this.mTriggerCollisionId = var2.mTriggerCollisionId;
      this.mTriggerSlack = var2.mTriggerSlack;
      this.mFireCrossReset = var2.mFireCrossReset;
      this.mFireNegativeReset = var2.mFireNegativeReset;
      this.mFirePositiveReset = var2.mFirePositiveReset;
      this.mFireThreshold = var2.mFireThreshold;
      this.mFireLastPos = var2.mFireLastPos;
      this.mPostLayout = var2.mPostLayout;
      this.mCollisionRect = var2.mCollisionRect;
      this.mTargetRect = var2.mTargetRect;
      return this;
   }

   @Override
   public void getAttributeNames(HashSet<String> var1) {
   }

   @Override
   public int getId(String var1) {
      byte var2;
      label67: {
         var1.hashCode();
         switch (var1.hashCode()) {
            case -1594793529:
               if (var1.equals("positiveCross")) {
                  var2 = 0;
                  break label67;
               }
               break;
            case -966421266:
               if (var1.equals("viewTransitionOnPositiveCross")) {
                  var2 = 1;
                  break label67;
               }
               break;
            case -786670827:
               if (var1.equals("triggerCollisionId")) {
                  var2 = 2;
                  break label67;
               }
               break;
            case -648752941:
               if (var1.equals("triggerID")) {
                  var2 = 3;
                  break label67;
               }
               break;
            case -638126837:
               if (var1.equals("negativeCross")) {
                  var2 = 4;
                  break label67;
               }
               break;
            case -76025313:
               if (var1.equals("triggerCollisionView")) {
                  var2 = 5;
                  break label67;
               }
               break;
            case -9754574:
               if (var1.equals("viewTransitionOnNegativeCross")) {
                  var2 = 6;
                  break label67;
               }
               break;
            case 364489912:
               if (var1.equals("triggerSlack")) {
                  var2 = 7;
                  break label67;
               }
               break;
            case 1301930599:
               if (var1.equals("viewTransitionOnCross")) {
                  var2 = 8;
                  break label67;
               }
               break;
            case 1401391082:
               if (var1.equals("postLayout")) {
                  var2 = 9;
                  break label67;
               }
               break;
            case 1535404999:
               if (var1.equals("triggerReceiver")) {
                  var2 = 10;
                  break label67;
               }
         }

         var2 = -1;
      }

      switch (var2) {
         case 0:
            return 309;
         case 1:
            return 302;
         case 2:
            return 307;
         case 3:
            return 308;
         case 4:
            return 310;
         case 5:
            return 306;
         case 6:
            return 303;
         case 7:
            return 305;
         case 8:
            return 301;
         case 9:
            return 304;
         case 10:
            return 311;
         default:
            return -1;
      }
   }

   @Override
   public boolean setValue(int var1, float var2) {
      if (var1 != 305) {
         return super.setValue(var1, var2);
      } else {
         this.mTriggerSlack = var2;
         return true;
      }
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 307) {
         if (var1 != 308) {
            if (var1 != 311) {
               switch (var1) {
                  case 301:
                     this.mViewTransitionOnCross = var2;
                     break;
                  case 302:
                     this.mViewTransitionOnPositiveCross = var2;
                     break;
                  case 303:
                     this.mViewTransitionOnNegativeCross = var2;
                     break;
                  default:
                     return super.setValue(var1, var2);
               }
            } else {
               this.mTriggerReceiver = var2;
            }
         } else {
            this.mTriggerID = this.toInt(Integer.valueOf(var2));
         }
      } else {
         this.mTriggerCollisionId = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (var1 != 309) {
         if (var1 != 310) {
            if (var1 != 312) {
               return super.setValue(var1, var2);
            }

            this.mCross = var2;
         } else {
            this.mNegativeCross = var2;
         }
      } else {
         this.mPositiveCross = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, boolean var2) {
      if (var1 != 304) {
         return super.setValue(var1, var2);
      } else {
         this.mPostLayout = var2;
         return true;
      }
   }
}
