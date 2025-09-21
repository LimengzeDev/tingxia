package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import java.util.ArrayList;
import java.util.Iterator;

public class Carousel extends MotionHelper {
   private static final boolean DEBUG = false;
   private static final String TAG = "Carousel";
   public static final int TOUCH_UP_CARRY_ON = 2;
   public static final int TOUCH_UP_IMMEDIATE_STOP = 1;
   private int backwardTransition;
   private float dampening;
   private int emptyViewBehavior;
   private int firstViewReference;
   private int forwardTransition;
   private boolean infiniteCarousel;
   private Carousel.Adapter mAdapter = null;
   private int mAnimateTargetDelay;
   private int mIndex;
   int mLastStartId;
   private final ArrayList<View> mList = new ArrayList<>();
   private MotionLayout mMotionLayout;
   private int mPreviousIndex = 0;
   private int mTargetIndex;
   Runnable mUpdateRunnable;
   private int nextState;
   private int previousState;
   private int startIndex;
   private int touchUpMode;
   private float velocityThreshold;

   public Carousel(Context var1) {
      super(var1);
      this.mIndex = 0;
      this.firstViewReference = -1;
      this.infiniteCarousel = false;
      this.backwardTransition = -1;
      this.forwardTransition = -1;
      this.previousState = -1;
      this.nextState = -1;
      this.dampening = 0.9F;
      this.startIndex = 0;
      this.emptyViewBehavior = 4;
      this.touchUpMode = 1;
      this.velocityThreshold = 2.0F;
      this.mTargetIndex = -1;
      this.mAnimateTargetDelay = 200;
      this.mLastStartId = -1;
      this.mUpdateRunnable = new Runnable(this) {
         final Carousel this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.mMotionLayout.setProgress(0.0F);
            this.this$0.updateItems();
            this.this$0.mAdapter.onNewItem(this.this$0.mIndex);
            float var1 = this.this$0.mMotionLayout.getVelocity();
            if (this.this$0.touchUpMode == 2 && var1 > this.this$0.velocityThreshold && this.this$0.mIndex < this.this$0.mAdapter.count() - 1) {
               float var2 = this.this$0.dampening;
               if (this.this$0.mIndex == 0 && this.this$0.mPreviousIndex > this.this$0.mIndex) {
                  return;
               }

               if (this.this$0.mIndex == this.this$0.mAdapter.count() - 1 && this.this$0.mPreviousIndex < this.this$0.mIndex) {
                  return;
               }

               this.this$0.mMotionLayout.post(new Runnable(this, var1 * var2) {
                  final <unrepresentable> this$1;
                  final float val$v;

                  {
                     this.this$1 = var1;
                     this.val$v = var2;
                  }

                  @Override
                  public void run() {
                     this.this$1.this$0.mMotionLayout.touchAnimateTo(5, 1.0F, this.val$v);
                  }
               });
            }
         }
      };
   }

   public Carousel(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mIndex = 0;
      this.firstViewReference = -1;
      this.infiniteCarousel = false;
      this.backwardTransition = -1;
      this.forwardTransition = -1;
      this.previousState = -1;
      this.nextState = -1;
      this.dampening = 0.9F;
      this.startIndex = 0;
      this.emptyViewBehavior = 4;
      this.touchUpMode = 1;
      this.velocityThreshold = 2.0F;
      this.mTargetIndex = -1;
      this.mAnimateTargetDelay = 200;
      this.mLastStartId = -1;
      this.mUpdateRunnable = new Runnable(this) {
         final Carousel this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.mMotionLayout.setProgress(0.0F);
            this.this$0.updateItems();
            this.this$0.mAdapter.onNewItem(this.this$0.mIndex);
            float var1 = this.this$0.mMotionLayout.getVelocity();
            if (this.this$0.touchUpMode == 2 && var1 > this.this$0.velocityThreshold && this.this$0.mIndex < this.this$0.mAdapter.count() - 1) {
               float var2 = this.this$0.dampening;
               if (this.this$0.mIndex == 0 && this.this$0.mPreviousIndex > this.this$0.mIndex) {
                  return;
               }

               if (this.this$0.mIndex == this.this$0.mAdapter.count() - 1 && this.this$0.mPreviousIndex < this.this$0.mIndex) {
                  return;
               }

               this.this$0.mMotionLayout.post(new Runnable(this, var1 * var2) {
                  final <unrepresentable> this$1;
                  final float val$v;

                  {
                     this.this$1 = var1;
                     this.val$v = var2;
                  }

                  @Override
                  public void run() {
                     this.this$1.this$0.mMotionLayout.touchAnimateTo(5, 1.0F, this.val$v);
                  }
               });
            }
         }
      };
      this.init(var1, var2);
   }

   public Carousel(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mIndex = 0;
      this.firstViewReference = -1;
      this.infiniteCarousel = false;
      this.backwardTransition = -1;
      this.forwardTransition = -1;
      this.previousState = -1;
      this.nextState = -1;
      this.dampening = 0.9F;
      this.startIndex = 0;
      this.emptyViewBehavior = 4;
      this.touchUpMode = 1;
      this.velocityThreshold = 2.0F;
      this.mTargetIndex = -1;
      this.mAnimateTargetDelay = 200;
      this.mLastStartId = -1;
      this.mUpdateRunnable = new Runnable(this) {
         final Carousel this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.mMotionLayout.setProgress(0.0F);
            this.this$0.updateItems();
            this.this$0.mAdapter.onNewItem(this.this$0.mIndex);
            float var1 = this.this$0.mMotionLayout.getVelocity();
            if (this.this$0.touchUpMode == 2 && var1 > this.this$0.velocityThreshold && this.this$0.mIndex < this.this$0.mAdapter.count() - 1) {
               float var2 = this.this$0.dampening;
               if (this.this$0.mIndex == 0 && this.this$0.mPreviousIndex > this.this$0.mIndex) {
                  return;
               }

               if (this.this$0.mIndex == this.this$0.mAdapter.count() - 1 && this.this$0.mPreviousIndex < this.this$0.mIndex) {
                  return;
               }

               this.this$0.mMotionLayout.post(new Runnable(this, var1 * var2) {
                  final <unrepresentable> this$1;
                  final float val$v;

                  {
                     this.this$1 = var1;
                     this.val$v = var2;
                  }

                  @Override
                  public void run() {
                     this.this$1.this$0.mMotionLayout.touchAnimateTo(5, 1.0F, this.val$v);
                  }
               });
            }
         }
      };
      this.init(var1, var2);
   }

   private void enableAllTransitions(boolean var1) {
      Iterator var2 = this.mMotionLayout.getDefinedTransitions().iterator();

      while (var2.hasNext()) {
         ((MotionScene.Transition)var2.next()).setEnabled(var1);
      }
   }

   private boolean enableTransition(int var1, boolean var2) {
      if (var1 == -1) {
         return false;
      } else {
         MotionLayout var3 = this.mMotionLayout;
         if (var3 == null) {
            return false;
         } else {
            MotionScene.Transition var4 = var3.getTransition(var1);
            if (var4 == null) {
               return false;
            } else if (var2 == var4.isEnabled()) {
               return false;
            } else {
               var4.setEnabled(var2);
               return true;
            }
         }
      }
   }

   private void init(Context var1, AttributeSet var2) {
      if (var2 != null) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.Carousel);
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.Carousel_carousel_firstView) {
               this.firstViewReference = var6.getResourceId(var5, this.firstViewReference);
            } else if (var5 == R.styleable.Carousel_carousel_backwardTransition) {
               this.backwardTransition = var6.getResourceId(var5, this.backwardTransition);
            } else if (var5 == R.styleable.Carousel_carousel_forwardTransition) {
               this.forwardTransition = var6.getResourceId(var5, this.forwardTransition);
            } else if (var5 == R.styleable.Carousel_carousel_emptyViewsBehavior) {
               this.emptyViewBehavior = var6.getInt(var5, this.emptyViewBehavior);
            } else if (var5 == R.styleable.Carousel_carousel_previousState) {
               this.previousState = var6.getResourceId(var5, this.previousState);
            } else if (var5 == R.styleable.Carousel_carousel_nextState) {
               this.nextState = var6.getResourceId(var5, this.nextState);
            } else if (var5 == R.styleable.Carousel_carousel_touchUp_dampeningFactor) {
               this.dampening = var6.getFloat(var5, this.dampening);
            } else if (var5 == R.styleable.Carousel_carousel_touchUpMode) {
               this.touchUpMode = var6.getInt(var5, this.touchUpMode);
            } else if (var5 == R.styleable.Carousel_carousel_touchUp_velocityThreshold) {
               this.velocityThreshold = var6.getFloat(var5, this.velocityThreshold);
            } else if (var5 == R.styleable.Carousel_carousel_infinite) {
               this.infiniteCarousel = var6.getBoolean(var5, this.infiniteCarousel);
            }
         }

         var6.recycle();
      }
   }

   private void updateItems() {
      Carousel.Adapter var5 = this.mAdapter;
      if (var5 != null) {
         if (this.mMotionLayout != null) {
            if (var5.count() != 0) {
               int var4 = this.mList.size();

               for (int var2 = 0; var2 < var4; var2++) {
                  View var6 = this.mList.get(var2);
                  int var3 = this.mIndex + var2 - this.startIndex;
                  if (this.infiniteCarousel) {
                     if (var3 < 0) {
                        int var1 = this.emptyViewBehavior;
                        if (var1 != 4) {
                           this.updateViewVisibility(var6, var1);
                        } else {
                           this.updateViewVisibility(var6, 0);
                        }

                        if (var3 % this.mAdapter.count() == 0) {
                           this.mAdapter.populate(var6, 0);
                        } else {
                           var5 = this.mAdapter;
                           var5.populate(var6, var5.count() + var3 % this.mAdapter.count());
                        }
                     } else if (var3 >= this.mAdapter.count()) {
                        int var7;
                        if (var3 == this.mAdapter.count()) {
                           var7 = 0;
                        } else {
                           var7 = var3;
                           if (var3 > this.mAdapter.count()) {
                              var7 = var3 % this.mAdapter.count();
                           }
                        }

                        var3 = this.emptyViewBehavior;
                        if (var3 != 4) {
                           this.updateViewVisibility(var6, var3);
                        } else {
                           this.updateViewVisibility(var6, 0);
                        }

                        this.mAdapter.populate(var6, var7);
                     } else {
                        this.updateViewVisibility(var6, 0);
                        this.mAdapter.populate(var6, var3);
                     }
                  } else if (var3 < 0) {
                     this.updateViewVisibility(var6, this.emptyViewBehavior);
                  } else if (var3 >= this.mAdapter.count()) {
                     this.updateViewVisibility(var6, this.emptyViewBehavior);
                  } else {
                     this.updateViewVisibility(var6, 0);
                     this.mAdapter.populate(var6, var3);
                  }
               }

               int var8 = this.mTargetIndex;
               if (var8 != -1 && var8 != this.mIndex) {
                  this.mMotionLayout.post(new Carousel$$ExternalSyntheticLambda0(this));
               } else if (var8 == this.mIndex) {
                  this.mTargetIndex = -1;
               }

               if (this.backwardTransition == -1 || this.forwardTransition == -1) {
                  Log.w("Carousel", "No backward or forward transitions defined for Carousel!");
               } else if (!this.infiniteCarousel) {
                  var8 = this.mAdapter.count();
                  if (this.mIndex == 0) {
                     this.enableTransition(this.backwardTransition, false);
                  } else {
                     this.enableTransition(this.backwardTransition, true);
                     this.mMotionLayout.setTransition(this.backwardTransition);
                  }

                  if (this.mIndex == var8 - 1) {
                     this.enableTransition(this.forwardTransition, false);
                  } else {
                     this.enableTransition(this.forwardTransition, true);
                     this.mMotionLayout.setTransition(this.forwardTransition);
                  }
               }
            }
         }
      }
   }

   private boolean updateViewVisibility(int var1, View var2, int var3) {
      ConstraintSet var4 = this.mMotionLayout.getConstraintSet(var1);
      if (var4 == null) {
         return false;
      } else {
         ConstraintSet.Constraint var5 = var4.getConstraint(var2.getId());
         if (var5 == null) {
            return false;
         } else {
            var5.propertySet.mVisibilityMode = 1;
            var2.setVisibility(var3);
            return true;
         }
      }
   }

   private boolean updateViewVisibility(View var1, int var2) {
      MotionLayout var5 = this.mMotionLayout;
      int var3 = 0;
      if (var5 == null) {
         return false;
      } else {
         int[] var6 = var5.getConstraintSetIds();

         boolean var4;
         for (var4 = false; var3 < var6.length; var3++) {
            var4 |= this.updateViewVisibility(var6[var3], var1, var2);
         }

         return var4;
      }
   }

   public int getCount() {
      Carousel.Adapter var1 = this.mAdapter;
      return var1 != null ? var1.count() : 0;
   }

   public int getCurrentIndex() {
      return this.mIndex;
   }

   public void jumpToIndex(int var1) {
      this.mIndex = Math.max(0, Math.min(this.getCount() - 1, var1));
      this.refresh();
   }

   @Override
   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.getParent() instanceof MotionLayout) {
         MotionLayout var3 = (MotionLayout)this.getParent();

         for (int var1 = 0; var1 < this.mCount; var1++) {
            int var2 = this.mIds[var1];
            View var4 = var3.getViewById(var2);
            if (this.firstViewReference == var2) {
               this.startIndex = var1;
            }

            this.mList.add(var4);
         }

         this.mMotionLayout = var3;
         if (this.touchUpMode == 2) {
            MotionScene.Transition var5 = var3.getTransition(this.forwardTransition);
            if (var5 != null) {
               var5.setOnTouchUp(5);
            }

            MotionScene.Transition var6 = this.mMotionLayout.getTransition(this.backwardTransition);
            if (var6 != null) {
               var6.setOnTouchUp(5);
            }
         }

         this.updateItems();
      }
   }

   @Override
   public void onTransitionChange(MotionLayout var1, int var2, int var3, float var4) {
      this.mLastStartId = var2;
   }

   @Override
   public void onTransitionCompleted(MotionLayout var1, int var2) {
      int var3 = this.mIndex;
      this.mPreviousIndex = var3;
      if (var2 == this.nextState) {
         this.mIndex = var3 + 1;
      } else if (var2 == this.previousState) {
         this.mIndex = var3 - 1;
      }

      if (this.infiniteCarousel) {
         if (this.mIndex >= this.mAdapter.count()) {
            this.mIndex = 0;
         }

         if (this.mIndex < 0) {
            this.mIndex = this.mAdapter.count() - 1;
         }
      } else {
         if (this.mIndex >= this.mAdapter.count()) {
            this.mIndex = this.mAdapter.count() - 1;
         }

         if (this.mIndex < 0) {
            this.mIndex = 0;
         }
      }

      if (this.mPreviousIndex != this.mIndex) {
         this.mMotionLayout.post(this.mUpdateRunnable);
      }
   }

   public void refresh() {
      int var2 = this.mList.size();

      for (int var1 = 0; var1 < var2; var1++) {
         View var3 = this.mList.get(var1);
         if (this.mAdapter.count() == 0) {
            this.updateViewVisibility(var3, this.emptyViewBehavior);
         } else {
            this.updateViewVisibility(var3, 0);
         }
      }

      this.mMotionLayout.rebuildScene();
      this.updateItems();
   }

   public void setAdapter(Carousel.Adapter var1) {
      this.mAdapter = var1;
   }

   public void transitionToIndex(int var1, int var2) {
      this.mTargetIndex = Math.max(0, Math.min(this.getCount() - 1, var1));
      var2 = Math.max(0, var2);
      this.mAnimateTargetDelay = var2;
      this.mMotionLayout.setTransitionDuration(var2);
      if (var1 < this.mIndex) {
         this.mMotionLayout.transitionToState(this.previousState, this.mAnimateTargetDelay);
      } else {
         this.mMotionLayout.transitionToState(this.nextState, this.mAnimateTargetDelay);
      }
   }

   public interface Adapter {
      int count();

      void onNewItem(int var1);

      void populate(View var1, int var2);
   }
}
