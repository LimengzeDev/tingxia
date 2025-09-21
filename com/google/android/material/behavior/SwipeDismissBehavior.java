package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand.CommandArguments;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;

public class SwipeDismissBehavior<V extends View> extends Behavior<V> {
   private static final float DEFAULT_ALPHA_END_DISTANCE = 0.5F;
   private static final float DEFAULT_ALPHA_START_DISTANCE = 0.0F;
   private static final float DEFAULT_DRAG_DISMISS_THRESHOLD = 0.5F;
   public static final int STATE_DRAGGING = 1;
   public static final int STATE_IDLE = 0;
   public static final int STATE_SETTLING = 2;
   public static final int SWIPE_DIRECTION_ANY = 2;
   public static final int SWIPE_DIRECTION_END_TO_START = 1;
   public static final int SWIPE_DIRECTION_START_TO_END = 0;
   float alphaEndSwipeDistance;
   float alphaStartSwipeDistance;
   private final Callback dragCallback;
   float dragDismissThreshold;
   private boolean interceptingEvents;
   SwipeDismissBehavior.OnDismissListener listener;
   private float sensitivity = 0.0F;
   private boolean sensitivitySet;
   int swipeDirection = 2;
   ViewDragHelper viewDragHelper;

   public SwipeDismissBehavior() {
      this.dragDismissThreshold = 0.5F;
      this.alphaStartSwipeDistance = 0.0F;
      this.alphaEndSwipeDistance = 0.5F;
      this.dragCallback = new Callback(this) {
         private static final int INVALID_POINTER_ID = -1;
         private int activePointerId;
         private int originalCapturedViewLeft;
         final SwipeDismissBehavior this$0;

         {
            this.this$0 = var1;
            this.activePointerId = -1;
         }

         private boolean shouldDismiss(View var1, float var2) {
            boolean var7 = false;
            boolean var8 = false;
            boolean var6 = false;
            float var13;
            int var4 = (var13 = var2 - 0.0F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
            if (var4 != 0) {
               boolean var9;
               if (ViewCompat.getLayoutDirection(var1) == 1) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               if (this.this$0.swipeDirection == 2) {
                  return true;
               } else if (this.this$0.swipeDirection == 0) {
                  if (var9 ? var2 < 0.0F : var4 > 0) {
                     var6 = true;
                  }

                  return var6;
               } else {
                  var6 = var7;
                  if (this.this$0.swipeDirection == 1) {
                     if (var9) {
                        if (var4 <= 0) {
                           return var7;
                        }
                     } else if (!(var2 < 0.0F)) {
                        return var7;
                     }

                     var6 = true;
                  }

                  return var6;
               }
            } else {
               int var3 = var1.getLeft();
               int var5 = this.originalCapturedViewLeft;
               var4 = Math.round((float)var1.getWidth() * this.this$0.dragDismissThreshold);
               var6 = var8;
               if (Math.abs(var3 - var5) >= var4) {
                  var6 = true;
               }

               return var6;
            }
         }

         public int clampViewPositionHorizontal(View var1, int var2, int var3) {
            boolean var5;
            if (ViewCompat.getLayoutDirection(var1) == 1) {
               var5 = 1;
            } else {
               var5 = 0;
            }

            int var4;
            if (this.this$0.swipeDirection == 0) {
               if (var5) {
                  var4 = this.originalCapturedViewLeft - var1.getWidth();
                  var5 = this.originalCapturedViewLeft;
                  return SwipeDismissBehavior.clamp(var4, var2, var5);
               }

               var4 = this.originalCapturedViewLeft;
               var5 = var1.getWidth();
            } else {
               if (this.this$0.swipeDirection != 1) {
                  var4 = this.originalCapturedViewLeft - var1.getWidth();
                  var5 = this.originalCapturedViewLeft;
                  var5 = var1.getWidth() + var5;
                  return SwipeDismissBehavior.clamp(var4, var2, var5);
               }

               if (!var5) {
                  var4 = this.originalCapturedViewLeft - var1.getWidth();
                  var5 = this.originalCapturedViewLeft;
                  return SwipeDismissBehavior.clamp(var4, var2, var5);
               }

               var4 = this.originalCapturedViewLeft;
               var5 = var1.getWidth();
            }

            var5 += var4;
            return SwipeDismissBehavior.clamp(var4, var2, var5);
         }

         public int clampViewPositionVertical(View var1, int var2, int var3) {
            return var1.getTop();
         }

         public int getViewHorizontalDragRange(View var1) {
            return var1.getWidth();
         }

         public void onViewCaptured(View var1, int var2) {
            this.activePointerId = var2;
            this.originalCapturedViewLeft = var1.getLeft();
            ViewParent var3 = var1.getParent();
            if (var3 != null) {
               var3.requestDisallowInterceptTouchEvent(true);
            }
         }

         public void onViewDragStateChanged(int var1) {
            if (this.this$0.listener != null) {
               this.this$0.listener.onDragStateChanged(var1);
            }
         }

         public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
            float var8 = (float)this.originalCapturedViewLeft + (float)var1.getWidth() * this.this$0.alphaStartSwipeDistance;
            float var7 = (float)this.originalCapturedViewLeft + (float)var1.getWidth() * this.this$0.alphaEndSwipeDistance;
            float var6 = (float)var2;
            if (var6 <= var8) {
               var1.setAlpha(1.0F);
            } else if (var6 >= var7) {
               var1.setAlpha(0.0F);
            } else {
               var1.setAlpha(SwipeDismissBehavior.clamp(0.0F, 1.0F - SwipeDismissBehavior.fraction(var8, var7, var6), 1.0F));
            }
         }

         public void onViewReleased(View var1, float var2, float var3) {
            this.activePointerId = -1;
            int var4 = var1.getWidth();
            boolean var7;
            if (this.shouldDismiss(var1, var2)) {
               int var6 = var1.getLeft();
               int var5 = this.originalCapturedViewLeft;
               if (var6 < var5) {
                  var4 = var5 - var4;
               } else {
                  var4 = var5 + var4;
               }

               var7 = true;
            } else {
               var4 = this.originalCapturedViewLeft;
               var7 = false;
            }

            if (this.this$0.viewDragHelper.settleCapturedViewAt(var4, var1.getTop())) {
               ViewCompat.postOnAnimation(var1, this.this$0.new SettleRunnable(this.this$0, var1, var7));
            } else if (var7 && this.this$0.listener != null) {
               this.this$0.listener.onDismiss(var1);
            }
         }

         public boolean tryCaptureView(View var1, int var2) {
            int var3 = this.activePointerId;
            boolean var4;
            if ((var3 == -1 || var3 == var2) && this.this$0.canSwipeDismissView(var1)) {
               var4 = true;
            } else {
               var4 = false;
            }

            return var4;
         }
      };
   }

   static float clamp(float var0, float var1, float var2) {
      return Math.min(Math.max(var0, var1), var2);
   }

   static int clamp(int var0, int var1, int var2) {
      return Math.min(Math.max(var0, var1), var2);
   }

   private void ensureViewDragHelper(ViewGroup var1) {
      if (this.viewDragHelper == null) {
         ViewDragHelper var2;
         if (this.sensitivitySet) {
            var2 = ViewDragHelper.create(var1, this.sensitivity, this.dragCallback);
         } else {
            var2 = ViewDragHelper.create(var1, this.dragCallback);
         }

         this.viewDragHelper = var2;
      }
   }

   static float fraction(float var0, float var1, float var2) {
      return (var2 - var0) / (var1 - var0);
   }

   private void updateAccessibilityActions(View var1) {
      ViewCompat.removeAccessibilityAction(var1, 1048576);
      if (this.canSwipeDismissView(var1)) {
         ViewCompat.replaceAccessibilityAction(var1, AccessibilityActionCompat.ACTION_DISMISS, null, new AccessibilityViewCommand(this) {
            final SwipeDismissBehavior this$0;

            {
               this.this$0 = var1;
            }

            public boolean perform(View var1, CommandArguments var2) {
               boolean var6 = this.this$0.canSwipeDismissView(var1);
               int var5 = 0;
               if (var6) {
                  boolean var4;
                  if (ViewCompat.getLayoutDirection(var1) == 1) {
                     var4 = 1;
                  } else {
                     var4 = 0;
                  }

                  boolean var3;
                  label40: {
                     if (this.this$0.swipeDirection != 0 || !var4) {
                        var3 = (boolean)var5;
                        if (this.this$0.swipeDirection != 1) {
                           break label40;
                        }

                        var3 = (boolean)var5;
                        if (var4) {
                           break label40;
                        }
                     }

                     var3 = true;
                  }

                  var5 = var1.getWidth();
                  var4 = var5;
                  if (var3) {
                     var4 = -var5;
                  }

                  ViewCompat.offsetLeftAndRight(var1, var4);
                  var1.setAlpha(0.0F);
                  if (this.this$0.listener != null) {
                     this.this$0.listener.onDismiss(var1);
                  }

                  return true;
               } else {
                  return false;
               }
            }
         });
      }
   }

   public boolean canSwipeDismissView(View var1) {
      return true;
   }

   public int getDragState() {
      ViewDragHelper var2 = this.viewDragHelper;
      int var1;
      if (var2 != null) {
         var1 = var2.getViewDragState();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public SwipeDismissBehavior.OnDismissListener getListener() {
      return this.listener;
   }

   public boolean onInterceptTouchEvent(CoordinatorLayout var1, V var2, MotionEvent var3) {
      boolean var5 = this.interceptingEvents;
      int var4 = var3.getActionMasked();
      if (var4 != 0) {
         if (var4 == 1 || var4 == 3) {
            this.interceptingEvents = false;
         }
      } else {
         var5 = var1.isPointInChildBounds(var2, (int)var3.getX(), (int)var3.getY());
         this.interceptingEvents = var5;
      }

      if (var5) {
         this.ensureViewDragHelper(var1);
         return this.viewDragHelper.shouldInterceptTouchEvent(var3);
      } else {
         return false;
      }
   }

   public boolean onLayoutChild(CoordinatorLayout var1, V var2, int var3) {
      boolean var4 = super.onLayoutChild(var1, var2, var3);
      if (ViewCompat.getImportantForAccessibility(var2) == 0) {
         ViewCompat.setImportantForAccessibility(var2, 1);
         this.updateAccessibilityActions(var2);
      }

      return var4;
   }

   public boolean onTouchEvent(CoordinatorLayout var1, V var2, MotionEvent var3) {
      ViewDragHelper var4 = this.viewDragHelper;
      if (var4 != null) {
         var4.processTouchEvent(var3);
         return true;
      } else {
         return false;
      }
   }

   public void setDragDismissDistance(float var1) {
      this.dragDismissThreshold = clamp(0.0F, var1, 1.0F);
   }

   public void setEndAlphaSwipeDistance(float var1) {
      this.alphaEndSwipeDistance = clamp(0.0F, var1, 1.0F);
   }

   public void setListener(SwipeDismissBehavior.OnDismissListener var1) {
      this.listener = var1;
   }

   public void setSensitivity(float var1) {
      this.sensitivity = var1;
      this.sensitivitySet = true;
   }

   public void setStartAlphaSwipeDistance(float var1) {
      this.alphaStartSwipeDistance = clamp(0.0F, var1, 1.0F);
   }

   public void setSwipeDirection(int var1) {
      this.swipeDirection = var1;
   }

   public interface OnDismissListener {
      void onDismiss(View var1);

      void onDragStateChanged(int var1);
   }

   private class SettleRunnable implements Runnable {
      private final boolean dismiss;
      final SwipeDismissBehavior this$0;
      private final View view;

      SettleRunnable(SwipeDismissBehavior var1, View var2, boolean var3) {
         this.this$0 = var1;
         this.view = var2;
         this.dismiss = var3;
      }

      @Override
      public void run() {
         if (this.this$0.viewDragHelper != null && this.this$0.viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.view, this);
         } else if (this.dismiss && this.this$0.listener != null) {
            this.this$0.listener.onDismiss(this.view);
         }
      }
   }
}
