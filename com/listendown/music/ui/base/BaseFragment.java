package com.listendown.music.ui.base;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.listendown.music.widget.MMToast;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.nmmedit.protect.NativeUtil;

public abstract class BaseFragment extends Fragment {
   public static final long CLICK_INTERVAL_TIME = 300L;
   public static long lastClickTime;
   public View lastOnClickView;
   LoadingPopupView loadingPopupView = null;
   private MMToast mmToast;

   static {
      NativeUtil.classes2Init0(527);
   }

   public native void Toast(String var1);

   public native void Toast2(String var1);

   protected native void Toast2(String var1, int var2);

   public native void Toast3(View var1, String var2);

   public native void dismissLoadingDialog();

   public native void dismissLoadingDialog(long var1);

   public native int getStateBarHigh();

   public native boolean isDoubleClick(View var1);

   public native boolean isNavigationBarShow();

   public native boolean isShowDialog();

   public native View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3);

   public native boolean onKeyDown(int var1, KeyEvent var2);

   public native void setLoadingDialogMsg(String var1);

   public native void showLoadingDialog(String var1);

   protected native void titleBar(View var1);

   protected native void titleBar2(View var1);
}
