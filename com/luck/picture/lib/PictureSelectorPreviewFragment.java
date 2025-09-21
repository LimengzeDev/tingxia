package com.luck.picture.lib;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ImageView.ScaleType;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper.Callback;
import androidx.recyclerview.widget.RecyclerView.ItemAnimator;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.luck.picture.lib.adapter.PicturePreviewAdapter;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewGalleryAdapter;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.basic.PictureMediaScannerConnection;
import com.luck.picture.lib.config.Crop;
import com.luck.picture.lib.config.InjectResourceSource;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.decoration.HorizontalItemDecoration;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.dialog.PictureCommonDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.loader.IBridgeMediaLoader;
import com.luck.picture.lib.loader.LocalMediaLoader;
import com.luck.picture.lib.loader.LocalMediaPageLoader;
import com.luck.picture.lib.magical.BuildRecycleItemViewParams;
import com.luck.picture.lib.magical.MagicalView;
import com.luck.picture.lib.magical.OnMagicalViewCallback;
import com.luck.picture.lib.magical.ViewParams;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.BitmapUtils;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.DownloadFileUtils;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.StyleUtils;
import com.luck.picture.lib.utils.ToastUtils;
import com.luck.picture.lib.utils.ValueOf;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.PreviewBottomNavBar;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.luck.picture.lib.widget.TitleBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PictureSelectorPreviewFragment extends PictureCommonFragment {
   public static final String TAG = "PictureSelectorPreviewFragment";
   protected PreviewBottomNavBar bottomNarBar;
   protected CompleteSelectView completeSelectView;
   protected int curPosition;
   protected String currentAlbum;
   protected boolean isAnimationStart;
   protected boolean isDisplayDelete;
   protected boolean isExternalPreview;
   protected boolean isFirstLoaded;
   protected boolean isHasMore;
   protected boolean isInternalBottomPreview;
   protected boolean isSaveInstanceState;
   protected boolean isShowCamera;
   protected List<View> mAnimViews;
   protected long mBucketId;
   protected ArrayList<LocalMedia> mData = new ArrayList<>();
   protected PreviewGalleryAdapter mGalleryAdapter;
   protected RecyclerView mGalleryRecycle;
   protected MagicalView magicalView;
   protected boolean needScaleBig;
   protected boolean needScaleSmall;
   private final OnPageChangeCallback pageChangeCallback;
   protected int screenHeight;
   protected int screenWidth;
   protected View selectClickArea;
   protected PreviewTitleBar titleBar;
   protected int totalNum;
   protected TextView tvSelected;
   protected TextView tvSelectedWord;
   protected PicturePreviewAdapter viewPageAdapter;
   protected ViewPager2 viewPager;

   public PictureSelectorPreviewFragment() {
      this.isHasMore = true;
      this.mBucketId = -1L;
      this.needScaleBig = true;
      this.needScaleSmall = false;
      this.mAnimViews = new ArrayList<>();
      this.pageChangeCallback = new OnPageChangeCallback(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onPageScrolled(int var1, float var2, int var3) {
            if (this.this$0.mData.size() > var1) {
               ArrayList var4;
               if (var3 < this.this$0.screenWidth / 2) {
                  var4 = this.this$0.mData;
               } else {
                  var4 = this.this$0.mData;
                  var1++;
               }

               LocalMedia var5 = (LocalMedia)var4.get(var1);
               this.this$0.tvSelected.setSelected(this.this$0.isSelected(var5));
               this.this$0.notifyGallerySelectMedia(var5);
               this.this$0.notifySelectNumberStyle(var5);
            }
         }

         public void onPageSelected(int var1) {
            this.this$0.curPosition = var1;
            PreviewTitleBar var3 = this.this$0.titleBar;
            StringBuilder var4 = new StringBuilder();
            var4.append(this.this$0.curPosition + 1);
            var4.append("/");
            var4.append(this.this$0.totalNum);
            var3.setTitle(var4.toString());
            if (this.this$0.mData.size() > var1) {
               LocalMedia var6 = this.this$0.mData.get(var1);
               this.this$0.notifySelectNumberStyle(var6);
               if (this.this$0.isHasMagicalEffect()) {
                  this.this$0.changeMagicalViewParams(var1);
               }

               if (this.this$0.config.isPreviewZoomEffect) {
                  if (this.this$0.isFirstLoaded || this.this$0.isInternalBottomPreview) {
                     if (this.this$0.config.isAutoVideoPlay) {
                        this.this$0.startAutoVideoPlay(var1);
                     } else {
                        this.this$0.viewPageAdapter.setVideoPlayButtonUI(var1);
                     }
                  }
               } else if (this.this$0.config.isAutoVideoPlay) {
                  this.this$0.startAutoVideoPlay(var1);
               }

               this.this$0.notifyGallerySelectMedia(var6);
               PreviewBottomNavBar var5 = this.this$0.bottomNarBar;
               boolean var2;
               if (!PictureMimeType.isHasVideo(var6.getMimeType()) && !PictureMimeType.isHasAudio(var6.getMimeType())) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               var5.isDisplayEditor(var2);
               if (!this.this$0.isExternalPreview
                  && !this.this$0.isInternalBottomPreview
                  && !this.this$0.config.isOnlySandboxDir
                  && this.this$0.config.isPageStrategy
                  && this.this$0.isHasMore
                  && (var1 == this.this$0.viewPageAdapter.getItemCount() - 1 - 10 || var1 == this.this$0.viewPageAdapter.getItemCount() - 1)) {
                  this.this$0.loadMoreData();
               }
            }
         }
      };
   }

   private void changeMagicalViewParams(int var1) {
      LocalMedia var2 = this.mData.get(var1);
      int[] var3 = this.getRealSizeFromMedia(var2);
      int[] var4 = BitmapUtils.getMaxImageSize(var3[0], var3[1]);
      if (var3[0] > 0 && var3[1] > 0) {
         this.setMagicalViewParams(var3[0], var3[1], var1);
      } else {
         PictureSelectionConfig.imageEngine
            .loadImageBitmap(this.requireActivity(), var2.getAvailablePath(), var4[0], var4[1], new OnCallbackListener<Bitmap>(this, var1, var2, var3) {
               final PictureSelectorPreviewFragment this$0;
               final LocalMedia val$media;
               final int val$position;
               final int[] val$size;

               {
                  this.this$0 = var1;
                  this.val$position = var2;
                  this.val$media = var3;
                  this.val$size = var4;
               }

               public void onCall(Bitmap var1) {
                  if (!ActivityCompatHelper.isDestroy(this.this$0.getActivity())) {
                     if (var1 == null) {
                        this.this$0.setMagicalViewParams(0, 0, this.val$position);
                     } else {
                        this.val$media.setWidth(var1.getWidth());
                        this.val$media.setHeight(var1.getHeight());
                        if (MediaUtils.isLongImage(var1.getWidth(), var1.getHeight())) {
                           this.val$size[0] = this.this$0.screenWidth;
                           this.val$size[1] = this.this$0.screenHeight;
                        } else {
                           this.val$size[0] = var1.getWidth();
                           this.val$size[1] = var1.getHeight();
                        }

                        PictureSelectorPreviewFragment var2 = this.this$0;
                        int[] var3 = this.val$size;
                        var2.setMagicalViewParams(var3[0], var3[1], this.val$position);
                     }
                  }
               }
            });
      }
   }

   private void deletePreview() {
      if (this.isDisplayDelete && PictureSelectionConfig.onExternalPreviewEventListener != null) {
         PictureSelectionConfig.onExternalPreviewEventListener.onPreviewDelete(this.viewPager.getCurrentItem());
         int var1 = this.viewPager.getCurrentItem();
         this.mData.remove(var1);
         if (this.mData.size() == 0) {
            this.handleExternalPreviewBack();
            return;
         }

         this.titleBar.setTitle(this.getString(R.string.ps_preview_image_num, new Object[]{this.curPosition + 1, this.mData.size()}));
         this.totalNum = this.mData.size();
         this.curPosition = var1;
         if (this.viewPager.getAdapter() != null) {
            this.viewPager.setAdapter(null);
            this.viewPager.setAdapter(this.viewPageAdapter);
         }

         this.viewPager.setCurrentItem(this.curPosition, false);
      }
   }

   private void externalPreviewStyle() {
      ImageView var2 = this.titleBar.getImageDelete();
      byte var1;
      if (this.isDisplayDelete) {
         var1 = 0;
      } else {
         var1 = 8;
      }

      var2.setVisibility(var1);
      this.tvSelected.setVisibility(8);
      this.bottomNarBar.setVisibility(8);
      this.completeSelectView.setVisibility(8);
   }

   private int[] getRealSizeFromMedia(LocalMedia var1) {
      int var2;
      int var3;
      if (MediaUtils.isLongImage(var1.getWidth(), var1.getHeight())) {
         var2 = this.screenWidth;
         var3 = this.screenHeight;
      } else {
         var2 = var1.getWidth();
         var3 = var1.getHeight();
      }

      int var5 = var2;
      int var4 = var3;
      if (var1.isCut()) {
         var5 = var2;
         var4 = var3;
         if (var1.getCropImageWidth() > 0) {
            var5 = var2;
            var4 = var3;
            if (var1.getCropImageHeight() > 0) {
               var5 = var1.getCropImageWidth();
               var4 = var1.getCropImageHeight();
            }
         }
      }

      return new int[]{var5, var4};
   }

   private void handleExternalPreviewBack() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (this.config.isPreviewFullScreenMode) {
            this.hideFullScreenStatusBar();
         }

         this.onExitPictureSelector();
      }
   }

   private void handleMoreData(List<LocalMedia> var1, boolean var2) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.isHasMore = var2;
         if (var2) {
            if (var1.size() > 0) {
               int var4 = this.mData.size();
               this.mData.addAll(var1);
               int var3 = this.mData.size();
               this.viewPageAdapter.notifyItemRangeChanged(var4, var3);
            } else {
               this.loadMoreData();
            }
         }
      }
   }

   private void hideFullScreenStatusBar() {
      for (int var1 = 0; var1 < this.mAnimViews.size(); var1++) {
         this.mAnimViews.get(var1).setEnabled(true);
      }

      this.bottomNarBar.getEditor().setEnabled(true);
   }

   private void iniMagicalView() {
      boolean var3 = this.isHasMagicalEffect();
      float var1 = 1.0F;
      if (var3) {
         this.setMagicalViewAction();
         if (!this.isSaveInstanceState) {
            var1 = 0.0F;
         }

         this.magicalView.setBackgroundAlpha(var1);

         for (int var2 = 0; var2 < this.mAnimViews.size(); var2++) {
            if (!(this.mAnimViews.get(var2) instanceof TitleBar)) {
               this.mAnimViews.get(var2).setAlpha(var1);
            }
         }
      } else {
         this.magicalView.setBackgroundAlpha(1.0F);
      }
   }

   private void initBottomNavBar() {
      this.bottomNarBar.setBottomNavBarStyle();
      this.bottomNarBar.setSelectedChange();
      this.bottomNarBar.setOnBottomNavBarListener(new BottomNavBar.OnBottomNavBarListener(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onCheckOriginalChange() {
            this.this$0.sendSelectedOriginalChangeEvent();
         }

         @Override
         public void onEditImage() {
            if (PictureSelectionConfig.onEditMediaEventListener != null) {
               LocalMedia var1 = this.this$0.mData.get(this.this$0.viewPager.getCurrentItem());
               PictureSelectionConfig.onEditMediaEventListener.onStartMediaEdit(this.this$0, var1, 696);
            }
         }

         @Override
         public void onFirstCheckOriginalSelectedChange() {
            int var1 = this.this$0.viewPager.getCurrentItem();
            if (this.this$0.mData.size() > var1) {
               LocalMedia var2 = this.this$0.mData.get(var1);
               this.this$0.confirmSelect(var2, false);
            }
         }
      });
   }

   private void initComplete() {
      SelectMainStyle var1 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      if (StyleUtils.checkStyleValidity(var1.getPreviewSelectBackground())) {
         this.tvSelected.setBackgroundResource(var1.getPreviewSelectBackground());
      } else if (StyleUtils.checkStyleValidity(var1.getSelectBackground())) {
         this.tvSelected.setBackgroundResource(var1.getSelectBackground());
      }

      if (StyleUtils.checkTextValidity(var1.getPreviewSelectText())) {
         this.tvSelectedWord.setText(var1.getPreviewSelectText());
      } else {
         this.tvSelectedWord.setText("");
      }

      if (StyleUtils.checkSizeValidity(var1.getPreviewSelectTextSize())) {
         this.tvSelectedWord.setTextSize((float)var1.getPreviewSelectTextSize());
      }

      if (StyleUtils.checkStyleValidity(var1.getPreviewSelectTextColor())) {
         this.tvSelectedWord.setTextColor(var1.getPreviewSelectTextColor());
      }

      if (StyleUtils.checkSizeValidity(var1.getPreviewSelectMarginRight())) {
         if (this.tvSelected.getLayoutParams() instanceof LayoutParams) {
            if (this.tvSelected.getLayoutParams() instanceof LayoutParams) {
               ((LayoutParams)this.tvSelected.getLayoutParams()).rightMargin = var1.getPreviewSelectMarginRight();
            }
         } else if (this.tvSelected.getLayoutParams() instanceof android.widget.RelativeLayout.LayoutParams) {
            ((android.widget.RelativeLayout.LayoutParams)this.tvSelected.getLayoutParams()).rightMargin = var1.getPreviewSelectMarginRight();
         }
      }

      this.completeSelectView.setCompleteSelectViewStyle();
      this.completeSelectView.setSelectedChange(true);
      if (var1.isCompleteSelectRelativeTop()) {
         if (this.completeSelectView.getLayoutParams() instanceof LayoutParams) {
            ((LayoutParams)this.completeSelectView.getLayoutParams()).topToTop = R.id.title_bar;
            ((LayoutParams)this.completeSelectView.getLayoutParams()).bottomToBottom = R.id.title_bar;
            if (this.config.isPreviewFullScreenMode) {
               ((LayoutParams)this.completeSelectView.getLayoutParams()).topMargin = DensityUtil.getStatusBarHeight(this.getContext());
            }
         } else if (this.completeSelectView.getLayoutParams() instanceof android.widget.RelativeLayout.LayoutParams && this.config.isPreviewFullScreenMode) {
            ((android.widget.RelativeLayout.LayoutParams)this.completeSelectView.getLayoutParams()).topMargin = DensityUtil.getStatusBarHeight(
               this.getContext()
            );
         }
      }

      if (var1.isPreviewSelectRelativeBottom()) {
         if (this.tvSelected.getLayoutParams() instanceof LayoutParams) {
            ((LayoutParams)this.tvSelected.getLayoutParams()).topToTop = R.id.bottom_nar_bar;
            ((LayoutParams)this.tvSelected.getLayoutParams()).bottomToBottom = R.id.bottom_nar_bar;
            ((LayoutParams)this.tvSelectedWord.getLayoutParams()).topToTop = R.id.bottom_nar_bar;
            ((LayoutParams)this.tvSelectedWord.getLayoutParams()).bottomToBottom = R.id.bottom_nar_bar;
            ((LayoutParams)this.selectClickArea.getLayoutParams()).topToTop = R.id.bottom_nar_bar;
            ((LayoutParams)this.selectClickArea.getLayoutParams()).bottomToBottom = R.id.bottom_nar_bar;
         }
      } else if (this.config.isPreviewFullScreenMode) {
         if (this.tvSelectedWord.getLayoutParams() instanceof LayoutParams) {
            ((LayoutParams)this.tvSelectedWord.getLayoutParams()).topMargin = DensityUtil.getStatusBarHeight(this.getContext());
         } else if (this.tvSelectedWord.getLayoutParams() instanceof android.widget.RelativeLayout.LayoutParams) {
            ((android.widget.RelativeLayout.LayoutParams)this.tvSelectedWord.getLayoutParams()).topMargin = DensityUtil.getStatusBarHeight(this.getContext());
         }
      }

      this.completeSelectView.setOnClickListener(new OnClickListener(this, var1) {
         final PictureSelectorPreviewFragment this$0;
         final SelectMainStyle val$selectMainStyle;

         {
            this.this$0 = var1;
            this.val$selectMainStyle = var2;
         }

         public void onClick(View var1) {
            boolean var2;
            label33: {
               boolean var3 = this.val$selectMainStyle.isCompleteSelectRelativeTop();
               var2 = true;
               if (var3 && SelectedManager.getSelectCount() == 0) {
                  PictureSelectorPreviewFragment var4 = this.this$0;
                  if (var4.confirmSelect(var4.mData.get(this.this$0.viewPager.getCurrentItem()), false) == 0) {
                     break label33;
                  }
               } else if (SelectedManager.getSelectCount() > 0) {
                  break label33;
               }

               var2 = false;
            }

            if (this.this$0.config.isEmptyResultReturn && SelectedManager.getSelectCount() == 0) {
               this.this$0.onExitPictureSelector();
            } else if (var2) {
               this.this$0.dispatchTransformResult();
            }
         }
      });
   }

   private void initTitleBar() {
      if (PictureSelectionConfig.selectorStyle.getTitleBarStyle().isHideTitleBar()) {
         this.titleBar.setVisibility(8);
      }

      this.titleBar.setTitleBarStyle();
      this.titleBar.setOnTitleBarListener(new TitleBar.OnTitleBarListener(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onBackPressed() {
            if (this.this$0.isExternalPreview) {
               this.this$0.handleExternalPreviewBack();
            } else if (!this.this$0.isInternalBottomPreview && this.this$0.config.isPreviewZoomEffect) {
               this.this$0.magicalView.backToMin();
            } else {
               this.this$0.onBackCurrentFragment();
            }
         }
      });
      PreviewTitleBar var2 = this.titleBar;
      StringBuilder var1 = new StringBuilder();
      var1.append(this.curPosition + 1);
      var1.append("/");
      var1.append(this.totalNum);
      var2.setTitle(var1.toString());
      this.titleBar.getImageDelete().setOnClickListener(new OnClickListener(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.deletePreview();
         }
      });
      this.selectClickArea.setOnClickListener(new OnClickListener(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.isExternalPreview) {
               this.this$0.deletePreview();
            } else {
               LocalMedia var2 = this.this$0.mData.get(this.this$0.viewPager.getCurrentItem());
               PictureSelectorPreviewFragment var3 = this.this$0;
               if (var3.confirmSelect(var2, var3.tvSelected.isSelected()) == 0) {
                  this.this$0.tvSelected.startAnimation(AnimationUtils.loadAnimation(this.this$0.getContext(), R.anim.ps_anim_modal_in));
               }
            }
         }
      });
      this.tvSelected.setOnClickListener(new OnClickListener(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.selectClickArea.performClick();
         }
      });
   }

   private void initViewPagerData(ArrayList<LocalMedia> var1) {
      PicturePreviewAdapter var3 = this.createAdapter();
      this.viewPageAdapter = var3;
      var3.setData(var1);
      this.viewPageAdapter.setOnPreviewEventListener(new PictureSelectorPreviewFragment.MyOnPreviewEventListener(this));
      this.viewPager.setOrientation(0);
      this.viewPager.setAdapter(this.viewPageAdapter);
      SelectedManager.clearPreviewData();
      if (var1.size() != 0 && this.curPosition <= var1.size()) {
         LocalMedia var5 = (LocalMedia)var1.get(this.curPosition);
         PreviewBottomNavBar var4 = this.bottomNarBar;
         boolean var2;
         if (!PictureMimeType.isHasVideo(var5.getMimeType()) && !PictureMimeType.isHasAudio(var5.getMimeType())) {
            var2 = false;
         } else {
            var2 = true;
         }

         var4.isDisplayEditor(var2);
         this.tvSelected.setSelected(SelectedManager.getSelectedResult().contains(var1.get(this.viewPager.getCurrentItem())));
         this.viewPager.registerOnPageChangeCallback(this.pageChangeCallback);
         this.viewPager.setPageTransformer(new MarginPageTransformer(DensityUtil.dip2px(this.getContext(), 3.0F)));
         this.viewPager.setCurrentItem(this.curPosition, false);
         this.sendChangeSubSelectPositionEvent(false);
         this.notifySelectNumberStyle((LocalMedia)var1.get(this.curPosition));
      } else {
         this.onKeyBackFragmentFinish();
      }
   }

   private boolean isHasMagicalEffect() {
      boolean var1;
      if (!this.isInternalBottomPreview && !this.isExternalPreview && this.config.isPreviewZoomEffect) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void loadMoreData() {
      this.mPage++;
      if (PictureSelectionConfig.loaderDataEngine != null) {
         PictureSelectionConfig.loaderDataEngine
            .loadMoreMediaData(
               this.getContext(), this.mBucketId, this.mPage, this.config.pageSize, this.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
                  final PictureSelectorPreviewFragment this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                     this.this$0.handleMoreData(var1, var2);
                  }
               }
            );
      } else {
         this.mLoader.loadPageMediaData(this.mBucketId, this.mPage, this.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
            final PictureSelectorPreviewFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
               this.this$0.handleMoreData(var1, var2);
            }
         });
      }
   }

   public static PictureSelectorPreviewFragment newInstance() {
      PictureSelectorPreviewFragment var0 = new PictureSelectorPreviewFragment();
      var0.setArguments(new Bundle());
      return var0;
   }

   private void notifyGallerySelectMedia(LocalMedia var1) {
      if (this.mGalleryAdapter != null && PictureSelectionConfig.selectorStyle.getSelectMainStyle().isPreviewDisplaySelectGallery()) {
         this.mGalleryAdapter.isSelectMedia(var1);
      }
   }

   private void notifyPreviewGalleryData(boolean var1, LocalMedia var2) {
      if (this.mGalleryAdapter != null && PictureSelectionConfig.selectorStyle.getSelectMainStyle().isPreviewDisplaySelectGallery()) {
         if (this.mGalleryRecycle.getVisibility() == 4) {
            this.mGalleryRecycle.setVisibility(0);
         }

         if (var1) {
            if (this.config.selectionMode == 1) {
               this.mGalleryAdapter.clear();
            }

            this.mGalleryAdapter.addGalleryData(var2);
            this.mGalleryRecycle.smoothScrollToPosition(this.mGalleryAdapter.getItemCount() - 1);
         } else {
            this.mGalleryAdapter.removeGalleryData(var2);
            if (SelectedManager.getSelectCount() == 0) {
               this.mGalleryRecycle.setVisibility(4);
            }
         }
      }
   }

   private void onExternalLongPressDownload(LocalMedia var1) {
      if (PictureSelectionConfig.onExternalPreviewEventListener != null && !PictureSelectionConfig.onExternalPreviewEventListener.onLongPressDownload(var1)) {
         String var2;
         if (PictureMimeType.isHasAudio(var1.getMimeType()) || PictureMimeType.isUrlHasAudio(var1.getAvailablePath())) {
            var2 = this.getString(R.string.ps_prompt_audio_content);
         } else if (!PictureMimeType.isHasVideo(var1.getMimeType()) && !PictureMimeType.isUrlHasVideo(var1.getAvailablePath())) {
            var2 = this.getString(R.string.ps_prompt_image_content);
         } else {
            var2 = this.getString(R.string.ps_prompt_video_content);
         }

         PictureCommonDialog.showDialog(this.getContext(), this.getString(R.string.ps_prompt), var2)
            .setOnDialogEventListener(new PictureCommonDialog.OnDialogEventListener(this, var1) {
               final PictureSelectorPreviewFragment this$0;
               final LocalMedia val$media;

               {
                  this.this$0 = var1;
                  this.val$media = var2;
               }

               @Override
               public void onConfirm() {
                  String var1 = this.val$media.getAvailablePath();
                  if (PictureMimeType.isHasHttp(var1)) {
                     this.this$0.showLoading();
                  }

                  DownloadFileUtils.saveLocalFile(this.this$0.getContext(), var1, this.val$media.getMimeType(), new OnCallbackListener<String>(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public void onCall(String var1) {
                        this.this$1.this$0.dismissLoading();
                        if (TextUtils.isEmpty(var1)) {
                           if (PictureMimeType.isHasAudio(this.this$1.val$media.getMimeType())) {
                              var1 = this.this$1.this$0.getString(R.string.ps_save_audio_error);
                           } else if (PictureMimeType.isHasVideo(this.this$1.val$media.getMimeType())) {
                              var1 = this.this$1.this$0.getString(R.string.ps_save_video_error);
                           } else {
                              var1 = this.this$1.this$0.getString(R.string.ps_save_image_error);
                           }

                           ToastUtils.showToast(this.this$1.this$0.getContext(), var1);
                        } else {
                           new PictureMediaScannerConnection(this.this$1.this$0.getActivity(), var1);
                           Context var2 = this.this$1.this$0.getContext();
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.this$1.this$0.getString(R.string.ps_save_success));
                           var3.append("\n");
                           var3.append(var1);
                           ToastUtils.showToast(var2, var3.toString());
                        }
                     }
                  });
               }
            });
      }
   }

   private void onKeyDownBackToMin() {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (this.isExternalPreview) {
            this.onExitPictureSelector();
         } else if (this.isInternalBottomPreview) {
            this.onBackCurrentFragment();
         } else if (this.config.isPreviewZoomEffect) {
            this.magicalView.backToMin();
         } else {
            this.onBackCurrentFragment();
         }
      }
   }

   private void previewFullScreenMode() {
      if (!this.isAnimationStart) {
         float var1 = this.titleBar.getTranslationY();
         float var4 = 0.0F;
         boolean var5;
         if (var1 == 0.0F) {
            var5 = true;
         } else {
            var5 = false;
         }

         AnimatorSet var8 = new AnimatorSet();
         if (var5) {
            var1 = 0.0F;
         } else {
            var1 = (float)(-this.titleBar.getHeight());
         }

         float var2;
         if (var5) {
            var2 = (float)(-this.titleBar.getHeight());
         } else {
            var2 = 0.0F;
         }

         float var3;
         if (var5) {
            var3 = 1.0F;
         } else {
            var3 = 0.0F;
         }

         if (!var5) {
            var4 = 1.0F;
         }

         for (int var6 = 0; var6 < this.mAnimViews.size(); var6++) {
            View var7 = this.mAnimViews.get(var6);
            var8.playTogether(new Animator[]{ObjectAnimator.ofFloat(var7, "alpha", new float[]{var3, var4})});
            if (var7 instanceof TitleBar) {
               var8.playTogether(new Animator[]{ObjectAnimator.ofFloat(var7, "translationY", new float[]{var1, var2})});
            }
         }

         var8.setDuration(350L);
         var8.start();
         this.isAnimationStart = true;
         var8.addListener(new AnimatorListenerAdapter(this) {
            final PictureSelectorPreviewFragment this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               this.this$0.isAnimationStart = false;
            }
         });
         if (var5) {
            this.showFullScreenStatusBar();
         } else {
            this.hideFullScreenStatusBar();
         }
      }
   }

   private void setMagicalViewBackgroundColor() {
      SelectMainStyle var1 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      if (StyleUtils.checkStyleValidity(var1.getPreviewBackgroundColor())) {
         this.magicalView.setBackgroundColor(var1.getPreviewBackgroundColor());
      } else {
         if (this.config.chooseMode != SelectMimeType.ofAudio()) {
            ArrayList var2 = this.mData;
            if (var2 == null || var2.size() <= 0 || !PictureMimeType.isHasAudio(this.mData.get(0).getMimeType())) {
               this.magicalView.setBackgroundColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_black));
               return;
            }
         }

         this.magicalView.setBackgroundColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_white));
      }
   }

   private void setMagicalViewParams(int var1, int var2, int var3) {
      this.magicalView.changeRealScreenHeight(var1, var2, true);
      int var4 = var3;
      if (this.isShowCamera) {
         var4 = var3 + 1;
      }

      ViewParams var5 = BuildRecycleItemViewParams.getItemViewParams(var4);
      if (var5 != null && var1 != 0 && var2 != 0) {
         this.magicalView.setViewParams(var5.left, var5.top, var5.width, var5.height, var1, var2);
      } else {
         this.magicalView.setViewParams(0, 0, 0, 0, var1, var2);
      }
   }

   private void showFullScreenStatusBar() {
      for (int var1 = 0; var1 < this.mAnimViews.size(); var1++) {
         this.mAnimViews.get(var1).setEnabled(false);
      }

      this.bottomNarBar.getEditor().setEnabled(false);
   }

   private void startAutoVideoPlay(int var1) {
      this.viewPager.post(new Runnable(this, var1) {
         final PictureSelectorPreviewFragment this$0;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$position = var2;
         }

         @Override
         public void run() {
            this.this$0.viewPageAdapter.startAutoVideoPlay(this.val$position);
         }
      });
   }

   public void addAminViews(View... var1) {
      Collections.addAll(this.mAnimViews, var1);
   }

   protected PicturePreviewAdapter createAdapter() {
      return new PicturePreviewAdapter();
   }

   public PicturePreviewAdapter getAdapter() {
      return this.viewPageAdapter;
   }

   @Override
   public String getFragmentTag() {
      return TAG;
   }

   @Override
   public int getResourceId() {
      int var1 = InjectResourceSource.getLayoutResource(this.getContext(), 2);
      return var1 != 0 ? var1 : R.layout.ps_fragment_preview;
   }

   public ViewPager2 getViewPager2() {
      return this.viewPager;
   }

   protected void initPreviewSelectGallery(ViewGroup var1) {
      SelectMainStyle var2 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      if (var2.isPreviewDisplaySelectGallery()) {
         this.mGalleryRecycle = new RecyclerView(this.getContext());
         if (StyleUtils.checkStyleValidity(var2.getAdapterPreviewGalleryBackgroundResource())) {
            this.mGalleryRecycle.setBackgroundResource(var2.getAdapterPreviewGalleryBackgroundResource());
         } else {
            this.mGalleryRecycle.setBackgroundResource(R.drawable.ps_preview_gallery_bg);
         }

         var1.addView(this.mGalleryRecycle);
         android.view.ViewGroup.LayoutParams var3 = this.mGalleryRecycle.getLayoutParams();
         if (var3 instanceof LayoutParams) {
            LayoutParams var4 = (LayoutParams)var3;
            var4.width = -1;
            var4.height = -2;
            var4.bottomToTop = R.id.bottom_nar_bar;
            var4.startToStart = 0;
            var4.endToEnd = 0;
         }

         WrapContentLinearLayoutManager var7 = new WrapContentLinearLayoutManager(this, this.getContext()) {
            final PictureSelectorPreviewFragment this$0;

            {
               this.this$0 = var1;
            }

            public void smoothScrollToPosition(RecyclerView var1, State var2, int var3) {
               super.smoothScrollToPosition(var1, var2, var3);
               LinearSmoothScroller var4 = new LinearSmoothScroller(this, var1.getContext()) {
                  final <unrepresentable> this$1;

                  {
                     this.this$1 = var1;
                  }

                  protected float calculateSpeedPerPixel(DisplayMetrics var1) {
                     return 300.0F / (float)var1.densityDpi;
                  }
               };
               var4.setTargetPosition(var3);
               this.startSmoothScroll(var4);
            }
         };
         ItemAnimator var5 = this.mGalleryRecycle.getItemAnimator();
         if (var5 != null) {
            ((SimpleItemAnimator)var5).setSupportsChangeAnimations(false);
         }

         if (this.mGalleryRecycle.getItemDecorationCount() == 0) {
            this.mGalleryRecycle.addItemDecoration(new HorizontalItemDecoration(Integer.MAX_VALUE, DensityUtil.dip2px(this.getContext(), 6.0F)));
         }

         var7.setOrientation(0);
         this.mGalleryRecycle.setLayoutManager(var7);
         if (SelectedManager.getSelectCount() > 0) {
            this.mGalleryRecycle.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(this.getContext(), R.anim.ps_anim_layout_fall_enter));
         }

         this.mGalleryAdapter = new PreviewGalleryAdapter(this.isInternalBottomPreview, SelectedManager.getSelectedResult());
         this.notifyGallerySelectMedia(this.mData.get(this.curPosition));
         this.mGalleryRecycle.setAdapter(this.mGalleryAdapter);
         this.mGalleryAdapter
            .setItemClickListener(
               new PreviewGalleryAdapter.OnItemClickListener(this) {
                  final PictureSelectorPreviewFragment this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void onItemClick(int var1, LocalMedia var2, View var3) {
                     String var4;
                     if (TextUtils.isEmpty(this.this$0.config.defaultAlbumName)) {
                        var4 = this.this$0.getString(R.string.ps_camera_roll);
                     } else {
                        var4 = this.this$0.config.defaultAlbumName;
                     }

                     if (this.this$0.isInternalBottomPreview
                        || TextUtils.equals(this.this$0.currentAlbum, var4)
                        || TextUtils.equals(var2.getParentFolderName(), this.this$0.currentAlbum)) {
                        if (!this.this$0.isInternalBottomPreview) {
                           if (this.this$0.isShowCamera) {
                              var1 = var2.position - 1;
                           } else {
                              var1 = var2.position;
                           }
                        }

                        if (var1 == this.this$0.viewPager.getCurrentItem() && var2.isChecked()) {
                           return;
                        }

                        if (this.this$0.viewPager.getAdapter() != null) {
                           this.this$0.viewPager.setAdapter(null);
                           this.this$0.viewPager.setAdapter(this.this$0.viewPageAdapter);
                        }

                        this.this$0.viewPager.setCurrentItem(var1, false);
                        this.this$0.notifyGallerySelectMedia(var2);
                        this.this$0.viewPager.post(new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final int val$newPosition;

                           {
                              this.this$1 = var1;
                              this.val$newPosition = var2;
                           }

                           @Override
                           public void run() {
                              if (this.this$1.this$0.config.isPreviewZoomEffect) {
                                 this.this$1.this$0.viewPageAdapter.setVideoPlayButtonUI(this.val$newPosition);
                              }
                           }
                        });
                     }
                  }
               }
            );
         if (SelectedManager.getSelectCount() > 0) {
            this.mGalleryRecycle.setVisibility(0);
         } else {
            this.mGalleryRecycle.setVisibility(4);
         }

         this.addAminViews(this.mGalleryRecycle);
         ItemTouchHelper var6 = new ItemTouchHelper(
            new Callback(this) {
               final PictureSelectorPreviewFragment this$0;

               {
                  this.this$0 = var1;
               }

               public void clearView(RecyclerView var1, ViewHolder var2) {
                  var2.itemView.setAlpha(1.0F);
                  boolean var5 = this.this$0.needScaleSmall;
                  int var3 = 0;
                  if (var5) {
                     this.this$0.needScaleSmall = false;
                     AnimatorSet var6 = new AnimatorSet();
                     var6.playTogether(
                        new Animator[]{
                           ObjectAnimator.ofFloat(var2.itemView, "scaleX", new float[]{1.1F, 1.0F}),
                           ObjectAnimator.ofFloat(var2.itemView, "scaleY", new float[]{1.1F, 1.0F})
                        }
                     );
                     var6.setInterpolator(new LinearInterpolator());
                     var6.setDuration(50L);
                     var6.start();
                     var6.addListener(new AnimatorListenerAdapter(this) {
                        final <unrepresentable> this$1;

                        {
                           this.this$1 = var1;
                        }

                        public void onAnimationEnd(Animator var1) {
                           this.this$1.this$0.needScaleBig = true;
                        }
                     });
                  }

                  super.clearView(var1, var2);
                  this.this$0.mGalleryAdapter.notifyItemChanged(var2.getAbsoluteAdapterPosition());
                  if (this.this$0.isInternalBottomPreview) {
                     int var4 = this.this$0.mGalleryAdapter.getLastCheckPosition();
                     if (this.this$0.viewPager.getCurrentItem() != var4 && var4 != -1) {
                        if (this.this$0.viewPager.getAdapter() != null) {
                           this.this$0.viewPager.setAdapter(null);
                           this.this$0.viewPager.setAdapter(this.this$0.viewPageAdapter);
                        }

                        this.this$0.viewPager.setCurrentItem(var4, false);
                     }
                  }

                  if (PictureSelectionConfig.selectorStyle.getSelectMainStyle().isSelectNumberStyle()
                     && !ActivityCompatHelper.isDestroy(this.this$0.getActivity())) {
                     for (List var7 = this.this$0.getActivity().getSupportFragmentManager().getFragments(); var3 < var7.size(); var3++) {
                        Fragment var8 = (Fragment)var7.get(var3);
                        if (var8 instanceof PictureCommonFragment) {
                           ((PictureCommonFragment)var8).sendChangeSubSelectPositionEvent(true);
                        }
                     }
                  }
               }

               public long getAnimationDuration(RecyclerView var1, int var2, float var3, float var4) {
                  return super.getAnimationDuration(var1, var2, var3, var4);
               }

               public int getMovementFlags(RecyclerView var1, ViewHolder var2) {
                  var2.itemView.setAlpha(0.7F);
                  return makeMovementFlags(12, 0);
               }

               public boolean isLongPressDragEnabled() {
                  return true;
               }

               public void onChildDraw(Canvas var1, RecyclerView var2, ViewHolder var3, float var4, float var5, int var6, boolean var7) {
                  if (this.this$0.needScaleBig) {
                     this.this$0.needScaleBig = false;
                     AnimatorSet var8 = new AnimatorSet();
                     var8.playTogether(
                        new Animator[]{
                           ObjectAnimator.ofFloat(var3.itemView, "scaleX", new float[]{1.0F, 1.1F}),
                           ObjectAnimator.ofFloat(var3.itemView, "scaleY", new float[]{1.0F, 1.1F})
                        }
                     );
                     var8.setDuration(50L);
                     var8.setInterpolator(new LinearInterpolator());
                     var8.start();
                     var8.addListener(new AnimatorListenerAdapter(this) {
                        final <unrepresentable> this$1;

                        {
                           this.this$1 = var1;
                        }

                        public void onAnimationEnd(Animator var1) {
                           this.this$1.this$0.needScaleSmall = true;
                        }
                     });
                  }

                  super.onChildDraw(var1, var2, var3, var4, var5, var6, var7);
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               public boolean onMove(RecyclerView var1, ViewHolder var2, ViewHolder var3) {
                  Exception var10000;
                  label76: {
                     int var4;
                     int var7;
                     try {
                        var4 = var2.getAbsoluteAdapterPosition();
                        var7 = var3.getAbsoluteAdapterPosition();
                     } catch (Exception var13) {
                        var10000 = var13;
                        boolean var10001 = false;
                        break label76;
                     }

                     if (var4 < var7) {
                        int var5 = var4;

                        while (var5 < var7) {
                           try {
                              var14 = this.this$0.mGalleryAdapter.getData();
                           } catch (Exception var10) {
                              var10000 = var10;
                              boolean var19 = false;
                              break label76;
                           }

                           int var6 = var5 + 1;

                           try {
                              Collections.swap(var14, var5, var6);
                              Collections.swap(SelectedManager.getSelectedResult(), var5, var6);
                              if (this.this$0.isInternalBottomPreview) {
                                 Collections.swap(this.this$0.mData, var5, var6);
                              }
                           } catch (Exception var12) {
                              var10000 = var12;
                              boolean var20 = false;
                              break label76;
                           }

                           var5 = var6;
                        }
                     } else {
                        for (int var17 = var4; var17 > var7; var17--) {
                           try {
                              var15 = this.this$0.mGalleryAdapter.getData();
                           } catch (Exception var9) {
                              var10000 = var9;
                              boolean var21 = false;
                              break label76;
                           }

                           int var18 = var17 - 1;

                           try {
                              Collections.swap(var15, var17, var18);
                              Collections.swap(SelectedManager.getSelectedResult(), var17, var18);
                              if (this.this$0.isInternalBottomPreview) {
                                 Collections.swap(this.this$0.mData, var17, var18);
                              }
                           } catch (Exception var11) {
                              var10000 = var11;
                              boolean var22 = false;
                              break label76;
                           }
                        }
                     }

                     try {
                        this.this$0.mGalleryAdapter.notifyItemMoved(var4, var7);
                        return true;
                     } catch (Exception var8) {
                        var10000 = var8;
                        boolean var23 = false;
                     }
                  }

                  Exception var16 = var10000;
                  var16.printStackTrace();
                  return true;
               }

               public void onSelectedChanged(ViewHolder var1, int var2) {
                  super.onSelectedChanged(var1, var2);
               }

               public void onSwiped(ViewHolder var1, int var2) {
               }
            }
         );
         var6.attachToRecyclerView(this.mGalleryRecycle);
         this.mGalleryAdapter.setItemLongClickListener(new PreviewGalleryAdapter.OnItemLongClickListener(this, var6) {
            final PictureSelectorPreviewFragment this$0;
            final ItemTouchHelper val$mItemTouchHelper;

            {
               this.this$0 = var1;
               this.val$mItemTouchHelper = var2;
            }

            @Override
            public void onItemLongClick(ViewHolder var1, int var2, View var3) {
               ((Vibrator)this.this$0.getActivity().getSystemService("vibrator")).vibrate(50L);
               if (this.this$0.mGalleryAdapter.getItemCount() != this.this$0.config.maxSelectNum) {
                  this.val$mItemTouchHelper.startDrag(var1);
               } else {
                  if (var1.getLayoutPosition() != this.this$0.mGalleryAdapter.getItemCount() - 1) {
                     this.val$mItemTouchHelper.startDrag(var1);
                  }
               }
            }
         });
      }
   }

   protected boolean isSelected(LocalMedia var1) {
      return SelectedManager.getSelectedResult().contains(var1);
   }

   public void notifySelectNumberStyle(LocalMedia var1) {
      if (PictureSelectionConfig.selectorStyle.getSelectMainStyle().isPreviewSelectNumberStyle()
         && PictureSelectionConfig.selectorStyle.getSelectMainStyle().isSelectNumberStyle()) {
         this.tvSelected.setText("");

         for (int var2 = 0; var2 < SelectedManager.getSelectCount(); var2++) {
            LocalMedia var3 = SelectedManager.getSelectedResult().get(var2);
            if (TextUtils.equals(var3.getPath(), var1.getPath()) || var3.getId() == var1.getId()) {
               var1.setNum(var3.getNum());
               var3.setPosition(var1.getPosition());
               this.tvSelected.setText(ValueOf.toString(var1.getNum()));
            }
         }
      }
   }

   @Override
   public void onCheckOriginalChange() {
      this.bottomNarBar.setOriginalCheck();
   }

   @Override
   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      if (this.isHasMagicalEffect()) {
         int var3 = this.mData.size();
         int var2 = this.curPosition;
         if (var3 > var2) {
            int[] var5 = this.getRealSizeFromMedia(this.mData.get(var2));
            if (this.isShowCamera) {
               var2 = this.curPosition + 1;
            } else {
               var2 = this.curPosition;
            }

            ViewParams var4 = BuildRecycleItemViewParams.getItemViewParams(var2);
            if (var4 != null && var5[0] != 0 && var5[1] != 0) {
               this.magicalView.setViewParams(var4.left, var4.top, var4.width, var4.height, var5[0], var5[1]);
               this.magicalView.resetStart();
            } else {
               this.magicalView.setViewParams(0, 0, 0, 0, var5[0], var5[1]);
               this.magicalView.resetStartNormal(var5[0], var5[1], false);
            }
         }
      }
   }

   @Override
   public Animation onCreateAnimation(int var1, boolean var2, int var3) {
      if (this.isHasMagicalEffect()) {
         return null;
      } else {
         PictureWindowAnimationStyle var4 = PictureSelectionConfig.selectorStyle.getWindowAnimationStyle();
         if (var4.activityPreviewEnterAnimation != 0 && var4.activityPreviewExitAnimation != 0) {
            FragmentActivity var5 = this.getActivity();
            if (var2) {
               var1 = var4.activityPreviewEnterAnimation;
            } else {
               var1 = var4.activityPreviewExitAnimation;
            }

            Animation var7 = AnimationUtils.loadAnimation(var5, var1);
            if (var2) {
               this.onEnterFragment();
            } else {
               this.onExitFragment();
            }

            return var7;
         } else {
            return super.onCreateAnimation(var1, var2, var3);
         }
      }
   }

   @Override
   public void onCreateLoader() {
      if (!this.isExternalPreview) {
         if (PictureSelectionConfig.loaderFactory != null) {
            this.mLoader = PictureSelectionConfig.loaderFactory.onCreateLoader();
            if (this.mLoader == null) {
               StringBuilder var1 = new StringBuilder();
               var1.append("No available ");
               var1.append(IBridgeMediaLoader.class);
               var1.append(" loader found");
               throw new NullPointerException(var1.toString());
            }
         } else {
            Object var2;
            if (this.config.isPageStrategy) {
               var2 = new LocalMediaPageLoader();
            } else {
               var2 = new LocalMediaLoader();
            }

            this.mLoader = (IBridgeMediaLoader)var2;
         }

         this.mLoader.initConfig(this.getContext(), this.config);
      }
   }

   @Override
   public void onDestroy() {
      PicturePreviewAdapter var1 = this.viewPageAdapter;
      if (var1 != null) {
         var1.destroy();
      }

      ViewPager2 var2 = this.viewPager;
      if (var2 != null) {
         var2.unregisterOnPageChangeCallback(this.pageChangeCallback);
      }

      super.onDestroy();
   }

   @Override
   public void onEditMedia(Intent var1) {
      if (this.mData.size() > this.viewPager.getCurrentItem()) {
         LocalMedia var3 = this.mData.get(this.viewPager.getCurrentItem());
         Uri var2 = Crop.getOutput(var1);
         String var4;
         if (var2 != null) {
            var4 = var2.getPath();
         } else {
            var4 = "";
         }

         var3.setCutPath(var4);
         var3.setCropImageWidth(Crop.getOutputImageWidth(var1));
         var3.setCropImageHeight(Crop.getOutputImageHeight(var1));
         var3.setCropOffsetX(Crop.getOutputImageOffsetX(var1));
         var3.setCropOffsetY(Crop.getOutputImageOffsetY(var1));
         var3.setCropResultAspectRatio(Crop.getOutputCropAspectRatio(var1));
         var3.setCut(TextUtils.isEmpty(var3.getCutPath()) ^ true);
         var3.setCustomData(Crop.getOutputCustomExtraData(var1));
         var3.setEditorImage(var3.isCut());
         var3.setSandboxPath(var3.getCutPath());
         if (SelectedManager.getSelectedResult().contains(var3)) {
            LocalMedia var5 = var3.getCompareLocalMedia();
            if (var5 != null) {
               var5.setCutPath(var3.getCutPath());
               var5.setCut(var3.isCut());
               var5.setEditorImage(var3.isEditorImage());
               var5.setCustomData(var3.getCustomData());
               var5.setSandboxPath(var3.getCutPath());
               var5.setCropImageWidth(Crop.getOutputImageWidth(var1));
               var5.setCropImageHeight(Crop.getOutputImageHeight(var1));
               var5.setCropOffsetX(Crop.getOutputImageOffsetX(var1));
               var5.setCropOffsetY(Crop.getOutputImageOffsetY(var1));
               var5.setCropResultAspectRatio(Crop.getOutputCropAspectRatio(var1));
            }

            this.sendFixedSelectedChangeEvent(var3);
         } else {
            this.confirmSelect(var3, false);
         }

         this.viewPageAdapter.notifyItemChanged(this.viewPager.getCurrentItem());
         this.notifyGallerySelectMedia(var3);
      }
   }

   @Override
   public void onExitFragment() {
      if (this.config.isPreviewFullScreenMode) {
         this.hideFullScreenStatusBar();
      }
   }

   @Override
   public void onKeyBackFragmentFinish() {
      this.onKeyDownBackToMin();
   }

   @Override
   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putInt("com.luck.picture.lib.current_page", this.mPage);
      var1.putLong("com.luck.picture.lib.current_bucketId", this.mBucketId);
      var1.putInt("com.luck.picture.lib.current_preview_position", this.curPosition);
      var1.putInt("com.luck.picture.lib.current_album_total", this.totalNum);
      var1.putBoolean("com.luck.picture.lib.external_preview", this.isExternalPreview);
      var1.putBoolean("com.luck.picture.lib.external_preview_display_delete", this.isDisplayDelete);
      var1.putBoolean("com.luck.picture.lib.display_camera", this.isShowCamera);
      var1.putBoolean("com.luck.picture.lib.bottom_preview", this.isInternalBottomPreview);
      var1.putString("com.luck.picture.lib.current_album_name", this.currentAlbum);
      SelectedManager.addSelectedPreviewResult(this.mData);
   }

   @Override
   public void onSelectedChange(boolean var1, LocalMedia var2) {
      this.tvSelected.setSelected(SelectedManager.getSelectedResult().contains(var2));
      this.bottomNarBar.setSelectedChange();
      this.completeSelectView.setSelectedChange(true);
      this.notifySelectNumberStyle(var2);
      this.notifyPreviewGalleryData(var1, var2);
   }

   @Override
   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      this.reStartSavedInstance(var2);
      boolean var3;
      if (var2 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isSaveInstanceState = var3;
      this.screenWidth = DensityUtil.getRealScreenWidth(this.getContext());
      this.screenHeight = DensityUtil.getScreenHeight(this.getContext());
      this.titleBar = (PreviewTitleBar)var1.findViewById(R.id.title_bar);
      this.tvSelected = (TextView)var1.findViewById(R.id.ps_tv_selected);
      this.tvSelectedWord = (TextView)var1.findViewById(R.id.ps_tv_selected_word);
      this.selectClickArea = var1.findViewById(R.id.select_click_area);
      this.completeSelectView = (CompleteSelectView)var1.findViewById(R.id.ps_complete_select);
      this.magicalView = (MagicalView)var1.findViewById(R.id.magical);
      this.viewPager = new ViewPager2(this.getContext());
      this.bottomNarBar = (PreviewBottomNavBar)var1.findViewById(R.id.bottom_nar_bar);
      this.magicalView.setMagicalContent(this.viewPager);
      this.setMagicalViewBackgroundColor();
      this.addAminViews(this.titleBar, this.tvSelected, this.tvSelectedWord, this.selectClickArea, this.completeSelectView, this.bottomNarBar);
      this.onCreateLoader();
      this.initTitleBar();
      this.initViewPagerData(this.mData);
      if (this.isExternalPreview) {
         this.externalPreviewStyle();
      } else {
         this.initBottomNavBar();
         this.initPreviewSelectGallery((ViewGroup)var1);
         this.initComplete();
      }

      this.iniMagicalView();
   }

   @Override
   public void reStartSavedInstance(Bundle var1) {
      if (var1 != null) {
         this.mPage = var1.getInt("com.luck.picture.lib.current_page", 1);
         this.mBucketId = var1.getLong("com.luck.picture.lib.current_bucketId", -1L);
         this.curPosition = var1.getInt("com.luck.picture.lib.current_preview_position", this.curPosition);
         this.isShowCamera = var1.getBoolean("com.luck.picture.lib.display_camera", this.isShowCamera);
         this.totalNum = var1.getInt("com.luck.picture.lib.current_album_total", this.totalNum);
         this.isExternalPreview = var1.getBoolean("com.luck.picture.lib.external_preview", this.isExternalPreview);
         this.isDisplayDelete = var1.getBoolean("com.luck.picture.lib.external_preview_display_delete", this.isDisplayDelete);
         this.isInternalBottomPreview = var1.getBoolean("com.luck.picture.lib.bottom_preview", this.isInternalBottomPreview);
         this.currentAlbum = var1.getString("com.luck.picture.lib.current_album_name", "");
         if (this.mData.size() == 0) {
            this.mData.addAll(new ArrayList<>(SelectedManager.getSelectedPreviewResult()));
         }
      }
   }

   @Override
   public void sendChangeSubSelectPositionEvent(boolean var1) {
      if (PictureSelectionConfig.selectorStyle.getSelectMainStyle().isPreviewSelectNumberStyle()
         && PictureSelectionConfig.selectorStyle.getSelectMainStyle().isSelectNumberStyle()) {
         int var2 = 0;

         while (var2 < SelectedManager.getSelectCount()) {
            LocalMedia var3 = SelectedManager.getSelectedResult().get(var2);
            var3.setNum(++var2);
         }
      }
   }

   public void setExternalPreviewData(int var1, int var2, ArrayList<LocalMedia> var3, boolean var4) {
      this.mData = var3;
      this.totalNum = var2;
      this.curPosition = var1;
      this.isDisplayDelete = var4;
      this.isExternalPreview = true;
      PictureSelectionConfig.getInstance().isPreviewZoomEffect = false;
   }

   public void setInternalPreviewData(boolean var1, String var2, boolean var3, int var4, int var5, int var6, long var7, ArrayList<LocalMedia> var9) {
      this.mPage = var6;
      this.mBucketId = var7;
      this.mData = var9;
      this.totalNum = var5;
      this.curPosition = var4;
      this.currentAlbum = var2;
      this.isShowCamera = var3;
      this.isInternalBottomPreview = var1;
   }

   protected void setMagicalViewAction() {
      this.magicalView.setOnMojitoViewCallback(new OnMagicalViewCallback(this) {
         final PictureSelectorPreviewFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onBackgroundAlpha(float var1) {
            for (int var2 = 0; var2 < this.this$0.mAnimViews.size(); var2++) {
               if (!(this.this$0.mAnimViews.get(var2) instanceof TitleBar)) {
                  this.this$0.mAnimViews.get(var2).setAlpha(var1);
               }
            }
         }

         @Override
         public void onBeginBackMinAnim() {
            BasePreviewHolder var1 = this.this$0.viewPageAdapter.getCurrentHolder(this.this$0.viewPager.getCurrentItem());
            if (var1 != null) {
               if (var1.coverImageView.getVisibility() == 8) {
                  var1.coverImageView.setVisibility(0);
               }

               if (var1 instanceof PreviewVideoHolder) {
                  PreviewVideoHolder var2 = (PreviewVideoHolder)var1;
                  if (var2.ivPlayButton.getVisibility() == 0) {
                     var2.ivPlayButton.setVisibility(8);
                  }
               }
            }
         }

         @Override
         public void onBeginBackMinMagicalFinish(boolean var1) {
            int var2;
            if (this.this$0.isShowCamera) {
               var2 = this.this$0.curPosition + 1;
            } else {
               var2 = this.this$0.curPosition;
            }

            ViewParams var3 = BuildRecycleItemViewParams.getItemViewParams(var2);
            if (var3 != null) {
               BasePreviewHolder var4 = this.this$0.viewPageAdapter.getCurrentHolder(this.this$0.viewPager.getCurrentItem());
               if (var4 != null) {
                  var4.coverImageView.getLayoutParams().width = var3.width;
                  var4.coverImageView.getLayoutParams().height = var3.height;
                  var4.coverImageView.setScaleType(ScaleType.CENTER_CROP);
               }
            }
         }

         @Override
         public void onBeginMagicalAnimComplete(MagicalView var1, boolean var2) {
            BasePreviewHolder var5 = this.this$0.viewPageAdapter.getCurrentHolder(this.this$0.viewPager.getCurrentItem());
            if (var5 != null) {
               LocalMedia var6 = this.this$0.mData.get(this.this$0.viewPager.getCurrentItem());
               int var3;
               int var4;
               if (var6.isCut() && var6.getCropImageWidth() > 0 && var6.getCropImageHeight() > 0) {
                  var3 = var6.getCropImageWidth();
                  var4 = var6.getCropImageHeight();
               } else {
                  var3 = var6.getWidth();
                  var4 = var6.getHeight();
               }

               if (MediaUtils.isLongImage(var3, var4)) {
                  var5.coverImageView.setScaleType(ScaleType.CENTER_CROP);
               } else {
                  var5.coverImageView.setScaleType(ScaleType.FIT_CENTER);
               }

               if (var5 instanceof PreviewVideoHolder) {
                  PreviewVideoHolder var7 = (PreviewVideoHolder)var5;
                  if (this.this$0.config.isAutoVideoPlay) {
                     PictureSelectorPreviewFragment var8 = this.this$0;
                     var8.startAutoVideoPlay(var8.viewPager.getCurrentItem());
                  } else if (var7.ivPlayButton.getVisibility() == 8) {
                     var7.ivPlayButton.setVisibility(0);
                  }
               }
            }
         }

         @Override
         public void onMagicalViewFinish() {
            this.this$0.onBackCurrentFragment();
         }
      });
   }

   private class MyOnPreviewEventListener implements BasePreviewHolder.OnPreviewEventListener {
      final PictureSelectorPreviewFragment this$0;

      private MyOnPreviewEventListener(PictureSelectorPreviewFragment var1) {
         this.this$0 = var1;
      }

      @Override
      public void onBackPressed() {
         if (this.this$0.config.isPreviewFullScreenMode) {
            this.this$0.previewFullScreenMode();
         } else if (this.this$0.isExternalPreview) {
            this.this$0.handleExternalPreviewBack();
         } else if (!this.this$0.isInternalBottomPreview && this.this$0.config.isPreviewZoomEffect) {
            this.this$0.magicalView.backToMin();
         } else {
            this.this$0.onBackCurrentFragment();
         }
      }

      @Override
      public void onLoadComplete(int var1, int var2, OnCallbackListener<Boolean> var3) {
         boolean var6 = this.this$0.isSaveInstanceState;
         byte var5 = 0;
         if (!var6 && !this.this$0.isFirstLoaded && !this.this$0.isInternalBottomPreview && !this.this$0.isExternalPreview) {
            var3.onCall(this.this$0.config.isPreviewZoomEffect);
            if (this.this$0.config.isPreviewZoomEffect) {
               this.this$0.isFirstLoaded = true;
               this.this$0.magicalView.changeRealScreenHeight(var1, var2, false);
               int var4;
               if (this.this$0.isShowCamera) {
                  var4 = this.this$0.curPosition + 1;
               } else {
                  var4 = this.this$0.curPosition;
               }

               ViewParams var8 = BuildRecycleItemViewParams.getItemViewParams(var4);
               if (var8 == null) {
                  this.this$0.magicalView.startNormal(var1, var2, false);
                  this.this$0.magicalView.setBackgroundAlpha(1.0F);

                  for (int var7 = var5; var7 < this.this$0.mAnimViews.size(); var7++) {
                     this.this$0.mAnimViews.get(var7).setAlpha(1.0F);
                  }
               } else {
                  this.this$0.magicalView.setViewParams(var8.left, var8.top, var8.width, var8.height, var1, var2);
                  this.this$0.magicalView.start(false);
               }

               ObjectAnimator.ofFloat(this.this$0.viewPager, "alpha", new float[]{0.0F, 1.0F}).setDuration(50L).start();
            }
         } else {
            var3.onCall(false);
         }
      }

      @Override
      public void onLoadError() {
         if (!this.this$0.isFirstLoaded && !this.this$0.isInternalBottomPreview && this.this$0.config.isPreviewZoomEffect) {
            this.this$0.isFirstLoaded = true;
            this.this$0.viewPager.setAlpha(1.0F);
            MagicalView var2 = this.this$0.magicalView;
            int var1 = 0;
            var2.startNormal(0, 0, false);
            this.this$0.magicalView.setBackgroundAlpha(1.0F);

            while (var1 < this.this$0.mAnimViews.size()) {
               this.this$0.mAnimViews.get(var1).setAlpha(1.0F);
               var1++;
            }
         }
      }

      @Override
      public void onLongPressDownload(LocalMedia var1) {
         if (!this.this$0.config.isHidePreviewDownload) {
            if (this.this$0.isExternalPreview) {
               this.this$0.onExternalLongPressDownload(var1);
            }
         }
      }

      @Override
      public void onPreviewVideoTitle(String var1) {
         if (TextUtils.isEmpty(var1)) {
            PreviewTitleBar var3 = this.this$0.titleBar;
            StringBuilder var2 = new StringBuilder();
            var2.append(this.this$0.curPosition + 1);
            var2.append("/");
            var2.append(this.this$0.totalNum);
            var3.setTitle(var2.toString());
         } else {
            this.this$0.titleBar.setTitle(var1);
         }
      }
   }
}
