package com.google.android.exoplayer2.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnLayoutChangeListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

final class StyledPlayerControlViewLayoutManager {
   private static final long ANIMATION_INTERVAL_MS = 2000L;
   private static final long DURATION_FOR_HIDING_ANIMATION_MS = 250L;
   private static final long DURATION_FOR_SHOWING_ANIMATION_MS = 250L;
   private static final int UX_STATE_ALL_VISIBLE = 0;
   private static final int UX_STATE_ANIMATING_HIDE = 3;
   private static final int UX_STATE_ANIMATING_SHOW = 4;
   private static final int UX_STATE_NONE_VISIBLE = 2;
   private static final int UX_STATE_ONLY_PROGRESS_VISIBLE = 1;
   private boolean animationEnabled;
   private final ViewGroup basicControls;
   private final ViewGroup bottomBar;
   private final ViewGroup centerControls;
   private final View controlsBackground;
   private final ViewGroup extraControls;
   private final ViewGroup extraControlsScrollView;
   private final AnimatorSet hideAllBarsAnimator;
   private final Runnable hideAllBarsRunnable;
   private final Runnable hideControllerRunnable;
   private final AnimatorSet hideMainBarAnimator;
   private final Runnable hideMainBarRunnable;
   private final AnimatorSet hideProgressBarAnimator;
   private final Runnable hideProgressBarRunnable;
   private boolean isMinimalMode;
   private final ViewGroup minimalControls;
   private boolean needToShowBars;
   private final OnLayoutChangeListener onLayoutChangeListener;
   private final ValueAnimator overflowHideAnimator;
   private final ValueAnimator overflowShowAnimator;
   private final View overflowShowButton;
   private final StyledPlayerControlView playerControlView;
   private final AnimatorSet showAllBarsAnimator;
   private final Runnable showAllBarsRunnable;
   private final AnimatorSet showMainBarAnimator;
   private final List<View> shownButtons;
   private final View timeBar;
   private final ViewGroup timeView;
   private int uxState;

   public StyledPlayerControlViewLayoutManager(StyledPlayerControlView var1) {
      this.playerControlView = var1;
      this.showAllBarsRunnable = new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda3(this);
      this.hideAllBarsRunnable = new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda11(this);
      this.hideProgressBarRunnable = new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda1(this);
      this.hideMainBarRunnable = new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda2(this);
      this.hideControllerRunnable = new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda12(this);
      this.onLayoutChangeListener = new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda8(this);
      this.animationEnabled = true;
      this.uxState = 0;
      this.shownButtons = new ArrayList<>();
      this.controlsBackground = var1.findViewById(R.id.exo_controls_background);
      this.centerControls = (ViewGroup)var1.findViewById(R.id.exo_center_controls);
      this.minimalControls = (ViewGroup)var1.findViewById(R.id.exo_minimal_controls);
      ViewGroup var5 = (ViewGroup)var1.findViewById(R.id.exo_bottom_bar);
      this.bottomBar = var5;
      this.timeView = (ViewGroup)var1.findViewById(R.id.exo_time);
      View var4 = var1.findViewById(R.id.exo_progress);
      this.timeBar = var4;
      this.basicControls = (ViewGroup)var1.findViewById(R.id.exo_basic_controls);
      this.extraControls = (ViewGroup)var1.findViewById(R.id.exo_extra_controls);
      this.extraControlsScrollView = (ViewGroup)var1.findViewById(R.id.exo_extra_controls_scroll_view);
      View var7 = var1.findViewById(R.id.exo_overflow_show);
      this.overflowShowButton = var7;
      View var6 = var1.findViewById(R.id.exo_overflow_hide);
      if (var7 != null && var6 != null) {
         var7.setOnClickListener(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda7(this));
         var6.setOnClickListener(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda7(this));
      }

      ValueAnimator var14 = ValueAnimator.ofFloat(new float[]{1.0F, 0.0F});
      var14.setInterpolator(new LinearInterpolator());
      var14.addUpdateListener(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda0(this));
      var14.addListener(new AnimatorListenerAdapter(this) {
         final StyledPlayerControlViewLayoutManager this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            if (this.this$0.controlsBackground != null) {
               this.this$0.controlsBackground.setVisibility(4);
            }

            if (this.this$0.centerControls != null) {
               this.this$0.centerControls.setVisibility(4);
            }

            if (this.this$0.minimalControls != null) {
               this.this$0.minimalControls.setVisibility(4);
            }
         }

         public void onAnimationStart(Animator var1) {
            if (this.this$0.timeBar instanceof DefaultTimeBar && !this.this$0.isMinimalMode) {
               ((DefaultTimeBar)this.this$0.timeBar).hideScrubber(250L);
            }
         }
      });
      ValueAnimator var13 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      var13.setInterpolator(new LinearInterpolator());
      var13.addUpdateListener(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda4(this));
      var13.addListener(new AnimatorListenerAdapter(this) {
         final StyledPlayerControlViewLayoutManager this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationStart(Animator var1) {
            View var3 = this.this$0.controlsBackground;
            byte var2 = 0;
            if (var3 != null) {
               this.this$0.controlsBackground.setVisibility(0);
            }

            if (this.this$0.centerControls != null) {
               this.this$0.centerControls.setVisibility(0);
            }

            if (this.this$0.minimalControls != null) {
               ViewGroup var4 = this.this$0.minimalControls;
               if (!this.this$0.isMinimalMode) {
                  var2 = 4;
               }

               var4.setVisibility(var2);
            }

            if (this.this$0.timeBar instanceof DefaultTimeBar && !this.this$0.isMinimalMode) {
               ((DefaultTimeBar)this.this$0.timeBar).showScrubber(250L);
            }
         }
      });
      Resources var8 = var1.getResources();
      float var2 = var8.getDimension(R.dimen.exo_styled_bottom_bar_height) - var8.getDimension(R.dimen.exo_styled_progress_bar_height);
      float var3 = var8.getDimension(R.dimen.exo_styled_bottom_bar_height);
      AnimatorSet var15 = new AnimatorSet();
      this.hideMainBarAnimator = var15;
      var15.setDuration(250L);
      var15.addListener(new AnimatorListenerAdapter(this, var1) {
         final StyledPlayerControlViewLayoutManager this$0;
         final StyledPlayerControlView val$playerControlView;

         {
            this.this$0 = var1;
            this.val$playerControlView = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.setUxState(1);
            if (this.this$0.needToShowBars) {
               this.val$playerControlView.post(this.this$0.showAllBarsRunnable);
               this.this$0.needToShowBars = false;
            }
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.setUxState(3);
         }
      });
      var15.play(var14).with(ofTranslationY(0.0F, var2, var4)).with(ofTranslationY(0.0F, var2, var5));
      AnimatorSet var16 = new AnimatorSet();
      this.hideProgressBarAnimator = var16;
      var16.setDuration(250L);
      var16.addListener(new AnimatorListenerAdapter(this, var1) {
         final StyledPlayerControlViewLayoutManager this$0;
         final StyledPlayerControlView val$playerControlView;

         {
            this.this$0 = var1;
            this.val$playerControlView = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.setUxState(2);
            if (this.this$0.needToShowBars) {
               this.val$playerControlView.post(this.this$0.showAllBarsRunnable);
               this.this$0.needToShowBars = false;
            }
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.setUxState(3);
         }
      });
      var16.play(ofTranslationY(var2, var3, var4)).with(ofTranslationY(var2, var3, var5));
      AnimatorSet var17 = new AnimatorSet();
      this.hideAllBarsAnimator = var17;
      var17.setDuration(250L);
      var17.addListener(new AnimatorListenerAdapter(this, var1) {
         final StyledPlayerControlViewLayoutManager this$0;
         final StyledPlayerControlView val$playerControlView;

         {
            this.this$0 = var1;
            this.val$playerControlView = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.setUxState(2);
            if (this.this$0.needToShowBars) {
               this.val$playerControlView.post(this.this$0.showAllBarsRunnable);
               this.this$0.needToShowBars = false;
            }
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.setUxState(3);
         }
      });
      var17.play(var14).with(ofTranslationY(0.0F, var3, var4)).with(ofTranslationY(0.0F, var3, var5));
      AnimatorSet var9 = new AnimatorSet();
      this.showMainBarAnimator = var9;
      var9.setDuration(250L);
      var9.addListener(new AnimatorListenerAdapter(this) {
         final StyledPlayerControlViewLayoutManager this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.setUxState(0);
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.setUxState(4);
         }
      });
      var9.play(var13).with(ofTranslationY(var2, 0.0F, var4)).with(ofTranslationY(var2, 0.0F, var5));
      AnimatorSet var10 = new AnimatorSet();
      this.showAllBarsAnimator = var10;
      var10.setDuration(250L);
      var10.addListener(new AnimatorListenerAdapter(this) {
         final StyledPlayerControlViewLayoutManager this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.setUxState(0);
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.setUxState(4);
         }
      });
      var10.play(var13).with(ofTranslationY(var3, 0.0F, var4)).with(ofTranslationY(var3, 0.0F, var5));
      ValueAnimator var11 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      this.overflowShowAnimator = var11;
      var11.setDuration(250L);
      var11.addUpdateListener(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda5(this));
      var11.addListener(new AnimatorListenerAdapter(this) {
         final StyledPlayerControlViewLayoutManager this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            if (this.this$0.basicControls != null) {
               this.this$0.basicControls.setVisibility(4);
            }
         }

         public void onAnimationStart(Animator var1) {
            if (this.this$0.extraControlsScrollView != null) {
               this.this$0.extraControlsScrollView.setVisibility(0);
               this.this$0.extraControlsScrollView.setTranslationX((float)this.this$0.extraControlsScrollView.getWidth());
               this.this$0.extraControlsScrollView.scrollTo(this.this$0.extraControlsScrollView.getWidth(), 0);
            }
         }
      });
      ValueAnimator var12 = ValueAnimator.ofFloat(new float[]{1.0F, 0.0F});
      this.overflowHideAnimator = var12;
      var12.setDuration(250L);
      var12.addUpdateListener(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda6(this));
      var12.addListener(new AnimatorListenerAdapter(this) {
         final StyledPlayerControlViewLayoutManager this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            if (this.this$0.extraControlsScrollView != null) {
               this.this$0.extraControlsScrollView.setVisibility(4);
            }
         }

         public void onAnimationStart(Animator var1) {
            if (this.this$0.basicControls != null) {
               this.this$0.basicControls.setVisibility(0);
            }
         }
      });
   }

   private void animateOverflow(float var1) {
      ViewGroup var3 = this.extraControlsScrollView;
      if (var3 != null) {
         int var2 = (int)((float)var3.getWidth() * (1.0F - var1));
         this.extraControlsScrollView.setTranslationX((float)var2);
      }

      var3 = this.timeView;
      if (var3 != null) {
         var3.setAlpha(1.0F - var1);
      }

      var3 = this.basicControls;
      if (var3 != null) {
         var3.setAlpha(1.0F - var1);
      }
   }

   private static int getHeightWithMargins(View var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var2 = var0.getHeight();
         LayoutParams var3 = var0.getLayoutParams();
         int var1 = var2;
         if (var3 instanceof MarginLayoutParams) {
            MarginLayoutParams var4 = (MarginLayoutParams)var3;
            var1 = var2 + var4.topMargin + var4.bottomMargin;
         }

         return var1;
      }
   }

   private static int getWidthWithMargins(View var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var2 = var0.getWidth();
         LayoutParams var3 = var0.getLayoutParams();
         int var1 = var2;
         if (var3 instanceof MarginLayoutParams) {
            MarginLayoutParams var4 = (MarginLayoutParams)var3;
            var1 = var2 + var4.leftMargin + var4.rightMargin;
         }

         return var1;
      }
   }

   private void hideAllBars() {
      this.hideAllBarsAnimator.start();
   }

   private void hideController() {
      this.setUxState(2);
   }

   private void hideMainBar() {
      this.hideMainBarAnimator.start();
      this.postDelayedRunnable(this.hideProgressBarRunnable, 2000L);
   }

   private void hideProgressBar() {
      this.hideProgressBarAnimator.start();
   }

   private static ObjectAnimator ofTranslationY(float var0, float var1, View var2) {
      return ObjectAnimator.ofFloat(var2, "translationY", new float[]{var0, var1});
   }

   private void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      boolean var10 = this.useMinimalMode();
      if (this.isMinimalMode != var10) {
         this.isMinimalMode = var10;
         var1.post(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda9(this));
      }

      boolean var11;
      if (var4 - var2 != var8 - var6) {
         var11 = true;
      } else {
         var11 = false;
      }

      if (!this.isMinimalMode && var11) {
         var1.post(new StyledPlayerControlViewLayoutManager$$ExternalSyntheticLambda10(this));
      }
   }

   private void onLayoutWidthChanged() {
      if (this.basicControls != null && this.extraControls != null) {
         int var4 = this.playerControlView.getWidth() - this.playerControlView.getPaddingLeft() - this.playerControlView.getPaddingRight();

         while (true) {
            int var1 = this.extraControls.getChildCount();
            byte var3 = 0;
            if (var1 <= 1) {
               View var14 = this.overflowShowButton;
               if (var14 != null) {
                  var14.setVisibility(8);
               }

               int var2 = getWidthWithMargins(this.timeView);
               int var5 = this.basicControls.getChildCount() - 1;

               for (int var9 = 0; var9 < var5; var9++) {
                  var2 += getWidthWithMargins(this.basicControls.getChildAt(var9));
               }

               if (var2 > var4) {
                  var14 = this.overflowShowButton;
                  var1 = var2;
                  if (var14 != null) {
                     var14.setVisibility(0);
                     var1 = var2 + getWidthWithMargins(this.overflowShowButton);
                  }

                  ArrayList var7 = new ArrayList();

                  for (int var12 = 0; var12 < var5; var12++) {
                     var14 = this.basicControls.getChildAt(var12);
                     var1 -= getWidthWithMargins(var14);
                     var7.add(var14);
                     if (var1 <= var4) {
                        break;
                     }
                  }

                  if (!var7.isEmpty()) {
                     this.basicControls.removeViews(0, var7.size());

                     for (int var11 = var3; var11 < var7.size(); var11++) {
                        var2 = this.extraControls.getChildCount();
                        this.extraControls.addView((View)var7.get(var11), var2 - 1);
                     }
                  }
               } else {
                  ViewGroup var17 = this.extraControlsScrollView;
                  if (var17 != null && var17.getVisibility() == 0 && !this.overflowHideAnimator.isStarted()) {
                     this.overflowShowAnimator.cancel();
                     this.overflowHideAnimator.start();
                  }
               }
               break;
            }

            var1 = this.extraControls.getChildCount() - 2;
            View var6 = this.extraControls.getChildAt(var1);
            this.extraControls.removeViewAt(var1);
            this.basicControls.addView(var6, 0);
         }
      }
   }

   private void onOverflowButtonClick(View var1) {
      this.resetHideCallbacks();
      if (var1.getId() == R.id.exo_overflow_show) {
         this.overflowShowAnimator.start();
      } else if (var1.getId() == R.id.exo_overflow_hide) {
         this.overflowHideAnimator.start();
      }
   }

   private void postDelayedRunnable(Runnable var1, long var2) {
      if (var2 >= 0L) {
         this.playerControlView.postDelayed(var1, var2);
      }
   }

   private void setUxState(int var1) {
      int var2 = this.uxState;
      this.uxState = var1;
      if (var1 == 2) {
         this.playerControlView.setVisibility(8);
      } else if (var2 == 2) {
         this.playerControlView.setVisibility(0);
      }

      if (var2 != var1) {
         this.playerControlView.notifyOnVisibilityChange();
      }
   }

   private boolean shouldHideInMinimalMode(View var1) {
      int var2 = var1.getId();
      boolean var3;
      if (var2 != R.id.exo_bottom_bar
         && var2 != R.id.exo_prev
         && var2 != R.id.exo_next
         && var2 != R.id.exo_rew
         && var2 != R.id.exo_rew_with_amount
         && var2 != R.id.exo_ffwd
         && var2 != R.id.exo_ffwd_with_amount) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   private void showAllBars() {
      if (!this.animationEnabled) {
         this.setUxState(0);
         this.resetHideCallbacks();
      } else {
         int var1 = this.uxState;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 == 4) {
                     return;
                  }
               } else {
                  this.needToShowBars = true;
               }
            } else {
               this.showAllBarsAnimator.start();
            }
         } else {
            this.showMainBarAnimator.start();
         }

         this.resetHideCallbacks();
      }
   }

   private void updateLayoutForSizeChange() {
      ViewGroup var2 = this.minimalControls;
      if (var2 != null) {
         byte var1;
         if (this.isMinimalMode) {
            var1 = 0;
         } else {
            var1 = 4;
         }

         var2.setVisibility(var1);
      }

      View var7 = this.timeBar;
      if (var7 != null) {
         MarginLayoutParams var8 = (MarginLayoutParams)var7.getLayoutParams();
         int var4 = this.playerControlView.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
         if (this.isMinimalMode) {
            var4 = 0;
         }

         var8.bottomMargin = var4;
         this.timeBar.setLayoutParams(var8);
         View var9 = this.timeBar;
         if (var9 instanceof DefaultTimeBar) {
            DefaultTimeBar var10 = (DefaultTimeBar)var9;
            if (this.isMinimalMode) {
               var10.hideScrubber(true);
            } else {
               var4 = this.uxState;
               if (var4 == 1) {
                  var10.hideScrubber(false);
               } else if (var4 != 3) {
                  var10.showScrubber();
               }
            }
         }
      }

      for (View var11 : this.shownButtons) {
         byte var6;
         if (this.isMinimalMode && this.shouldHideInMinimalMode(var11)) {
            var6 = 4;
         } else {
            var6 = 0;
         }

         var11.setVisibility(var6);
      }
   }

   private boolean useMinimalMode() {
      int var6 = this.playerControlView.getWidth();
      int var5 = this.playerControlView.getPaddingLeft();
      int var8 = this.playerControlView.getPaddingRight();
      int var3 = this.playerControlView.getHeight();
      int var4 = this.playerControlView.getPaddingBottom();
      int var7 = this.playerControlView.getPaddingTop();
      int var9 = getWidthWithMargins(this.centerControls);
      ViewGroup var12 = this.centerControls;
      boolean var11 = false;
      int var1;
      if (var12 != null) {
         var1 = var12.getPaddingLeft() + this.centerControls.getPaddingRight();
      } else {
         var1 = 0;
      }

      int var10 = getHeightWithMargins(this.centerControls);
      var12 = this.centerControls;
      int var2;
      if (var12 != null) {
         var2 = var12.getPaddingTop() + this.centerControls.getPaddingBottom();
      } else {
         var2 = 0;
      }

      var1 = Math.max(var9 - var1, getWidthWithMargins(this.timeView) + getWidthWithMargins(this.overflowShowButton));
      var9 = getHeightWithMargins(this.bottomBar);
      if (var6 - var5 - var8 <= var1 || var3 - var4 - var7 <= var10 - var2 + var9 * 2) {
         var11 = true;
      }

      return var11;
   }

   public boolean getShowButton(View var1) {
      boolean var2;
      if (var1 != null && this.shownButtons.contains(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void hide() {
      int var1 = this.uxState;
      if (var1 != 3 && var1 != 2) {
         this.removeHideCallbacks();
         if (!this.animationEnabled) {
            this.hideController();
         } else if (this.uxState == 1) {
            this.hideProgressBar();
         } else {
            this.hideAllBars();
         }
      }
   }

   public void hideImmediately() {
      int var1 = this.uxState;
      if (var1 != 3 && var1 != 2) {
         this.removeHideCallbacks();
         this.hideController();
      }
   }

   public boolean isAnimationEnabled() {
      return this.animationEnabled;
   }

   public boolean isFullyVisible() {
      boolean var1;
      if (this.uxState == 0 && this.playerControlView.isVisible()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void onAttachedToWindow() {
      this.playerControlView.addOnLayoutChangeListener(this.onLayoutChangeListener);
   }

   public void onDetachedFromWindow() {
      this.playerControlView.removeOnLayoutChangeListener(this.onLayoutChangeListener);
   }

   public void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      View var6 = this.controlsBackground;
      if (var6 != null) {
         var6.layout(0, 0, var4 - var2, var5 - var3);
      }
   }

   public void removeHideCallbacks() {
      this.playerControlView.removeCallbacks(this.hideControllerRunnable);
      this.playerControlView.removeCallbacks(this.hideAllBarsRunnable);
      this.playerControlView.removeCallbacks(this.hideMainBarRunnable);
      this.playerControlView.removeCallbacks(this.hideProgressBarRunnable);
   }

   public void resetHideCallbacks() {
      if (this.uxState != 3) {
         this.removeHideCallbacks();
         int var1 = this.playerControlView.getShowTimeoutMs();
         if (var1 > 0) {
            if (!this.animationEnabled) {
               this.postDelayedRunnable(this.hideControllerRunnable, (long)var1);
            } else if (this.uxState == 1) {
               this.postDelayedRunnable(this.hideProgressBarRunnable, 2000L);
            } else {
               this.postDelayedRunnable(this.hideMainBarRunnable, (long)var1);
            }
         }
      }
   }

   public void setAnimationEnabled(boolean var1) {
      this.animationEnabled = var1;
   }

   public void setShowButton(View var1, boolean var2) {
      if (var1 != null) {
         if (!var2) {
            var1.setVisibility(8);
            this.shownButtons.remove(var1);
         } else {
            if (this.isMinimalMode && this.shouldHideInMinimalMode(var1)) {
               var1.setVisibility(4);
            } else {
               var1.setVisibility(0);
            }

            this.shownButtons.add(var1);
         }
      }
   }

   public void show() {
      if (!this.playerControlView.isVisible()) {
         this.playerControlView.setVisibility(0);
         this.playerControlView.updateAll();
         this.playerControlView.requestPlayPauseFocus();
      }

      this.showAllBars();
   }
}
