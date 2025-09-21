package com.luck.picture.lib;

import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.RecyclerView.ItemAnimator;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.animators.AlphaInAnimationAdapter;
import com.luck.picture.lib.animators.SlideInBottomAnimationAdapter;
import com.luck.picture.lib.basic.FragmentInjectManager;
import com.luck.picture.lib.basic.IPictureSelectorEvent;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.InjectResourceSource;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.dialog.AlbumListPopWindow;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnAlbumItemClickListener;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.interfaces.OnRecyclerViewPreloadMoreListener;
import com.luck.picture.lib.interfaces.OnRecyclerViewScrollListener;
import com.luck.picture.lib.interfaces.OnRecyclerViewScrollStateListener;
import com.luck.picture.lib.interfaces.OnRequestPermissionListener;
import com.luck.picture.lib.loader.IBridgeMediaLoader;
import com.luck.picture.lib.loader.LocalMediaLoader;
import com.luck.picture.lib.loader.LocalMediaPageLoader;
import com.luck.picture.lib.magical.BuildRecycleItemViewParams;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.luck.picture.lib.permissions.PermissionResultCallback;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.AnimUtils;
import com.luck.picture.lib.utils.DateUtils;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.DoubleUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.StyleUtils;
import com.luck.picture.lib.utils.ToastUtils;
import com.luck.picture.lib.utils.ValueOf;
import com.luck.picture.lib.widget.BottomNavBar;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.luck.picture.lib.widget.SlideSelectTouchListener;
import com.luck.picture.lib.widget.SlideSelectionHandler;
import com.luck.picture.lib.widget.TitleBar;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class PictureSelectorFragment extends PictureCommonFragment implements OnRecyclerViewPreloadMoreListener, IPictureSelectorEvent {
   private static final Object LOCK = new Object();
   private static final int SELECT_ANIM_DURATION = 135;
   public static final String TAG = "PictureSelectorFragment";
   private AlbumListPopWindow albumListPopWindow;
   private int allFolderSize;
   private BottomNavBar bottomNarBar;
   private CompleteSelectView completeSelectView;
   private int currentPosition;
   private long intervalClickTime = 0L;
   private boolean isCameraCallback;
   private boolean isDisplayCamera;
   private boolean isMemoryRecycling;
   private PictureImageGridAdapter mAdapter;
   private SlideSelectTouchListener mDragSelectTouchListener;
   private RecyclerPreloadView mRecycler;
   private TitleBar titleBar;
   private TextView tvCurrentDataTime;
   private TextView tvDataEmpty;

   public PictureSelectorFragment() {
      this.currentPosition = -1;
   }

   private void addAlbumPopWindowAction() {
      this.albumListPopWindow
         .setOnIBridgeAlbumWidget(
            new OnAlbumItemClickListener(this) {
               final PictureSelectorFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onItemClick(int var1, LocalMediaFolder var2) {
                  PictureSelectorFragment var6 = this.this$0;
                  boolean var5;
                  if (var6.config.isDisplayCamera && var2.getBucketId() == -1L) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  var6.isDisplayCamera = var5;
                  this.this$0.mAdapter.setDisplayCamera(this.this$0.isDisplayCamera);
                  this.this$0.titleBar.setTitle(var2.getFolderName());
                  LocalMediaFolder var7 = SelectedManager.getCurrentLocalMediaFolder();
                  long var3 = var7.getBucketId();
                  if (this.this$0.config.isPageStrategy) {
                     if (var2.getBucketId() != var3) {
                        var7.setData(this.this$0.mAdapter.getData());
                        var7.setCurrentDataPage(this.this$0.mPage);
                        var7.setHasMore(this.this$0.mRecycler.isEnabledLoadMore());
                        if (var2.getData().size() > 0 && !var2.isHasMore()) {
                           this.this$0.setAdapterData(var2.getData());
                           this.this$0.mPage = var2.getCurrentDataPage();
                           this.this$0.mRecycler.setEnabledLoadMore(var2.isHasMore());
                           this.this$0.mRecycler.smoothScrollToPosition(0);
                        } else {
                           this.this$0.mPage = 1;
                           if (PictureSelectionConfig.loaderDataEngine != null) {
                              PictureSelectionConfig.loaderDataEngine
                                 .loadFirstPageMediaData(
                                    this.this$0.getContext(),
                                    var2.getBucketId(),
                                    this.this$0.mPage,
                                    this.this$0.config.pageSize,
                                    new OnQueryDataResultListener<LocalMedia>(this) {
                                       final <unrepresentable> this$1;

                                       {
                                          this.this$1 = var1;
                                       }

                                       @Override
                                       public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                                          this.this$1.this$0.handleSwitchAlbum(var1, var2);
                                       }
                                    }
                                 );
                           } else {
                              this.this$0
                                 .mLoader
                                 .loadPageMediaData(
                                    var2.getBucketId(), this.this$0.mPage, this.this$0.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
                                       final <unrepresentable> this$1;

                                       {
                                          this.this$1 = var1;
                                       }

                                       @Override
                                       public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                                          this.this$1.this$0.handleSwitchAlbum(var1, var2);
                                       }
                                    }
                                 );
                           }
                        }
                     }
                  } else if (var2.getBucketId() != var3) {
                     this.this$0.setAdapterData(var2.getData());
                     this.this$0.mRecycler.smoothScrollToPosition(0);
                  }

                  SelectedManager.setCurrentLocalMediaFolder(var2);
                  this.this$0.albumListPopWindow.dismiss();
                  if (this.this$0.mDragSelectTouchListener != null && this.this$0.config.isFastSlidingSelect) {
                     this.this$0.mDragSelectTouchListener.setRecyclerViewHeaderCount(this.this$0.mAdapter.isDisplayCamera());
                  }
               }
            }
         );
   }

   private void addRecyclerAction() {
      this.mAdapter.setOnItemClickListener(new PictureImageGridAdapter.OnItemClickListener(this) {
         final PictureSelectorFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onItemClick(View var1, int var2, LocalMedia var3) {
            if (this.this$0.config.selectionMode == 1 && this.this$0.config.isDirectReturnSingle) {
               SelectedManager.clearSelectResult();
               if (this.this$0.confirmSelect(var3, false) == 0) {
                  this.this$0.dispatchTransformResult();
               }
            } else {
               if (DoubleUtils.isFastDoubleClick()) {
                  return;
               }

               this.this$0.onStartPreview(var2, false);
            }
         }

         @Override
         public void onItemLongClick(View var1, int var2) {
            if (this.this$0.mDragSelectTouchListener != null && this.this$0.config.isFastSlidingSelect) {
               ((Vibrator)this.this$0.getActivity().getSystemService("vibrator")).vibrate(50L);
               this.this$0.mDragSelectTouchListener.startSlideSelection(var2);
            }
         }

         @Override
         public int onSelected(View var1, int var2, LocalMedia var3) {
            var2 = this.this$0.confirmSelect(var3, var1.isSelected());
            if (var2 == 0) {
               var1.startAnimation(AnimationUtils.loadAnimation(this.this$0.getContext(), R.anim.ps_anim_modal_in));
            }

            return var2;
         }

         @Override
         public void openCameraClick() {
            if (!DoubleUtils.isFastDoubleClick()) {
               this.this$0.openSelectedCamera();
            }
         }
      });
      this.mRecycler.setOnRecyclerViewScrollStateListener(new OnRecyclerViewScrollStateListener(this) {
         final PictureSelectorFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onScrollFast() {
            if (PictureSelectionConfig.imageEngine != null) {
               PictureSelectionConfig.imageEngine.pauseRequests(this.this$0.getContext());
            }
         }

         @Override
         public void onScrollSlow() {
            if (PictureSelectionConfig.imageEngine != null) {
               PictureSelectionConfig.imageEngine.resumeRequests(this.this$0.getContext());
            }
         }
      });
      this.mRecycler.setOnRecyclerViewScrollListener(new OnRecyclerViewScrollListener(this) {
         final PictureSelectorFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onScrollStateChanged(int var1) {
            if (var1 == 1) {
               this.this$0.showCurrentMediaCreateTimeUI();
            } else if (var1 == 0) {
               this.this$0.hideCurrentMediaCreateTimeUI();
            }
         }

         @Override
         public void onScrolled(int var1, int var2) {
            this.this$0.setCurrentMediaCreateTimeText();
         }
      });
      if (this.config.isFastSlidingSelect) {
         SlideSelectionHandler var1 = new SlideSelectionHandler(new SlideSelectionHandler.ISelectionHandler(this, new HashSet()) {
            final PictureSelectorFragment this$0;
            final HashSet val$selectedPosition;

            {
               this.this$0 = var1;
               this.val$selectedPosition = var2;
            }

            @Override
            public void changeSelection(int var1, int var2, boolean var3, boolean var4) {
               ArrayList var5 = this.this$0.mAdapter.getData();
               if (var5.size() != 0 && var1 <= var5.size()) {
                  LocalMedia var8 = (LocalMedia)var5.get(var1);
                  var1 = this.this$0.confirmSelect(var8, SelectedManager.getSelectedResult().contains(var8));
                  SlideSelectTouchListener var9 = this.this$0.mDragSelectTouchListener;
                  if (var1 != -1) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  var9.setActive(var3);
               }
            }

            public HashSet<Integer> getSelection() {
               for (int var1 = 0; var1 < SelectedManager.getSelectCount(); var1++) {
                  LocalMedia var2 = SelectedManager.getSelectedResult().get(var1);
                  this.val$selectedPosition.add(var2.position);
               }

               return this.val$selectedPosition;
            }
         });
         SlideSelectTouchListener var2 = new SlideSelectTouchListener().setRecyclerViewHeaderCount(this.mAdapter.isDisplayCamera()).withSelectListener(var1);
         this.mDragSelectTouchListener = var2;
         this.mRecycler.addOnItemTouchListener(var2);
      }
   }

   private void beginLoadData() {
      this.onPermissionExplainEvent(false, null);
      if (this.config.isOnlySandboxDir) {
         this.loadOnlyInAppDirectoryAllMediaData();
      } else {
         this.loadAllAlbumData();
      }
   }

   private boolean checkNotifyStrategy(boolean var1) {
      boolean var5 = this.config.isMaxSelectEnabledMask;
      boolean var4 = false;
      boolean var3 = var4;
      if (var5) {
         if (this.config.isWithVideoImage) {
            if (this.config.selectionMode == 1) {
               return var4;
            }

            if (SelectedManager.getSelectCount() != this.config.maxSelectNum) {
               if (var1) {
                  return var4;
               }

               if (SelectedManager.getSelectCount() != this.config.maxSelectNum - 1) {
                  return var4;
               }
            }
         } else if (SelectedManager.getSelectCount() != 0 && (!var1 || SelectedManager.getSelectCount() != 1)) {
            if (PictureMimeType.isHasVideo(SelectedManager.getTopResultMimeType())) {
               int var2;
               if (this.config.maxVideoSelectNum > 0) {
                  var2 = this.config.maxVideoSelectNum;
               } else {
                  var2 = this.config.maxSelectNum;
               }

               if (SelectedManager.getSelectCount() != var2) {
                  if (var1) {
                     return var4;
                  }

                  if (SelectedManager.getSelectCount() != var2 - 1) {
                     return var4;
                  }
               }
            } else if (SelectedManager.getSelectCount() != this.config.maxSelectNum) {
               if (var1) {
                  return var4;
               }

               if (SelectedManager.getSelectCount() != this.config.maxSelectNum - 1) {
                  return var4;
               }
            }
         }

         var3 = true;
      }

      return var3;
   }

   private void handleAllAlbumData(List<LocalMediaFolder> var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (var1.size() > 0) {
            LocalMediaFolder var2;
            if (SelectedManager.getCurrentLocalMediaFolder() != null) {
               var2 = SelectedManager.getCurrentLocalMediaFolder();
            } else {
               var2 = (LocalMediaFolder)var1.get(0);
               SelectedManager.setCurrentLocalMediaFolder(var2);
            }

            this.titleBar.setTitle(var2.getFolderName());
            this.albumListPopWindow.bindAlbumData(var1);
            if (this.config.isPageStrategy) {
               this.loadFirstPageMediaData(var2.getBucketId());
            } else {
               this.setAdapterData(var2.getData());
            }
         } else {
            this.showDataNull();
         }
      }
   }

   private void handleFirstPageMedia(ArrayList<LocalMedia> var1, boolean var2) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.mRecycler.setEnabledLoadMore(var2);
         if (this.mRecycler.isEnabledLoadMore() && var1.size() == 0) {
            this.onRecyclerViewPreloadMore();
         } else {
            this.setAdapterData(var1);
         }
      }
   }

   private void handleInAppDirAllMedia(LocalMediaFolder var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         String var3 = this.config.sandboxDir;
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var3 = var1.getFolderName();
         } else {
            var3 = new File(var3).getName();
         }

         this.titleBar.setTitle(var3);
         if (var2) {
            SelectedManager.setCurrentLocalMediaFolder(var1);
            this.setAdapterData(var1.getData());
         } else {
            this.showDataNull();
         }
      }
   }

   private void handleMoreMediaData(List<LocalMedia> var1, boolean var2) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.mRecycler.setEnabledLoadMore(var2);
         if (this.mRecycler.isEnabledLoadMore()) {
            this.removePageCameraRepeatData(var1);
            if (var1.size() > 0) {
               int var3 = this.mAdapter.getData().size();
               this.mAdapter.getData().addAll(var1);
               PictureImageGridAdapter var4 = this.mAdapter;
               var4.notifyItemRangeChanged(var3, var4.getItemCount());
               this.hideDataNull();
            } else {
               this.onRecyclerViewPreloadMore();
            }

            if (var1.size() < 10) {
               RecyclerPreloadView var5 = this.mRecycler;
               var5.onScrolled(var5.getScrollX(), this.mRecycler.getScrollY());
            }
         }
      }
   }

   private void handleRecoverAlbumData(List<LocalMediaFolder> var1) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         if (var1.size() > 0) {
            LocalMediaFolder var2;
            if (SelectedManager.getCurrentLocalMediaFolder() != null) {
               var2 = SelectedManager.getCurrentLocalMediaFolder();
            } else {
               var2 = (LocalMediaFolder)var1.get(0);
               SelectedManager.setCurrentLocalMediaFolder(var2);
            }

            this.titleBar.setTitle(var2.getFolderName());
            this.albumListPopWindow.bindAlbumData(var1);
            if (this.config.isPageStrategy) {
               this.handleFirstPageMedia(new ArrayList<>(SelectedManager.getDataSource()), true);
            } else {
               this.setAdapterData(var2.getData());
            }
         } else {
            this.showDataNull();
         }
      }
   }

   private void handleSwitchAlbum(ArrayList<LocalMedia> var1, boolean var2) {
      if (!ActivityCompatHelper.isDestroy(this.getActivity())) {
         this.mRecycler.setEnabledLoadMore(var2);
         if (var1.size() == 0) {
            this.mAdapter.getData().clear();
         }

         this.setAdapterData(var1);
         this.mRecycler.onScrolled(0, 0);
         this.mRecycler.smoothScrollToPosition(0);
      }
   }

   private void hideCurrentMediaCreateTimeUI() {
      if (this.config.isDisplayTimeAxis && this.mAdapter.getData().size() > 0) {
         this.tvCurrentDataTime.animate().setDuration(250L).alpha(0.0F).start();
      }
   }

   private void hideDataNull() {
      if (this.tvDataEmpty.getVisibility() == 0) {
         this.tvDataEmpty.setVisibility(8);
      }
   }

   private void initAlbumListPopWindow() {
      AlbumListPopWindow var1 = AlbumListPopWindow.buildPopWindow(this.getContext());
      this.albumListPopWindow = var1;
      var1.setOnPopupWindowStatusListener(new AlbumListPopWindow.OnPopupWindowStatusListener(this) {
         final PictureSelectorFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onDismissPopupWindow() {
            if (!this.this$0.config.isOnlySandboxDir) {
               AnimUtils.rotateArrow(this.this$0.titleBar.getImageArrow(), false);
            }
         }

         @Override
         public void onShowPopupWindow() {
            if (!this.this$0.config.isOnlySandboxDir) {
               AnimUtils.rotateArrow(this.this$0.titleBar.getImageArrow(), true);
            }
         }
      });
      this.addAlbumPopWindowAction();
   }

   private void initBottomNavBar() {
      this.bottomNarBar.setBottomNavBarStyle();
      this.bottomNarBar.setOnBottomNavBarListener(new BottomNavBar.OnBottomNavBarListener(this) {
         final PictureSelectorFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onCheckOriginalChange() {
            this.this$0.sendSelectedOriginalChangeEvent();
         }

         @Override
         public void onPreview() {
            this.this$0.onStartPreview(0, true);
         }
      });
      this.bottomNarBar.setSelectedChange();
   }

   private void initComplete() {
      if (this.config.selectionMode == 1 && this.config.isDirectReturnSingle) {
         PictureSelectionConfig.selectorStyle.getTitleBarStyle().setHideCancelButton(false);
         this.titleBar.getTitleCancelView().setVisibility(0);
         this.completeSelectView.setVisibility(8);
      } else {
         this.completeSelectView.setCompleteSelectViewStyle();
         this.completeSelectView.setSelectedChange(false);
         if (PictureSelectionConfig.selectorStyle.getSelectMainStyle().isCompleteSelectRelativeTop()) {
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

         this.completeSelectView.setOnClickListener(new OnClickListener(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               if (this.this$0.config.isEmptyResultReturn && SelectedManager.getSelectCount() == 0) {
                  this.this$0.onExitPictureSelector();
               } else {
                  this.this$0.dispatchTransformResult();
               }
            }
         });
      }
   }

   private void initRecycler(View var1) {
      this.mRecycler = (RecyclerPreloadView)var1.findViewById(R.id.recycler);
      SelectMainStyle var3 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      int var2 = var3.getMainListBackgroundColor();
      if (StyleUtils.checkStyleValidity(var2)) {
         this.mRecycler.setBackgroundColor(var2);
      } else {
         this.mRecycler.setBackgroundColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_black));
      }

      if (this.config.imageSpanCount <= 0) {
         var2 = 4;
      } else {
         var2 = this.config.imageSpanCount;
      }

      if (this.mRecycler.getItemDecorationCount() == 0) {
         if (StyleUtils.checkSizeValidity(var3.getAdapterItemSpacingSize())) {
            this.mRecycler.addItemDecoration(new GridSpacingItemDecoration(var2, var3.getAdapterItemSpacingSize(), var3.isAdapterItemIncludeEdge()));
         } else {
            this.mRecycler.addItemDecoration(new GridSpacingItemDecoration(var2, DensityUtil.dip2px(var1.getContext(), 1.0F), var3.isAdapterItemIncludeEdge()));
         }
      }

      this.mRecycler.setLayoutManager(new GridLayoutManager(this.getContext(), var2));
      ItemAnimator var4 = this.mRecycler.getItemAnimator();
      if (var4 != null) {
         ((SimpleItemAnimator)var4).setSupportsChangeAnimations(false);
         this.mRecycler.setItemAnimator(null);
      }

      if (this.config.isPageStrategy) {
         this.mRecycler.setReachBottomRow(2);
         this.mRecycler.setOnRecyclerViewPreloadListener(this);
      } else {
         this.mRecycler.setHasFixedSize(true);
      }

      PictureImageGridAdapter var5 = new PictureImageGridAdapter(this.getContext(), this.config);
      this.mAdapter = var5;
      var5.setDisplayCamera(this.isDisplayCamera);
      var2 = this.config.animationMode;
      if (var2 != 1) {
         if (var2 != 2) {
            this.mRecycler.setAdapter(this.mAdapter);
         } else {
            this.mRecycler.setAdapter(new SlideInBottomAnimationAdapter(this.mAdapter));
         }
      } else {
         this.mRecycler.setAdapter(new AlphaInAnimationAdapter(this.mAdapter));
      }

      this.addRecyclerAction();
   }

   private void initTitleBar() {
      if (PictureSelectionConfig.selectorStyle.getTitleBarStyle().isHideTitleBar()) {
         this.titleBar.setVisibility(8);
      }

      this.titleBar.setTitleBarStyle();
      this.titleBar.setOnTitleBarListener(new TitleBar.OnTitleBarListener(this) {
         final PictureSelectorFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onBackPressed() {
            if (this.this$0.albumListPopWindow.isShowing()) {
               this.this$0.albumListPopWindow.dismiss();
            } else {
               this.this$0.onKeyBackFragmentFinish();
            }
         }

         @Override
         public void onShowAlbumPopWindow(View var1) {
            this.this$0.albumListPopWindow.showAsDropDown(var1);
         }

         @Override
         public void onTitleDoubleClick() {
            if (this.this$0.config.isAutomaticTitleRecyclerTop) {
               if (SystemClock.uptimeMillis() - this.this$0.intervalClickTime < (long)500 && this.this$0.mAdapter.getItemCount() > 0) {
                  this.this$0.mRecycler.scrollToPosition(0);
               } else {
                  this.this$0.intervalClickTime = SystemClock.uptimeMillis();
               }
            }
         }
      });
   }

   private boolean isAddSameImp(int var1) {
      boolean var4 = false;
      if (var1 == 0) {
         return false;
      } else {
         int var2 = this.allFolderSize;
         boolean var3 = var4;
         if (var2 > 0) {
            var3 = var4;
            if (var2 < var1) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   private void mergeFolder(LocalMedia var1) {
      List var6 = this.albumListPopWindow.getAlbumList();
      LocalMediaFolder var4;
      if (this.albumListPopWindow.getFolderCount() == 0) {
         var4 = new LocalMediaFolder();
         String var3;
         if (TextUtils.isEmpty(this.config.defaultAlbumName)) {
            int var2;
            if (this.config.chooseMode == SelectMimeType.ofAudio()) {
               var2 = R.string.ps_all_audio;
            } else {
               var2 = R.string.ps_camera_roll;
            }

            var3 = this.getString(var2);
         } else {
            var3 = this.config.defaultAlbumName;
         }

         var4.setFolderName(var3);
         var4.setFirstImagePath("");
         var4.setBucketId(-1L);
         var6.add(0, var4);
      } else {
         var4 = this.albumListPopWindow.getFolder(0);
      }

      var4.setFirstImagePath(var1.getPath());
      var4.setFirstMimeType(var1.getMimeType());
      var4.setData(this.mAdapter.getData());
      var4.setBucketId(-1L);
      int var7;
      if (this.isAddSameImp(var4.getFolderTotalNum())) {
         var7 = var4.getFolderTotalNum();
      } else {
         var7 = var4.getFolderTotalNum() + 1;
      }

      var4.setFolderTotalNum(var7);
      if (SelectedManager.getCurrentLocalMediaFolder() == null) {
         SelectedManager.setCurrentLocalMediaFolder(var4);
      }

      LocalMediaFolder var5 = null;
      var7 = 0;

      LocalMediaFolder var10;
      while (true) {
         var10 = var5;
         if (var7 >= var6.size()) {
            break;
         }

         var10 = (LocalMediaFolder)var6.get(var7);
         if (TextUtils.equals(var10.getFolderName(), var1.getParentFolderName())) {
            break;
         }

         var7++;
      }

      var5 = var10;
      if (var10 == null) {
         var5 = new LocalMediaFolder();
         var6.add(var5);
      }

      var5.setFolderName(var1.getParentFolderName());
      if (var5.getBucketId() == -1L || var5.getBucketId() == 0L) {
         var5.setBucketId(var1.getBucketId());
      }

      if (this.config.isPageStrategy) {
         var5.setHasMore(true);
      } else if (!this.isAddSameImp(var4.getFolderTotalNum())
         || !TextUtils.isEmpty(this.config.outPutCameraDir)
         || !TextUtils.isEmpty(this.config.outPutAudioDir)) {
         var5.getData().add(0, var1);
      }

      if (this.isAddSameImp(var4.getFolderTotalNum())) {
         var7 = var5.getFolderTotalNum();
      } else {
         var7 = var5.getFolderTotalNum() + 1;
      }

      var5.setFolderTotalNum(var7);
      var5.setFirstImagePath(this.config.cameraPath);
      var5.setFirstMimeType(var1.getMimeType());
      this.albumListPopWindow.bindAlbumData(var6);
   }

   public static PictureSelectorFragment newInstance() {
      PictureSelectorFragment var0 = new PictureSelectorFragment();
      var0.setArguments(new Bundle());
      return var0;
   }

   private void onStartPreview(int var1, boolean var2) {
      if (ActivityCompatHelper.checkFragmentNonExits(this.getActivity(), PictureSelectorPreviewFragment.TAG)) {
         int var3;
         long var5;
         ArrayList var7;
         if (var2) {
            var7 = new ArrayList<>(SelectedManager.getSelectedResult());
            var3 = var7.size();
            var5 = 0L;
         } else {
            var7 = new ArrayList<>(this.mAdapter.getData());
            var3 = SelectedManager.getCurrentLocalMediaFolder().getFolderTotalNum();
            var5 = SelectedManager.getCurrentLocalMediaFolder().getBucketId();
         }

         if (!var2 && this.config.isPreviewZoomEffect) {
            RecyclerPreloadView var8 = this.mRecycler;
            int var4;
            if (this.config.isPreviewFullScreenMode) {
               var4 = 0;
            } else {
               var4 = DensityUtil.getStatusBarHeight(this.getContext());
            }

            BuildRecycleItemViewParams.generateViewParams(var8, var4);
         }

         if (PictureSelectionConfig.onPreviewInterceptListener != null) {
            PictureSelectionConfig.onPreviewInterceptListener
               .onPreview(this.getContext(), var1, var3, this.mPage, var5, this.titleBar.getTitleText(), this.mAdapter.isDisplayCamera(), var7, var2);
         } else if (ActivityCompatHelper.checkFragmentNonExits(this.getActivity(), PictureSelectorPreviewFragment.TAG)) {
            PictureSelectorPreviewFragment var9 = PictureSelectorPreviewFragment.newInstance();
            var9.setInternalPreviewData(var2, this.titleBar.getTitleText(), this.mAdapter.isDisplayCamera(), var1, var3, this.mPage, var5, var7);
            FragmentInjectManager.injectFragment(this.getActivity(), PictureSelectorPreviewFragment.TAG, var9);
         }
      }
   }

   private void recoverSaveInstanceData() {
      this.mAdapter.setDisplayCamera(this.isDisplayCamera);
      this.setEnterAnimationDuration(0L);
      if (this.config.isOnlySandboxDir) {
         this.handleInAppDirAllMedia(SelectedManager.getCurrentLocalMediaFolder());
      } else {
         this.handleRecoverAlbumData(new ArrayList<>(SelectedManager.getAlbumDataSource()));
      }
   }

   private void recoveryRecyclerPosition() {
      if (this.currentPosition > 0) {
         this.mRecycler.post(new Runnable(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.mRecycler.scrollToPosition(this.this$0.currentPosition);
               this.this$0.mRecycler.setLastVisiblePosition(this.this$0.currentPosition);
            }
         });
      }
   }

   private void removePageCameraRepeatData(List<LocalMedia> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/luck/picture/lib/PictureSelectorFragment.config Lcom/luck/picture/lib/config/PictureSelectionConfig;
      // 04: getfield com/luck/picture/lib/config/PictureSelectionConfig.isPageStrategy Z
      // 07: ifeq 56
      // 0a: aload 0
      // 0b: getfield com/luck/picture/lib/PictureSelectorFragment.isCameraCallback Z
      // 0e: ifeq 56
      // 11: getstatic com/luck/picture/lib/PictureSelectorFragment.LOCK Ljava/lang/Object;
      // 14: astore 2
      // 15: aload 2
      // 16: monitorenter
      // 17: aload 1
      // 18: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1d: astore 1
      // 1e: aload 1
      // 1f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 24: ifeq 43
      // 27: aload 0
      // 28: getfield com/luck/picture/lib/PictureSelectorFragment.mAdapter Lcom/luck/picture/lib/adapter/PictureImageGridAdapter;
      // 2b: invokevirtual com/luck/picture/lib/adapter/PictureImageGridAdapter.getData ()Ljava/util/ArrayList;
      // 2e: aload 1
      // 2f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 34: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 37: ifeq 1e
      // 3a: aload 1
      // 3b: invokeinterface java/util/Iterator.remove ()V 1
      // 40: goto 1e
      // 43: aload 2
      // 44: monitorexit
      // 45: goto 56
      // 48: astore 1
      // 49: aload 2
      // 4a: monitorexit
      // 4b: aload 1
      // 4c: athrow
      // 4d: astore 1
      // 4e: goto 5c
      // 51: astore 1
      // 52: aload 1
      // 53: invokevirtual java/lang/Exception.printStackTrace ()V
      // 56: aload 0
      // 57: bipush 0
      // 58: putfield com/luck/picture/lib/PictureSelectorFragment.isCameraCallback Z
      // 5b: return
      // 5c: aload 0
      // 5d: bipush 0
      // 5e: putfield com/luck/picture/lib/PictureSelectorFragment.isCameraCallback Z
      // 61: aload 1
      // 62: athrow
   }

   private void requestLoadData() {
      this.mAdapter.setDisplayCamera(this.isDisplayCamera);
      if (PermissionChecker.isCheckReadStorage(this.getContext())) {
         this.beginLoadData();
      } else {
         this.onPermissionExplainEvent(true, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE);
         if (PictureSelectionConfig.onPermissionsEventListener != null) {
            this.onApplyPermissionsEvent(-1, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE);
         } else {
            PermissionChecker.getInstance().requestPermissions(this, PermissionConfig.READ_WRITE_EXTERNAL_STORAGE, new PermissionResultCallback(this) {
               final PictureSelectorFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onDenied() {
                  this.this$0.handlePermissionDenied(PermissionConfig.READ_WRITE_EXTERNAL_STORAGE);
               }

               @Override
               public void onGranted() {
                  this.this$0.beginLoadData();
               }
            });
         }
      }
   }

   private void setAdapterData(ArrayList<LocalMedia> var1) {
      long var2 = this.getEnterAnimationDuration();
      if (var2 > 0L) {
         this.requireView().postDelayed(new Runnable(this, var1) {
            final PictureSelectorFragment this$0;
            final ArrayList val$result;

            {
               this.this$0 = var1;
               this.val$result = var2;
            }

            @Override
            public void run() {
               this.this$0.setAdapterDataComplete(this.val$result);
            }
         }, var2);
      } else {
         this.setAdapterDataComplete(var1);
      }
   }

   private void setAdapterDataComplete(ArrayList<LocalMedia> var1) {
      this.setEnterAnimationDuration(0L);
      this.sendChangeSubSelectPositionEvent(false);
      this.mAdapter.setDataAndDataSetChanged(var1);
      SelectedManager.clearAlbumDataSource();
      SelectedManager.clearDataSource();
      this.recoveryRecyclerPosition();
      if (this.mAdapter.isDataEmpty()) {
         this.showDataNull();
      } else {
         this.hideDataNull();
      }
   }

   private void setCurrentMediaCreateTimeText() {
      if (this.config.isDisplayTimeAxis) {
         int var1 = this.mRecycler.getFirstVisiblePosition();
         if (var1 != -1) {
            ArrayList var2 = this.mAdapter.getData();
            if (var2.size() > var1 && ((LocalMedia)var2.get(var1)).getDateAddedTime() > 0L) {
               this.tvCurrentDataTime.setText(DateUtils.getDataFormat(this.getContext(), ((LocalMedia)var2.get(var1)).getDateAddedTime()));
            }
         }
      }
   }

   private void showCurrentMediaCreateTimeUI() {
      if (this.config.isDisplayTimeAxis && this.mAdapter.getData().size() > 0 && this.tvCurrentDataTime.getAlpha() == 0.0F) {
         this.tvCurrentDataTime.animate().setDuration(150L).alphaBy(1.0F).start();
      }
   }

   private void showDataNull() {
      if (SelectedManager.getCurrentLocalMediaFolder() == null || SelectedManager.getCurrentLocalMediaFolder().getBucketId() == -1L) {
         if (this.tvDataEmpty.getVisibility() == 8) {
            this.tvDataEmpty.setVisibility(0);
         }

         this.tvDataEmpty.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ps_ic_no_data, 0, 0);
         int var1;
         if (this.config.chooseMode == SelectMimeType.ofAudio()) {
            var1 = R.string.ps_audio_empty;
         } else {
            var1 = R.string.ps_empty;
         }

         String var2 = this.getString(var1);
         this.tvDataEmpty.setText(var2);
      }
   }

   @Override
   public void dispatchCameraMediaResult(LocalMedia var1) {
      if (!this.isAddSameImp(this.albumListPopWindow.getFirstAlbumImageCount())) {
         this.mAdapter.getData().add(0, var1);
         this.isCameraCallback = true;
      }

      if (this.config.selectionMode == 1 && this.config.isDirectReturnSingle) {
         SelectedManager.clearSelectResult();
         if (this.confirmSelect(var1, false) == 0) {
            this.dispatchTransformResult();
         }
      } else {
         this.confirmSelect(var1, false);
      }

      this.mAdapter.notifyItemInserted(this.config.isDisplayCamera);
      this.mAdapter.notifyItemRangeChanged(this.config.isDisplayCamera, this.mAdapter.getData().size());
      if (this.config.isOnlySandboxDir) {
         LocalMediaFolder var3 = SelectedManager.getCurrentLocalMediaFolder();
         LocalMediaFolder var2 = var3;
         if (var3 == null) {
            var2 = new LocalMediaFolder();
         }

         var2.setBucketId(ValueOf.toLong(var1.getParentFolderName().hashCode()));
         var2.setFolderName(var1.getParentFolderName());
         var2.setFirstMimeType(var1.getMimeType());
         var2.setFirstImagePath(var1.getPath());
         var2.setFolderTotalNum(this.mAdapter.getData().size());
         var2.setCurrentDataPage(this.mPage);
         var2.setHasMore(false);
         var2.setData(this.mAdapter.getData());
         this.mRecycler.setEnabledLoadMore(false);
         SelectedManager.setCurrentLocalMediaFolder(var2);
      } else {
         this.mergeFolder(var1);
      }

      this.allFolderSize = 0;
      if (this.mAdapter.getData().size() <= 0 && !this.config.isDirectReturnSingle) {
         this.showDataNull();
      } else {
         this.hideDataNull();
      }
   }

   @Override
   public String getFragmentTag() {
      return TAG;
   }

   @Override
   public int getResourceId() {
      int var1 = InjectResourceSource.getLayoutResource(this.getContext(), 1);
      return var1 != 0 ? var1 : R.layout.ps_fragment_selector;
   }

   @Override
   public void handlePermissionSettingResult(String[] var1) {
      this.onPermissionExplainEvent(false, null);
      boolean var3 = TextUtils.equals(var1[0], PermissionConfig.CAMERA[0]);
      boolean var2;
      if (PictureSelectionConfig.onPermissionsEventListener != null) {
         var2 = PictureSelectionConfig.onPermissionsEventListener.hasPermissions(this, var1);
      } else if (var3) {
         var2 = PermissionChecker.isCheckSelfPermission(this.getContext(), var1);
      } else if (SdkVersionUtils.isR()) {
         var2 = Environment.isExternalStorageManager();
      } else {
         var2 = PermissionChecker.isCheckSelfPermission(this.getContext(), var1);
      }

      if (var2) {
         if (var3) {
            this.openSelectedCamera();
         } else {
            this.beginLoadData();
         }
      } else if (var3) {
         ToastUtils.showToast(this.getContext(), this.getString(R.string.ps_camera));
      } else {
         ToastUtils.showToast(this.getContext(), this.getString(R.string.ps_jurisdiction));
         this.onKeyBackFragmentFinish();
      }
   }

   @Override
   public void loadAllAlbumData() {
      if (PictureSelectionConfig.loaderDataEngine != null) {
         PictureSelectionConfig.loaderDataEngine.loadAllAlbumData(this.getContext(), new OnQueryAllAlbumListener<LocalMediaFolder>(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onComplete(List<LocalMediaFolder> var1) {
               this.this$0.handleAllAlbumData(var1);
            }
         });
      } else {
         this.mLoader.loadAllAlbum(new OnQueryAllAlbumListener<LocalMediaFolder>(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onComplete(List<LocalMediaFolder> var1) {
               this.this$0.handleAllAlbumData(var1);
            }
         });
      }
   }

   @Override
   public void loadFirstPageMediaData(long var1) {
      this.mRecycler.setEnabledLoadMore(true);
      if (PictureSelectionConfig.loaderDataEngine != null) {
         PictureSelectionConfig.loaderDataEngine
            .loadFirstPageMediaData(this.getContext(), var1, this.mPage, this.mPage * this.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
               final PictureSelectorFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                  this.this$0.handleFirstPageMedia(var1, var2);
               }
            });
      } else {
         this.mLoader.loadPageMediaData(var1, 1, this.mPage * this.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
               this.this$0.handleFirstPageMedia(var1, var2);
            }
         });
      }
   }

   @Override
   public void loadMoreMediaData() {
      if (this.mRecycler.isEnabledLoadMore()) {
         this.mPage++;
         LocalMediaFolder var3 = SelectedManager.getCurrentLocalMediaFolder();
         long var1;
         if (var3 != null) {
            var1 = var3.getBucketId();
         } else {
            var1 = 0L;
         }

         if (PictureSelectionConfig.loaderDataEngine != null) {
            PictureSelectionConfig.loaderDataEngine
               .loadMoreMediaData(
                  this.getContext(), var1, this.mPage, this.config.pageSize, this.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
                     final PictureSelectorFragment this$0;

                     {
                        this.this$0 = var1;
                     }

                     @Override
                     public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                        this.this$0.handleMoreMediaData(var1, var2);
                     }
                  }
               );
         } else {
            this.mLoader.loadPageMediaData(var1, this.mPage, this.config.pageSize, new OnQueryDataResultListener<LocalMedia>(this) {
               final PictureSelectorFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onComplete(ArrayList<LocalMedia> var1, boolean var2) {
                  this.this$0.handleMoreMediaData(var1, var2);
               }
            });
         }
      }
   }

   @Override
   public void loadOnlyInAppDirectoryAllMediaData() {
      if (PictureSelectionConfig.loaderDataEngine != null) {
         PictureSelectionConfig.loaderDataEngine.loadOnlyInAppDirAllMediaData(this.getContext(), new OnQueryAlbumListener<LocalMediaFolder>(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            public void onComplete(LocalMediaFolder var1) {
               this.this$0.handleInAppDirAllMedia(var1);
            }
         });
      } else {
         this.mLoader.loadOnlyInAppDirAllMedia(new OnQueryAlbumListener<LocalMediaFolder>(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            public void onComplete(LocalMediaFolder var1) {
               this.this$0.handleInAppDirAllMedia(var1);
            }
         });
      }
   }

   @Override
   public void onApplyPermissionsEvent(int var1, String[] var2) {
      if (var1 != -1) {
         super.onApplyPermissionsEvent(var1, var2);
      } else {
         PictureSelectionConfig.onPermissionsEventListener.requestPermission(this, var2, new OnRequestPermissionListener(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onCall(String[] var1, boolean var2) {
               if (var2) {
                  this.this$0.beginLoadData();
               } else {
                  this.this$0.handlePermissionDenied(var1);
               }
            }
         });
      }
   }

   @Override
   public void onCheckOriginalChange() {
      this.bottomNarBar.setOriginalCheck();
   }

   @Override
   public void onCreateLoader() {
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

   public void onDestroyView() {
      super.onDestroyView();
      SlideSelectTouchListener var1 = this.mDragSelectTouchListener;
      if (var1 != null) {
         var1.stopAutoScroll();
      }
   }

   @Override
   public void onFixedSelectedChange(LocalMedia var1) {
      this.mAdapter.notifyItemPositionChanged(var1.position);
   }

   @Override
   public void onFragmentResume() {
      this.setRootViewKeyListener(this.requireView());
   }

   @Override
   public void onRecyclerViewPreloadMore() {
      if (this.isMemoryRecycling) {
         this.requireView().postDelayed(new Runnable(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.loadMoreMediaData();
            }
         }, 350L);
      } else {
         this.loadMoreMediaData();
      }
   }

   @Override
   public void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      var1.putInt("com.luck.picture.lib.all_folder_size", this.allFolderSize);
      var1.putInt("com.luck.picture.lib.current_page", this.mPage);
      var1.putInt("com.luck.picture.lib.current_preview_position", this.mRecycler.getLastVisiblePosition());
      var1.putBoolean("com.luck.picture.lib.display_camera", this.mAdapter.isDisplayCamera());
      SelectedManager.setCurrentLocalMediaFolder(SelectedManager.getCurrentLocalMediaFolder());
      SelectedManager.addAlbumDataSource(this.albumListPopWindow.getAlbumList());
      SelectedManager.addDataSource(this.mAdapter.getData());
   }

   @Override
   public void onSelectedChange(boolean var1, LocalMedia var2) {
      this.bottomNarBar.setSelectedChange();
      this.completeSelectView.setSelectedChange(false);
      if (this.checkNotifyStrategy(var1)) {
         this.mAdapter.notifyItemPositionChanged(var2.position);
         this.mRecycler.postDelayed(new Runnable(this) {
            final PictureSelectorFragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.mAdapter.notifyDataSetChanged();
            }
         }, 135L);
      } else {
         this.mAdapter.notifyItemPositionChanged(var2.position);
      }

      if (!var1) {
         this.sendChangeSubSelectPositionEvent(true);
      }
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

      this.isMemoryRecycling = var3;
      this.tvDataEmpty = (TextView)var1.findViewById(R.id.tv_data_empty);
      this.completeSelectView = (CompleteSelectView)var1.findViewById(R.id.ps_complete_select);
      this.titleBar = (TitleBar)var1.findViewById(R.id.title_bar);
      this.bottomNarBar = (BottomNavBar)var1.findViewById(R.id.bottom_nar_bar);
      this.tvCurrentDataTime = (TextView)var1.findViewById(R.id.tv_current_data_time);
      this.onCreateLoader();
      this.initAlbumListPopWindow();
      this.initTitleBar();
      this.initComplete();
      this.initRecycler(var1);
      this.initBottomNavBar();
      if (this.isMemoryRecycling) {
         this.recoverSaveInstanceData();
      } else {
         this.requestLoadData();
      }
   }

   @Override
   public void reStartSavedInstance(Bundle var1) {
      if (var1 != null) {
         this.allFolderSize = var1.getInt("com.luck.picture.lib.all_folder_size");
         this.mPage = var1.getInt("com.luck.picture.lib.current_page", this.mPage);
         this.currentPosition = var1.getInt("com.luck.picture.lib.current_preview_position", this.currentPosition);
         this.isDisplayCamera = var1.getBoolean("com.luck.picture.lib.display_camera", this.config.isDisplayCamera);
      } else {
         this.isDisplayCamera = this.config.isDisplayCamera;
      }
   }

   @Override
   public void sendChangeSubSelectPositionEvent(boolean var1) {
      if (PictureSelectionConfig.selectorStyle.getSelectMainStyle().isSelectNumberStyle()) {
         int var2 = 0;

         while (var2 < SelectedManager.getSelectCount()) {
            LocalMedia var4 = SelectedManager.getSelectedResult().get(var2);
            int var3 = var2 + 1;
            var4.setNum(var3);
            var2 = var3;
            if (var1) {
               this.mAdapter.notifyItemPositionChanged(var4.position);
               var2 = var3;
            }
         }
      }
   }
}
