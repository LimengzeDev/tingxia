package com.luck.picture.lib.basic;

import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureOnlyCameraFragment;
import com.luck.picture.lib.PictureSelectorSystemFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.immersive.ImmersiveManager;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.StyleUtils;

public class PictureSelectorTransparentActivity extends AppCompatActivity {
   private void immersive() {
      SelectMainStyle var5 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      int var2 = var5.getStatusBarColor();
      int var3 = var5.getNavigationBarColor();
      boolean var4 = var5.isDarkStatusBarBlack();
      int var1 = var2;
      if (!StyleUtils.checkStyleValidity(var2)) {
         var1 = ContextCompat.getColor(this, R.color.ps_color_grey);
      }

      var2 = var3;
      if (!StyleUtils.checkStyleValidity(var3)) {
         var2 = ContextCompat.getColor(this, R.color.ps_color_grey);
      }

      ImmersiveManager.immersiveAboveAPI23(this, var1, var2, var4);
   }

   private void setActivitySize() {
      Window var2 = this.getWindow();
      var2.setGravity(51);
      LayoutParams var1 = var2.getAttributes();
      var1.x = 0;
      var1.y = 0;
      var1.height = 1;
      var1.width = 1;
      var2.setAttributes(var1);
   }

   private void setupFragment() {
      String var1;
      Object var2;
      if (this.getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) == 1) {
         var1 = PictureSelectorSystemFragment.TAG;
         var2 = PictureSelectorSystemFragment.newInstance();
      } else {
         var1 = PictureOnlyCameraFragment.TAG;
         var2 = PictureOnlyCameraFragment.newInstance();
      }

      FragmentManager var3 = this.getSupportFragmentManager();
      Fragment var4 = var3.findFragmentByTag(var1);
      if (var4 != null) {
         var3.beginTransaction().remove(var4).commitAllowingStateLoss();
      }

      FragmentInjectManager.injectSystemRoomFragment(var3, var1, (Fragment)var2);
   }

   public void finish() {
      super.finish();
      this.overridePendingTransition(0, R.anim.ps_anim_fade_out);
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.immersive();
      this.setContentView(R.layout.ps_empty);
      this.setActivitySize();
      this.setupFragment();
   }
}
