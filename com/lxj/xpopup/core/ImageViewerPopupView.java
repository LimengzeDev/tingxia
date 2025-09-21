package com.lxj.xpopup.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.lxj.xpopup.R;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.interfaces.OnDragChangeListener;
import com.lxj.xpopup.interfaces.OnImageViewerLongPressListener;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.util.XPermission;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;

public class ImageViewerPopupView extends BasePopupView implements OnDragChangeListener, OnClickListener {
   protected ArgbEvaluator argbEvaluator = new ArgbEvaluator();
   protected int bgColor;
   protected FrameLayout container;
   protected View customView;
   protected XPopupImageLoader imageLoader;
   protected boolean isInfinite;
   protected boolean isShowIndicator;
   protected boolean isShowPlaceholder;
   protected boolean isShowSaveBtn;
   public OnImageViewerLongPressListener longPressListener;
   protected HackyViewPager pager;
   protected PhotoViewContainer photoViewContainer;
   protected int placeholderColor;
   protected int placeholderRadius;
   protected int placeholderStrokeColor;
   protected BlankView placeholderView;
   protected int position;
   protected Rect rect;
   protected PhotoView snapshotView;
   protected ImageView srcView;
   protected OnSrcViewUpdateListener srcViewUpdateListener;
   protected TextView tv_pager_indicator;
   protected TextView tv_save;
   protected List<Object> urls = new ArrayList<>();

   public ImageViewerPopupView(Context var1) {
      super(var1);
      this.rect = null;
      this.isShowPlaceholder = true;
      this.placeholderColor = Color.parseColor("#f1f1f1");
      this.placeholderStrokeColor = -1;
      this.placeholderRadius = -1;
      this.isShowSaveBtn = true;
      this.isShowIndicator = true;
      this.isInfinite = false;
      this.bgColor = Color.rgb(32, 36, 46);
      this.container = (FrameLayout)this.findViewById(R.id.container);
      if (this.getImplLayoutId() > 0) {
         View var2 = LayoutInflater.from(this.getContext()).inflate(this.getImplLayoutId(), this.container, false);
         this.customView = var2;
         var2.setVisibility(4);
         this.customView.setAlpha(0.0F);
         this.container.addView(this.customView);
      }
   }

   private void addOrUpdateSnapshot() {
      if (this.srcView != null) {
         if (this.snapshotView == null) {
            PhotoView var2 = new PhotoView(this.getContext());
            this.snapshotView = var2;
            var2.setEnabled(false);
            this.photoViewContainer.addView(this.snapshotView);
            this.snapshotView.setScaleType(this.srcView.getScaleType());
            this.snapshotView.setTranslationX((float)this.rect.left);
            this.snapshotView.setTranslationY((float)this.rect.top);
            XPopupUtils.setWidthHeight(this.snapshotView, this.rect.width(), this.rect.height());
         }

         int var1 = this.getRealPosition();
         this.snapshotView.setTag(var1);
         ImageView var4 = this.srcView;
         if (var4 != null && var4.getDrawable() != null) {
            try {
               this.snapshotView.setImageDrawable(this.srcView.getDrawable().getConstantState().newDrawable());
            } catch (Exception var3) {
            }
         }

         this.setupPlaceholder();
         XPopupImageLoader var5 = this.imageLoader;
         if (var5 != null) {
            var5.loadSnapshot(this.urls.get(var1), this.snapshotView);
         }
      }
   }

   private void animateShadowBg(int var1) {
      int var2 = ((ColorDrawable)this.photoViewContainer.getBackground()).getColor();
      ValueAnimator var3 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      var3.addUpdateListener(
         new AnimatorUpdateListener(this, var2, var1) {
            final ImageViewerPopupView this$0;
            final int val$endColor;
            final int val$start;

            {
               this.this$0 = var1;
               this.val$start = var2;
               this.val$endColor = var3;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0
                  .photoViewContainer
                  .setBackgroundColor((Integer)this.this$0.argbEvaluator.evaluate(var1.getAnimatedFraction(), this.val$start, this.val$endColor));
            }
         }
      );
      var3.setDuration((long)this.getAnimationDuration()).setInterpolator(new LinearInterpolator());
      var3.start();
   }

   private void setupPlaceholder() {
      BlankView var2 = this.placeholderView;
      byte var1;
      if (this.isShowPlaceholder) {
         var1 = 0;
      } else {
         var1 = 4;
      }

      var2.setVisibility(var1);
      if (this.isShowPlaceholder) {
         var1 = this.placeholderColor;
         if (var1 != -1) {
            this.placeholderView.color = var1;
         }

         var1 = this.placeholderRadius;
         if (var1 != -1) {
            this.placeholderView.radius = var1;
         }

         var1 = this.placeholderStrokeColor;
         if (var1 != -1) {
            this.placeholderView.strokeColor = var1;
         }

         XPopupUtils.setWidthHeight(this.placeholderView, this.rect.width(), this.rect.height());
         this.placeholderView.setTranslationX((float)this.rect.left);
         this.placeholderView.setTranslationY((float)this.rect.top);
         this.placeholderView.invalidate();
      }
   }

   private void showPagerIndicator() {
      if (this.urls.size() > 1) {
         int var1 = this.getRealPosition();
         TextView var3 = this.tv_pager_indicator;
         StringBuilder var2 = new StringBuilder();
         var2.append(var1 + 1);
         var2.append("/");
         var2.append(this.urls.size());
         var3.setText(var2.toString());
      }

      if (this.isShowSaveBtn) {
         this.tv_save.setVisibility(0);
      }
   }

   public void destroy() {
      super.destroy();
      HackyViewPager var1 = this.pager;
      var1.removeOnPageChangeListener((ImageViewerPopupView.PhotoViewAdapter)var1.getAdapter());
      this.imageLoader = null;
   }

   public void dismiss() {
      if (this.popupStatus == PopupStatus.Show) {
         this.popupStatus = PopupStatus.Dismissing;
         this.doDismissAnimation();
      }
   }

   public void doDismissAnimation() {
      if (this.srcView == null) {
         this.photoViewContainer.setBackgroundColor(0);
         this.doAfterDismiss();
         this.pager.setVisibility(4);
         this.placeholderView.setVisibility(4);
      } else {
         this.tv_pager_indicator.setVisibility(4);
         this.tv_save.setVisibility(4);
         this.pager.setVisibility(4);
         this.photoViewContainer.isReleasing = true;
         this.snapshotView.setVisibility(0);
         this.doAfterDismiss();
         this.snapshotView
            .post(
               new Runnable(this) {
                  final ImageViewerPopupView this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void run() {
                     TransitionManager.beginDelayedTransition(
                        (ViewGroup)this.this$0.snapshotView.getParent(),
                        new TransitionSet()
                           .setDuration((long)this.this$0.getAnimationDuration())
                           .addTransition(new ChangeBounds())
                           .addTransition(new ChangeTransform())
                           .addTransition(new ChangeImageTransform())
                           .setInterpolator(new FastOutSlowInInterpolator())
                           .addListener(new TransitionListenerAdapter(this) {
                              final <unrepresentable> this$1;

                              {
                                 this.this$1 = var1;
                              }

                              public void onTransitionEnd(Transition var1) {
                                 this.this$1.this$0.pager.setVisibility(4);
                                 this.this$1.this$0.snapshotView.setVisibility(0);
                                 this.this$1.this$0.pager.setScaleX(1.0F);
                                 this.this$1.this$0.pager.setScaleY(1.0F);
                                 this.this$1.this$0.snapshotView.setScaleX(1.0F);
                                 this.this$1.this$0.snapshotView.setScaleY(1.0F);
                                 this.this$1.this$0.placeholderView.setVisibility(4);
                              }
                           })
                     );
                     this.this$0.snapshotView.setScaleX(1.0F);
                     this.this$0.snapshotView.setScaleY(1.0F);
                     this.this$0.snapshotView.setTranslationY((float)this.this$0.rect.top);
                     this.this$0.snapshotView.setTranslationX((float)this.this$0.rect.left);
                     this.this$0.snapshotView.setScaleType(this.this$0.srcView.getScaleType());
                     XPopupUtils.setWidthHeight(this.this$0.snapshotView, this.this$0.rect.width(), this.this$0.rect.height());
                     this.this$0.animateShadowBg(0);
                     if (this.this$0.customView != null) {
                        this.this$0
                           .customView
                           .animate()
                           .alpha(0.0F)
                           .setDuration((long)this.this$0.getAnimationDuration())
                           .setListener(new AnimatorListenerAdapter(this) {
                              final <unrepresentable> this$1;

                              {
                                 this.this$1 = var1;
                              }

                              public void onAnimationEnd(Animator var1) {
                                 super.onAnimationEnd(var1);
                                 if (this.this$1.this$0.customView != null) {
                                    this.this$1.this$0.customView.setVisibility(4);
                                 }
                              }
                           })
                           .start();
                     }
                  }
               }
            );
      }
   }

   public void doShowAnimation() {
      if (this.srcView == null) {
         this.photoViewContainer.setBackgroundColor(this.bgColor);
         this.pager.setVisibility(0);
         this.showPagerIndicator();
         this.photoViewContainer.isReleasing = false;
         this.doAfterShow();
      } else {
         this.photoViewContainer.isReleasing = true;
         View var1 = this.customView;
         if (var1 != null) {
            var1.setVisibility(0);
         }

         this.snapshotView.setVisibility(0);
         this.doAfterShow();
         this.snapshotView
            .post(
               new Runnable(this) {
                  final ImageViewerPopupView this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void run() {
                     TransitionManager.beginDelayedTransition(
                        (ViewGroup)this.this$0.snapshotView.getParent(),
                        new TransitionSet()
                           .setDuration((long)this.this$0.getAnimationDuration())
                           .addTransition(new ChangeBounds())
                           .addTransition(new ChangeTransform())
                           .addTransition(new ChangeImageTransform())
                           .setInterpolator(new FastOutSlowInInterpolator())
                           .addListener(new TransitionListenerAdapter(this) {
                              final <unrepresentable> this$1;

                              {
                                 this.this$1 = var1;
                              }

                              public void onTransitionEnd(Transition var1) {
                                 this.this$1.this$0.pager.setVisibility(0);
                                 this.this$1.this$0.snapshotView.setVisibility(4);
                                 this.this$1.this$0.showPagerIndicator();
                                 this.this$1.this$0.photoViewContainer.isReleasing = false;
                              }
                           })
                     );
                     this.this$0.snapshotView.setTranslationY(0.0F);
                     this.this$0.snapshotView.setTranslationX(0.0F);
                     this.this$0.snapshotView.setScaleType(ScaleType.FIT_CENTER);
                     XPopupUtils.setWidthHeight(this.this$0.snapshotView, this.this$0.photoViewContainer.getWidth(), this.this$0.photoViewContainer.getHeight());
                     ImageViewerPopupView var1 = this.this$0;
                     var1.animateShadowBg(var1.bgColor);
                     if (this.this$0.customView != null) {
                        this.this$0.customView.animate().alpha(1.0F).setDuration((long)this.this$0.getAnimationDuration()).start();
                     }
                  }
               }
            );
      }
   }

   protected int getInnerLayoutId() {
      return R.layout._xpopup_image_viewer_popup_view;
   }

   protected int getRealPosition() {
      int var1;
      if (this.isInfinite) {
         var1 = this.position % this.urls.size();
      } else {
         var1 = this.position;
      }

      return var1;
   }

   protected void initPopupContent() {
      super.initPopupContent();
      this.tv_pager_indicator = (TextView)this.findViewById(R.id.tv_pager_indicator);
      this.tv_save = (TextView)this.findViewById(R.id.tv_save);
      this.placeholderView = (BlankView)this.findViewById(R.id.placeholderView);
      PhotoViewContainer var1 = (PhotoViewContainer)this.findViewById(R.id.photoViewContainer);
      this.photoViewContainer = var1;
      var1.setOnDragChangeListener(this);
      this.pager = (HackyViewPager)this.findViewById(R.id.pager);
      ImageViewerPopupView.PhotoViewAdapter var2 = new ImageViewerPopupView.PhotoViewAdapter(this);
      this.pager.setAdapter(var2);
      this.pager.setCurrentItem(this.position);
      this.pager.setVisibility(4);
      this.addOrUpdateSnapshot();
      this.pager.setOffscreenPageLimit(2);
      this.pager.addOnPageChangeListener(var2);
      if (!this.isShowIndicator) {
         this.tv_pager_indicator.setVisibility(8);
      }

      if (!this.isShowSaveBtn) {
         this.tv_save.setVisibility(8);
      } else {
         this.tv_save.setOnClickListener(this);
      }
   }

   public ImageViewerPopupView isInfinite(boolean var1) {
      this.isInfinite = var1;
      return this;
   }

   public ImageViewerPopupView isShowIndicator(boolean var1) {
      this.isShowIndicator = var1;
      return this;
   }

   public ImageViewerPopupView isShowPlaceholder(boolean var1) {
      this.isShowPlaceholder = var1;
      return this;
   }

   public ImageViewerPopupView isShowSaveButton(boolean var1) {
      this.isShowSaveBtn = var1;
      return this;
   }

   public void onClick(View var1) {
      if (var1 == this.tv_save) {
         this.save();
      }
   }

   protected void onDismiss() {
      super.onDismiss();
      this.srcView = null;
      this.srcViewUpdateListener = null;
   }

   @Override
   public void onDragChange(int var1, float var2, float var3) {
      TextView var4 = this.tv_pager_indicator;
      var2 = 1.0F - var3;
      var4.setAlpha(var2);
      View var6 = this.customView;
      if (var6 != null) {
         var6.setAlpha(var2);
      }

      if (this.isShowSaveBtn) {
         this.tv_save.setAlpha(var2);
      }

      this.photoViewContainer.setBackgroundColor((Integer)this.argbEvaluator.evaluate(var3 * 0.8F, this.bgColor, 0));
   }

   @Override
   public void onRelease() {
      this.dismiss();
   }

   protected void save() {
      XPermission.create(this.getContext(), "STORAGE").callback(new XPermission.SimpleCallback(this) {
         final ImageViewerPopupView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onDenied() {
         }

         @Override
         public void onGranted() {
            XPopupUtils.saveBmpToAlbum(this.this$0.getContext(), this.this$0.imageLoader, this.this$0.urls.get(this.this$0.getRealPosition()));
         }
      }).request();
   }

   public ImageViewerPopupView setBgColor(int var1) {
      this.bgColor = var1;
      return this;
   }

   public ImageViewerPopupView setImageUrls(List<Object> var1) {
      this.urls = var1;
      return this;
   }

   public ImageViewerPopupView setLongPressListener(OnImageViewerLongPressListener var1) {
      this.longPressListener = var1;
      return this;
   }

   public ImageViewerPopupView setPlaceholderColor(int var1) {
      this.placeholderColor = var1;
      return this;
   }

   public ImageViewerPopupView setPlaceholderRadius(int var1) {
      this.placeholderRadius = var1;
      return this;
   }

   public ImageViewerPopupView setPlaceholderStrokeColor(int var1) {
      this.placeholderStrokeColor = var1;
      return this;
   }

   public ImageViewerPopupView setSingleSrcView(ImageView var1, Object var2) {
      if (this.urls == null) {
         this.urls = new ArrayList<>();
      }

      this.urls.clear();
      this.urls.add(var2);
      this.setSrcView(var1, 0);
      return this;
   }

   public ImageViewerPopupView setSrcView(ImageView var1, int var2) {
      this.srcView = var1;
      this.position = var2;
      if (var1 != null) {
         int[] var3 = new int[2];
         var1.getLocationInWindow(var3);
         if (XPopupUtils.isLayoutRtl(this.getContext())) {
            var2 = -(XPopupUtils.getWindowWidth(this.getContext()) - var3[0] - var1.getWidth());
            this.rect = new Rect(var2, var3[1], var1.getWidth() + var2, var3[1] + var1.getHeight());
         } else {
            this.rect = new Rect(var3[0], var3[1], var3[0] + var1.getWidth(), var3[1] + var1.getHeight());
         }
      }

      return this;
   }

   public ImageViewerPopupView setSrcViewUpdateListener(OnSrcViewUpdateListener var1) {
      this.srcViewUpdateListener = var1;
      return this;
   }

   public ImageViewerPopupView setXPopupImageLoader(XPopupImageLoader var1) {
      this.imageLoader = var1;
      return this;
   }

   public void updateSrcView(ImageView var1) {
      this.setSrcView(var1, this.position);
      this.addOrUpdateSnapshot();
   }

   public class PhotoViewAdapter extends PagerAdapter implements OnPageChangeListener {
      final ImageViewerPopupView this$0;

      public PhotoViewAdapter(ImageViewerPopupView var1) {
         this.this$0 = var1;
      }

      private FrameLayout buildContainer(Context var1) {
         FrameLayout var2 = new FrameLayout(var1);
         var2.setLayoutParams(new LayoutParams(-1, -1));
         return var2;
      }

      private ProgressBar buildProgressBar(Context var1) {
         ProgressBar var4 = new ProgressBar(var1);
         var4.setIndeterminate(true);
         int var2 = XPopupUtils.dp2px(this.this$0.container.getContext(), 40.0F);
         LayoutParams var3 = new LayoutParams(var2, var2);
         var3.gravity = 17;
         var4.setLayoutParams(var3);
         var4.setVisibility(8);
         return var4;
      }

      public void destroyItem(ViewGroup var1, int var2, Object var3) {
         var1.removeView((View)var3);
      }

      public int getCount() {
         int var1;
         if (this.this$0.isInfinite) {
            var1 = 100000;
         } else {
            var1 = this.this$0.urls.size();
         }

         return var1;
      }

      public Object instantiateItem(ViewGroup var1, int var2) {
         int var3 = var2;
         if (this.this$0.isInfinite) {
            var3 = var2 % this.this$0.urls.size();
         }

         FrameLayout var4 = this.buildContainer(var1.getContext());
         ProgressBar var6 = this.buildProgressBar(var1.getContext());
         XPopupImageLoader var8 = this.this$0.imageLoader;
         Object var7 = this.this$0.urls.get(var3);
         ImageViewerPopupView var5 = this.this$0;
         var4.addView(var8.loadImage(var3, var7, var5, var5.snapshotView, var6), new LayoutParams(-1, -1));
         var4.addView(var6);
         var1.addView(var4);
         return var4;
      }

      public boolean isViewFromObject(View var1, Object var2) {
         boolean var3;
         if (var2 == var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public void onPageScrollStateChanged(int var1) {
      }

      public void onPageScrolled(int var1, float var2, int var3) {
      }

      public void onPageSelected(int var1) {
         this.this$0.position = var1;
         this.this$0.showPagerIndicator();
         if (this.this$0.srcViewUpdateListener != null) {
            OnSrcViewUpdateListener var3 = this.this$0.srcViewUpdateListener;
            ImageViewerPopupView var2 = this.this$0;
            var3.onSrcViewUpdate(var2, var2.getRealPosition());
         }
      }
   }
}
