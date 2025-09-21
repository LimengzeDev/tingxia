package com.listendown.music.ui.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import com.listendown.music.ui.base.BaseActivity;
import com.nmmedit.protect.NativeUtil;

public class AppPromotionActivity extends BaseActivity {
   static {
      NativeUtil.classes2Init0(466);
   }

   public static native void start(Context var0);

   @Override
   protected native void onCreate(Bundle var1);

   public native boolean onMenuItemClick(MenuItem var1);
}
