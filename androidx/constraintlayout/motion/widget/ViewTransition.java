package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class ViewTransition {
   static final int ANTICIPATE = 6;
   static final int BOUNCE = 4;
   public static final String CONSTRAINT_OVERRIDE = "ConstraintOverride";
   public static final String CUSTOM_ATTRIBUTE = "CustomAttribute";
   public static final String CUSTOM_METHOD = "CustomMethod";
   static final int EASE_IN = 1;
   static final int EASE_IN_OUT = 0;
   static final int EASE_OUT = 2;
   private static final int INTERPOLATOR_REFERENCE_ID = -2;
   public static final String KEY_FRAME_SET_TAG = "KeyFrameSet";
   static final int LINEAR = 3;
   public static final int ONSTATE_ACTION_DOWN = 1;
   public static final int ONSTATE_ACTION_DOWN_UP = 3;
   public static final int ONSTATE_ACTION_UP = 2;
   public static final int ONSTATE_SHARED_VALUE_SET = 4;
   public static final int ONSTATE_SHARED_VALUE_UNSET = 5;
   static final int OVERSHOOT = 5;
   private static final int SPLINE_STRING = -1;
   private static String TAG;
   private static final int UNSET = -1;
   static final int VIEWTRANSITIONMODE_ALLSTATES = 1;
   static final int VIEWTRANSITIONMODE_CURRENTSTATE = 0;
   static final int VIEWTRANSITIONMODE_NOSTATE = 2;
   public static final String VIEW_TRANSITION_TAG = "ViewTransition";
   private int mClearsTag;
   ConstraintSet.Constraint mConstraintDelta;
   Context mContext;
   private int mDefaultInterpolator;
   private int mDefaultInterpolatorID;
   private String mDefaultInterpolatorString;
   private boolean mDisabled;
   private int mDuration;
   private int mId;
   private int mIfTagNotSet;
   private int mIfTagSet;
   KeyFrames mKeyFrames;
   private int mOnStateTransition = -1;
   private int mPathMotionArc;
   private int mSetsTag;
   private int mSharedValueCurrent;
   private int mSharedValueID;
   private int mSharedValueTarget;
   private int mTargetId;
   private String mTargetString;
   private int mUpDuration;
   int mViewTransitionMode;
   ConstraintSet set;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   ViewTransition(Context var1, XmlPullParser var2) {
      this.mDisabled = false;
      this.mPathMotionArc = 0;
      this.mDuration = -1;
      this.mUpDuration = -1;
      this.mDefaultInterpolator = 0;
      this.mDefaultInterpolatorString = null;
      this.mDefaultInterpolatorID = -1;
      this.mSetsTag = -1;
      this.mClearsTag = -1;
      this.mIfTagSet = -1;
      this.mIfTagNotSet = -1;
      this.mSharedValueTarget = -1;
      this.mSharedValueID = -1;
      this.mSharedValueCurrent = -1;
      this.mContext = var1;

      XmlPullParserException var41;
      label185: {
         label173: {
            int var3;
            try {
               var3 = var2.getEventType();
            } catch (XmlPullParserException var33) {
               var41 = var33;
               boolean var42 = false;
               break label185;
            } catch (IOException var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label173;
            }

            while (true) {
               if (var3 == 1) {
                  return;
               }

               if (var3 != 2) {
                  if (var3 == 3) {
                     try {
                        if ("ViewTransition".equals(var2.getName())) {
                           return;
                        }
                     } catch (XmlPullParserException var9) {
                        var41 = var9;
                        boolean var44 = false;
                        break label185;
                     } catch (IOException var10) {
                        var10000 = var10;
                        boolean var43 = false;
                        break;
                     }
                  }
               } else {
                  String var6;
                  label165: {
                     label164: {
                        label163: {
                           label162: {
                              label161: {
                                 label160: {
                                    label159: {
                                       label158: {
                                          label157: {
                                             label156: {
                                                label155: {
                                                   try {
                                                      var6 = var2.getName();
                                                      switch (var6.hashCode()) {
                                                         case -1962203927:
                                                            break;
                                                         case -1239391468:
                                                            break label155;
                                                         case 61998586:
                                                            break label156;
                                                         case 366511058:
                                                            break label157;
                                                         case 1791837707:
                                                            break label158;
                                                         default:
                                                            break label159;
                                                      }
                                                   } catch (XmlPullParserException var31) {
                                                      var41 = var31;
                                                      boolean var46 = false;
                                                      break label185;
                                                   } catch (IOException var32) {
                                                      var10000 = var32;
                                                      boolean var45 = false;
                                                      break;
                                                   }

                                                   try {
                                                      if (var6.equals("ConstraintOverride")) {
                                                         break label160;
                                                      }
                                                      break label159;
                                                   } catch (XmlPullParserException var29) {
                                                      var41 = var29;
                                                      boolean var56 = false;
                                                      break label185;
                                                   } catch (IOException var30) {
                                                      var10000 = var30;
                                                      boolean var55 = false;
                                                      break;
                                                   }
                                                }

                                                try {
                                                   if (var6.equals("KeyFrameSet")) {
                                                      break label161;
                                                   }
                                                   break label159;
                                                } catch (XmlPullParserException var27) {
                                                   var41 = var27;
                                                   boolean var54 = false;
                                                   break label185;
                                                } catch (IOException var28) {
                                                   var10000 = var28;
                                                   boolean var53 = false;
                                                   break;
                                                }
                                             }

                                             try {
                                                if (var6.equals("ViewTransition")) {
                                                   break label162;
                                                }
                                                break label159;
                                             } catch (XmlPullParserException var25) {
                                                var41 = var25;
                                                boolean var52 = false;
                                                break label185;
                                             } catch (IOException var26) {
                                                var10000 = var26;
                                                boolean var51 = false;
                                                break;
                                             }
                                          }

                                          try {
                                             if (var6.equals("CustomMethod")) {
                                                break label163;
                                             }
                                             break label159;
                                          } catch (XmlPullParserException var23) {
                                             var41 = var23;
                                             boolean var50 = false;
                                             break label185;
                                          } catch (IOException var24) {
                                             var10000 = var24;
                                             boolean var49 = false;
                                             break;
                                          }
                                       }

                                       try {
                                          if (var6.equals("CustomAttribute")) {
                                             break label164;
                                          }
                                       } catch (XmlPullParserException var21) {
                                          var41 = var21;
                                          boolean var48 = false;
                                          break label185;
                                       } catch (IOException var22) {
                                          var10000 = var22;
                                          boolean var47 = false;
                                          break;
                                       }
                                    }

                                    var37 = -1;
                                    break label165;
                                 }

                                 var37 = 2;
                                 break label165;
                              }

                              var37 = 1;
                              break label165;
                           }

                           var37 = 0;
                           break label165;
                        }

                        var37 = 4;
                        break label165;
                     }

                     var37 = 3;
                  }

                  if (var37 != 0) {
                     if (var37 != 1) {
                        if (var37 != 2) {
                           if (var37 != 3 && var37 != 4) {
                              try {
                                 String var4 = TAG;
                                 StringBuilder var5 = new StringBuilder();
                                 var5.append(Debug.getLoc());
                                 var5.append(" unknown tag ");
                                 var5.append(var6);
                                 Log.e(var4, var5.toString());
                                 String var40 = TAG;
                                 StringBuilder var38 = new StringBuilder();
                                 var38.append(".xml:");
                                 var38.append(var2.getLineNumber());
                                 Log.e(var40, var38.toString());
                              } catch (XmlPullParserException var19) {
                                 var41 = var19;
                                 boolean var60 = false;
                                 break label185;
                              } catch (IOException var20) {
                                 var10000 = var20;
                                 boolean var59 = false;
                                 break;
                              }
                           } else {
                              try {
                                 ConstraintAttribute.parse(var1, var2, this.mConstraintDelta.mCustomConstraints);
                              } catch (XmlPullParserException var17) {
                                 var41 = var17;
                                 boolean var58 = false;
                                 break label185;
                              } catch (IOException var18) {
                                 var10000 = var18;
                                 boolean var57 = false;
                                 break;
                              }
                           }
                        } else {
                           try {
                              this.mConstraintDelta = ConstraintSet.buildDelta(var1, var2);
                           } catch (XmlPullParserException var15) {
                              var41 = var15;
                              boolean var62 = false;
                              break label185;
                           } catch (IOException var16) {
                              var10000 = var16;
                              boolean var61 = false;
                              break;
                           }
                        }
                     } else {
                        try {
                           KeyFrames var39 = new KeyFrames(var1, var2);
                           this.mKeyFrames = var39;
                        } catch (XmlPullParserException var13) {
                           var41 = var13;
                           boolean var64 = false;
                           break label185;
                        } catch (IOException var14) {
                           var10000 = var14;
                           boolean var63 = false;
                           break;
                        }
                     }
                  } else {
                     try {
                        this.parseViewTransitionTags(var1, var2);
                     } catch (XmlPullParserException var11) {
                        var41 = var11;
                        boolean var66 = false;
                        break label185;
                     } catch (IOException var12) {
                        var10000 = var12;
                        boolean var65 = false;
                        break;
                     }
                  }
               }

               try {
                  var3 = var2.next();
               } catch (XmlPullParserException var7) {
                  var41 = var7;
                  boolean var68 = false;
                  break label185;
               } catch (IOException var8) {
                  var10000 = var8;
                  boolean var67 = false;
                  break;
               }
            }
         }

         IOException var35 = var10000;
         var35.printStackTrace();
         return;
      }

      XmlPullParserException var36 = var41;
      var36.printStackTrace();
   }

   private void parseViewTransitionTags(Context var1, XmlPullParser var2) {
      TypedArray var7 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.ViewTransition);
      int var4 = var7.getIndexCount();

      for (int var3 = 0; var3 < var4; var3++) {
         int var5 = var7.getIndex(var3);
         if (var5 == R.styleable.ViewTransition_android_id) {
            this.mId = var7.getResourceId(var5, this.mId);
         } else if (var5 == R.styleable.ViewTransition_motionTarget) {
            if (MotionLayout.IS_IN_EDIT_MODE) {
               int var6 = var7.getResourceId(var5, this.mTargetId);
               this.mTargetId = var6;
               if (var6 == -1) {
                  this.mTargetString = var7.getString(var5);
               }
            } else if (var7.peekValue(var5).type == 3) {
               this.mTargetString = var7.getString(var5);
            } else {
               this.mTargetId = var7.getResourceId(var5, this.mTargetId);
            }
         } else if (var5 == R.styleable.ViewTransition_onStateTransition) {
            this.mOnStateTransition = var7.getInt(var5, this.mOnStateTransition);
         } else if (var5 == R.styleable.ViewTransition_transitionDisable) {
            this.mDisabled = var7.getBoolean(var5, this.mDisabled);
         } else if (var5 == R.styleable.ViewTransition_pathMotionArc) {
            this.mPathMotionArc = var7.getInt(var5, this.mPathMotionArc);
         } else if (var5 == R.styleable.ViewTransition_duration) {
            this.mDuration = var7.getInt(var5, this.mDuration);
         } else if (var5 == R.styleable.ViewTransition_upDuration) {
            this.mUpDuration = var7.getInt(var5, this.mUpDuration);
         } else if (var5 == R.styleable.ViewTransition_viewTransitionMode) {
            this.mViewTransitionMode = var7.getInt(var5, this.mViewTransitionMode);
         } else if (var5 == R.styleable.ViewTransition_motionInterpolator) {
            TypedValue var8 = var7.peekValue(var5);
            if (var8.type == 1) {
               var5 = var7.getResourceId(var5, -1);
               this.mDefaultInterpolatorID = var5;
               if (var5 != -1) {
                  this.mDefaultInterpolator = -2;
               }
            } else if (var8.type == 3) {
               String var9 = var7.getString(var5);
               this.mDefaultInterpolatorString = var9;
               if (var9 != null && var9.indexOf("/") > 0) {
                  this.mDefaultInterpolatorID = var7.getResourceId(var5, -1);
                  this.mDefaultInterpolator = -2;
               } else {
                  this.mDefaultInterpolator = -1;
               }
            } else {
               this.mDefaultInterpolator = var7.getInteger(var5, this.mDefaultInterpolator);
            }
         } else if (var5 == R.styleable.ViewTransition_setsTag) {
            this.mSetsTag = var7.getResourceId(var5, this.mSetsTag);
         } else if (var5 == R.styleable.ViewTransition_clearsTag) {
            this.mClearsTag = var7.getResourceId(var5, this.mClearsTag);
         } else if (var5 == R.styleable.ViewTransition_ifTagSet) {
            this.mIfTagSet = var7.getResourceId(var5, this.mIfTagSet);
         } else if (var5 == R.styleable.ViewTransition_ifTagNotSet) {
            this.mIfTagNotSet = var7.getResourceId(var5, this.mIfTagNotSet);
         } else if (var5 == R.styleable.ViewTransition_SharedValueId) {
            this.mSharedValueID = var7.getResourceId(var5, this.mSharedValueID);
         } else if (var5 == R.styleable.ViewTransition_SharedValue) {
            this.mSharedValueTarget = var7.getInteger(var5, this.mSharedValueTarget);
         }
      }

      var7.recycle();
   }

   private void updateTransition(MotionScene.Transition var1, View var2) {
      int var3 = this.mDuration;
      if (var3 != -1) {
         var1.setDuration(var3);
      }

      var1.setPathMotionArc(this.mPathMotionArc);
      var1.setInterpolatorInfo(this.mDefaultInterpolator, this.mDefaultInterpolatorString, this.mDefaultInterpolatorID);
      var3 = var2.getId();
      KeyFrames var5 = this.mKeyFrames;
      if (var5 != null) {
         ArrayList var4 = var5.getKeyFramesForView(-1);
         KeyFrames var6 = new KeyFrames();
         Iterator var8 = var4.iterator();

         while (var8.hasNext()) {
            var6.addKey(((Key)var8.next()).clone().setViewId(var3));
         }

         var1.addKeyFrame(var6);
      }
   }

   void applyIndependentTransition(ViewTransitionController var1, MotionLayout var2, View var3) {
      MotionController var4 = new MotionController(var3);
      var4.setBothStates(var3);
      this.mKeyFrames.addAllFrames(var4);
      var4.setup(var2.getWidth(), var2.getHeight(), (float)this.mDuration, System.nanoTime());
      new ViewTransition.Animate(
         var1, var4, this.mDuration, this.mUpDuration, this.mOnStateTransition, this.getInterpolator(var2.getContext()), this.mSetsTag, this.mClearsTag
      );
   }

   void applyTransition(ViewTransitionController var1, MotionLayout var2, int var3, ConstraintSet var4, View... var5) {
      if (!this.mDisabled) {
         int var6 = this.mViewTransitionMode;
         byte var8 = 0;
         if (var6 == 2) {
            this.applyIndependentTransition(var1, var2, var5[0]);
         } else {
            if (var6 == 1) {
               int[] var10 = var2.getConstraintSetIds();

               for (int var17 = 0; var17 < var10.length; var17++) {
                  int var7 = var10[var17];
                  if (var7 != var3) {
                     ConstraintSet var12 = var2.getConstraintSet(var7);
                     int var9 = var5.length;

                     for (int var20 = 0; var20 < var9; var20++) {
                        ConstraintSet.Constraint var13 = var12.getConstraint(var5[var20].getId());
                        ConstraintSet.Constraint var11 = this.mConstraintDelta;
                        if (var11 != null) {
                           var11.applyDelta(var13);
                           var13.mCustomConstraints.putAll(this.mConstraintDelta.mCustomConstraints);
                        }
                     }
                  }
               }
            }

            ConstraintSet var23 = new ConstraintSet();
            var23.clone(var4);
            int var21 = var5.length;

            for (int var18 = 0; var18 < var21; var18++) {
               ConstraintSet.Constraint var22 = var23.getConstraint(var5[var18].getId());
               ConstraintSet.Constraint var14 = this.mConstraintDelta;
               if (var14 != null) {
                  var14.applyDelta(var22);
                  var22.mCustomConstraints.putAll(this.mConstraintDelta.mCustomConstraints);
               }
            }

            var2.updateState(var3, var23);
            var2.updateState(R.id.view_transition, var4);
            var2.setState(R.id.view_transition, -1, -1);
            MotionScene.Transition var15 = new MotionScene.Transition(-1, var2.mScene, R.id.view_transition, var3);
            var6 = var5.length;

            for (int var16 = var8; var16 < var6; var16++) {
               this.updateTransition(var15, var5[var16]);
            }

            var2.setTransition(var15);
            var2.transitionToEnd(new ViewTransition$$ExternalSyntheticLambda0(this, var5));
         }
      }
   }

   boolean checkTags(View var1) {
      int var2 = this.mIfTagSet;
      boolean var5 = false;
      boolean var6;
      if (var2 != -1 && var1.getTag(var2) == null) {
         var6 = false;
      } else {
         var6 = true;
      }

      int var3 = this.mIfTagNotSet;
      boolean var7;
      if (var3 != -1 && var1.getTag(var3) != null) {
         var7 = false;
      } else {
         var7 = true;
      }

      boolean var4 = var5;
      if (var6) {
         var4 = var5;
         if (var7) {
            var4 = true;
         }
      }

      return var4;
   }

   int getId() {
      return this.mId;
   }

   Interpolator getInterpolator(Context var1) {
      int var2 = this.mDefaultInterpolator;
      if (var2 != -2) {
         if (var2 != -1) {
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 4) {
                        if (var2 != 5) {
                           return var2 != 6 ? null : new AnticipateInterpolator();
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
            return new Interpolator(this, Easing.getInterpolator(this.mDefaultInterpolatorString)) {
               final ViewTransition this$0;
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
         return AnimationUtils.loadInterpolator(var1, this.mDefaultInterpolatorID);
      }
   }

   public int getSharedValue() {
      return this.mSharedValueTarget;
   }

   public int getSharedValueCurrent() {
      return this.mSharedValueCurrent;
   }

   public int getSharedValueID() {
      return this.mSharedValueID;
   }

   public int getStateTransition() {
      return this.mOnStateTransition;
   }

   boolean isEnabled() {
      return this.mDisabled ^ true;
   }

   boolean matchesView(View var1) {
      if (var1 == null) {
         return false;
      } else if (this.mTargetId == -1 && this.mTargetString == null) {
         return false;
      } else if (!this.checkTags(var1)) {
         return false;
      } else if (var1.getId() == this.mTargetId) {
         return true;
      } else if (this.mTargetString == null) {
         return false;
      } else {
         if (var1.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            String var2 = ((ConstraintLayout.LayoutParams)var1.getLayoutParams()).constraintTag;
            if (var2 != null && var2.matches(this.mTargetString)) {
               return true;
            }
         }

         return false;
      }
   }

   void setEnabled(boolean var1) {
      this.mDisabled = var1 ^ true;
   }

   void setId(int var1) {
      this.mId = var1;
   }

   public void setSharedValue(int var1) {
      this.mSharedValueTarget = var1;
   }

   public void setSharedValueCurrent(int var1) {
      this.mSharedValueCurrent = var1;
   }

   public void setSharedValueID(int var1) {
      this.mSharedValueID = var1;
   }

   public void setStateTransition(int var1) {
      this.mOnStateTransition = var1;
   }

   boolean supports(int var1) {
      int var2 = this.mOnStateTransition;
      boolean var5 = false;
      boolean var4 = false;
      boolean var3 = false;
      if (var2 == 1) {
         if (var1 == 0) {
            var3 = true;
         }

         return var3;
      } else if (var2 == 2) {
         var3 = var5;
         if (var1 == 1) {
            var3 = true;
         }

         return var3;
      } else {
         var3 = var4;
         if (var2 == 3) {
            var3 = var4;
            if (var1 == 0) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ViewTransition(");
      var1.append(Debug.getName(this.mContext, this.mId));
      var1.append(")");
      return var1.toString();
   }

   static class Animate {
      boolean hold_at_100;
      KeyCache mCache = new KeyCache();
      private final int mClearsTag;
      float mDpositionDt;
      int mDuration;
      Interpolator mInterpolator;
      long mLastRender;
      MotionController mMC;
      float mPosition;
      private final int mSetsTag;
      long mStart;
      Rect mTempRec;
      int mUpDuration;
      ViewTransitionController mVtController;
      boolean reverse = false;

      Animate(ViewTransitionController var1, MotionController var2, int var3, int var4, int var5, Interpolator var6, int var7, int var8) {
         this.mTempRec = new Rect();
         this.hold_at_100 = false;
         this.mVtController = var1;
         this.mMC = var2;
         this.mDuration = var3;
         this.mUpDuration = var4;
         long var10 = System.nanoTime();
         this.mStart = var10;
         this.mLastRender = var10;
         this.mVtController.addAnimation(this);
         this.mInterpolator = var6;
         this.mSetsTag = var7;
         this.mClearsTag = var8;
         if (var5 == 3) {
            this.hold_at_100 = true;
         }

         float var9;
         if (var3 == 0) {
            var9 = Float.MAX_VALUE;
         } else {
            var9 = 1.0F / (float)var3;
         }

         this.mDpositionDt = var9;
         this.mutate();
      }

      void mutate() {
         if (this.reverse) {
            this.mutateReverse();
         } else {
            this.mutateForward();
         }
      }

      void mutateForward() {
         long var3 = System.nanoTime();
         long var5 = this.mLastRender;
         this.mLastRender = var3;
         float var1 = this.mPosition + (float)((double)(var3 - var5) * 1.0E-6) * this.mDpositionDt;
         this.mPosition = var1;
         if (var1 >= 1.0F) {
            this.mPosition = 1.0F;
         }

         Interpolator var7 = this.mInterpolator;
         if (var7 == null) {
            var1 = this.mPosition;
         } else {
            var1 = var7.getInterpolation(this.mPosition);
         }

         MotionController var9 = this.mMC;
         boolean var2 = var9.interpolate(var9.mView, var1, var3, this.mCache);
         if (this.mPosition >= 1.0F) {
            if (this.mSetsTag != -1) {
               this.mMC.getView().setTag(this.mSetsTag, System.nanoTime());
            }

            if (this.mClearsTag != -1) {
               this.mMC.getView().setTag(this.mClearsTag, null);
            }

            if (!this.hold_at_100) {
               this.mVtController.removeAnimation(this);
            }
         }

         if (this.mPosition < 1.0F || var2) {
            this.mVtController.invalidate();
         }
      }

      void mutateReverse() {
         long var4 = System.nanoTime();
         long var2 = this.mLastRender;
         this.mLastRender = var4;
         float var1 = this.mPosition - (float)((double)(var4 - var2) * 1.0E-6) * this.mDpositionDt;
         this.mPosition = var1;
         if (var1 < 0.0F) {
            this.mPosition = 0.0F;
         }

         Interpolator var7 = this.mInterpolator;
         if (var7 == null) {
            var1 = this.mPosition;
         } else {
            var1 = var7.getInterpolation(this.mPosition);
         }

         MotionController var9 = this.mMC;
         boolean var6 = var9.interpolate(var9.mView, var1, var4, this.mCache);
         if (this.mPosition <= 0.0F) {
            if (this.mSetsTag != -1) {
               this.mMC.getView().setTag(this.mSetsTag, System.nanoTime());
            }

            if (this.mClearsTag != -1) {
               this.mMC.getView().setTag(this.mClearsTag, null);
            }

            this.mVtController.removeAnimation(this);
         }

         if (this.mPosition > 0.0F || var6) {
            this.mVtController.invalidate();
         }
      }

      public void reactTo(int var1, float var2, float var3) {
         if (var1 != 1) {
            if (var1 == 2) {
               this.mMC.getView().getHitRect(this.mTempRec);
               if (!this.mTempRec.contains((int)var2, (int)var3) && !this.reverse) {
                  this.reverse(true);
               }
            }
         } else {
            if (!this.reverse) {
               this.reverse(true);
            }
         }
      }

      void reverse(boolean var1) {
         this.reverse = var1;
         if (var1) {
            int var3 = this.mUpDuration;
            if (var3 != -1) {
               float var2;
               if (var3 == 0) {
                  var2 = Float.MAX_VALUE;
               } else {
                  var2 = 1.0F / (float)var3;
               }

               this.mDpositionDt = var2;
            }
         }

         this.mVtController.invalidate();
         this.mLastRender = System.nanoTime();
      }
   }
}
