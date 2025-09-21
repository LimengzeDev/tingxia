package com.yalantis.ucrop;

import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yalantis.ucrop.decoration.GridSpacingItemDecoration;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.statusbar.ImmersiveManager;
import com.yalantis.ucrop.util.DensityUtil;
import com.yalantis.ucrop.util.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONObject;

public class UCropMultipleActivity extends AppCompatActivity implements UCropFragmentCallback {
   private ArrayList<AspectRatio> aspectRatioList;
   private int currentFragmentPosition;
   private final HashSet<String> filterSet;
   private final List<UCropFragment> fragments = new ArrayList<>();
   private UCropGalleryAdapter galleryAdapter;
   private boolean isForbidCropGifWebp;
   private boolean mShowLoader;
   private int mStatusBarColor;
   private int mToolbarCancelDrawable;
   private int mToolbarColor;
   private int mToolbarCropDrawable;
   private String mToolbarTitle;
   private int mToolbarTitleSize;
   private int mToolbarWidgetColor;
   private String outputCropFileName;
   private UCropFragment uCropCurrentFragment;
   private ArrayList<String> uCropNotSupportList;
   private ArrayList<String> uCropSupportList;
   private final LinkedHashMap<String, JSONObject> uCropTotalQueue = new LinkedHashMap<>();

   static {
      AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
   }

   public UCropMultipleActivity() {
      this.filterSet = new HashSet<>();
   }

   private int getCropSupportPosition() {
      ArrayList var5 = this.getIntent().getExtras().getStringArrayList("com.yalantis.ucrop.SkipCropMimeType");
      byte var4 = 0;
      int var2 = var4;
      if (var5 != null) {
         var2 = var4;
         if (var5.size() > 0) {
            this.filterSet.addAll(var5);
            int var3 = 0;
            var2 = -1;

            int var1;
            while (true) {
               var1 = var2;
               if (var3 >= this.uCropSupportList.size()) {
                  break;
               }

               String var7 = this.getPathToMimeType(this.uCropSupportList.get(var3));
               var1 = var2 + 1;
               if (!this.filterSet.contains(var7)) {
                  break;
               }

               var3++;
               var2 = var1;
            }

            var2 = var4;
            if (var1 != -1) {
               if (var1 > this.fragments.size()) {
                  var2 = var4;
               } else {
                  var2 = var1;
               }
            }
         }
      }

      return var2;
   }

   private String getPathToMimeType(String var1) {
      if (FileUtils.isContent(var1)) {
         var1 = FileUtils.getMimeTypeFromMediaContentUri(this, Uri.parse(var1));
      } else {
         var1 = FileUtils.getMimeTypeFromMediaContentUri(this, Uri.fromFile(new File(var1)));
      }

      return var1;
   }

   private String getSandboxPathDir() {
      String var1 = this.getIntent().getStringExtra("com.yalantis.ucrop.CropOutputDir");
      File var3;
      if (var1 != null && !"".equals(var1)) {
         var3 = new File(var1);
      } else {
         var3 = new File(this.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath(), "Sandbox");
      }

      if (!var3.exists()) {
         var3.mkdirs();
      }

      StringBuilder var2 = new StringBuilder();
      var2.append(var3.getAbsolutePath());
      var2.append(File.separator);
      return var2.toString();
   }

   private void handleCropError(Intent var1) {
      Throwable var2 = UCrop.getError(var1);
      if (var2 != null) {
         Toast.makeText(this, var2.getMessage(), 1).show();
      } else {
         Toast.makeText(this, "Unexpected error", 0).show();
      }
   }

   private void immersive() {
      Intent var3 = this.getIntent();
      boolean var2 = var3.getBooleanExtra("com.yalantis.ucrop.isDarkStatusBarBlack", false);
      int var1 = var3.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R.color.ucrop_color_statusbar));
      this.mStatusBarColor = var1;
      ImmersiveManager.immersiveAboveAPI23(this, var1, var1, var2);
   }

   private void initCropFragments() {
      ArrayList var6 = this.getIntent().getExtras().getStringArrayList("com.yalantis.ucrop.CropTotalDataSource");
      if (var6 != null && var6.size() > 0) {
         this.uCropSupportList = new ArrayList<>();
         this.uCropNotSupportList = new ArrayList<>();

         for (int var3 = 0; var3 < var6.size(); var3++) {
            String var5 = (String)var6.get(var3);
            this.uCropTotalQueue.put(var5, new JSONObject());
            String var4;
            if (FileUtils.isContent(var5)) {
               var4 = FileUtils.getPath(this, Uri.parse(var5));
            } else {
               var4 = var5;
            }

            String var7 = this.getPathToMimeType(var5);
            if (!FileUtils.isUrlHasVideo(var4) && !FileUtils.isHasVideo(var7) && !FileUtils.isHasAudio(var7)) {
               this.uCropSupportList.add(var5);
               Bundle var18 = this.getIntent().getExtras();
               Uri var10;
               if (!FileUtils.isContent(var5) && !FileUtils.isHasHttp(var5)) {
                  var10 = Uri.fromFile(new File(var5));
               } else {
                  var10 = Uri.parse(var5);
               }

               var5 = FileUtils.getPostfixDefaultJPEG(this, this.isForbidCropGifWebp, var10);
               if (TextUtils.isEmpty(this.outputCropFileName)) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append(FileUtils.getCreateFileName("CROP_"));
                  var8.append(var5);
                  var5 = var8.toString();
               } else {
                  StringBuilder var16 = new StringBuilder();
                  var16.append(FileUtils.getCreateFileName());
                  var16.append("_");
                  var16.append(this.outputCropFileName);
                  var5 = var16.toString();
               }

               Uri var17 = Uri.fromFile(new File(this.getSandboxPathDir(), var5));
               var18.putParcelable("com.yalantis.ucrop.InputUri", var10);
               var18.putParcelable("com.yalantis.ucrop.OutputUri", var17);
               ArrayList var11 = this.aspectRatioList;
               AspectRatio var12;
               if (var11 != null && var11.size() > var3) {
                  var12 = this.aspectRatioList.get(var3);
               } else {
                  var12 = null;
               }

               float var2 = -1.0F;
               float var1;
               if (var12 != null) {
                  var1 = var12.getAspectRatioX();
               } else {
                  var1 = -1.0F;
               }

               var18.putFloat("com.yalantis.ucrop.AspectRatioX", var1);
               var1 = var2;
               if (var12 != null) {
                  var1 = var12.getAspectRatioY();
               }

               var18.putFloat("com.yalantis.ucrop.AspectRatioY", var1);
               UCropFragment var13 = UCropFragment.newInstance(var18);
               this.fragments.add(var13);
            } else {
               this.uCropNotSupportList.add(var5);
            }
         }

         if (this.uCropSupportList.size() != 0) {
            this.setGalleryAdapter();
            this.switchCropFragment(this.fragments.get(this.getCropSupportPosition()), this.getCropSupportPosition());
            this.galleryAdapter.setCurrentSelectPosition(this.getCropSupportPosition());
         } else {
            throw new IllegalArgumentException("No clipping data sources are available");
         }
      } else {
         throw new IllegalArgumentException("Missing required parameters, count cannot be less than 1");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void mergeCropResult(Intent var1) {
      Exception var10000;
      label33: {
         Uri var2;
         JSONObject var3;
         String var4;
         try {
            var4 = var1.getStringExtra("com.yalantis.ucrop.CropInputOriginal");
            var3 = this.uCropTotalQueue.get(var4);
            var2 = UCrop.getOutput(var1);
         } catch (Exception var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label33;
         }

         String var9;
         if (var2 != null) {
            try {
               var9 = var2.getPath();
            } catch (Exception var6) {
               var10000 = var6;
               boolean var10 = false;
               break label33;
            }
         } else {
            var9 = "";
         }

         try {
            var3.put("outPutPath", var9);
            var3.put("imageWidth", UCrop.getOutputImageWidth(var1));
            var3.put("imageHeight", UCrop.getOutputImageHeight(var1));
            var3.put("offsetX", UCrop.getOutputImageOffsetX(var1));
            var3.put("offsetY", UCrop.getOutputImageOffsetY(var1));
            var3.put("aspectRatio", (double)UCrop.getOutputCropAspectRatio(var1));
            this.uCropTotalQueue.put(var4, var3);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var11 = false;
         }
      }

      Exception var8 = var10000;
      var8.printStackTrace();
   }

   private void onCropCompleteFinish() {
      JSONArray var1 = new JSONArray();
      Iterator var2 = this.uCropTotalQueue.entrySet().iterator();

      while (var2.hasNext()) {
         var1.put((JSONObject)((Entry)var2.next()).getValue());
      }

      Intent var3 = new Intent();
      var3.putExtra("output", var1.toString());
      this.setResult(-1, var3);
      this.finish();
   }

   private void setGalleryAdapter() {
      RecyclerView var1 = (RecyclerView)this.findViewById(R.id.recycler_gallery);
      LinearLayoutManager var2 = new LinearLayoutManager(this);
      var2.setOrientation(0);
      var1.setLayoutManager(var2);
      if (var1.getItemDecorationCount() == 0) {
         var1.addItemDecoration(new GridSpacingItemDecoration(Integer.MAX_VALUE, DensityUtil.dip2px(this, 6.0F), true));
      }

      var1.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(this, R.anim.ucrop_layout_animation_fall_down));
      var1.setBackgroundResource(this.getIntent().getIntExtra("com.yalantis.ucrop.GalleryBarBackground", R.drawable.ucrop_gallery_bg));
      UCropGalleryAdapter var3 = new UCropGalleryAdapter(this.uCropSupportList);
      this.galleryAdapter = var3;
      var3.setOnItemClickListener(new UCropGalleryAdapter.OnItemClickListener(this) {
         final UCropMultipleActivity this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onItemClick(int var1, View var2) {
            String var3 = this.this$0.uCropSupportList.get(var1);
            String var4 = this.this$0.getPathToMimeType(var3);
            if (this.this$0.filterSet.contains(var4)) {
               Toast.makeText(this.this$0.getApplicationContext(), this.this$0.getString(R.string.ucrop_not_crop), 0).show();
            } else if (this.this$0.galleryAdapter.getCurrentSelectPosition() != var1) {
               this.this$0.galleryAdapter.notifyItemChanged(this.this$0.galleryAdapter.getCurrentSelectPosition());
               this.this$0.galleryAdapter.setCurrentSelectPosition(var1);
               this.this$0.galleryAdapter.notifyItemChanged(var1);
               UCropFragment var5 = this.this$0.fragments.get(var1);
               this.this$0.switchCropFragment(var5, var1);
            }
         }
      });
      var1.setAdapter(this.galleryAdapter);
   }

   private void setStatusBarColor(int var1) {
      if (VERSION.SDK_INT >= 21) {
         Window var2 = this.getWindow();
         if (var2 != null) {
            var2.addFlags(Integer.MIN_VALUE);
            var2.setStatusBarColor(var1);
         }
      }
   }

   private void setupAppBar() {
      this.setStatusBarColor(this.mStatusBarColor);
      Toolbar var1 = (Toolbar)this.findViewById(R.id.toolbar);
      var1.setBackgroundColor(this.mToolbarColor);
      var1.setTitleTextColor(this.mToolbarWidgetColor);
      TextView var2 = (TextView)var1.findViewById(R.id.toolbar_title);
      var2.setTextColor(this.mToolbarWidgetColor);
      var2.setText(this.mToolbarTitle);
      var2.setTextSize((float)this.mToolbarTitleSize);
      Drawable var4 = AppCompatResources.getDrawable(this, this.mToolbarCancelDrawable).mutate();
      var4.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.mToolbarWidgetColor, BlendModeCompat.SRC_ATOP));
      var1.setNavigationIcon(var4);
      this.setSupportActionBar(var1);
      ActionBar var3 = this.getSupportActionBar();
      if (var3 != null) {
         var3.setDisplayShowTitleEnabled(false);
      }
   }

   private void setupViews(Intent var1) {
      this.aspectRatioList = this.getIntent().getParcelableArrayListExtra("com.yalantis.ucrop.MultipleAspectRatio");
      this.isForbidCropGifWebp = var1.getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false);
      this.outputCropFileName = var1.getStringExtra("com.yalantis.ucrop.CropOutputFileName");
      this.mStatusBarColor = var1.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R.color.ucrop_color_statusbar));
      this.mToolbarColor = var1.getIntExtra("com.yalantis.ucrop.ToolbarColor", ContextCompat.getColor(this, R.color.ucrop_color_toolbar));
      this.mToolbarWidgetColor = var1.getIntExtra(
         "com.yalantis.ucrop.UcropToolbarWidgetColor", ContextCompat.getColor(this, R.color.ucrop_color_toolbar_widget)
      );
      this.mToolbarCancelDrawable = var1.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", R.drawable.ucrop_ic_cross);
      this.mToolbarCropDrawable = var1.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", R.drawable.ucrop_ic_done);
      this.mToolbarTitle = var1.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
      this.mToolbarTitleSize = var1.getIntExtra("com.yalantis.ucrop.UcropToolbarTitleTextSize", 18);
      String var2 = this.mToolbarTitle;
      if (var2 == null) {
         var2 = this.getResources().getString(R.string.ucrop_label_edit_photo);
      }

      this.mToolbarTitle = var2;
      this.setupAppBar();
   }

   private void switchCropFragment(UCropFragment var1, int var2) {
      FragmentTransaction var4 = this.getSupportFragmentManager().beginTransaction();
      if (!var1.isAdded()) {
         UCropFragment var5 = this.uCropCurrentFragment;
         if (var5 != null) {
            var4.hide(var5);
         }

         int var3 = R.id.fragment_container;
         StringBuilder var6 = new StringBuilder();
         var6.append(UCropFragment.TAG);
         var6.append("-");
         var6.append(var2);
         var4.add(var3, var1, var6.toString());
      } else {
         var4.hide(this.uCropCurrentFragment).show(var1);
         var1.fragmentReVisible();
      }

      this.currentFragmentPosition = var2;
      this.uCropCurrentFragment = var1;
      var4.commitAllowingStateLoss();
   }

   @Override
   public void loadingProgress(boolean var1) {
      this.mShowLoader = var1;
      this.supportInvalidateOptionsMenu();
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.immersive();
      this.setContentView(R.layout.ucrop_activity_multiple);
      this.setupViews(this.getIntent());
      this.initCropFragments();
   }

   public boolean onCreateOptionsMenu(Menu var1) {
      this.getMenuInflater().inflate(R.menu.ucrop_menu_activity, var1);
      MenuItem var2 = var1.findItem(R.id.menu_loader);
      Drawable var3 = var2.getIcon();
      if (var3 != null) {
         try {
            var3.mutate();
            var3.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.mToolbarWidgetColor, BlendModeCompat.SRC_ATOP));
            var2.setIcon(var3);
         } catch (IllegalStateException var4) {
            var4.printStackTrace();
         }

         ((Animatable)var2.getIcon()).start();
      }

      MenuItem var5 = var1.findItem(R.id.menu_crop);
      Drawable var6 = ContextCompat.getDrawable(this, this.mToolbarCropDrawable);
      if (var6 != null) {
         var6.mutate();
         var6.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.mToolbarWidgetColor, BlendModeCompat.SRC_ATOP));
         var5.setIcon(var6);
      }

      return true;
   }

   @Override
   public void onCropFinish(UCropFragment.UCropResult var1) {
      int var2 = var1.mResultCode;
      if (var2 != -1) {
         if (var2 == 96) {
            this.handleCropError(var1.mResultData);
         }
      } else {
         int var5 = this.currentFragmentPosition;
         var2 = this.uCropNotSupportList.size();
         int var4 = this.uCropNotSupportList.size();
         int var6 = this.uCropSupportList.size();
         boolean var3 = true;
         var4 = var4 + var6 - 1;
         this.mergeCropResult(var1.mResultData);
         if (var5 + var2 == var4) {
            this.onCropCompleteFinish();
         } else {
            var2 = this.currentFragmentPosition + 1;
            String var7 = this.getPathToMimeType(this.uCropSupportList.get(var2));

            while (true) {
               if (!this.filterSet.contains(var7)) {
                  var3 = false;
                  break;
               }

               if (var2 == var4) {
                  break;
               }

               var7 = this.getPathToMimeType(this.uCropSupportList.get(++var2));
            }

            if (var3) {
               this.onCropCompleteFinish();
            } else {
               this.switchCropFragment(this.fragments.get(var2), var2);
               UCropGalleryAdapter var8 = this.galleryAdapter;
               var8.notifyItemChanged(var8.getCurrentSelectPosition());
               this.galleryAdapter.setCurrentSelectPosition(var2);
               UCropGalleryAdapter var9 = this.galleryAdapter;
               var9.notifyItemChanged(var9.getCurrentSelectPosition());
            }
         }
      }
   }

   protected void onDestroy() {
      UCropDevelopConfig.destroy();
      super.onDestroy();
   }

   public boolean onOptionsItemSelected(MenuItem var1) {
      if (var1.getItemId() == R.id.menu_crop) {
         UCropFragment var2 = this.uCropCurrentFragment;
         if (var2 != null && var2.isAdded()) {
            this.uCropCurrentFragment.cropAndSaveImage();
         }
      } else if (var1.getItemId() == 16908332) {
         this.onBackPressed();
         return true;
      }

      return super.onOptionsItemSelected(var1);
   }

   public boolean onPrepareOptionsMenu(Menu var1) {
      var1.findItem(R.id.menu_crop).setVisible(this.mShowLoader ^ true);
      var1.findItem(R.id.menu_loader).setVisible(this.mShowLoader);
      return super.onPrepareOptionsMenu(var1);
   }
}
