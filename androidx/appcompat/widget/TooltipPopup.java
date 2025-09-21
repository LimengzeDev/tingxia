package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.View.MeasureSpec;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;
import androidx.appcompat.R;

class TooltipPopup {
   private static final String TAG = "TooltipPopup";
   private final View mContentView;
   private final Context mContext;
   private final LayoutParams mLayoutParams;
   private final TextView mMessageView;
   private final int[] mTmpAnchorPos;
   private final int[] mTmpAppPos;
   private final Rect mTmpDisplayFrame;

   TooltipPopup(Context var1) {
      LayoutParams var3 = new LayoutParams();
      this.mLayoutParams = var3;
      this.mTmpDisplayFrame = new Rect();
      this.mTmpAnchorPos = new int[2];
      this.mTmpAppPos = new int[2];
      this.mContext = var1;
      View var2 = LayoutInflater.from(var1).inflate(R.layout.abc_tooltip, null);
      this.mContentView = var2;
      this.mMessageView = (TextView)var2.findViewById(R.id.message);
      var3.setTitle(this.getClass().getSimpleName());
      var3.packageName = var1.getPackageName();
      var3.type = 1002;
      var3.width = -2;
      var3.height = -2;
      var3.format = -3;
      var3.windowAnimations = R.style.Animation_AppCompat_Tooltip;
      var3.flags = 24;
   }

   private void computePosition(View var1, int var2, int var3, boolean var4, LayoutParams var5) {
      var5.token = var1.getApplicationWindowToken();
      int var6 = this.mContext.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
      if (var1.getWidth() < var6) {
         var2 = var1.getWidth() / 2;
      }

      if (var1.getHeight() >= var6) {
         int var7 = this.mContext.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
         var6 = var3 + var7;
         var7 = var3 - var7;
         var3 = var6;
         var6 = var7;
      } else {
         var3 = var1.getHeight();
         var6 = 0;
      }

      var5.gravity = 49;
      Resources var9 = this.mContext.getResources();
      int var21;
      if (var4) {
         var21 = R.dimen.tooltip_y_offset_touch;
      } else {
         var21 = R.dimen.tooltip_y_offset_non_touch;
      }

      int var8 = var9.getDimensionPixelOffset(var21);
      View var25 = getAppRootView(var1);
      if (var25 == null) {
         Log.e("TooltipPopup", "Cannot find app view");
      } else {
         var25.getWindowVisibleDisplayFrame(this.mTmpDisplayFrame);
         if (this.mTmpDisplayFrame.left < 0 && this.mTmpDisplayFrame.top < 0) {
            Resources var10 = this.mContext.getResources();
            var21 = var10.getIdentifier("status_bar_height", "dimen", "android");
            if (var21 != 0) {
               var21 = var10.getDimensionPixelSize(var21);
            } else {
               var21 = 0;
            }

            DisplayMetrics var26 = var10.getDisplayMetrics();
            this.mTmpDisplayFrame.set(0, var21, var26.widthPixels, var26.heightPixels);
         }

         var25.getLocationOnScreen(this.mTmpAppPos);
         var1.getLocationOnScreen(this.mTmpAnchorPos);
         int[] var11 = this.mTmpAnchorPos;
         var21 = var11[0];
         int[] var27 = this.mTmpAppPos;
         var11[0] = var21 - var27[0];
         var11[1] -= var27[1];
         var5.x = var11[0] + var2 - var25.getWidth() / 2;
         var2 = MeasureSpec.makeMeasureSpec(0, 0);
         this.mContentView.measure(var2, var2);
         var2 = this.mContentView.getMeasuredHeight();
         int[] var12 = this.mTmpAnchorPos;
         var6 = var12[1] + var6 - var8 - var2;
         var3 = var12[1] + var3 + var8;
         if (var4) {
            if (var6 >= 0) {
               var5.y = var6;
            } else {
               var5.y = var3;
            }
         } else if (var2 + var3 <= this.mTmpDisplayFrame.height()) {
            var5.y = var3;
         } else {
            var5.y = var6;
         }
      }
   }

   private static View getAppRootView(View var0) {
      View var1 = var0.getRootView();
      android.view.ViewGroup.LayoutParams var2 = var1.getLayoutParams();
      if (var2 instanceof LayoutParams && ((LayoutParams)var2).type == 2) {
         return var1;
      } else {
         for (Context var3 = var0.getContext(); var3 instanceof ContextWrapper; var3 = ((ContextWrapper)var3).getBaseContext()) {
            if (var3 instanceof Activity) {
               return ((Activity)var3).getWindow().getDecorView();
            }
         }

         return var1;
      }
   }

   void hide() {
      if (this.isShowing()) {
         ((WindowManager)this.mContext.getSystemService("window")).removeView(this.mContentView);
      }
   }

   boolean isShowing() {
      boolean var1;
      if (this.mContentView.getParent() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void show(View var1, int var2, int var3, boolean var4, CharSequence var5) {
      if (this.isShowing()) {
         this.hide();
      }

      this.mMessageView.setText(var5);
      this.computePosition(var1, var2, var3, var4, this.mLayoutParams);
      ((WindowManager)this.mContext.getSystemService("window")).addView(this.mContentView, this.mLayoutParams);
   }
}
