package com.lxj.xpopup.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.lxj.xpopup.core.BasePopupView;
import java.util.HashMap;
import java.util.Iterator;

public final class KeyboardUtils {
   private static HashMap<View, KeyboardUtils.OnSoftInputChangedListener> listenerMap = new HashMap<>();
   private static OnGlobalLayoutListener onGlobalLayoutListener;
   private static int sDecorViewDelta = 0;
   public static int sDecorViewInvisibleHeightPre;

   private KeyboardUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static int getDecorViewInvisibleHeight(Window var0) {
      View var4 = var0.getDecorView();
      if (var4 == null) {
         return sDecorViewInvisibleHeightPre;
      } else {
         Rect var3 = new Rect();
         var4.getWindowVisibleDisplayFrame(var3);
         int var2 = Math.abs(var4.getBottom() - var3.bottom);
         int var1 = var2;
         if (XPopupUtils.isNavBarVisible(var0)) {
            var1 = var2 - XPopupUtils.getNavBarHeight();
         }

         if (var1 <= XPopupUtils.getNavBarHeight() + XPopupUtils.getStatusBarHeight()) {
            sDecorViewDelta = var1;
            return 0;
         } else {
            return var1 - sDecorViewDelta;
         }
      }
   }

   public static void hideSoftInput(View var0) {
      ((InputMethodManager)var0.getContext().getSystemService("input_method")).hideSoftInputFromWindow(var0.getWindowToken(), 0);
   }

   public static void hideSoftInput(Window var0) {
      View var2 = var0.getCurrentFocus();
      Object var1 = var2;
      if (var2 == null) {
         View var3 = var0.getDecorView();
         var2 = var3.findViewWithTag("keyboardTagView");
         var1 = var2;
         if (var2 == null) {
            var1 = new EditText(var0.getContext());
            var1.setTag("keyboardTagView");
            ((ViewGroup)var3).addView((View)var1, 0, 0);
         }

         var1.requestFocus();
      }

      hideSoftInput((View)var1);
   }

   public static void registerSoftInputChangedListener(Window var0, BasePopupView var1, KeyboardUtils.OnSoftInputChangedListener var2) {
      if ((var0.getAttributes().flags & 512) != 0) {
         var0.clearFlags(512);
      }

      FrameLayout var3 = (FrameLayout)var0.findViewById(16908290);
      sDecorViewInvisibleHeightPre = getDecorViewInvisibleHeight(var0);
      listenerMap.put(var1, var2);
      OnGlobalLayoutListener var4 = new OnGlobalLayoutListener(var0) {
         final Window val$window;

         {
            this.val$window = var1;
         }

         public void onGlobalLayout() {
            int var1 = KeyboardUtils.getDecorViewInvisibleHeight(this.val$window);
            if (KeyboardUtils.sDecorViewInvisibleHeightPre != var1) {
               Iterator var2 = KeyboardUtils.listenerMap.values().iterator();

               while (var2.hasNext()) {
                  ((KeyboardUtils.OnSoftInputChangedListener)var2.next()).onSoftInputChanged(var1);
               }

               KeyboardUtils.sDecorViewInvisibleHeightPre = var1;
            }
         }
      };
      var3.getViewTreeObserver().addOnGlobalLayoutListener(var4);
   }

   public static void removeLayoutChangeListener(View var0, BasePopupView var1) {
      onGlobalLayoutListener = null;
      listenerMap.remove(var1);
      if (var0 != null) {
         var0 = var0.findViewById(16908290);
         if (var0 != null) {
            var0.getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
         }
      }
   }

   public static void showSoftInput(View var0) {
      ((InputMethodManager)var0.getContext().getSystemService("input_method")).showSoftInput(var0, 2);
   }

   public interface OnSoftInputChangedListener {
      void onSoftInputChanged(int var1);
   }
}
