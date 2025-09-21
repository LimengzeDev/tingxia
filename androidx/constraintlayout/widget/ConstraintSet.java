package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class ConstraintSet {
   private static final int ALPHA = 43;
   private static final int ANIMATE_CIRCLE_ANGLE_TO = 82;
   private static final int ANIMATE_RELATIVE_TO = 64;
   private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
   private static final int BARRIER_DIRECTION = 72;
   private static final int BARRIER_MARGIN = 73;
   private static final int BARRIER_TYPE = 1;
   public static final int BASELINE = 5;
   private static final int BASELINE_MARGIN = 93;
   private static final int BASELINE_TO_BASELINE = 1;
   private static final int BASELINE_TO_BOTTOM = 92;
   private static final int BASELINE_TO_TOP = 91;
   public static final int BOTTOM = 4;
   private static final int BOTTOM_MARGIN = 2;
   private static final int BOTTOM_TO_BOTTOM = 3;
   private static final int BOTTOM_TO_TOP = 4;
   public static final int CHAIN_PACKED = 2;
   public static final int CHAIN_SPREAD = 0;
   public static final int CHAIN_SPREAD_INSIDE = 1;
   private static final int CHAIN_USE_RTL = 71;
   private static final int CIRCLE = 61;
   private static final int CIRCLE_ANGLE = 63;
   private static final int CIRCLE_RADIUS = 62;
   public static final int CIRCLE_REFERENCE = 8;
   private static final int CONSTRAINED_HEIGHT = 81;
   private static final int CONSTRAINED_WIDTH = 80;
   private static final int CONSTRAINT_REFERENCED_IDS = 74;
   private static final int CONSTRAINT_TAG = 77;
   private static final boolean DEBUG = false;
   private static final int DIMENSION_RATIO = 5;
   private static final int DRAW_PATH = 66;
   private static final int EDITOR_ABSOLUTE_X = 6;
   private static final int EDITOR_ABSOLUTE_Y = 7;
   private static final int ELEVATION = 44;
   public static final int END = 7;
   private static final int END_MARGIN = 8;
   private static final int END_TO_END = 9;
   private static final int END_TO_START = 10;
   private static final String ERROR_MESSAGE = "XML parser error must be within a Constraint ";
   public static final int GONE = 8;
   private static final int GONE_BASELINE_MARGIN = 94;
   private static final int GONE_BOTTOM_MARGIN = 11;
   private static final int GONE_END_MARGIN = 12;
   private static final int GONE_LEFT_MARGIN = 13;
   private static final int GONE_RIGHT_MARGIN = 14;
   private static final int GONE_START_MARGIN = 15;
   private static final int GONE_TOP_MARGIN = 16;
   private static final int GUIDELINE_USE_RTL = 99;
   private static final int GUIDE_BEGIN = 17;
   private static final int GUIDE_END = 18;
   private static final int GUIDE_PERCENT = 19;
   private static final int HEIGHT_DEFAULT = 55;
   private static final int HEIGHT_MAX = 57;
   private static final int HEIGHT_MIN = 59;
   private static final int HEIGHT_PERCENT = 70;
   public static final int HORIZONTAL = 0;
   private static final int HORIZONTAL_BIAS = 20;
   public static final int HORIZONTAL_GUIDELINE = 0;
   private static final int HORIZONTAL_STYLE = 41;
   private static final int HORIZONTAL_WEIGHT = 39;
   private static final int INTERNAL_MATCH_CONSTRAINT = -3;
   private static final int INTERNAL_MATCH_PARENT = -1;
   private static final int INTERNAL_WRAP_CONTENT = -2;
   private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
   public static final int INVISIBLE = 4;
   private static final String KEY_PERCENT_PARENT = "parent";
   private static final String KEY_RATIO = "ratio";
   private static final String KEY_WEIGHT = "weight";
   private static final int LAYOUT_CONSTRAINT_HEIGHT = 96;
   private static final int LAYOUT_CONSTRAINT_WIDTH = 95;
   private static final int LAYOUT_HEIGHT = 21;
   private static final int LAYOUT_VISIBILITY = 22;
   private static final int LAYOUT_WIDTH = 23;
   private static final int LAYOUT_WRAP_BEHAVIOR = 97;
   public static final int LEFT = 1;
   private static final int LEFT_MARGIN = 24;
   private static final int LEFT_TO_LEFT = 25;
   private static final int LEFT_TO_RIGHT = 26;
   public static final int MATCH_CONSTRAINT = 0;
   public static final int MATCH_CONSTRAINT_PERCENT = 2;
   public static final int MATCH_CONSTRAINT_SPREAD = 0;
   public static final int MATCH_CONSTRAINT_WRAP = 1;
   private static final int MOTION_STAGGER = 79;
   private static final int MOTION_TARGET = 98;
   private static final int ORIENTATION = 27;
   public static final int PARENT_ID = 0;
   private static final int PATH_MOTION_ARC = 76;
   private static final int PROGRESS = 68;
   private static final int QUANTIZE_MOTION_INTERPOLATOR = 86;
   private static final int QUANTIZE_MOTION_INTERPOLATOR_ID = 89;
   private static final int QUANTIZE_MOTION_INTERPOLATOR_STR = 90;
   private static final int QUANTIZE_MOTION_INTERPOLATOR_TYPE = 88;
   private static final int QUANTIZE_MOTION_PHASE = 85;
   private static final int QUANTIZE_MOTION_STEPS = 84;
   public static final int RIGHT = 2;
   private static final int RIGHT_MARGIN = 28;
   private static final int RIGHT_TO_LEFT = 29;
   private static final int RIGHT_TO_RIGHT = 30;
   public static final int ROTATE_LEFT_OF_PORTRATE = 4;
   public static final int ROTATE_NONE = 0;
   public static final int ROTATE_PORTRATE_OF_LEFT = 2;
   public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
   public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
   private static final int ROTATION = 60;
   private static final int ROTATION_X = 45;
   private static final int ROTATION_Y = 46;
   private static final int SCALE_X = 47;
   private static final int SCALE_Y = 48;
   public static final int START = 6;
   private static final int START_MARGIN = 31;
   private static final int START_TO_END = 32;
   private static final int START_TO_START = 33;
   private static final String TAG = "ConstraintSet";
   public static final int TOP = 3;
   private static final int TOP_MARGIN = 34;
   private static final int TOP_TO_BOTTOM = 35;
   private static final int TOP_TO_TOP = 36;
   private static final int TRANSFORM_PIVOT_TARGET = 83;
   private static final int TRANSFORM_PIVOT_X = 49;
   private static final int TRANSFORM_PIVOT_Y = 50;
   private static final int TRANSITION_EASING = 65;
   private static final int TRANSITION_PATH_ROTATE = 67;
   private static final int TRANSLATION_X = 51;
   private static final int TRANSLATION_Y = 52;
   private static final int TRANSLATION_Z = 53;
   public static final int UNSET = -1;
   private static final int UNUSED = 87;
   public static final int VERTICAL = 1;
   private static final int VERTICAL_BIAS = 37;
   public static final int VERTICAL_GUIDELINE = 1;
   private static final int VERTICAL_STYLE = 42;
   private static final int VERTICAL_WEIGHT = 40;
   private static final int VIEW_ID = 38;
   private static final int[] VISIBILITY_FLAGS = new int[]{0, 4, 8};
   private static final int VISIBILITY_MODE = 78;
   public static final int VISIBILITY_MODE_IGNORE = 1;
   public static final int VISIBILITY_MODE_NORMAL = 0;
   public static final int VISIBLE = 0;
   private static final int WIDTH_DEFAULT = 54;
   private static final int WIDTH_MAX = 56;
   private static final int WIDTH_MIN = 58;
   private static final int WIDTH_PERCENT = 69;
   public static final int WRAP_CONTENT = -2;
   private static SparseIntArray mapToConstant = new SparseIntArray();
   private static SparseIntArray overrideMapToConstant = new SparseIntArray();
   public String derivedState = "";
   private HashMap<Integer, ConstraintSet.Constraint> mConstraints;
   private boolean mForceId;
   public String mIdString;
   public int mRotate = 0;
   private HashMap<String, ConstraintAttribute> mSavedAttributes = new HashMap<>();
   private boolean mValidate;

   static {
      mapToConstant.append(R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
      mapToConstant.append(R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
      mapToConstant.append(R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
      mapToConstant.append(R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
      mapToConstant.append(R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
      mapToConstant.append(R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
      mapToConstant.append(R.styleable.Constraint_layout_editor_absoluteX, 6);
      mapToConstant.append(R.styleable.Constraint_layout_editor_absoluteY, 7);
      mapToConstant.append(R.styleable.Constraint_layout_constraintGuide_begin, 17);
      mapToConstant.append(R.styleable.Constraint_layout_constraintGuide_end, 18);
      mapToConstant.append(R.styleable.Constraint_layout_constraintGuide_percent, 19);
      mapToConstant.append(R.styleable.Constraint_guidelineUseRtl, 99);
      mapToConstant.append(R.styleable.Constraint_android_orientation, 27);
      mapToConstant.append(R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
      mapToConstant.append(R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
      mapToConstant.append(R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
      mapToConstant.append(R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
      mapToConstant.append(R.styleable.Constraint_layout_goneMarginLeft, 13);
      mapToConstant.append(R.styleable.Constraint_layout_goneMarginTop, 16);
      mapToConstant.append(R.styleable.Constraint_layout_goneMarginRight, 14);
      mapToConstant.append(R.styleable.Constraint_layout_goneMarginBottom, 11);
      mapToConstant.append(R.styleable.Constraint_layout_goneMarginStart, 15);
      mapToConstant.append(R.styleable.Constraint_layout_goneMarginEnd, 12);
      mapToConstant.append(R.styleable.Constraint_layout_constraintVertical_weight, 40);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
      mapToConstant.append(R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
      mapToConstant.append(R.styleable.Constraint_layout_constraintVertical_bias, 37);
      mapToConstant.append(R.styleable.Constraint_layout_constraintDimensionRatio, 5);
      mapToConstant.append(R.styleable.Constraint_layout_constraintLeft_creator, 87);
      mapToConstant.append(R.styleable.Constraint_layout_constraintTop_creator, 87);
      mapToConstant.append(R.styleable.Constraint_layout_constraintRight_creator, 87);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBottom_creator, 87);
      mapToConstant.append(R.styleable.Constraint_layout_constraintBaseline_creator, 87);
      mapToConstant.append(R.styleable.Constraint_android_layout_marginLeft, 24);
      mapToConstant.append(R.styleable.Constraint_android_layout_marginRight, 28);
      mapToConstant.append(R.styleable.Constraint_android_layout_marginStart, 31);
      mapToConstant.append(R.styleable.Constraint_android_layout_marginEnd, 8);
      mapToConstant.append(R.styleable.Constraint_android_layout_marginTop, 34);
      mapToConstant.append(R.styleable.Constraint_android_layout_marginBottom, 2);
      mapToConstant.append(R.styleable.Constraint_android_layout_width, 23);
      mapToConstant.append(R.styleable.Constraint_android_layout_height, 21);
      mapToConstant.append(R.styleable.Constraint_layout_constraintWidth, 95);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHeight, 96);
      mapToConstant.append(R.styleable.Constraint_android_visibility, 22);
      mapToConstant.append(R.styleable.Constraint_android_alpha, 43);
      mapToConstant.append(R.styleable.Constraint_android_elevation, 44);
      mapToConstant.append(R.styleable.Constraint_android_rotationX, 45);
      mapToConstant.append(R.styleable.Constraint_android_rotationY, 46);
      mapToConstant.append(R.styleable.Constraint_android_rotation, 60);
      mapToConstant.append(R.styleable.Constraint_android_scaleX, 47);
      mapToConstant.append(R.styleable.Constraint_android_scaleY, 48);
      mapToConstant.append(R.styleable.Constraint_android_transformPivotX, 49);
      mapToConstant.append(R.styleable.Constraint_android_transformPivotY, 50);
      mapToConstant.append(R.styleable.Constraint_android_translationX, 51);
      mapToConstant.append(R.styleable.Constraint_android_translationY, 52);
      mapToConstant.append(R.styleable.Constraint_android_translationZ, 53);
      mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_default, 54);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_default, 55);
      mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_max, 56);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_max, 57);
      mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_min, 58);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_min, 59);
      mapToConstant.append(R.styleable.Constraint_layout_constraintCircle, 61);
      mapToConstant.append(R.styleable.Constraint_layout_constraintCircleRadius, 62);
      mapToConstant.append(R.styleable.Constraint_layout_constraintCircleAngle, 63);
      mapToConstant.append(R.styleable.Constraint_animateRelativeTo, 64);
      mapToConstant.append(R.styleable.Constraint_transitionEasing, 65);
      mapToConstant.append(R.styleable.Constraint_drawPath, 66);
      mapToConstant.append(R.styleable.Constraint_transitionPathRotate, 67);
      mapToConstant.append(R.styleable.Constraint_motionStagger, 79);
      mapToConstant.append(R.styleable.Constraint_android_id, 38);
      mapToConstant.append(R.styleable.Constraint_motionProgress, 68);
      mapToConstant.append(R.styleable.Constraint_layout_constraintWidth_percent, 69);
      mapToConstant.append(R.styleable.Constraint_layout_constraintHeight_percent, 70);
      mapToConstant.append(R.styleable.Constraint_layout_wrapBehaviorInParent, 97);
      mapToConstant.append(R.styleable.Constraint_chainUseRtl, 71);
      mapToConstant.append(R.styleable.Constraint_barrierDirection, 72);
      mapToConstant.append(R.styleable.Constraint_barrierMargin, 73);
      mapToConstant.append(R.styleable.Constraint_constraint_referenced_ids, 74);
      mapToConstant.append(R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
      mapToConstant.append(R.styleable.Constraint_pathMotionArc, 76);
      mapToConstant.append(R.styleable.Constraint_layout_constraintTag, 77);
      mapToConstant.append(R.styleable.Constraint_visibilityMode, 78);
      mapToConstant.append(R.styleable.Constraint_layout_constrainedWidth, 80);
      mapToConstant.append(R.styleable.Constraint_layout_constrainedHeight, 81);
      mapToConstant.append(R.styleable.Constraint_polarRelativeTo, 82);
      mapToConstant.append(R.styleable.Constraint_transformPivotTarget, 83);
      mapToConstant.append(R.styleable.Constraint_quantizeMotionSteps, 84);
      mapToConstant.append(R.styleable.Constraint_quantizeMotionPhase, 85);
      mapToConstant.append(R.styleable.Constraint_quantizeMotionInterpolator, 86);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 6);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 7);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_orientation, 27);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginLeft, 13);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginTop, 16);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginRight, 14);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginBottom, 11);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginStart, 15);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_goneMarginEnd, 12);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintTop_creator, 87);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintRight_creator, 87);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginLeft, 24);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginRight, 28);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginStart, 31);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginEnd, 8);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginTop, 34);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_marginBottom, 2);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_width, 23);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_layout_height, 21);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth, 95);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight, 96);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_visibility, 22);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_alpha, 43);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_elevation, 44);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_rotationX, 45);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_rotationY, 46);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_rotation, 60);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_scaleX, 47);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_scaleY, 48);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_transformPivotX, 49);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_transformPivotY, 50);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_translationX, 51);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_translationY, 52);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_translationZ, 53);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_default, 54);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_default, 55);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_max, 56);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_max, 57);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_min, 58);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_min, 59);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_animateRelativeTo, 64);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_transitionEasing, 65);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_drawPath, 66);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_transitionPathRotate, 67);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_motionStagger, 79);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_android_id, 38);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_motionTarget, 98);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_motionProgress, 68);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_chainUseRtl, 71);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_barrierDirection, 72);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_barrierMargin, 73);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_constraint_referenced_ids, 74);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_pathMotionArc, 76);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constraintTag, 77);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_visibilityMode, 78);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constrainedWidth, 80);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_constrainedHeight, 81);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_polarRelativeTo, 82);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_transformPivotTarget, 83);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_quantizeMotionSteps, 84);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_quantizeMotionPhase, 85);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
      overrideMapToConstant.append(R.styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
   }

   public ConstraintSet() {
      this.mForceId = true;
      this.mConstraints = new HashMap<>();
   }

   private void addAttributes(ConstraintAttribute.AttributeType var1, String... var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         if (this.mSavedAttributes.containsKey(var2[var3])) {
            ConstraintAttribute var4 = this.mSavedAttributes.get(var2[var3]);
            if (var4 != null && var4.getType() != var1) {
               StringBuilder var5 = new StringBuilder();
               var5.append("ConstraintAttribute is already a ");
               var5.append(var4.getType().name());
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            ConstraintAttribute var6 = new ConstraintAttribute(var2[var3], var1);
            this.mSavedAttributes.put(var2[var3], var6);
         }
      }
   }

   public static ConstraintSet.Constraint buildDelta(Context var0, XmlPullParser var1) {
      AttributeSet var2 = Xml.asAttributeSet(var1);
      ConstraintSet.Constraint var3 = new ConstraintSet.Constraint();
      TypedArray var4 = var0.obtainStyledAttributes(var2, R.styleable.ConstraintOverride);
      populateOverride(var0, var3, var4);
      var4.recycle();
      return var3;
   }

   private int[] convertReferenceString(View var1, String var2) {
      String[] var7 = var2.split(",");
      Context var8 = var1.getContext();
      int[] var13 = new int[var7.length];
      int var6 = 0;

      int var5;
      for (var5 = 0; var6 < var7.length; var5++) {
         String var9 = var7[var6].trim();

         int var4;
         try {
            var4 = R.id.class.getField(var9).getInt(null);
         } catch (Exception var11) {
            var4 = 0;
         }

         int var3 = var4;
         if (var4 == 0) {
            var3 = var8.getResources().getIdentifier(var9, "id", var8.getPackageName());
         }

         var4 = var3;
         if (var3 == 0) {
            var4 = var3;
            if (var1.isInEditMode()) {
               var4 = var3;
               if (var1.getParent() instanceof ConstraintLayout) {
                  var9 = (String)((ConstraintLayout)var1.getParent()).getDesignInformation(0, var9);
                  var4 = var3;
                  if (var9 != null) {
                     var4 = var3;
                     if (var9 instanceof Integer) {
                        var4 = (Integer)var9;
                     }
                  }
               }
            }
         }

         var13[var5] = var4;
         var6++;
      }

      int[] var12 = var13;
      if (var5 != var7.length) {
         var12 = Arrays.copyOf(var13, var5);
      }

      return var12;
   }

   private void createHorizontalChain(int var1, int var2, int var3, int var4, int[] var5, float[] var6, int var7, int var8, int var9) {
      if (var5.length >= 2) {
         if (var6 != null && var6.length != var5.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
         } else {
            if (var6 != null) {
               this.get(var5[0]).layout.horizontalWeight = var6[0];
            }

            this.get(var5[0]).layout.horizontalChainStyle = var7;
            this.connect(var5[0], var8, var1, var2, -1);

            for (int var10 = 1; var10 < var5.length; var10++) {
               var2 = var5[var10];
               var2 = var5[var10];
               var7 = var10 - 1;
               this.connect(var2, var8, var5[var7], var9, -1);
               this.connect(var5[var7], var9, var5[var10], var8, -1);
               if (var6 != null) {
                  this.get(var5[var10]).layout.horizontalWeight = var6[var10];
               }
            }

            this.connect(var5[var5.length - 1], var9, var3, var4, -1);
         }
      } else {
         throw new IllegalArgumentException("must have 2 or more widgets in a chain");
      }
   }

   private ConstraintSet.Constraint fillFromAttributeList(Context var1, AttributeSet var2, boolean var3) {
      ConstraintSet.Constraint var5 = new ConstraintSet.Constraint();
      int[] var4;
      if (var3) {
         var4 = R.styleable.ConstraintOverride;
      } else {
         var4 = R.styleable.Constraint;
      }

      TypedArray var6 = var1.obtainStyledAttributes(var2, var4);
      this.populateConstraint(var1, var5, var6, var3);
      var6.recycle();
      return var5;
   }

   private ConstraintSet.Constraint get(int var1) {
      if (!this.mConstraints.containsKey(var1)) {
         this.mConstraints.put(var1, new ConstraintSet.Constraint());
      }

      return this.mConstraints.get(var1);
   }

   static String getDebugName(int var0) {
      for (Field var4 : ConstraintSet.class.getDeclaredFields()) {
         if (var4.getName().contains("_") && var4.getType() == int.class && Modifier.isStatic(var4.getModifiers()) && Modifier.isFinal(var4.getModifiers())) {
            try {
               if (var4.getInt(null) == var0) {
                  return var4.getName();
               }
            } catch (IllegalAccessException var5) {
               var5.printStackTrace();
            }
         }
      }

      return "UNKNOWN";
   }

   static String getLine(Context var0, int var1, XmlPullParser var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(".(");
      var3.append(Debug.getName(var0, var1));
      var3.append(".xml:");
      var3.append(var2.getLineNumber());
      var3.append(") \"");
      var3.append(var2.getName());
      var3.append("\"");
      return var3.toString();
   }

   private static int lookupID(TypedArray var0, int var1, int var2) {
      int var3 = var0.getResourceId(var1, var2);
      var2 = var3;
      if (var3 == -1) {
         var2 = var0.getInt(var1, -1);
      }

      return var2;
   }

   static void parseDimensionConstraints(Object var0, TypedArray var1, int var2, int var3) {
      if (var0 != null) {
         int var5 = var1.peekValue(var2).type;
         if (var5 == 3) {
            parseDimensionConstraintsString(var0, var1.getString(var2), var3);
         } else {
            byte var4 = -2;
            boolean var6 = false;
            if (var5 != 5) {
               var2 = var1.getInt(var2, 0);
               if (var2 != -4) {
                  if (var2 == -3 || var2 != -2 && var2 != -1) {
                     var2 = 0;
                  }
               } else {
                  var6 = true;
                  var2 = var4;
               }
            } else {
               var2 = var1.getDimensionPixelSize(var2, 0);
            }

            if (var0 instanceof ConstraintLayout.LayoutParams) {
               var0 = var0;
               if (var3 == 0) {
                  var0.width = var2;
                  var0.constrainedWidth = var6;
               } else {
                  var0.height = var2;
                  var0.constrainedHeight = var6;
               }
            } else if (var0 instanceof ConstraintSet.Layout) {
               ConstraintSet.Layout var8 = (ConstraintSet.Layout)var0;
               if (var3 == 0) {
                  var8.mWidth = var2;
                  var8.constrainedWidth = var6;
               } else {
                  var8.mHeight = var2;
                  var8.constrainedHeight = var6;
               }
            } else if (var0 instanceof ConstraintSet.Constraint.Delta) {
               ConstraintSet.Constraint.Delta var9 = (ConstraintSet.Constraint.Delta)var0;
               if (var3 == 0) {
                  var9.add(23, var2);
                  var9.add(80, var6);
               } else {
                  var9.add(21, var2);
                  var9.add(81, var6);
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static void parseDimensionConstraintsString(Object var0, String var1, int var2) {
      if (var1 != null) {
         int var5 = var1.indexOf(61);
         int var4 = var1.length();
         if (var5 > 0 && var5 < var4 - 1) {
            String var6 = var1.substring(0, var5);
            var1 = var1.substring(var5 + 1);
            if (var1.length() > 0) {
               var6 = var6.trim();
               var1 = var1.trim();
               if ("ratio".equalsIgnoreCase(var6)) {
                  if (var0 instanceof ConstraintLayout.LayoutParams) {
                     var0 = (ConstraintLayout.LayoutParams)var0;
                     if (var2 == 0) {
                        var0.width = 0;
                     } else {
                        var0.height = 0;
                     }

                     parseDimensionRatioString(var0, var1);
                  } else if (var0 instanceof ConstraintSet.Layout) {
                     ((ConstraintSet.Layout)var0).dimensionRatio = var1;
                  } else if (var0 instanceof ConstraintSet.Constraint.Delta) {
                     var0.add(5, var1);
                  }
               } else if ("weight".equalsIgnoreCase(var6)) {
                  float var3;
                  label220: {
                     try {
                        var3 = Float.parseFloat(var1);
                        if (var0 instanceof ConstraintLayout.LayoutParams) {
                           var0 = (ConstraintLayout.LayoutParams)var0;
                           break label220;
                        }
                     } catch (NumberFormatException var15) {
                        boolean var10001 = false;
                        return;
                     }

                     label221: {
                        try {
                           if (var0 instanceof ConstraintSet.Layout) {
                              var0 = (ConstraintSet.Layout)var0;
                              break label221;
                           }
                        } catch (NumberFormatException var14) {
                           boolean var36 = false;
                           return;
                        }

                        try {
                           if (!(var0 instanceof ConstraintSet.Constraint.Delta)) {
                              return;
                           }

                           var0 = var0;
                        } catch (NumberFormatException var13) {
                           boolean var37 = false;
                           return;
                        }

                        if (var2 == 0) {
                           try {
                              var0.add(23, 0);
                              var0.add(39, var3);
                           } catch (NumberFormatException var11) {
                              boolean var38 = false;
                           }

                           return;
                        } else {
                           try {
                              var0.add(21, 0);
                              var0.add(40, var3);
                           } catch (NumberFormatException var12) {
                              boolean var39 = false;
                           }

                           return;
                        }
                     }

                     if (var2 == 0) {
                        try {
                           var0.mWidth = 0;
                           var0.horizontalWeight = var3;
                        } catch (NumberFormatException var9) {
                           boolean var40 = false;
                        }

                        return;
                     } else {
                        try {
                           var0.mHeight = 0;
                           var0.verticalWeight = var3;
                        } catch (NumberFormatException var10) {
                           boolean var41 = false;
                        }

                        return;
                     }
                  }

                  if (var2 == 0) {
                     try {
                        var0.width = 0;
                        var0.horizontalWeight = var3;
                     } catch (NumberFormatException var7) {
                        boolean var42 = false;
                     }
                  } else {
                     try {
                        var0.height = 0;
                        var0.verticalWeight = var3;
                     } catch (NumberFormatException var8) {
                        boolean var43 = false;
                     }
                  }
               } else if ("parent".equalsIgnoreCase(var6)) {
                  float var34;
                  label222: {
                     try {
                        var34 = Math.max(0.0F, Math.min(1.0F, Float.parseFloat(var1)));
                        if (var0 instanceof ConstraintLayout.LayoutParams) {
                           var0 = (ConstraintLayout.LayoutParams)var0;
                           break label222;
                        }
                     } catch (NumberFormatException var24) {
                        boolean var44 = false;
                        return;
                     }

                     label223: {
                        try {
                           if (var0 instanceof ConstraintSet.Layout) {
                              var0 = (ConstraintSet.Layout)var0;
                              break label223;
                           }
                        } catch (NumberFormatException var23) {
                           boolean var45 = false;
                           return;
                        }

                        try {
                           if (!(var0 instanceof ConstraintSet.Constraint.Delta)) {
                              return;
                           }

                           var0 = var0;
                        } catch (NumberFormatException var22) {
                           boolean var46 = false;
                           return;
                        }

                        if (var2 == 0) {
                           try {
                              var0.add(23, 0);
                              var0.add(54, 2);
                           } catch (NumberFormatException var20) {
                              boolean var47 = false;
                           }

                           return;
                        } else {
                           try {
                              var0.add(21, 0);
                              var0.add(55, 2);
                           } catch (NumberFormatException var21) {
                              boolean var48 = false;
                           }

                           return;
                        }
                     }

                     if (var2 == 0) {
                        try {
                           var0.mWidth = 0;
                           var0.widthPercent = var34;
                           var0.widthDefault = 2;
                        } catch (NumberFormatException var18) {
                           boolean var49 = false;
                        }

                        return;
                     } else {
                        try {
                           var0.mHeight = 0;
                           var0.heightPercent = var34;
                           var0.heightDefault = 2;
                        } catch (NumberFormatException var19) {
                           boolean var50 = false;
                        }

                        return;
                     }
                  }

                  if (var2 == 0) {
                     try {
                        var0.width = 0;
                        var0.matchConstraintPercentWidth = var34;
                        var0.matchConstraintDefaultWidth = 2;
                     } catch (NumberFormatException var16) {
                        boolean var51 = false;
                     }
                  } else {
                     try {
                        var0.height = 0;
                        var0.matchConstraintPercentHeight = var34;
                        var0.matchConstraintDefaultHeight = 2;
                     } catch (NumberFormatException var17) {
                        boolean var52 = false;
                     }
                  }
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static void parseDimensionRatioString(ConstraintLayout.LayoutParams var0, String var1) {
      float var2;
      int var8;
      float var3 = Float.NaN;
      int var7 = -1;
      var2 = var3;
      var8 = var7;
      label73:
      if (var1 != null) {
         int var10 = var1.length();
         int var11 = var1.indexOf(44);
         byte var9 = 0;
         byte var6 = (byte)var7;
         var8 = var9;
         if (var11 > 0) {
            var6 = (byte)var7;
            var8 = var9;
            if (var11 < var10 - 1) {
               String var12 = var1.substring(0, var11);
               if (var12.equalsIgnoreCase("W")) {
                  var6 = 0;
               } else {
                  var6 = (byte)var7;
                  if (var12.equalsIgnoreCase("H")) {
                     var6 = 1;
                  }
               }

               var8 = var11 + 1;
            }
         }

         var7 = var1.indexOf(58);
         label69:
         if (var7 >= 0 && var7 < var10 - 1) {
            String var21 = var1.substring(var8, var7);
            String var13 = var1.substring(var7 + 1);
            var2 = var3;
            var8 = var6;
            if (var21.length() <= 0) {
               break label73;
            }

            var2 = var3;
            var8 = var6;
            if (var13.length() <= 0) {
               break label73;
            }

            float var4;
            float var5;
            try {
               var5 = Float.parseFloat(var21);
               var4 = Float.parseFloat(var13);
            } catch (NumberFormatException var16) {
               boolean var22 = false;
               break label69;
            }

            var2 = var3;
            var8 = var6;
            if (!(var5 > 0.0F)) {
               break label73;
            }

            var2 = var3;
            var8 = var6;
            if (!(var4 > 0.0F)) {
               break label73;
            }

            if (var6 == 1) {
               label53: {
                  try {
                     var2 = Math.abs(var4 / var5);
                  } catch (NumberFormatException var14) {
                     boolean var23 = false;
                     break label53;
                  }

                  var8 = var6;
               }
            } else {
               label56: {
                  try {
                     var2 = Math.abs(var5 / var4);
                  } catch (NumberFormatException var15) {
                     boolean var24 = false;
                     break label56;
                  }

                  var8 = var6;
               }
            }
            break label73;
         } else {
            label78: {
               String var20 = var1.substring(var8);
               var2 = var3;
               var8 = var6;
               if (var20.length() <= 0) {
                  break label73;
               }

               try {
                  var2 = Float.parseFloat(var20);
               } catch (NumberFormatException var17) {
                  boolean var10001 = false;
                  break label78;
               }

               var8 = var6;
               break label73;
            }
         }

         var2 = var3;
         var8 = var6;
      }

      var0.dimensionRatio = var1;
      var0.dimensionRatioValue = var2;
      var0.dimensionRatioSide = var8;
   }

   private void populateConstraint(Context var1, ConstraintSet.Constraint var2, TypedArray var3, boolean var4) {
      if (var4) {
         populateOverride(var1, var2, var3);
      } else {
         int var6 = var3.getIndexCount();

         for (int var5 = 0; var5 < var6; var5++) {
            int var7 = var3.getIndex(var5);
            if (var7 != R.styleable.Constraint_android_id
               && R.styleable.Constraint_android_layout_marginStart != var7
               && R.styleable.Constraint_android_layout_marginEnd != var7) {
               var2.motion.mApply = true;
               var2.layout.mApply = true;
               var2.propertySet.mApply = true;
               var2.transform.mApply = true;
            }

            switch (mapToConstant.get(var7)) {
               case 1:
                  var2.layout.baselineToBaseline = lookupID(var3, var7, var2.layout.baselineToBaseline);
                  break;
               case 2:
                  var2.layout.bottomMargin = var3.getDimensionPixelSize(var7, var2.layout.bottomMargin);
                  break;
               case 3:
                  var2.layout.bottomToBottom = lookupID(var3, var7, var2.layout.bottomToBottom);
                  break;
               case 4:
                  var2.layout.bottomToTop = lookupID(var3, var7, var2.layout.bottomToTop);
                  break;
               case 5:
                  var2.layout.dimensionRatio = var3.getString(var7);
                  break;
               case 6:
                  var2.layout.editorAbsoluteX = var3.getDimensionPixelOffset(var7, var2.layout.editorAbsoluteX);
                  break;
               case 7:
                  var2.layout.editorAbsoluteY = var3.getDimensionPixelOffset(var7, var2.layout.editorAbsoluteY);
                  break;
               case 8:
                  if (VERSION.SDK_INT >= 17) {
                     var2.layout.endMargin = var3.getDimensionPixelSize(var7, var2.layout.endMargin);
                  }
                  break;
               case 9:
                  var2.layout.endToEnd = lookupID(var3, var7, var2.layout.endToEnd);
                  break;
               case 10:
                  var2.layout.endToStart = lookupID(var3, var7, var2.layout.endToStart);
                  break;
               case 11:
                  var2.layout.goneBottomMargin = var3.getDimensionPixelSize(var7, var2.layout.goneBottomMargin);
                  break;
               case 12:
                  var2.layout.goneEndMargin = var3.getDimensionPixelSize(var7, var2.layout.goneEndMargin);
                  break;
               case 13:
                  var2.layout.goneLeftMargin = var3.getDimensionPixelSize(var7, var2.layout.goneLeftMargin);
                  break;
               case 14:
                  var2.layout.goneRightMargin = var3.getDimensionPixelSize(var7, var2.layout.goneRightMargin);
                  break;
               case 15:
                  var2.layout.goneStartMargin = var3.getDimensionPixelSize(var7, var2.layout.goneStartMargin);
                  break;
               case 16:
                  var2.layout.goneTopMargin = var3.getDimensionPixelSize(var7, var2.layout.goneTopMargin);
                  break;
               case 17:
                  var2.layout.guideBegin = var3.getDimensionPixelOffset(var7, var2.layout.guideBegin);
                  break;
               case 18:
                  var2.layout.guideEnd = var3.getDimensionPixelOffset(var7, var2.layout.guideEnd);
                  break;
               case 19:
                  var2.layout.guidePercent = var3.getFloat(var7, var2.layout.guidePercent);
                  break;
               case 20:
                  var2.layout.horizontalBias = var3.getFloat(var7, var2.layout.horizontalBias);
                  break;
               case 21:
                  var2.layout.mHeight = var3.getLayoutDimension(var7, var2.layout.mHeight);
                  break;
               case 22:
                  var2.propertySet.visibility = var3.getInt(var7, var2.propertySet.visibility);
                  var2.propertySet.visibility = VISIBILITY_FLAGS[var2.propertySet.visibility];
                  break;
               case 23:
                  var2.layout.mWidth = var3.getLayoutDimension(var7, var2.layout.mWidth);
                  break;
               case 24:
                  var2.layout.leftMargin = var3.getDimensionPixelSize(var7, var2.layout.leftMargin);
                  break;
               case 25:
                  var2.layout.leftToLeft = lookupID(var3, var7, var2.layout.leftToLeft);
                  break;
               case 26:
                  var2.layout.leftToRight = lookupID(var3, var7, var2.layout.leftToRight);
                  break;
               case 27:
                  var2.layout.orientation = var3.getInt(var7, var2.layout.orientation);
                  break;
               case 28:
                  var2.layout.rightMargin = var3.getDimensionPixelSize(var7, var2.layout.rightMargin);
                  break;
               case 29:
                  var2.layout.rightToLeft = lookupID(var3, var7, var2.layout.rightToLeft);
                  break;
               case 30:
                  var2.layout.rightToRight = lookupID(var3, var7, var2.layout.rightToRight);
                  break;
               case 31:
                  if (VERSION.SDK_INT >= 17) {
                     var2.layout.startMargin = var3.getDimensionPixelSize(var7, var2.layout.startMargin);
                  }
                  break;
               case 32:
                  var2.layout.startToEnd = lookupID(var3, var7, var2.layout.startToEnd);
                  break;
               case 33:
                  var2.layout.startToStart = lookupID(var3, var7, var2.layout.startToStart);
                  break;
               case 34:
                  var2.layout.topMargin = var3.getDimensionPixelSize(var7, var2.layout.topMargin);
                  break;
               case 35:
                  var2.layout.topToBottom = lookupID(var3, var7, var2.layout.topToBottom);
                  break;
               case 36:
                  var2.layout.topToTop = lookupID(var3, var7, var2.layout.topToTop);
                  break;
               case 37:
                  var2.layout.verticalBias = var3.getFloat(var7, var2.layout.verticalBias);
                  break;
               case 38:
                  var2.mViewId = var3.getResourceId(var7, var2.mViewId);
                  break;
               case 39:
                  var2.layout.horizontalWeight = var3.getFloat(var7, var2.layout.horizontalWeight);
                  break;
               case 40:
                  var2.layout.verticalWeight = var3.getFloat(var7, var2.layout.verticalWeight);
                  break;
               case 41:
                  var2.layout.horizontalChainStyle = var3.getInt(var7, var2.layout.horizontalChainStyle);
                  break;
               case 42:
                  var2.layout.verticalChainStyle = var3.getInt(var7, var2.layout.verticalChainStyle);
                  break;
               case 43:
                  var2.propertySet.alpha = var3.getFloat(var7, var2.propertySet.alpha);
                  break;
               case 44:
                  if (VERSION.SDK_INT >= 21) {
                     var2.transform.applyElevation = true;
                     var2.transform.elevation = var3.getDimension(var7, var2.transform.elevation);
                  }
                  break;
               case 45:
                  var2.transform.rotationX = var3.getFloat(var7, var2.transform.rotationX);
                  break;
               case 46:
                  var2.transform.rotationY = var3.getFloat(var7, var2.transform.rotationY);
                  break;
               case 47:
                  var2.transform.scaleX = var3.getFloat(var7, var2.transform.scaleX);
                  break;
               case 48:
                  var2.transform.scaleY = var3.getFloat(var7, var2.transform.scaleY);
                  break;
               case 49:
                  var2.transform.transformPivotX = var3.getDimension(var7, var2.transform.transformPivotX);
                  break;
               case 50:
                  var2.transform.transformPivotY = var3.getDimension(var7, var2.transform.transformPivotY);
                  break;
               case 51:
                  var2.transform.translationX = var3.getDimension(var7, var2.transform.translationX);
                  break;
               case 52:
                  var2.transform.translationY = var3.getDimension(var7, var2.transform.translationY);
                  break;
               case 53:
                  if (VERSION.SDK_INT >= 21) {
                     var2.transform.translationZ = var3.getDimension(var7, var2.transform.translationZ);
                  }
                  break;
               case 54:
                  var2.layout.widthDefault = var3.getInt(var7, var2.layout.widthDefault);
                  break;
               case 55:
                  var2.layout.heightDefault = var3.getInt(var7, var2.layout.heightDefault);
                  break;
               case 56:
                  var2.layout.widthMax = var3.getDimensionPixelSize(var7, var2.layout.widthMax);
                  break;
               case 57:
                  var2.layout.heightMax = var3.getDimensionPixelSize(var7, var2.layout.heightMax);
                  break;
               case 58:
                  var2.layout.widthMin = var3.getDimensionPixelSize(var7, var2.layout.widthMin);
                  break;
               case 59:
                  var2.layout.heightMin = var3.getDimensionPixelSize(var7, var2.layout.heightMin);
                  break;
               case 60:
                  var2.transform.rotation = var3.getFloat(var7, var2.transform.rotation);
                  break;
               case 61:
                  var2.layout.circleConstraint = lookupID(var3, var7, var2.layout.circleConstraint);
                  break;
               case 62:
                  var2.layout.circleRadius = var3.getDimensionPixelSize(var7, var2.layout.circleRadius);
                  break;
               case 63:
                  var2.layout.circleAngle = var3.getFloat(var7, var2.layout.circleAngle);
                  break;
               case 64:
                  var2.motion.mAnimateRelativeTo = lookupID(var3, var7, var2.motion.mAnimateRelativeTo);
                  break;
               case 65:
                  if (var3.peekValue(var7).type == 3) {
                     var2.motion.mTransitionEasing = var3.getString(var7);
                  } else {
                     var2.motion.mTransitionEasing = Easing.NAMED_EASING[var3.getInteger(var7, 0)];
                  }
                  break;
               case 66:
                  var2.motion.mDrawPath = var3.getInt(var7, 0);
                  break;
               case 67:
                  var2.motion.mPathRotate = var3.getFloat(var7, var2.motion.mPathRotate);
                  break;
               case 68:
                  var2.propertySet.mProgress = var3.getFloat(var7, var2.propertySet.mProgress);
                  break;
               case 69:
                  var2.layout.widthPercent = var3.getFloat(var7, 1.0F);
                  break;
               case 70:
                  var2.layout.heightPercent = var3.getFloat(var7, 1.0F);
                  break;
               case 71:
                  Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                  break;
               case 72:
                  var2.layout.mBarrierDirection = var3.getInt(var7, var2.layout.mBarrierDirection);
                  break;
               case 73:
                  var2.layout.mBarrierMargin = var3.getDimensionPixelSize(var7, var2.layout.mBarrierMargin);
                  break;
               case 74:
                  var2.layout.mReferenceIdString = var3.getString(var7);
                  break;
               case 75:
                  var2.layout.mBarrierAllowsGoneWidgets = var3.getBoolean(var7, var2.layout.mBarrierAllowsGoneWidgets);
                  break;
               case 76:
                  var2.motion.mPathMotionArc = var3.getInt(var7, var2.motion.mPathMotionArc);
                  break;
               case 77:
                  var2.layout.mConstraintTag = var3.getString(var7);
                  break;
               case 78:
                  var2.propertySet.mVisibilityMode = var3.getInt(var7, var2.propertySet.mVisibilityMode);
                  break;
               case 79:
                  var2.motion.mMotionStagger = var3.getFloat(var7, var2.motion.mMotionStagger);
                  break;
               case 80:
                  var2.layout.constrainedWidth = var3.getBoolean(var7, var2.layout.constrainedWidth);
                  break;
               case 81:
                  var2.layout.constrainedHeight = var3.getBoolean(var7, var2.layout.constrainedHeight);
                  break;
               case 82:
                  var2.motion.mAnimateCircleAngleTo = var3.getInteger(var7, var2.motion.mAnimateCircleAngleTo);
                  break;
               case 83:
                  var2.transform.transformPivotTarget = lookupID(var3, var7, var2.transform.transformPivotTarget);
                  break;
               case 84:
                  var2.motion.mQuantizeMotionSteps = var3.getInteger(var7, var2.motion.mQuantizeMotionSteps);
                  break;
               case 85:
                  var2.motion.mQuantizeMotionPhase = var3.getFloat(var7, var2.motion.mQuantizeMotionPhase);
                  break;
               case 86:
                  TypedValue var10 = var3.peekValue(var7);
                  if (var10.type == 1) {
                     var2.motion.mQuantizeInterpolatorID = var3.getResourceId(var7, -1);
                     if (var2.motion.mQuantizeInterpolatorID != -1) {
                        var2.motion.mQuantizeInterpolatorType = -2;
                     }
                  } else if (var10.type == 3) {
                     var2.motion.mQuantizeInterpolatorString = var3.getString(var7);
                     if (var2.motion.mQuantizeInterpolatorString.indexOf("/") > 0) {
                        var2.motion.mQuantizeInterpolatorID = var3.getResourceId(var7, -1);
                        var2.motion.mQuantizeInterpolatorType = -2;
                     } else {
                        var2.motion.mQuantizeInterpolatorType = -1;
                     }
                  } else {
                     var2.motion.mQuantizeInterpolatorType = var3.getInteger(var7, var2.motion.mQuantizeInterpolatorID);
                  }
                  break;
               case 87:
                  StringBuilder var9 = new StringBuilder();
                  var9.append("unused attribute 0x");
                  var9.append(Integer.toHexString(var7));
                  var9.append("   ");
                  var9.append(mapToConstant.get(var7));
                  Log.w("ConstraintSet", var9.toString());
                  break;
               case 88:
               case 89:
               case 90:
               default:
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Unknown attribute 0x");
                  var8.append(Integer.toHexString(var7));
                  var8.append("   ");
                  var8.append(mapToConstant.get(var7));
                  Log.w("ConstraintSet", var8.toString());
                  break;
               case 91:
                  var2.layout.baselineToTop = lookupID(var3, var7, var2.layout.baselineToTop);
                  break;
               case 92:
                  var2.layout.baselineToBottom = lookupID(var3, var7, var2.layout.baselineToBottom);
                  break;
               case 93:
                  var2.layout.baselineMargin = var3.getDimensionPixelSize(var7, var2.layout.baselineMargin);
                  break;
               case 94:
                  var2.layout.goneBaselineMargin = var3.getDimensionPixelSize(var7, var2.layout.goneBaselineMargin);
                  break;
               case 95:
                  parseDimensionConstraints(var2.layout, var3, var7, 0);
                  break;
               case 96:
                  parseDimensionConstraints(var2.layout, var3, var7, 1);
                  break;
               case 97:
                  var2.layout.mWrapBehavior = var3.getInt(var7, var2.layout.mWrapBehavior);
            }
         }

         if (var2.layout.mReferenceIdString != null) {
            var2.layout.mReferenceIds = null;
         }
      }
   }

   private static void populateOverride(Context var0, ConstraintSet.Constraint var1, TypedArray var2) {
      int var4 = var2.getIndexCount();
      ConstraintSet.Constraint.Delta var7 = new ConstraintSet.Constraint.Delta();
      var1.mDelta = var7;
      var1.motion.mApply = false;
      var1.layout.mApply = false;
      var1.propertySet.mApply = false;
      var1.transform.mApply = false;

      for (int var3 = 0; var3 < var4; var3++) {
         int var5 = var2.getIndex(var3);
         switch (overrideMapToConstant.get(var5)) {
            case 2:
               var7.add(2, var2.getDimensionPixelSize(var5, var1.layout.bottomMargin));
               break;
            case 3:
            case 4:
            case 9:
            case 10:
            case 25:
            case 26:
            case 29:
            case 30:
            case 32:
            case 33:
            case 35:
            case 36:
            case 61:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            default:
               StringBuilder var9 = new StringBuilder();
               var9.append("Unknown attribute 0x");
               var9.append(Integer.toHexString(var5));
               var9.append("   ");
               var9.append(mapToConstant.get(var5));
               Log.w("ConstraintSet", var9.toString());
               break;
            case 5:
               var7.add(5, var2.getString(var5));
               break;
            case 6:
               var7.add(6, var2.getDimensionPixelOffset(var5, var1.layout.editorAbsoluteX));
               break;
            case 7:
               var7.add(7, var2.getDimensionPixelOffset(var5, var1.layout.editorAbsoluteY));
               break;
            case 8:
               if (VERSION.SDK_INT >= 17) {
                  var7.add(8, var2.getDimensionPixelSize(var5, var1.layout.endMargin));
               }
               break;
            case 11:
               var7.add(11, var2.getDimensionPixelSize(var5, var1.layout.goneBottomMargin));
               break;
            case 12:
               var7.add(12, var2.getDimensionPixelSize(var5, var1.layout.goneEndMargin));
               break;
            case 13:
               var7.add(13, var2.getDimensionPixelSize(var5, var1.layout.goneLeftMargin));
               break;
            case 14:
               var7.add(14, var2.getDimensionPixelSize(var5, var1.layout.goneRightMargin));
               break;
            case 15:
               var7.add(15, var2.getDimensionPixelSize(var5, var1.layout.goneStartMargin));
               break;
            case 16:
               var7.add(16, var2.getDimensionPixelSize(var5, var1.layout.goneTopMargin));
               break;
            case 17:
               var7.add(17, var2.getDimensionPixelOffset(var5, var1.layout.guideBegin));
               break;
            case 18:
               var7.add(18, var2.getDimensionPixelOffset(var5, var1.layout.guideEnd));
               break;
            case 19:
               var7.add(19, var2.getFloat(var5, var1.layout.guidePercent));
               break;
            case 20:
               var7.add(20, var2.getFloat(var5, var1.layout.horizontalBias));
               break;
            case 21:
               var7.add(21, var2.getLayoutDimension(var5, var1.layout.mHeight));
               break;
            case 22:
               var7.add(22, VISIBILITY_FLAGS[var2.getInt(var5, var1.propertySet.visibility)]);
               break;
            case 23:
               var7.add(23, var2.getLayoutDimension(var5, var1.layout.mWidth));
               break;
            case 24:
               var7.add(24, var2.getDimensionPixelSize(var5, var1.layout.leftMargin));
               break;
            case 27:
               var7.add(27, var2.getInt(var5, var1.layout.orientation));
               break;
            case 28:
               var7.add(28, var2.getDimensionPixelSize(var5, var1.layout.rightMargin));
               break;
            case 31:
               if (VERSION.SDK_INT >= 17) {
                  var7.add(31, var2.getDimensionPixelSize(var5, var1.layout.startMargin));
               }
               break;
            case 34:
               var7.add(34, var2.getDimensionPixelSize(var5, var1.layout.topMargin));
               break;
            case 37:
               var7.add(37, var2.getFloat(var5, var1.layout.verticalBias));
               break;
            case 38:
               var1.mViewId = var2.getResourceId(var5, var1.mViewId);
               var7.add(38, var1.mViewId);
               break;
            case 39:
               var7.add(39, var2.getFloat(var5, var1.layout.horizontalWeight));
               break;
            case 40:
               var7.add(40, var2.getFloat(var5, var1.layout.verticalWeight));
               break;
            case 41:
               var7.add(41, var2.getInt(var5, var1.layout.horizontalChainStyle));
               break;
            case 42:
               var7.add(42, var2.getInt(var5, var1.layout.verticalChainStyle));
               break;
            case 43:
               var7.add(43, var2.getFloat(var5, var1.propertySet.alpha));
               break;
            case 44:
               if (VERSION.SDK_INT >= 21) {
                  var7.add(44, true);
                  var7.add(44, var2.getDimension(var5, var1.transform.elevation));
               }
               break;
            case 45:
               var7.add(45, var2.getFloat(var5, var1.transform.rotationX));
               break;
            case 46:
               var7.add(46, var2.getFloat(var5, var1.transform.rotationY));
               break;
            case 47:
               var7.add(47, var2.getFloat(var5, var1.transform.scaleX));
               break;
            case 48:
               var7.add(48, var2.getFloat(var5, var1.transform.scaleY));
               break;
            case 49:
               var7.add(49, var2.getDimension(var5, var1.transform.transformPivotX));
               break;
            case 50:
               var7.add(50, var2.getDimension(var5, var1.transform.transformPivotY));
               break;
            case 51:
               var7.add(51, var2.getDimension(var5, var1.transform.translationX));
               break;
            case 52:
               var7.add(52, var2.getDimension(var5, var1.transform.translationY));
               break;
            case 53:
               if (VERSION.SDK_INT >= 21) {
                  var7.add(53, var2.getDimension(var5, var1.transform.translationZ));
               }
               break;
            case 54:
               var7.add(54, var2.getInt(var5, var1.layout.widthDefault));
               break;
            case 55:
               var7.add(55, var2.getInt(var5, var1.layout.heightDefault));
               break;
            case 56:
               var7.add(56, var2.getDimensionPixelSize(var5, var1.layout.widthMax));
               break;
            case 57:
               var7.add(57, var2.getDimensionPixelSize(var5, var1.layout.heightMax));
               break;
            case 58:
               var7.add(58, var2.getDimensionPixelSize(var5, var1.layout.widthMin));
               break;
            case 59:
               var7.add(59, var2.getDimensionPixelSize(var5, var1.layout.heightMin));
               break;
            case 60:
               var7.add(60, var2.getFloat(var5, var1.transform.rotation));
               break;
            case 62:
               var7.add(62, var2.getDimensionPixelSize(var5, var1.layout.circleRadius));
               break;
            case 63:
               var7.add(63, var2.getFloat(var5, var1.layout.circleAngle));
               break;
            case 64:
               var7.add(64, lookupID(var2, var5, var1.motion.mAnimateRelativeTo));
               break;
            case 65:
               if (var2.peekValue(var5).type == 3) {
                  var7.add(65, var2.getString(var5));
               } else {
                  var7.add(65, Easing.NAMED_EASING[var2.getInteger(var5, 0)]);
               }
               break;
            case 66:
               var7.add(66, var2.getInt(var5, 0));
               break;
            case 67:
               var7.add(67, var2.getFloat(var5, var1.motion.mPathRotate));
               break;
            case 68:
               var7.add(68, var2.getFloat(var5, var1.propertySet.mProgress));
               break;
            case 69:
               var7.add(69, var2.getFloat(var5, 1.0F));
               break;
            case 70:
               var7.add(70, var2.getFloat(var5, 1.0F));
               break;
            case 71:
               Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
               break;
            case 72:
               var7.add(72, var2.getInt(var5, var1.layout.mBarrierDirection));
               break;
            case 73:
               var7.add(73, var2.getDimensionPixelSize(var5, var1.layout.mBarrierMargin));
               break;
            case 74:
               var7.add(74, var2.getString(var5));
               break;
            case 75:
               var7.add(75, var2.getBoolean(var5, var1.layout.mBarrierAllowsGoneWidgets));
               break;
            case 76:
               var7.add(76, var2.getInt(var5, var1.motion.mPathMotionArc));
               break;
            case 77:
               var7.add(77, var2.getString(var5));
               break;
            case 78:
               var7.add(78, var2.getInt(var5, var1.propertySet.mVisibilityMode));
               break;
            case 79:
               var7.add(79, var2.getFloat(var5, var1.motion.mMotionStagger));
               break;
            case 80:
               var7.add(80, var2.getBoolean(var5, var1.layout.constrainedWidth));
               break;
            case 81:
               var7.add(81, var2.getBoolean(var5, var1.layout.constrainedHeight));
               break;
            case 82:
               var7.add(82, var2.getInteger(var5, var1.motion.mAnimateCircleAngleTo));
               break;
            case 83:
               var7.add(83, lookupID(var2, var5, var1.transform.transformPivotTarget));
               break;
            case 84:
               var7.add(84, var2.getInteger(var5, var1.motion.mQuantizeMotionSteps));
               break;
            case 85:
               var7.add(85, var2.getFloat(var5, var1.motion.mQuantizeMotionPhase));
               break;
            case 86:
               TypedValue var8 = var2.peekValue(var5);
               if (var8.type == 1) {
                  var1.motion.mQuantizeInterpolatorID = var2.getResourceId(var5, -1);
                  var7.add(89, var1.motion.mQuantizeInterpolatorID);
                  if (var1.motion.mQuantizeInterpolatorID != -1) {
                     var1.motion.mQuantizeInterpolatorType = -2;
                     var7.add(88, var1.motion.mQuantizeInterpolatorType);
                  }
               } else if (var8.type == 3) {
                  var1.motion.mQuantizeInterpolatorString = var2.getString(var5);
                  var7.add(90, var1.motion.mQuantizeInterpolatorString);
                  if (var1.motion.mQuantizeInterpolatorString.indexOf("/") > 0) {
                     var1.motion.mQuantizeInterpolatorID = var2.getResourceId(var5, -1);
                     var7.add(89, var1.motion.mQuantizeInterpolatorID);
                     var1.motion.mQuantizeInterpolatorType = -2;
                     var7.add(88, var1.motion.mQuantizeInterpolatorType);
                  } else {
                     var1.motion.mQuantizeInterpolatorType = -1;
                     var7.add(88, var1.motion.mQuantizeInterpolatorType);
                  }
               } else {
                  var1.motion.mQuantizeInterpolatorType = var2.getInteger(var5, var1.motion.mQuantizeInterpolatorID);
                  var7.add(88, var1.motion.mQuantizeInterpolatorType);
               }
               break;
            case 87:
               StringBuilder var6 = new StringBuilder();
               var6.append("unused attribute 0x");
               var6.append(Integer.toHexString(var5));
               var6.append("   ");
               var6.append(mapToConstant.get(var5));
               Log.w("ConstraintSet", var6.toString());
               break;
            case 93:
               var7.add(93, var2.getDimensionPixelSize(var5, var1.layout.baselineMargin));
               break;
            case 94:
               var7.add(94, var2.getDimensionPixelSize(var5, var1.layout.goneBaselineMargin));
               break;
            case 95:
               parseDimensionConstraints(var7, var2, var5, 0);
               break;
            case 96:
               parseDimensionConstraints(var7, var2, var5, 1);
               break;
            case 97:
               var7.add(97, var2.getInt(var5, var1.layout.mWrapBehavior));
               break;
            case 98:
               if (MotionLayout.IS_IN_EDIT_MODE) {
                  var1.mViewId = var2.getResourceId(var5, var1.mViewId);
                  if (var1.mViewId == -1) {
                     var1.mTargetString = var2.getString(var5);
                  }
               } else if (var2.peekValue(var5).type == 3) {
                  var1.mTargetString = var2.getString(var5);
               } else {
                  var1.mViewId = var2.getResourceId(var5, var1.mViewId);
               }
               break;
            case 99:
               var7.add(99, var2.getBoolean(var5, var1.layout.guidelineUseRtl));
         }
      }
   }

   private static void setDeltaValue(ConstraintSet.Constraint var0, int var1, float var2) {
      if (var1 != 19) {
         if (var1 != 20) {
            if (var1 != 37) {
               if (var1 != 60) {
                  if (var1 != 63) {
                     if (var1 != 79) {
                        if (var1 != 85) {
                           if (var1 != 87) {
                              if (var1 != 39) {
                                 if (var1 != 40) {
                                    switch (var1) {
                                       case 43:
                                          var0.propertySet.alpha = var2;
                                          break;
                                       case 44:
                                          var0.transform.elevation = var2;
                                          var0.transform.applyElevation = true;
                                          break;
                                       case 45:
                                          var0.transform.rotationX = var2;
                                          break;
                                       case 46:
                                          var0.transform.rotationY = var2;
                                          break;
                                       case 47:
                                          var0.transform.scaleX = var2;
                                          break;
                                       case 48:
                                          var0.transform.scaleY = var2;
                                          break;
                                       case 49:
                                          var0.transform.transformPivotX = var2;
                                          break;
                                       case 50:
                                          var0.transform.transformPivotY = var2;
                                          break;
                                       case 51:
                                          var0.transform.translationX = var2;
                                          break;
                                       case 52:
                                          var0.transform.translationY = var2;
                                          break;
                                       case 53:
                                          var0.transform.translationZ = var2;
                                          break;
                                       default:
                                          switch (var1) {
                                             case 67:
                                                var0.motion.mPathRotate = var2;
                                                break;
                                             case 68:
                                                var0.propertySet.mProgress = var2;
                                                break;
                                             case 69:
                                                var0.layout.widthPercent = var2;
                                                break;
                                             case 70:
                                                var0.layout.heightPercent = var2;
                                                break;
                                             default:
                                                Log.w("ConstraintSet", "Unknown attribute 0x");
                                          }
                                    }
                                 } else {
                                    var0.layout.verticalWeight = var2;
                                 }
                              } else {
                                 var0.layout.horizontalWeight = var2;
                              }
                           }
                        } else {
                           var0.motion.mQuantizeMotionPhase = var2;
                        }
                     } else {
                        var0.motion.mMotionStagger = var2;
                     }
                  } else {
                     var0.layout.circleAngle = var2;
                  }
               } else {
                  var0.transform.rotation = var2;
               }
            } else {
               var0.layout.verticalBias = var2;
            }
         } else {
            var0.layout.horizontalBias = var2;
         }
      } else {
         var0.layout.guidePercent = var2;
      }
   }

   private static void setDeltaValue(ConstraintSet.Constraint var0, int var1, int var2) {
      if (var1 != 6) {
         if (var1 != 7) {
            if (var1 != 8) {
               if (var1 != 27) {
                  if (var1 != 28) {
                     if (var1 != 41) {
                        if (var1 != 42) {
                           if (var1 != 61) {
                              if (var1 != 62) {
                                 if (var1 != 72) {
                                    if (var1 != 73) {
                                       switch (var1) {
                                          case 2:
                                             var0.layout.bottomMargin = var2;
                                             break;
                                          case 11:
                                             var0.layout.goneBottomMargin = var2;
                                             break;
                                          case 12:
                                             var0.layout.goneEndMargin = var2;
                                             break;
                                          case 13:
                                             var0.layout.goneLeftMargin = var2;
                                             break;
                                          case 14:
                                             var0.layout.goneRightMargin = var2;
                                             break;
                                          case 15:
                                             var0.layout.goneStartMargin = var2;
                                             break;
                                          case 16:
                                             var0.layout.goneTopMargin = var2;
                                             break;
                                          case 17:
                                             var0.layout.guideBegin = var2;
                                             break;
                                          case 18:
                                             var0.layout.guideEnd = var2;
                                             break;
                                          case 31:
                                             var0.layout.startMargin = var2;
                                             break;
                                          case 34:
                                             var0.layout.topMargin = var2;
                                             break;
                                          case 38:
                                             var0.mViewId = var2;
                                             break;
                                          case 64:
                                             var0.motion.mAnimateRelativeTo = var2;
                                             break;
                                          case 66:
                                             var0.motion.mDrawPath = var2;
                                             break;
                                          case 76:
                                             var0.motion.mPathMotionArc = var2;
                                             break;
                                          case 78:
                                             var0.propertySet.mVisibilityMode = var2;
                                             break;
                                          case 93:
                                             var0.layout.baselineMargin = var2;
                                             break;
                                          case 94:
                                             var0.layout.goneBaselineMargin = var2;
                                             break;
                                          case 97:
                                             var0.layout.mWrapBehavior = var2;
                                             break;
                                          default:
                                             switch (var1) {
                                                case 21:
                                                   var0.layout.mHeight = var2;
                                                   break;
                                                case 22:
                                                   var0.propertySet.visibility = var2;
                                                   break;
                                                case 23:
                                                   var0.layout.mWidth = var2;
                                                   break;
                                                case 24:
                                                   var0.layout.leftMargin = var2;
                                                   break;
                                                default:
                                                   switch (var1) {
                                                      case 54:
                                                         var0.layout.widthDefault = var2;
                                                         break;
                                                      case 55:
                                                         var0.layout.heightDefault = var2;
                                                         break;
                                                      case 56:
                                                         var0.layout.widthMax = var2;
                                                         break;
                                                      case 57:
                                                         var0.layout.heightMax = var2;
                                                         break;
                                                      case 58:
                                                         var0.layout.widthMin = var2;
                                                         break;
                                                      case 59:
                                                         var0.layout.heightMin = var2;
                                                         break;
                                                      default:
                                                         switch (var1) {
                                                            case 82:
                                                               var0.motion.mAnimateCircleAngleTo = var2;
                                                               break;
                                                            case 83:
                                                               var0.transform.transformPivotTarget = var2;
                                                               break;
                                                            case 84:
                                                               var0.motion.mQuantizeMotionSteps = var2;
                                                               break;
                                                            default:
                                                               switch (var1) {
                                                                  case 87:
                                                                     break;
                                                                  case 88:
                                                                     var0.motion.mQuantizeInterpolatorType = var2;
                                                                     break;
                                                                  case 89:
                                                                     var0.motion.mQuantizeInterpolatorID = var2;
                                                                     break;
                                                                  default:
                                                                     Log.w("ConstraintSet", "Unknown attribute 0x");
                                                               }
                                                         }
                                                   }
                                             }
                                       }
                                    } else {
                                       var0.layout.mBarrierMargin = var2;
                                    }
                                 } else {
                                    var0.layout.mBarrierDirection = var2;
                                 }
                              } else {
                                 var0.layout.circleRadius = var2;
                              }
                           } else {
                              var0.layout.circleConstraint = var2;
                           }
                        } else {
                           var0.layout.verticalChainStyle = var2;
                        }
                     } else {
                        var0.layout.horizontalChainStyle = var2;
                     }
                  } else {
                     var0.layout.rightMargin = var2;
                  }
               } else {
                  var0.layout.orientation = var2;
               }
            } else {
               var0.layout.endMargin = var2;
            }
         } else {
            var0.layout.editorAbsoluteY = var2;
         }
      } else {
         var0.layout.editorAbsoluteX = var2;
      }
   }

   private static void setDeltaValue(ConstraintSet.Constraint var0, int var1, String var2) {
      if (var1 != 5) {
         if (var1 != 65) {
            if (var1 != 74) {
               if (var1 != 77) {
                  if (var1 != 87) {
                     if (var1 != 90) {
                        Log.w("ConstraintSet", "Unknown attribute 0x");
                     } else {
                        var0.motion.mQuantizeInterpolatorString = var2;
                     }
                  }
               } else {
                  var0.layout.mConstraintTag = var2;
               }
            } else {
               var0.layout.mReferenceIdString = var2;
               var0.layout.mReferenceIds = null;
            }
         } else {
            var0.motion.mTransitionEasing = var2;
         }
      } else {
         var0.layout.dimensionRatio = var2;
      }
   }

   private static void setDeltaValue(ConstraintSet.Constraint var0, int var1, boolean var2) {
      if (var1 != 44) {
         if (var1 != 75) {
            if (var1 != 87) {
               if (var1 != 80) {
                  if (var1 != 81) {
                     Log.w("ConstraintSet", "Unknown attribute 0x");
                  } else {
                     var0.layout.constrainedHeight = var2;
                  }
               } else {
                  var0.layout.constrainedWidth = var2;
               }
            }
         } else {
            var0.layout.mBarrierAllowsGoneWidgets = var2;
         }
      } else {
         var0.transform.applyElevation = var2;
      }
   }

   private String sideToString(int var1) {
      switch (var1) {
         case 1:
            return "left";
         case 2:
            return "right";
         case 3:
            return "top";
         case 4:
            return "bottom";
         case 5:
            return "baseline";
         case 6:
            return "start";
         case 7:
            return "end";
         default:
            return "undefined";
      }
   }

   private static String[] splitString(String var0) {
      char[] var6 = var0.toCharArray();
      ArrayList var7 = new ArrayList();
      int var2 = 0;
      int var3 = 0;
      boolean var1 = false;

      while (var2 < var6.length) {
         boolean var4;
         int var5;
         if (var6[var2] == ',' && !var1) {
            var7.add(new String(var6, var3, var2 - var3));
            var5 = var2 + 1;
            var4 = var1;
         } else {
            var5 = var3;
            var4 = var1;
            if (var6[var2] == '"') {
               var4 = var1 ^ true;
               var5 = var3;
            }
         }

         var2++;
         var3 = var5;
         var1 = var4;
      }

      var7.add(new String(var6, var3, var6.length - var3));
      return var7.toArray(new String[var7.size()]);
   }

   public void addColorAttributes(String... var1) {
      this.addAttributes(ConstraintAttribute.AttributeType.COLOR_TYPE, var1);
   }

   public void addFloatAttributes(String... var1) {
      this.addAttributes(ConstraintAttribute.AttributeType.FLOAT_TYPE, var1);
   }

   public void addIntAttributes(String... var1) {
      this.addAttributes(ConstraintAttribute.AttributeType.INT_TYPE, var1);
   }

   public void addStringAttributes(String... var1) {
      this.addAttributes(ConstraintAttribute.AttributeType.STRING_TYPE, var1);
   }

   public void addToHorizontalChain(int var1, int var2, int var3) {
      byte var4;
      if (var2 == 0) {
         var4 = 1;
      } else {
         var4 = 2;
      }

      this.connect(var1, 1, var2, var4, 0);
      if (var3 == 0) {
         var4 = 2;
      } else {
         var4 = 1;
      }

      this.connect(var1, 2, var3, var4, 0);
      if (var2 != 0) {
         this.connect(var2, 2, var1, 1, 0);
      }

      if (var3 != 0) {
         this.connect(var3, 1, var1, 2, 0);
      }
   }

   public void addToHorizontalChainRTL(int var1, int var2, int var3) {
      byte var4;
      if (var2 == 0) {
         var4 = 6;
      } else {
         var4 = 7;
      }

      this.connect(var1, 6, var2, var4, 0);
      if (var3 == 0) {
         var4 = 7;
      } else {
         var4 = 6;
      }

      this.connect(var1, 7, var3, var4, 0);
      if (var2 != 0) {
         this.connect(var2, 7, var1, 6, 0);
      }

      if (var3 != 0) {
         this.connect(var3, 6, var1, 7, 0);
      }
   }

   public void addToVerticalChain(int var1, int var2, int var3) {
      byte var4;
      if (var2 == 0) {
         var4 = 3;
      } else {
         var4 = 4;
      }

      this.connect(var1, 3, var2, var4, 0);
      if (var3 == 0) {
         var4 = 4;
      } else {
         var4 = 3;
      }

      this.connect(var1, 4, var3, var4, 0);
      if (var2 != 0) {
         this.connect(var2, 4, var1, 3, 0);
      }

      if (var3 != 0) {
         this.connect(var3, 3, var1, 4, 0);
      }
   }

   public void applyCustomAttributes(ConstraintLayout var1) {
      int var3 = var1.getChildCount();

      for (int var2 = 0; var2 < var3; var2++) {
         View var5 = var1.getChildAt(var2);
         int var4 = var5.getId();
         if (!this.mConstraints.containsKey(var4)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("id unknown ");
            var6.append(Debug.getName(var5));
            Log.w("ConstraintSet", var6.toString());
         } else {
            if (this.mForceId && var4 == -1) {
               throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }

            if (this.mConstraints.containsKey(var4)) {
               ConstraintSet.Constraint var7 = this.mConstraints.get(var4);
               if (var7 != null) {
                  ConstraintAttribute.setAttributes(var5, var7.mCustomConstraints);
               }
            }
         }
      }
   }

   public void applyDeltaFrom(ConstraintSet var1) {
      for (ConstraintSet.Constraint var2 : var1.mConstraints.values()) {
         if (var2.mDelta != null) {
            if (var2.mTargetString != null) {
               Iterator var4 = this.mConstraints.keySet().iterator();

               while (var4.hasNext()) {
                  ConstraintSet.Constraint var6 = this.getConstraint((Integer)var4.next());
                  if (var6.layout.mConstraintTag != null && var2.mTargetString.matches(var6.layout.mConstraintTag)) {
                     var2.mDelta.applyDelta(var6);
                     var6.mCustomConstraints.putAll((HashMap)var2.mCustomConstraints.clone());
                  }
               }
            } else {
               ConstraintSet.Constraint var3 = this.getConstraint(var2.mViewId);
               var2.mDelta.applyDelta(var3);
            }
         }
      }
   }

   public void applyTo(ConstraintLayout var1) {
      this.applyToInternal(var1, true);
      var1.setConstraintSet(null);
      var1.requestLayout();
   }

   public void applyToHelper(ConstraintHelper var1, ConstraintWidget var2, ConstraintLayout.LayoutParams var3, SparseArray<ConstraintWidget> var4) {
      int var5 = var1.getId();
      if (this.mConstraints.containsKey(var5)) {
         ConstraintSet.Constraint var6 = this.mConstraints.get(var5);
         if (var6 != null && var2 instanceof HelperWidget) {
            var1.loadParameters(var6, (HelperWidget)var2, var3, var4);
         }
      }
   }

   void applyToInternal(ConstraintLayout var1, boolean var2) {
      int var9 = var1.getChildCount();
      HashSet var11 = new HashSet<>(this.mConstraints.keySet());
      byte var8 = 0;

      for (int var7 = 0; var7 < var9; var7++) {
         View var12 = var1.getChildAt(var7);
         int var10 = var12.getId();
         if (!this.mConstraints.containsKey(var10)) {
            StringBuilder var13 = new StringBuilder();
            var13.append("id unknown ");
            var13.append(Debug.getName(var12));
            Log.w("ConstraintSet", var13.toString());
         } else {
            if (this.mForceId && var10 == -1) {
               throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }

            if (var10 != -1) {
               if (this.mConstraints.containsKey(var10)) {
                  var11.remove(var10);
                  ConstraintSet.Constraint var21 = this.mConstraints.get(var10);
                  if (var21 != null) {
                     if (var12 instanceof Barrier) {
                        var21.layout.mHelperType = 1;
                        Barrier var14 = (Barrier)var12;
                        var14.setId(var10);
                        var14.setType(var21.layout.mBarrierDirection);
                        var14.setMargin(var21.layout.mBarrierMargin);
                        var14.setAllowsGoneWidget(var21.layout.mBarrierAllowsGoneWidgets);
                        if (var21.layout.mReferenceIds != null) {
                           var14.setReferencedIds(var21.layout.mReferenceIds);
                        } else if (var21.layout.mReferenceIdString != null) {
                           var21.layout.mReferenceIds = this.convertReferenceString(var14, var21.layout.mReferenceIdString);
                           var14.setReferencedIds(var21.layout.mReferenceIds);
                        }
                     }

                     ConstraintLayout.LayoutParams var24 = (ConstraintLayout.LayoutParams)var12.getLayoutParams();
                     var24.validate();
                     var21.applyTo(var24);
                     if (var2) {
                        ConstraintAttribute.setAttributes(var12, var21.mCustomConstraints);
                     }

                     var12.setLayoutParams(var24);
                     if (var21.propertySet.mVisibilityMode == 0) {
                        var12.setVisibility(var21.propertySet.visibility);
                     }

                     if (VERSION.SDK_INT >= 17) {
                        var12.setAlpha(var21.propertySet.alpha);
                        var12.setRotation(var21.transform.rotation);
                        var12.setRotationX(var21.transform.rotationX);
                        var12.setRotationY(var21.transform.rotationY);
                        var12.setScaleX(var21.transform.scaleX);
                        var12.setScaleY(var21.transform.scaleY);
                        if (var21.transform.transformPivotTarget != -1) {
                           View var25 = ((View)var12.getParent()).findViewById(var21.transform.transformPivotTarget);
                           if (var25 != null) {
                              float var5 = (float)(var25.getTop() + var25.getBottom()) / 2.0F;
                              float var6 = (float)(var25.getLeft() + var25.getRight()) / 2.0F;
                              if (var12.getRight() - var12.getLeft() > 0 && var12.getBottom() - var12.getTop() > 0) {
                                 float var4 = (float)var12.getLeft();
                                 float var3 = (float)var12.getTop();
                                 var12.setPivotX(var6 - var4);
                                 var12.setPivotY(var5 - var3);
                              }
                           }
                        } else {
                           if (!Float.isNaN(var21.transform.transformPivotX)) {
                              var12.setPivotX(var21.transform.transformPivotX);
                           }

                           if (!Float.isNaN(var21.transform.transformPivotY)) {
                              var12.setPivotY(var21.transform.transformPivotY);
                           }
                        }

                        var12.setTranslationX(var21.transform.translationX);
                        var12.setTranslationY(var21.transform.translationY);
                        if (VERSION.SDK_INT >= 21) {
                           var12.setTranslationZ(var21.transform.translationZ);
                           if (var21.transform.applyElevation) {
                              var12.setElevation(var21.transform.elevation);
                           }
                        }
                     }
                  }
               } else {
                  StringBuilder var19 = new StringBuilder();
                  var19.append("WARNING NO CONSTRAINTS for view ");
                  var19.append(var10);
                  Log.v("ConstraintSet", var19.toString());
               }
            }
         }
      }

      Iterator var17 = var11.iterator();

      while (true) {
         int var16 = var8;
         if (!var17.hasNext()) {
            for (; var16 < var9; var16++) {
               View var18 = var1.getChildAt(var16);
               if (var18 instanceof ConstraintHelper) {
                  ((ConstraintHelper)var18).applyLayoutFeaturesInConstraintSet(var1);
               }
            }

            return;
         }

         Integer var22 = (Integer)var17.next();
         ConstraintSet.Constraint var20 = this.mConstraints.get(var22);
         if (var20 != null) {
            if (var20.layout.mHelperType == 1) {
               Barrier var15 = new Barrier(var1.getContext());
               var15.setId(var22);
               if (var20.layout.mReferenceIds != null) {
                  var15.setReferencedIds(var20.layout.mReferenceIds);
               } else if (var20.layout.mReferenceIdString != null) {
                  var20.layout.mReferenceIds = this.convertReferenceString(var15, var20.layout.mReferenceIdString);
                  var15.setReferencedIds(var20.layout.mReferenceIds);
               }

               var15.setType(var20.layout.mBarrierDirection);
               var15.setMargin(var20.layout.mBarrierMargin);
               ConstraintLayout.LayoutParams var26 = var1.generateDefaultLayoutParams();
               var15.validateParams();
               var20.applyTo(var26);
               var1.addView(var15, var26);
            }

            if (var20.layout.mIsGuideline) {
               Guideline var27 = new Guideline(var1.getContext());
               var27.setId(var22);
               ConstraintLayout.LayoutParams var23 = var1.generateDefaultLayoutParams();
               var20.applyTo(var23);
               var1.addView(var27, var23);
            }
         }
      }
   }

   public void applyToLayoutParams(int var1, ConstraintLayout.LayoutParams var2) {
      if (this.mConstraints.containsKey(var1)) {
         ConstraintSet.Constraint var3 = this.mConstraints.get(var1);
         if (var3 != null) {
            var3.applyTo(var2);
         }
      }
   }

   public void applyToWithoutCustom(ConstraintLayout var1) {
      this.applyToInternal(var1, false);
      var1.setConstraintSet(null);
   }

   public void center(int var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
      if (var4 >= 0) {
         if (var7 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
         } else if (!(var8 <= 0.0F) && !(var8 > 1.0F)) {
            if (var3 == 1 || var3 == 2) {
               this.connect(var1, 1, var2, var3, var4);
               this.connect(var1, 2, var5, var6, var7);
               ConstraintSet.Constraint var11 = this.mConstraints.get(var1);
               if (var11 != null) {
                  var11.layout.horizontalBias = var8;
               }
            } else if (var3 != 6 && var3 != 7) {
               this.connect(var1, 3, var2, var3, var4);
               this.connect(var1, 4, var5, var6, var7);
               ConstraintSet.Constraint var10 = this.mConstraints.get(var1);
               if (var10 != null) {
                  var10.layout.verticalBias = var8;
               }
            } else {
               this.connect(var1, 6, var2, var3, var4);
               this.connect(var1, 7, var5, var6, var7);
               ConstraintSet.Constraint var9 = this.mConstraints.get(var1);
               if (var9 != null) {
                  var9.layout.horizontalBias = var8;
               }
            }
         } else {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
         }
      } else {
         throw new IllegalArgumentException("margin must be > 0");
      }
   }

   public void centerHorizontally(int var1, int var2) {
      if (var2 == 0) {
         this.center(var1, 0, 1, 0, 0, 2, 0, 0.5F);
      } else {
         this.center(var1, var2, 2, 0, var2, 1, 0, 0.5F);
      }
   }

   public void centerHorizontally(int var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
      this.connect(var1, 1, var2, var3, var4);
      this.connect(var1, 2, var5, var6, var7);
      ConstraintSet.Constraint var9 = this.mConstraints.get(var1);
      if (var9 != null) {
         var9.layout.horizontalBias = var8;
      }
   }

   public void centerHorizontallyRtl(int var1, int var2) {
      if (var2 == 0) {
         this.center(var1, 0, 6, 0, 0, 7, 0, 0.5F);
      } else {
         this.center(var1, var2, 7, 0, var2, 6, 0, 0.5F);
      }
   }

   public void centerHorizontallyRtl(int var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
      this.connect(var1, 6, var2, var3, var4);
      this.connect(var1, 7, var5, var6, var7);
      ConstraintSet.Constraint var9 = this.mConstraints.get(var1);
      if (var9 != null) {
         var9.layout.horizontalBias = var8;
      }
   }

   public void centerVertically(int var1, int var2) {
      if (var2 == 0) {
         this.center(var1, 0, 3, 0, 0, 4, 0, 0.5F);
      } else {
         this.center(var1, var2, 4, 0, var2, 3, 0, 0.5F);
      }
   }

   public void centerVertically(int var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8) {
      this.connect(var1, 3, var2, var3, var4);
      this.connect(var1, 4, var5, var6, var7);
      ConstraintSet.Constraint var9 = this.mConstraints.get(var1);
      if (var9 != null) {
         var9.layout.verticalBias = var8;
      }
   }

   public void clear(int var1) {
      this.mConstraints.remove(var1);
   }

   public void clear(int var1, int var2) {
      if (this.mConstraints.containsKey(var1)) {
         ConstraintSet.Constraint var3 = this.mConstraints.get(var1);
         if (var3 == null) {
            return;
         }

         switch (var2) {
            case 1:
               var3.layout.leftToRight = -1;
               var3.layout.leftToLeft = -1;
               var3.layout.leftMargin = -1;
               var3.layout.goneLeftMargin = Integer.MIN_VALUE;
               break;
            case 2:
               var3.layout.rightToRight = -1;
               var3.layout.rightToLeft = -1;
               var3.layout.rightMargin = -1;
               var3.layout.goneRightMargin = Integer.MIN_VALUE;
               break;
            case 3:
               var3.layout.topToBottom = -1;
               var3.layout.topToTop = -1;
               var3.layout.topMargin = 0;
               var3.layout.goneTopMargin = Integer.MIN_VALUE;
               break;
            case 4:
               var3.layout.bottomToTop = -1;
               var3.layout.bottomToBottom = -1;
               var3.layout.bottomMargin = 0;
               var3.layout.goneBottomMargin = Integer.MIN_VALUE;
               break;
            case 5:
               var3.layout.baselineToBaseline = -1;
               var3.layout.baselineToTop = -1;
               var3.layout.baselineToBottom = -1;
               var3.layout.baselineMargin = 0;
               var3.layout.goneBaselineMargin = Integer.MIN_VALUE;
               break;
            case 6:
               var3.layout.startToEnd = -1;
               var3.layout.startToStart = -1;
               var3.layout.startMargin = 0;
               var3.layout.goneStartMargin = Integer.MIN_VALUE;
               break;
            case 7:
               var3.layout.endToStart = -1;
               var3.layout.endToEnd = -1;
               var3.layout.endMargin = 0;
               var3.layout.goneEndMargin = Integer.MIN_VALUE;
               break;
            case 8:
               var3.layout.circleAngle = -1.0F;
               var3.layout.circleRadius = -1;
               var3.layout.circleConstraint = -1;
               break;
            default:
               throw new IllegalArgumentException("unknown constraint");
         }
      }
   }

   public void clone(Context var1, int var2) {
      this.clone((ConstraintLayout)LayoutInflater.from(var1).inflate(var2, null));
   }

   public void clone(ConstraintLayout var1) {
      int var5 = var1.getChildCount();
      this.mConstraints.clear();

      for (int var4 = 0; var4 < var5; var4++) {
         View var9 = var1.getChildAt(var4);
         ConstraintLayout.LayoutParams var8 = (ConstraintLayout.LayoutParams)var9.getLayoutParams();
         int var6 = var9.getId();
         if (this.mForceId && var6 == -1) {
            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
         }

         if (!this.mConstraints.containsKey(var6)) {
            this.mConstraints.put(var6, new ConstraintSet.Constraint());
         }

         ConstraintSet.Constraint var7 = this.mConstraints.get(var6);
         if (var7 != null) {
            var7.mCustomConstraints = ConstraintAttribute.extractAttributes(this.mSavedAttributes, var9);
            var7.fillFrom(var6, var8);
            var7.propertySet.visibility = var9.getVisibility();
            if (VERSION.SDK_INT >= 17) {
               var7.propertySet.alpha = var9.getAlpha();
               var7.transform.rotation = var9.getRotation();
               var7.transform.rotationX = var9.getRotationX();
               var7.transform.rotationY = var9.getRotationY();
               var7.transform.scaleX = var9.getScaleX();
               var7.transform.scaleY = var9.getScaleY();
               float var3 = var9.getPivotX();
               float var2 = var9.getPivotY();
               if ((double)var3 != 0.0 || (double)var2 != 0.0) {
                  var7.transform.transformPivotX = var3;
                  var7.transform.transformPivotY = var2;
               }

               var7.transform.translationX = var9.getTranslationX();
               var7.transform.translationY = var9.getTranslationY();
               if (VERSION.SDK_INT >= 21) {
                  var7.transform.translationZ = var9.getTranslationZ();
                  if (var7.transform.applyElevation) {
                     var7.transform.elevation = var9.getElevation();
                  }
               }
            }

            if (var9 instanceof Barrier) {
               Barrier var10 = (Barrier)var9;
               var7.layout.mBarrierAllowsGoneWidgets = var10.getAllowsGoneWidget();
               var7.layout.mReferenceIds = var10.getReferencedIds();
               var7.layout.mBarrierDirection = var10.getType();
               var7.layout.mBarrierMargin = var10.getMargin();
            }
         }
      }
   }

   public void clone(ConstraintSet var1) {
      this.mConstraints.clear();

      for (Integer var2 : var1.mConstraints.keySet()) {
         ConstraintSet.Constraint var4 = var1.mConstraints.get(var2);
         if (var4 != null) {
            this.mConstraints.put(var2, var4.clone());
         }
      }
   }

   public void clone(Constraints var1) {
      int var3 = var1.getChildCount();
      this.mConstraints.clear();

      for (int var2 = 0; var2 < var3; var2++) {
         View var7 = var1.getChildAt(var2);
         Constraints.LayoutParams var5 = (Constraints.LayoutParams)var7.getLayoutParams();
         int var4 = var7.getId();
         if (this.mForceId && var4 == -1) {
            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
         }

         if (!this.mConstraints.containsKey(var4)) {
            this.mConstraints.put(var4, new ConstraintSet.Constraint());
         }

         ConstraintSet.Constraint var6 = this.mConstraints.get(var4);
         if (var6 != null) {
            if (var7 instanceof ConstraintHelper) {
               var6.fillFromConstraints((ConstraintHelper)var7, var4, var5);
            }

            var6.fillFromConstraints(var4, var5);
         }
      }
   }

   public void connect(int var1, int var2, int var3, int var4) {
      if (!this.mConstraints.containsKey(var1)) {
         this.mConstraints.put(var1, new ConstraintSet.Constraint());
      }

      ConstraintSet.Constraint var5 = this.mConstraints.get(var1);
      if (var5 != null) {
         switch (var2) {
            case 1:
               if (var4 == 1) {
                  var5.layout.leftToLeft = var3;
                  var5.layout.leftToRight = -1;
               } else {
                  if (var4 != 2) {
                     StringBuilder var13 = new StringBuilder();
                     var13.append("left to ");
                     var13.append(this.sideToString(var4));
                     var13.append(" undefined");
                     throw new IllegalArgumentException(var13.toString());
                  }

                  var5.layout.leftToRight = var3;
                  var5.layout.leftToLeft = -1;
               }
               break;
            case 2:
               if (var4 == 1) {
                  var5.layout.rightToLeft = var3;
                  var5.layout.rightToRight = -1;
               } else {
                  if (var4 != 2) {
                     StringBuilder var12 = new StringBuilder();
                     var12.append("right to ");
                     var12.append(this.sideToString(var4));
                     var12.append(" undefined");
                     throw new IllegalArgumentException(var12.toString());
                  }

                  var5.layout.rightToRight = var3;
                  var5.layout.rightToLeft = -1;
               }
               break;
            case 3:
               if (var4 == 3) {
                  var5.layout.topToTop = var3;
                  var5.layout.topToBottom = -1;
                  var5.layout.baselineToBaseline = -1;
                  var5.layout.baselineToTop = -1;
                  var5.layout.baselineToBottom = -1;
               } else {
                  if (var4 != 4) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("right to ");
                     var11.append(this.sideToString(var4));
                     var11.append(" undefined");
                     throw new IllegalArgumentException(var11.toString());
                  }

                  var5.layout.topToBottom = var3;
                  var5.layout.topToTop = -1;
                  var5.layout.baselineToBaseline = -1;
                  var5.layout.baselineToTop = -1;
                  var5.layout.baselineToBottom = -1;
               }
               break;
            case 4:
               if (var4 == 4) {
                  var5.layout.bottomToBottom = var3;
                  var5.layout.bottomToTop = -1;
                  var5.layout.baselineToBaseline = -1;
                  var5.layout.baselineToTop = -1;
                  var5.layout.baselineToBottom = -1;
               } else {
                  if (var4 != 3) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("right to ");
                     var10.append(this.sideToString(var4));
                     var10.append(" undefined");
                     throw new IllegalArgumentException(var10.toString());
                  }

                  var5.layout.bottomToTop = var3;
                  var5.layout.bottomToBottom = -1;
                  var5.layout.baselineToBaseline = -1;
                  var5.layout.baselineToTop = -1;
                  var5.layout.baselineToBottom = -1;
               }
               break;
            case 5:
               if (var4 == 5) {
                  var5.layout.baselineToBaseline = var3;
                  var5.layout.bottomToBottom = -1;
                  var5.layout.bottomToTop = -1;
                  var5.layout.topToTop = -1;
                  var5.layout.topToBottom = -1;
               } else if (var4 == 3) {
                  var5.layout.baselineToTop = var3;
                  var5.layout.bottomToBottom = -1;
                  var5.layout.bottomToTop = -1;
                  var5.layout.topToTop = -1;
                  var5.layout.topToBottom = -1;
               } else {
                  if (var4 != 4) {
                     StringBuilder var9 = new StringBuilder();
                     var9.append("right to ");
                     var9.append(this.sideToString(var4));
                     var9.append(" undefined");
                     throw new IllegalArgumentException(var9.toString());
                  }

                  var5.layout.baselineToBottom = var3;
                  var5.layout.bottomToBottom = -1;
                  var5.layout.bottomToTop = -1;
                  var5.layout.topToTop = -1;
                  var5.layout.topToBottom = -1;
               }
               break;
            case 6:
               if (var4 == 6) {
                  var5.layout.startToStart = var3;
                  var5.layout.startToEnd = -1;
               } else {
                  if (var4 != 7) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("right to ");
                     var8.append(this.sideToString(var4));
                     var8.append(" undefined");
                     throw new IllegalArgumentException(var8.toString());
                  }

                  var5.layout.startToEnd = var3;
                  var5.layout.startToStart = -1;
               }
               break;
            case 7:
               if (var4 == 7) {
                  var5.layout.endToEnd = var3;
                  var5.layout.endToStart = -1;
               } else {
                  if (var4 != 6) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("right to ");
                     var7.append(this.sideToString(var4));
                     var7.append(" undefined");
                     throw new IllegalArgumentException(var7.toString());
                  }

                  var5.layout.endToStart = var3;
                  var5.layout.endToEnd = -1;
               }
               break;
            default:
               StringBuilder var6 = new StringBuilder();
               var6.append(this.sideToString(var2));
               var6.append(" to ");
               var6.append(this.sideToString(var4));
               var6.append(" unknown");
               throw new IllegalArgumentException(var6.toString());
         }
      }
   }

   public void connect(int var1, int var2, int var3, int var4, int var5) {
      if (!this.mConstraints.containsKey(var1)) {
         this.mConstraints.put(var1, new ConstraintSet.Constraint());
      }

      ConstraintSet.Constraint var6 = this.mConstraints.get(var1);
      if (var6 != null) {
         switch (var2) {
            case 1:
               if (var4 == 1) {
                  var6.layout.leftToLeft = var3;
                  var6.layout.leftToRight = -1;
               } else {
                  if (var4 != 2) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Left to ");
                     var14.append(this.sideToString(var4));
                     var14.append(" undefined");
                     throw new IllegalArgumentException(var14.toString());
                  }

                  var6.layout.leftToRight = var3;
                  var6.layout.leftToLeft = -1;
               }

               var6.layout.leftMargin = var5;
               break;
            case 2:
               if (var4 == 1) {
                  var6.layout.rightToLeft = var3;
                  var6.layout.rightToRight = -1;
               } else {
                  if (var4 != 2) {
                     StringBuilder var13 = new StringBuilder();
                     var13.append("right to ");
                     var13.append(this.sideToString(var4));
                     var13.append(" undefined");
                     throw new IllegalArgumentException(var13.toString());
                  }

                  var6.layout.rightToRight = var3;
                  var6.layout.rightToLeft = -1;
               }

               var6.layout.rightMargin = var5;
               break;
            case 3:
               if (var4 == 3) {
                  var6.layout.topToTop = var3;
                  var6.layout.topToBottom = -1;
                  var6.layout.baselineToBaseline = -1;
                  var6.layout.baselineToTop = -1;
                  var6.layout.baselineToBottom = -1;
               } else {
                  if (var4 != 4) {
                     StringBuilder var12 = new StringBuilder();
                     var12.append("right to ");
                     var12.append(this.sideToString(var4));
                     var12.append(" undefined");
                     throw new IllegalArgumentException(var12.toString());
                  }

                  var6.layout.topToBottom = var3;
                  var6.layout.topToTop = -1;
                  var6.layout.baselineToBaseline = -1;
                  var6.layout.baselineToTop = -1;
                  var6.layout.baselineToBottom = -1;
               }

               var6.layout.topMargin = var5;
               break;
            case 4:
               if (var4 == 4) {
                  var6.layout.bottomToBottom = var3;
                  var6.layout.bottomToTop = -1;
                  var6.layout.baselineToBaseline = -1;
                  var6.layout.baselineToTop = -1;
                  var6.layout.baselineToBottom = -1;
               } else {
                  if (var4 != 3) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("right to ");
                     var11.append(this.sideToString(var4));
                     var11.append(" undefined");
                     throw new IllegalArgumentException(var11.toString());
                  }

                  var6.layout.bottomToTop = var3;
                  var6.layout.bottomToBottom = -1;
                  var6.layout.baselineToBaseline = -1;
                  var6.layout.baselineToTop = -1;
                  var6.layout.baselineToBottom = -1;
               }

               var6.layout.bottomMargin = var5;
               break;
            case 5:
               if (var4 == 5) {
                  var6.layout.baselineToBaseline = var3;
                  var6.layout.bottomToBottom = -1;
                  var6.layout.bottomToTop = -1;
                  var6.layout.topToTop = -1;
                  var6.layout.topToBottom = -1;
               } else if (var4 == 3) {
                  var6.layout.baselineToTop = var3;
                  var6.layout.bottomToBottom = -1;
                  var6.layout.bottomToTop = -1;
                  var6.layout.topToTop = -1;
                  var6.layout.topToBottom = -1;
               } else {
                  if (var4 != 4) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("right to ");
                     var10.append(this.sideToString(var4));
                     var10.append(" undefined");
                     throw new IllegalArgumentException(var10.toString());
                  }

                  var6.layout.baselineToBottom = var3;
                  var6.layout.bottomToBottom = -1;
                  var6.layout.bottomToTop = -1;
                  var6.layout.topToTop = -1;
                  var6.layout.topToBottom = -1;
               }
               break;
            case 6:
               if (var4 == 6) {
                  var6.layout.startToStart = var3;
                  var6.layout.startToEnd = -1;
               } else {
                  if (var4 != 7) {
                     StringBuilder var9 = new StringBuilder();
                     var9.append("right to ");
                     var9.append(this.sideToString(var4));
                     var9.append(" undefined");
                     throw new IllegalArgumentException(var9.toString());
                  }

                  var6.layout.startToEnd = var3;
                  var6.layout.startToStart = -1;
               }

               var6.layout.startMargin = var5;
               break;
            case 7:
               if (var4 == 7) {
                  var6.layout.endToEnd = var3;
                  var6.layout.endToStart = -1;
               } else {
                  if (var4 != 6) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("right to ");
                     var8.append(this.sideToString(var4));
                     var8.append(" undefined");
                     throw new IllegalArgumentException(var8.toString());
                  }

                  var6.layout.endToStart = var3;
                  var6.layout.endToEnd = -1;
               }

               var6.layout.endMargin = var5;
               break;
            default:
               StringBuilder var7 = new StringBuilder();
               var7.append(this.sideToString(var2));
               var7.append(" to ");
               var7.append(this.sideToString(var4));
               var7.append(" unknown");
               throw new IllegalArgumentException(var7.toString());
         }
      }
   }

   public void constrainCircle(int var1, int var2, int var3, float var4) {
      ConstraintSet.Constraint var5 = this.get(var1);
      var5.layout.circleConstraint = var2;
      var5.layout.circleRadius = var3;
      var5.layout.circleAngle = var4;
   }

   public void constrainDefaultHeight(int var1, int var2) {
      this.get(var1).layout.heightDefault = var2;
   }

   public void constrainDefaultWidth(int var1, int var2) {
      this.get(var1).layout.widthDefault = var2;
   }

   public void constrainHeight(int var1, int var2) {
      this.get(var1).layout.mHeight = var2;
   }

   public void constrainMaxHeight(int var1, int var2) {
      this.get(var1).layout.heightMax = var2;
   }

   public void constrainMaxWidth(int var1, int var2) {
      this.get(var1).layout.widthMax = var2;
   }

   public void constrainMinHeight(int var1, int var2) {
      this.get(var1).layout.heightMin = var2;
   }

   public void constrainMinWidth(int var1, int var2) {
      this.get(var1).layout.widthMin = var2;
   }

   public void constrainPercentHeight(int var1, float var2) {
      this.get(var1).layout.heightPercent = var2;
   }

   public void constrainPercentWidth(int var1, float var2) {
      this.get(var1).layout.widthPercent = var2;
   }

   public void constrainWidth(int var1, int var2) {
      this.get(var1).layout.mWidth = var2;
   }

   public void constrainedHeight(int var1, boolean var2) {
      this.get(var1).layout.constrainedHeight = var2;
   }

   public void constrainedWidth(int var1, boolean var2) {
      this.get(var1).layout.constrainedWidth = var2;
   }

   public void create(int var1, int var2) {
      ConstraintSet.Constraint var3 = this.get(var1);
      var3.layout.mIsGuideline = true;
      var3.layout.orientation = var2;
   }

   public void createBarrier(int var1, int var2, int var3, int... var4) {
      ConstraintSet.Constraint var5 = this.get(var1);
      var5.layout.mHelperType = 1;
      var5.layout.mBarrierDirection = var2;
      var5.layout.mBarrierMargin = var3;
      var5.layout.mIsGuideline = false;
      var5.layout.mReferenceIds = var4;
   }

   public void createHorizontalChain(int var1, int var2, int var3, int var4, int[] var5, float[] var6, int var7) {
      this.createHorizontalChain(var1, var2, var3, var4, var5, var6, var7, 1, 2);
   }

   public void createHorizontalChainRtl(int var1, int var2, int var3, int var4, int[] var5, float[] var6, int var7) {
      this.createHorizontalChain(var1, var2, var3, var4, var5, var6, var7, 6, 7);
   }

   public void createVerticalChain(int var1, int var2, int var3, int var4, int[] var5, float[] var6, int var7) {
      if (var5.length >= 2) {
         if (var6 != null && var6.length != var5.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
         } else {
            if (var6 != null) {
               this.get(var5[0]).layout.verticalWeight = var6[0];
            }

            this.get(var5[0]).layout.verticalChainStyle = var7;
            this.connect(var5[0], 3, var1, var2, 0);

            for (int var8 = 1; var8 < var5.length; var8++) {
               var2 = var5[var8];
               var7 = var5[var8];
               var2 = var8 - 1;
               this.connect(var7, 3, var5[var2], 4, 0);
               this.connect(var5[var2], 4, var5[var8], 3, 0);
               if (var6 != null) {
                  this.get(var5[var8]).layout.verticalWeight = var6[var8];
               }
            }

            this.connect(var5[var5.length - 1], 4, var3, var4, 0);
         }
      } else {
         throw new IllegalArgumentException("must have 2 or more widgets in a chain");
      }
   }

   public void dump(MotionScene var1, int... var2) {
      Set var6 = this.mConstraints.keySet();
      int var3 = var2.length;
      byte var4 = 0;
      HashSet var14;
      if (var3 != 0) {
         HashSet var7 = new HashSet();
         int var5 = var2.length;
         var3 = 0;

         while (true) {
            var14 = var7;
            if (var3 >= var5) {
               break;
            }

            var7.add(var2[var3]);
            var3++;
         }
      } else {
         var14 = new HashSet(var6);
      }

      PrintStream var16 = System.out;
      StringBuilder var9 = new StringBuilder();
      var9.append(var14.size());
      var9.append(" constraints");
      var16.println(var9.toString());
      StringBuilder var10 = new StringBuilder();
      Integer[] var17 = var14.toArray(new Integer[0]);
      int var13 = var17.length;

      for (int var12 = var4; var12 < var13; var12++) {
         Integer var15 = var17[var12];
         ConstraintSet.Constraint var8 = this.mConstraints.get(var15);
         if (var8 != null) {
            var10.append("<Constraint id=");
            var10.append(var15);
            var10.append(" \n");
            var8.layout.dump(var1, var10);
            var10.append("/>\n");
         }
      }

      System.out.println(var10.toString());
   }

   public boolean getApplyElevation(int var1) {
      return this.get(var1).transform.applyElevation;
   }

   public ConstraintSet.Constraint getConstraint(int var1) {
      return this.mConstraints.containsKey(var1) ? this.mConstraints.get(var1) : null;
   }

   public HashMap<String, ConstraintAttribute> getCustomAttributeSet() {
      return this.mSavedAttributes;
   }

   public int getHeight(int var1) {
      return this.get(var1).layout.mHeight;
   }

   public int[] getKnownIds() {
      Set var3 = this.mConstraints.keySet();
      int var1 = 0;
      Integer[] var4 = var3.toArray(new Integer[0]);
      int var2 = var4.length;

      for (var5 = new int[var2]; var1 < var2; var1++) {
         var5[var1] = var4[var1];
      }

      return var5;
   }

   public ConstraintSet.Constraint getParameters(int var1) {
      return this.get(var1);
   }

   public int[] getReferencedIds(int var1) {
      ConstraintSet.Constraint var2 = this.get(var1);
      return var2.layout.mReferenceIds == null ? new int[0] : Arrays.copyOf(var2.layout.mReferenceIds, var2.layout.mReferenceIds.length);
   }

   public int getVisibility(int var1) {
      return this.get(var1).propertySet.visibility;
   }

   public int getVisibilityMode(int var1) {
      return this.get(var1).propertySet.mVisibilityMode;
   }

   public int getWidth(int var1) {
      return this.get(var1).layout.mWidth;
   }

   public boolean isForceId() {
      return this.mForceId;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void load(Context var1, int var2) {
      XmlResourceParser var3 = var1.getResources().getXml(var2);

      XmlPullParserException var19;
      label73: {
         label61: {
            try {
               var2 = var3.getEventType();
            } catch (XmlPullParserException var14) {
               var19 = var14;
               boolean var20 = false;
               break label73;
            } catch (IOException var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label61;
            }

            while (true) {
               if (var2 == 1) {
                  return;
               }

               if (var2 != 0) {
                  if (var2 == 2) {
                     ConstraintSet.Constraint var5;
                     try {
                        String var4 = var3.getName();
                        var5 = this.fillFromAttributeList(var1, Xml.asAttributeSet(var3), false);
                        if (var4.equalsIgnoreCase("Guideline")) {
                           var5.layout.mIsGuideline = true;
                        }
                     } catch (XmlPullParserException var12) {
                        var19 = var12;
                        boolean var22 = false;
                        break label73;
                     } catch (IOException var13) {
                        var10000 = var13;
                        boolean var21 = false;
                        break;
                     }

                     try {
                        this.mConstraints.put(var5.mViewId, var5);
                     } catch (XmlPullParserException var10) {
                        var19 = var10;
                        boolean var24 = false;
                        break label73;
                     } catch (IOException var11) {
                        var10000 = var11;
                        boolean var23 = false;
                        break;
                     }
                  }
               } else {
                  try {
                     var3.getName();
                  } catch (XmlPullParserException var8) {
                     var19 = var8;
                     boolean var26 = false;
                     break label73;
                  } catch (IOException var9) {
                     var10000 = var9;
                     boolean var25 = false;
                     break;
                  }
               }

               try {
                  var2 = var3.next();
               } catch (XmlPullParserException var6) {
                  var19 = var6;
                  boolean var28 = false;
                  break label73;
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var27 = false;
                  break;
               }
            }
         }

         IOException var16 = var10000;
         var16.printStackTrace();
         return;
      }

      XmlPullParserException var17 = var19;
      var17.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void load(Context var1, XmlPullParser var2) {
      XmlPullParserException var91;
      label444: {
         label417: {
            int var3;
            try {
               var3 = var2.getEventType();
            } catch (XmlPullParserException var74) {
               var91 = var74;
               boolean var92 = false;
               break label444;
            } catch (IOException var75) {
               var10000 = var75;
               boolean var10001 = false;
               break label417;
            }

            ConstraintSet.Constraint var6 = null;

            label409:
            while (true) {
               if (var3 == 1) {
                  return;
               }

               if (var3 != 0) {
                  byte var4 = -1;
                  if (var3 != 2) {
                     if (var3 == 3) {
                        label402: {
                           label420: {
                              String var7;
                              label421: {
                                 label422: {
                                    label423: {
                                       try {
                                          var7 = var2.getName().toLowerCase(Locale.ROOT);
                                          switch (var7.hashCode()) {
                                             case -2075718416:
                                                break;
                                             case -190376483:
                                                break label423;
                                             case 426575017:
                                                break label422;
                                             case 2146106725:
                                                break label421;
                                             default:
                                                break label420;
                                          }
                                       } catch (XmlPullParserException var72) {
                                          var91 = var72;
                                          boolean var94 = false;
                                          break label444;
                                       } catch (IOException var73) {
                                          var10000 = var73;
                                          boolean var93 = false;
                                          break;
                                       }

                                       var83 = var4;

                                       try {
                                          if (!var7.equals("guideline")) {
                                             break label402;
                                          }
                                       } catch (XmlPullParserException var70) {
                                          var91 = var70;
                                          boolean var102 = false;
                                          break label444;
                                       } catch (IOException var71) {
                                          var10000 = var71;
                                          boolean var101 = false;
                                          break;
                                       }

                                       var83 = 3;
                                       break label402;
                                    }

                                    var83 = var4;

                                    try {
                                       if (!var7.equals("constraint")) {
                                          break label402;
                                       }
                                    } catch (XmlPullParserException var68) {
                                       var91 = var68;
                                       boolean var100 = false;
                                       break label444;
                                    } catch (IOException var69) {
                                       var10000 = var69;
                                       boolean var99 = false;
                                       break;
                                    }

                                    var83 = 1;
                                    break label402;
                                 }

                                 var83 = var4;

                                 try {
                                    if (!var7.equals("constraintoverride")) {
                                       break label402;
                                    }
                                 } catch (XmlPullParserException var66) {
                                    var91 = var66;
                                    boolean var98 = false;
                                    break label444;
                                 } catch (IOException var67) {
                                    var10000 = var67;
                                    boolean var97 = false;
                                    break;
                                 }

                                 var83 = 2;
                                 break label402;
                              }

                              var83 = var4;

                              try {
                                 if (!var7.equals("constraintset")) {
                                    break label402;
                                 }
                              } catch (XmlPullParserException var64) {
                                 var91 = var64;
                                 boolean var96 = false;
                                 break label444;
                              } catch (IOException var65) {
                                 var10000 = var65;
                                 boolean var95 = false;
                                 break;
                              }

                              var83 = 0;
                              break label402;
                           }

                           var83 = var4;
                        }

                        if (var83 == 0) {
                           return;
                        }

                        if (var83 == 1 || var83 == 2 || var83 == 3) {
                           try {
                              this.mConstraints.put(var6.mViewId, var6);
                           } catch (XmlPullParserException var42) {
                              var91 = var42;
                              boolean var104 = false;
                              break label444;
                           } catch (IOException var43) {
                              var10000 = var43;
                              boolean var103 = false;
                              break;
                           }

                           var6 = null;
                        }
                     }
                  } else {
                     label361: {
                        label424: {
                           String var90;
                           label425: {
                              label426: {
                                 label427: {
                                    label428: {
                                       label429: {
                                          label430: {
                                             label431: {
                                                label432: {
                                                   label433: {
                                                      try {
                                                         var90 = var2.getName();
                                                         switch (var90.hashCode()) {
                                                            case -2025855158:
                                                               break label425;
                                                            case -1984451626:
                                                               break;
                                                            case -1962203927:
                                                               break label433;
                                                            case -1269513683:
                                                               break label432;
                                                            case -1238332596:
                                                               break label431;
                                                            case -71750448:
                                                               break label430;
                                                            case 366511058:
                                                               break label429;
                                                            case 1331510167:
                                                               break label428;
                                                            case 1791837707:
                                                               break label427;
                                                            case 1803088381:
                                                               break label426;
                                                            default:
                                                               break label424;
                                                         }
                                                      } catch (XmlPullParserException var62) {
                                                         var91 = var62;
                                                         boolean var106 = false;
                                                         break label444;
                                                      } catch (IOException var63) {
                                                         var10000 = var63;
                                                         boolean var105 = false;
                                                         break;
                                                      }

                                                      var84 = var4;

                                                      try {
                                                         if (!var90.equals("Motion")) {
                                                            break label361;
                                                         }
                                                      } catch (XmlPullParserException var60) {
                                                         var91 = var60;
                                                         boolean var124 = false;
                                                         break label444;
                                                      } catch (IOException var61) {
                                                         var10000 = var61;
                                                         boolean var123 = false;
                                                         break;
                                                      }

                                                      var84 = 7;
                                                      break label361;
                                                   }

                                                   var84 = var4;

                                                   try {
                                                      if (!var90.equals("ConstraintOverride")) {
                                                         break label361;
                                                      }
                                                   } catch (XmlPullParserException var58) {
                                                      var91 = var58;
                                                      boolean var122 = false;
                                                      break label444;
                                                   } catch (IOException var59) {
                                                      var10000 = var59;
                                                      boolean var121 = false;
                                                      break;
                                                   }

                                                   var84 = 1;
                                                   break label361;
                                                }

                                                var84 = var4;

                                                try {
                                                   if (!var90.equals("PropertySet")) {
                                                      break label361;
                                                   }
                                                } catch (XmlPullParserException var56) {
                                                   var91 = var56;
                                                   boolean var120 = false;
                                                   break label444;
                                                } catch (IOException var57) {
                                                   var10000 = var57;
                                                   boolean var119 = false;
                                                   break;
                                                }

                                                var84 = 4;
                                                break label361;
                                             }

                                             var84 = var4;

                                             try {
                                                if (!var90.equals("Transform")) {
                                                   break label361;
                                                }
                                             } catch (XmlPullParserException var54) {
                                                var91 = var54;
                                                boolean var118 = false;
                                                break label444;
                                             } catch (IOException var55) {
                                                var10000 = var55;
                                                boolean var117 = false;
                                                break;
                                             }

                                             var84 = 5;
                                             break label361;
                                          }

                                          var84 = var4;

                                          try {
                                             if (!var90.equals("Guideline")) {
                                                break label361;
                                             }
                                          } catch (XmlPullParserException var52) {
                                             var91 = var52;
                                             boolean var116 = false;
                                             break label444;
                                          } catch (IOException var53) {
                                             var10000 = var53;
                                             boolean var115 = false;
                                             break;
                                          }

                                          var84 = 2;
                                          break label361;
                                       }

                                       var84 = var4;

                                       try {
                                          if (!var90.equals("CustomMethod")) {
                                             break label361;
                                          }
                                       } catch (XmlPullParserException var50) {
                                          var91 = var50;
                                          boolean var114 = false;
                                          break label444;
                                       } catch (IOException var51) {
                                          var10000 = var51;
                                          boolean var113 = false;
                                          break;
                                       }

                                       var84 = 9;
                                       break label361;
                                    }

                                    var84 = var4;

                                    try {
                                       if (!var90.equals("Barrier")) {
                                          break label361;
                                       }
                                    } catch (XmlPullParserException var48) {
                                       var91 = var48;
                                       boolean var112 = false;
                                       break label444;
                                    } catch (IOException var49) {
                                       var10000 = var49;
                                       boolean var111 = false;
                                       break;
                                    }

                                    var84 = 3;
                                    break label361;
                                 }

                                 var84 = var4;

                                 try {
                                    if (!var90.equals("CustomAttribute")) {
                                       break label361;
                                    }
                                 } catch (XmlPullParserException var46) {
                                    var91 = var46;
                                    boolean var110 = false;
                                    break label444;
                                 } catch (IOException var47) {
                                    var10000 = var47;
                                    boolean var109 = false;
                                    break;
                                 }

                                 var84 = 8;
                                 break label361;
                              }

                              var84 = var4;

                              try {
                                 if (!var90.equals("Constraint")) {
                                    break label361;
                                 }
                              } catch (XmlPullParserException var44) {
                                 var91 = var44;
                                 boolean var108 = false;
                                 break label444;
                              } catch (IOException var45) {
                                 var10000 = var45;
                                 boolean var107 = false;
                                 break;
                              }

                              var84 = 0;
                              break label361;
                           }

                           boolean var5;
                           try {
                              var5 = var90.equals("Layout");
                           } catch (XmlPullParserException var18) {
                              var91 = var18;
                              boolean var126 = false;
                              break label444;
                           } catch (IOException var19) {
                              var10000 = var19;
                              boolean var125 = false;
                              break;
                           }

                           var84 = var4;
                           if (var5) {
                              var84 = 6;
                           }
                           break label361;
                        }

                        var84 = var4;
                     }

                     switch (var84) {
                        case 0:
                           try {
                              var6 = this.fillFromAttributeList(var1, Xml.asAttributeSet(var2), false);
                              break;
                           } catch (XmlPullParserException var24) {
                              var91 = var24;
                              boolean var154 = false;
                              break label444;
                           } catch (IOException var25) {
                              var10000 = var25;
                              boolean var153 = false;
                              break label409;
                           }
                        case 1:
                           try {
                              var6 = this.fillFromAttributeList(var1, Xml.asAttributeSet(var2), true);
                              break;
                           } catch (XmlPullParserException var26) {
                              var91 = var26;
                              boolean var152 = false;
                              break label444;
                           } catch (IOException var27) {
                              var10000 = var27;
                              boolean var151 = false;
                              break label409;
                           }
                        case 2:
                           try {
                              var6 = this.fillFromAttributeList(var1, Xml.asAttributeSet(var2), false);
                              var6.layout.mIsGuideline = true;
                              var6.layout.mApply = true;
                              break;
                           } catch (XmlPullParserException var28) {
                              var91 = var28;
                              boolean var150 = false;
                              break label444;
                           } catch (IOException var29) {
                              var10000 = var29;
                              boolean var149 = false;
                              break label409;
                           }
                        case 3:
                           try {
                              var6 = this.fillFromAttributeList(var1, Xml.asAttributeSet(var2), false);
                              var6.layout.mHelperType = 1;
                              break;
                           } catch (XmlPullParserException var30) {
                              var91 = var30;
                              boolean var148 = false;
                              break label444;
                           } catch (IOException var31) {
                              var10000 = var31;
                              boolean var147 = false;
                              break label409;
                           }
                        case 4:
                           if (var6 == null) {
                              try {
                                 StringBuilder var80 = new StringBuilder();
                                 var80.append("XML parser error must be within a Constraint ");
                                 var80.append(var2.getLineNumber());
                                 RuntimeException var89 = new RuntimeException(var80.toString());
                                 throw var89;
                              } catch (XmlPullParserException var16) {
                                 var91 = var16;
                                 boolean var146 = false;
                                 break label444;
                              } catch (IOException var17) {
                                 var10000 = var17;
                                 boolean var145 = false;
                                 break label409;
                              }
                           }

                           try {
                              var6.propertySet.fillFromAttributeList(var1, Xml.asAttributeSet(var2));
                              break;
                           } catch (XmlPullParserException var32) {
                              var91 = var32;
                              boolean var144 = false;
                              break label444;
                           } catch (IOException var33) {
                              var10000 = var33;
                              boolean var143 = false;
                              break label409;
                           }
                        case 5:
                           if (var6 == null) {
                              try {
                                 StringBuilder var79 = new StringBuilder();
                                 var79.append("XML parser error must be within a Constraint ");
                                 var79.append(var2.getLineNumber());
                                 RuntimeException var88 = new RuntimeException(var79.toString());
                                 throw var88;
                              } catch (XmlPullParserException var14) {
                                 var91 = var14;
                                 boolean var142 = false;
                                 break label444;
                              } catch (IOException var15) {
                                 var10000 = var15;
                                 boolean var141 = false;
                                 break label409;
                              }
                           }

                           try {
                              var6.transform.fillFromAttributeList(var1, Xml.asAttributeSet(var2));
                              break;
                           } catch (XmlPullParserException var34) {
                              var91 = var34;
                              boolean var140 = false;
                              break label444;
                           } catch (IOException var35) {
                              var10000 = var35;
                              boolean var139 = false;
                              break label409;
                           }
                        case 6:
                           if (var6 == null) {
                              try {
                                 StringBuilder var78 = new StringBuilder();
                                 var78.append("XML parser error must be within a Constraint ");
                                 var78.append(var2.getLineNumber());
                                 RuntimeException var87 = new RuntimeException(var78.toString());
                                 throw var87;
                              } catch (XmlPullParserException var12) {
                                 var91 = var12;
                                 boolean var138 = false;
                                 break label444;
                              } catch (IOException var13) {
                                 var10000 = var13;
                                 boolean var137 = false;
                                 break label409;
                              }
                           }

                           try {
                              var6.layout.fillFromAttributeList(var1, Xml.asAttributeSet(var2));
                              break;
                           } catch (XmlPullParserException var36) {
                              var91 = var36;
                              boolean var136 = false;
                              break label444;
                           } catch (IOException var37) {
                              var10000 = var37;
                              boolean var135 = false;
                              break label409;
                           }
                        case 7:
                           if (var6 == null) {
                              try {
                                 StringBuilder var77 = new StringBuilder();
                                 var77.append("XML parser error must be within a Constraint ");
                                 var77.append(var2.getLineNumber());
                                 RuntimeException var86 = new RuntimeException(var77.toString());
                                 throw var86;
                              } catch (XmlPullParserException var10) {
                                 var91 = var10;
                                 boolean var134 = false;
                                 break label444;
                              } catch (IOException var11) {
                                 var10000 = var11;
                                 boolean var133 = false;
                                 break label409;
                              }
                           }

                           try {
                              var6.motion.fillFromAttributeList(var1, Xml.asAttributeSet(var2));
                              break;
                           } catch (XmlPullParserException var38) {
                              var91 = var38;
                              boolean var132 = false;
                              break label444;
                           } catch (IOException var39) {
                              var10000 = var39;
                              boolean var131 = false;
                              break label409;
                           }
                        case 8:
                        case 9:
                           if (var6 == null) {
                              try {
                                 StringBuilder var76 = new StringBuilder();
                                 var76.append("XML parser error must be within a Constraint ");
                                 var76.append(var2.getLineNumber());
                                 RuntimeException var85 = new RuntimeException(var76.toString());
                                 throw var85;
                              } catch (XmlPullParserException var8) {
                                 var91 = var8;
                                 boolean var130 = false;
                                 break label444;
                              } catch (IOException var9) {
                                 var10000 = var9;
                                 boolean var129 = false;
                                 break label409;
                              }
                           }

                           try {
                              ConstraintAttribute.parse(var1, var2, var6.mCustomConstraints);
                           } catch (XmlPullParserException var40) {
                              var91 = var40;
                              boolean var128 = false;
                              break label444;
                           } catch (IOException var41) {
                              var10000 = var41;
                              boolean var127 = false;
                              break label409;
                           }
                     }
                  }
               } else {
                  try {
                     var2.getName();
                  } catch (XmlPullParserException var22) {
                     var91 = var22;
                     boolean var156 = false;
                     break label444;
                  } catch (IOException var23) {
                     var10000 = var23;
                     boolean var155 = false;
                     break;
                  }
               }

               try {
                  var3 = var2.next();
               } catch (XmlPullParserException var20) {
                  var91 = var20;
                  boolean var158 = false;
                  break label444;
               } catch (IOException var21) {
                  var10000 = var21;
                  boolean var157 = false;
                  break;
               }
            }
         }

         IOException var81 = var10000;
         var81.printStackTrace();
         return;
      }

      XmlPullParserException var82 = var91;
      var82.printStackTrace();
   }

   public void parseColorAttributes(ConstraintSet.Constraint var1, String var2) {
      String[] var5 = var2.split(",");

      for (int var3 = 0; var3 < var5.length; var3++) {
         String[] var4 = var5[var3].split("=");
         if (var4.length != 2) {
            StringBuilder var6 = new StringBuilder();
            var6.append(" Unable to parse ");
            var6.append(var5[var3]);
            Log.w("ConstraintSet", var6.toString());
         } else {
            var1.setColorValue(var4[0], Color.parseColor(var4[1]));
         }
      }
   }

   public void parseFloatAttributes(ConstraintSet.Constraint var1, String var2) {
      String[] var5 = var2.split(",");

      for (int var3 = 0; var3 < var5.length; var3++) {
         String[] var4 = var5[var3].split("=");
         if (var4.length != 2) {
            StringBuilder var6 = new StringBuilder();
            var6.append(" Unable to parse ");
            var6.append(var5[var3]);
            Log.w("ConstraintSet", var6.toString());
         } else {
            var1.setFloatValue(var4[0], Float.parseFloat(var4[1]));
         }
      }
   }

   public void parseIntAttributes(ConstraintSet.Constraint var1, String var2) {
      String[] var5 = var2.split(",");

      for (int var3 = 0; var3 < var5.length; var3++) {
         String[] var4 = var5[var3].split("=");
         if (var4.length != 2) {
            StringBuilder var6 = new StringBuilder();
            var6.append(" Unable to parse ");
            var6.append(var5[var3]);
            Log.w("ConstraintSet", var6.toString());
         } else {
            var1.setFloatValue(var4[0], (float)Integer.decode(var4[1]).intValue());
         }
      }
   }

   public void parseStringAttributes(ConstraintSet.Constraint var1, String var2) {
      String[] var6 = splitString(var2);

      for (int var3 = 0; var3 < var6.length; var3++) {
         String[] var4 = var6[var3].split("=");
         StringBuilder var5 = new StringBuilder();
         var5.append(" Unable to parse ");
         var5.append(var6[var3]);
         Log.w("ConstraintSet", var5.toString());
         var1.setStringValue(var4[0], var4[1]);
      }
   }

   public void readFallback(ConstraintLayout var1) {
      int var5 = var1.getChildCount();

      for (int var4 = 0; var4 < var5; var4++) {
         View var8 = var1.getChildAt(var4);
         ConstraintLayout.LayoutParams var9 = (ConstraintLayout.LayoutParams)var8.getLayoutParams();
         int var6 = var8.getId();
         if (this.mForceId && var6 == -1) {
            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
         }

         if (!this.mConstraints.containsKey(var6)) {
            this.mConstraints.put(var6, new ConstraintSet.Constraint());
         }

         ConstraintSet.Constraint var7 = this.mConstraints.get(var6);
         if (var7 != null) {
            if (!var7.layout.mApply) {
               var7.fillFrom(var6, var9);
               if (var8 instanceof ConstraintHelper) {
                  var7.layout.mReferenceIds = ((ConstraintHelper)var8).getReferencedIds();
                  if (var8 instanceof Barrier) {
                     Barrier var10 = (Barrier)var8;
                     var7.layout.mBarrierAllowsGoneWidgets = var10.getAllowsGoneWidget();
                     var7.layout.mBarrierDirection = var10.getType();
                     var7.layout.mBarrierMargin = var10.getMargin();
                  }
               }

               var7.layout.mApply = true;
            }

            if (!var7.propertySet.mApply) {
               var7.propertySet.visibility = var8.getVisibility();
               var7.propertySet.alpha = var8.getAlpha();
               var7.propertySet.mApply = true;
            }

            if (VERSION.SDK_INT >= 17 && !var7.transform.mApply) {
               var7.transform.mApply = true;
               var7.transform.rotation = var8.getRotation();
               var7.transform.rotationX = var8.getRotationX();
               var7.transform.rotationY = var8.getRotationY();
               var7.transform.scaleX = var8.getScaleX();
               var7.transform.scaleY = var8.getScaleY();
               float var3 = var8.getPivotX();
               float var2 = var8.getPivotY();
               if ((double)var3 != 0.0 || (double)var2 != 0.0) {
                  var7.transform.transformPivotX = var3;
                  var7.transform.transformPivotY = var2;
               }

               var7.transform.translationX = var8.getTranslationX();
               var7.transform.translationY = var8.getTranslationY();
               if (VERSION.SDK_INT >= 21) {
                  var7.transform.translationZ = var8.getTranslationZ();
                  if (var7.transform.applyElevation) {
                     var7.transform.elevation = var8.getElevation();
                  }
               }
            }
         }
      }
   }

   public void readFallback(ConstraintSet var1) {
      for (Integer var4 : var1.mConstraints.keySet()) {
         int var2 = var4;
         ConstraintSet.Constraint var5 = var1.mConstraints.get(var4);
         if (!this.mConstraints.containsKey(var2)) {
            this.mConstraints.put(var2, new ConstraintSet.Constraint());
         }

         ConstraintSet.Constraint var6 = this.mConstraints.get(var2);
         if (var6 != null) {
            if (!var6.layout.mApply) {
               var6.layout.copyFrom(var5.layout);
            }

            if (!var6.propertySet.mApply) {
               var6.propertySet.copyFrom(var5.propertySet);
            }

            if (!var6.transform.mApply) {
               var6.transform.copyFrom(var5.transform);
            }

            if (!var6.motion.mApply) {
               var6.motion.copyFrom(var5.motion);
            }

            for (String var7 : var5.mCustomConstraints.keySet()) {
               if (!var6.mCustomConstraints.containsKey(var7)) {
                  var6.mCustomConstraints.put(var7, var5.mCustomConstraints.get(var7));
               }
            }
         }
      }
   }

   public void removeAttribute(String var1) {
      this.mSavedAttributes.remove(var1);
   }

   public void removeFromHorizontalChain(int var1) {
      if (this.mConstraints.containsKey(var1)) {
         ConstraintSet.Constraint var5 = this.mConstraints.get(var1);
         if (var5 == null) {
            return;
         }

         int var2 = var5.layout.leftToRight;
         int var3 = var5.layout.rightToLeft;
         if (var2 == -1 && var3 == -1) {
            int var4 = var5.layout.startToEnd;
            var3 = var5.layout.endToStart;
            if (var4 != -1 || var3 != -1) {
               if (var4 != -1 && var3 != -1) {
                  this.connect(var4, 7, var3, 6, 0);
                  this.connect(var3, 6, var2, 7, 0);
               } else if (var3 != -1) {
                  if (var5.layout.rightToRight != -1) {
                     this.connect(var2, 7, var5.layout.rightToRight, 7, 0);
                  } else if (var5.layout.leftToLeft != -1) {
                     this.connect(var3, 6, var5.layout.leftToLeft, 6, 0);
                  }
               }
            }

            this.clear(var1, 6);
            this.clear(var1, 7);
         } else {
            if (var2 != -1 && var3 != -1) {
               this.connect(var2, 2, var3, 1, 0);
               this.connect(var3, 1, var2, 2, 0);
            } else if (var5.layout.rightToRight != -1) {
               this.connect(var2, 2, var5.layout.rightToRight, 2, 0);
            } else if (var5.layout.leftToLeft != -1) {
               this.connect(var3, 1, var5.layout.leftToLeft, 1, 0);
            }

            this.clear(var1, 1);
            this.clear(var1, 2);
         }
      }
   }

   public void removeFromVerticalChain(int var1) {
      if (this.mConstraints.containsKey(var1)) {
         ConstraintSet.Constraint var4 = this.mConstraints.get(var1);
         if (var4 == null) {
            return;
         }

         int var3 = var4.layout.topToBottom;
         int var2 = var4.layout.bottomToTop;
         if (var3 != -1 || var2 != -1) {
            if (var3 != -1 && var2 != -1) {
               this.connect(var3, 4, var2, 3, 0);
               this.connect(var2, 3, var3, 4, 0);
            } else if (var4.layout.bottomToBottom != -1) {
               this.connect(var3, 4, var4.layout.bottomToBottom, 4, 0);
            } else if (var4.layout.topToTop != -1) {
               this.connect(var2, 3, var4.layout.topToTop, 3, 0);
            }
         }
      }

      this.clear(var1, 3);
      this.clear(var1, 4);
   }

   public void setAlpha(int var1, float var2) {
      this.get(var1).propertySet.alpha = var2;
   }

   public void setApplyElevation(int var1, boolean var2) {
      if (VERSION.SDK_INT >= 21) {
         this.get(var1).transform.applyElevation = var2;
      }
   }

   public void setBarrierType(int var1, int var2) {
      this.get(var1).layout.mHelperType = var2;
   }

   public void setColorValue(int var1, String var2, int var3) {
      this.get(var1).setColorValue(var2, var3);
   }

   public void setDimensionRatio(int var1, String var2) {
      this.get(var1).layout.dimensionRatio = var2;
   }

   public void setEditorAbsoluteX(int var1, int var2) {
      this.get(var1).layout.editorAbsoluteX = var2;
   }

   public void setEditorAbsoluteY(int var1, int var2) {
      this.get(var1).layout.editorAbsoluteY = var2;
   }

   public void setElevation(int var1, float var2) {
      if (VERSION.SDK_INT >= 21) {
         this.get(var1).transform.elevation = var2;
         this.get(var1).transform.applyElevation = true;
      }
   }

   public void setFloatValue(int var1, String var2, float var3) {
      this.get(var1).setFloatValue(var2, var3);
   }

   public void setForceId(boolean var1) {
      this.mForceId = var1;
   }

   public void setGoneMargin(int var1, int var2, int var3) {
      ConstraintSet.Constraint var4 = this.get(var1);
      switch (var2) {
         case 1:
            var4.layout.goneLeftMargin = var3;
            break;
         case 2:
            var4.layout.goneRightMargin = var3;
            break;
         case 3:
            var4.layout.goneTopMargin = var3;
            break;
         case 4:
            var4.layout.goneBottomMargin = var3;
            break;
         case 5:
            var4.layout.goneBaselineMargin = var3;
            break;
         case 6:
            var4.layout.goneStartMargin = var3;
            break;
         case 7:
            var4.layout.goneEndMargin = var3;
            break;
         default:
            throw new IllegalArgumentException("unknown constraint");
      }
   }

   public void setGuidelineBegin(int var1, int var2) {
      this.get(var1).layout.guideBegin = var2;
      this.get(var1).layout.guideEnd = -1;
      this.get(var1).layout.guidePercent = -1.0F;
   }

   public void setGuidelineEnd(int var1, int var2) {
      this.get(var1).layout.guideEnd = var2;
      this.get(var1).layout.guideBegin = -1;
      this.get(var1).layout.guidePercent = -1.0F;
   }

   public void setGuidelinePercent(int var1, float var2) {
      this.get(var1).layout.guidePercent = var2;
      this.get(var1).layout.guideEnd = -1;
      this.get(var1).layout.guideBegin = -1;
   }

   public void setHorizontalBias(int var1, float var2) {
      this.get(var1).layout.horizontalBias = var2;
   }

   public void setHorizontalChainStyle(int var1, int var2) {
      this.get(var1).layout.horizontalChainStyle = var2;
   }

   public void setHorizontalWeight(int var1, float var2) {
      this.get(var1).layout.horizontalWeight = var2;
   }

   public void setIntValue(int var1, String var2, int var3) {
      this.get(var1).setIntValue(var2, var3);
   }

   public void setLayoutWrapBehavior(int var1, int var2) {
      if (var2 >= 0 && var2 <= 3) {
         this.get(var1).layout.mWrapBehavior = var2;
      }
   }

   public void setMargin(int var1, int var2, int var3) {
      ConstraintSet.Constraint var4 = this.get(var1);
      switch (var2) {
         case 1:
            var4.layout.leftMargin = var3;
            break;
         case 2:
            var4.layout.rightMargin = var3;
            break;
         case 3:
            var4.layout.topMargin = var3;
            break;
         case 4:
            var4.layout.bottomMargin = var3;
            break;
         case 5:
            var4.layout.baselineMargin = var3;
            break;
         case 6:
            var4.layout.startMargin = var3;
            break;
         case 7:
            var4.layout.endMargin = var3;
            break;
         default:
            throw new IllegalArgumentException("unknown constraint");
      }
   }

   public void setReferencedIds(int var1, int... var2) {
      this.get(var1).layout.mReferenceIds = var2;
   }

   public void setRotation(int var1, float var2) {
      this.get(var1).transform.rotation = var2;
   }

   public void setRotationX(int var1, float var2) {
      this.get(var1).transform.rotationX = var2;
   }

   public void setRotationY(int var1, float var2) {
      this.get(var1).transform.rotationY = var2;
   }

   public void setScaleX(int var1, float var2) {
      this.get(var1).transform.scaleX = var2;
   }

   public void setScaleY(int var1, float var2) {
      this.get(var1).transform.scaleY = var2;
   }

   public void setStringValue(int var1, String var2, String var3) {
      this.get(var1).setStringValue(var2, var3);
   }

   public void setTransformPivot(int var1, float var2, float var3) {
      ConstraintSet.Constraint var4 = this.get(var1);
      var4.transform.transformPivotY = var3;
      var4.transform.transformPivotX = var2;
   }

   public void setTransformPivotX(int var1, float var2) {
      this.get(var1).transform.transformPivotX = var2;
   }

   public void setTransformPivotY(int var1, float var2) {
      this.get(var1).transform.transformPivotY = var2;
   }

   public void setTranslation(int var1, float var2, float var3) {
      ConstraintSet.Constraint var4 = this.get(var1);
      var4.transform.translationX = var2;
      var4.transform.translationY = var3;
   }

   public void setTranslationX(int var1, float var2) {
      this.get(var1).transform.translationX = var2;
   }

   public void setTranslationY(int var1, float var2) {
      this.get(var1).transform.translationY = var2;
   }

   public void setTranslationZ(int var1, float var2) {
      if (VERSION.SDK_INT >= 21) {
         this.get(var1).transform.translationZ = var2;
      }
   }

   public void setValidateOnParse(boolean var1) {
      this.mValidate = var1;
   }

   public void setVerticalBias(int var1, float var2) {
      this.get(var1).layout.verticalBias = var2;
   }

   public void setVerticalChainStyle(int var1, int var2) {
      this.get(var1).layout.verticalChainStyle = var2;
   }

   public void setVerticalWeight(int var1, float var2) {
      this.get(var1).layout.verticalWeight = var2;
   }

   public void setVisibility(int var1, int var2) {
      this.get(var1).propertySet.visibility = var2;
   }

   public void setVisibilityMode(int var1, int var2) {
      this.get(var1).propertySet.mVisibilityMode = var2;
   }

   public void writeState(Writer var1, ConstraintLayout var2, int var3) throws IOException {
      var1.write("\n---------------------------------------------\n");
      if ((var3 & 1) == 1) {
         new ConstraintSet.WriteXmlEngine(this, var1, var2, var3).writeLayout();
      } else {
         new ConstraintSet.WriteJsonEngine(this, var1, var2, var3).writeLayout();
      }

      var1.write("\n---------------------------------------------\n");
   }

   public static class Constraint {
      public final ConstraintSet.Layout layout;
      public HashMap<String, ConstraintAttribute> mCustomConstraints;
      ConstraintSet.Constraint.Delta mDelta;
      String mTargetString;
      int mViewId;
      public final ConstraintSet.Motion motion;
      public final ConstraintSet.PropertySet propertySet = new ConstraintSet.PropertySet();
      public final ConstraintSet.Transform transform;

      public Constraint() {
         this.motion = new ConstraintSet.Motion();
         this.layout = new ConstraintSet.Layout();
         this.transform = new ConstraintSet.Transform();
         this.mCustomConstraints = new HashMap<>();
      }

      private void fillFrom(int var1, ConstraintLayout.LayoutParams var2) {
         this.mViewId = var1;
         this.layout.leftToLeft = var2.leftToLeft;
         this.layout.leftToRight = var2.leftToRight;
         this.layout.rightToLeft = var2.rightToLeft;
         this.layout.rightToRight = var2.rightToRight;
         this.layout.topToTop = var2.topToTop;
         this.layout.topToBottom = var2.topToBottom;
         this.layout.bottomToTop = var2.bottomToTop;
         this.layout.bottomToBottom = var2.bottomToBottom;
         this.layout.baselineToBaseline = var2.baselineToBaseline;
         this.layout.baselineToTop = var2.baselineToTop;
         this.layout.baselineToBottom = var2.baselineToBottom;
         this.layout.startToEnd = var2.startToEnd;
         this.layout.startToStart = var2.startToStart;
         this.layout.endToStart = var2.endToStart;
         this.layout.endToEnd = var2.endToEnd;
         this.layout.horizontalBias = var2.horizontalBias;
         this.layout.verticalBias = var2.verticalBias;
         this.layout.dimensionRatio = var2.dimensionRatio;
         this.layout.circleConstraint = var2.circleConstraint;
         this.layout.circleRadius = var2.circleRadius;
         this.layout.circleAngle = var2.circleAngle;
         this.layout.editorAbsoluteX = var2.editorAbsoluteX;
         this.layout.editorAbsoluteY = var2.editorAbsoluteY;
         this.layout.orientation = var2.orientation;
         this.layout.guidePercent = var2.guidePercent;
         this.layout.guideBegin = var2.guideBegin;
         this.layout.guideEnd = var2.guideEnd;
         this.layout.mWidth = var2.width;
         this.layout.mHeight = var2.height;
         this.layout.leftMargin = var2.leftMargin;
         this.layout.rightMargin = var2.rightMargin;
         this.layout.topMargin = var2.topMargin;
         this.layout.bottomMargin = var2.bottomMargin;
         this.layout.baselineMargin = var2.baselineMargin;
         this.layout.verticalWeight = var2.verticalWeight;
         this.layout.horizontalWeight = var2.horizontalWeight;
         this.layout.verticalChainStyle = var2.verticalChainStyle;
         this.layout.horizontalChainStyle = var2.horizontalChainStyle;
         this.layout.constrainedWidth = var2.constrainedWidth;
         this.layout.constrainedHeight = var2.constrainedHeight;
         this.layout.widthDefault = var2.matchConstraintDefaultWidth;
         this.layout.heightDefault = var2.matchConstraintDefaultHeight;
         this.layout.widthMax = var2.matchConstraintMaxWidth;
         this.layout.heightMax = var2.matchConstraintMaxHeight;
         this.layout.widthMin = var2.matchConstraintMinWidth;
         this.layout.heightMin = var2.matchConstraintMinHeight;
         this.layout.widthPercent = var2.matchConstraintPercentWidth;
         this.layout.heightPercent = var2.matchConstraintPercentHeight;
         this.layout.mConstraintTag = var2.constraintTag;
         this.layout.goneTopMargin = var2.goneTopMargin;
         this.layout.goneBottomMargin = var2.goneBottomMargin;
         this.layout.goneLeftMargin = var2.goneLeftMargin;
         this.layout.goneRightMargin = var2.goneRightMargin;
         this.layout.goneStartMargin = var2.goneStartMargin;
         this.layout.goneEndMargin = var2.goneEndMargin;
         this.layout.goneBaselineMargin = var2.goneBaselineMargin;
         this.layout.mWrapBehavior = var2.wrapBehaviorInParent;
         if (VERSION.SDK_INT >= 17) {
            this.layout.endMargin = var2.getMarginEnd();
            this.layout.startMargin = var2.getMarginStart();
         }
      }

      private void fillFromConstraints(int var1, Constraints.LayoutParams var2) {
         this.fillFrom(var1, var2);
         this.propertySet.alpha = var2.alpha;
         this.transform.rotation = var2.rotation;
         this.transform.rotationX = var2.rotationX;
         this.transform.rotationY = var2.rotationY;
         this.transform.scaleX = var2.scaleX;
         this.transform.scaleY = var2.scaleY;
         this.transform.transformPivotX = var2.transformPivotX;
         this.transform.transformPivotY = var2.transformPivotY;
         this.transform.translationX = var2.translationX;
         this.transform.translationY = var2.translationY;
         this.transform.translationZ = var2.translationZ;
         this.transform.elevation = var2.elevation;
         this.transform.applyElevation = var2.applyElevation;
      }

      private void fillFromConstraints(ConstraintHelper var1, int var2, Constraints.LayoutParams var3) {
         this.fillFromConstraints(var2, var3);
         if (var1 instanceof Barrier) {
            this.layout.mHelperType = 1;
            Barrier var4 = (Barrier)var1;
            this.layout.mBarrierDirection = var4.getType();
            this.layout.mReferenceIds = var4.getReferencedIds();
            this.layout.mBarrierMargin = var4.getMargin();
         }
      }

      private ConstraintAttribute get(String var1, ConstraintAttribute.AttributeType var2) {
         ConstraintAttribute var3;
         if (this.mCustomConstraints.containsKey(var1)) {
            var3 = this.mCustomConstraints.get(var1);
            if (var3.getType() != var2) {
               StringBuilder var4 = new StringBuilder();
               var4.append("ConstraintAttribute is already a ");
               var4.append(var3.getType().name());
               throw new IllegalArgumentException(var4.toString());
            }
         } else {
            ConstraintAttribute var5 = new ConstraintAttribute(var1, var2);
            this.mCustomConstraints.put(var1, var5);
            var3 = var5;
         }

         return var3;
      }

      private void setColorValue(String var1, int var2) {
         this.get(var1, ConstraintAttribute.AttributeType.COLOR_TYPE).setColorValue(var2);
      }

      private void setFloatValue(String var1, float var2) {
         this.get(var1, ConstraintAttribute.AttributeType.FLOAT_TYPE).setFloatValue(var2);
      }

      private void setIntValue(String var1, int var2) {
         this.get(var1, ConstraintAttribute.AttributeType.INT_TYPE).setIntValue(var2);
      }

      private void setStringValue(String var1, String var2) {
         this.get(var1, ConstraintAttribute.AttributeType.STRING_TYPE).setStringValue(var2);
      }

      public void applyDelta(ConstraintSet.Constraint var1) {
         ConstraintSet.Constraint.Delta var2 = this.mDelta;
         if (var2 != null) {
            var2.applyDelta(var1);
         }
      }

      public void applyTo(ConstraintLayout.LayoutParams var1) {
         var1.leftToLeft = this.layout.leftToLeft;
         var1.leftToRight = this.layout.leftToRight;
         var1.rightToLeft = this.layout.rightToLeft;
         var1.rightToRight = this.layout.rightToRight;
         var1.topToTop = this.layout.topToTop;
         var1.topToBottom = this.layout.topToBottom;
         var1.bottomToTop = this.layout.bottomToTop;
         var1.bottomToBottom = this.layout.bottomToBottom;
         var1.baselineToBaseline = this.layout.baselineToBaseline;
         var1.baselineToTop = this.layout.baselineToTop;
         var1.baselineToBottom = this.layout.baselineToBottom;
         var1.startToEnd = this.layout.startToEnd;
         var1.startToStart = this.layout.startToStart;
         var1.endToStart = this.layout.endToStart;
         var1.endToEnd = this.layout.endToEnd;
         var1.leftMargin = this.layout.leftMargin;
         var1.rightMargin = this.layout.rightMargin;
         var1.topMargin = this.layout.topMargin;
         var1.bottomMargin = this.layout.bottomMargin;
         var1.goneStartMargin = this.layout.goneStartMargin;
         var1.goneEndMargin = this.layout.goneEndMargin;
         var1.goneTopMargin = this.layout.goneTopMargin;
         var1.goneBottomMargin = this.layout.goneBottomMargin;
         var1.horizontalBias = this.layout.horizontalBias;
         var1.verticalBias = this.layout.verticalBias;
         var1.circleConstraint = this.layout.circleConstraint;
         var1.circleRadius = this.layout.circleRadius;
         var1.circleAngle = this.layout.circleAngle;
         var1.dimensionRatio = this.layout.dimensionRatio;
         var1.editorAbsoluteX = this.layout.editorAbsoluteX;
         var1.editorAbsoluteY = this.layout.editorAbsoluteY;
         var1.verticalWeight = this.layout.verticalWeight;
         var1.horizontalWeight = this.layout.horizontalWeight;
         var1.verticalChainStyle = this.layout.verticalChainStyle;
         var1.horizontalChainStyle = this.layout.horizontalChainStyle;
         var1.constrainedWidth = this.layout.constrainedWidth;
         var1.constrainedHeight = this.layout.constrainedHeight;
         var1.matchConstraintDefaultWidth = this.layout.widthDefault;
         var1.matchConstraintDefaultHeight = this.layout.heightDefault;
         var1.matchConstraintMaxWidth = this.layout.widthMax;
         var1.matchConstraintMaxHeight = this.layout.heightMax;
         var1.matchConstraintMinWidth = this.layout.widthMin;
         var1.matchConstraintMinHeight = this.layout.heightMin;
         var1.matchConstraintPercentWidth = this.layout.widthPercent;
         var1.matchConstraintPercentHeight = this.layout.heightPercent;
         var1.orientation = this.layout.orientation;
         var1.guidePercent = this.layout.guidePercent;
         var1.guideBegin = this.layout.guideBegin;
         var1.guideEnd = this.layout.guideEnd;
         var1.width = this.layout.mWidth;
         var1.height = this.layout.mHeight;
         if (this.layout.mConstraintTag != null) {
            var1.constraintTag = this.layout.mConstraintTag;
         }

         var1.wrapBehaviorInParent = this.layout.mWrapBehavior;
         if (VERSION.SDK_INT >= 17) {
            var1.setMarginStart(this.layout.startMargin);
            var1.setMarginEnd(this.layout.endMargin);
         }

         var1.validate();
      }

      public ConstraintSet.Constraint clone() {
         ConstraintSet.Constraint var1 = new ConstraintSet.Constraint();
         var1.layout.copyFrom(this.layout);
         var1.motion.copyFrom(this.motion);
         var1.propertySet.copyFrom(this.propertySet);
         var1.transform.copyFrom(this.transform);
         var1.mViewId = this.mViewId;
         var1.mDelta = this.mDelta;
         return var1;
      }

      public void printDelta(String var1) {
         ConstraintSet.Constraint.Delta var2 = this.mDelta;
         if (var2 != null) {
            var2.printDelta(var1);
         } else {
            Log.v(var1, "DELTA IS NULL");
         }
      }

      static class Delta {
         private static final int INITIAL_BOOLEAN = 4;
         private static final int INITIAL_FLOAT = 10;
         private static final int INITIAL_INT = 10;
         private static final int INITIAL_STRING = 5;
         int mCountBoolean;
         int mCountFloat;
         int mCountInt;
         int mCountString;
         int[] mTypeBoolean;
         int[] mTypeFloat;
         int[] mTypeInt = new int[10];
         int[] mTypeString;
         boolean[] mValueBoolean;
         float[] mValueFloat;
         int[] mValueInt = new int[10];
         String[] mValueString;

         Delta() {
            this.mCountInt = 0;
            this.mTypeFloat = new int[10];
            this.mValueFloat = new float[10];
            this.mCountFloat = 0;
            this.mTypeString = new int[5];
            this.mValueString = new String[5];
            this.mCountString = 0;
            this.mTypeBoolean = new int[4];
            this.mValueBoolean = new boolean[4];
            this.mCountBoolean = 0;
         }

         void add(int var1, float var2) {
            int var3 = this.mCountFloat;
            int[] var4 = this.mTypeFloat;
            if (var3 >= var4.length) {
               this.mTypeFloat = Arrays.copyOf(var4, var4.length * 2);
               float[] var6 = this.mValueFloat;
               this.mValueFloat = Arrays.copyOf(var6, var6.length * 2);
            }

            var4 = this.mTypeFloat;
            var3 = this.mCountFloat;
            var4[var3] = var1;
            float[] var8 = this.mValueFloat;
            this.mCountFloat = var3 + 1;
            var8[var3] = var2;
         }

         void add(int var1, int var2) {
            int var3 = this.mCountInt;
            int[] var4 = this.mTypeInt;
            if (var3 >= var4.length) {
               this.mTypeInt = Arrays.copyOf(var4, var4.length * 2);
               var4 = this.mValueInt;
               this.mValueInt = Arrays.copyOf(var4, var4.length * 2);
            }

            var4 = this.mTypeInt;
            var3 = this.mCountInt;
            var4[var3] = var1;
            var4 = this.mValueInt;
            this.mCountInt = var3 + 1;
            var4[var3] = var2;
         }

         void add(int var1, String var2) {
            int var3 = this.mCountString;
            int[] var4 = this.mTypeString;
            if (var3 >= var4.length) {
               this.mTypeString = Arrays.copyOf(var4, var4.length * 2);
               String[] var6 = this.mValueString;
               this.mValueString = Arrays.copyOf(var6, var6.length * 2);
            }

            var4 = this.mTypeString;
            var3 = this.mCountString;
            var4[var3] = var1;
            String[] var8 = this.mValueString;
            this.mCountString = var3 + 1;
            var8[var3] = var2;
         }

         void add(int var1, boolean var2) {
            int var3 = this.mCountBoolean;
            int[] var4 = this.mTypeBoolean;
            if (var3 >= var4.length) {
               this.mTypeBoolean = Arrays.copyOf(var4, var4.length * 2);
               boolean[] var6 = this.mValueBoolean;
               this.mValueBoolean = Arrays.copyOf(var6, var6.length * 2);
            }

            var4 = this.mTypeBoolean;
            var3 = this.mCountBoolean;
            var4[var3] = var1;
            boolean[] var8 = this.mValueBoolean;
            this.mCountBoolean = var3 + 1;
            var8[var3] = var2;
         }

         void applyDelta(ConstraintSet.Constraint var1) {
            byte var4 = 0;

            for (int var2 = 0; var2 < this.mCountInt; var2++) {
               ConstraintSet.setDeltaValue(var1, this.mTypeInt[var2], this.mValueInt[var2]);
            }

            for (int var5 = 0; var5 < this.mCountFloat; var5++) {
               ConstraintSet.setDeltaValue(var1, this.mTypeFloat[var5], this.mValueFloat[var5]);
            }

            int var3 = 0;

            while (true) {
               int var6 = var4;
               if (var3 >= this.mCountString) {
                  while (var6 < this.mCountBoolean) {
                     ConstraintSet.setDeltaValue(var1, this.mTypeBoolean[var6], this.mValueBoolean[var6]);
                     var6++;
                  }

                  return;
               }

               ConstraintSet.setDeltaValue(var1, this.mTypeString[var3], this.mValueString[var3]);
               var3++;
            }
         }

         void printDelta(String var1) {
            Log.v(var1, "int");
            byte var3 = 0;

            for (int var2 = 0; var2 < this.mCountInt; var2++) {
               StringBuilder var4 = new StringBuilder();
               var4.append(this.mTypeInt[var2]);
               var4.append(" = ");
               var4.append(this.mValueInt[var2]);
               Log.v(var1, var4.toString());
            }

            Log.v(var1, "float");

            for (int var5 = 0; var5 < this.mCountFloat; var5++) {
               StringBuilder var8 = new StringBuilder();
               var8.append(this.mTypeFloat[var5]);
               var8.append(" = ");
               var8.append(this.mValueFloat[var5]);
               Log.v(var1, var8.toString());
            }

            Log.v(var1, "strings");

            for (int var6 = 0; var6 < this.mCountString; var6++) {
               StringBuilder var9 = new StringBuilder();
               var9.append(this.mTypeString[var6]);
               var9.append(" = ");
               var9.append(this.mValueString[var6]);
               Log.v(var1, var9.toString());
            }

            Log.v(var1, "boolean");

            for (int var7 = var3; var7 < this.mCountBoolean; var7++) {
               StringBuilder var10 = new StringBuilder();
               var10.append(this.mTypeBoolean[var7]);
               var10.append(" = ");
               var10.append(this.mValueBoolean[var7]);
               Log.v(var1, var10.toString());
            }
         }
      }
   }

   public static class Layout {
      private static final int BARRIER_ALLOWS_GONE_WIDGETS = 75;
      private static final int BARRIER_DIRECTION = 72;
      private static final int BARRIER_MARGIN = 73;
      private static final int BASELINE_MARGIN = 80;
      private static final int BASELINE_TO_BASELINE = 1;
      private static final int BASELINE_TO_BOTTOM = 78;
      private static final int BASELINE_TO_TOP = 77;
      private static final int BOTTOM_MARGIN = 2;
      private static final int BOTTOM_TO_BOTTOM = 3;
      private static final int BOTTOM_TO_TOP = 4;
      private static final int CHAIN_USE_RTL = 71;
      private static final int CIRCLE = 61;
      private static final int CIRCLE_ANGLE = 63;
      private static final int CIRCLE_RADIUS = 62;
      private static final int CONSTRAINED_HEIGHT = 88;
      private static final int CONSTRAINED_WIDTH = 87;
      private static final int CONSTRAINT_REFERENCED_IDS = 74;
      private static final int CONSTRAINT_TAG = 89;
      private static final int DIMENSION_RATIO = 5;
      private static final int EDITOR_ABSOLUTE_X = 6;
      private static final int EDITOR_ABSOLUTE_Y = 7;
      private static final int END_MARGIN = 8;
      private static final int END_TO_END = 9;
      private static final int END_TO_START = 10;
      private static final int GONE_BASELINE_MARGIN = 79;
      private static final int GONE_BOTTOM_MARGIN = 11;
      private static final int GONE_END_MARGIN = 12;
      private static final int GONE_LEFT_MARGIN = 13;
      private static final int GONE_RIGHT_MARGIN = 14;
      private static final int GONE_START_MARGIN = 15;
      private static final int GONE_TOP_MARGIN = 16;
      private static final int GUIDE_BEGIN = 17;
      private static final int GUIDE_END = 18;
      private static final int GUIDE_PERCENT = 19;
      private static final int GUIDE_USE_RTL = 90;
      private static final int HEIGHT_DEFAULT = 82;
      private static final int HEIGHT_MAX = 83;
      private static final int HEIGHT_MIN = 85;
      private static final int HEIGHT_PERCENT = 70;
      private static final int HORIZONTAL_BIAS = 20;
      private static final int HORIZONTAL_STYLE = 39;
      private static final int HORIZONTAL_WEIGHT = 37;
      private static final int LAYOUT_CONSTRAINT_HEIGHT = 42;
      private static final int LAYOUT_CONSTRAINT_WIDTH = 41;
      private static final int LAYOUT_HEIGHT = 21;
      private static final int LAYOUT_WIDTH = 22;
      private static final int LAYOUT_WRAP_BEHAVIOR = 76;
      private static final int LEFT_MARGIN = 23;
      private static final int LEFT_TO_LEFT = 24;
      private static final int LEFT_TO_RIGHT = 25;
      private static final int ORIENTATION = 26;
      private static final int RIGHT_MARGIN = 27;
      private static final int RIGHT_TO_LEFT = 28;
      private static final int RIGHT_TO_RIGHT = 29;
      private static final int START_MARGIN = 30;
      private static final int START_TO_END = 31;
      private static final int START_TO_START = 32;
      private static final int TOP_MARGIN = 33;
      private static final int TOP_TO_BOTTOM = 34;
      private static final int TOP_TO_TOP = 35;
      public static final int UNSET = -1;
      public static final int UNSET_GONE_MARGIN = Integer.MIN_VALUE;
      private static final int UNUSED = 91;
      private static final int VERTICAL_BIAS = 36;
      private static final int VERTICAL_STYLE = 40;
      private static final int VERTICAL_WEIGHT = 38;
      private static final int WIDTH_DEFAULT = 81;
      private static final int WIDTH_MAX = 84;
      private static final int WIDTH_MIN = 86;
      private static final int WIDTH_PERCENT = 69;
      private static SparseIntArray mapToConstant;
      public int baselineMargin;
      public int baselineToBaseline;
      public int baselineToBottom;
      public int baselineToTop;
      public int bottomMargin;
      public int bottomToBottom;
      public int bottomToTop;
      public float circleAngle;
      public int circleConstraint;
      public int circleRadius;
      public boolean constrainedHeight;
      public boolean constrainedWidth;
      public String dimensionRatio;
      public int editorAbsoluteX;
      public int editorAbsoluteY;
      public int endMargin;
      public int endToEnd;
      public int endToStart;
      public int goneBaselineMargin;
      public int goneBottomMargin;
      public int goneEndMargin;
      public int goneLeftMargin;
      public int goneRightMargin;
      public int goneStartMargin;
      public int goneTopMargin;
      public int guideBegin;
      public int guideEnd;
      public float guidePercent;
      public boolean guidelineUseRtl;
      public int heightDefault;
      public int heightMax;
      public int heightMin;
      public float heightPercent;
      public float horizontalBias;
      public int horizontalChainStyle;
      public float horizontalWeight;
      public int leftMargin;
      public int leftToLeft;
      public int leftToRight;
      public boolean mApply;
      public boolean mBarrierAllowsGoneWidgets;
      public int mBarrierDirection;
      public int mBarrierMargin;
      public String mConstraintTag;
      public int mHeight;
      public int mHelperType;
      public boolean mIsGuideline = false;
      public boolean mOverride;
      public String mReferenceIdString;
      public int[] mReferenceIds;
      public int mWidth;
      public int mWrapBehavior;
      public int orientation;
      public int rightMargin;
      public int rightToLeft;
      public int rightToRight;
      public int startMargin;
      public int startToEnd;
      public int startToStart;
      public int topMargin;
      public int topToBottom;
      public int topToTop;
      public float verticalBias;
      public int verticalChainStyle;
      public float verticalWeight;
      public int widthDefault;
      public int widthMax;
      public int widthMin;
      public float widthPercent;

      static {
         SparseIntArray var0 = new SparseIntArray();
         mapToConstant = var0;
         var0.append(R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
         mapToConstant.append(R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
         mapToConstant.append(R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
         mapToConstant.append(R.styleable.Layout_layout_constraintRight_toRightOf, 29);
         mapToConstant.append(R.styleable.Layout_layout_constraintTop_toTopOf, 35);
         mapToConstant.append(R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
         mapToConstant.append(R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
         mapToConstant.append(R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
         mapToConstant.append(R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
         mapToConstant.append(R.styleable.Layout_layout_editor_absoluteX, 6);
         mapToConstant.append(R.styleable.Layout_layout_editor_absoluteY, 7);
         mapToConstant.append(R.styleable.Layout_layout_constraintGuide_begin, 17);
         mapToConstant.append(R.styleable.Layout_layout_constraintGuide_end, 18);
         mapToConstant.append(R.styleable.Layout_layout_constraintGuide_percent, 19);
         mapToConstant.append(R.styleable.Layout_guidelineUseRtl, 90);
         mapToConstant.append(R.styleable.Layout_android_orientation, 26);
         mapToConstant.append(R.styleable.Layout_layout_constraintStart_toEndOf, 31);
         mapToConstant.append(R.styleable.Layout_layout_constraintStart_toStartOf, 32);
         mapToConstant.append(R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
         mapToConstant.append(R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
         mapToConstant.append(R.styleable.Layout_layout_goneMarginLeft, 13);
         mapToConstant.append(R.styleable.Layout_layout_goneMarginTop, 16);
         mapToConstant.append(R.styleable.Layout_layout_goneMarginRight, 14);
         mapToConstant.append(R.styleable.Layout_layout_goneMarginBottom, 11);
         mapToConstant.append(R.styleable.Layout_layout_goneMarginStart, 15);
         mapToConstant.append(R.styleable.Layout_layout_goneMarginEnd, 12);
         mapToConstant.append(R.styleable.Layout_layout_constraintVertical_weight, 38);
         mapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_weight, 37);
         mapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
         mapToConstant.append(R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
         mapToConstant.append(R.styleable.Layout_layout_constraintHorizontal_bias, 20);
         mapToConstant.append(R.styleable.Layout_layout_constraintVertical_bias, 36);
         mapToConstant.append(R.styleable.Layout_layout_constraintDimensionRatio, 5);
         mapToConstant.append(R.styleable.Layout_layout_constraintLeft_creator, 91);
         mapToConstant.append(R.styleable.Layout_layout_constraintTop_creator, 91);
         mapToConstant.append(R.styleable.Layout_layout_constraintRight_creator, 91);
         mapToConstant.append(R.styleable.Layout_layout_constraintBottom_creator, 91);
         mapToConstant.append(R.styleable.Layout_layout_constraintBaseline_creator, 91);
         mapToConstant.append(R.styleable.Layout_android_layout_marginLeft, 23);
         mapToConstant.append(R.styleable.Layout_android_layout_marginRight, 27);
         mapToConstant.append(R.styleable.Layout_android_layout_marginStart, 30);
         mapToConstant.append(R.styleable.Layout_android_layout_marginEnd, 8);
         mapToConstant.append(R.styleable.Layout_android_layout_marginTop, 33);
         mapToConstant.append(R.styleable.Layout_android_layout_marginBottom, 2);
         mapToConstant.append(R.styleable.Layout_android_layout_width, 22);
         mapToConstant.append(R.styleable.Layout_android_layout_height, 21);
         mapToConstant.append(R.styleable.Layout_layout_constraintWidth, 41);
         mapToConstant.append(R.styleable.Layout_layout_constraintHeight, 42);
         mapToConstant.append(R.styleable.Layout_layout_constrainedWidth, 41);
         mapToConstant.append(R.styleable.Layout_layout_constrainedHeight, 42);
         mapToConstant.append(R.styleable.Layout_layout_wrapBehaviorInParent, 76);
         mapToConstant.append(R.styleable.Layout_layout_constraintCircle, 61);
         mapToConstant.append(R.styleable.Layout_layout_constraintCircleRadius, 62);
         mapToConstant.append(R.styleable.Layout_layout_constraintCircleAngle, 63);
         mapToConstant.append(R.styleable.Layout_layout_constraintWidth_percent, 69);
         mapToConstant.append(R.styleable.Layout_layout_constraintHeight_percent, 70);
         mapToConstant.append(R.styleable.Layout_chainUseRtl, 71);
         mapToConstant.append(R.styleable.Layout_barrierDirection, 72);
         mapToConstant.append(R.styleable.Layout_barrierMargin, 73);
         mapToConstant.append(R.styleable.Layout_constraint_referenced_ids, 74);
         mapToConstant.append(R.styleable.Layout_barrierAllowsGoneWidgets, 75);
      }

      public Layout() {
         this.mApply = false;
         this.mOverride = false;
         this.guideBegin = -1;
         this.guideEnd = -1;
         this.guidePercent = -1.0F;
         this.guidelineUseRtl = true;
         this.leftToLeft = -1;
         this.leftToRight = -1;
         this.rightToLeft = -1;
         this.rightToRight = -1;
         this.topToTop = -1;
         this.topToBottom = -1;
         this.bottomToTop = -1;
         this.bottomToBottom = -1;
         this.baselineToBaseline = -1;
         this.baselineToTop = -1;
         this.baselineToBottom = -1;
         this.startToEnd = -1;
         this.startToStart = -1;
         this.endToStart = -1;
         this.endToEnd = -1;
         this.horizontalBias = 0.5F;
         this.verticalBias = 0.5F;
         this.dimensionRatio = null;
         this.circleConstraint = -1;
         this.circleRadius = 0;
         this.circleAngle = 0.0F;
         this.editorAbsoluteX = -1;
         this.editorAbsoluteY = -1;
         this.orientation = -1;
         this.leftMargin = 0;
         this.rightMargin = 0;
         this.topMargin = 0;
         this.bottomMargin = 0;
         this.endMargin = 0;
         this.startMargin = 0;
         this.baselineMargin = 0;
         this.goneLeftMargin = Integer.MIN_VALUE;
         this.goneTopMargin = Integer.MIN_VALUE;
         this.goneRightMargin = Integer.MIN_VALUE;
         this.goneBottomMargin = Integer.MIN_VALUE;
         this.goneEndMargin = Integer.MIN_VALUE;
         this.goneStartMargin = Integer.MIN_VALUE;
         this.goneBaselineMargin = Integer.MIN_VALUE;
         this.verticalWeight = -1.0F;
         this.horizontalWeight = -1.0F;
         this.horizontalChainStyle = 0;
         this.verticalChainStyle = 0;
         this.widthDefault = 0;
         this.heightDefault = 0;
         this.widthMax = 0;
         this.heightMax = 0;
         this.widthMin = 0;
         this.heightMin = 0;
         this.widthPercent = 1.0F;
         this.heightPercent = 1.0F;
         this.mBarrierDirection = -1;
         this.mBarrierMargin = 0;
         this.mHelperType = -1;
         this.constrainedWidth = false;
         this.constrainedHeight = false;
         this.mBarrierAllowsGoneWidgets = true;
         this.mWrapBehavior = 0;
      }

      public void copyFrom(ConstraintSet.Layout var1) {
         this.mIsGuideline = var1.mIsGuideline;
         this.mWidth = var1.mWidth;
         this.mApply = var1.mApply;
         this.mHeight = var1.mHeight;
         this.guideBegin = var1.guideBegin;
         this.guideEnd = var1.guideEnd;
         this.guidePercent = var1.guidePercent;
         this.guidelineUseRtl = var1.guidelineUseRtl;
         this.leftToLeft = var1.leftToLeft;
         this.leftToRight = var1.leftToRight;
         this.rightToLeft = var1.rightToLeft;
         this.rightToRight = var1.rightToRight;
         this.topToTop = var1.topToTop;
         this.topToBottom = var1.topToBottom;
         this.bottomToTop = var1.bottomToTop;
         this.bottomToBottom = var1.bottomToBottom;
         this.baselineToBaseline = var1.baselineToBaseline;
         this.baselineToTop = var1.baselineToTop;
         this.baselineToBottom = var1.baselineToBottom;
         this.startToEnd = var1.startToEnd;
         this.startToStart = var1.startToStart;
         this.endToStart = var1.endToStart;
         this.endToEnd = var1.endToEnd;
         this.horizontalBias = var1.horizontalBias;
         this.verticalBias = var1.verticalBias;
         this.dimensionRatio = var1.dimensionRatio;
         this.circleConstraint = var1.circleConstraint;
         this.circleRadius = var1.circleRadius;
         this.circleAngle = var1.circleAngle;
         this.editorAbsoluteX = var1.editorAbsoluteX;
         this.editorAbsoluteY = var1.editorAbsoluteY;
         this.orientation = var1.orientation;
         this.leftMargin = var1.leftMargin;
         this.rightMargin = var1.rightMargin;
         this.topMargin = var1.topMargin;
         this.bottomMargin = var1.bottomMargin;
         this.endMargin = var1.endMargin;
         this.startMargin = var1.startMargin;
         this.baselineMargin = var1.baselineMargin;
         this.goneLeftMargin = var1.goneLeftMargin;
         this.goneTopMargin = var1.goneTopMargin;
         this.goneRightMargin = var1.goneRightMargin;
         this.goneBottomMargin = var1.goneBottomMargin;
         this.goneEndMargin = var1.goneEndMargin;
         this.goneStartMargin = var1.goneStartMargin;
         this.goneBaselineMargin = var1.goneBaselineMargin;
         this.verticalWeight = var1.verticalWeight;
         this.horizontalWeight = var1.horizontalWeight;
         this.horizontalChainStyle = var1.horizontalChainStyle;
         this.verticalChainStyle = var1.verticalChainStyle;
         this.widthDefault = var1.widthDefault;
         this.heightDefault = var1.heightDefault;
         this.widthMax = var1.widthMax;
         this.heightMax = var1.heightMax;
         this.widthMin = var1.widthMin;
         this.heightMin = var1.heightMin;
         this.widthPercent = var1.widthPercent;
         this.heightPercent = var1.heightPercent;
         this.mBarrierDirection = var1.mBarrierDirection;
         this.mBarrierMargin = var1.mBarrierMargin;
         this.mHelperType = var1.mHelperType;
         this.mConstraintTag = var1.mConstraintTag;
         int[] var2 = var1.mReferenceIds;
         if (var2 != null && var1.mReferenceIdString == null) {
            this.mReferenceIds = Arrays.copyOf(var2, var2.length);
         } else {
            this.mReferenceIds = null;
         }

         this.mReferenceIdString = var1.mReferenceIdString;
         this.constrainedWidth = var1.constrainedWidth;
         this.constrainedHeight = var1.constrainedHeight;
         this.mBarrierAllowsGoneWidgets = var1.mBarrierAllowsGoneWidgets;
         this.mWrapBehavior = var1.mWrapBehavior;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void dump(MotionScene var1, StringBuilder var2) {
         Field[] var6 = this.getClass().getDeclaredFields();
         var2.append("\n");

         for (int var3 = 0; var3 < var6.length; var3++) {
            Field var5 = var6[var3];
            String var7 = var5.getName();
            if (!Modifier.isStatic(var5.getModifiers())) {
               IllegalAccessException var10000;
               label55: {
                  Object var4;
                  Class var8;
                  try {
                     var4 = var5.get(this);
                     var16 = var5.getType();
                     var8 = int.class;
                  } catch (IllegalAccessException var12) {
                     var10000 = var12;
                     boolean var10001 = false;
                     break label55;
                  }

                  label52:
                  if (var16 == var8) {
                     try {
                        var17 = (Integer)var4;
                        if (var17 == -1) {
                           continue;
                        }

                        var4 = var1.lookUpConstraintName(var17);
                        var2.append("    ");
                        var2.append(var7);
                        var2.append(" = \"");
                     } catch (IllegalAccessException var10) {
                        var10000 = var10;
                        boolean var18 = false;
                        break label52;
                     }

                     if (var4 == null) {
                        var4 = var17;
                     }

                     try {
                        var2.append(var4);
                        var2.append("\"\n");
                        continue;
                     } catch (IllegalAccessException var9) {
                        var10000 = var9;
                        boolean var19 = false;
                     }
                  } else {
                     try {
                        if (var16 == float.class) {
                           var4 = (Float)var4;
                           if (var4 != -1.0F) {
                              var2.append("    ");
                              var2.append(var7);
                              var2.append(" = \"");
                              var2.append(var4);
                              var2.append("\"\n");
                           }
                        }
                        continue;
                     } catch (IllegalAccessException var11) {
                        var10000 = var11;
                        boolean var20 = false;
                     }
                  }
               }

               IllegalAccessException var14 = var10000;
               var14.printStackTrace();
            }
         }
      }

      void fillFromAttributeList(Context var1, AttributeSet var2) {
         TypedArray var7 = var1.obtainStyledAttributes(var2, R.styleable.Layout);
         this.mApply = true;
         int var4 = var7.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var6 = var7.getIndex(var3);
            int var5 = mapToConstant.get(var6);
            switch (var5) {
               case 1:
                  this.baselineToBaseline = ConstraintSet.lookupID(var7, var6, this.baselineToBaseline);
                  break;
               case 2:
                  this.bottomMargin = var7.getDimensionPixelSize(var6, this.bottomMargin);
                  break;
               case 3:
                  this.bottomToBottom = ConstraintSet.lookupID(var7, var6, this.bottomToBottom);
                  break;
               case 4:
                  this.bottomToTop = ConstraintSet.lookupID(var7, var6, this.bottomToTop);
                  break;
               case 5:
                  this.dimensionRatio = var7.getString(var6);
                  break;
               case 6:
                  this.editorAbsoluteX = var7.getDimensionPixelOffset(var6, this.editorAbsoluteX);
                  break;
               case 7:
                  this.editorAbsoluteY = var7.getDimensionPixelOffset(var6, this.editorAbsoluteY);
                  break;
               case 8:
                  if (VERSION.SDK_INT >= 17) {
                     this.endMargin = var7.getDimensionPixelSize(var6, this.endMargin);
                  }
                  break;
               case 9:
                  this.endToEnd = ConstraintSet.lookupID(var7, var6, this.endToEnd);
                  break;
               case 10:
                  this.endToStart = ConstraintSet.lookupID(var7, var6, this.endToStart);
                  break;
               case 11:
                  this.goneBottomMargin = var7.getDimensionPixelSize(var6, this.goneBottomMargin);
                  break;
               case 12:
                  this.goneEndMargin = var7.getDimensionPixelSize(var6, this.goneEndMargin);
                  break;
               case 13:
                  this.goneLeftMargin = var7.getDimensionPixelSize(var6, this.goneLeftMargin);
                  break;
               case 14:
                  this.goneRightMargin = var7.getDimensionPixelSize(var6, this.goneRightMargin);
                  break;
               case 15:
                  this.goneStartMargin = var7.getDimensionPixelSize(var6, this.goneStartMargin);
                  break;
               case 16:
                  this.goneTopMargin = var7.getDimensionPixelSize(var6, this.goneTopMargin);
                  break;
               case 17:
                  this.guideBegin = var7.getDimensionPixelOffset(var6, this.guideBegin);
                  break;
               case 18:
                  this.guideEnd = var7.getDimensionPixelOffset(var6, this.guideEnd);
                  break;
               case 19:
                  this.guidePercent = var7.getFloat(var6, this.guidePercent);
                  break;
               case 20:
                  this.horizontalBias = var7.getFloat(var6, this.horizontalBias);
                  break;
               case 21:
                  this.mHeight = var7.getLayoutDimension(var6, this.mHeight);
                  break;
               case 22:
                  this.mWidth = var7.getLayoutDimension(var6, this.mWidth);
                  break;
               case 23:
                  this.leftMargin = var7.getDimensionPixelSize(var6, this.leftMargin);
                  break;
               case 24:
                  this.leftToLeft = ConstraintSet.lookupID(var7, var6, this.leftToLeft);
                  break;
               case 25:
                  this.leftToRight = ConstraintSet.lookupID(var7, var6, this.leftToRight);
                  break;
               case 26:
                  this.orientation = var7.getInt(var6, this.orientation);
                  break;
               case 27:
                  this.rightMargin = var7.getDimensionPixelSize(var6, this.rightMargin);
                  break;
               case 28:
                  this.rightToLeft = ConstraintSet.lookupID(var7, var6, this.rightToLeft);
                  break;
               case 29:
                  this.rightToRight = ConstraintSet.lookupID(var7, var6, this.rightToRight);
                  break;
               case 30:
                  if (VERSION.SDK_INT >= 17) {
                     this.startMargin = var7.getDimensionPixelSize(var6, this.startMargin);
                  }
                  break;
               case 31:
                  this.startToEnd = ConstraintSet.lookupID(var7, var6, this.startToEnd);
                  break;
               case 32:
                  this.startToStart = ConstraintSet.lookupID(var7, var6, this.startToStart);
                  break;
               case 33:
                  this.topMargin = var7.getDimensionPixelSize(var6, this.topMargin);
                  break;
               case 34:
                  this.topToBottom = ConstraintSet.lookupID(var7, var6, this.topToBottom);
                  break;
               case 35:
                  this.topToTop = ConstraintSet.lookupID(var7, var6, this.topToTop);
                  break;
               case 36:
                  this.verticalBias = var7.getFloat(var6, this.verticalBias);
                  break;
               case 37:
                  this.horizontalWeight = var7.getFloat(var6, this.horizontalWeight);
                  break;
               case 38:
                  this.verticalWeight = var7.getFloat(var6, this.verticalWeight);
                  break;
               case 39:
                  this.horizontalChainStyle = var7.getInt(var6, this.horizontalChainStyle);
                  break;
               case 40:
                  this.verticalChainStyle = var7.getInt(var6, this.verticalChainStyle);
                  break;
               case 41:
                  ConstraintSet.parseDimensionConstraints(this, var7, var6, 0);
                  break;
               case 42:
                  ConstraintSet.parseDimensionConstraints(this, var7, var6, 1);
                  break;
               default:
                  switch (var5) {
                     case 61:
                        this.circleConstraint = ConstraintSet.lookupID(var7, var6, this.circleConstraint);
                        break;
                     case 62:
                        this.circleRadius = var7.getDimensionPixelSize(var6, this.circleRadius);
                        break;
                     case 63:
                        this.circleAngle = var7.getFloat(var6, this.circleAngle);
                        break;
                     default:
                        switch (var5) {
                           case 69:
                              this.widthPercent = var7.getFloat(var6, 1.0F);
                              break;
                           case 70:
                              this.heightPercent = var7.getFloat(var6, 1.0F);
                              break;
                           case 71:
                              Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                              break;
                           case 72:
                              this.mBarrierDirection = var7.getInt(var6, this.mBarrierDirection);
                              break;
                           case 73:
                              this.mBarrierMargin = var7.getDimensionPixelSize(var6, this.mBarrierMargin);
                              break;
                           case 74:
                              this.mReferenceIdString = var7.getString(var6);
                              break;
                           case 75:
                              this.mBarrierAllowsGoneWidgets = var7.getBoolean(var6, this.mBarrierAllowsGoneWidgets);
                              break;
                           case 76:
                              this.mWrapBehavior = var7.getInt(var6, this.mWrapBehavior);
                              break;
                           case 77:
                              this.baselineToTop = ConstraintSet.lookupID(var7, var6, this.baselineToTop);
                              break;
                           case 78:
                              this.baselineToBottom = ConstraintSet.lookupID(var7, var6, this.baselineToBottom);
                              break;
                           case 79:
                              this.goneBaselineMargin = var7.getDimensionPixelSize(var6, this.goneBaselineMargin);
                              break;
                           case 80:
                              this.baselineMargin = var7.getDimensionPixelSize(var6, this.baselineMargin);
                              break;
                           case 81:
                              this.widthDefault = var7.getInt(var6, this.widthDefault);
                              break;
                           case 82:
                              this.heightDefault = var7.getInt(var6, this.heightDefault);
                              break;
                           case 83:
                              this.heightMax = var7.getDimensionPixelSize(var6, this.heightMax);
                              break;
                           case 84:
                              this.widthMax = var7.getDimensionPixelSize(var6, this.widthMax);
                              break;
                           case 85:
                              this.heightMin = var7.getDimensionPixelSize(var6, this.heightMin);
                              break;
                           case 86:
                              this.widthMin = var7.getDimensionPixelSize(var6, this.widthMin);
                              break;
                           case 87:
                              this.constrainedWidth = var7.getBoolean(var6, this.constrainedWidth);
                              break;
                           case 88:
                              this.constrainedHeight = var7.getBoolean(var6, this.constrainedHeight);
                              break;
                           case 89:
                              this.mConstraintTag = var7.getString(var6);
                              break;
                           case 90:
                              this.guidelineUseRtl = var7.getBoolean(var6, this.guidelineUseRtl);
                              break;
                           case 91:
                              StringBuilder var9 = new StringBuilder();
                              var9.append("unused attribute 0x");
                              var9.append(Integer.toHexString(var6));
                              var9.append("   ");
                              var9.append(mapToConstant.get(var6));
                              Log.w("ConstraintSet", var9.toString());
                              break;
                           default:
                              StringBuilder var8 = new StringBuilder();
                              var8.append("Unknown attribute 0x");
                              var8.append(Integer.toHexString(var6));
                              var8.append("   ");
                              var8.append(mapToConstant.get(var6));
                              Log.w("ConstraintSet", var8.toString());
                        }
                  }
            }
         }

         var7.recycle();
      }
   }

   public static class Motion {
      private static final int ANIMATE_CIRCLE_ANGLE_TO = 6;
      private static final int ANIMATE_RELATIVE_TO = 5;
      private static final int INTERPOLATOR_REFERENCE_ID = -2;
      private static final int INTERPOLATOR_UNDEFINED = -3;
      private static final int MOTION_DRAW_PATH = 4;
      private static final int MOTION_STAGGER = 7;
      private static final int PATH_MOTION_ARC = 2;
      private static final int QUANTIZE_MOTION_INTERPOLATOR = 10;
      private static final int QUANTIZE_MOTION_PHASE = 9;
      private static final int QUANTIZE_MOTION_STEPS = 8;
      private static final int SPLINE_STRING = -1;
      private static final int TRANSITION_EASING = 3;
      private static final int TRANSITION_PATH_ROTATE = 1;
      private static SparseIntArray mapToConstant;
      public int mAnimateCircleAngleTo;
      public int mAnimateRelativeTo;
      public boolean mApply = false;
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

      static {
         SparseIntArray var0 = new SparseIntArray();
         mapToConstant = var0;
         var0.append(R.styleable.Motion_motionPathRotate, 1);
         mapToConstant.append(R.styleable.Motion_pathMotionArc, 2);
         mapToConstant.append(R.styleable.Motion_transitionEasing, 3);
         mapToConstant.append(R.styleable.Motion_drawPath, 4);
         mapToConstant.append(R.styleable.Motion_animateRelativeTo, 5);
         mapToConstant.append(R.styleable.Motion_animateCircleAngleTo, 6);
         mapToConstant.append(R.styleable.Motion_motionStagger, 7);
         mapToConstant.append(R.styleable.Motion_quantizeMotionSteps, 8);
         mapToConstant.append(R.styleable.Motion_quantizeMotionPhase, 9);
         mapToConstant.append(R.styleable.Motion_quantizeMotionInterpolator, 10);
      }

      public Motion() {
         this.mAnimateRelativeTo = -1;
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

      public void copyFrom(ConstraintSet.Motion var1) {
         this.mApply = var1.mApply;
         this.mAnimateRelativeTo = var1.mAnimateRelativeTo;
         this.mTransitionEasing = var1.mTransitionEasing;
         this.mPathMotionArc = var1.mPathMotionArc;
         this.mDrawPath = var1.mDrawPath;
         this.mPathRotate = var1.mPathRotate;
         this.mMotionStagger = var1.mMotionStagger;
         this.mPolarRelativeTo = var1.mPolarRelativeTo;
      }

      void fillFromAttributeList(Context var1, AttributeSet var2) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.Motion);
         this.mApply = true;
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            switch (mapToConstant.get(var5)) {
               case 1:
                  this.mPathRotate = var6.getFloat(var5, this.mPathRotate);
                  break;
               case 2:
                  this.mPathMotionArc = var6.getInt(var5, this.mPathMotionArc);
                  break;
               case 3:
                  if (var6.peekValue(var5).type == 3) {
                     this.mTransitionEasing = var6.getString(var5);
                  } else {
                     this.mTransitionEasing = Easing.NAMED_EASING[var6.getInteger(var5, 0)];
                  }
                  break;
               case 4:
                  this.mDrawPath = var6.getInt(var5, 0);
                  break;
               case 5:
                  this.mAnimateRelativeTo = ConstraintSet.lookupID(var6, var5, this.mAnimateRelativeTo);
                  break;
               case 6:
                  this.mAnimateCircleAngleTo = var6.getInteger(var5, this.mAnimateCircleAngleTo);
                  break;
               case 7:
                  this.mMotionStagger = var6.getFloat(var5, this.mMotionStagger);
                  break;
               case 8:
                  this.mQuantizeMotionSteps = var6.getInteger(var5, this.mQuantizeMotionSteps);
                  break;
               case 9:
                  this.mQuantizeMotionPhase = var6.getFloat(var5, this.mQuantizeMotionPhase);
                  break;
               case 10:
                  TypedValue var7 = var6.peekValue(var5);
                  if (var7.type == 1) {
                     var5 = var6.getResourceId(var5, -1);
                     this.mQuantizeInterpolatorID = var5;
                     if (var5 != -1) {
                        this.mQuantizeInterpolatorType = -2;
                     }
                  } else if (var7.type == 3) {
                     String var8 = var6.getString(var5);
                     this.mQuantizeInterpolatorString = var8;
                     if (var8.indexOf("/") > 0) {
                        this.mQuantizeInterpolatorID = var6.getResourceId(var5, -1);
                        this.mQuantizeInterpolatorType = -2;
                     } else {
                        this.mQuantizeInterpolatorType = -1;
                     }
                  } else {
                     this.mQuantizeInterpolatorType = var6.getInteger(var5, this.mQuantizeInterpolatorID);
                  }
            }
         }

         var6.recycle();
      }
   }

   public static class PropertySet {
      public float alpha;
      public boolean mApply = false;
      public float mProgress;
      public int mVisibilityMode;
      public int visibility = 0;

      public PropertySet() {
         this.mVisibilityMode = 0;
         this.alpha = 1.0F;
         this.mProgress = Float.NaN;
      }

      public void copyFrom(ConstraintSet.PropertySet var1) {
         this.mApply = var1.mApply;
         this.visibility = var1.visibility;
         this.alpha = var1.alpha;
         this.mProgress = var1.mProgress;
         this.mVisibilityMode = var1.mVisibilityMode;
      }

      void fillFromAttributeList(Context var1, AttributeSet var2) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.PropertySet);
         this.mApply = true;
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.PropertySet_android_alpha) {
               this.alpha = var6.getFloat(var5, this.alpha);
            } else if (var5 == R.styleable.PropertySet_android_visibility) {
               this.visibility = var6.getInt(var5, this.visibility);
               this.visibility = ConstraintSet.VISIBILITY_FLAGS[this.visibility];
            } else if (var5 == R.styleable.PropertySet_visibilityMode) {
               this.mVisibilityMode = var6.getInt(var5, this.mVisibilityMode);
            } else if (var5 == R.styleable.PropertySet_motionProgress) {
               this.mProgress = var6.getFloat(var5, this.mProgress);
            }
         }

         var6.recycle();
      }
   }

   public static class Transform {
      private static final int ELEVATION = 11;
      private static final int ROTATION = 1;
      private static final int ROTATION_X = 2;
      private static final int ROTATION_Y = 3;
      private static final int SCALE_X = 4;
      private static final int SCALE_Y = 5;
      private static final int TRANSFORM_PIVOT_TARGET = 12;
      private static final int TRANSFORM_PIVOT_X = 6;
      private static final int TRANSFORM_PIVOT_Y = 7;
      private static final int TRANSLATION_X = 8;
      private static final int TRANSLATION_Y = 9;
      private static final int TRANSLATION_Z = 10;
      private static SparseIntArray mapToConstant;
      public boolean applyElevation;
      public float elevation;
      public boolean mApply = false;
      public float rotation = 0.0F;
      public float rotationX = 0.0F;
      public float rotationY = 0.0F;
      public float scaleX = 1.0F;
      public float scaleY = 1.0F;
      public int transformPivotTarget;
      public float transformPivotX = Float.NaN;
      public float transformPivotY = Float.NaN;
      public float translationX;
      public float translationY;
      public float translationZ;

      static {
         SparseIntArray var0 = new SparseIntArray();
         mapToConstant = var0;
         var0.append(R.styleable.Transform_android_rotation, 1);
         mapToConstant.append(R.styleable.Transform_android_rotationX, 2);
         mapToConstant.append(R.styleable.Transform_android_rotationY, 3);
         mapToConstant.append(R.styleable.Transform_android_scaleX, 4);
         mapToConstant.append(R.styleable.Transform_android_scaleY, 5);
         mapToConstant.append(R.styleable.Transform_android_transformPivotX, 6);
         mapToConstant.append(R.styleable.Transform_android_transformPivotY, 7);
         mapToConstant.append(R.styleable.Transform_android_translationX, 8);
         mapToConstant.append(R.styleable.Transform_android_translationY, 9);
         mapToConstant.append(R.styleable.Transform_android_translationZ, 10);
         mapToConstant.append(R.styleable.Transform_android_elevation, 11);
         mapToConstant.append(R.styleable.Transform_transformPivotTarget, 12);
      }

      public Transform() {
         this.transformPivotTarget = -1;
         this.translationX = 0.0F;
         this.translationY = 0.0F;
         this.translationZ = 0.0F;
         this.applyElevation = false;
         this.elevation = 0.0F;
      }

      public void copyFrom(ConstraintSet.Transform var1) {
         this.mApply = var1.mApply;
         this.rotation = var1.rotation;
         this.rotationX = var1.rotationX;
         this.rotationY = var1.rotationY;
         this.scaleX = var1.scaleX;
         this.scaleY = var1.scaleY;
         this.transformPivotX = var1.transformPivotX;
         this.transformPivotY = var1.transformPivotY;
         this.transformPivotTarget = var1.transformPivotTarget;
         this.translationX = var1.translationX;
         this.translationY = var1.translationY;
         this.translationZ = var1.translationZ;
         this.applyElevation = var1.applyElevation;
         this.elevation = var1.elevation;
      }

      void fillFromAttributeList(Context var1, AttributeSet var2) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.Transform);
         this.mApply = true;
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            switch (mapToConstant.get(var5)) {
               case 1:
                  this.rotation = var6.getFloat(var5, this.rotation);
                  break;
               case 2:
                  this.rotationX = var6.getFloat(var5, this.rotationX);
                  break;
               case 3:
                  this.rotationY = var6.getFloat(var5, this.rotationY);
                  break;
               case 4:
                  this.scaleX = var6.getFloat(var5, this.scaleX);
                  break;
               case 5:
                  this.scaleY = var6.getFloat(var5, this.scaleY);
                  break;
               case 6:
                  this.transformPivotX = var6.getDimension(var5, this.transformPivotX);
                  break;
               case 7:
                  this.transformPivotY = var6.getDimension(var5, this.transformPivotY);
                  break;
               case 8:
                  this.translationX = var6.getDimension(var5, this.translationX);
                  break;
               case 9:
                  this.translationY = var6.getDimension(var5, this.translationY);
                  break;
               case 10:
                  if (VERSION.SDK_INT >= 21) {
                     this.translationZ = var6.getDimension(var5, this.translationZ);
                  }
                  break;
               case 11:
                  if (VERSION.SDK_INT >= 21) {
                     this.applyElevation = true;
                     this.elevation = var6.getDimension(var5, this.elevation);
                  }
                  break;
               case 12:
                  this.transformPivotTarget = ConstraintSet.lookupID(var6, var5, this.transformPivotTarget);
            }
         }

         var6.recycle();
      }
   }

   class WriteJsonEngine {
      private static final String SPACE = "       ";
      final String BASELINE;
      final String BOTTOM;
      final String END;
      final String LEFT;
      final String RIGHT;
      final String START;
      final String TOP;
      Context context;
      int flags;
      HashMap<Integer, String> idMap;
      ConstraintLayout layout;
      final ConstraintSet this$0;
      int unknownCount;
      Writer writer;

      WriteJsonEngine(ConstraintSet var1, Writer var2, ConstraintLayout var3, int var4) throws IOException {
         this.this$0 = var1;
         this.unknownCount = 0;
         this.LEFT = "'left'";
         this.RIGHT = "'right'";
         this.BASELINE = "'baseline'";
         this.BOTTOM = "'bottom'";
         this.TOP = "'top'";
         this.START = "'start'";
         this.END = "'end'";
         this.idMap = new HashMap<>();
         this.writer = var2;
         this.layout = var3;
         this.context = var3.getContext();
         this.flags = var4;
      }

      private void writeDimension(String var1, int var2, int var3, float var4, int var5, int var6, boolean var7) throws IOException {
         if (var2 == 0) {
            if (var6 != -1 || var5 != -1) {
               if (var3 != 0) {
                  if (var3 == 1) {
                     Writer var15 = this.writer;
                     StringBuilder var22 = new StringBuilder();
                     var22.append("       ");
                     var22.append(var1);
                     var22.append(": {'wrap' ,");
                     var22.append(var5);
                     var22.append(", ");
                     var22.append(var6);
                     var22.append("}\n");
                     var15.write(var22.toString());
                     return;
                  }

                  if (var3 == 2) {
                     Writer var14 = this.writer;
                     StringBuilder var21 = new StringBuilder();
                     var21.append("       ");
                     var21.append(var1);
                     var21.append(": {'");
                     var21.append(var4);
                     var21.append("'% ,");
                     var21.append(var5);
                     var21.append(", ");
                     var21.append(var6);
                     var21.append("}\n");
                     var14.write(var21.toString());
                     return;
                  }
               } else {
                  Writer var23 = this.writer;
                  StringBuilder var16 = new StringBuilder();
                  var16.append("       ");
                  var16.append(var1);
                  var16.append(": {'spread' ,");
                  var16.append(var5);
                  var16.append(", ");
                  var16.append(var6);
                  var16.append("}\n");
                  var23.write(var16.toString());
               }

               return;
            }

            if (var3 == 1) {
               Writer var13 = this.writer;
               StringBuilder var20 = new StringBuilder();
               var20.append("       ");
               var20.append(var1);
               var20.append(": '???????????',\n");
               var13.write(var20.toString());
               return;
            }

            if (var3 == 2) {
               Writer var19 = this.writer;
               StringBuilder var12 = new StringBuilder();
               var12.append("       ");
               var12.append(var1);
               var12.append(": '");
               var12.append(var4);
               var12.append("%',\n");
               var19.write(var12.toString());
               return;
            }
         } else if (var2 == -2) {
            Writer var8 = this.writer;
            StringBuilder var9 = new StringBuilder();
            var9.append("       ");
            var9.append(var1);
            var9.append(": 'wrap'\n");
            var8.write(var9.toString());
         } else if (var2 == -1) {
            Writer var17 = this.writer;
            StringBuilder var10 = new StringBuilder();
            var10.append("       ");
            var10.append(var1);
            var10.append(": 'parent'\n");
            var17.write(var10.toString());
         } else {
            Writer var18 = this.writer;
            StringBuilder var11 = new StringBuilder();
            var11.append("       ");
            var11.append(var1);
            var11.append(": ");
            var11.append(var2);
            var11.append(",\n");
            var18.write(var11.toString());
         }
      }

      private void writeGuideline(int var1, int var2, int var3, float var4) {
      }

      String getName(int var1) {
         if (this.idMap.containsKey(var1)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("'");
            var4.append(this.idMap.get(var1));
            var4.append("'");
            return var4.toString();
         } else if (var1 == 0) {
            return "'parent'";
         } else {
            String var2 = this.lookup(var1);
            this.idMap.put(var1, var2);
            StringBuilder var3 = new StringBuilder();
            var3.append("'");
            var3.append(var2);
            var3.append("'");
            return var3.toString();
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      String lookup(int var1) {
         if (var1 != -1) {
            try {
               return this.context.getResources().getResourceEntryName(var1);
            } catch (Exception var3) {
               boolean var10001 = false;
            }
         } else {
            try {
               StringBuilder var7 = new StringBuilder();
               var7.append("unknown");
               var1 = this.unknownCount + 1;
               this.unknownCount = var1;
               var7.append(var1);
               return var7.toString();
            } catch (Exception var4) {
               boolean var8 = false;
            }
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("unknown");
         var1 = this.unknownCount + 1;
         this.unknownCount = var1;
         var2.append(var1);
         return var2.toString();
      }

      void writeCircle(int var1, float var2, int var3) throws IOException {
         if (var1 != -1) {
            this.writer.write("       circle");
            this.writer.write(":[");
            this.writer.write(this.getName(var1));
            Writer var4 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append(", ");
            var5.append(var2);
            var4.write(var5.toString());
            var4 = this.writer;
            var5 = new StringBuilder();
            var5.append(var3);
            var5.append("]");
            var4.write(var5.toString());
         }
      }

      void writeConstraint(String var1, int var2, String var3, int var4, int var5) throws IOException {
         if (var2 != -1) {
            Writer var7 = this.writer;
            StringBuilder var6 = new StringBuilder();
            var6.append("       ");
            var6.append(var1);
            var7.write(var6.toString());
            this.writer.write(":[");
            this.writer.write(this.getName(var2));
            this.writer.write(" , ");
            this.writer.write(var3);
            if (var4 != 0) {
               Writer var9 = this.writer;
               StringBuilder var8 = new StringBuilder();
               var8.append(" , ");
               var8.append(var4);
               var9.write(var8.toString());
            }

            this.writer.write("],\n");
         }
      }

      void writeLayout() throws IOException {
         this.writer.write("\n'ConstraintSet':{\n");

         for (Integer var3 : this.this$0.mConstraints.keySet()) {
            ConstraintSet.Constraint var2 = this.this$0.mConstraints.get(var3);
            String var7 = this.getName(var3);
            Writer var4 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append(var7);
            var5.append(":{\n");
            var4.write(var5.toString());
            ConstraintSet.Layout var6 = var2.layout;
            this.writeDimension("height", var6.mHeight, var6.heightDefault, var6.heightPercent, var6.heightMin, var6.heightMax, var6.constrainedHeight);
            this.writeDimension("width", var6.mWidth, var6.widthDefault, var6.widthPercent, var6.widthMin, var6.widthMax, var6.constrainedWidth);
            this.writeConstraint("'left'", var6.leftToLeft, "'left'", var6.leftMargin, var6.goneLeftMargin);
            this.writeConstraint("'left'", var6.leftToRight, "'right'", var6.leftMargin, var6.goneLeftMargin);
            this.writeConstraint("'right'", var6.rightToLeft, "'left'", var6.rightMargin, var6.goneRightMargin);
            this.writeConstraint("'right'", var6.rightToRight, "'right'", var6.rightMargin, var6.goneRightMargin);
            this.writeConstraint("'baseline'", var6.baselineToBaseline, "'baseline'", -1, var6.goneBaselineMargin);
            this.writeConstraint("'baseline'", var6.baselineToTop, "'top'", -1, var6.goneBaselineMargin);
            this.writeConstraint("'baseline'", var6.baselineToBottom, "'bottom'", -1, var6.goneBaselineMargin);
            this.writeConstraint("'top'", var6.topToBottom, "'bottom'", var6.topMargin, var6.goneTopMargin);
            this.writeConstraint("'top'", var6.topToTop, "'top'", var6.topMargin, var6.goneTopMargin);
            this.writeConstraint("'bottom'", var6.bottomToBottom, "'bottom'", var6.bottomMargin, var6.goneBottomMargin);
            this.writeConstraint("'bottom'", var6.bottomToTop, "'top'", var6.bottomMargin, var6.goneBottomMargin);
            this.writeConstraint("'start'", var6.startToStart, "'start'", var6.startMargin, var6.goneStartMargin);
            this.writeConstraint("'start'", var6.startToEnd, "'end'", var6.startMargin, var6.goneStartMargin);
            this.writeConstraint("'end'", var6.endToStart, "'start'", var6.endMargin, var6.goneEndMargin);
            this.writeConstraint("'end'", var6.endToEnd, "'end'", var6.endMargin, var6.goneEndMargin);
            this.writeVariable("'horizontalBias'", var6.horizontalBias, 0.5F);
            this.writeVariable("'verticalBias'", var6.verticalBias, 0.5F);
            this.writeCircle(var6.circleConstraint, var6.circleAngle, var6.circleRadius);
            this.writeGuideline(var6.orientation, var6.guideBegin, var6.guideEnd, var6.guidePercent);
            this.writeVariable("'dimensionRatio'", var6.dimensionRatio);
            this.writeVariable("'barrierMargin'", var6.mBarrierMargin);
            this.writeVariable("'type'", var6.mHelperType);
            this.writeVariable("'ReferenceId'", var6.mReferenceIdString);
            this.writeVariable("'mBarrierAllowsGoneWidgets'", var6.mBarrierAllowsGoneWidgets, true);
            this.writeVariable("'WrapBehavior'", var6.mWrapBehavior);
            this.writeVariable("'verticalWeight'", var6.verticalWeight);
            this.writeVariable("'horizontalWeight'", var6.horizontalWeight);
            this.writeVariable("'horizontalChainStyle'", var6.horizontalChainStyle);
            this.writeVariable("'verticalChainStyle'", var6.verticalChainStyle);
            this.writeVariable("'barrierDirection'", var6.mBarrierDirection);
            if (var6.mReferenceIds != null) {
               this.writeVariable("'ReferenceIds'", var6.mReferenceIds);
            }

            this.writer.write("}\n");
         }

         this.writer.write("}\n");
      }

      void writeVariable(String var1, float var2) throws IOException {
         if (var2 != -1.0F) {
            Writer var3 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("       ");
            var4.append(var1);
            var3.write(var4.toString());
            var3 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append(": ");
            var5.append(var2);
            var3.write(var5.toString());
            this.writer.write(",\n");
         }
      }

      void writeVariable(String var1, float var2, float var3) throws IOException {
         if (var2 != var3) {
            Writer var4 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append("       ");
            var5.append(var1);
            var4.write(var5.toString());
            var4 = this.writer;
            StringBuilder var6 = new StringBuilder();
            var6.append(": ");
            var6.append(var2);
            var4.write(var6.toString());
            this.writer.write(",\n");
         }
      }

      void writeVariable(String var1, int var2) throws IOException {
         if (var2 != 0 && var2 != -1) {
            Writer var4 = this.writer;
            StringBuilder var3 = new StringBuilder();
            var3.append("       ");
            var3.append(var1);
            var4.write(var3.toString());
            this.writer.write(":");
            Writer var5 = this.writer;
            var3 = new StringBuilder();
            var3.append(", ");
            var3.append(var2);
            var5.write(var3.toString());
            this.writer.write("\n");
         }
      }

      void writeVariable(String var1, String var2) throws IOException {
         if (var2 != null) {
            Writer var4 = this.writer;
            StringBuilder var3 = new StringBuilder();
            var3.append("       ");
            var3.append(var1);
            var4.write(var3.toString());
            this.writer.write(":");
            Writer var6 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append(", ");
            var5.append(var2);
            var6.write(var5.toString());
            this.writer.write("\n");
         }
      }

      void writeVariable(String var1, boolean var2) throws IOException {
         if (var2) {
            Writer var3 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("       ");
            var4.append(var1);
            var3.write(var4.toString());
            var3 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append(": ");
            var5.append(var2);
            var3.write(var5.toString());
            this.writer.write(",\n");
         }
      }

      void writeVariable(String var1, boolean var2, boolean var3) throws IOException {
         if (var2 != var3) {
            Writer var4 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append("       ");
            var5.append(var1);
            var4.write(var5.toString());
            var4 = this.writer;
            StringBuilder var6 = new StringBuilder();
            var6.append(": ");
            var6.append(var2);
            var4.write(var6.toString());
            this.writer.write(",\n");
         }
      }

      void writeVariable(String var1, int[] var2) throws IOException {
         if (var2 != null) {
            Writer var5 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("       ");
            var4.append(var1);
            var5.write(var4.toString());
            this.writer.write(": ");

            for (int var3 = 0; var3 < var2.length; var3++) {
               Writer var7 = this.writer;
               StringBuilder var8 = new StringBuilder();
               if (var3 == 0) {
                  var1 = "[";
               } else {
                  var1 = ", ";
               }

               var8.append(var1);
               var8.append(this.getName(var2[var3]));
               var7.write(var8.toString());
            }

            this.writer.write("],\n");
         }
      }
   }

   class WriteXmlEngine {
      private static final String SPACE = "\n       ";
      final String BASELINE;
      final String BOTTOM;
      final String END;
      final String LEFT;
      final String RIGHT;
      final String START;
      final String TOP;
      Context context;
      int flags;
      HashMap<Integer, String> idMap;
      ConstraintLayout layout;
      final ConstraintSet this$0;
      int unknownCount;
      Writer writer;

      WriteXmlEngine(ConstraintSet var1, Writer var2, ConstraintLayout var3, int var4) throws IOException {
         this.this$0 = var1;
         this.unknownCount = 0;
         this.LEFT = "'left'";
         this.RIGHT = "'right'";
         this.BASELINE = "'baseline'";
         this.BOTTOM = "'bottom'";
         this.TOP = "'top'";
         this.START = "'start'";
         this.END = "'end'";
         this.idMap = new HashMap<>();
         this.writer = var2;
         this.layout = var3;
         this.context = var3.getContext();
         this.flags = var4;
      }

      private void writeBaseDimension(String var1, int var2, int var3) throws IOException {
         if (var2 != var3) {
            if (var2 == -2) {
               Writer var4 = this.writer;
               StringBuilder var5 = new StringBuilder();
               var5.append("\n       ");
               var5.append(var1);
               var5.append("=\"wrap_content\"");
               var4.write(var5.toString());
            } else if (var2 == -1) {
               Writer var6 = this.writer;
               StringBuilder var8 = new StringBuilder();
               var8.append("\n       ");
               var8.append(var1);
               var8.append("=\"match_parent\"");
               var6.write(var8.toString());
            } else {
               Writer var7 = this.writer;
               StringBuilder var9 = new StringBuilder();
               var9.append("\n       ");
               var9.append(var1);
               var9.append("=\"");
               var9.append(var2);
               var9.append("dp\"");
               var7.write(var9.toString());
            }
         }
      }

      private void writeBoolen(String var1, boolean var2, boolean var3) throws IOException {
         if (var2 != var3) {
            Writer var5 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("\n       ");
            var4.append(var1);
            var4.append("=\"");
            var4.append(var2);
            var4.append("dp\"");
            var5.write(var4.toString());
         }
      }

      private void writeDimension(String var1, int var2, int var3) throws IOException {
         if (var2 != var3) {
            Writer var5 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("\n       ");
            var4.append(var1);
            var4.append("=\"");
            var4.append(var2);
            var4.append("dp\"");
            var5.write(var4.toString());
         }
      }

      private void writeEnum(String var1, int var2, String[] var3, int var4) throws IOException {
         if (var2 != var4) {
            Writer var6 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append("\n       ");
            var5.append(var1);
            var5.append("=\"");
            var5.append(var3[var2]);
            var5.append("\"");
            var6.write(var5.toString());
         }
      }

      String getName(int var1) {
         if (this.idMap.containsKey(var1)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("@+id/");
            var4.append(this.idMap.get(var1));
            var4.append("");
            return var4.toString();
         } else if (var1 == 0) {
            return "parent";
         } else {
            String var3 = this.lookup(var1);
            this.idMap.put(var1, var3);
            StringBuilder var2 = new StringBuilder();
            var2.append("@+id/");
            var2.append(var3);
            var2.append("");
            return var2.toString();
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      String lookup(int var1) {
         if (var1 != -1) {
            try {
               return this.context.getResources().getResourceEntryName(var1);
            } catch (Exception var3) {
               boolean var10001 = false;
            }
         } else {
            try {
               StringBuilder var7 = new StringBuilder();
               var7.append("unknown");
               var1 = this.unknownCount + 1;
               this.unknownCount = var1;
               var7.append(var1);
               return var7.toString();
            } catch (Exception var4) {
               boolean var8 = false;
            }
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("unknown");
         var1 = this.unknownCount + 1;
         this.unknownCount = var1;
         var2.append(var1);
         return var2.toString();
      }

      void writeCircle(int var1, float var2, int var3) throws IOException {
         if (var1 != -1) {
            this.writer.write("circle");
            this.writer.write(":[");
            this.writer.write(this.getName(var1));
            Writer var5 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append(", ");
            var4.append(var2);
            var5.write(var4.toString());
            Writer var6 = this.writer;
            StringBuilder var7 = new StringBuilder();
            var7.append(var3);
            var7.append("]");
            var6.write(var7.toString());
         }
      }

      void writeConstraint(String var1, int var2, String var3, int var4, int var5) throws IOException {
         if (var2 != -1) {
            Writer var6 = this.writer;
            StringBuilder var7 = new StringBuilder();
            var7.append("\n       ");
            var7.append(var1);
            var6.write(var7.toString());
            this.writer.write(":[");
            this.writer.write(this.getName(var2));
            this.writer.write(" , ");
            this.writer.write(var3);
            if (var4 != 0) {
               Writer var8 = this.writer;
               StringBuilder var9 = new StringBuilder();
               var9.append(" , ");
               var9.append(var4);
               var8.write(var9.toString());
            }

            this.writer.write("],\n");
         }
      }

      void writeLayout() throws IOException {
         this.writer.write("\n<ConstraintSet>\n");

         for (Integer var3 : this.this$0.mConstraints.keySet()) {
            ConstraintSet.Constraint var2 = this.this$0.mConstraints.get(var3);
            String var7 = this.getName(var3);
            this.writer.write("  <Constraint");
            Writer var5 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("\n       android:id=\"");
            var4.append(var7);
            var4.append("\"");
            var5.write(var4.toString());
            ConstraintSet.Layout var6 = var2.layout;
            this.writeBaseDimension("android:layout_width", var6.mWidth, -5);
            this.writeBaseDimension("android:layout_height", var6.mHeight, -5);
            this.writeVariable("app:layout_constraintGuide_begin", (float)var6.guideBegin, -1.0F);
            this.writeVariable("app:layout_constraintGuide_end", (float)var6.guideEnd, -1.0F);
            this.writeVariable("app:layout_constraintGuide_percent", var6.guidePercent, -1.0F);
            this.writeVariable("app:layout_constraintHorizontal_bias", var6.horizontalBias, 0.5F);
            this.writeVariable("app:layout_constraintVertical_bias", var6.verticalBias, 0.5F);
            this.writeVariable("app:layout_constraintDimensionRatio", var6.dimensionRatio, null);
            this.writeXmlConstraint("app:layout_constraintCircle", var6.circleConstraint);
            this.writeVariable("app:layout_constraintCircleRadius", (float)var6.circleRadius, 0.0F);
            this.writeVariable("app:layout_constraintCircleAngle", var6.circleAngle, 0.0F);
            this.writeVariable("android:orientation", (float)var6.orientation, -1.0F);
            this.writeVariable("app:layout_constraintVertical_weight", var6.verticalWeight, -1.0F);
            this.writeVariable("app:layout_constraintHorizontal_weight", var6.horizontalWeight, -1.0F);
            this.writeVariable("app:layout_constraintHorizontal_chainStyle", (float)var6.horizontalChainStyle, 0.0F);
            this.writeVariable("app:layout_constraintVertical_chainStyle", (float)var6.verticalChainStyle, 0.0F);
            this.writeVariable("app:barrierDirection", (float)var6.mBarrierDirection, -1.0F);
            this.writeVariable("app:barrierMargin", (float)var6.mBarrierMargin, 0.0F);
            this.writeDimension("app:layout_marginLeft", var6.leftMargin, 0);
            this.writeDimension("app:layout_goneMarginLeft", var6.goneLeftMargin, Integer.MIN_VALUE);
            this.writeDimension("app:layout_marginRight", var6.rightMargin, 0);
            this.writeDimension("app:layout_goneMarginRight", var6.goneRightMargin, Integer.MIN_VALUE);
            this.writeDimension("app:layout_marginStart", var6.startMargin, 0);
            this.writeDimension("app:layout_goneMarginStart", var6.goneStartMargin, Integer.MIN_VALUE);
            this.writeDimension("app:layout_marginEnd", var6.endMargin, 0);
            this.writeDimension("app:layout_goneMarginEnd", var6.goneEndMargin, Integer.MIN_VALUE);
            this.writeDimension("app:layout_marginTop", var6.topMargin, 0);
            this.writeDimension("app:layout_goneMarginTop", var6.goneTopMargin, Integer.MIN_VALUE);
            this.writeDimension("app:layout_marginBottom", var6.bottomMargin, 0);
            this.writeDimension("app:layout_goneMarginBottom", var6.goneBottomMargin, Integer.MIN_VALUE);
            this.writeDimension("app:goneBaselineMargin", var6.goneBaselineMargin, Integer.MIN_VALUE);
            this.writeDimension("app:baselineMargin", var6.baselineMargin, 0);
            this.writeBoolen("app:layout_constrainedWidth", var6.constrainedWidth, false);
            this.writeBoolen("app:layout_constrainedHeight", var6.constrainedHeight, false);
            this.writeBoolen("app:barrierAllowsGoneWidgets", var6.mBarrierAllowsGoneWidgets, true);
            this.writeVariable("app:layout_wrapBehaviorInParent", (float)var6.mWrapBehavior, 0.0F);
            this.writeXmlConstraint("app:baselineToBaseline", var6.baselineToBaseline);
            this.writeXmlConstraint("app:baselineToBottom", var6.baselineToBottom);
            this.writeXmlConstraint("app:baselineToTop", var6.baselineToTop);
            this.writeXmlConstraint("app:layout_constraintBottom_toBottomOf", var6.bottomToBottom);
            this.writeXmlConstraint("app:layout_constraintBottom_toTopOf", var6.bottomToTop);
            this.writeXmlConstraint("app:layout_constraintEnd_toEndOf", var6.endToEnd);
            this.writeXmlConstraint("app:layout_constraintEnd_toStartOf", var6.endToStart);
            this.writeXmlConstraint("app:layout_constraintLeft_toLeftOf", var6.leftToLeft);
            this.writeXmlConstraint("app:layout_constraintLeft_toRightOf", var6.leftToRight);
            this.writeXmlConstraint("app:layout_constraintRight_toLeftOf", var6.rightToLeft);
            this.writeXmlConstraint("app:layout_constraintRight_toRightOf", var6.rightToRight);
            this.writeXmlConstraint("app:layout_constraintStart_toEndOf", var6.startToEnd);
            this.writeXmlConstraint("app:layout_constraintStart_toStartOf", var6.startToStart);
            this.writeXmlConstraint("app:layout_constraintTop_toBottomOf", var6.topToBottom);
            this.writeXmlConstraint("app:layout_constraintTop_toTopOf", var6.topToTop);
            String[] var8 = new String[]{"spread", "wrap", "percent"};
            this.writeEnum("app:layout_constraintHeight_default", var6.heightDefault, var8, 0);
            this.writeVariable("app:layout_constraintHeight_percent", var6.heightPercent, 1.0F);
            this.writeDimension("app:layout_constraintHeight_min", var6.heightMin, 0);
            this.writeDimension("app:layout_constraintHeight_max", var6.heightMax, 0);
            this.writeBoolen("android:layout_constrainedHeight", var6.constrainedHeight, false);
            this.writeEnum("app:layout_constraintWidth_default", var6.widthDefault, var8, 0);
            this.writeVariable("app:layout_constraintWidth_percent", var6.widthPercent, 1.0F);
            this.writeDimension("app:layout_constraintWidth_min", var6.widthMin, 0);
            this.writeDimension("app:layout_constraintWidth_max", var6.widthMax, 0);
            this.writeBoolen("android:layout_constrainedWidth", var6.constrainedWidth, false);
            this.writeVariable("app:layout_constraintVertical_weight", var6.verticalWeight, -1.0F);
            this.writeVariable("app:layout_constraintHorizontal_weight", var6.horizontalWeight, -1.0F);
            this.writeVariable("app:layout_constraintHorizontal_chainStyle", var6.horizontalChainStyle);
            this.writeVariable("app:layout_constraintVertical_chainStyle", var6.verticalChainStyle);
            this.writeEnum("app:barrierDirection", var6.mBarrierDirection, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
            this.writeVariable("app:layout_constraintTag", var6.mConstraintTag, null);
            if (var6.mReferenceIds != null) {
               this.writeVariable("'ReferenceIds'", var6.mReferenceIds);
            }

            this.writer.write(" />\n");
         }

         this.writer.write("</ConstraintSet>\n");
      }

      void writeVariable(String var1, float var2, float var3) throws IOException {
         if (var2 != var3) {
            Writer var4 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append("\n       ");
            var5.append(var1);
            var4.write(var5.toString());
            Writer var6 = this.writer;
            StringBuilder var7 = new StringBuilder();
            var7.append("=\"");
            var7.append(var2);
            var7.append("\"");
            var6.write(var7.toString());
         }
      }

      void writeVariable(String var1, int var2) throws IOException {
         if (var2 != 0 && var2 != -1) {
            Writer var3 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("\n       ");
            var4.append(var1);
            var4.append("=\"");
            var4.append(var2);
            var4.append("\"\n");
            var3.write(var4.toString());
         }
      }

      void writeVariable(String var1, String var2) throws IOException {
         if (var2 != null) {
            this.writer.write(var1);
            this.writer.write(":");
            Writer var4 = this.writer;
            StringBuilder var3 = new StringBuilder();
            var3.append(", ");
            var3.append(var2);
            var4.write(var3.toString());
            this.writer.write("\n");
         }
      }

      void writeVariable(String var1, String var2, String var3) throws IOException {
         if (var2 != null && !var2.equals(var3)) {
            Writer var6 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("\n       ");
            var4.append(var1);
            var6.write(var4.toString());
            Writer var7 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append("=\"");
            var5.append(var2);
            var5.append("\"");
            var7.write(var5.toString());
         }
      }

      void writeVariable(String var1, int[] var2) throws IOException {
         if (var2 != null) {
            Writer var4 = this.writer;
            StringBuilder var5 = new StringBuilder();
            var5.append("\n       ");
            var5.append(var1);
            var4.write(var5.toString());
            this.writer.write(":");

            for (int var3 = 0; var3 < var2.length; var3++) {
               Writer var8 = this.writer;
               StringBuilder var7 = new StringBuilder();
               if (var3 == 0) {
                  var1 = "[";
               } else {
                  var1 = ", ";
               }

               var7.append(var1);
               var7.append(this.getName(var2[var3]));
               var8.write(var7.toString());
            }

            this.writer.write("],\n");
         }
      }

      void writeXmlConstraint(String var1, int var2) throws IOException {
         if (var2 != -1) {
            Writer var3 = this.writer;
            StringBuilder var4 = new StringBuilder();
            var4.append("\n       ");
            var4.append(var1);
            var3.write(var4.toString());
            Writer var5 = this.writer;
            StringBuilder var6 = new StringBuilder();
            var6.append("=\"");
            var6.append(this.getName(var2));
            var6.append("\"");
            var5.write(var6.toString());
         }
      }
   }
}
