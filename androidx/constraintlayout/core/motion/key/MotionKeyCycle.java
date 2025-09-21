package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TypedValues$AttributesType$-CC;
import androidx.constraintlayout.core.motion.utils.Utils;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.HashSet;

public class MotionKeyCycle extends MotionKey {
   public static final int KEY_TYPE = 4;
   static final String NAME = "KeyCycle";
   public static final int SHAPE_BOUNCE = 6;
   public static final int SHAPE_COS_WAVE = 5;
   public static final int SHAPE_REVERSE_SAW_WAVE = 4;
   public static final int SHAPE_SAW_WAVE = 3;
   public static final int SHAPE_SIN_WAVE = 0;
   public static final int SHAPE_SQUARE_WAVE = 1;
   public static final int SHAPE_TRIANGLE_WAVE = 2;
   private static final String TAG = "KeyCycle";
   public static final String WAVE_OFFSET = "waveOffset";
   public static final String WAVE_PERIOD = "wavePeriod";
   public static final String WAVE_PHASE = "wavePhase";
   public static final String WAVE_SHAPE = "waveShape";
   private float mAlpha;
   private int mCurveFit;
   private String mCustomWaveShape;
   private float mElevation;
   private float mProgress;
   private float mRotation;
   private float mRotationX;
   private float mRotationY;
   private float mScaleX;
   private float mScaleY;
   private String mTransitionEasing = null;
   private float mTransitionPathRotate;
   private float mTranslationX;
   private float mTranslationY;
   private float mTranslationZ;
   private float mWaveOffset;
   private float mWavePeriod;
   private float mWavePhase;
   private int mWaveShape;

   public MotionKeyCycle() {
      this.mCurveFit = 0;
      this.mWaveShape = -1;
      this.mCustomWaveShape = null;
      this.mWavePeriod = Float.NaN;
      this.mWaveOffset = 0.0F;
      this.mWavePhase = 0.0F;
      this.mProgress = Float.NaN;
      this.mAlpha = Float.NaN;
      this.mElevation = Float.NaN;
      this.mRotation = Float.NaN;
      this.mTransitionPathRotate = Float.NaN;
      this.mRotationX = Float.NaN;
      this.mRotationY = Float.NaN;
      this.mScaleX = Float.NaN;
      this.mScaleY = Float.NaN;
      this.mTranslationX = Float.NaN;
      this.mTranslationY = Float.NaN;
      this.mTranslationZ = Float.NaN;
      this.mType = 4;
      this.mCustom = new HashMap<>();
   }

   public void addCycleValues(HashMap<String, KeyCycleOscillator> var1) {
      for (String var5 : var1.keySet()) {
         if (var5.startsWith("CUSTOM")) {
            String var4 = var5.substring(7);
            CustomVariable var6 = this.mCustom.get(var4);
            if (var6 != null && var6.getType() == 901) {
               KeyCycleOscillator var8 = (KeyCycleOscillator)var1.get(var5);
               if (var8 != null) {
                  var8.setPoint(
                     this.mFramePosition,
                     this.mWaveShape,
                     this.mCustomWaveShape,
                     -1,
                     this.mWavePeriod,
                     this.mWaveOffset,
                     this.mWavePhase,
                     var6.getValueToInterpolate(),
                     var6
                  );
               }
            }
         } else {
            float var2 = this.getValue(var5);
            if (!Float.isNaN(var2)) {
               KeyCycleOscillator var7 = (KeyCycleOscillator)var1.get(var5);
               if (var7 != null) {
                  var7.setPoint(this.mFramePosition, this.mWaveShape, this.mCustomWaveShape, -1, this.mWavePeriod, this.mWaveOffset, this.mWavePhase, var2);
               }
            }
         }
      }
   }

   @Override
   public void addValues(HashMap<String, SplineSet> var1) {
   }

   @Override
   public MotionKey clone() {
      return null;
   }

   public void dump() {
      PrintStream var1 = System.out;
      StringBuilder var2 = new StringBuilder();
      var2.append("MotionKeyCycle{mWaveShape=");
      var2.append(this.mWaveShape);
      var2.append(", mWavePeriod=");
      var2.append(this.mWavePeriod);
      var2.append(", mWaveOffset=");
      var2.append(this.mWaveOffset);
      var2.append(", mWavePhase=");
      var2.append(this.mWavePhase);
      var2.append(", mRotation=");
      var2.append(this.mRotation);
      var2.append('}');
      var1.println(var2.toString());
   }

   @Override
   public void getAttributeNames(HashSet<String> var1) {
      if (!Float.isNaN(this.mAlpha)) {
         var1.add("alpha");
      }

      if (!Float.isNaN(this.mElevation)) {
         var1.add("elevation");
      }

      if (!Float.isNaN(this.mRotation)) {
         var1.add("rotationZ");
      }

      if (!Float.isNaN(this.mRotationX)) {
         var1.add("rotationX");
      }

      if (!Float.isNaN(this.mRotationY)) {
         var1.add("rotationY");
      }

      if (!Float.isNaN(this.mScaleX)) {
         var1.add("scaleX");
      }

      if (!Float.isNaN(this.mScaleY)) {
         var1.add("scaleY");
      }

      if (!Float.isNaN(this.mTransitionPathRotate)) {
         var1.add("pathRotate");
      }

      if (!Float.isNaN(this.mTranslationX)) {
         var1.add("translationX");
      }

      if (!Float.isNaN(this.mTranslationY)) {
         var1.add("translationY");
      }

      if (!Float.isNaN(this.mTranslationZ)) {
         var1.add("translationZ");
      }

      if (this.mCustom.size() > 0) {
         for (String var4 : this.mCustom.keySet()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("CUSTOM,");
            var2.append(var4);
            var1.add(var2.toString());
         }
      }
   }

   @Override
   public int getId(String var1) {
      byte var2;
      label117: {
         var1.hashCode();
         switch (var1.hashCode()) {
            case -1581616630:
               if (var1.equals("customWave")) {
                  var2 = 0;
                  break label117;
               }
               break;
            case -1310311125:
               if (var1.equals("easing")) {
                  var2 = 1;
                  break label117;
               }
               break;
            case -1249320806:
               if (var1.equals("rotationX")) {
                  var2 = 2;
                  break label117;
               }
               break;
            case -1249320805:
               if (var1.equals("rotationY")) {
                  var2 = 3;
                  break label117;
               }
               break;
            case -1249320804:
               if (var1.equals("rotationZ")) {
                  var2 = 4;
                  break label117;
               }
               break;
            case -1225497657:
               if (var1.equals("translationX")) {
                  var2 = 5;
                  break label117;
               }
               break;
            case -1225497656:
               if (var1.equals("translationY")) {
                  var2 = 6;
                  break label117;
               }
               break;
            case -1225497655:
               if (var1.equals("translationZ")) {
                  var2 = 7;
                  break label117;
               }
               break;
            case -1019779949:
               if (var1.equals("offset")) {
                  var2 = 8;
                  break label117;
               }
               break;
            case -1001078227:
               if (var1.equals("progress")) {
                  var2 = 9;
                  break label117;
               }
               break;
            case -991726143:
               if (var1.equals("period")) {
                  var2 = 10;
                  break label117;
               }
               break;
            case -987906986:
               if (var1.equals("pivotX")) {
                  var2 = 11;
                  break label117;
               }
               break;
            case -987906985:
               if (var1.equals("pivotY")) {
                  var2 = 12;
                  break label117;
               }
               break;
            case -908189618:
               if (var1.equals("scaleX")) {
                  var2 = 13;
                  break label117;
               }
               break;
            case -908189617:
               if (var1.equals("scaleY")) {
                  var2 = 14;
                  break label117;
               }
               break;
            case 92909918:
               if (var1.equals("alpha")) {
                  var2 = 15;
                  break label117;
               }
               break;
            case 106629499:
               if (var1.equals("phase")) {
                  var2 = 16;
                  break label117;
               }
               break;
            case 579057826:
               if (var1.equals("curveFit")) {
                  var2 = 17;
                  break label117;
               }
               break;
            case 803192288:
               if (var1.equals("pathRotate")) {
                  var2 = 18;
                  break label117;
               }
               break;
            case 1532805160:
               if (var1.equals("waveShape")) {
                  var2 = 19;
                  break label117;
               }
               break;
            case 1941332754:
               if (var1.equals("visibility")) {
                  var2 = 20;
                  break label117;
               }
         }

         var2 = -1;
      }

      switch (var2) {
         case 0:
            return 422;
         case 1:
            return 420;
         case 2:
            return 308;
         case 3:
            return 309;
         case 4:
            return 310;
         case 5:
            return 304;
         case 6:
            return 305;
         case 7:
            return 306;
         case 8:
            return 424;
         case 9:
            return 315;
         case 10:
            return 423;
         case 11:
            return 313;
         case 12:
            return 314;
         case 13:
            return 311;
         case 14:
            return 312;
         case 15:
            return 403;
         case 16:
            return 425;
         case 17:
            return 401;
         case 18:
            return 416;
         case 19:
            return 421;
         case 20:
            return 402;
         default:
            return -1;
      }
   }

   public float getValue(String var1) {
      var1.hashCode();
      int var3 = var1.hashCode();
      byte var2 = -1;
      switch (var3) {
         case -1249320806:
            if (var1.equals("rotationX")) {
               var2 = 0;
            }
            break;
         case -1249320805:
            if (var1.equals("rotationY")) {
               var2 = 1;
            }
            break;
         case -1249320804:
            if (var1.equals("rotationZ")) {
               var2 = 2;
            }
            break;
         case -1225497657:
            if (var1.equals("translationX")) {
               var2 = 3;
            }
            break;
         case -1225497656:
            if (var1.equals("translationY")) {
               var2 = 4;
            }
            break;
         case -1225497655:
            if (var1.equals("translationZ")) {
               var2 = 5;
            }
            break;
         case -1019779949:
            if (var1.equals("offset")) {
               var2 = 6;
            }
            break;
         case -1001078227:
            if (var1.equals("progress")) {
               var2 = 7;
            }
            break;
         case -908189618:
            if (var1.equals("scaleX")) {
               var2 = 8;
            }
            break;
         case -908189617:
            if (var1.equals("scaleY")) {
               var2 = 9;
            }
            break;
         case -4379043:
            if (var1.equals("elevation")) {
               var2 = 10;
            }
            break;
         case 92909918:
            if (var1.equals("alpha")) {
               var2 = 11;
            }
            break;
         case 106629499:
            if (var1.equals("phase")) {
               var2 = 12;
            }
            break;
         case 803192288:
            if (var1.equals("pathRotate")) {
               var2 = 13;
            }
      }

      switch (var2) {
         case 0:
            return this.mRotationX;
         case 1:
            return this.mRotationY;
         case 2:
            return this.mRotation;
         case 3:
            return this.mTranslationX;
         case 4:
            return this.mTranslationY;
         case 5:
            return this.mTranslationZ;
         case 6:
            return this.mWaveOffset;
         case 7:
            return this.mProgress;
         case 8:
            return this.mScaleX;
         case 9:
            return this.mScaleY;
         case 10:
            return this.mElevation;
         case 11:
            return this.mAlpha;
         case 12:
            return this.mWavePhase;
         case 13:
            return this.mTransitionPathRotate;
         default:
            return Float.NaN;
      }
   }

   public void printAttributes() {
      HashSet var2 = new HashSet();
      this.getAttributeNames(var2);
      StringBuilder var3 = new StringBuilder();
      var3.append(" ------------- ");
      var3.append(this.mFramePosition);
      var3.append(" -------------");
      Utils.log(var3.toString());
      var3 = new StringBuilder();
      var3.append("MotionKeyCycle{Shape=");
      var3.append(this.mWaveShape);
      var3.append(", Period=");
      var3.append(this.mWavePeriod);
      var3.append(", Offset=");
      var3.append(this.mWaveOffset);
      var3.append(", Phase=");
      var3.append(this.mWavePhase);
      var3.append('}');
      Utils.log(var3.toString());
      int var1 = 0;

      for (String[] var6 = var2.toArray(new String[0]); var1 < var6.length; var1++) {
         TypedValues$AttributesType$-CC.getId(var6[var1]);
         StringBuilder var4 = new StringBuilder();
         var4.append(var6[var1]);
         var4.append(":");
         var4.append(this.getValue(var6[var1]));
         Utils.log(var4.toString());
      }
   }

   @Override
   public boolean setValue(int var1, float var2) {
      if (var1 != 315) {
         if (var1 != 403) {
            if (var1 != 416) {
               switch (var1) {
                  case 304:
                     this.mTranslationX = var2;
                     break;
                  case 305:
                     this.mTranslationY = var2;
                     break;
                  case 306:
                     this.mTranslationZ = var2;
                     break;
                  case 307:
                     this.mElevation = var2;
                     break;
                  case 308:
                     this.mRotationX = var2;
                     break;
                  case 309:
                     this.mRotationY = var2;
                     break;
                  case 310:
                     this.mRotation = var2;
                     break;
                  case 311:
                     this.mScaleX = var2;
                     break;
                  case 312:
                     this.mScaleY = var2;
                     break;
                  default:
                     switch (var1) {
                        case 423:
                           this.mWavePeriod = var2;
                           break;
                        case 424:
                           this.mWaveOffset = var2;
                           break;
                        case 425:
                           this.mWavePhase = var2;
                           break;
                        default:
                           return super.setValue(var1, var2);
                     }
               }
            } else {
               this.mTransitionPathRotate = var2;
            }
         } else {
            this.mAlpha = var2;
         }
      } else {
         this.mProgress = var2;
      }

      return true;
   }

   @Override
   public boolean setValue(int var1, int var2) {
      if (var1 != 401) {
         if (var1 != 421) {
            return this.setValue(var1, (float)var2) ? true : super.setValue(var1, var2);
         } else {
            this.mWaveShape = var2;
            return true;
         }
      } else {
         this.mCurveFit = var2;
         return true;
      }
   }

   @Override
   public boolean setValue(int var1, String var2) {
      if (var1 != 420) {
         if (var1 != 422) {
            return super.setValue(var1, var2);
         } else {
            this.mCustomWaveShape = var2;
            return true;
         }
      } else {
         this.mTransitionEasing = var2;
         return true;
      }
   }
}
