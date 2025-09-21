package com.listendown.music.ui.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.OnMenuItemClickListener;
import com.listendown.music.widget.MMToast;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseActivity extends AppCompatActivity implements OnMenuItemClickListener {
   public static List<Activity> ActivityList = new ArrayList<>();
   public static final long CLICK_INTERVAL_TIME = 300L;
   private static final String[] PERMISSIONS_STORAGE = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
   private static final int REQUEST_EXTERNAL_STORAGE = 1;
   private static final String TAG = "BaseActivity";
   public static long lastClickTime = 0L;
   public View lastOnClickView;
   LoadingPopupView loadingPopupView = null;
   private MMToast mmToast;
   protected Toolbar toolbar;

   static {
      NativeUtil.classes2Init0(736);
   }

   static native void setStatusBarColor(Activity var0, int var1);

   public native void Toast(String var1);

   public native void Toast2(String var1);

   protected native void Toast2(String var1, int var2);

   public native void Toast3(View var1, String var2);

   public native void dismissLoadingDialog();

   public native void dismissLoadingDialog(long var1);

   public native int getNavigationHigh();

   public native int getStateBarHigh();

   protected native void hideSupportActionBar();

   protected native void initToolbar(String var1);

   public native boolean isDoubleClick(View var1);

   public native boolean isNavigationBarShow();

   public native boolean isShowDialog();

   protected native void onCreate(Bundle var1);

   protected native void onDestroy();

   public native boolean onMenuOpened(int var1, Menu var2);

   public native boolean onOptionsItemSelected(MenuItem var1);

   protected native void onStart();

   public native void openImmerseStatus();

   public native void setLoadingDialogMsg(String var1);

   public native void setStatusBarTextImgColor(boolean var1);

   public native void showLoadingDialog(String var1);

   protected native void showSupportActionBar();

   protected native void titleBar(View var1);

   protected native void titleBar2(View var1);
}
