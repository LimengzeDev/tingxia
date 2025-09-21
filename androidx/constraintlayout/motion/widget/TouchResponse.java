package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnTouchListener;
import androidx.constraintlayout.widget.R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

class TouchResponse {
   public static final int COMPLETE_MODE_CONTINUOUS_VELOCITY = 0;
   public static final int COMPLETE_MODE_SPRING = 1;
   private static final boolean DEBUG = false;
   private static final float EPSILON = 1.0E-7F;
   static final int FLAG_DISABLE_POST_SCROLL = 1;
   static final int FLAG_DISABLE_SCROLL = 2;
   static final int FLAG_SUPPORT_SCROLL_UP = 4;
   private static final int SEC_TO_MILLISECONDS = 1000;
   private static final int SIDE_BOTTOM = 3;
   private static final int SIDE_END = 6;
   private static final int SIDE_LEFT = 1;
   private static final int SIDE_MIDDLE = 4;
   private static final int SIDE_RIGHT = 2;
   private static final int SIDE_START = 5;
   private static final int SIDE_TOP = 0;
   private static final String TAG = "TouchResponse";
   private static final float[][] TOUCH_DIRECTION = new float[][]{{0.0F, -1.0F}, {0.0F, 1.0F}, {-1.0F, 0.0F}, {1.0F, 0.0F}, {-1.0F, 0.0F}, {1.0F, 0.0F}};
   private static final int TOUCH_DOWN = 1;
   private static final int TOUCH_END = 5;
   private static final int TOUCH_LEFT = 2;
   private static final int TOUCH_RIGHT = 3;
   private static final float[][] TOUCH_SIDES;
   private static final int TOUCH_START = 4;
   private static final int TOUCH_UP = 0;
   private float[] mAnchorDpDt;
   private int mAutoCompleteMode;
   private float mDragScale;
   private boolean mDragStarted;
   private float mDragThreshold;
   private int mFlags;
   boolean mIsRotateMode;
   private float mLastTouchX;
   private float mLastTouchY;
   private int mLimitBoundsTo;
   private float mMaxAcceleration;
   private float mMaxVelocity;
   private final MotionLayout mMotionLayout;
   private boolean mMoveWhenScrollAtTop;
   private int mOnTouchUp;
   float mRotateCenterX;
   float mRotateCenterY;
   private int mRotationCenterId;
   private int mSpringBoundary;
   private float mSpringDamping;
   private float mSpringMass;
   private float mSpringStiffness;
   private float mSpringStopThreshold;
   private int[] mTempLoc;
   private int mTouchAnchorId;
   private int mTouchAnchorSide = 0;
   private float mTouchAnchorX;
   private float mTouchAnchorY;
   private float mTouchDirectionX;
   private float mTouchDirectionY;
   private int mTouchRegionId;
   private int mTouchSide = 0;

   static {
      float[] var0 = new float[]{0.0F, 0.5F};
      float[] var1 = new float[]{0.5F, 0.5F};
      TOUCH_SIDES = new float[][]{{0.5F, 0.0F}, var0, {1.0F, 0.5F}, {0.5F, 1.0F}, var1, {0.0F, 0.5F}, {1.0F, 0.5F}};
   }

   TouchResponse(Context var1, MotionLayout var2, XmlPullParser var3) {
      this.mOnTouchUp = 0;
      this.mTouchAnchorId = -1;
      this.mTouchRegionId = -1;
      this.mLimitBoundsTo = -1;
      this.mTouchAnchorY = 0.5F;
      this.mTouchAnchorX = 0.5F;
      this.mRotateCenterX = 0.5F;
      this.mRotateCenterY = 0.5F;
      this.mRotationCenterId = -1;
      this.mIsRotateMode = false;
      this.mTouchDirectionX = 0.0F;
      this.mTouchDirectionY = 1.0F;
      this.mDragStarted = false;
      this.mAnchorDpDt = new float[2];
      this.mTempLoc = new int[2];
      this.mMaxVelocity = 4.0F;
      this.mMaxAcceleration = 1.2F;
      this.mMoveWhenScrollAtTop = true;
      this.mDragScale = 1.0F;
      this.mFlags = 0;
      this.mDragThreshold = 10.0F;
      this.mSpringDamping = 10.0F;
      this.mSpringMass = 1.0F;
      this.mSpringStiffness = Float.NaN;
      this.mSpringStopThreshold = Float.NaN;
      this.mSpringBoundary = 0;
      this.mAutoCompleteMode = 0;
      this.mMotionLayout = var2;
      this.fillFromAttributeList(var1, Xml.asAttributeSet(var3));
   }

   public TouchResponse(MotionLayout var1, OnSwipe var2) {
      this.mOnTouchUp = 0;
      this.mTouchAnchorId = -1;
      this.mTouchRegionId = -1;
      this.mLimitBoundsTo = -1;
      this.mTouchAnchorY = 0.5F;
      this.mTouchAnchorX = 0.5F;
      this.mRotateCenterX = 0.5F;
      this.mRotateCenterY = 0.5F;
      this.mRotationCenterId = -1;
      this.mIsRotateMode = false;
      this.mTouchDirectionX = 0.0F;
      this.mTouchDirectionY = 1.0F;
      this.mDragStarted = false;
      this.mAnchorDpDt = new float[2];
      this.mTempLoc = new int[2];
      this.mMaxVelocity = 4.0F;
      this.mMaxAcceleration = 1.2F;
      this.mMoveWhenScrollAtTop = true;
      this.mDragScale = 1.0F;
      this.mFlags = 0;
      this.mDragThreshold = 10.0F;
      this.mSpringDamping = 10.0F;
      this.mSpringMass = 1.0F;
      this.mSpringStiffness = Float.NaN;
      this.mSpringStopThreshold = Float.NaN;
      this.mSpringBoundary = 0;
      this.mAutoCompleteMode = 0;
      this.mMotionLayout = var1;
      this.mTouchAnchorId = var2.getTouchAnchorId();
      int var3 = var2.getTouchAnchorSide();
      this.mTouchAnchorSide = var3;
      if (var3 != -1) {
         float[][] var4 = TOUCH_SIDES;
         this.mTouchAnchorX = var4[var3][0];
         this.mTouchAnchorY = var4[var3][1];
      }

      var3 = var2.getDragDirection();
      this.mTouchSide = var3;
      float[][] var5 = TOUCH_DIRECTION;
      if (var3 < var5.length) {
         this.mTouchDirectionX = var5[var3][0];
         this.mTouchDirectionY = var5[var3][1];
      } else {
         this.mTouchDirectionY = Float.NaN;
         this.mTouchDirectionX = Float.NaN;
         this.mIsRotateMode = true;
      }

      this.mMaxVelocity = var2.getMaxVelocity();
      this.mMaxAcceleration = var2.getMaxAcceleration();
      this.mMoveWhenScrollAtTop = var2.getMoveWhenScrollAtTop();
      this.mDragScale = var2.getDragScale();
      this.mDragThreshold = var2.getDragThreshold();
      this.mTouchRegionId = var2.getTouchRegionId();
      this.mOnTouchUp = var2.getOnTouchUp();
      this.mFlags = var2.getNestedScrollFlags();
      this.mLimitBoundsTo = var2.getLimitBoundsTo();
      this.mRotationCenterId = var2.getRotationCenterId();
      this.mSpringBoundary = var2.getSpringBoundary();
      this.mSpringDamping = var2.getSpringDamping();
      this.mSpringMass = var2.getSpringMass();
      this.mSpringStiffness = var2.getSpringStiffness();
      this.mSpringStopThreshold = var2.getSpringStopThreshold();
      this.mAutoCompleteMode = var2.getAutoCompleteMode();
   }

   private void fill(TypedArray var1) {
      int var3 = var1.getIndexCount();

      for (int var2 = 0; var2 < var3; var2++) {
         int var4 = var1.getIndex(var2);
         if (var4 == R.styleable.OnSwipe_touchAnchorId) {
            this.mTouchAnchorId = var1.getResourceId(var4, this.mTouchAnchorId);
         } else if (var4 == R.styleable.OnSwipe_touchAnchorSide) {
            var4 = var1.getInt(var4, this.mTouchAnchorSide);
            this.mTouchAnchorSide = var4;
            float[][] var5 = TOUCH_SIDES;
            this.mTouchAnchorX = var5[var4][0];
            this.mTouchAnchorY = var5[var4][1];
         } else if (var4 == R.styleable.OnSwipe_dragDirection) {
            var4 = var1.getInt(var4, this.mTouchSide);
            this.mTouchSide = var4;
            float[][] var8 = TOUCH_DIRECTION;
            if (var4 < var8.length) {
               this.mTouchDirectionX = var8[var4][0];
               this.mTouchDirectionY = var8[var4][1];
            } else {
               this.mTouchDirectionY = Float.NaN;
               this.mTouchDirectionX = Float.NaN;
               this.mIsRotateMode = true;
            }
         } else if (var4 == R.styleable.OnSwipe_maxVelocity) {
            this.mMaxVelocity = var1.getFloat(var4, this.mMaxVelocity);
         } else if (var4 == R.styleable.OnSwipe_maxAcceleration) {
            this.mMaxAcceleration = var1.getFloat(var4, this.mMaxAcceleration);
         } else if (var4 == R.styleable.OnSwipe_moveWhenScrollAtTop) {
            this.mMoveWhenScrollAtTop = var1.getBoolean(var4, this.mMoveWhenScrollAtTop);
         } else if (var4 == R.styleable.OnSwipe_dragScale) {
            this.mDragScale = var1.getFloat(var4, this.mDragScale);
         } else if (var4 == R.styleable.OnSwipe_dragThreshold) {
            this.mDragThreshold = var1.getFloat(var4, this.mDragThreshold);
         } else if (var4 == R.styleable.OnSwipe_touchRegionId) {
            this.mTouchRegionId = var1.getResourceId(var4, this.mTouchRegionId);
         } else if (var4 == R.styleable.OnSwipe_onTouchUp) {
            this.mOnTouchUp = var1.getInt(var4, this.mOnTouchUp);
         } else if (var4 == R.styleable.OnSwipe_nestedScrollFlags) {
            this.mFlags = var1.getInteger(var4, 0);
         } else if (var4 == R.styleable.OnSwipe_limitBoundsTo) {
            this.mLimitBoundsTo = var1.getResourceId(var4, 0);
         } else if (var4 == R.styleable.OnSwipe_rotationCenterId) {
            this.mRotationCenterId = var1.getResourceId(var4, this.mRotationCenterId);
         } else if (var4 == R.styleable.OnSwipe_springDamping) {
            this.mSpringDamping = var1.getFloat(var4, this.mSpringDamping);
         } else if (var4 == R.styleable.OnSwipe_springMass) {
            this.mSpringMass = var1.getFloat(var4, this.mSpringMass);
         } else if (var4 == R.styleable.OnSwipe_springStiffness) {
            this.mSpringStiffness = var1.getFloat(var4, this.mSpringStiffness);
         } else if (var4 == R.styleable.OnSwipe_springStopThreshold) {
            this.mSpringStopThreshold = var1.getFloat(var4, this.mSpringStopThreshold);
         } else if (var4 == R.styleable.OnSwipe_springBoundary) {
            this.mSpringBoundary = var1.getInt(var4, this.mSpringBoundary);
         } else if (var4 == R.styleable.OnSwipe_autoCompleteMode) {
            this.mAutoCompleteMode = var1.getInt(var4, this.mAutoCompleteMode);
         }
      }
   }

   private void fillFromAttributeList(Context var1, AttributeSet var2) {
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.OnSwipe);
      this.fill(var3);
      var3.recycle();
   }

   float dot(float var1, float var2) {
      return var1 * this.mTouchDirectionX + var2 * this.mTouchDirectionY;
   }

   public int getAnchorId() {
      return this.mTouchAnchorId;
   }

   public int getAutoCompleteMode() {
      return this.mAutoCompleteMode;
   }

   public int getFlags() {
      return this.mFlags;
   }

   RectF getLimitBoundsTo(ViewGroup var1, RectF var2) {
      int var3 = this.mLimitBoundsTo;
      if (var3 == -1) {
         return null;
      } else {
         View var4 = var1.findViewById(var3);
         if (var4 == null) {
            return null;
         } else {
            var2.set((float)var4.getLeft(), (float)var4.getTop(), (float)var4.getRight(), (float)var4.getBottom());
            return var2;
         }
      }
   }

   int getLimitBoundsToId() {
      return this.mLimitBoundsTo;
   }

   float getMaxAcceleration() {
      return this.mMaxAcceleration;
   }

   public float getMaxVelocity() {
      return this.mMaxVelocity;
   }

   boolean getMoveWhenScrollAtTop() {
      return this.mMoveWhenScrollAtTop;
   }

   float getProgressDirection(float var1, float var2) {
      float var3 = this.mMotionLayout.getProgress();
      this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, var3, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
      var3 = this.mTouchDirectionX;
      if (var3 != 0.0F) {
         float[] var4 = this.mAnchorDpDt;
         if (var4[0] == 0.0F) {
            var4[0] = 1.0E-7F;
         }

         var1 = var1 * var3 / var4[0];
      } else {
         float[] var7 = this.mAnchorDpDt;
         if (var7[1] == 0.0F) {
            var7[1] = 1.0E-7F;
         }

         var1 = var2 * this.mTouchDirectionY / var7[1];
      }

      return var1;
   }

   public int getSpringBoundary() {
      return this.mSpringBoundary;
   }

   public float getSpringDamping() {
      return this.mSpringDamping;
   }

   public float getSpringMass() {
      return this.mSpringMass;
   }

   public float getSpringStiffness() {
      return this.mSpringStiffness;
   }

   public float getSpringStopThreshold() {
      return this.mSpringStopThreshold;
   }

   RectF getTouchRegion(ViewGroup var1, RectF var2) {
      int var3 = this.mTouchRegionId;
      if (var3 == -1) {
         return null;
      } else {
         View var4 = var1.findViewById(var3);
         if (var4 == null) {
            return null;
         } else {
            var2.set((float)var4.getLeft(), (float)var4.getTop(), (float)var4.getRight(), (float)var4.getBottom());
            return var2;
         }
      }
   }

   int getTouchRegionId() {
      return this.mTouchRegionId;
   }

   boolean isDragStarted() {
      return this.mDragStarted;
   }

   void processTouchEvent(MotionEvent var1, MotionLayout.MotionTracker var2, int var3, MotionScene var4) {
      if (this.mIsRotateMode) {
         this.processTouchRotateEvent(var1, var2, var3, var4);
      } else {
         var2.addMovement(var1);
         var3 = var1.getAction();
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  float var7 = var1.getRawY() - this.mLastTouchY;
                  float var5 = var1.getRawX() - this.mLastTouchX;
                  if (Math.abs(this.mTouchDirectionX * var5 + this.mTouchDirectionY * var7) > this.mDragThreshold || this.mDragStarted) {
                     float var6 = this.mMotionLayout.getProgress();
                     if (!this.mDragStarted) {
                        this.mDragStarted = true;
                        this.mMotionLayout.setProgress(var6);
                     }

                     var3 = this.mTouchAnchorId;
                     if (var3 != -1) {
                        this.mMotionLayout.getAnchorDpDt(var3, var6, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
                     } else {
                        float var8 = (float)Math.min(this.mMotionLayout.getWidth(), this.mMotionLayout.getHeight());
                        float[] var18 = this.mAnchorDpDt;
                        var18[1] = this.mTouchDirectionY * var8;
                        var18[0] = var8 * this.mTouchDirectionX;
                     }

                     float var39 = this.mTouchDirectionX;
                     float[] var19 = this.mAnchorDpDt;
                     if ((double)Math.abs((var39 * var19[0] + this.mTouchDirectionY * var19[1]) * this.mDragScale) < 0.01) {
                        float[] var20 = this.mAnchorDpDt;
                        var20[0] = 0.01F;
                        var20[1] = 0.01F;
                     }

                     if (this.mTouchDirectionX != 0.0F) {
                        var5 /= this.mAnchorDpDt[0];
                     } else {
                        var5 = var7 / this.mAnchorDpDt[1];
                     }

                     var6 = Math.max(Math.min(var6 + var5, 1.0F), 0.0F);
                     var5 = var6;
                     if (this.mOnTouchUp == 6) {
                        var5 = Math.max(var6, 0.01F);
                     }

                     var6 = var5;
                     if (this.mOnTouchUp == 7) {
                        var6 = Math.min(var5, 0.99F);
                     }

                     var5 = this.mMotionLayout.getProgress();
                     if (var6 == var5) {
                        this.mMotionLayout.mLastVelocity = 0.0F;
                     } else {
                        float var42;
                        var3 = (var42 = var5 - 0.0F) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                        if (!var3 || var5 == 1.0F) {
                           MotionLayout var21 = this.mMotionLayout;
                           boolean var10;
                           if (!var3) {
                              var10 = true;
                           } else {
                              var10 = false;
                           }

                           var21.endTrigger(var10);
                        }

                        this.mMotionLayout.setProgress(var6);
                        var2.computeCurrentVelocity(1000);
                        var5 = var2.getXVelocity();
                        var6 = var2.getYVelocity();
                        if (this.mTouchDirectionX != 0.0F) {
                           var5 /= this.mAnchorDpDt[0];
                        } else {
                           var5 = var6 / this.mAnchorDpDt[1];
                        }

                        this.mMotionLayout.mLastVelocity = var5;
                     }

                     this.mLastTouchX = var1.getRawX();
                     this.mLastTouchY = var1.getRawY();
                  }
               }
            } else {
               this.mDragStarted = false;
               var2.computeCurrentVelocity(1000);
               float var27 = var2.getXVelocity();
               float var33 = var2.getYVelocity();
               float var40 = this.mMotionLayout.getProgress();
               var3 = this.mTouchAnchorId;
               if (var3 != -1) {
                  this.mMotionLayout.getAnchorDpDt(var3, var40, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
               } else {
                  float var36 = (float)Math.min(this.mMotionLayout.getWidth(), this.mMotionLayout.getHeight());
                  float[] var11 = this.mAnchorDpDt;
                  var11[1] = this.mTouchDirectionY * var36;
                  var11[0] = var36 * this.mTouchDirectionX;
               }

               float var37 = this.mTouchDirectionX;
               float[] var12 = this.mAnchorDpDt;
               float var9 = var12[0];
               var9 = var12[1];
               if (var37 != 0.0F) {
                  var27 /= var12[0];
               } else {
                  var27 = var33 / var12[1];
               }

               if (!Float.isNaN(var27)) {
                  var33 = var27 / 3.0F + var40;
               } else {
                  var33 = var40;
               }

               if (var33 != 0.0F && var33 != 1.0F) {
                  var3 = this.mOnTouchUp;
                  if (var3 != 3) {
                     if ((double)var33 < 0.5) {
                        var37 = 0.0F;
                     } else {
                        var37 = 1.0F;
                     }

                     var33 = var27;
                     if (var3 == 6) {
                        var33 = var27;
                        if (var40 + var27 < 0.0F) {
                           var33 = Math.abs(var27);
                        }

                        var37 = 1.0F;
                     }

                     var27 = var33;
                     if (this.mOnTouchUp == 7) {
                        var27 = var33;
                        if (var40 + var33 > 1.0F) {
                           var27 = -Math.abs(var33);
                        }

                        var37 = 0.0F;
                     }

                     this.mMotionLayout.touchAnimateTo(this.mOnTouchUp, var37, var27);
                     if (0.0F >= var40 || 1.0F <= var40) {
                        this.mMotionLayout.setState(MotionLayout.TransitionState.FINISHED);
                     }

                     return;
                  }
               }

               if (0.0F >= var33 || 1.0F <= var33) {
                  this.mMotionLayout.setState(MotionLayout.TransitionState.FINISHED);
               }
            }
         } else {
            this.mLastTouchX = var1.getRawX();
            this.mLastTouchY = var1.getRawY();
            this.mDragStarted = false;
         }
      }
   }

   void processTouchRotateEvent(MotionEvent var1, MotionLayout.MotionTracker var2, int var3, MotionScene var4) {
      var2.addMovement(var1);
      var3 = var1.getAction();
      boolean var18 = false;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               var1.getRawY();
               var1.getRawX();
               float var13 = (float)this.mMotionLayout.getWidth() / 2.0F;
               float var14 = (float)this.mMotionLayout.getHeight() / 2.0F;
               var3 = this.mRotationCenterId;
               float var39;
               float var45;
               if (var3 != -1) {
                  View var33 = this.mMotionLayout.findViewById(var3);
                  this.mMotionLayout.getLocationOnScreen(this.mTempLoc);
                  var39 = (float)this.mTempLoc[0];
                  var13 = (float)(var33.getLeft() + var33.getRight()) / 2.0F;
                  var45 = (float)this.mTempLoc[1];
                  var45 = (float)(var33.getTop() + var33.getBottom()) / 2.0F + var45;
                  var39 += var13;
               } else {
                  var3 = this.mTouchAnchorId;
                  var39 = var13;
                  var45 = var14;
                  if (var3 != -1) {
                     MotionController var34 = this.mMotionLayout.getMotionController(var3);
                     View var35 = this.mMotionLayout.findViewById(var34.getAnimateRelativeTo());
                     if (var35 == null) {
                        Log.e("TouchResponse", "could not find view to animate to");
                        var39 = var13;
                        var45 = var14;
                     } else {
                        this.mMotionLayout.getLocationOnScreen(this.mTempLoc);
                        var39 = (float)this.mTempLoc[0] + (float)(var35.getLeft() + var35.getRight()) / 2.0F;
                        var45 = (float)this.mTempLoc[1] + (float)(var35.getTop() + var35.getBottom()) / 2.0F;
                     }
                  }
               }

               float var15 = var1.getRawX();
               float var16 = var1.getRawY();
               double var7 = Math.atan2((double)(var1.getRawY() - var45), (double)(var1.getRawX() - var39));
               var14 = (float)((var7 - Math.atan2((double)(this.mLastTouchY - var45), (double)(this.mLastTouchX - var39))) * 180.0 / Math.PI);
               if (var14 > 330.0F) {
                  var13 = var14 - 360.0F;
               } else {
                  var13 = var14;
                  if (var14 < -330.0F) {
                     var13 = var14 + 360.0F;
                  }
               }

               if ((double)Math.abs(var13) > 0.01 || this.mDragStarted) {
                  var14 = this.mMotionLayout.getProgress();
                  if (!this.mDragStarted) {
                     this.mDragStarted = true;
                     this.mMotionLayout.setProgress(var14);
                  }

                  var3 = this.mTouchAnchorId;
                  if (var3 != -1) {
                     this.mMotionLayout.getAnchorDpDt(var3, var14, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
                     float[] var36 = this.mAnchorDpDt;
                     var36[1] = (float)Math.toDegrees((double)var36[1]);
                  } else {
                     this.mAnchorDpDt[1] = 360.0F;
                  }

                  var13 = Math.max(Math.min(var14 + var13 * this.mDragScale / this.mAnchorDpDt[1], 1.0F), 0.0F);
                  var14 = this.mMotionLayout.getProgress();
                  if (var13 == var14) {
                     this.mMotionLayout.mLastVelocity = 0.0F;
                  } else {
                     float var65;
                     var3 = (var65 = var14 - 0.0F) == 0.0F ? 0 : (var65 < 0.0F ? -1 : 1);
                     if (!var3 || var14 == 1.0F) {
                        MotionLayout var37 = this.mMotionLayout;
                        if (!var3) {
                           var18 = true;
                        }

                        var37.endTrigger(var18);
                     }

                     this.mMotionLayout.setProgress(var13);
                     var2.computeCurrentVelocity(1000);
                     var13 = var2.getXVelocity();
                     double var9 = (double)var2.getYVelocity();
                     double var5 = (double)var13;
                     var39 = (float)(
                        Math.hypot(var9, var5) * Math.sin(Math.atan2(var9, var5) - var7) / Math.hypot((double)(var15 - var39), (double)(var16 - var45))
                     );
                     this.mMotionLayout.mLastVelocity = (float)Math.toDegrees((double)var39);
                  }

                  this.mLastTouchX = var1.getRawX();
                  this.mLastTouchY = var1.getRawY();
               }
            }
         } else {
            float var41;
            float var46;
            float var56;
            float var62;
            float var64;
            label107: {
               this.mDragStarted = false;
               var2.computeCurrentVelocity(16);
               var62 = var2.getXVelocity();
               var56 = var2.getYVelocity();
               var64 = this.mMotionLayout.getProgress();
               var41 = (float)this.mMotionLayout.getWidth() / 2.0F;
               var46 = (float)this.mMotionLayout.getHeight() / 2.0F;
               var3 = this.mRotationCenterId;
               int var17;
               if (var3 != -1) {
                  View var20 = this.mMotionLayout.findViewById(var3);
                  this.mMotionLayout.getLocationOnScreen(this.mTempLoc);
                  var41 = (float)this.mTempLoc[0] + (float)(var20.getLeft() + var20.getRight()) / 2.0F;
                  var46 = (float)this.mTempLoc[1];
                  var3 = var20.getTop();
                  var17 = var20.getBottom();
               } else {
                  var3 = this.mTouchAnchorId;
                  if (var3 == -1) {
                     break label107;
                  }

                  MotionController var21 = this.mMotionLayout.getMotionController(var3);
                  View var22 = this.mMotionLayout.findViewById(var21.getAnimateRelativeTo());
                  this.mMotionLayout.getLocationOnScreen(this.mTempLoc);
                  var41 = (float)this.mTempLoc[0] + (float)(var22.getLeft() + var22.getRight()) / 2.0F;
                  var46 = (float)this.mTempLoc[1];
                  var3 = var22.getTop();
                  var17 = var22.getBottom();
               }

               var46 += (float)(var3 + var17) / 2.0F;
            }

            var41 = var1.getRawX() - var41;
            var46 = var1.getRawY() - var46;
            double var38 = Math.toDegrees(Math.atan2((double)var46, (double)var41));
            var3 = this.mTouchAnchorId;
            if (var3 != -1) {
               this.mMotionLayout.getAnchorDpDt(var3, var64, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
               float[] var19 = this.mAnchorDpDt;
               var19[1] = (float)Math.toDegrees((double)var19[1]);
            } else {
               this.mAnchorDpDt[1] = 360.0F;
            }

            var46 = (float)(Math.toDegrees(Math.atan2((double)(var56 + var46), (double)(var62 + var41))) - var38) * 62.5F;
            if (!Float.isNaN(var46)) {
               var41 = var46 * 3.0F * this.mDragScale / this.mAnchorDpDt[1] + var64;
            } else {
               var41 = var64;
            }

            if (var41 != 0.0F && var41 != 1.0F) {
               var3 = this.mOnTouchUp;
               if (var3 != 3) {
                  var56 = var46 * this.mDragScale / this.mAnchorDpDt[1];
                  if ((double)var41 < 0.5) {
                     var46 = 0.0F;
                  } else {
                     var46 = 1.0F;
                  }

                  var41 = var56;
                  if (var3 == 6) {
                     var41 = var56;
                     if (var64 + var56 < 0.0F) {
                        var41 = Math.abs(var56);
                     }

                     var46 = 1.0F;
                  }

                  var62 = var41;
                  var56 = var46;
                  if (this.mOnTouchUp == 7) {
                     var46 = var41;
                     if (var64 + var41 > 1.0F) {
                        var46 = -Math.abs(var41);
                     }

                     var56 = 0.0F;
                     var62 = var46;
                  }

                  this.mMotionLayout.touchAnimateTo(this.mOnTouchUp, var56, var62 * 3.0F);
                  if (0.0F >= var64 || 1.0F <= var64) {
                     this.mMotionLayout.setState(MotionLayout.TransitionState.FINISHED);
                  }

                  return;
               }
            }

            if (0.0F >= var41 || 1.0F <= var41) {
               this.mMotionLayout.setState(MotionLayout.TransitionState.FINISHED);
            }
         }
      } else {
         this.mLastTouchX = var1.getRawX();
         this.mLastTouchY = var1.getRawY();
         this.mDragStarted = false;
      }
   }

   void scrollMove(float var1, float var2) {
      float var3 = this.mMotionLayout.getProgress();
      if (!this.mDragStarted) {
         this.mDragStarted = true;
         this.mMotionLayout.setProgress(var3);
      }

      this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, var3, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
      float var4 = this.mTouchDirectionX;
      float[] var5 = this.mAnchorDpDt;
      if ((double)Math.abs(var4 * var5[0] + this.mTouchDirectionY * var5[1]) < 0.01) {
         var5 = this.mAnchorDpDt;
         var5[0] = 0.01F;
         var5[1] = 0.01F;
      }

      var4 = this.mTouchDirectionX;
      if (var4 != 0.0F) {
         var1 = var1 * var4 / this.mAnchorDpDt[0];
      } else {
         var1 = var2 * this.mTouchDirectionY / this.mAnchorDpDt[1];
      }

      var1 = Math.max(Math.min(var3 + var1, 1.0F), 0.0F);
      if (var1 != this.mMotionLayout.getProgress()) {
         this.mMotionLayout.setProgress(var1);
      }
   }

   void scrollUp(float var1, float var2) {
      boolean var8 = false;
      this.mDragStarted = false;
      float var3 = this.mMotionLayout.getProgress();
      this.mMotionLayout.getAnchorDpDt(this.mTouchAnchorId, var3, this.mTouchAnchorX, this.mTouchAnchorY, this.mAnchorDpDt);
      float var5 = this.mTouchDirectionX;
      float[] var10 = this.mAnchorDpDt;
      float var4 = var10[0];
      float var6 = this.mTouchDirectionY;
      var4 = var10[1];
      var4 = 0.0F;
      if (var5 != 0.0F) {
         var1 = var1 * var5 / var10[0];
      } else {
         var1 = var2 * var6 / var10[1];
      }

      var2 = var3;
      if (!Float.isNaN(var1)) {
         var2 = var3 + var1 / 3.0F;
      }

      if (var2 != 0.0F) {
         boolean var7;
         if (var2 != 1.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         int var9 = this.mOnTouchUp;
         if (var9 != 3) {
            var8 = true;
         }

         if (var8 & var7) {
            MotionLayout var16 = this.mMotionLayout;
            if ((double)var2 < 0.5) {
               var2 = var4;
            } else {
               var2 = 1.0F;
            }

            var16.touchAnimateTo(var9, var2, var1);
         }
      }
   }

   public void setAnchorId(int var1) {
      this.mTouchAnchorId = var1;
   }

   void setAutoCompleteMode(int var1) {
      this.mAutoCompleteMode = var1;
   }

   void setDown(float var1, float var2) {
      this.mLastTouchX = var1;
      this.mLastTouchY = var2;
   }

   public void setMaxAcceleration(float var1) {
      this.mMaxAcceleration = var1;
   }

   public void setMaxVelocity(float var1) {
      this.mMaxVelocity = var1;
   }

   public void setRTL(boolean var1) {
      if (var1) {
         float[][] var3 = TOUCH_DIRECTION;
         var3[4] = var3[3];
         var3[5] = var3[2];
         var3 = TOUCH_SIDES;
         var3[5] = var3[2];
         var3[6] = var3[1];
      } else {
         float[][] var6 = TOUCH_DIRECTION;
         var6[4] = var6[2];
         var6[5] = var6[3];
         var6 = TOUCH_SIDES;
         var6[5] = var6[1];
         var6[6] = var6[2];
      }

      float[][] var8 = TOUCH_SIDES;
      int var2 = this.mTouchAnchorSide;
      this.mTouchAnchorX = var8[var2][0];
      this.mTouchAnchorY = var8[var2][1];
      var2 = this.mTouchSide;
      var8 = TOUCH_DIRECTION;
      if (var2 < var8.length) {
         this.mTouchDirectionX = var8[var2][0];
         this.mTouchDirectionY = var8[var2][1];
      }
   }

   public void setTouchAnchorLocation(float var1, float var2) {
      this.mTouchAnchorX = var1;
      this.mTouchAnchorY = var2;
   }

   public void setTouchUpMode(int var1) {
      this.mOnTouchUp = var1;
   }

   void setUpTouchEvent(float var1, float var2) {
      this.mLastTouchX = var1;
      this.mLastTouchY = var2;
      this.mDragStarted = false;
   }

   void setupTouch() {
      int var1 = this.mTouchAnchorId;
      View var2;
      if (var1 != -1) {
         View var3 = this.mMotionLayout.findViewById(var1);
         var2 = var3;
         if (var3 == null) {
            StringBuilder var4 = new StringBuilder();
            var4.append("cannot find TouchAnchorId @id/");
            var4.append(Debug.getName(this.mMotionLayout.getContext(), this.mTouchAnchorId));
            Log.e("TouchResponse", var4.toString());
            var2 = var3;
         }
      } else {
         var2 = null;
      }

      if (var2 instanceof NestedScrollView) {
         NestedScrollView var5 = (NestedScrollView)var2;
         var5.setOnTouchListener(new OnTouchListener(this) {
            final TouchResponse this$0;

            {
               this.this$0 = var1;
            }

            public boolean onTouch(View var1, MotionEvent var2) {
               return false;
            }
         });
         var5.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener(this) {
            final TouchResponse this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onScrollChange(NestedScrollView var1, int var2, int var3, int var4, int var5) {
            }
         });
      }
   }

   @Override
   public String toString() {
      String var1;
      if (Float.isNaN(this.mTouchDirectionX)) {
         var1 = "rotation";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.mTouchDirectionX);
         var2.append(" , ");
         var2.append(this.mTouchDirectionY);
         var1 = var2.toString();
      }

      return var1;
   }
}
