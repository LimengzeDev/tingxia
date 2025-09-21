package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.shape.MaterialShapeDrawable;

public class BottomSheetDialog extends AppCompatDialog {
   private BottomSheetBehavior<FrameLayout> behavior;
   private FrameLayout bottomSheet;
   private BottomSheetBehavior.BottomSheetCallback bottomSheetCallback;
   boolean cancelable = true;
   private boolean canceledOnTouchOutside = true;
   private boolean canceledOnTouchOutsideSet;
   private FrameLayout container;
   private CoordinatorLayout coordinator;
   boolean dismissWithAnimation;
   private BottomSheetBehavior.BottomSheetCallback edgeToEdgeCallback;
   private boolean edgeToEdgeEnabled;

   public BottomSheetDialog(Context var1) {
      this(var1, 0);
      this.edgeToEdgeEnabled = this.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
   }

   public BottomSheetDialog(Context var1, int var2) {
      super(var1, getThemeResId(var1, var2));
      this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback(this) {
         final BottomSheetDialog this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onSlide(View var1, float var2) {
         }

         @Override
         public void onStateChanged(View var1, int var2) {
            if (var2 == 5) {
               this.this$0.cancel();
            }
         }
      };
      this.supportRequestWindowFeature(1);
      this.edgeToEdgeEnabled = this.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
   }

   protected BottomSheetDialog(Context var1, boolean var2, OnCancelListener var3) {
      super(var1, var2, var3);
      this.bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback(this) {
         final BottomSheetDialog this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onSlide(View var1, float var2) {
         }

         @Override
         public void onStateChanged(View var1, int var2) {
            if (var2 == 5) {
               this.this$0.cancel();
            }
         }
      };
      this.supportRequestWindowFeature(1);
      this.cancelable = var2;
      this.edgeToEdgeEnabled = this.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
   }

   private FrameLayout ensureContainerAndBehavior() {
      if (this.container == null) {
         FrameLayout var1 = (FrameLayout)View.inflate(this.getContext(), R.layout.design_bottom_sheet_dialog, null);
         this.container = var1;
         this.coordinator = (CoordinatorLayout)var1.findViewById(R.id.coordinator);
         var1 = (FrameLayout)this.container.findViewById(R.id.design_bottom_sheet);
         this.bottomSheet = var1;
         BottomSheetBehavior var3 = BottomSheetBehavior.from(var1);
         this.behavior = var3;
         var3.addBottomSheetCallback(this.bottomSheetCallback);
         this.behavior.setHideable(this.cancelable);
      }

      return this.container;
   }

   private static int getThemeResId(Context var0, int var1) {
      int var2 = var1;
      if (var1 == 0) {
         TypedValue var3 = new TypedValue();
         if (var0.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, var3, true)) {
            var2 = var3.resourceId;
         } else {
            var2 = R.style.Theme_Design_Light_BottomSheetDialog;
         }
      }

      return var2;
   }

   public static void setLightStatusBar(View var0, boolean var1) {
      if (VERSION.SDK_INT >= 23) {
         int var2 = var0.getSystemUiVisibility();
         if (var1) {
            var2 |= 8192;
         } else {
            var2 &= -8193;
         }

         var0.setSystemUiVisibility(var2);
      }
   }

   private View wrapInBottomSheet(int var1, View var2, LayoutParams var3) {
      this.ensureContainerAndBehavior();
      CoordinatorLayout var5 = (CoordinatorLayout)this.container.findViewById(R.id.coordinator);
      View var4 = var2;
      if (var1 != 0) {
         var4 = var2;
         if (var2 == null) {
            var4 = this.getLayoutInflater().inflate(var1, var5, false);
         }
      }

      if (this.edgeToEdgeEnabled) {
         ViewCompat.setOnApplyWindowInsetsListener(this.bottomSheet, new OnApplyWindowInsetsListener(this) {
            final BottomSheetDialog this$0;

            {
               this.this$0 = var1;
            }

            public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2) {
               if (this.this$0.edgeToEdgeCallback != null) {
                  this.this$0.behavior.removeBottomSheetCallback(this.this$0.edgeToEdgeCallback);
               }

               if (var2 != null) {
                  BottomSheetDialog var3 = this.this$0;
                  var3.edgeToEdgeCallback = new BottomSheetDialog.EdgeToEdgeCallback(var3.bottomSheet, var2);
                  this.this$0.behavior.addBottomSheetCallback(this.this$0.edgeToEdgeCallback);
               }

               return var2;
            }
         });
      }

      this.bottomSheet.removeAllViews();
      if (var3 == null) {
         this.bottomSheet.addView(var4);
      } else {
         this.bottomSheet.addView(var4, var3);
      }

      var5.findViewById(R.id.touch_outside).setOnClickListener(new OnClickListener(this) {
         final BottomSheetDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.cancelable && this.this$0.isShowing() && this.this$0.shouldWindowCloseOnTouchOutside()) {
               this.this$0.cancel();
            }
         }
      });
      ViewCompat.setAccessibilityDelegate(this.bottomSheet, new AccessibilityDelegateCompat(this) {
         final BottomSheetDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            if (this.this$0.cancelable) {
               var2.addAction(1048576);
               var2.setDismissable(true);
            } else {
               var2.setDismissable(false);
            }
         }

         public boolean performAccessibilityAction(View var1, int var2, Bundle var3) {
            if (var2 == 1048576 && this.this$0.cancelable) {
               this.this$0.cancel();
               return true;
            } else {
               return super.performAccessibilityAction(var1, var2, var3);
            }
         }
      });
      this.bottomSheet.setOnTouchListener(new OnTouchListener(this) {
         final BottomSheetDialog this$0;

         {
            this.this$0 = var1;
         }

         public boolean onTouch(View var1, MotionEvent var2) {
            return true;
         }
      });
      return this.container;
   }

   public void cancel() {
      BottomSheetBehavior var1 = this.getBehavior();
      if (this.dismissWithAnimation && var1.getState() != 5) {
         var1.setState(5);
      } else {
         super.cancel();
      }
   }

   public BottomSheetBehavior<FrameLayout> getBehavior() {
      if (this.behavior == null) {
         this.ensureContainerAndBehavior();
      }

      return this.behavior;
   }

   public boolean getDismissWithAnimation() {
      return this.dismissWithAnimation;
   }

   public boolean getEdgeToEdgeEnabled() {
      return this.edgeToEdgeEnabled;
   }

   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      Window var2 = this.getWindow();
      if (var2 != null && VERSION.SDK_INT >= 21) {
         boolean var1;
         if (this.edgeToEdgeEnabled && Color.alpha(var2.getNavigationBarColor()) < 255) {
            var1 = true;
         } else {
            var1 = false;
         }

         FrameLayout var3 = this.container;
         if (var3 != null) {
            var3.setFitsSystemWindows(var1 ^ true);
         }

         CoordinatorLayout var4 = this.coordinator;
         if (var4 != null) {
            var4.setFitsSystemWindows(var1 ^ true);
         }

         if (var1) {
            var2.getDecorView().setSystemUiVisibility(768);
         }
      }
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      Window var2 = this.getWindow();
      if (var2 != null) {
         if (VERSION.SDK_INT >= 21) {
            var2.setStatusBarColor(0);
            var2.addFlags(Integer.MIN_VALUE);
            if (VERSION.SDK_INT < 23) {
               var2.addFlags(67108864);
            }
         }

         var2.setLayout(-1, -1);
      }
   }

   protected void onStart() {
      super.onStart();
      BottomSheetBehavior var1 = this.behavior;
      if (var1 != null && var1.getState() == 5) {
         this.behavior.setState(4);
      }
   }

   void removeDefaultCallback() {
      this.behavior.removeBottomSheetCallback(this.bottomSheetCallback);
   }

   public void setCancelable(boolean var1) {
      super.setCancelable(var1);
      if (this.cancelable != var1) {
         this.cancelable = var1;
         BottomSheetBehavior var2 = this.behavior;
         if (var2 != null) {
            var2.setHideable(var1);
         }
      }
   }

   public void setCanceledOnTouchOutside(boolean var1) {
      super.setCanceledOnTouchOutside(var1);
      if (var1 && !this.cancelable) {
         this.cancelable = true;
      }

      this.canceledOnTouchOutside = var1;
      this.canceledOnTouchOutsideSet = true;
   }

   public void setContentView(int var1) {
      super.setContentView(this.wrapInBottomSheet(var1, null, null));
   }

   public void setContentView(View var1) {
      super.setContentView(this.wrapInBottomSheet(0, var1, null));
   }

   public void setContentView(View var1, LayoutParams var2) {
      super.setContentView(this.wrapInBottomSheet(0, var1, var2));
   }

   public void setDismissWithAnimation(boolean var1) {
      this.dismissWithAnimation = var1;
   }

   boolean shouldWindowCloseOnTouchOutside() {
      if (!this.canceledOnTouchOutsideSet) {
         TypedArray var1 = this.getContext().obtainStyledAttributes(new int[]{16843611});
         this.canceledOnTouchOutside = var1.getBoolean(0, true);
         var1.recycle();
         this.canceledOnTouchOutsideSet = true;
      }

      return this.canceledOnTouchOutside;
   }

   private static class EdgeToEdgeCallback extends BottomSheetBehavior.BottomSheetCallback {
      private final WindowInsetsCompat insetsCompat;
      private final boolean lightBottomSheet;
      private final boolean lightStatusBar;

      private EdgeToEdgeCallback(View var1, WindowInsetsCompat var2) {
         this.insetsCompat = var2;
         boolean var3;
         if (VERSION.SDK_INT >= 23 && (var1.getSystemUiVisibility() & 8192) != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.lightStatusBar = var3;
         MaterialShapeDrawable var4 = BottomSheetBehavior.from(var1).getMaterialShapeDrawable();
         ColorStateList var5;
         if (var4 != null) {
            var5 = var4.getFillColor();
         } else {
            var5 = ViewCompat.getBackgroundTintList(var1);
         }

         if (var5 != null) {
            this.lightBottomSheet = MaterialColors.isColorLight(var5.getDefaultColor());
         } else if (var1.getBackground() instanceof ColorDrawable) {
            this.lightBottomSheet = MaterialColors.isColorLight(((ColorDrawable)var1.getBackground()).getColor());
         } else {
            this.lightBottomSheet = var3;
         }
      }

      private void setPaddingForPosition(View var1) {
         if (var1.getTop() < this.insetsCompat.getSystemWindowInsetTop()) {
            BottomSheetDialog.setLightStatusBar(var1, this.lightBottomSheet);
            var1.setPadding(var1.getPaddingLeft(), this.insetsCompat.getSystemWindowInsetTop() - var1.getTop(), var1.getPaddingRight(), var1.getPaddingBottom());
         } else if (var1.getTop() != 0) {
            BottomSheetDialog.setLightStatusBar(var1, this.lightStatusBar);
            var1.setPadding(var1.getPaddingLeft(), 0, var1.getPaddingRight(), var1.getPaddingBottom());
         }
      }

      @Override
      public void onSlide(View var1, float var2) {
         this.setPaddingForPosition(var1);
      }

      @Override
      public void onStateChanged(View var1, int var2) {
         this.setPaddingForPosition(var1);
      }
   }
}
