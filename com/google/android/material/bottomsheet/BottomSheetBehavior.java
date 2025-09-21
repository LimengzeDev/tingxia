package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand.CommandArguments;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.customview.widget.ViewDragHelper.Callback;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BottomSheetBehavior<V extends View> extends Behavior<V> {
   private static final int CORNER_ANIMATION_DURATION = 500;
   private static final int DEF_STYLE_RES = R.style.Widget_Design_BottomSheet_Modal;
   private static final float HIDE_FRICTION = 0.1F;
   private static final float HIDE_THRESHOLD = 0.5F;
   private static final int NO_MAX_SIZE = -1;
   public static final int PEEK_HEIGHT_AUTO = -1;
   public static final int SAVE_ALL = -1;
   public static final int SAVE_FIT_TO_CONTENTS = 2;
   public static final int SAVE_HIDEABLE = 4;
   public static final int SAVE_NONE = 0;
   public static final int SAVE_PEEK_HEIGHT = 1;
   public static final int SAVE_SKIP_COLLAPSED = 8;
   private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
   public static final int STATE_COLLAPSED = 4;
   public static final int STATE_DRAGGING = 1;
   public static final int STATE_EXPANDED = 3;
   public static final int STATE_HALF_EXPANDED = 6;
   public static final int STATE_HIDDEN = 5;
   public static final int STATE_SETTLING = 2;
   private static final String TAG = "BottomSheetBehavior";
   int activePointerId;
   private final ArrayList<BottomSheetBehavior.BottomSheetCallback> callbacks;
   private int childHeight;
   int collapsedOffset;
   private final Callback dragCallback;
   private boolean draggable;
   float elevation;
   private int expandHalfwayActionId;
   int expandedOffset;
   private boolean fitToContents;
   int fitToContentsOffset;
   private int gestureInsetBottom;
   private boolean gestureInsetBottomIgnored;
   int halfExpandedOffset;
   float halfExpandedRatio;
   boolean hideable;
   private boolean ignoreEvents;
   private Map<View, Integer> importantForAccessibilityMap;
   private int initialY;
   private int insetBottom;
   private int insetTop;
   private ValueAnimator interpolatorAnimator;
   private boolean isShapeExpanded;
   private int lastNestedScrollDy;
   int lastStableState;
   private MaterialShapeDrawable materialShapeDrawable;
   private int maxHeight;
   private int maxWidth;
   private float maximumVelocity;
   private boolean nestedScrolled;
   WeakReference<View> nestedScrollingChildRef;
   private boolean paddingBottomSystemWindowInsets;
   private boolean paddingLeftSystemWindowInsets;
   private boolean paddingRightSystemWindowInsets;
   private boolean paddingTopSystemWindowInsets;
   int parentHeight;
   int parentWidth;
   private int peekHeight;
   private boolean peekHeightAuto;
   private int peekHeightGestureInsetBuffer;
   private int peekHeightMin;
   private int saveFlags = 0;
   private BottomSheetBehavior<V>.SettleRunnable settleRunnable;
   private ShapeAppearanceModel shapeAppearanceModelDefault;
   private boolean shapeThemingEnabled;
   private boolean skipCollapsed;
   int state;
   boolean touchingScrollingChild;
   private boolean updateImportantForAccessibilityOnSiblings;
   private VelocityTracker velocityTracker;
   ViewDragHelper viewDragHelper;
   WeakReference<V> viewRef;

   public BottomSheetBehavior() {
      this.fitToContents = true;
      this.updateImportantForAccessibilityOnSiblings = false;
      this.maxWidth = -1;
      this.maxHeight = -1;
      this.settleRunnable = null;
      this.halfExpandedRatio = 0.5F;
      this.elevation = -1.0F;
      this.draggable = true;
      this.state = 4;
      this.lastStableState = 4;
      this.callbacks = new ArrayList<>();
      this.expandHalfwayActionId = -1;
      this.dragCallback = new Callback(this) {
         final BottomSheetBehavior this$0;
         private long viewCapturedMillis;

         {
            this.this$0 = var1;
         }

         private boolean releasedLow(View var1) {
            boolean var2;
            if (var1.getTop() > (this.this$0.parentHeight + this.this$0.getExpandedOffset()) / 2) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public int clampViewPositionHorizontal(View var1, int var2, int var3) {
            return var1.getLeft();
         }

         public int clampViewPositionVertical(View var1, int var2, int var3) {
            int var4 = this.this$0.getExpandedOffset();
            if (this.this$0.hideable) {
               var3 = this.this$0.parentHeight;
            } else {
               var3 = this.this$0.collapsedOffset;
            }

            return MathUtils.clamp(var2, var4, var3);
         }

         public int getViewVerticalDragRange(View var1) {
            return this.this$0.hideable ? this.this$0.parentHeight : this.this$0.collapsedOffset;
         }

         public void onViewDragStateChanged(int var1) {
            if (var1 == 1 && this.this$0.draggable) {
               this.this$0.setStateInternal(1);
            }
         }

         public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
            this.this$0.dispatchOnSlide(var3);
         }

         public void onViewReleased(View var1, float var2, float var3) {
            byte var5;
            int var12;
            label96: {
               label95: {
                  var5 = 6;
                  if (var3 < 0.0F) {
                     if (this.this$0.fitToContents) {
                        var12 = this.this$0.fitToContentsOffset;
                        break label95;
                     }

                     var12 = var1.getTop();
                     long var8 = System.currentTimeMillis();
                     long var6 = this.viewCapturedMillis;
                     if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                        if (var12 > this.this$0.halfExpandedOffset) {
                           var12 = this.this$0.halfExpandedOffset;
                           break label96;
                        }

                        var12 = this.this$0.getExpandedOffset();
                        break label95;
                     }

                     var2 = (float)var12 * 100.0F / (float)this.this$0.parentHeight;
                     if (this.this$0.shouldExpandOnUpwardDrag(var8 - var6, var2)) {
                        var12 = this.this$0.expandedOffset;
                        break label95;
                     }

                     var12 = this.this$0.collapsedOffset;
                  } else {
                     if (this.this$0.hideable && this.this$0.shouldHide(var1, var3)) {
                        if ((!(Math.abs(var2) < Math.abs(var3)) || !(var3 > 500.0F)) && !this.releasedLow(var1)) {
                           if (this.this$0.fitToContents) {
                              var12 = this.this$0.fitToContentsOffset;
                           } else {
                              if (Math.abs(var1.getTop() - this.this$0.getExpandedOffset()) >= Math.abs(var1.getTop() - this.this$0.halfExpandedOffset)) {
                                 var12 = this.this$0.halfExpandedOffset;
                                 break label96;
                              }

                              var12 = this.this$0.getExpandedOffset();
                           }
                           break label95;
                        }

                        var12 = this.this$0.parentHeight;
                        var5 = 5;
                        break label96;
                     }

                     if (var3 == 0.0F || Math.abs(var2) > Math.abs(var3)) {
                        var12 = var1.getTop();
                        if (this.this$0.fitToContents) {
                           if (Math.abs(var12 - this.this$0.fitToContentsOffset) < Math.abs(var12 - this.this$0.collapsedOffset)) {
                              var12 = this.this$0.fitToContentsOffset;
                              break label95;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else if (var12 < this.this$0.halfExpandedOffset) {
                           if (var12 < Math.abs(var12 - this.this$0.collapsedOffset)) {
                              var12 = this.this$0.getExpandedOffset();
                              break label95;
                           }

                           if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                              var12 = this.this$0.halfExpandedOffset;
                              break label96;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else if (Math.abs(var12 - this.this$0.halfExpandedOffset) < Math.abs(var12 - this.this$0.collapsedOffset)) {
                           if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                              var12 = this.this$0.halfExpandedOffset;
                              break label96;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else {
                           var12 = this.this$0.collapsedOffset;
                        }
                     } else if (this.this$0.fitToContents) {
                        var12 = this.this$0.collapsedOffset;
                     } else {
                        var12 = var1.getTop();
                        if (Math.abs(var12 - this.this$0.halfExpandedOffset) < Math.abs(var12 - this.this$0.collapsedOffset)) {
                           if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                              var12 = this.this$0.halfExpandedOffset;
                              break label96;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else {
                           var12 = this.this$0.collapsedOffset;
                        }
                     }
                  }

                  var5 = 4;
                  break label96;
               }

               var5 = 3;
            }

            BottomSheetBehavior var10 = this.this$0;
            var10.startSettlingAnimation(var1, var5, var12, var10.shouldSkipSmoothAnimation());
         }

         public boolean tryCaptureView(View var1, int var2) {
            int var3 = this.this$0.state;
            boolean var4 = true;
            if (var3 == 1) {
               return false;
            } else if (this.this$0.touchingScrollingChild) {
               return false;
            } else {
               if (this.this$0.state == 3 && this.this$0.activePointerId == var2) {
                  View var5;
                  if (this.this$0.nestedScrollingChildRef != null) {
                     var5 = this.this$0.nestedScrollingChildRef.get();
                  } else {
                     var5 = null;
                  }

                  if (var5 != null && var5.canScrollVertically(-1)) {
                     return false;
                  }
               }

               this.viewCapturedMillis = System.currentTimeMillis();
               if (this.this$0.viewRef == null || this.this$0.viewRef.get() != var1) {
                  var4 = false;
               }

               return var4;
            }
         }
      };
   }

   public BottomSheetBehavior(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.fitToContents = true;
      this.updateImportantForAccessibilityOnSiblings = false;
      this.maxWidth = -1;
      this.maxHeight = -1;
      this.settleRunnable = null;
      this.halfExpandedRatio = 0.5F;
      this.elevation = -1.0F;
      this.draggable = true;
      this.state = 4;
      this.lastStableState = 4;
      this.callbacks = new ArrayList<>();
      this.expandHalfwayActionId = -1;
      this.dragCallback = new Callback(this) {
         final BottomSheetBehavior this$0;
         private long viewCapturedMillis;

         {
            this.this$0 = var1;
         }

         private boolean releasedLow(View var1) {
            boolean var2;
            if (var1.getTop() > (this.this$0.parentHeight + this.this$0.getExpandedOffset()) / 2) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public int clampViewPositionHorizontal(View var1, int var2, int var3) {
            return var1.getLeft();
         }

         public int clampViewPositionVertical(View var1, int var2, int var3) {
            int var4 = this.this$0.getExpandedOffset();
            if (this.this$0.hideable) {
               var3 = this.this$0.parentHeight;
            } else {
               var3 = this.this$0.collapsedOffset;
            }

            return MathUtils.clamp(var2, var4, var3);
         }

         public int getViewVerticalDragRange(View var1) {
            return this.this$0.hideable ? this.this$0.parentHeight : this.this$0.collapsedOffset;
         }

         public void onViewDragStateChanged(int var1) {
            if (var1 == 1 && this.this$0.draggable) {
               this.this$0.setStateInternal(1);
            }
         }

         public void onViewPositionChanged(View var1, int var2, int var3, int var4, int var5) {
            this.this$0.dispatchOnSlide(var3);
         }

         public void onViewReleased(View var1, float var2, float var3) {
            byte var5;
            int var12;
            label96: {
               label95: {
                  var5 = 6;
                  if (var3 < 0.0F) {
                     if (this.this$0.fitToContents) {
                        var12 = this.this$0.fitToContentsOffset;
                        break label95;
                     }

                     var12 = var1.getTop();
                     long var8 = System.currentTimeMillis();
                     long var6 = this.viewCapturedMillis;
                     if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                        if (var12 > this.this$0.halfExpandedOffset) {
                           var12 = this.this$0.halfExpandedOffset;
                           break label96;
                        }

                        var12 = this.this$0.getExpandedOffset();
                        break label95;
                     }

                     var2 = (float)var12 * 100.0F / (float)this.this$0.parentHeight;
                     if (this.this$0.shouldExpandOnUpwardDrag(var8 - var6, var2)) {
                        var12 = this.this$0.expandedOffset;
                        break label95;
                     }

                     var12 = this.this$0.collapsedOffset;
                  } else {
                     if (this.this$0.hideable && this.this$0.shouldHide(var1, var3)) {
                        if ((!(Math.abs(var2) < Math.abs(var3)) || !(var3 > 500.0F)) && !this.releasedLow(var1)) {
                           if (this.this$0.fitToContents) {
                              var12 = this.this$0.fitToContentsOffset;
                           } else {
                              if (Math.abs(var1.getTop() - this.this$0.getExpandedOffset()) >= Math.abs(var1.getTop() - this.this$0.halfExpandedOffset)) {
                                 var12 = this.this$0.halfExpandedOffset;
                                 break label96;
                              }

                              var12 = this.this$0.getExpandedOffset();
                           }
                           break label95;
                        }

                        var12 = this.this$0.parentHeight;
                        var5 = 5;
                        break label96;
                     }

                     if (var3 == 0.0F || Math.abs(var2) > Math.abs(var3)) {
                        var12 = var1.getTop();
                        if (this.this$0.fitToContents) {
                           if (Math.abs(var12 - this.this$0.fitToContentsOffset) < Math.abs(var12 - this.this$0.collapsedOffset)) {
                              var12 = this.this$0.fitToContentsOffset;
                              break label95;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else if (var12 < this.this$0.halfExpandedOffset) {
                           if (var12 < Math.abs(var12 - this.this$0.collapsedOffset)) {
                              var12 = this.this$0.getExpandedOffset();
                              break label95;
                           }

                           if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                              var12 = this.this$0.halfExpandedOffset;
                              break label96;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else if (Math.abs(var12 - this.this$0.halfExpandedOffset) < Math.abs(var12 - this.this$0.collapsedOffset)) {
                           if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                              var12 = this.this$0.halfExpandedOffset;
                              break label96;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else {
                           var12 = this.this$0.collapsedOffset;
                        }
                     } else if (this.this$0.fitToContents) {
                        var12 = this.this$0.collapsedOffset;
                     } else {
                        var12 = var1.getTop();
                        if (Math.abs(var12 - this.this$0.halfExpandedOffset) < Math.abs(var12 - this.this$0.collapsedOffset)) {
                           if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                              var12 = this.this$0.halfExpandedOffset;
                              break label96;
                           }

                           var12 = this.this$0.collapsedOffset;
                        } else {
                           var12 = this.this$0.collapsedOffset;
                        }
                     }
                  }

                  var5 = 4;
                  break label96;
               }

               var5 = 3;
            }

            BottomSheetBehavior var10 = this.this$0;
            var10.startSettlingAnimation(var1, var5, var12, var10.shouldSkipSmoothAnimation());
         }

         public boolean tryCaptureView(View var1, int var2) {
            int var3 = this.this$0.state;
            boolean var4 = true;
            if (var3 == 1) {
               return false;
            } else if (this.this$0.touchingScrollingChild) {
               return false;
            } else {
               if (this.this$0.state == 3 && this.this$0.activePointerId == var2) {
                  View var5;
                  if (this.this$0.nestedScrollingChildRef != null) {
                     var5 = this.this$0.nestedScrollingChildRef.get();
                  } else {
                     var5 = null;
                  }

                  if (var5 != null && var5.canScrollVertically(-1)) {
                     return false;
                  }
               }

               this.viewCapturedMillis = System.currentTimeMillis();
               if (this.this$0.viewRef == null || this.this$0.viewRef.get() != var1) {
                  var4 = false;
               }

               return var4;
            }
         }
      };
      this.peekHeightGestureInsetBuffer = var1.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.BottomSheetBehavior_Layout);
      this.shapeThemingEnabled = var4.hasValue(R.styleable.BottomSheetBehavior_Layout_shapeAppearance);
      boolean var3 = var4.hasValue(R.styleable.BottomSheetBehavior_Layout_backgroundTint);
      if (var3) {
         this.createMaterialShapeDrawable(
            var1, var2, var3, MaterialResources.getColorStateList(var1, var4, R.styleable.BottomSheetBehavior_Layout_backgroundTint)
         );
      } else {
         this.createMaterialShapeDrawable(var1, var2, var3);
      }

      this.createShapeValueAnimator();
      if (VERSION.SDK_INT >= 21) {
         this.elevation = var4.getDimension(R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0F);
      }

      if (var4.hasValue(R.styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
         this.setMaxWidth(var4.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
      }

      if (var4.hasValue(R.styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
         this.setMaxHeight(var4.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_android_maxHeight, -1));
      }

      TypedValue var5 = var4.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
      if (var5 != null && var5.data == -1) {
         this.setPeekHeight(var5.data);
      } else {
         this.setPeekHeight(var4.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
      }

      this.setHideable(var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
      this.setGestureInsetBottomIgnored(var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
      this.setFitToContents(var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
      this.setSkipCollapsed(var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
      this.setDraggable(var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
      this.setSaveFlags(var4.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
      this.setHalfExpandedRatio(var4.getFloat(R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5F));
      TypedValue var6 = var4.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
      if (var6 != null && var6.type == 16) {
         this.setExpandedOffset(var6.data);
      } else {
         this.setExpandedOffset(var4.getDimensionPixelOffset(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
      }

      this.paddingBottomSystemWindowInsets = var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
      this.paddingLeftSystemWindowInsets = var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
      this.paddingRightSystemWindowInsets = var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
      this.paddingTopSystemWindowInsets = var4.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
      var4.recycle();
      this.maximumVelocity = (float)ViewConfiguration.get(var1).getScaledMaximumFlingVelocity();
   }

   private int addAccessibilityActionForState(V var1, int var2, int var3) {
      return ViewCompat.addAccessibilityAction(var1, var1.getResources().getString(var2), this.createAccessibilityViewCommandForState(var3));
   }

   private void calculateCollapsedOffset() {
      int var1 = this.calculatePeekHeight();
      if (this.fitToContents) {
         this.collapsedOffset = Math.max(this.parentHeight - var1, this.fitToContentsOffset);
      } else {
         this.collapsedOffset = this.parentHeight - var1;
      }
   }

   private void calculateHalfExpandedOffset() {
      this.halfExpandedOffset = (int)((float)this.parentHeight * (1.0F - this.halfExpandedRatio));
   }

   private int calculatePeekHeight() {
      if (this.peekHeightAuto) {
         return Math.min(Math.max(this.peekHeightMin, this.parentHeight - this.parentWidth * 9 / 16), this.childHeight) + this.insetBottom;
      } else {
         if (!this.gestureInsetBottomIgnored && !this.paddingBottomSystemWindowInsets) {
            int var1 = this.gestureInsetBottom;
            if (var1 > 0) {
               return Math.max(this.peekHeight, var1 + this.peekHeightGestureInsetBuffer);
            }
         }

         return this.peekHeight + this.insetBottom;
      }
   }

   private AccessibilityViewCommand createAccessibilityViewCommandForState(int var1) {
      return new AccessibilityViewCommand(this, var1) {
         final BottomSheetBehavior this$0;
         final int val$state;

         {
            this.this$0 = var1;
            this.val$state = var2;
         }

         public boolean perform(View var1, CommandArguments var2) {
            this.this$0.setState(this.val$state);
            return true;
         }
      };
   }

   private void createMaterialShapeDrawable(Context var1, AttributeSet var2, boolean var3) {
      this.createMaterialShapeDrawable(var1, var2, var3, null);
   }

   private void createMaterialShapeDrawable(Context var1, AttributeSet var2, boolean var3, ColorStateList var4) {
      if (this.shapeThemingEnabled) {
         this.shapeAppearanceModelDefault = ShapeAppearanceModel.builder(var1, var2, R.attr.bottomSheetStyle, DEF_STYLE_RES).build();
         MaterialShapeDrawable var5 = new MaterialShapeDrawable(this.shapeAppearanceModelDefault);
         this.materialShapeDrawable = var5;
         var5.initializeElevationOverlay(var1);
         if (var3 && var4 != null) {
            this.materialShapeDrawable.setFillColor(var4);
         } else {
            TypedValue var6 = new TypedValue();
            var1.getTheme().resolveAttribute(16842801, var6, true);
            this.materialShapeDrawable.setTint(var6.data);
         }
      }
   }

   private void createShapeValueAnimator() {
      ValueAnimator var1 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      this.interpolatorAnimator = var1;
      var1.setDuration(500L);
      this.interpolatorAnimator.addUpdateListener(new AnimatorUpdateListener(this) {
         final BottomSheetBehavior this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            if (this.this$0.materialShapeDrawable != null) {
               this.this$0.materialShapeDrawable.setInterpolation(var2);
            }
         }
      });
   }

   public static <V extends View> BottomSheetBehavior<V> from(V var0) {
      LayoutParams var1 = var0.getLayoutParams();
      if (var1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) {
         Behavior var2 = ((androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams)var1).getBehavior();
         if (var2 instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior<V>)var2;
         } else {
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
         }
      } else {
         throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
      }
   }

   private int getChildMeasureSpec(int var1, int var2, int var3, int var4) {
      var2 = ViewGroup.getChildMeasureSpec(var1, var2, var4);
      if (var3 == -1) {
         return var2;
      } else {
         var1 = MeasureSpec.getMode(var2);
         var2 = MeasureSpec.getSize(var2);
         if (var1 != 1073741824) {
            if (var2 != 0) {
               var3 = Math.min(var2, var3);
            }

            return MeasureSpec.makeMeasureSpec(var3, Integer.MIN_VALUE);
         } else {
            return MeasureSpec.makeMeasureSpec(Math.min(var2, var3), 1073741824);
         }
      }
   }

   private float getYVelocity() {
      VelocityTracker var1 = this.velocityTracker;
      if (var1 == null) {
         return 0.0F;
      } else {
         var1.computeCurrentVelocity(1000, this.maximumVelocity);
         return this.velocityTracker.getYVelocity(this.activePointerId);
      }
   }

   private void replaceAccessibilityActionForState(V var1, AccessibilityActionCompat var2, int var3) {
      ViewCompat.replaceAccessibilityAction(var1, var2, null, this.createAccessibilityViewCommandForState(var3));
   }

   private void reset() {
      this.activePointerId = -1;
      VelocityTracker var1 = this.velocityTracker;
      if (var1 != null) {
         var1.recycle();
         this.velocityTracker = null;
      }
   }

   private void restoreOptionalState(BottomSheetBehavior.SavedState var1) {
      int var2 = this.saveFlags;
      if (var2 != 0) {
         if (var2 == -1 || (var2 & 1) == 1) {
            this.peekHeight = var1.peekHeight;
         }

         var2 = this.saveFlags;
         if (var2 == -1 || (var2 & 2) == 2) {
            this.fitToContents = var1.fitToContents;
         }

         var2 = this.saveFlags;
         if (var2 == -1 || (var2 & 4) == 4) {
            this.hideable = var1.hideable;
         }

         var2 = this.saveFlags;
         if (var2 == -1 || (var2 & 8) == 8) {
            this.skipCollapsed = var1.skipCollapsed;
         }
      }
   }

   private void setWindowInsetsListener(View var1) {
      boolean var2;
      if (VERSION.SDK_INT >= 29 && !this.isGestureInsetBottomIgnored() && !this.peekHeightAuto) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (this.paddingBottomSystemWindowInsets || this.paddingLeftSystemWindowInsets || this.paddingRightSystemWindowInsets || var2) {
         ViewUtils.doOnApplyWindowInsets(var1, new ViewUtils.OnApplyWindowInsetsListener(this, var2) {
            final BottomSheetBehavior this$0;
            final boolean val$shouldHandleGestureInsets;

            {
               this.this$0 = var1;
               this.val$shouldHandleGestureInsets = var2;
            }

            @Override
            public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2, ViewUtils.RelativePadding var3) {
               this.this$0.insetTop = var2.getSystemWindowInsetTop();
               boolean var7 = ViewUtils.isLayoutRtl(var1);
               int var4 = var1.getPaddingBottom();
               int var5 = var1.getPaddingLeft();
               int var6 = var1.getPaddingRight();
               if (this.this$0.paddingBottomSystemWindowInsets) {
                  this.this$0.insetBottom = var2.getSystemWindowInsetBottom();
                  var4 = var3.bottom + this.this$0.insetBottom;
               }

               if (this.this$0.paddingLeftSystemWindowInsets) {
                  if (var7) {
                     var5 = var3.end;
                  } else {
                     var5 = var3.start;
                  }

                  var5 += var2.getSystemWindowInsetLeft();
               }

               if (this.this$0.paddingRightSystemWindowInsets) {
                  if (var7) {
                     var6 = var3.start;
                  } else {
                     var6 = var3.end;
                  }

                  var6 += var2.getSystemWindowInsetRight();
               }

               var1.setPadding(var5, var1.getPaddingTop(), var6, var4);
               if (this.val$shouldHandleGestureInsets) {
                  this.this$0.gestureInsetBottom = var2.getMandatorySystemGestureInsets().bottom;
               }

               if (this.this$0.paddingBottomSystemWindowInsets || this.val$shouldHandleGestureInsets) {
                  this.this$0.updatePeekHeight(false);
               }

               return var2;
            }
         });
      }
   }

   private void settleToStatePendingLayout(int var1) {
      View var3 = this.viewRef.get();
      if (var3 != null) {
         ViewParent var2 = var3.getParent();
         if (var2 != null && var2.isLayoutRequested() && ViewCompat.isAttachedToWindow(var3)) {
            var3.post(new Runnable(this, var3, var1) {
               final BottomSheetBehavior this$0;
               final View val$child;
               final int val$finalState;

               {
                  this.this$0 = var1;
                  this.val$child = var2;
                  this.val$finalState = var3;
               }

               @Override
               public void run() {
                  this.this$0.settleToState(this.val$child, this.val$finalState);
               }
            });
         } else {
            this.settleToState(var3, var1);
         }
      }
   }

   private boolean shouldHandleDraggingWithHelper() {
      ViewDragHelper var3 = this.viewDragHelper;
      boolean var2 = true;
      if (var3 != null) {
         if (this.draggable) {
            return var2;
         }

         if (this.state == 1) {
            return var2;
         }
      }

      return false;
   }

   private void updateAccessibilityActions() {
      WeakReference var4 = this.viewRef;
      if (var4 != null) {
         View var6 = (View)var4.get();
         if (var6 != null) {
            ViewCompat.removeAccessibilityAction(var6, 524288);
            ViewCompat.removeAccessibilityAction(var6, 262144);
            ViewCompat.removeAccessibilityAction(var6, 1048576);
            int var1 = this.expandHalfwayActionId;
            if (var1 != -1) {
               ViewCompat.removeAccessibilityAction(var6, var1);
            }

            boolean var3 = this.fitToContents;
            byte var5 = 6;
            if (!var3 && this.state != 6) {
               this.expandHalfwayActionId = this.addAccessibilityActionForState((V)var6, R.string.bottomsheet_action_expand_halfway, 6);
            }

            if (this.hideable && this.state != 5) {
               this.replaceAccessibilityActionForState((V)var6, AccessibilityActionCompat.ACTION_DISMISS, 5);
            }

            int var2 = this.state;
            if (var2 != 3) {
               if (var2 != 4) {
                  if (var2 == 6) {
                     this.replaceAccessibilityActionForState((V)var6, AccessibilityActionCompat.ACTION_COLLAPSE, 4);
                     this.replaceAccessibilityActionForState((V)var6, AccessibilityActionCompat.ACTION_EXPAND, 3);
                  }
               } else {
                  if (this.fitToContents) {
                     var5 = 3;
                  }

                  this.replaceAccessibilityActionForState((V)var6, AccessibilityActionCompat.ACTION_EXPAND, var5);
               }
            } else {
               if (this.fitToContents) {
                  var5 = 4;
               }

               this.replaceAccessibilityActionForState((V)var6, AccessibilityActionCompat.ACTION_COLLAPSE, var5);
            }
         }
      }
   }

   private void updateDrawableForTargetState(int var1) {
      if (var1 != 2) {
         boolean var3;
         if (var1 == 3) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (this.isShapeExpanded != var3) {
            this.isShapeExpanded = var3;
            if (this.materialShapeDrawable != null) {
               ValueAnimator var4 = this.interpolatorAnimator;
               if (var4 != null) {
                  if (var4.isRunning()) {
                     this.interpolatorAnimator.reverse();
                  } else {
                     float var2;
                     if (var3) {
                        var2 = 0.0F;
                     } else {
                        var2 = 1.0F;
                     }

                     this.interpolatorAnimator.setFloatValues(new float[]{1.0F - var2, var2});
                     this.interpolatorAnimator.start();
                  }
               }
            }
         }
      }
   }

   private void updateImportantForAccessibility(boolean var1) {
      WeakReference var4 = this.viewRef;
      if (var4 != null) {
         ViewParent var7 = ((View)var4.get()).getParent();
         if (var7 instanceof CoordinatorLayout) {
            CoordinatorLayout var8 = (CoordinatorLayout)var7;
            int var3 = var8.getChildCount();
            if (VERSION.SDK_INT >= 16 && var1) {
               if (this.importantForAccessibilityMap != null) {
                  return;
               }

               this.importantForAccessibilityMap = new HashMap<>(var3);
            }

            for (int var2 = 0; var2 < var3; var2++) {
               View var5 = var8.getChildAt(var2);
               if (var5 != this.viewRef.get()) {
                  if (var1) {
                     if (VERSION.SDK_INT >= 16) {
                        this.importantForAccessibilityMap.put(var5, var5.getImportantForAccessibility());
                     }

                     if (this.updateImportantForAccessibilityOnSiblings) {
                        ViewCompat.setImportantForAccessibility(var5, 4);
                     }
                  } else if (this.updateImportantForAccessibilityOnSiblings) {
                     Map var6 = this.importantForAccessibilityMap;
                     if (var6 != null && var6.containsKey(var5)) {
                        ViewCompat.setImportantForAccessibility(var5, this.importantForAccessibilityMap.get(var5));
                     }
                  }
               }
            }

            if (!var1) {
               this.importantForAccessibilityMap = null;
            } else if (this.updateImportantForAccessibilityOnSiblings) {
               this.viewRef.get().sendAccessibilityEvent(8);
            }
         }
      }
   }

   private void updatePeekHeight(boolean var1) {
      if (this.viewRef != null) {
         this.calculateCollapsedOffset();
         if (this.state == 4) {
            View var2 = this.viewRef.get();
            if (var2 != null) {
               if (var1) {
                  this.settleToStatePendingLayout(this.state);
               } else {
                  var2.requestLayout();
               }
            }
         }
      }
   }

   public void addBottomSheetCallback(BottomSheetBehavior.BottomSheetCallback var1) {
      if (!this.callbacks.contains(var1)) {
         this.callbacks.add(var1);
      }
   }

   public void disableShapeAnimations() {
      this.interpolatorAnimator = null;
   }

   void dispatchOnSlide(int var1) {
      View var5 = this.viewRef.get();
      if (var5 != null && !this.callbacks.isEmpty()) {
         int var4 = this.collapsedOffset;
         float var2;
         float var3;
         if (var1 <= var4 && var4 != this.getExpandedOffset()) {
            var4 = this.collapsedOffset;
            var2 = (float)(var4 - var1);
            var3 = (float)(var4 - this.getExpandedOffset());
         } else {
            var4 = this.collapsedOffset;
            var2 = (float)(var4 - var1);
            var3 = (float)(this.parentHeight - var4);
         }

         var2 /= var3;

         for (int var6 = 0; var6 < this.callbacks.size(); var6++) {
            this.callbacks.get(var6).onSlide(var5, var2);
         }
      }
   }

   View findScrollingChild(View var1) {
      if (ViewCompat.isNestedScrollingEnabled(var1)) {
         return var1;
      } else {
         if (var1 instanceof ViewGroup) {
            ViewGroup var4 = (ViewGroup)var1;
            int var2 = 0;

            for (int var3 = var4.getChildCount(); var2 < var3; var2++) {
               var1 = this.findScrollingChild(var4.getChildAt(var2));
               if (var1 != null) {
                  return var1;
               }
            }
         }

         return null;
      }
   }

   public int getExpandedOffset() {
      int var1;
      if (this.fitToContents) {
         var1 = this.fitToContentsOffset;
      } else {
         int var2 = this.expandedOffset;
         if (this.paddingTopSystemWindowInsets) {
            var1 = 0;
         } else {
            var1 = this.insetTop;
         }

         var1 = Math.max(var2, var1);
      }

      return var1;
   }

   public float getHalfExpandedRatio() {
      return this.halfExpandedRatio;
   }

   public int getLastStableState() {
      return this.lastStableState;
   }

   MaterialShapeDrawable getMaterialShapeDrawable() {
      return this.materialShapeDrawable;
   }

   public int getMaxHeight() {
      return this.maxHeight;
   }

   public int getMaxWidth() {
      return this.maxWidth;
   }

   public int getPeekHeight() {
      int var1;
      if (this.peekHeightAuto) {
         var1 = -1;
      } else {
         var1 = this.peekHeight;
      }

      return var1;
   }

   int getPeekHeightMin() {
      return this.peekHeightMin;
   }

   public int getSaveFlags() {
      return this.saveFlags;
   }

   public boolean getSkipCollapsed() {
      return this.skipCollapsed;
   }

   public int getState() {
      return this.state;
   }

   public boolean isDraggable() {
      return this.draggable;
   }

   public boolean isFitToContents() {
      return this.fitToContents;
   }

   public boolean isGestureInsetBottomIgnored() {
      return this.gestureInsetBottomIgnored;
   }

   public boolean isHideable() {
      return this.hideable;
   }

   public boolean isNestedScrollingCheckEnabled() {
      return true;
   }

   public void onAttachedToLayoutParams(androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams var1) {
      super.onAttachedToLayoutParams(var1);
      this.viewRef = null;
      this.viewDragHelper = null;
   }

   public void onDetachedFromLayoutParams() {
      super.onDetachedFromLayoutParams();
      this.viewRef = null;
      this.viewDragHelper = null;
   }

   public boolean onInterceptTouchEvent(CoordinatorLayout var1, V var2, MotionEvent var3) {
      boolean var6 = var2.isShown();
      boolean var7 = false;
      if (var6 && this.draggable) {
         int var5 = var3.getActionMasked();
         if (var5 == 0) {
            this.reset();
         }

         if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
         }

         this.velocityTracker.addMovement(var3);
         Object var9 = null;
         if (var5 != 0) {
            if (var5 == 1 || var5 == 3) {
               this.touchingScrollingChild = false;
               this.activePointerId = -1;
               if (this.ignoreEvents) {
                  this.ignoreEvents = false;
                  return false;
               }
            }
         } else {
            int var4 = (int)var3.getX();
            this.initialY = (int)var3.getY();
            if (this.state != 2) {
               WeakReference var8 = this.nestedScrollingChildRef;
               View var14;
               if (var8 != null) {
                  var14 = (View)var8.get();
               } else {
                  var14 = null;
               }

               if (var14 != null && var1.isPointInChildBounds(var14, var4, this.initialY)) {
                  this.activePointerId = var3.getPointerId(var3.getActionIndex());
                  this.touchingScrollingChild = true;
               }
            }

            if (this.activePointerId == -1 && !var1.isPointInChildBounds(var2, var4, this.initialY)) {
               var6 = true;
            } else {
               var6 = false;
            }

            this.ignoreEvents = var6;
         }

         if (!this.ignoreEvents) {
            ViewDragHelper var10 = this.viewDragHelper;
            if (var10 != null && var10.shouldInterceptTouchEvent(var3)) {
               return true;
            }
         }

         WeakReference var15 = this.nestedScrollingChildRef;
         var2 = (View)var9;
         if (var15 != null) {
            var2 = (View)var15.get();
         }

         var6 = var7;
         if (var5 == 2) {
            var6 = var7;
            if (var2 != null) {
               var6 = var7;
               if (!this.ignoreEvents) {
                  var6 = var7;
                  if (this.state != 1) {
                     var6 = var7;
                     if (!var1.isPointInChildBounds(var2, (int)var3.getX(), (int)var3.getY())) {
                        var6 = var7;
                        if (this.viewDragHelper != null) {
                           var6 = var7;
                           if (Math.abs((float)this.initialY - var3.getY()) > (float)this.viewDragHelper.getTouchSlop()) {
                              var6 = true;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var6;
      } else {
         this.ignoreEvents = true;
         return false;
      }
   }

   public boolean onLayoutChild(CoordinatorLayout var1, V var2, int var3) {
      if (ViewCompat.getFitsSystemWindows(var1) && !ViewCompat.getFitsSystemWindows(var2)) {
         var2.setFitsSystemWindows(true);
      }

      if (this.viewRef == null) {
         this.peekHeightMin = var1.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
         this.setWindowInsetsListener(var2);
         this.viewRef = new WeakReference<>((V)var2);
         if (this.shapeThemingEnabled) {
            MaterialShapeDrawable var10 = this.materialShapeDrawable;
            if (var10 != null) {
               ViewCompat.setBackground(var2, var10);
            }
         }

         MaterialShapeDrawable var14 = this.materialShapeDrawable;
         if (var14 != null) {
            float var5 = this.elevation;
            float var4 = var5;
            if (var5 == -1.0F) {
               var4 = ViewCompat.getElevation(var2);
            }

            var14.setElevation(var4);
            boolean var9;
            if (this.state == 3) {
               var9 = true;
            } else {
               var9 = false;
            }

            this.isShapeExpanded = var9;
            var14 = this.materialShapeDrawable;
            if (var9) {
               var4 = 0.0F;
            } else {
               var4 = 1.0F;
            }

            var14.setInterpolation(var4);
         }

         this.updateAccessibilityActions();
         if (ViewCompat.getImportantForAccessibility(var2) == 0) {
            ViewCompat.setImportantForAccessibility(var2, 1);
         }
      }

      if (this.viewDragHelper == null) {
         this.viewDragHelper = ViewDragHelper.create(var1, this.dragCallback);
      }

      int var6 = var2.getTop();
      var1.onLayoutChild(var2, var3);
      this.parentWidth = var1.getWidth();
      this.parentHeight = var1.getHeight();
      int var8 = var2.getHeight();
      this.childHeight = var8;
      var3 = this.parentHeight;
      int var7 = this.insetTop;
      if (var3 - var8 < var7) {
         if (this.paddingTopSystemWindowInsets) {
            this.childHeight = var3;
         } else {
            this.childHeight = var3 - var7;
         }
      }

      this.fitToContentsOffset = Math.max(0, var3 - this.childHeight);
      this.calculateHalfExpandedOffset();
      this.calculateCollapsedOffset();
      var3 = this.state;
      if (var3 == 3) {
         ViewCompat.offsetTopAndBottom(var2, this.getExpandedOffset());
      } else if (var3 == 6) {
         ViewCompat.offsetTopAndBottom(var2, this.halfExpandedOffset);
      } else if (this.hideable && var3 == 5) {
         ViewCompat.offsetTopAndBottom(var2, this.parentHeight);
      } else if (var3 == 4) {
         ViewCompat.offsetTopAndBottom(var2, this.collapsedOffset);
      } else if (var3 == 1 || var3 == 2) {
         ViewCompat.offsetTopAndBottom(var2, var6 - var2.getTop());
      }

      this.nestedScrollingChildRef = new WeakReference<>(this.findScrollingChild(var2));
      return true;
   }

   public boolean onMeasureChild(CoordinatorLayout var1, V var2, int var3, int var4, int var5, int var6) {
      MarginLayoutParams var7 = (MarginLayoutParams)var2.getLayoutParams();
      var2.measure(
         this.getChildMeasureSpec(var3, var1.getPaddingLeft() + var1.getPaddingRight() + var7.leftMargin + var7.rightMargin + var4, this.maxWidth, var7.width),
         this.getChildMeasureSpec(var5, var1.getPaddingTop() + var1.getPaddingBottom() + var7.topMargin + var7.bottomMargin + var6, this.maxHeight, var7.height)
      );
      return true;
   }

   public boolean onNestedPreFling(CoordinatorLayout var1, V var2, View var3, float var4, float var5) {
      boolean var8 = this.isNestedScrollingCheckEnabled();
      boolean var7 = false;
      boolean var6 = var7;
      if (var8) {
         WeakReference var9 = this.nestedScrollingChildRef;
         var6 = var7;
         if (var9 != null) {
            var6 = var7;
            if (var3 == var9.get()) {
               if (this.state == 3 && !super.onNestedPreFling(var1, var2, var3, var4, var5)) {
                  return var7;
               }

               var6 = true;
            }
         }
      }

      return var6;
   }

   public void onNestedPreScroll(CoordinatorLayout var1, V var2, View var3, int var4, int var5, int[] var6, int var7) {
      if (var7 != 1) {
         WeakReference var9 = this.nestedScrollingChildRef;
         View var10;
         if (var9 != null) {
            var10 = (View)var9.get();
         } else {
            var10 = null;
         }

         if (!this.isNestedScrollingCheckEnabled() || var3 == var10) {
            var4 = var2.getTop();
            int var8 = var4 - var5;
            if (var5 > 0) {
               if (var8 < this.getExpandedOffset()) {
                  var6[1] = var4 - this.getExpandedOffset();
                  ViewCompat.offsetTopAndBottom(var2, -var6[1]);
                  this.setStateInternal(3);
               } else {
                  if (!this.draggable) {
                     return;
                  }

                  var6[1] = var5;
                  ViewCompat.offsetTopAndBottom(var2, -var5);
                  this.setStateInternal(1);
               }
            } else if (var5 < 0 && !var3.canScrollVertically(-1)) {
               var7 = this.collapsedOffset;
               if (var8 > var7 && !this.hideable) {
                  var6[1] = var4 - var7;
                  ViewCompat.offsetTopAndBottom(var2, -var6[1]);
                  this.setStateInternal(4);
               } else {
                  if (!this.draggable) {
                     return;
                  }

                  var6[1] = var5;
                  ViewCompat.offsetTopAndBottom(var2, -var5);
                  this.setStateInternal(1);
               }
            }

            this.dispatchOnSlide(var2.getTop());
            this.lastNestedScrollDy = var5;
            this.nestedScrolled = true;
         }
      }
   }

   public void onNestedScroll(CoordinatorLayout var1, V var2, View var3, int var4, int var5, int var6, int var7, int var8, int[] var9) {
   }

   public void onRestoreInstanceState(CoordinatorLayout var1, V var2, Parcelable var3) {
      BottomSheetBehavior.SavedState var5 = (BottomSheetBehavior.SavedState)var3;
      super.onRestoreInstanceState(var1, var2, var5.getSuperState());
      this.restoreOptionalState(var5);
      if (var5.state != 1 && var5.state != 2) {
         int var4 = var5.state;
         this.state = var4;
         this.lastStableState = var4;
      } else {
         this.state = 4;
         this.lastStableState = 4;
      }
   }

   public Parcelable onSaveInstanceState(CoordinatorLayout var1, V var2) {
      return new BottomSheetBehavior.SavedState(super.onSaveInstanceState(var1, var2), this);
   }

   public boolean onStartNestedScroll(CoordinatorLayout var1, V var2, View var3, View var4, int var5, int var6) {
      boolean var7 = false;
      this.lastNestedScrollDy = 0;
      this.nestedScrolled = false;
      if ((var5 & 2) != 0) {
         var7 = true;
      }

      return var7;
   }

   public void onStopNestedScroll(CoordinatorLayout var1, V var2, View var3, int var4) {
      var4 = var2.getTop();
      int var6 = this.getExpandedOffset();
      byte var5 = 3;
      if (var4 == var6) {
         this.setStateInternal(3);
      } else {
         if (this.isNestedScrollingCheckEnabled()) {
            WeakReference var7 = this.nestedScrollingChildRef;
            if (var7 == null || var3 != var7.get() || !this.nestedScrolled) {
               return;
            }
         }

         label69: {
            label68: {
               if (this.lastNestedScrollDy > 0) {
                  if (this.fitToContents) {
                     var4 = this.fitToContentsOffset;
                     break label69;
                  }

                  var6 = var2.getTop();
                  var4 = this.halfExpandedOffset;
                  if (var6 <= var4) {
                     var4 = this.getExpandedOffset();
                     break label69;
                  }
               } else {
                  if (this.hideable && this.shouldHide(var2, this.getYVelocity())) {
                     var4 = this.parentHeight;
                     var5 = 5;
                     break label69;
                  }

                  if (this.lastNestedScrollDy == 0) {
                     var6 = var2.getTop();
                     if (this.fitToContents) {
                        if (Math.abs(var6 - this.fitToContentsOffset) < Math.abs(var6 - this.collapsedOffset)) {
                           var4 = this.fitToContentsOffset;
                           break label69;
                        }

                        var4 = this.collapsedOffset;
                        break label68;
                     }

                     var4 = this.halfExpandedOffset;
                     if (var6 < var4) {
                        if (var6 < Math.abs(var6 - this.collapsedOffset)) {
                           var4 = this.getExpandedOffset();
                           break label69;
                        }

                        if (this.shouldSkipHalfExpandedStateWhenDragging()) {
                           var4 = this.collapsedOffset;
                           break label68;
                        }

                        var4 = this.halfExpandedOffset;
                     } else {
                        if (Math.abs(var6 - var4) >= Math.abs(var6 - this.collapsedOffset)) {
                           var4 = this.collapsedOffset;
                           break label68;
                        }

                        var4 = this.halfExpandedOffset;
                     }
                  } else {
                     if (this.fitToContents) {
                        var4 = this.collapsedOffset;
                        break label68;
                     }

                     var4 = var2.getTop();
                     if (Math.abs(var4 - this.halfExpandedOffset) >= Math.abs(var4 - this.collapsedOffset)) {
                        var4 = this.collapsedOffset;
                        break label68;
                     }

                     var4 = this.halfExpandedOffset;
                  }
               }

               var5 = 6;
               break label69;
            }

            var5 = 4;
         }

         this.startSettlingAnimation(var2, var5, var4, false);
         this.nestedScrolled = false;
      }
   }

   public boolean onTouchEvent(CoordinatorLayout var1, V var2, MotionEvent var3) {
      if (!var2.isShown()) {
         return false;
      } else {
         int var4 = var3.getActionMasked();
         if (this.state == 1 && var4 == 0) {
            return true;
         } else {
            if (this.shouldHandleDraggingWithHelper()) {
               this.viewDragHelper.processTouchEvent(var3);
            }

            if (var4 == 0) {
               this.reset();
            }

            if (this.velocityTracker == null) {
               this.velocityTracker = VelocityTracker.obtain();
            }

            this.velocityTracker.addMovement(var3);
            if (this.shouldHandleDraggingWithHelper()
               && var4 == 2
               && !this.ignoreEvents
               && Math.abs((float)this.initialY - var3.getY()) > (float)this.viewDragHelper.getTouchSlop()) {
               this.viewDragHelper.captureChildView(var2, var3.getPointerId(var3.getActionIndex()));
            }

            return this.ignoreEvents ^ true;
         }
      }
   }

   public void removeBottomSheetCallback(BottomSheetBehavior.BottomSheetCallback var1) {
      this.callbacks.remove(var1);
   }

   @Deprecated
   public void setBottomSheetCallback(BottomSheetBehavior.BottomSheetCallback var1) {
      Log.w(
         "BottomSheetBehavior",
         "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks."
      );
      this.callbacks.clear();
      if (var1 != null) {
         this.callbacks.add(var1);
      }
   }

   public void setDraggable(boolean var1) {
      this.draggable = var1;
   }

   public void setExpandedOffset(int var1) {
      if (var1 >= 0) {
         this.expandedOffset = var1;
      } else {
         throw new IllegalArgumentException("offset must be greater than or equal to 0");
      }
   }

   public void setFitToContents(boolean var1) {
      if (this.fitToContents != var1) {
         this.fitToContents = var1;
         if (this.viewRef != null) {
            this.calculateCollapsedOffset();
         }

         int var2;
         if (this.fitToContents && this.state == 6) {
            var2 = 3;
         } else {
            var2 = this.state;
         }

         this.setStateInternal(var2);
         this.updateAccessibilityActions();
      }
   }

   public void setGestureInsetBottomIgnored(boolean var1) {
      this.gestureInsetBottomIgnored = var1;
   }

   public void setHalfExpandedRatio(float var1) {
      if (!(var1 <= 0.0F) && !(var1 >= 1.0F)) {
         this.halfExpandedRatio = var1;
         if (this.viewRef != null) {
            this.calculateHalfExpandedOffset();
         }
      } else {
         throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
      }
   }

   public void setHideable(boolean var1) {
      if (this.hideable != var1) {
         this.hideable = var1;
         if (!var1 && this.state == 5) {
            this.setState(4);
         }

         this.updateAccessibilityActions();
      }
   }

   public void setHideableInternal(boolean var1) {
      this.hideable = var1;
   }

   public void setMaxHeight(int var1) {
      this.maxHeight = var1;
   }

   public void setMaxWidth(int var1) {
      this.maxWidth = var1;
   }

   public void setPeekHeight(int var1) {
      this.setPeekHeight(var1, false);
   }

   public final void setPeekHeight(int var1, boolean var2) {
      label30: {
         boolean var3 = true;
         if (var1 == -1) {
            if (!this.peekHeightAuto) {
               this.peekHeightAuto = true;
               var4 = var3;
               break label30;
            }
         } else if (this.peekHeightAuto || this.peekHeight != var1) {
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, var1);
            var4 = var3;
            break label30;
         }

         var4 = false;
      }

      if (var4) {
         this.updatePeekHeight(var2);
      }
   }

   public void setSaveFlags(int var1) {
      this.saveFlags = var1;
   }

   public void setSkipCollapsed(boolean var1) {
      this.skipCollapsed = var1;
   }

   public void setState(int var1) {
      if (var1 != this.state) {
         if (this.viewRef != null) {
            this.settleToStatePendingLayout(var1);
         } else {
            if (var1 == 4 || var1 == 3 || var1 == 6 || this.hideable && var1 == 5) {
               this.state = var1;
               this.lastStableState = var1;
            }
         }
      }
   }

   void setStateInternal(int var1) {
      if (this.state != var1) {
         this.state = var1;
         if (var1 == 4 || var1 == 3 || var1 == 6 || this.hideable && var1 == 5) {
            this.lastStableState = var1;
         }

         WeakReference var3 = this.viewRef;
         if (var3 != null) {
            View var4 = (View)var3.get();
            if (var4 != null) {
               int var2 = 0;
               if (var1 == 3) {
                  this.updateImportantForAccessibility(true);
               } else if (var1 == 6 || var1 == 5 || var1 == 4) {
                  this.updateImportantForAccessibility(false);
               }

               this.updateDrawableForTargetState(var1);

               while (var2 < this.callbacks.size()) {
                  this.callbacks.get(var2).onStateChanged(var4, var1);
                  var2++;
               }

               this.updateAccessibilityActions();
            }
         }
      }
   }

   public void setUpdateImportantForAccessibilityOnSiblings(boolean var1) {
      this.updateImportantForAccessibilityOnSiblings = var1;
   }

   void settleToState(View var1, int var2) {
      int var3;
      if (var2 == 4) {
         var3 = this.collapsedOffset;
      } else {
         label28:
         if (var2 == 6) {
            int var4 = this.halfExpandedOffset;
            if (this.fitToContents) {
               var3 = this.fitToContentsOffset;
               if (var4 <= var3) {
                  var2 = 3;
                  break label28;
               }
            }

            var3 = var4;
         } else if (var2 == 3) {
            var3 = this.getExpandedOffset();
         } else {
            if (!this.hideable || var2 != 5) {
               Log.w("BottomSheetBehavior", "The bottom sheet may be in an invalid state. Ensure `hideable` is true when using `STATE_HIDDEN`.");
               return;
            }

            var3 = this.parentHeight;
         }
      }

      this.startSettlingAnimation(var1, var2, var3, false);
   }

   public boolean shouldExpandOnUpwardDrag(long var1, float var3) {
      return false;
   }

   boolean shouldHide(View var1, float var2) {
      boolean var5 = this.skipCollapsed;
      boolean var4 = true;
      if (var5) {
         return true;
      } else if (var1.getTop() < this.collapsedOffset) {
         return false;
      } else {
         int var3 = this.calculatePeekHeight();
         if (!(Math.abs((float)var1.getTop() + var2 * 0.1F - (float)this.collapsedOffset) / (float)var3 > 0.5F)) {
            var4 = false;
         }

         return var4;
      }
   }

   public boolean shouldSkipHalfExpandedStateWhenDragging() {
      return false;
   }

   public boolean shouldSkipSmoothAnimation() {
      return true;
   }

   void startSettlingAnimation(View var1, int var2, int var3, boolean var4) {
      ViewDragHelper var5 = this.viewDragHelper;
      boolean var6;
      if (var5 == null || (var4 ? !var5.settleCapturedViewAt(var1.getLeft(), var3) : !var5.smoothSlideViewTo(var1, var1.getLeft(), var3))) {
         var6 = false;
      } else {
         var6 = true;
      }

      if (var6) {
         this.setStateInternal(2);
         this.updateDrawableForTargetState(var2);
         if (this.settleRunnable == null) {
            this.settleRunnable = new BottomSheetBehavior.SettleRunnable(this, var1, var2);
         }

         if (!this.settleRunnable.isPosted) {
            this.settleRunnable.targetState = var2;
            ViewCompat.postOnAnimation(var1, this.settleRunnable);
            this.settleRunnable.isPosted = true;
         } else {
            this.settleRunnable.targetState = var2;
         }
      } else {
         this.setStateInternal(var2);
      }
   }

   public abstract static class BottomSheetCallback {
      public abstract void onSlide(View var1, float var2);

      public abstract void onStateChanged(View var1, int var2);
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface SaveFlags {
   }

   protected static class SavedState extends AbsSavedState {
      public static final Creator<BottomSheetBehavior.SavedState> CREATOR = new ClassLoaderCreator<BottomSheetBehavior.SavedState>() {
         public BottomSheetBehavior.SavedState createFromParcel(Parcel var1) {
            return new BottomSheetBehavior.SavedState(var1, null);
         }

         public BottomSheetBehavior.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new BottomSheetBehavior.SavedState(var1, var2);
         }

         public BottomSheetBehavior.SavedState[] newArray(int var1) {
            return new BottomSheetBehavior.SavedState[var1];
         }
      };
      boolean fitToContents;
      boolean hideable;
      int peekHeight;
      boolean skipCollapsed;
      final int state;

      public SavedState(Parcel var1) {
         this(var1, null);
      }

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.state = var1.readInt();
         this.peekHeight = var1.readInt();
         int var3 = var1.readInt();
         boolean var5 = false;
         boolean var4;
         if (var3 == 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.fitToContents = var4;
         if (var1.readInt() == 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.hideable = var4;
         var4 = var5;
         if (var1.readInt() == 1) {
            var4 = true;
         }

         this.skipCollapsed = var4;
      }

      @Deprecated
      public SavedState(Parcelable var1, int var2) {
         super(var1);
         this.state = var2;
      }

      public SavedState(Parcelable var1, BottomSheetBehavior<?> var2) {
         super(var1);
         this.state = var2.state;
         this.peekHeight = var2.peekHeight;
         this.fitToContents = var2.fitToContents;
         this.hideable = var2.hideable;
         this.skipCollapsed = var2.skipCollapsed;
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.state);
         var1.writeInt(this.peekHeight);
         var1.writeInt(this.fitToContents);
         var1.writeInt(this.hideable);
         var1.writeInt(this.skipCollapsed);
      }
   }

   private class SettleRunnable implements Runnable {
      private boolean isPosted;
      int targetState;
      final BottomSheetBehavior this$0;
      private final View view;

      SettleRunnable(BottomSheetBehavior var1, View var2, int var3) {
         this.this$0 = var1;
         this.view = var2;
         this.targetState = var3;
      }

      @Override
      public void run() {
         if (this.this$0.viewDragHelper != null && this.this$0.viewDragHelper.continueSettling(true)) {
            ViewCompat.postOnAnimation(this.view, this);
         } else {
            this.this$0.setStateInternal(this.targetState);
         }

         this.isPosted = false;
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface State {
   }
}
