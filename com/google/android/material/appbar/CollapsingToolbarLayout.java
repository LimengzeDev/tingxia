package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.Region.Op;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout;
import androidx.appcompat.R.style;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CollapsingToolbarLayout extends FrameLayout {
   private static final int DEFAULT_SCRIM_ANIMATION_DURATION = 600;
   private static final int DEF_STYLE_RES = R.style.Widget_Design_CollapsingToolbar;
   public static final int TITLE_COLLAPSE_MODE_FADE = 1;
   public static final int TITLE_COLLAPSE_MODE_SCALE = 0;
   final CollapsingTextHelper collapsingTextHelper;
   private boolean collapsingTitleEnabled;
   private Drawable contentScrim;
   int currentOffset;
   private boolean drawCollapsingTitle;
   private View dummyView;
   final ElevationOverlayProvider elevationOverlayProvider;
   private int expandedMarginBottom;
   private int expandedMarginEnd;
   private int expandedMarginStart;
   private int expandedMarginTop;
   private int extraMultilineHeight;
   private boolean extraMultilineHeightEnabled;
   private boolean forceApplySystemWindowInsetTop;
   WindowInsetsCompat lastInsets;
   private AppBarLayout.OnOffsetChangedListener onOffsetChangedListener;
   private boolean refreshToolbar;
   private int scrimAlpha;
   private long scrimAnimationDuration;
   private ValueAnimator scrimAnimator;
   private int scrimVisibleHeightTrigger;
   private boolean scrimsAreShown;
   Drawable statusBarScrim;
   private int titleCollapseMode;
   private final Rect tmpRect;
   private ViewGroup toolbar;
   private View toolbarDirectChild;
   private int toolbarId;
   private int topInsetApplied;

   public CollapsingToolbarLayout(Context var1) {
      this(var1, null);
   }

   public CollapsingToolbarLayout(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.collapsingToolbarLayoutStyle);
   }

   public CollapsingToolbarLayout(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      this.refreshToolbar = true;
      this.tmpRect = new Rect();
      this.scrimVisibleHeightTrigger = -1;
      this.topInsetApplied = 0;
      this.extraMultilineHeight = 0;
      var1 = this.getContext();
      CollapsingTextHelper var5 = new CollapsingTextHelper(this);
      this.collapsingTextHelper = var5;
      var5.setTextSizeInterpolator(AnimationUtils.DECELERATE_INTERPOLATOR);
      var5.setRtlTextDirectionHeuristicsEnabled(false);
      this.elevationOverlayProvider = new ElevationOverlayProvider(var1);
      TypedArray var7 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.CollapsingToolbarLayout, var3, var4);
      var5.setExpandedTextGravity(var7.getInt(R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
      var5.setCollapsedTextGravity(var7.getInt(R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
      var3 = var7.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
      this.expandedMarginBottom = var3;
      this.expandedMarginEnd = var3;
      this.expandedMarginTop = var3;
      this.expandedMarginStart = var3;
      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
         this.expandedMarginStart = var7.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
         this.expandedMarginEnd = var7.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
         this.expandedMarginTop = var7.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
         this.expandedMarginBottom = var7.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
      }

      this.collapsingTitleEnabled = var7.getBoolean(R.styleable.CollapsingToolbarLayout_titleEnabled, true);
      this.setTitle(var7.getText(R.styleable.CollapsingToolbarLayout_title));
      var5.setExpandedTextAppearance(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
      var5.setCollapsedTextAppearance(style.TextAppearance_AppCompat_Widget_ActionBar_Title);
      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
         var5.setExpandedTextAppearance(var7.getResourceId(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
         var5.setCollapsedTextAppearance(var7.getResourceId(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleTextColor)) {
         var5.setExpandedTextColor(MaterialResources.getColorStateList(var1, var7, R.styleable.CollapsingToolbarLayout_expandedTitleTextColor));
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_collapsedTitleTextColor)) {
         var5.setCollapsedTextColor(MaterialResources.getColorStateList(var1, var7, R.styleable.CollapsingToolbarLayout_collapsedTitleTextColor));
      }

      this.scrimVisibleHeightTrigger = var7.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_maxLines)) {
         var5.setMaxLines(var7.getInt(R.styleable.CollapsingToolbarLayout_maxLines, 1));
      }

      if (var7.hasValue(R.styleable.CollapsingToolbarLayout_titlePositionInterpolator)) {
         var5.setPositionInterpolator(
            android.view.animation.AnimationUtils.loadInterpolator(var1, var7.getResourceId(R.styleable.CollapsingToolbarLayout_titlePositionInterpolator, 0))
         );
      }

      this.scrimAnimationDuration = (long)var7.getInt(R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
      this.setContentScrim(var7.getDrawable(R.styleable.CollapsingToolbarLayout_contentScrim));
      this.setStatusBarScrim(var7.getDrawable(R.styleable.CollapsingToolbarLayout_statusBarScrim));
      this.setTitleCollapseMode(var7.getInt(R.styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
      this.toolbarId = var7.getResourceId(R.styleable.CollapsingToolbarLayout_toolbarId, -1);
      this.forceApplySystemWindowInsetTop = var7.getBoolean(R.styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
      this.extraMultilineHeightEnabled = var7.getBoolean(R.styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
      var7.recycle();
      this.setWillNotDraw(false);
      ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener(this) {
         final CollapsingToolbarLayout this$0;

         {
            this.this$0 = var1;
         }

         public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2) {
            return this.this$0.onWindowInsetChanged(var2);
         }
      });
   }

   private void animateScrim(int var1) {
      this.ensureToolbar();
      ValueAnimator var2 = this.scrimAnimator;
      if (var2 == null) {
         ValueAnimator var3 = new ValueAnimator();
         this.scrimAnimator = var3;
         TimeInterpolator var4;
         if (var1 > this.scrimAlpha) {
            var4 = AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
         } else {
            var4 = AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
         }

         var3.setInterpolator(var4);
         this.scrimAnimator.addUpdateListener(new AnimatorUpdateListener(this) {
            final CollapsingToolbarLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0.setScrimAlpha((Integer)var1.getAnimatedValue());
            }
         });
      } else if (var2.isRunning()) {
         this.scrimAnimator.cancel();
      }

      this.scrimAnimator.setDuration(this.scrimAnimationDuration);
      this.scrimAnimator.setIntValues(new int[]{this.scrimAlpha, var1});
      this.scrimAnimator.start();
   }

   private void disableLiftOnScrollIfNeeded(AppBarLayout var1) {
      if (this.isTitleCollapseFadeMode()) {
         var1.setLiftOnScroll(false);
      }
   }

   private void ensureToolbar() {
      if (this.refreshToolbar) {
         Object var4 = null;
         this.toolbar = null;
         this.toolbarDirectChild = null;
         int var1 = this.toolbarId;
         if (var1 != -1) {
            ViewGroup var3 = (ViewGroup)this.findViewById(var1);
            this.toolbar = var3;
            if (var3 != null) {
               this.toolbarDirectChild = this.findDirectChild(var3);
            }
         }

         if (this.toolbar == null) {
            int var2 = this.getChildCount();
            var1 = 0;

            ViewGroup var6;
            while (true) {
               var6 = (ViewGroup)var4;
               if (var1 >= var2) {
                  break;
               }

               View var7 = this.getChildAt(var1);
               if (isToolbar(var7)) {
                  var6 = (ViewGroup)var7;
                  break;
               }

               var1++;
            }

            this.toolbar = var6;
         }

         this.updateDummyView();
         this.refreshToolbar = false;
      }
   }

   private View findDirectChild(View var1) {
      ViewParent var3 = var1.getParent();
      View var2 = var1;

      for (ViewParent var4 = var3; var4 != this && var4 != null; var4 = var4.getParent()) {
         if (var4 instanceof View) {
            var2 = (View)var4;
         }
      }

      return var2;
   }

   private static int getHeightWithMargins(View var0) {
      android.view.ViewGroup.LayoutParams var1 = var0.getLayoutParams();
      if (var1 instanceof MarginLayoutParams) {
         MarginLayoutParams var2 = (MarginLayoutParams)var1;
         return var0.getMeasuredHeight() + var2.topMargin + var2.bottomMargin;
      } else {
         return var0.getMeasuredHeight();
      }
   }

   private static CharSequence getToolbarTitle(View var0) {
      if (var0 instanceof Toolbar) {
         return ((Toolbar)var0).getTitle();
      } else {
         return VERSION.SDK_INT >= 21 && var0 instanceof android.widget.Toolbar ? ((android.widget.Toolbar)var0).getTitle() : null;
      }
   }

   static ViewOffsetHelper getViewOffsetHelper(View var0) {
      ViewOffsetHelper var2 = (ViewOffsetHelper)var0.getTag(R.id.view_offset_helper);
      ViewOffsetHelper var1 = var2;
      if (var2 == null) {
         var1 = new ViewOffsetHelper(var0);
         var0.setTag(R.id.view_offset_helper, var1);
      }

      return var1;
   }

   private boolean isTitleCollapseFadeMode() {
      int var1 = this.titleCollapseMode;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private static boolean isToolbar(View var0) {
      boolean var1;
      if (var0 instanceof Toolbar || VERSION.SDK_INT >= 21 && var0 instanceof android.widget.Toolbar) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isToolbarChild(View var1) {
      View var3 = this.toolbarDirectChild;
      boolean var2 = true;
      if (var3 != null && var3 != this ? var1 != var3 : var1 != this.toolbar) {
         var2 = false;
      }

      return var2;
   }

   private void updateCollapsedBounds(boolean var1) {
      Toolbar var12 = this.toolbarDirectChild;
      if (var12 == null) {
         var12 = this.toolbar;
      }

      int var7 = this.getMaxOffsetForPinChild(var12);
      DescendantOffsetUtils.getDescendantRect(this, this.dummyView, this.tmpRect);
      var12 = this.toolbar;
      boolean var11 = var12 instanceof Toolbar;
      int var3 = 0;
      int var2;
      int var4;
      int var5;
      if (var11) {
         var12 = (Toolbar)var12;
         var3 = var12.getTitleMarginStart();
         var2 = var12.getTitleMarginEnd();
         var5 = var12.getTitleMarginTop();
         var4 = var12.getTitleMarginBottom();
      } else {
         label28: {
            if (VERSION.SDK_INT >= 24) {
               ViewGroup var15 = this.toolbar;
               if (var15 instanceof android.widget.Toolbar) {
                  android.widget.Toolbar var16 = (android.widget.Toolbar)var15;
                  var3 = var16.getTitleMarginStart();
                  var2 = var16.getTitleMarginEnd();
                  var5 = var16.getTitleMarginTop();
                  var4 = var16.getTitleMarginBottom();
                  break label28;
               }
            }

            var4 = 0;
            var2 = 0;
            var5 = 0;
         }
      }

      CollapsingTextHelper var17 = this.collapsingTextHelper;
      int var8 = this.tmpRect.left;
      int var6;
      if (var1) {
         var6 = var2;
      } else {
         var6 = var3;
      }

      int var10 = this.tmpRect.top;
      int var9 = this.tmpRect.right;
      if (!var1) {
         var3 = var2;
      }

      var17.setCollapsedBounds(var8 + var6, var10 + var7 + var5, var9 - var3, this.tmpRect.bottom + var7 - var4);
   }

   private void updateContentDescriptionFromTitle() {
      this.setContentDescription(this.getTitle());
   }

   private void updateContentScrimBounds(Drawable var1, int var2, int var3) {
      this.updateContentScrimBounds(var1, this.toolbar, var2, var3);
   }

   private void updateContentScrimBounds(Drawable var1, View var2, int var3, int var4) {
      int var5 = var4;
      if (this.isTitleCollapseFadeMode()) {
         var5 = var4;
         if (var2 != null) {
            var5 = var4;
            if (this.collapsingTitleEnabled) {
               var5 = var2.getBottom();
            }
         }
      }

      var1.setBounds(0, 0, var3, var5);
   }

   private void updateDummyView() {
      if (!this.collapsingTitleEnabled) {
         View var1 = this.dummyView;
         if (var1 != null) {
            ViewParent var2 = var1.getParent();
            if (var2 instanceof ViewGroup) {
               ((ViewGroup)var2).removeView(this.dummyView);
            }
         }
      }

      if (this.collapsingTitleEnabled && this.toolbar != null) {
         if (this.dummyView == null) {
            this.dummyView = new View(this.getContext());
         }

         if (this.dummyView.getParent() == null) {
            this.toolbar.addView(this.dummyView, -1, -1);
         }
      }
   }

   private void updateTextBounds(int var1, int var2, int var3, int var4, boolean var5) {
      if (this.collapsingTitleEnabled) {
         View var12 = this.dummyView;
         if (var12 != null) {
            boolean var10 = ViewCompat.isAttachedToWindow(var12);
            boolean var11 = false;
            if (var10 && this.dummyView.getVisibility() == 0) {
               var10 = true;
            } else {
               var10 = false;
            }

            this.drawCollapsingTitle = var10;
            if (var10 || var5) {
               var10 = var11;
               if (ViewCompat.getLayoutDirection(this) == 1) {
                  var10 = true;
               }

               this.updateCollapsedBounds(var10);
               CollapsingTextHelper var15 = this.collapsingTextHelper;
               int var6;
               if (var10) {
                  var6 = this.expandedMarginEnd;
               } else {
                  var6 = this.expandedMarginStart;
               }

               int var9 = this.tmpRect.top;
               int var8 = this.expandedMarginTop;
               int var7;
               if (var10) {
                  var7 = this.expandedMarginStart;
               } else {
                  var7 = this.expandedMarginEnd;
               }

               var15.setExpandedBounds(var6, var9 + var8, var3 - var1 - var7, var4 - var2 - this.expandedMarginBottom);
               this.collapsingTextHelper.recalculate(var5);
            }
         }
      }
   }

   private void updateTitleFromToolbarIfNeeded() {
      if (this.toolbar != null && this.collapsingTitleEnabled && TextUtils.isEmpty(this.collapsingTextHelper.getText())) {
         this.setTitle(getToolbarTitle(this.toolbar));
      }
   }

   protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return var1 instanceof CollapsingToolbarLayout.LayoutParams;
   }

   public void draw(Canvas var1) {
      super.draw(var1);
      this.ensureToolbar();
      if (this.toolbar == null) {
         Drawable var3 = this.contentScrim;
         if (var3 != null && this.scrimAlpha > 0) {
            var3.mutate().setAlpha(this.scrimAlpha);
            this.contentScrim.draw(var1);
         }
      }

      if (this.collapsingTitleEnabled && this.drawCollapsingTitle) {
         if (this.toolbar != null
            && this.contentScrim != null
            && this.scrimAlpha > 0
            && this.isTitleCollapseFadeMode()
            && this.collapsingTextHelper.getExpansionFraction() < this.collapsingTextHelper.getFadeModeThresholdFraction()) {
            int var2 = var1.save();
            var1.clipRect(this.contentScrim.getBounds(), Op.DIFFERENCE);
            this.collapsingTextHelper.draw(var1);
            var1.restoreToCount(var2);
         } else {
            this.collapsingTextHelper.draw(var1);
         }
      }

      if (this.statusBarScrim != null && this.scrimAlpha > 0) {
         WindowInsetsCompat var5 = this.lastInsets;
         int var4;
         if (var5 != null) {
            var4 = var5.getSystemWindowInsetTop();
         } else {
            var4 = 0;
         }

         if (var4 > 0) {
            this.statusBarScrim.setBounds(0, -this.currentOffset, this.getWidth(), var4 - this.currentOffset);
            this.statusBarScrim.mutate().setAlpha(this.scrimAlpha);
            this.statusBarScrim.draw(var1);
         }
      }
   }

   protected boolean drawChild(Canvas var1, View var2, long var3) {
      Drawable var8 = this.contentScrim;
      boolean var7 = true;
      boolean var5;
      if (var8 != null && this.scrimAlpha > 0 && this.isToolbarChild(var2)) {
         this.updateContentScrimBounds(this.contentScrim, var2, this.getWidth(), this.getHeight());
         this.contentScrim.mutate().setAlpha(this.scrimAlpha);
         this.contentScrim.draw(var1);
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var6 = var7;
      if (!super.drawChild(var1, var2, var3)) {
         if (var5) {
            var6 = var7;
         } else {
            var6 = false;
         }
      }

      return var6;
   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      int[] var3 = this.getDrawableState();
      Drawable var4 = this.statusBarScrim;
      boolean var2 = false;
      boolean var1 = var2;
      if (var4 != null) {
         var1 = var2;
         if (var4.isStateful()) {
            var1 = false | var4.setState(var3);
         }
      }

      var4 = this.contentScrim;
      var2 = var1;
      if (var4 != null) {
         var2 = var1;
         if (var4.isStateful()) {
            var2 = var1 | var4.setState(var3);
         }
      }

      CollapsingTextHelper var8 = this.collapsingTextHelper;
      var1 = var2;
      if (var8 != null) {
         var1 = var2 | var8.setState(var3);
      }

      if (var1) {
         this.invalidate();
      }
   }

   protected CollapsingToolbarLayout.LayoutParams generateDefaultLayoutParams() {
      return new CollapsingToolbarLayout.LayoutParams(-1, -1);
   }

   public android.widget.FrameLayout.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new CollapsingToolbarLayout.LayoutParams(this.getContext(), var1);
   }

   protected android.widget.FrameLayout.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return new CollapsingToolbarLayout.LayoutParams(var1);
   }

   public int getCollapsedTitleGravity() {
      return this.collapsingTextHelper.getCollapsedTextGravity();
   }

   public Typeface getCollapsedTitleTypeface() {
      return this.collapsingTextHelper.getCollapsedTypeface();
   }

   public Drawable getContentScrim() {
      return this.contentScrim;
   }

   public int getExpandedTitleGravity() {
      return this.collapsingTextHelper.getExpandedTextGravity();
   }

   public int getExpandedTitleMarginBottom() {
      return this.expandedMarginBottom;
   }

   public int getExpandedTitleMarginEnd() {
      return this.expandedMarginEnd;
   }

   public int getExpandedTitleMarginStart() {
      return this.expandedMarginStart;
   }

   public int getExpandedTitleMarginTop() {
      return this.expandedMarginTop;
   }

   public Typeface getExpandedTitleTypeface() {
      return this.collapsingTextHelper.getExpandedTypeface();
   }

   public int getHyphenationFrequency() {
      return this.collapsingTextHelper.getHyphenationFrequency();
   }

   public int getLineCount() {
      return this.collapsingTextHelper.getLineCount();
   }

   public float getLineSpacingAdd() {
      return this.collapsingTextHelper.getLineSpacingAdd();
   }

   public float getLineSpacingMultiplier() {
      return this.collapsingTextHelper.getLineSpacingMultiplier();
   }

   public int getMaxLines() {
      return this.collapsingTextHelper.getMaxLines();
   }

   final int getMaxOffsetForPinChild(View var1) {
      ViewOffsetHelper var2 = getViewOffsetHelper(var1);
      CollapsingToolbarLayout.LayoutParams var3 = (CollapsingToolbarLayout.LayoutParams)var1.getLayoutParams();
      return this.getHeight() - var2.getLayoutTop() - var1.getHeight() - var3.bottomMargin;
   }

   int getScrimAlpha() {
      return this.scrimAlpha;
   }

   public long getScrimAnimationDuration() {
      return this.scrimAnimationDuration;
   }

   public int getScrimVisibleHeightTrigger() {
      int var1 = this.scrimVisibleHeightTrigger;
      if (var1 >= 0) {
         return var1 + this.topInsetApplied + this.extraMultilineHeight;
      } else {
         WindowInsetsCompat var3 = this.lastInsets;
         if (var3 != null) {
            var1 = var3.getSystemWindowInsetTop();
         } else {
            var1 = 0;
         }

         int var2 = ViewCompat.getMinimumHeight(this);
         return var2 > 0 ? Math.min(var2 * 2 + var1, this.getHeight()) : this.getHeight() / 3;
      }
   }

   public Drawable getStatusBarScrim() {
      return this.statusBarScrim;
   }

   public CharSequence getTitle() {
      CharSequence var1;
      if (this.collapsingTitleEnabled) {
         var1 = this.collapsingTextHelper.getText();
      } else {
         var1 = null;
      }

      return var1;
   }

   public int getTitleCollapseMode() {
      return this.titleCollapseMode;
   }

   public TimeInterpolator getTitlePositionInterpolator() {
      return this.collapsingTextHelper.getPositionInterpolator();
   }

   public boolean isExtraMultilineHeightEnabled() {
      return this.extraMultilineHeightEnabled;
   }

   public boolean isForceApplySystemWindowInsetTop() {
      return this.forceApplySystemWindowInsetTop;
   }

   public boolean isRtlTextDirectionHeuristicsEnabled() {
      return this.collapsingTextHelper.isRtlTextDirectionHeuristicsEnabled();
   }

   public boolean isTitleEnabled() {
      return this.collapsingTitleEnabled;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      ViewParent var1 = this.getParent();
      if (var1 instanceof AppBarLayout) {
         AppBarLayout var2 = (AppBarLayout)var1;
         this.disableLiftOnScrollIfNeeded(var2);
         ViewCompat.setFitsSystemWindows(this, ViewCompat.getFitsSystemWindows(var2));
         if (this.onOffsetChangedListener == null) {
            this.onOffsetChangedListener = new CollapsingToolbarLayout.OffsetUpdateListener(this);
         }

         var2.addOnOffsetChangedListener(this.onOffsetChangedListener);
         ViewCompat.requestApplyInsets(this);
      }
   }

   protected void onDetachedFromWindow() {
      ViewParent var2 = this.getParent();
      AppBarLayout.OnOffsetChangedListener var1 = this.onOffsetChangedListener;
      if (var1 != null && var2 instanceof AppBarLayout) {
         ((AppBarLayout)var2).removeOnOffsetChangedListener(var1);
      }

      super.onDetachedFromWindow();
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      WindowInsetsCompat var10 = this.lastInsets;
      byte var7 = 0;
      if (var10 != null) {
         int var9 = var10.getSystemWindowInsetTop();
         int var8 = this.getChildCount();

         for (int var6 = 0; var6 < var8; var6++) {
            View var15 = this.getChildAt(var6);
            if (!ViewCompat.getFitsSystemWindows(var15) && var15.getTop() < var9) {
               ViewCompat.offsetTopAndBottom(var15, var9);
            }
         }
      }

      int var14 = this.getChildCount();

      for (int var13 = 0; var13 < var14; var13++) {
         getViewOffsetHelper(this.getChildAt(var13)).onViewLayout();
      }

      this.updateTextBounds(var2, var3, var4, var5, false);
      this.updateTitleFromToolbarIfNeeded();
      this.updateScrimVisibility();
      var3 = this.getChildCount();

      for (int var11 = var7; var11 < var3; var11++) {
         getViewOffsetHelper(this.getChildAt(var11)).applyOffsets();
      }
   }

   protected void onMeasure(int var1, int var2) {
      this.ensureToolbar();
      super.onMeasure(var1, var2);
      int var3 = MeasureSpec.getMode(var2);
      WindowInsetsCompat var4 = this.lastInsets;
      if (var4 != null) {
         var2 = var4.getSystemWindowInsetTop();
      } else {
         var2 = 0;
      }

      if ((var3 == 0 || this.forceApplySystemWindowInsetTop) && var2 > 0) {
         this.topInsetApplied = var2;
         super.onMeasure(var1, MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() + var2, 1073741824));
      }

      if (this.extraMultilineHeightEnabled && this.collapsingTextHelper.getMaxLines() > 1) {
         this.updateTitleFromToolbarIfNeeded();
         this.updateTextBounds(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight(), true);
         var2 = this.collapsingTextHelper.getExpandedLineCount();
         if (var2 > 1) {
            this.extraMultilineHeight = Math.round(this.collapsingTextHelper.getExpandedTextFullHeight()) * (var2 - 1);
            super.onMeasure(var1, MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() + this.extraMultilineHeight, 1073741824));
         }
      }

      ViewGroup var5 = this.toolbar;
      if (var5 != null) {
         View var8 = this.toolbarDirectChild;
         if (var8 != null && var8 != this) {
            this.setMinimumHeight(getHeightWithMargins(var8));
         } else {
            this.setMinimumHeight(getHeightWithMargins(var5));
         }
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      Drawable var5 = this.contentScrim;
      if (var5 != null) {
         this.updateContentScrimBounds(var5, var1, var2);
      }
   }

   WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat var1) {
      WindowInsetsCompat var2;
      if (ViewCompat.getFitsSystemWindows(this)) {
         var2 = var1;
      } else {
         var2 = null;
      }

      if (!ObjectsCompat.equals(this.lastInsets, var2)) {
         this.lastInsets = var2;
         this.requestLayout();
      }

      return var1.consumeSystemWindowInsets();
   }

   public void setCollapsedTitleGravity(int var1) {
      this.collapsingTextHelper.setCollapsedTextGravity(var1);
   }

   public void setCollapsedTitleTextAppearance(int var1) {
      this.collapsingTextHelper.setCollapsedTextAppearance(var1);
   }

   public void setCollapsedTitleTextColor(int var1) {
      this.setCollapsedTitleTextColor(ColorStateList.valueOf(var1));
   }

   public void setCollapsedTitleTextColor(ColorStateList var1) {
      this.collapsingTextHelper.setCollapsedTextColor(var1);
   }

   public void setCollapsedTitleTypeface(Typeface var1) {
      this.collapsingTextHelper.setCollapsedTypeface(var1);
   }

   public void setContentScrim(Drawable var1) {
      Drawable var3 = this.contentScrim;
      if (var3 != var1) {
         Drawable var2 = null;
         if (var3 != null) {
            var3.setCallback(null);
         }

         if (var1 != null) {
            var2 = var1.mutate();
         }

         this.contentScrim = var2;
         if (var2 != null) {
            this.updateContentScrimBounds(var2, this.getWidth(), this.getHeight());
            this.contentScrim.setCallback(this);
            this.contentScrim.setAlpha(this.scrimAlpha);
         }

         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   public void setContentScrimColor(int var1) {
      this.setContentScrim(new ColorDrawable(var1));
   }

   public void setContentScrimResource(int var1) {
      this.setContentScrim(ContextCompat.getDrawable(this.getContext(), var1));
   }

   public void setExpandedTitleColor(int var1) {
      this.setExpandedTitleTextColor(ColorStateList.valueOf(var1));
   }

   public void setExpandedTitleGravity(int var1) {
      this.collapsingTextHelper.setExpandedTextGravity(var1);
   }

   public void setExpandedTitleMargin(int var1, int var2, int var3, int var4) {
      this.expandedMarginStart = var1;
      this.expandedMarginTop = var2;
      this.expandedMarginEnd = var3;
      this.expandedMarginBottom = var4;
      this.requestLayout();
   }

   public void setExpandedTitleMarginBottom(int var1) {
      this.expandedMarginBottom = var1;
      this.requestLayout();
   }

   public void setExpandedTitleMarginEnd(int var1) {
      this.expandedMarginEnd = var1;
      this.requestLayout();
   }

   public void setExpandedTitleMarginStart(int var1) {
      this.expandedMarginStart = var1;
      this.requestLayout();
   }

   public void setExpandedTitleMarginTop(int var1) {
      this.expandedMarginTop = var1;
      this.requestLayout();
   }

   public void setExpandedTitleTextAppearance(int var1) {
      this.collapsingTextHelper.setExpandedTextAppearance(var1);
   }

   public void setExpandedTitleTextColor(ColorStateList var1) {
      this.collapsingTextHelper.setExpandedTextColor(var1);
   }

   public void setExpandedTitleTypeface(Typeface var1) {
      this.collapsingTextHelper.setExpandedTypeface(var1);
   }

   public void setExtraMultilineHeightEnabled(boolean var1) {
      this.extraMultilineHeightEnabled = var1;
   }

   public void setForceApplySystemWindowInsetTop(boolean var1) {
      this.forceApplySystemWindowInsetTop = var1;
   }

   public void setHyphenationFrequency(int var1) {
      this.collapsingTextHelper.setHyphenationFrequency(var1);
   }

   public void setLineSpacingAdd(float var1) {
      this.collapsingTextHelper.setLineSpacingAdd(var1);
   }

   public void setLineSpacingMultiplier(float var1) {
      this.collapsingTextHelper.setLineSpacingMultiplier(var1);
   }

   public void setMaxLines(int var1) {
      this.collapsingTextHelper.setMaxLines(var1);
   }

   public void setRtlTextDirectionHeuristicsEnabled(boolean var1) {
      this.collapsingTextHelper.setRtlTextDirectionHeuristicsEnabled(var1);
   }

   void setScrimAlpha(int var1) {
      if (var1 != this.scrimAlpha) {
         if (this.contentScrim != null) {
            ViewGroup var2 = this.toolbar;
            if (var2 != null) {
               ViewCompat.postInvalidateOnAnimation(var2);
            }
         }

         this.scrimAlpha = var1;
         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   public void setScrimAnimationDuration(long var1) {
      this.scrimAnimationDuration = var1;
   }

   public void setScrimVisibleHeightTrigger(int var1) {
      if (this.scrimVisibleHeightTrigger != var1) {
         this.scrimVisibleHeightTrigger = var1;
         this.updateScrimVisibility();
      }
   }

   public void setScrimsShown(boolean var1) {
      boolean var2;
      if (ViewCompat.isLaidOut(this) && !this.isInEditMode()) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.setScrimsShown(var1, var2);
   }

   public void setScrimsShown(boolean var1, boolean var2) {
      if (this.scrimsAreShown != var1) {
         short var3 = 255;
         if (var2) {
            if (!var1) {
               var3 = 0;
            }

            this.animateScrim(var3);
         } else {
            if (!var1) {
               var3 = 0;
            }

            this.setScrimAlpha(var3);
         }

         this.scrimsAreShown = var1;
      }
   }

   public void setStatusBarScrim(Drawable var1) {
      Drawable var4 = this.statusBarScrim;
      if (var4 != var1) {
         Drawable var3 = null;
         if (var4 != null) {
            var4.setCallback(null);
         }

         if (var1 != null) {
            var3 = var1.mutate();
         }

         this.statusBarScrim = var3;
         if (var3 != null) {
            if (var3.isStateful()) {
               this.statusBarScrim.setState(this.getDrawableState());
            }

            DrawableCompat.setLayoutDirection(this.statusBarScrim, ViewCompat.getLayoutDirection(this));
            var1 = this.statusBarScrim;
            boolean var2;
            if (this.getVisibility() == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            var1.setVisible(var2, false);
            this.statusBarScrim.setCallback(this);
            this.statusBarScrim.setAlpha(this.scrimAlpha);
         }

         ViewCompat.postInvalidateOnAnimation(this);
      }
   }

   public void setStatusBarScrimColor(int var1) {
      this.setStatusBarScrim(new ColorDrawable(var1));
   }

   public void setStatusBarScrimResource(int var1) {
      this.setStatusBarScrim(ContextCompat.getDrawable(this.getContext(), var1));
   }

   public void setTitle(CharSequence var1) {
      this.collapsingTextHelper.setText(var1);
      this.updateContentDescriptionFromTitle();
   }

   public void setTitleCollapseMode(int var1) {
      this.titleCollapseMode = var1;
      boolean var3 = this.isTitleCollapseFadeMode();
      this.collapsingTextHelper.setFadeModeEnabled(var3);
      ViewParent var4 = this.getParent();
      if (var4 instanceof AppBarLayout) {
         this.disableLiftOnScrollIfNeeded((AppBarLayout)var4);
      }

      if (var3 && this.contentScrim == null) {
         float var2 = this.getResources().getDimension(R.dimen.design_appbar_elevation);
         this.setContentScrimColor(this.elevationOverlayProvider.compositeOverlayWithThemeSurfaceColorIfNeeded(var2));
      }
   }

   public void setTitleEnabled(boolean var1) {
      if (var1 != this.collapsingTitleEnabled) {
         this.collapsingTitleEnabled = var1;
         this.updateContentDescriptionFromTitle();
         this.updateDummyView();
         this.requestLayout();
      }
   }

   public void setTitlePositionInterpolator(TimeInterpolator var1) {
      this.collapsingTextHelper.setPositionInterpolator(var1);
   }

   public void setVisibility(int var1) {
      super.setVisibility(var1);
      boolean var2;
      if (var1 == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Drawable var3 = this.statusBarScrim;
      if (var3 != null && var3.isVisible() != var2) {
         this.statusBarScrim.setVisible(var2, false);
      }

      var3 = this.contentScrim;
      if (var3 != null && var3.isVisible() != var2) {
         this.contentScrim.setVisible(var2, false);
      }
   }

   final void updateScrimVisibility() {
      if (this.contentScrim != null || this.statusBarScrim != null) {
         boolean var1;
         if (this.getHeight() + this.currentOffset < this.getScrimVisibleHeightTrigger()) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.setScrimsShown(var1);
      }
   }

   protected boolean verifyDrawable(Drawable var1) {
      boolean var2;
      if (!super.verifyDrawable(var1) && var1 != this.contentScrim && var1 != this.statusBarScrim) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static class LayoutParams extends android.widget.FrameLayout.LayoutParams {
      public static final int COLLAPSE_MODE_OFF = 0;
      public static final int COLLAPSE_MODE_PARALLAX = 2;
      public static final int COLLAPSE_MODE_PIN = 1;
      private static final float DEFAULT_PARALLAX_MULTIPLIER = 0.5F;
      int collapseMode = 0;
      float parallaxMult = 0.5F;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(int var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.CollapsingToolbarLayout_Layout);
         this.collapseMode = var3.getInt(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
         this.setParallaxMultiplier(var3.getFloat(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5F));
         var3.recycle();
      }

      public LayoutParams(android.view.ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(MarginLayoutParams var1) {
         super(var1);
      }

      public LayoutParams(android.widget.FrameLayout.LayoutParams var1) {
         super(var1);
      }

      public int getCollapseMode() {
         return this.collapseMode;
      }

      public float getParallaxMultiplier() {
         return this.parallaxMult;
      }

      public void setCollapseMode(int var1) {
         this.collapseMode = var1;
      }

      public void setParallaxMultiplier(float var1) {
         this.parallaxMult = var1;
      }
   }

   private class OffsetUpdateListener implements AppBarLayout.OnOffsetChangedListener {
      final CollapsingToolbarLayout this$0;

      OffsetUpdateListener(CollapsingToolbarLayout var1) {
         this.this$0 = var1;
      }

      @Override
      public void onOffsetChanged(AppBarLayout var1, int var2) {
         this.this$0.currentOffset = var2;
         int var5;
         if (this.this$0.lastInsets != null) {
            var5 = this.this$0.lastInsets.getSystemWindowInsetTop();
         } else {
            var5 = 0;
         }

         int var7 = this.this$0.getChildCount();

         for (int var6 = 0; var6 < var7; var6++) {
            View var9 = this.this$0.getChildAt(var6);
            CollapsingToolbarLayout.LayoutParams var10 = (CollapsingToolbarLayout.LayoutParams)var9.getLayoutParams();
            ViewOffsetHelper var11 = CollapsingToolbarLayout.getViewOffsetHelper(var9);
            int var8 = var10.collapseMode;
            if (var8 != 1) {
               if (var8 == 2) {
                  var11.setTopAndBottomOffset(Math.round((float)(-var2) * var10.parallaxMult));
               }
            } else {
               var11.setTopAndBottomOffset(MathUtils.clamp(-var2, 0, this.this$0.getMaxOffsetForPinChild(var9)));
            }
         }

         this.this$0.updateScrimVisibility();
         if (this.this$0.statusBarScrim != null && var5 > 0) {
            ViewCompat.postInvalidateOnAnimation(this.this$0);
         }

         int var14 = this.this$0.getHeight();
         var7 = var14 - ViewCompat.getMinimumHeight(this.this$0) - var5;
         var5 = this.this$0.getScrimVisibleHeightTrigger();
         CollapsingTextHelper var12 = this.this$0.collapsingTextHelper;
         float var3 = (float)(var14 - var5);
         float var4 = (float)var7;
         var12.setFadeModeStartFraction(Math.min(1.0F, var3 / var4));
         this.this$0.collapsingTextHelper.setCurrentOffsetY(this.this$0.currentOffset + var7);
         this.this$0.collapsingTextHelper.setExpansionFraction((float)Math.abs(var2) / var4);
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface TitleCollapseMode {
   }
}
