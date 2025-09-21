package com.luck.picture.lib.basic;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.PictureSelectorFragment;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.immersive.ImmersiveManager;
import com.luck.picture.lib.language.PictureLanguageUtils;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.StyleUtils;
import java.util.ArrayList;

public class PictureSelectorSupporterActivity extends AppCompatActivity {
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

   private void setupFragment() {
      if (this.getIntent().hasExtra("com.luck.picture.lib.external_preview")
         && this.getIntent().getBooleanExtra("com.luck.picture.lib.external_preview", false)) {
         int var1 = this.getIntent().getIntExtra("com.luck.picture.lib.current_preview_position", 0);
         PictureSelectorPreviewFragment var3 = PictureSelectorPreviewFragment.newInstance();
         ArrayList var4 = new ArrayList<>(SelectedManager.getSelectedPreviewResult());
         boolean var2 = this.getIntent().getBooleanExtra("com.luck.picture.lib.external_preview_display_delete", false);
         var3.setExternalPreviewData(var1, var4.size(), var4, var2);
         FragmentInjectManager.injectFragment(this, PictureSelectorPreviewFragment.TAG, var3);
      } else {
         FragmentInjectManager.injectFragment(this, PictureSelectorFragment.TAG, PictureSelectorFragment.newInstance());
      }
   }

   protected void attachBaseContext(Context var1) {
      super.attachBaseContext(PictureContextWrapper.wrap(var1, PictureSelectionConfig.getInstance().language));
   }

   public void finish() {
      super.finish();
      this.overridePendingTransition(0, PictureSelectionConfig.selectorStyle.getWindowAnimationStyle().activityExitAnimation);
   }

   public void initAppLanguage() {
      PictureSelectionConfig var1 = PictureSelectionConfig.getInstance();
      if (var1.language != -2 && !var1.isOnlyCamera) {
         PictureLanguageUtils.setAppLanguage(this, var1.language);
      }
   }

   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      this.initAppLanguage();
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.immersive();
      this.setContentView(R.layout.ps_activity_container);
      this.setupFragment();
   }
}
