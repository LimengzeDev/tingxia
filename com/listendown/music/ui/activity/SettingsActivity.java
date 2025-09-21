package com.listendown.music.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import com.listendown.music.ui.base.MusicBaseActivity;
import com.nmmedit.protect.NativeUtil;

public class SettingsActivity extends MusicBaseActivity {
   private static final int GALLERY_REQUEST_CODE = 1;
   private SwitchCompat switchCompat;
   private SwitchCompat switchCompatNewUi;

   static {
      NativeUtil.classes2Init0(276);
   }

   private native Intent createEffectsIntent(int var1);

   private native void initSetting();

   private native void initView();

   private native void openNotificationSettings();

   public native void BackgroundAudio(View var1);

   protected native void onActivityResult(int var1, int var2, Intent var3);

   @Override
   protected native void onCreate(Bundle var1);

   public native boolean onMenuItemClick(MenuItem var1);

   @Override
   public native boolean onOptionsItemSelected(MenuItem var1);

   public native void qinQuanLianXi(View var1);

   @Override
   public native void setStatusBarTextImgColor(boolean var1);
}
