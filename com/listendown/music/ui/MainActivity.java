package com.listendown.music.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.listendown.music.ui.base.MusicBaseActivity;
import com.nmmedit.protect.NativeUtil;

@Deprecated(
   since = "不推荐使用了,未来版本将可能删除"
)
public class MainActivity extends MusicBaseActivity {
   private static final int PICK_IMAGE_REQUEST_CODE = 1;
   private static final String TAG = "MainActivity";
   private Button button;
   private ImageButton buttonbizhi;
   private ImageButton buttonzyds;
   private ImageButton fenxiangButton;
   private FrameLayout flAppPromotion;
   private ImageView hongdianimageView;
   private ImageButton imageButton;
   protected ImageView imageView;
   private final int[] images;
   private ImageButton qqView;
   private String startValues;
   private ImageButton szView;
   private TextView textView;
   private ImageButton text_eq;
   private Button tuijianbutton;
   private TextView tvAppPromotionTitle = null;

   static {
      NativeUtil.classes2Init0(367);
   }

   public MainActivity() {
      this.flAppPromotion = null;
      this.images = new int[]{
         2131230894,
         2131230888,
         2131230895,
         2131230896,
         2131230897,
         2131230898,
         2131230899,
         2131230900,
         2131230901,
         2131230889,
         2131230890,
         2131230891,
         2131230892,
         2131230893
      };
      this.startValues = "";
   }

   private native void getStartValues();

   private native void initAppPromotion();

   private native void initBanner();

   private native void initHost();

   private native void initOneHttp();

   private native void initView();

   private native void isIgnoringBatteryOptimizations();

   private native void randomWallpaper();

   private native void startValuesPlay();

   public native void initUpDate();

   public native void loadAppPromotion();

   protected native void onActivityResult(int var1, int var2, Intent var3);

   @Override
   protected native void onCreate(Bundle var1);

   public native boolean onMenuItemClick(MenuItem var1);

   protected native void onResume();
}
