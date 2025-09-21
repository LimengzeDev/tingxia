package androidx.constraintlayout.core.motion.utils;

public interface TypedValues {
   int BOOLEAN_MASK = 1;
   int FLOAT_MASK = 4;
   int INT_MASK = 2;
   int STRING_MASK = 8;
   String S_CUSTOM = "CUSTOM";
   int TYPE_FRAME_POSITION = 100;
   int TYPE_TARGET = 101;

   int getId(String var1);

   boolean setValue(int var1, float var2);

   boolean setValue(int var1, int var2);

   boolean setValue(int var1, String var2);

   boolean setValue(int var1, boolean var2);

   public interface AttributesType {
      String[] KEY_WORDS = new String[]{
         "curveFit",
         "visibility",
         "alpha",
         "translationX",
         "translationY",
         "translationZ",
         "elevation",
         "rotationX",
         "rotationY",
         "rotationZ",
         "scaleX",
         "scaleY",
         "pivotX",
         "pivotY",
         "progress",
         "pathRotate",
         "easing",
         "CUSTOM",
         "frame",
         "target",
         "pivotTarget"
      };
      String NAME = "KeyAttributes";
      String S_ALPHA = "alpha";
      String S_CURVE_FIT = "curveFit";
      String S_CUSTOM = "CUSTOM";
      String S_EASING = "easing";
      String S_ELEVATION = "elevation";
      String S_FRAME = "frame";
      String S_PATH_ROTATE = "pathRotate";
      String S_PIVOT_TARGET = "pivotTarget";
      String S_PIVOT_X = "pivotX";
      String S_PIVOT_Y = "pivotY";
      String S_PROGRESS = "progress";
      String S_ROTATION_X = "rotationX";
      String S_ROTATION_Y = "rotationY";
      String S_ROTATION_Z = "rotationZ";
      String S_SCALE_X = "scaleX";
      String S_SCALE_Y = "scaleY";
      String S_TARGET = "target";
      String S_TRANSLATION_X = "translationX";
      String S_TRANSLATION_Y = "translationY";
      String S_TRANSLATION_Z = "translationZ";
      String S_VISIBILITY = "visibility";
      int TYPE_ALPHA = 303;
      int TYPE_CURVE_FIT = 301;
      int TYPE_EASING = 317;
      int TYPE_ELEVATION = 307;
      int TYPE_PATH_ROTATE = 316;
      int TYPE_PIVOT_TARGET = 318;
      int TYPE_PIVOT_X = 313;
      int TYPE_PIVOT_Y = 314;
      int TYPE_PROGRESS = 315;
      int TYPE_ROTATION_X = 308;
      int TYPE_ROTATION_Y = 309;
      int TYPE_ROTATION_Z = 310;
      int TYPE_SCALE_X = 311;
      int TYPE_SCALE_Y = 312;
      int TYPE_TRANSLATION_X = 304;
      int TYPE_TRANSLATION_Y = 305;
      int TYPE_TRANSLATION_Z = 306;
      int TYPE_VISIBILITY = 302;
   }

   public interface Custom {
      String[] KEY_WORDS = new String[]{"float", "color", "string", "boolean", "dimension", "refrence"};
      String NAME = "Custom";
      String S_BOOLEAN = "boolean";
      String S_COLOR = "color";
      String S_DIMENSION = "dimension";
      String S_FLOAT = "float";
      String S_INT = "integer";
      String S_REFERENCE = "refrence";
      String S_STRING = "string";
      int TYPE_BOOLEAN = 904;
      int TYPE_COLOR = 902;
      int TYPE_DIMENSION = 905;
      int TYPE_FLOAT = 901;
      int TYPE_INT = 900;
      int TYPE_REFERENCE = 906;
      int TYPE_STRING = 903;
   }

   public interface CycleType {
      String[] KEY_WORDS = new String[]{
         "curveFit",
         "visibility",
         "alpha",
         "translationX",
         "translationY",
         "translationZ",
         "elevation",
         "rotationX",
         "rotationY",
         "rotationZ",
         "scaleX",
         "scaleY",
         "pivotX",
         "pivotY",
         "progress",
         "pathRotate",
         "easing",
         "waveShape",
         "customWave",
         "period",
         "offset",
         "phase"
      };
      String NAME = "KeyCycle";
      String S_ALPHA = "alpha";
      String S_CURVE_FIT = "curveFit";
      String S_CUSTOM_WAVE_SHAPE = "customWave";
      String S_EASING = "easing";
      String S_ELEVATION = "elevation";
      String S_PATH_ROTATE = "pathRotate";
      String S_PIVOT_X = "pivotX";
      String S_PIVOT_Y = "pivotY";
      String S_PROGRESS = "progress";
      String S_ROTATION_X = "rotationX";
      String S_ROTATION_Y = "rotationY";
      String S_ROTATION_Z = "rotationZ";
      String S_SCALE_X = "scaleX";
      String S_SCALE_Y = "scaleY";
      String S_TRANSLATION_X = "translationX";
      String S_TRANSLATION_Y = "translationY";
      String S_TRANSLATION_Z = "translationZ";
      String S_VISIBILITY = "visibility";
      String S_WAVE_OFFSET = "offset";
      String S_WAVE_PERIOD = "period";
      String S_WAVE_PHASE = "phase";
      String S_WAVE_SHAPE = "waveShape";
      int TYPE_ALPHA = 403;
      int TYPE_CURVE_FIT = 401;
      int TYPE_CUSTOM_WAVE_SHAPE = 422;
      int TYPE_EASING = 420;
      int TYPE_ELEVATION = 307;
      int TYPE_PATH_ROTATE = 416;
      int TYPE_PIVOT_X = 313;
      int TYPE_PIVOT_Y = 314;
      int TYPE_PROGRESS = 315;
      int TYPE_ROTATION_X = 308;
      int TYPE_ROTATION_Y = 309;
      int TYPE_ROTATION_Z = 310;
      int TYPE_SCALE_X = 311;
      int TYPE_SCALE_Y = 312;
      int TYPE_TRANSLATION_X = 304;
      int TYPE_TRANSLATION_Y = 305;
      int TYPE_TRANSLATION_Z = 306;
      int TYPE_VISIBILITY = 402;
      int TYPE_WAVE_OFFSET = 424;
      int TYPE_WAVE_PERIOD = 423;
      int TYPE_WAVE_PHASE = 425;
      int TYPE_WAVE_SHAPE = 421;
   }

   public interface MotionScene {
      String[] KEY_WORDS = new String[]{"defaultDuration", "layoutDuringTransition"};
      String NAME = "MotionScene";
      String S_DEFAULT_DURATION = "defaultDuration";
      String S_LAYOUT_DURING_TRANSITION = "layoutDuringTransition";
      int TYPE_DEFAULT_DURATION = 600;
      int TYPE_LAYOUT_DURING_TRANSITION = 601;
   }

   public interface MotionType {
      String[] KEY_WORDS = new String[]{
         "Stagger",
         "PathRotate",
         "QuantizeMotionPhase",
         "TransitionEasing",
         "QuantizeInterpolator",
         "AnimateRelativeTo",
         "AnimateCircleAngleTo",
         "PathMotionArc",
         "DrawPath",
         "PolarRelativeTo",
         "QuantizeMotionSteps",
         "QuantizeInterpolatorType",
         "QuantizeInterpolatorID"
      };
      String NAME = "Motion";
      String S_ANIMATE_CIRCLEANGLE_TO = "AnimateCircleAngleTo";
      String S_ANIMATE_RELATIVE_TO = "AnimateRelativeTo";
      String S_DRAW_PATH = "DrawPath";
      String S_EASING = "TransitionEasing";
      String S_PATHMOTION_ARC = "PathMotionArc";
      String S_PATH_ROTATE = "PathRotate";
      String S_POLAR_RELATIVETO = "PolarRelativeTo";
      String S_QUANTIZE_INTERPOLATOR = "QuantizeInterpolator";
      String S_QUANTIZE_INTERPOLATOR_ID = "QuantizeInterpolatorID";
      String S_QUANTIZE_INTERPOLATOR_TYPE = "QuantizeInterpolatorType";
      String S_QUANTIZE_MOTIONSTEPS = "QuantizeMotionSteps";
      String S_QUANTIZE_MOTION_PHASE = "QuantizeMotionPhase";
      String S_STAGGER = "Stagger";
      int TYPE_ANIMATE_CIRCLEANGLE_TO = 606;
      int TYPE_ANIMATE_RELATIVE_TO = 605;
      int TYPE_DRAW_PATH = 608;
      int TYPE_EASING = 603;
      int TYPE_PATHMOTION_ARC = 607;
      int TYPE_PATH_ROTATE = 601;
      int TYPE_POLAR_RELATIVETO = 609;
      int TYPE_QUANTIZE_INTERPOLATOR = 604;
      int TYPE_QUANTIZE_INTERPOLATOR_ID = 612;
      int TYPE_QUANTIZE_INTERPOLATOR_TYPE = 611;
      int TYPE_QUANTIZE_MOTIONSTEPS = 610;
      int TYPE_QUANTIZE_MOTION_PHASE = 602;
      int TYPE_STAGGER = 600;
   }

   public interface OnSwipe {
      String AUTOCOMPLETE_MODE = "autocompletemode";
      String[] AUTOCOMPLETE_MODE_ENUM = new String[]{"continuousVelocity", "spring"};
      String DRAG_DIRECTION = "dragdirection";
      String DRAG_SCALE = "dragscale";
      String DRAG_THRESHOLD = "dragthreshold";
      String LIMIT_BOUNDS_TO = "limitboundsto";
      String MAX_ACCELERATION = "maxacceleration";
      String MAX_VELOCITY = "maxvelocity";
      String MOVE_WHEN_SCROLLAT_TOP = "movewhenscrollattop";
      String NESTED_SCROLL_FLAGS = "nestedscrollflags";
      String[] NESTED_SCROLL_FLAGS_ENUM = new String[]{"none", "disablePostScroll", "disableScroll", "supportScrollUp"};
      String ON_TOUCH_UP = "ontouchup";
      String[] ON_TOUCH_UP_ENUM = new String[]{
         "autoComplete",
         "autoCompleteToStart",
         "autoCompleteToEnd",
         "stop",
         "decelerate",
         "decelerateAndComplete",
         "neverCompleteToStart",
         "neverCompleteToEnd"
      };
      String ROTATION_CENTER_ID = "rotationcenterid";
      String SPRINGS_TOP_THRESHOLD = "springstopthreshold";
      String SPRING_BOUNDARY = "springboundary";
      String[] SPRING_BOUNDARY_ENUM = new String[]{"overshoot", "bounceStart", "bounceEnd", "bounceBoth"};
      String SPRING_DAMPING = "springdamping";
      String SPRING_MASS = "springmass";
      String SPRING_STIFFNESS = "springstiffness";
      String TOUCH_ANCHOR_ID = "touchanchorid";
      String TOUCH_ANCHOR_SIDE = "touchanchorside";
      String TOUCH_REGION_ID = "touchregionid";
   }

   public interface PositionType {
      String[] KEY_WORDS = new String[]{"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};
      String NAME = "KeyPosition";
      String S_DRAWPATH = "drawPath";
      String S_PERCENT_HEIGHT = "percentHeight";
      String S_PERCENT_WIDTH = "percentWidth";
      String S_PERCENT_X = "percentX";
      String S_PERCENT_Y = "percentY";
      String S_SIZE_PERCENT = "sizePercent";
      String S_TRANSITION_EASING = "transitionEasing";
      int TYPE_CURVE_FIT = 508;
      int TYPE_DRAWPATH = 502;
      int TYPE_PATH_MOTION_ARC = 509;
      int TYPE_PERCENT_HEIGHT = 504;
      int TYPE_PERCENT_WIDTH = 503;
      int TYPE_PERCENT_X = 506;
      int TYPE_PERCENT_Y = 507;
      int TYPE_POSITION_TYPE = 510;
      int TYPE_SIZE_PERCENT = 505;
      int TYPE_TRANSITION_EASING = 501;
   }

   public interface TransitionType {
      String[] KEY_WORDS = new String[]{
         "duration", "from", "to", "pathMotionArc", "autoTransition", "motionInterpolator", "staggered", "from", "transitionFlags"
      };
      String NAME = "Transitions";
      String S_AUTO_TRANSITION = "autoTransition";
      String S_DURATION = "duration";
      String S_FROM = "from";
      String S_INTERPOLATOR = "motionInterpolator";
      String S_PATH_MOTION_ARC = "pathMotionArc";
      String S_STAGGERED = "staggered";
      String S_TO = "to";
      String S_TRANSITION_FLAGS = "transitionFlags";
      int TYPE_AUTO_TRANSITION = 704;
      int TYPE_DURATION = 700;
      int TYPE_FROM = 701;
      int TYPE_INTERPOLATOR = 705;
      int TYPE_PATH_MOTION_ARC = 509;
      int TYPE_STAGGERED = 706;
      int TYPE_TO = 702;
      int TYPE_TRANSITION_FLAGS = 707;
   }

   public interface TriggerType {
      String CROSS = "CROSS";
      String[] KEY_WORDS = new String[]{
         "viewTransitionOnCross",
         "viewTransitionOnPositiveCross",
         "viewTransitionOnNegativeCross",
         "postLayout",
         "triggerSlack",
         "triggerCollisionView",
         "triggerCollisionId",
         "triggerID",
         "positiveCross",
         "negativeCross",
         "triggerReceiver",
         "CROSS"
      };
      String NAME = "KeyTrigger";
      String NEGATIVE_CROSS = "negativeCross";
      String POSITIVE_CROSS = "positiveCross";
      String POST_LAYOUT = "postLayout";
      String TRIGGER_COLLISION_ID = "triggerCollisionId";
      String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
      String TRIGGER_ID = "triggerID";
      String TRIGGER_RECEIVER = "triggerReceiver";
      String TRIGGER_SLACK = "triggerSlack";
      int TYPE_CROSS = 312;
      int TYPE_NEGATIVE_CROSS = 310;
      int TYPE_POSITIVE_CROSS = 309;
      int TYPE_POST_LAYOUT = 304;
      int TYPE_TRIGGER_COLLISION_ID = 307;
      int TYPE_TRIGGER_COLLISION_VIEW = 306;
      int TYPE_TRIGGER_ID = 308;
      int TYPE_TRIGGER_RECEIVER = 311;
      int TYPE_TRIGGER_SLACK = 305;
      int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
      int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
      int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
      String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
      String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
      String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
   }
}
