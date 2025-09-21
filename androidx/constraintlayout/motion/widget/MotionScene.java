package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class MotionScene {
   static final int ANTICIPATE = 6;
   static final int BOUNCE = 4;
   private static final String CONSTRAINTSET_TAG = "ConstraintSet";
   private static final boolean DEBUG = false;
   static final int EASE_IN = 1;
   static final int EASE_IN_OUT = 0;
   static final int EASE_OUT = 2;
   private static final String INCLUDE_TAG = "include";
   private static final String INCLUDE_TAG_UC = "Include";
   private static final int INTERPOLATOR_REFERENCE_ID = -2;
   private static final String KEYFRAMESET_TAG = "KeyFrameSet";
   public static final int LAYOUT_CALL_MEASURE = 2;
   public static final int LAYOUT_HONOR_REQUEST = 1;
   public static final int LAYOUT_IGNORE_REQUEST = 0;
   static final int LINEAR = 3;
   private static final int MIN_DURATION = 8;
   private static final String MOTIONSCENE_TAG = "MotionScene";
   private static final String ONCLICK_TAG = "OnClick";
   private static final String ONSWIPE_TAG = "OnSwipe";
   static final int OVERSHOOT = 5;
   private static final int SPLINE_STRING = -1;
   private static final String STATESET_TAG = "StateSet";
   private static final String TAG = "MotionScene";
   static final int TRANSITION_BACKWARD = 0;
   static final int TRANSITION_FORWARD = 1;
   private static final String TRANSITION_TAG = "Transition";
   public static final int UNSET = -1;
   private static final String VIEW_TRANSITION = "ViewTransition";
   private boolean DEBUG_DESKTOP;
   private ArrayList<MotionScene.Transition> mAbstractTransitionList;
   private HashMap<String, Integer> mConstraintSetIdMap;
   private SparseArray<ConstraintSet> mConstraintSetMap;
   MotionScene.Transition mCurrentTransition;
   private int mDefaultDuration;
   private MotionScene.Transition mDefaultTransition;
   private SparseIntArray mDeriveMap;
   private boolean mDisableAutoTransition;
   private boolean mIgnoreTouch;
   private MotionEvent mLastTouchDown;
   float mLastTouchX;
   float mLastTouchY;
   private int mLayoutDuringTransition;
   private final MotionLayout mMotionLayout;
   private boolean mMotionOutsideRegion;
   private boolean mRtl;
   StateSet mStateSet = null;
   private ArrayList<MotionScene.Transition> mTransitionList;
   private MotionLayout.MotionTracker mVelocityTracker;
   final ViewTransitionController mViewTransitionController;

   MotionScene(Context var1, MotionLayout var2, int var3) {
      this.mCurrentTransition = null;
      this.mDisableAutoTransition = false;
      this.mTransitionList = new ArrayList<>();
      this.mDefaultTransition = null;
      this.mAbstractTransitionList = new ArrayList<>();
      this.mConstraintSetMap = new SparseArray();
      this.mConstraintSetIdMap = new HashMap<>();
      this.mDeriveMap = new SparseIntArray();
      this.DEBUG_DESKTOP = false;
      this.mDefaultDuration = 400;
      this.mLayoutDuringTransition = 0;
      this.mIgnoreTouch = false;
      this.mMotionOutsideRegion = false;
      this.mMotionLayout = var2;
      this.mViewTransitionController = new ViewTransitionController(var2);
      this.load(var1, var3);
      this.mConstraintSetMap.put(R.id.motion_base, new ConstraintSet());
      this.mConstraintSetIdMap.put("motion_base", R.id.motion_base);
   }

   public MotionScene(MotionLayout var1) {
      this.mCurrentTransition = null;
      this.mDisableAutoTransition = false;
      this.mTransitionList = new ArrayList<>();
      this.mDefaultTransition = null;
      this.mAbstractTransitionList = new ArrayList<>();
      this.mConstraintSetMap = new SparseArray();
      this.mConstraintSetIdMap = new HashMap<>();
      this.mDeriveMap = new SparseIntArray();
      this.DEBUG_DESKTOP = false;
      this.mDefaultDuration = 400;
      this.mLayoutDuringTransition = 0;
      this.mIgnoreTouch = false;
      this.mMotionOutsideRegion = false;
      this.mMotionLayout = var1;
      this.mViewTransitionController = new ViewTransitionController(var1);
   }

   private int getId(Context var1, String var2) {
      int var3;
      if (var2.contains("/")) {
         String var5 = var2.substring(var2.indexOf(47) + 1);
         int var4 = var1.getResources().getIdentifier(var5, "id", var1.getPackageName());
         var3 = var4;
         if (this.DEBUG_DESKTOP) {
            PrintStream var6 = System.out;
            StringBuilder var8 = new StringBuilder();
            var8.append("id getMap res = ");
            var8.append(var4);
            var6.println(var8.toString());
            var3 = var4;
         }
      } else {
         var3 = -1;
      }

      int var7 = var3;
      if (var3 == -1) {
         if (var2 != null && var2.length() > 1) {
            var7 = Integer.parseInt(var2.substring(1));
         } else {
            Log.e("MotionScene", "error in parsing id");
            var7 = var3;
         }
      }

      return var7;
   }

   private int getIndex(MotionScene.Transition var1) {
      int var3 = var1.mId;
      if (var3 != -1) {
         for (int var2 = 0; var2 < this.mTransitionList.size(); var2++) {
            if (this.mTransitionList.get(var2).mId == var3) {
               return var2;
            }
         }

         return -1;
      } else {
         throw new IllegalArgumentException("The transition must have an id");
      }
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

   private int getRealID(int var1) {
      StateSet var3 = this.mStateSet;
      if (var3 != null) {
         int var2 = var3.stateGetConstraintID(var1, -1, -1);
         if (var2 != -1) {
            return var2;
         }
      }

      return var1;
   }

   private boolean hasCycleDependency(int var1) {
      int var3 = this.mDeriveMap.get(var1);

      for (int var2 = this.mDeriveMap.size(); var3 > 0; var2--) {
         if (var3 == var1) {
            return true;
         }

         if (var2 < 0) {
            return true;
         }

         var3 = this.mDeriveMap.get(var3);
      }

      return false;
   }

   private boolean isProcessingTouch() {
      boolean var1;
      if (this.mVelocityTracker != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void load(Context var1, int var2) {
      XmlResourceParser var7 = var1.getResources().getXml(var2);
      MotionScene.Transition var5 = null;

      XmlPullParserException var81;
      label323: {
         label307: {
            int var3;
            try {
               var3 = var7.getEventType();
            } catch (XmlPullParserException var66) {
               var81 = var66;
               boolean var82 = false;
               break label323;
            } catch (IOException var67) {
               var10000 = var67;
               boolean var10001 = false;
               break label307;
            }

            label304:
            while (true) {
               byte var4 = 1;
               if (var3 == 1) {
                  return;
               }

               MotionScene.Transition var6;
               if (var3 != 0) {
                  if (var3 != 2) {
                     var6 = var5;
                  } else {
                     String var8;
                     try {
                        var8 = var7.getName();
                        if (this.DEBUG_DESKTOP) {
                           PrintStream var9 = System.out;
                           StringBuilder var74 = new StringBuilder();
                           var74.append("parsing = ");
                           var74.append(var8);
                           var9.println(var74.toString());
                        }
                     } catch (XmlPullParserException var64) {
                        var81 = var64;
                        boolean var84 = false;
                        break label323;
                     } catch (IOException var65) {
                        var10000 = var65;
                        boolean var83 = false;
                        break;
                     }

                     try {
                        var3 = var8.hashCode();
                     } catch (XmlPullParserException var40) {
                        var81 = var40;
                        boolean var86 = false;
                        break label323;
                     } catch (IOException var41) {
                        var10000 = var41;
                        boolean var85 = false;
                        break;
                     }

                     label292: {
                        label291: {
                           label290: {
                              label289: {
                                 label288: {
                                    label287: {
                                       label286: {
                                          label285: {
                                             label284: {
                                                label283: {
                                                   label282: {
                                                      switch (var3) {
                                                         case -1349929691:
                                                            try {
                                                               if (var8.equals("ConstraintSet")) {
                                                                  break label282;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var62) {
                                                               var81 = var62;
                                                               boolean var106 = false;
                                                               break label323;
                                                            } catch (IOException var63) {
                                                               var10000 = var63;
                                                               boolean var105 = false;
                                                               break label304;
                                                            }
                                                         case -1239391468:
                                                            try {
                                                               if (var8.equals("KeyFrameSet")) {
                                                                  break label283;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var60) {
                                                               var81 = var60;
                                                               boolean var104 = false;
                                                               break label323;
                                                            } catch (IOException var61) {
                                                               var10000 = var61;
                                                               boolean var103 = false;
                                                               break label304;
                                                            }
                                                         case -687739768:
                                                            try {
                                                               if (var8.equals("Include")) {
                                                                  break label284;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var58) {
                                                               var81 = var58;
                                                               boolean var102 = false;
                                                               break label323;
                                                            } catch (IOException var59) {
                                                               var10000 = var59;
                                                               boolean var101 = false;
                                                               break label304;
                                                            }
                                                         case 61998586:
                                                            try {
                                                               if (var8.equals("ViewTransition")) {
                                                                  break label285;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var56) {
                                                               var81 = var56;
                                                               boolean var100 = false;
                                                               break label323;
                                                            } catch (IOException var57) {
                                                               var10000 = var57;
                                                               boolean var99 = false;
                                                               break label304;
                                                            }
                                                         case 269306229:
                                                            try {
                                                               if (var8.equals("Transition")) {
                                                                  break label286;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var54) {
                                                               var81 = var54;
                                                               boolean var98 = false;
                                                               break label323;
                                                            } catch (IOException var55) {
                                                               var10000 = var55;
                                                               boolean var97 = false;
                                                               break label304;
                                                            }
                                                         case 312750793:
                                                            try {
                                                               if (var8.equals("OnClick")) {
                                                                  break label287;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var52) {
                                                               var81 = var52;
                                                               boolean var96 = false;
                                                               break label323;
                                                            } catch (IOException var53) {
                                                               var10000 = var53;
                                                               boolean var95 = false;
                                                               break label304;
                                                            }
                                                         case 327855227:
                                                            try {
                                                               if (var8.equals("OnSwipe")) {
                                                                  break label288;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var50) {
                                                               var81 = var50;
                                                               boolean var94 = false;
                                                               break label323;
                                                            } catch (IOException var51) {
                                                               var10000 = var51;
                                                               boolean var93 = false;
                                                               break label304;
                                                            }
                                                         case 793277014:
                                                            try {
                                                               if (var8.equals("MotionScene")) {
                                                                  break label289;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var48) {
                                                               var81 = var48;
                                                               boolean var92 = false;
                                                               break label323;
                                                            } catch (IOException var49) {
                                                               var10000 = var49;
                                                               boolean var91 = false;
                                                               break label304;
                                                            }
                                                         case 1382829617:
                                                            try {
                                                               if (var8.equals("StateSet")) {
                                                                  break label290;
                                                               }
                                                               break;
                                                            } catch (XmlPullParserException var46) {
                                                               var81 = var46;
                                                               boolean var90 = false;
                                                               break label323;
                                                            } catch (IOException var47) {
                                                               var10000 = var47;
                                                               boolean var89 = false;
                                                               break label304;
                                                            }
                                                         case 1942574248:
                                                            try {
                                                               if (var8.equals("include")) {
                                                                  break label291;
                                                               }
                                                            } catch (XmlPullParserException var44) {
                                                               var81 = var44;
                                                               boolean var88 = false;
                                                               break label323;
                                                            } catch (IOException var45) {
                                                               var10000 = var45;
                                                               boolean var87 = false;
                                                               break label304;
                                                            }
                                                      }

                                                      var71 = -1;
                                                      break label292;
                                                   }

                                                   var71 = 5;
                                                   break label292;
                                                }

                                                var71 = 8;
                                                break label292;
                                             }

                                             var71 = 7;
                                             break label292;
                                          }

                                          var71 = 9;
                                          break label292;
                                       }

                                       var71 = var4;
                                       break label292;
                                    }

                                    var71 = 3;
                                    break label292;
                                 }

                                 var71 = 2;
                                 break label292;
                              }

                              var71 = 0;
                              break label292;
                           }

                           var71 = 4;
                           break label292;
                        }

                        var71 = 6;
                     }

                     switch (var71) {
                        case 0:
                           try {
                              this.parseMotionSceneTags(var1, var7);
                           } catch (XmlPullParserException var14) {
                              var81 = var14;
                              boolean var134 = false;
                              break label323;
                           } catch (IOException var15) {
                              var10000 = var15;
                              boolean var133 = false;
                              break label304;
                           }

                           var6 = var5;
                           break;
                        case 1:
                           try {
                              ArrayList var73 = this.mTransitionList;
                              var6 = new MotionScene.Transition(this, var1, var7);
                              var73.add(var6);
                              if (this.mCurrentTransition == null && !var6.mIsAbstract) {
                                 this.mCurrentTransition = var6;
                                 if (var6.mTouchResponse != null) {
                                    this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
                                 }
                              }
                           } catch (XmlPullParserException var20) {
                              var81 = var20;
                              boolean var126 = false;
                              break label323;
                           } catch (IOException var21) {
                              var10000 = var21;
                              boolean var125 = false;
                              break label304;
                           }

                           label243: {
                              try {
                                 if (!var6.mIsAbstract) {
                                    break;
                                 }

                                 if (var6.mConstraintSetEnd == -1) {
                                    this.mDefaultTransition = var6;
                                    break label243;
                                 }
                              } catch (XmlPullParserException var42) {
                                 var81 = var42;
                                 boolean var128 = false;
                                 break label323;
                              } catch (IOException var43) {
                                 var10000 = var43;
                                 boolean var127 = false;
                                 break label304;
                              }

                              try {
                                 this.mAbstractTransitionList.add(var6);
                              } catch (XmlPullParserException var18) {
                                 var81 = var18;
                                 boolean var130 = false;
                                 break label323;
                              } catch (IOException var19) {
                                 var10000 = var19;
                                 boolean var129 = false;
                                 break label304;
                              }
                           }

                           try {
                              this.mTransitionList.remove(var6);
                              break;
                           } catch (XmlPullParserException var16) {
                              var81 = var16;
                              boolean var132 = false;
                              break label323;
                           } catch (IOException var17) {
                              var10000 = var17;
                              boolean var131 = false;
                              break label304;
                           }
                        case 2:
                           if (var5 == null) {
                              try {
                                 String var77 = var1.getResources().getResourceEntryName(var2);
                                 var3 = var7.getLineNumber();
                                 StringBuilder var80 = new StringBuilder();
                                 var80.append(" OnSwipe (");
                                 var80.append(var77);
                                 var80.append(".xml:");
                                 var80.append(var3);
                                 var80.append(")");
                                 Log.v("MotionScene", var80.toString());
                              } catch (XmlPullParserException var24) {
                                 var81 = var24;
                                 boolean var122 = false;
                                 break label323;
                              } catch (IOException var25) {
                                 var10000 = var25;
                                 boolean var121 = false;
                                 break label304;
                              }
                           }

                           var6 = var5;
                           if (var5 != null) {
                              try {
                                 TouchResponse var78 = new TouchResponse(var1, this.mMotionLayout, var7);
                                 var5.mTouchResponse = var78;
                              } catch (XmlPullParserException var22) {
                                 var81 = var22;
                                 boolean var124 = false;
                                 break label323;
                              } catch (IOException var23) {
                                 var10000 = var23;
                                 boolean var123 = false;
                                 break label304;
                              }

                              var6 = var5;
                           }
                           break;
                        case 3:
                           var6 = var5;
                           if (var5 != null) {
                              try {
                                 var5.addOnClick(var1, var7);
                              } catch (XmlPullParserException var26) {
                                 var81 = var26;
                                 boolean var120 = false;
                                 break label323;
                              } catch (IOException var27) {
                                 var10000 = var27;
                                 boolean var119 = false;
                                 break label304;
                              }

                              var6 = var5;
                           }
                           break;
                        case 4:
                           try {
                              StateSet var76 = new StateSet(var1, var7);
                              this.mStateSet = var76;
                           } catch (XmlPullParserException var28) {
                              var81 = var28;
                              boolean var118 = false;
                              break label323;
                           } catch (IOException var29) {
                              var10000 = var29;
                              boolean var117 = false;
                              break label304;
                           }

                           var6 = var5;
                           break;
                        case 5:
                           try {
                              this.parseConstraintSet(var1, var7);
                           } catch (XmlPullParserException var30) {
                              var81 = var30;
                              boolean var116 = false;
                              break label323;
                           } catch (IOException var31) {
                              var10000 = var31;
                              boolean var115 = false;
                              break label304;
                           }

                           var6 = var5;
                           break;
                        case 6:
                        case 7:
                           try {
                              this.parseInclude(var1, var7);
                           } catch (XmlPullParserException var32) {
                              var81 = var32;
                              boolean var114 = false;
                              break label323;
                           } catch (IOException var33) {
                              var10000 = var33;
                              boolean var113 = false;
                              break label304;
                           }

                           var6 = var5;
                           break;
                        case 8:
                           try {
                              var79 = new KeyFrames(var1, var7);
                           } catch (XmlPullParserException var36) {
                              var81 = var36;
                              boolean var110 = false;
                              break label323;
                           } catch (IOException var37) {
                              var10000 = var37;
                              boolean var109 = false;
                              break label304;
                           }

                           var6 = var5;
                           if (var5 != null) {
                              try {
                                 var5.mKeyFramesList.add(var79);
                              } catch (XmlPullParserException var34) {
                                 var81 = var34;
                                 boolean var112 = false;
                                 break label323;
                              } catch (IOException var35) {
                                 var10000 = var35;
                                 boolean var111 = false;
                                 break label304;
                              }

                              var6 = var5;
                           }
                           break;
                        case 9:
                           try {
                              ViewTransition var75 = new ViewTransition(var1, var7);
                              this.mViewTransitionController.add(var75);
                           } catch (XmlPullParserException var38) {
                              var81 = var38;
                              boolean var108 = false;
                              break label323;
                           } catch (IOException var39) {
                              var10000 = var39;
                              boolean var107 = false;
                              break label304;
                           }

                           var6 = var5;
                           break;
                        default:
                           var6 = var5;
                     }
                  }
               } else {
                  try {
                     var7.getName();
                  } catch (XmlPullParserException var12) {
                     var81 = var12;
                     boolean var136 = false;
                     break label323;
                  } catch (IOException var13) {
                     var10000 = var13;
                     boolean var135 = false;
                     break;
                  }

                  var6 = var5;
               }

               try {
                  var3 = var7.next();
               } catch (XmlPullParserException var10) {
                  var81 = var10;
                  boolean var138 = false;
                  break label323;
               } catch (IOException var11) {
                  var10000 = var11;
                  boolean var137 = false;
                  break;
               }

               var5 = var6;
            }
         }

         IOException var68 = var10000;
         var68.printStackTrace();
         return;
      }

      XmlPullParserException var69 = var81;
      var69.printStackTrace();
   }

   private int parseConstraintSet(Context var1, XmlPullParser var2) {
      ConstraintSet var9 = new ConstraintSet();
      var9.setForceId(false);
      int var7 = var2.getAttributeCount();
      int var5 = 0;
      int var6 = -1;

      int var4;
      for (var4 = -1; var5 < var7; var5++) {
         String var11 = var2.getAttributeName(var5);
         String var8 = var2.getAttributeValue(var5);
         if (this.DEBUG_DESKTOP) {
            PrintStream var10 = System.out;
            StringBuilder var12 = new StringBuilder();
            var12.append("id string = ");
            var12.append(var8);
            var10.println(var12.toString());
         }

         byte var3;
         label76: {
            var11.hashCode();
            switch (var11.hashCode()) {
               case -1496482599:
                  if (var11.equals("deriveConstraintsFrom")) {
                     var3 = 0;
                     break label76;
                  }
                  break;
               case -1153153640:
                  if (var11.equals("constraintRotate")) {
                     var3 = 1;
                     break label76;
                  }
                  break;
               case 3355:
                  if (var11.equals("id")) {
                     var3 = 2;
                     break label76;
                  }
            }

            var3 = -1;
         }

         switch (var3) {
            case 0:
               var4 = this.getId(var1, var8);
               break;
            case 1:
               try {
                  var9.mRotate = Integer.parseInt(var8);
               } catch (NumberFormatException var13) {
                  label87: {
                     var8.hashCode();
                     switch (var8.hashCode()) {
                        case -768416914:
                           if (var8.equals("x_left")) {
                              var3 = 0;
                              break label87;
                           }
                           break;
                        case 3317767:
                           if (var8.equals("left")) {
                              var3 = 1;
                              break label87;
                           }
                           break;
                        case 3387192:
                           if (var8.equals("none")) {
                              var3 = 2;
                              break label87;
                           }
                           break;
                        case 108511772:
                           if (var8.equals("right")) {
                              var3 = 3;
                              break label87;
                           }
                           break;
                        case 1954540437:
                           if (var8.equals("x_right")) {
                              var3 = 4;
                              break label87;
                           }
                     }

                     var3 = -1;
                  }

                  switch (var3) {
                     case 0:
                        var9.mRotate = 4;
                        break;
                     case 1:
                        var9.mRotate = 2;
                        break;
                     case 2:
                        var9.mRotate = 0;
                        break;
                     case 3:
                        var9.mRotate = 1;
                        break;
                     case 4:
                        var9.mRotate = 3;
                  }
               }
               break;
            case 2:
               var6 = this.getId(var1, var8);
               this.mConstraintSetIdMap.put(stripID(var8), var6);
               var9.mIdString = Debug.getName(var1, var6);
         }
      }

      if (var6 != -1) {
         if (this.mMotionLayout.mDebugPath != 0) {
            var9.setValidateOnParse(true);
         }

         var9.load(var1, var2);
         if (var4 != -1) {
            this.mDeriveMap.put(var6, var4);
         }

         this.mConstraintSetMap.put(var6, var9);
      }

      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private int parseInclude(Context var1, int var2) {
      XmlResourceParser var4 = var1.getResources().getXml(var2);

      XmlPullParserException var16;
      label59: {
         label48: {
            try {
               var2 = var4.getEventType();
            } catch (XmlPullParserException var11) {
               var16 = var11;
               boolean var17 = false;
               break label59;
            } catch (IOException var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label48;
            }

            while (true) {
               if (var2 == 1) {
                  return -1;
               }

               String var3;
               try {
                  var3 = var4.getName();
               } catch (XmlPullParserException var9) {
                  var16 = var9;
                  boolean var19 = false;
                  break label59;
               } catch (IOException var10) {
                  var10000 = var10;
                  boolean var18 = false;
                  break;
               }

               if (2 == var2) {
                  try {
                     if ("ConstraintSet".equals(var3)) {
                        return this.parseConstraintSet(var1, var4);
                     }
                  } catch (XmlPullParserException var7) {
                     var16 = var7;
                     boolean var21 = false;
                     break label59;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var20 = false;
                     break;
                  }
               }

               try {
                  var2 = var4.next();
               } catch (XmlPullParserException var5) {
                  var16 = var5;
                  boolean var23 = false;
                  break label59;
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var22 = false;
                  break;
               }
            }
         }

         IOException var13 = var10000;
         var13.printStackTrace();
         return -1;
      }

      XmlPullParserException var14 = var16;
      var14.printStackTrace();
      return -1;
   }

   private void parseInclude(Context var1, XmlPullParser var2) {
      TypedArray var6 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.include);
      int var4 = var6.getIndexCount();

      for (int var3 = 0; var3 < var4; var3++) {
         int var5 = var6.getIndex(var3);
         if (var5 == R.styleable.include_constraintSet) {
            this.parseInclude(var1, var6.getResourceId(var5, -1));
         }
      }

      var6.recycle();
   }

   private void parseMotionSceneTags(Context var1, XmlPullParser var2) {
      TypedArray var6 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.MotionScene);
      int var4 = var6.getIndexCount();

      for (int var3 = 0; var3 < var4; var3++) {
         int var5 = var6.getIndex(var3);
         if (var5 == R.styleable.MotionScene_defaultDuration) {
            var5 = var6.getInt(var5, this.mDefaultDuration);
            this.mDefaultDuration = var5;
            if (var5 < 8) {
               this.mDefaultDuration = 8;
            }
         } else if (var5 == R.styleable.MotionScene_layoutDuringTransition) {
            this.mLayoutDuringTransition = var6.getInteger(var5, 0);
         }
      }

      var6.recycle();
   }

   private void readConstraintChain(int var1, MotionLayout var2) {
      ConstraintSet var3 = (ConstraintSet)this.mConstraintSetMap.get(var1);
      var3.derivedState = var3.mIdString;
      var1 = this.mDeriveMap.get(var1);
      if (var1 > 0) {
         this.readConstraintChain(var1, var2);
         ConstraintSet var6 = (ConstraintSet)this.mConstraintSetMap.get(var1);
         if (var6 == null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("ERROR! invalid deriveConstraintsFrom: @id/");
            var7.append(Debug.getName(this.mMotionLayout.getContext(), var1));
            Log.e("MotionScene", var7.toString());
            return;
         }

         StringBuilder var4 = new StringBuilder();
         var4.append(var3.derivedState);
         var4.append("/");
         var4.append(var6.derivedState);
         var3.derivedState = var4.toString();
         var3.readFallback(var6);
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append(var3.derivedState);
         var8.append("  layout");
         var3.derivedState = var8.toString();
         var3.readFallback(var2);
      }

      var3.applyDeltaFrom(var3);
   }

   public static String stripID(String var0) {
      if (var0 == null) {
         return "";
      } else {
         int var1 = var0.indexOf(47);
         return var1 < 0 ? var0 : var0.substring(var1 + 1);
      }
   }

   public void addOnClickListeners(MotionLayout var1, int var2) {
      for (MotionScene.Transition var4 : this.mTransitionList) {
         if (var4.mOnClicks.size() > 0) {
            Iterator var9 = var4.mOnClicks.iterator();

            while (var9.hasNext()) {
               ((MotionScene.Transition.TransitionOnClick)var9.next()).removeOnClickListeners(var1);
            }
         }
      }

      for (MotionScene.Transition var10 : this.mAbstractTransitionList) {
         if (var10.mOnClicks.size() > 0) {
            Iterator var11 = var10.mOnClicks.iterator();

            while (var11.hasNext()) {
               ((MotionScene.Transition.TransitionOnClick)var11.next()).removeOnClickListeners(var1);
            }
         }
      }

      for (MotionScene.Transition var12 : this.mTransitionList) {
         if (var12.mOnClicks.size() > 0) {
            Iterator var7 = var12.mOnClicks.iterator();

            while (var7.hasNext()) {
               ((MotionScene.Transition.TransitionOnClick)var7.next()).addOnClickListeners(var1, var2, var12);
            }
         }
      }

      for (MotionScene.Transition var8 : this.mAbstractTransitionList) {
         if (var8.mOnClicks.size() > 0) {
            Iterator var14 = var8.mOnClicks.iterator();

            while (var14.hasNext()) {
               ((MotionScene.Transition.TransitionOnClick)var14.next()).addOnClickListeners(var1, var2, var8);
            }
         }
      }
   }

   public void addTransition(MotionScene.Transition var1) {
      int var2 = this.getIndex(var1);
      if (var2 == -1) {
         this.mTransitionList.add(var1);
      } else {
         this.mTransitionList.set(var2, var1);
      }
   }

   public boolean applyViewTransition(int var1, MotionController var2) {
      return this.mViewTransitionController.applyViewTransition(var1, var2);
   }

   boolean autoTransition(MotionLayout var1, int var2) {
      if (this.isProcessingTouch()) {
         return false;
      } else if (this.mDisableAutoTransition) {
         return false;
      } else {
         for (MotionScene.Transition var3 : this.mTransitionList) {
            if (var3.mAutoTransition != 0) {
               MotionScene.Transition var4 = this.mCurrentTransition;
               if (var4 != var3 || !var4.isTransitionFlag(2)) {
                  if (var2 != var3.mConstraintSetStart || var3.mAutoTransition != 4 && var3.mAutoTransition != 2) {
                     if (var2 != var3.mConstraintSetEnd || var3.mAutoTransition != 3 && var3.mAutoTransition != 1) {
                        continue;
                     }

                     var1.setState(MotionLayout.TransitionState.FINISHED);
                     var1.setTransition(var3);
                     if (var3.mAutoTransition == 3) {
                        var1.transitionToStart();
                        var1.setState(MotionLayout.TransitionState.SETUP);
                        var1.setState(MotionLayout.TransitionState.MOVING);
                     } else {
                        var1.setProgress(0.0F);
                        var1.evaluate(true);
                        var1.setState(MotionLayout.TransitionState.SETUP);
                        var1.setState(MotionLayout.TransitionState.MOVING);
                        var1.setState(MotionLayout.TransitionState.FINISHED);
                        var1.onNewStateAttachHandlers();
                     }

                     return true;
                  }

                  var1.setState(MotionLayout.TransitionState.FINISHED);
                  var1.setTransition(var3);
                  if (var3.mAutoTransition == 4) {
                     var1.transitionToEnd();
                     var1.setState(MotionLayout.TransitionState.SETUP);
                     var1.setState(MotionLayout.TransitionState.MOVING);
                  } else {
                     var1.setProgress(1.0F);
                     var1.evaluate(true);
                     var1.setState(MotionLayout.TransitionState.SETUP);
                     var1.setState(MotionLayout.TransitionState.MOVING);
                     var1.setState(MotionLayout.TransitionState.FINISHED);
                     var1.onNewStateAttachHandlers();
                  }

                  return true;
               }
            }
         }

         return false;
      }
   }

   public MotionScene.Transition bestTransitionFor(int var1, float var2, float var3, MotionEvent var4) {
      if (var1 == -1) {
         return this.mCurrentTransition;
      } else {
         List var9 = this.getTransitionsWithState(var1);
         float var5 = 0.0F;
         MotionScene.Transition var8 = null;
         RectF var10 = new RectF();

         for (MotionScene.Transition var17 : var9) {
            if (!var17.mDisable && var17.mTouchResponse != null) {
               var17.mTouchResponse.setRTL(this.mRtl);
               RectF var12 = var17.mTouchResponse.getTouchRegion(this.mMotionLayout, var10);
               if (var12 == null || var4 == null || var12.contains(var4.getX(), var4.getY())) {
                  var12 = var17.mTouchResponse.getLimitBoundsTo(this.mMotionLayout, var10);
                  if (var12 == null || var4 == null || var12.contains(var4.getX(), var4.getY())) {
                     float var7 = var17.mTouchResponse.dot(var2, var3);
                     float var6 = var7;
                     if (var17.mTouchResponse.mIsRotateMode) {
                        var6 = var7;
                        if (var4 != null) {
                           var7 = var4.getX() - var17.mTouchResponse.mRotateCenterX;
                           var6 = var4.getY() - var17.mTouchResponse.mRotateCenterY;
                           var6 = (float)(Math.atan2((double)(var3 + var6), (double)(var2 + var7)) - Math.atan2((double)var7, (double)var6)) * 10.0F;
                        }
                     }

                     if (var17.mConstraintSetEnd == var1) {
                        var7 = -1.0F;
                     } else {
                        var7 = 1.1F;
                     }

                     var6 *= var7;
                     if (var6 > var5) {
                        var8 = var17;
                        var5 = var6;
                     }
                  }
               }
            }
         }

         return var8;
      }
   }

   public void disableAutoTransition(boolean var1) {
      this.mDisableAutoTransition = var1;
   }

   public void enableViewTransition(int var1, boolean var2) {
      this.mViewTransitionController.enableViewTransition(var1, var2);
   }

   public int gatPathMotionArc() {
      MotionScene.Transition var2 = this.mCurrentTransition;
      int var1;
      if (var2 != null) {
         var1 = var2.mPathMotionArc;
      } else {
         var1 = -1;
      }

      return var1;
   }

   int getAutoCompleteMode() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getAutoCompleteMode() : 0;
   }

   ConstraintSet getConstraintSet(int var1) {
      return this.getConstraintSet(var1, -1, -1);
   }

   ConstraintSet getConstraintSet(int var1, int var2, int var3) {
      if (this.DEBUG_DESKTOP) {
         PrintStream var5 = System.out;
         StringBuilder var6 = new StringBuilder();
         var6.append("id ");
         var6.append(var1);
         var5.println(var6.toString());
         var5 = System.out;
         var6 = new StringBuilder();
         var6.append("size ");
         var6.append(this.mConstraintSetMap.size());
         var5.println(var6.toString());
      }

      StateSet var9 = this.mStateSet;
      int var4 = var1;
      if (var9 != null) {
         var2 = var9.stateGetConstraintID(var1, var2, var3);
         var4 = var1;
         if (var2 != -1) {
            var4 = var2;
         }
      }

      if (this.mConstraintSetMap.get(var4) == null) {
         StringBuilder var10 = new StringBuilder();
         var10.append("Warning could not find ConstraintSet id/");
         var10.append(Debug.getName(this.mMotionLayout.getContext(), var4));
         var10.append(" In MotionScene");
         Log.e("MotionScene", var10.toString());
         SparseArray var11 = this.mConstraintSetMap;
         return (ConstraintSet)var11.get(var11.keyAt(0));
      } else {
         return (ConstraintSet)this.mConstraintSetMap.get(var4);
      }
   }

   public ConstraintSet getConstraintSet(Context var1, String var2) {
      if (this.DEBUG_DESKTOP) {
         PrintStream var6 = System.out;
         StringBuilder var5 = new StringBuilder();
         var5.append("id ");
         var5.append(var2);
         var6.println(var5.toString());
         PrintStream var8 = System.out;
         StringBuilder var10 = new StringBuilder();
         var10.append("size ");
         var10.append(this.mConstraintSetMap.size());
         var8.println(var10.toString());
      }

      for (int var3 = 0; var3 < this.mConstraintSetMap.size(); var3++) {
         int var4 = this.mConstraintSetMap.keyAt(var3);
         String var11 = var1.getResources().getResourceName(var4);
         if (this.DEBUG_DESKTOP) {
            PrintStream var9 = System.out;
            StringBuilder var7 = new StringBuilder();
            var7.append("Id for <");
            var7.append(var3);
            var7.append("> is <");
            var7.append(var11);
            var7.append("> looking for <");
            var7.append(var2);
            var7.append(">");
            var9.println(var7.toString());
         }

         if (var2.equals(var11)) {
            return (ConstraintSet)this.mConstraintSetMap.get(var4);
         }
      }

      return null;
   }

   public int[] getConstraintSetIds() {
      int var2 = this.mConstraintSetMap.size();
      int[] var3 = new int[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = this.mConstraintSetMap.keyAt(var1);
      }

      return var3;
   }

   public ArrayList<MotionScene.Transition> getDefinedTransitions() {
      return this.mTransitionList;
   }

   public int getDuration() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null ? var1.mDuration : this.mDefaultDuration;
   }

   int getEndId() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 == null ? -1 : var1.mConstraintSetEnd;
   }

   public Interpolator getInterpolator() {
      int var1 = this.mCurrentTransition.mDefaultInterpolator;
      if (var1 != -2) {
         if (var1 != -1) {
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 4) {
                        if (var1 != 5) {
                           return var1 != 6 ? null : new AnticipateInterpolator();
                        } else {
                           return new OvershootInterpolator();
                        }
                     } else {
                        return new BounceInterpolator();
                     }
                  } else {
                     return new DecelerateInterpolator();
                  }
               } else {
                  return new AccelerateInterpolator();
               }
            } else {
               return new AccelerateDecelerateInterpolator();
            }
         } else {
            return new Interpolator(this, Easing.getInterpolator(this.mCurrentTransition.mDefaultInterpolatorString)) {
               final MotionScene this$0;
               final Easing val$easing;

               {
                  this.this$0 = var1;
                  this.val$easing = var2;
               }

               public float getInterpolation(float var1) {
                  return (float)this.val$easing.get((double)var1);
               }
            };
         }
      } else {
         return AnimationUtils.loadInterpolator(this.mMotionLayout.getContext(), this.mCurrentTransition.mDefaultInterpolatorID);
      }
   }

   Key getKeyFrame(Context var1, int var2, int var3, int var4) {
      MotionScene.Transition var9 = this.mCurrentTransition;
      if (var9 == null) {
         return null;
      } else {
         for (KeyFrames var6 : var9.mKeyFramesList) {
            for (Integer var7 : var6.getKeys()) {
               if (var3 == var7) {
                  for (Key var11 : var6.getKeyFramesForView(var7)) {
                     if (var11.mFramePosition == var4 && var11.mType == var2) {
                        return var11;
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   public void getKeyFrames(MotionController var1) {
      MotionScene.Transition var2 = this.mCurrentTransition;
      if (var2 == null) {
         var2 = this.mDefaultTransition;
         if (var2 != null) {
            Iterator var5 = var2.mKeyFramesList.iterator();

            while (var5.hasNext()) {
               ((KeyFrames)var5.next()).addFrames(var1);
            }
         }
      } else {
         Iterator var3 = var2.mKeyFramesList.iterator();

         while (var3.hasNext()) {
            ((KeyFrames)var3.next()).addFrames(var1);
         }
      }
   }

   float getMaxAcceleration() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getMaxAcceleration() : 0.0F;
   }

   float getMaxVelocity() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getMaxVelocity() : 0.0F;
   }

   boolean getMoveWhenScrollAtTop() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getMoveWhenScrollAtTop() : false;
   }

   public float getPathPercent(View var1, int var2) {
      return 0.0F;
   }

   float getProgressDirection(float var1, float var2) {
      MotionScene.Transition var3 = this.mCurrentTransition;
      return var3 != null && var3.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getProgressDirection(var1, var2) : 0.0F;
   }

   int getSpringBoundary() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getSpringBoundary() : 0;
   }

   float getSpringDamping() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getSpringDamping() : 0.0F;
   }

   float getSpringMass() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getSpringMass() : 0.0F;
   }

   float getSpringStiffiness() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getSpringStiffness() : 0.0F;
   }

   float getSpringStopThreshold() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getSpringStopThreshold() : 0.0F;
   }

   public float getStaggered() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 != null ? var1.mStagger : 0.0F;
   }

   int getStartId() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      return var1 == null ? -1 : var1.mConstraintSetStart;
   }

   public MotionScene.Transition getTransitionById(int var1) {
      for (MotionScene.Transition var2 : this.mTransitionList) {
         if (var2.mId == var1) {
            return var2;
         }
      }

      return null;
   }

   int getTransitionDirection(int var1) {
      Iterator var2 = this.mTransitionList.iterator();

      while (var2.hasNext()) {
         if (((MotionScene.Transition)var2.next()).mConstraintSetStart == var1) {
            return 0;
         }
      }

      return 1;
   }

   public List<MotionScene.Transition> getTransitionsWithState(int var1) {
      var1 = this.getRealID(var1);
      ArrayList var2 = new ArrayList();

      for (MotionScene.Transition var4 : this.mTransitionList) {
         if (var4.mConstraintSetStart == var1 || var4.mConstraintSetEnd == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   boolean hasKeyFramePosition(View var1, int var2) {
      MotionScene.Transition var3 = this.mCurrentTransition;
      if (var3 == null) {
         return false;
      } else {
         Iterator var4 = var3.mKeyFramesList.iterator();

         while (var4.hasNext()) {
            Iterator var5 = ((KeyFrames)var4.next()).getKeyFramesForView(var1.getId()).iterator();

            while (var5.hasNext()) {
               if (((Key)var5.next()).mFramePosition == var2) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean isViewTransitionEnabled(int var1) {
      return this.mViewTransitionController.isViewTransitionEnabled(var1);
   }

   public int lookUpConstraintId(String var1) {
      Integer var2 = this.mConstraintSetIdMap.get(var1);
      return var2 == null ? 0 : var2;
   }

   public String lookUpConstraintName(int var1) {
      for (Entry var2 : this.mConstraintSetIdMap.entrySet()) {
         Integer var4 = (Integer)var2.getValue();
         if (var4 != null && var4 == var1) {
            return (String)var2.getKey();
         }
      }

      return null;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
   }

   void processScrollMove(float var1, float var2) {
      MotionScene.Transition var3 = this.mCurrentTransition;
      if (var3 != null && var3.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.scrollMove(var1, var2);
      }
   }

   void processScrollUp(float var1, float var2) {
      MotionScene.Transition var3 = this.mCurrentTransition;
      if (var3 != null && var3.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.scrollUp(var1, var2);
      }
   }

   void processTouchEvent(MotionEvent var1, int var2, MotionLayout var3) {
      RectF var9 = new RectF();
      if (this.mVelocityTracker == null) {
         this.mVelocityTracker = this.mMotionLayout.obtainVelocityTracker();
      }

      this.mVelocityTracker.addMovement(var1);
      if (var2 != -1) {
         int var6 = var1.getAction();
         boolean var8 = false;
         if (var6 == 0) {
            this.mLastTouchX = var1.getRawX();
            this.mLastTouchY = var1.getRawY();
            this.mLastTouchDown = var1;
            this.mIgnoreTouch = false;
            if (this.mCurrentTransition.mTouchResponse != null) {
               RectF var12 = this.mCurrentTransition.mTouchResponse.getLimitBoundsTo(this.mMotionLayout, var9);
               if (var12 != null && !var12.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY())) {
                  this.mLastTouchDown = null;
                  this.mIgnoreTouch = true;
                  return;
               }

               RectF var13 = this.mCurrentTransition.mTouchResponse.getTouchRegion(this.mMotionLayout, var9);
               if (var13 != null && !var13.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY())) {
                  this.mMotionOutsideRegion = true;
               } else {
                  this.mMotionOutsideRegion = false;
               }

               this.mCurrentTransition.mTouchResponse.setDown(this.mLastTouchX, this.mLastTouchY);
            }

            return;
         }

         if (var6 == 2 && !this.mIgnoreTouch) {
            float var5 = var1.getRawY() - this.mLastTouchY;
            float var4 = var1.getRawX() - this.mLastTouchX;
            if ((double)var4 == 0.0 && (double)var5 == 0.0) {
               return;
            }

            MotionEvent var10 = this.mLastTouchDown;
            if (var10 == null) {
               return;
            }

            MotionScene.Transition var16 = this.bestTransitionFor(var2, var4, var5, var10);
            if (var16 != null) {
               var3.setTransition(var16);
               var9 = this.mCurrentTransition.mTouchResponse.getTouchRegion(this.mMotionLayout, var9);
               boolean var7 = var8;
               if (var9 != null) {
                  var7 = var8;
                  if (!var9.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY())) {
                     var7 = true;
                  }
               }

               this.mMotionOutsideRegion = var7;
               this.mCurrentTransition.mTouchResponse.setUpTouchEvent(this.mLastTouchX, this.mLastTouchY);
            }
         }
      }

      if (!this.mIgnoreTouch) {
         MotionScene.Transition var15 = this.mCurrentTransition;
         if (var15 != null && var15.mTouchResponse != null && !this.mMotionOutsideRegion) {
            this.mCurrentTransition.mTouchResponse.processTouchEvent(var1, this.mVelocityTracker, var2, this);
         }

         this.mLastTouchX = var1.getRawX();
         this.mLastTouchY = var1.getRawY();
         if (var1.getAction() == 1) {
            MotionLayout.MotionTracker var11 = this.mVelocityTracker;
            if (var11 != null) {
               var11.recycle();
               this.mVelocityTracker = null;
               if (var3.mCurrentState != -1) {
                  this.autoTransition(var3, var3.mCurrentState);
               }
            }
         }
      }
   }

   void readFallback(MotionLayout var1) {
      for (int var2 = 0; var2 < this.mConstraintSetMap.size(); var2++) {
         int var3 = this.mConstraintSetMap.keyAt(var2);
         if (this.hasCycleDependency(var3)) {
            Log.e("MotionScene", "Cannot be derived from yourself");
            return;
         }

         this.readConstraintChain(var3, var1);
      }
   }

   public void removeTransition(MotionScene.Transition var1) {
      int var2 = this.getIndex(var1);
      if (var2 != -1) {
         this.mTransitionList.remove(var2);
      }
   }

   public void setConstraintSet(int var1, ConstraintSet var2) {
      this.mConstraintSetMap.put(var1, var2);
   }

   public void setDuration(int var1) {
      MotionScene.Transition var2 = this.mCurrentTransition;
      if (var2 != null) {
         var2.setDuration(var1);
      } else {
         this.mDefaultDuration = var1;
      }
   }

   public void setKeyframe(View var1, int var2, String var3, Object var4) {
      MotionScene.Transition var5 = this.mCurrentTransition;
      if (var5 != null) {
         Iterator var6 = var5.mKeyFramesList.iterator();

         while (var6.hasNext()) {
            Iterator var7 = ((KeyFrames)var6.next()).getKeyFramesForView(var1.getId()).iterator();

            while (var7.hasNext()) {
               if (((Key)var7.next()).mFramePosition == var2) {
                  if (var4 != null) {
                     (Float)var4;
                  }

                  var3.equalsIgnoreCase("app:PerpendicularPath_percent");
               }
            }
         }
      }
   }

   public void setRtl(boolean var1) {
      this.mRtl = var1;
      MotionScene.Transition var2 = this.mCurrentTransition;
      if (var2 != null && var2.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
      }
   }

   void setTransition(int var1, int var2) {
      int var3;
      int var5;
      label64: {
         StateSet var6 = this.mStateSet;
         int var4;
         if (var6 != null) {
            var3 = var6.stateGetConstraintID(var1, -1, -1);
            if (var3 == -1) {
               var3 = var1;
            }

            var5 = this.mStateSet.stateGetConstraintID(var2, -1, -1);
            var4 = var3;
            if (var5 != -1) {
               break label64;
            }
         } else {
            var4 = var1;
         }

         var5 = var2;
         var3 = var4;
      }

      MotionScene.Transition var9 = this.mCurrentTransition;
      if (var9 == null || var9.mConstraintSetEnd != var2 || this.mCurrentTransition.mConstraintSetStart != var1) {
         for (MotionScene.Transition var10 : this.mTransitionList) {
            if (var10.mConstraintSetEnd == var5 && var10.mConstraintSetStart == var3 || var10.mConstraintSetEnd == var2 && var10.mConstraintSetStart == var1) {
               this.mCurrentTransition = var10;
               if (var10 != null && var10.mTouchResponse != null) {
                  this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
               }

               return;
            }
         }

         var9 = this.mDefaultTransition;

         for (MotionScene.Transition var13 : this.mAbstractTransitionList) {
            if (var13.mConstraintSetEnd == var2) {
               var9 = var13;
            }
         }

         var9 = new MotionScene.Transition(this, var9);
         var9.mConstraintSetStart = var3;
         var9.mConstraintSetEnd = var5;
         if (var3 != -1) {
            this.mTransitionList.add(var9);
         }

         this.mCurrentTransition = var9;
      }
   }

   public void setTransition(MotionScene.Transition var1) {
      this.mCurrentTransition = var1;
      if (var1 != null && var1.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
      }
   }

   void setupTouch() {
      MotionScene.Transition var1 = this.mCurrentTransition;
      if (var1 != null && var1.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setupTouch();
      }
   }

   boolean supportTouch() {
      Iterator var3 = this.mTransitionList.iterator();

      do {
         boolean var2 = var3.hasNext();
         boolean var1 = true;
         if (!var2) {
            MotionScene.Transition var4 = this.mCurrentTransition;
            if (var4 == null || var4.mTouchResponse == null) {
               var1 = false;
            }

            return var1;
         }
      } while (((MotionScene.Transition)var3.next()).mTouchResponse == null);

      return true;
   }

   public boolean validateLayout(MotionLayout var1) {
      boolean var2;
      if (var1 == this.mMotionLayout && var1.mScene == this) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void viewTransition(int var1, View... var2) {
      this.mViewTransitionController.viewTransition(var1, var2);
   }

   public static class Transition {
      public static final int AUTO_ANIMATE_TO_END = 4;
      public static final int AUTO_ANIMATE_TO_START = 3;
      public static final int AUTO_JUMP_TO_END = 2;
      public static final int AUTO_JUMP_TO_START = 1;
      public static final int AUTO_NONE = 0;
      static final int TRANSITION_FLAG_FIRST_DRAW = 1;
      static final int TRANSITION_FLAG_INTERCEPT_TOUCH = 4;
      static final int TRANSITION_FLAG_INTRA_AUTO = 2;
      private int mAutoTransition;
      private int mConstraintSetEnd;
      private int mConstraintSetStart;
      private int mDefaultInterpolator;
      private int mDefaultInterpolatorID;
      private String mDefaultInterpolatorString;
      private boolean mDisable;
      private int mDuration;
      private int mId = -1;
      private boolean mIsAbstract = false;
      private ArrayList<KeyFrames> mKeyFramesList;
      private int mLayoutDuringTransition;
      private final MotionScene mMotionScene;
      private ArrayList<MotionScene.Transition.TransitionOnClick> mOnClicks;
      private int mPathMotionArc;
      private float mStagger;
      private TouchResponse mTouchResponse;
      private int mTransitionFlags;

      public Transition(int var1, MotionScene var2, int var3, int var4) {
         this.mConstraintSetEnd = -1;
         this.mConstraintSetStart = -1;
         this.mDefaultInterpolator = 0;
         this.mDefaultInterpolatorString = null;
         this.mDefaultInterpolatorID = -1;
         this.mDuration = 400;
         this.mStagger = 0.0F;
         this.mKeyFramesList = new ArrayList<>();
         this.mTouchResponse = null;
         this.mOnClicks = new ArrayList<>();
         this.mAutoTransition = 0;
         this.mDisable = false;
         this.mPathMotionArc = -1;
         this.mLayoutDuringTransition = 0;
         this.mTransitionFlags = 0;
         this.mId = var1;
         this.mMotionScene = var2;
         this.mConstraintSetStart = var3;
         this.mConstraintSetEnd = var4;
         this.mDuration = var2.mDefaultDuration;
         this.mLayoutDuringTransition = var2.mLayoutDuringTransition;
      }

      Transition(MotionScene var1, Context var2, XmlPullParser var3) {
         this.mConstraintSetEnd = -1;
         this.mConstraintSetStart = -1;
         this.mDefaultInterpolator = 0;
         this.mDefaultInterpolatorString = null;
         this.mDefaultInterpolatorID = -1;
         this.mDuration = 400;
         this.mStagger = 0.0F;
         this.mKeyFramesList = new ArrayList<>();
         this.mTouchResponse = null;
         this.mOnClicks = new ArrayList<>();
         this.mAutoTransition = 0;
         this.mDisable = false;
         this.mPathMotionArc = -1;
         this.mLayoutDuringTransition = 0;
         this.mTransitionFlags = 0;
         this.mDuration = var1.mDefaultDuration;
         this.mLayoutDuringTransition = var1.mLayoutDuringTransition;
         this.mMotionScene = var1;
         this.fillFromAttributeList(var1, var2, Xml.asAttributeSet(var3));
      }

      Transition(MotionScene var1, MotionScene.Transition var2) {
         this.mConstraintSetEnd = -1;
         this.mConstraintSetStart = -1;
         this.mDefaultInterpolator = 0;
         this.mDefaultInterpolatorString = null;
         this.mDefaultInterpolatorID = -1;
         this.mDuration = 400;
         this.mStagger = 0.0F;
         this.mKeyFramesList = new ArrayList<>();
         this.mTouchResponse = null;
         this.mOnClicks = new ArrayList<>();
         this.mAutoTransition = 0;
         this.mDisable = false;
         this.mPathMotionArc = -1;
         this.mLayoutDuringTransition = 0;
         this.mTransitionFlags = 0;
         this.mMotionScene = var1;
         this.mDuration = var1.mDefaultDuration;
         if (var2 != null) {
            this.mPathMotionArc = var2.mPathMotionArc;
            this.mDefaultInterpolator = var2.mDefaultInterpolator;
            this.mDefaultInterpolatorString = var2.mDefaultInterpolatorString;
            this.mDefaultInterpolatorID = var2.mDefaultInterpolatorID;
            this.mDuration = var2.mDuration;
            this.mKeyFramesList = var2.mKeyFramesList;
            this.mStagger = var2.mStagger;
            this.mLayoutDuringTransition = var2.mLayoutDuringTransition;
         }
      }

      private void fill(MotionScene var1, Context var2, TypedArray var3) {
         int var5 = var3.getIndexCount();

         for (int var4 = 0; var4 < var5; var4++) {
            int var6 = var3.getIndex(var4);
            if (var6 == R.styleable.Transition_constraintSetEnd) {
               this.mConstraintSetEnd = var3.getResourceId(var6, -1);
               String var7 = var2.getResources().getResourceTypeName(this.mConstraintSetEnd);
               if ("layout".equals(var7)) {
                  ConstraintSet var10 = new ConstraintSet();
                  var10.load(var2, this.mConstraintSetEnd);
                  var1.mConstraintSetMap.append(this.mConstraintSetEnd, var10);
               } else if ("xml".equals(var7)) {
                  this.mConstraintSetEnd = var1.parseInclude(var2, this.mConstraintSetEnd);
               }
            } else if (var6 == R.styleable.Transition_constraintSetStart) {
               this.mConstraintSetStart = var3.getResourceId(var6, this.mConstraintSetStart);
               String var11 = var2.getResources().getResourceTypeName(this.mConstraintSetStart);
               if ("layout".equals(var11)) {
                  ConstraintSet var12 = new ConstraintSet();
                  var12.load(var2, this.mConstraintSetStart);
                  var1.mConstraintSetMap.append(this.mConstraintSetStart, var12);
               } else if ("xml".equals(var11)) {
                  this.mConstraintSetStart = var1.parseInclude(var2, this.mConstraintSetStart);
               }
            } else if (var6 == R.styleable.Transition_motionInterpolator) {
               TypedValue var13 = var3.peekValue(var6);
               if (var13.type == 1) {
                  var6 = var3.getResourceId(var6, -1);
                  this.mDefaultInterpolatorID = var6;
                  if (var6 != -1) {
                     this.mDefaultInterpolator = -2;
                  }
               } else if (var13.type == 3) {
                  String var14 = var3.getString(var6);
                  this.mDefaultInterpolatorString = var14;
                  if (var14 != null) {
                     if (var14.indexOf("/") > 0) {
                        this.mDefaultInterpolatorID = var3.getResourceId(var6, -1);
                        this.mDefaultInterpolator = -2;
                     } else {
                        this.mDefaultInterpolator = -1;
                     }
                  }
               } else {
                  this.mDefaultInterpolator = var3.getInteger(var6, this.mDefaultInterpolator);
               }
            } else if (var6 == R.styleable.Transition_duration) {
               var6 = var3.getInt(var6, this.mDuration);
               this.mDuration = var6;
               if (var6 < 8) {
                  this.mDuration = 8;
               }
            } else if (var6 == R.styleable.Transition_staggered) {
               this.mStagger = var3.getFloat(var6, this.mStagger);
            } else if (var6 == R.styleable.Transition_autoTransition) {
               this.mAutoTransition = var3.getInteger(var6, this.mAutoTransition);
            } else if (var6 == R.styleable.Transition_android_id) {
               this.mId = var3.getResourceId(var6, this.mId);
            } else if (var6 == R.styleable.Transition_transitionDisable) {
               this.mDisable = var3.getBoolean(var6, this.mDisable);
            } else if (var6 == R.styleable.Transition_pathMotionArc) {
               this.mPathMotionArc = var3.getInteger(var6, -1);
            } else if (var6 == R.styleable.Transition_layoutDuringTransition) {
               this.mLayoutDuringTransition = var3.getInteger(var6, 0);
            } else if (var6 == R.styleable.Transition_transitionFlags) {
               this.mTransitionFlags = var3.getInteger(var6, 0);
            }
         }

         if (this.mConstraintSetStart == -1) {
            this.mIsAbstract = true;
         }
      }

      private void fillFromAttributeList(MotionScene var1, Context var2, AttributeSet var3) {
         TypedArray var4 = var2.obtainStyledAttributes(var3, R.styleable.Transition);
         this.fill(var1, var2, var4);
         var4.recycle();
      }

      public void addKeyFrame(KeyFrames var1) {
         this.mKeyFramesList.add(var1);
      }

      public void addOnClick(int var1, int var2) {
         for (MotionScene.Transition.TransitionOnClick var4 : this.mOnClicks) {
            if (var4.mTargetId == var1) {
               var4.mMode = var2;
               return;
            }
         }

         MotionScene.Transition.TransitionOnClick var5 = new MotionScene.Transition.TransitionOnClick(this, var1, var2);
         this.mOnClicks.add(var5);
      }

      public void addOnClick(Context var1, XmlPullParser var2) {
         this.mOnClicks.add(new MotionScene.Transition.TransitionOnClick(var1, this, var2));
      }

      public String debugString(Context var1) {
         String var2;
         if (this.mConstraintSetStart == -1) {
            var2 = "null";
         } else {
            var2 = var1.getResources().getResourceEntryName(this.mConstraintSetStart);
         }

         String var5;
         if (this.mConstraintSetEnd == -1) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var2);
            var4.append(" -> null");
            var5 = var4.toString();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var2);
            var3.append(" -> ");
            var3.append(var1.getResources().getResourceEntryName(this.mConstraintSetEnd));
            var5 = var3.toString();
         }

         return var5;
      }

      public int getAutoTransition() {
         return this.mAutoTransition;
      }

      public int getDuration() {
         return this.mDuration;
      }

      public int getEndConstraintSetId() {
         return this.mConstraintSetEnd;
      }

      public int getId() {
         return this.mId;
      }

      public List<KeyFrames> getKeyFrameList() {
         return this.mKeyFramesList;
      }

      public int getLayoutDuringTransition() {
         return this.mLayoutDuringTransition;
      }

      public List<MotionScene.Transition.TransitionOnClick> getOnClickList() {
         return this.mOnClicks;
      }

      public int getPathMotionArc() {
         return this.mPathMotionArc;
      }

      public float getStagger() {
         return this.mStagger;
      }

      public int getStartConstraintSetId() {
         return this.mConstraintSetStart;
      }

      public TouchResponse getTouchResponse() {
         return this.mTouchResponse;
      }

      public boolean isEnabled() {
         return this.mDisable ^ true;
      }

      public boolean isTransitionFlag(int var1) {
         boolean var2;
         if ((var1 & this.mTransitionFlags) != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public void removeOnClick(int var1) {
         Iterator var3 = this.mOnClicks.iterator();

         MotionScene.Transition.TransitionOnClick var2;
         do {
            if (!var3.hasNext()) {
               var2 = null;
               break;
            }

            var2 = (MotionScene.Transition.TransitionOnClick)var3.next();
         } while (var2.mTargetId != var1);

         if (var2 != null) {
            this.mOnClicks.remove(var2);
         }
      }

      public void setAutoTransition(int var1) {
         this.mAutoTransition = var1;
      }

      public void setDuration(int var1) {
         this.mDuration = Math.max(var1, 8);
      }

      public void setEnable(boolean var1) {
         this.setEnabled(var1);
      }

      public void setEnabled(boolean var1) {
         this.mDisable = var1 ^ true;
      }

      public void setInterpolatorInfo(int var1, String var2, int var3) {
         this.mDefaultInterpolator = var1;
         this.mDefaultInterpolatorString = var2;
         this.mDefaultInterpolatorID = var3;
      }

      public void setLayoutDuringTransition(int var1) {
         this.mLayoutDuringTransition = var1;
      }

      public void setOnSwipe(OnSwipe var1) {
         TouchResponse var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = new TouchResponse(this.mMotionScene.mMotionLayout, var1);
         }

         this.mTouchResponse = var2;
      }

      public void setOnTouchUp(int var1) {
         TouchResponse var2 = this.getTouchResponse();
         if (var2 != null) {
            var2.setTouchUpMode(var1);
         }
      }

      public void setPathMotionArc(int var1) {
         this.mPathMotionArc = var1;
      }

      public void setStagger(float var1) {
         this.mStagger = var1;
      }

      public void setTransitionFlag(int var1) {
         this.mTransitionFlags = var1;
      }

      public static class TransitionOnClick implements OnClickListener {
         public static final int ANIM_TOGGLE = 17;
         public static final int ANIM_TO_END = 1;
         public static final int ANIM_TO_START = 16;
         public static final int JUMP_TO_END = 256;
         public static final int JUMP_TO_START = 4096;
         int mMode;
         int mTargetId = -1;
         private final MotionScene.Transition mTransition;

         public TransitionOnClick(Context var1, MotionScene.Transition var2, XmlPullParser var3) {
            this.mMode = 17;
            this.mTransition = var2;
            TypedArray var7 = var1.obtainStyledAttributes(Xml.asAttributeSet(var3), R.styleable.OnClick);
            int var5 = var7.getIndexCount();

            for (int var4 = 0; var4 < var5; var4++) {
               int var6 = var7.getIndex(var4);
               if (var6 == R.styleable.OnClick_targetId) {
                  this.mTargetId = var7.getResourceId(var6, this.mTargetId);
               } else if (var6 == R.styleable.OnClick_clickAction) {
                  this.mMode = var7.getInt(var6, this.mMode);
               }
            }

            var7.recycle();
         }

         public TransitionOnClick(MotionScene.Transition var1, int var2, int var3) {
            this.mMode = 17;
            this.mTransition = var1;
            this.mTargetId = var2;
            this.mMode = var3;
         }

         public void addOnClickListeners(MotionLayout var1, int var2, MotionScene.Transition var3) {
            int var4 = this.mTargetId;
            if (var4 != -1) {
               var1 = ((MotionLayout)var1).findViewById(var4);
            }

            if (var1 == null) {
               StringBuilder var12 = new StringBuilder();
               var12.append("OnClick could not find id ");
               var12.append(this.mTargetId);
               Log.e("MotionScene", var12.toString());
            } else {
               int var6 = var3.mConstraintSetStart;
               int var11 = var3.mConstraintSetEnd;
               if (var6 == -1) {
                  var1.setOnClickListener(this);
               } else {
                  int var10 = this.mMode;
                  boolean var9 = false;
                  boolean var13;
                  if ((var10 & 1) != 0 && var2 == var6) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  boolean var5;
                  if ((var10 & 256) != 0 && var2 == var6) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  boolean var14;
                  if ((var10 & 1) != 0 && var2 == var6) {
                     var14 = true;
                  } else {
                     var14 = false;
                  }

                  boolean var7;
                  if ((var10 & 16) != 0 && var2 == var11) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  boolean var8 = var9;
                  if ((var10 & 4096) != 0) {
                     var8 = var9;
                     if (var2 == var11) {
                        var8 = true;
                     }
                  }

                  if (var14 | var13 | var5 | var7 | var8) {
                     var1.setOnClickListener(this);
                  }
               }
            }
         }

         boolean isTransitionViable(MotionScene.Transition var1, MotionLayout var2) {
            MotionScene.Transition var7 = this.mTransition;
            boolean var6 = true;
            boolean var5 = true;
            if (var7 == var1) {
               return true;
            } else {
               int var3 = var7.mConstraintSetEnd;
               int var4 = this.mTransition.mConstraintSetStart;
               if (var4 == -1) {
                  if (var2.mCurrentState == var3) {
                     var5 = false;
                  }

                  return var5;
               } else {
                  var5 = var6;
                  if (var2.mCurrentState != var4) {
                     if (var2.mCurrentState == var3) {
                        var5 = var6;
                     } else {
                        var5 = false;
                     }
                  }

                  return var5;
               }
            }
         }

         public void onClick(View var1) {
            MotionLayout var10 = this.mTransition.mMotionScene.mMotionLayout;
            if (var10.isInteractionEnabled()) {
               if (this.mTransition.mConstraintSetStart == -1) {
                  int var11 = var10.getCurrentState();
                  if (var11 == -1) {
                     var10.transitionToState(this.mTransition.mConstraintSetEnd);
                  } else {
                     MotionScene.Transition var14 = new MotionScene.Transition(this.mTransition.mMotionScene, this.mTransition);
                     var14.mConstraintSetStart = var11;
                     var14.mConstraintSetEnd = this.mTransition.mConstraintSetEnd;
                     var10.setTransition(var14);
                     var10.transitionToEnd();
                  }
               } else {
                  MotionScene.Transition var9 = this.mTransition.mMotionScene.mCurrentTransition;
                  int var3 = this.mMode;
                  boolean var6 = false;
                  boolean var2;
                  if ((var3 & 1) == 0 && (var3 & 256) == 0) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  boolean var12;
                  if ((var3 & 16) == 0 && (var3 & 4096) == 0) {
                     var12 = false;
                  } else {
                     var12 = true;
                  }

                  boolean var4;
                  if (var2 && var12) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  boolean var5;
                  if (var4) {
                     MotionScene.Transition var7 = this.mTransition.mMotionScene.mCurrentTransition;
                     MotionScene.Transition var8 = this.mTransition;
                     if (var7 != var8) {
                        var10.setTransition(var8);
                     }

                     var5 = var12;
                     var4 = var6;
                     if (var10.getCurrentState() != var10.getEndState()) {
                        if (var10.getProgress() > 0.5F) {
                           var5 = var12;
                           var4 = var6;
                        } else {
                           var5 = false;
                           var4 = var2;
                        }
                     }
                  } else {
                     var4 = var2;
                     var5 = var12;
                  }

                  if (this.isTransitionViable(var9, var10)) {
                     if (var4 && (this.mMode & 1) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.transitionToEnd();
                     } else if (var5 && (this.mMode & 16) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.transitionToStart();
                     } else if (var4 && (this.mMode & 256) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.setProgress(1.0F);
                     } else if (var5 && (this.mMode & 4096) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.setProgress(0.0F);
                     }
                  }
               }
            }
         }

         public void removeOnClickListeners(MotionLayout var1) {
            int var2 = this.mTargetId;
            if (var2 != -1) {
               View var3 = var1.findViewById(var2);
               if (var3 == null) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(" (*)  could not find id ");
                  var4.append(this.mTargetId);
                  Log.e("MotionScene", var4.toString());
               } else {
                  var3.setOnClickListener(null);
               }
            }
         }
      }
   }
}
