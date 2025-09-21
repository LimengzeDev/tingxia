package androidx.appcompat.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

public class ActionBarDrawerToggle implements DrawerLayout.DrawerListener {
   private final ActionBarDrawerToggle.Delegate mActivityImpl;
   private final int mCloseDrawerContentDescRes;
   boolean mDrawerIndicatorEnabled;
   private final DrawerLayout mDrawerLayout;
   private boolean mDrawerSlideAnimationEnabled = true;
   private boolean mHasCustomUpIndicator;
   private Drawable mHomeAsUpIndicator;
   private final int mOpenDrawerContentDescRes;
   private DrawerArrowDrawable mSlider;
   OnClickListener mToolbarNavigationClickListener;
   private boolean mWarnedForDisplayHomeAsUp;

   ActionBarDrawerToggle(Activity var1, Toolbar var2, DrawerLayout var3, DrawerArrowDrawable var4, int var5, int var6) {
      this.mDrawerIndicatorEnabled = true;
      this.mWarnedForDisplayHomeAsUp = false;
      if (var2 != null) {
         this.mActivityImpl = new ActionBarDrawerToggle.ToolbarCompatDelegate(var2);
         var2.setNavigationOnClickListener(new OnClickListener(this) {
            final ActionBarDrawerToggle this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               if (this.this$0.mDrawerIndicatorEnabled) {
                  this.this$0.toggle();
               } else if (this.this$0.mToolbarNavigationClickListener != null) {
                  this.this$0.mToolbarNavigationClickListener.onClick(var1);
               }
            }
         });
      } else if (var1 instanceof ActionBarDrawerToggle.DelegateProvider) {
         this.mActivityImpl = ((ActionBarDrawerToggle.DelegateProvider)var1).getDrawerToggleDelegate();
      } else {
         this.mActivityImpl = new ActionBarDrawerToggle.FrameworkActionBarDelegate(var1);
      }

      this.mDrawerLayout = var3;
      this.mOpenDrawerContentDescRes = var5;
      this.mCloseDrawerContentDescRes = var6;
      if (var4 == null) {
         this.mSlider = new DrawerArrowDrawable(this.mActivityImpl.getActionBarThemedContext());
      } else {
         this.mSlider = var4;
      }

      this.mHomeAsUpIndicator = this.getThemeUpIndicator();
   }

   public ActionBarDrawerToggle(Activity var1, DrawerLayout var2, int var3, int var4) {
      this(var1, null, var2, null, var3, var4);
   }

   public ActionBarDrawerToggle(Activity var1, DrawerLayout var2, Toolbar var3, int var4, int var5) {
      this(var1, var3, var2, null, var4, var5);
   }

   private void setPosition(float var1) {
      if (var1 == 1.0F) {
         this.mSlider.setVerticalMirror(true);
      } else if (var1 == 0.0F) {
         this.mSlider.setVerticalMirror(false);
      }

      this.mSlider.setProgress(var1);
   }

   public DrawerArrowDrawable getDrawerArrowDrawable() {
      return this.mSlider;
   }

   Drawable getThemeUpIndicator() {
      return this.mActivityImpl.getThemeUpIndicator();
   }

   public OnClickListener getToolbarNavigationClickListener() {
      return this.mToolbarNavigationClickListener;
   }

   public boolean isDrawerIndicatorEnabled() {
      return this.mDrawerIndicatorEnabled;
   }

   public boolean isDrawerSlideAnimationEnabled() {
      return this.mDrawerSlideAnimationEnabled;
   }

   public void onConfigurationChanged(Configuration var1) {
      if (!this.mHasCustomUpIndicator) {
         this.mHomeAsUpIndicator = this.getThemeUpIndicator();
      }

      this.syncState();
   }

   @Override
   public void onDrawerClosed(View var1) {
      this.setPosition(0.0F);
      if (this.mDrawerIndicatorEnabled) {
         this.setActionBarDescription(this.mOpenDrawerContentDescRes);
      }
   }

   @Override
   public void onDrawerOpened(View var1) {
      this.setPosition(1.0F);
      if (this.mDrawerIndicatorEnabled) {
         this.setActionBarDescription(this.mCloseDrawerContentDescRes);
      }
   }

   @Override
   public void onDrawerSlide(View var1, float var2) {
      if (this.mDrawerSlideAnimationEnabled) {
         this.setPosition(Math.min(1.0F, Math.max(0.0F, var2)));
      } else {
         this.setPosition(0.0F);
      }
   }

   @Override
   public void onDrawerStateChanged(int var1) {
   }

   public boolean onOptionsItemSelected(MenuItem var1) {
      if (var1 != null && var1.getItemId() == 16908332 && this.mDrawerIndicatorEnabled) {
         this.toggle();
         return true;
      } else {
         return false;
      }
   }

   void setActionBarDescription(int var1) {
      this.mActivityImpl.setActionBarDescription(var1);
   }

   void setActionBarUpIndicator(Drawable var1, int var2) {
      if (!this.mWarnedForDisplayHomeAsUp && !this.mActivityImpl.isNavigationVisible()) {
         Log.w(
            "ActionBarDrawerToggle",
            "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);"
         );
         this.mWarnedForDisplayHomeAsUp = true;
      }

      this.mActivityImpl.setActionBarUpIndicator(var1, var2);
   }

   public void setDrawerArrowDrawable(DrawerArrowDrawable var1) {
      this.mSlider = var1;
      this.syncState();
   }

   public void setDrawerIndicatorEnabled(boolean var1) {
      if (var1 != this.mDrawerIndicatorEnabled) {
         if (var1) {
            DrawerArrowDrawable var3 = this.mSlider;
            int var2;
            if (this.mDrawerLayout.isDrawerOpen(8388611)) {
               var2 = this.mCloseDrawerContentDescRes;
            } else {
               var2 = this.mOpenDrawerContentDescRes;
            }

            this.setActionBarUpIndicator(var3, var2);
         } else {
            this.setActionBarUpIndicator(this.mHomeAsUpIndicator, 0);
         }

         this.mDrawerIndicatorEnabled = var1;
      }
   }

   public void setDrawerSlideAnimationEnabled(boolean var1) {
      this.mDrawerSlideAnimationEnabled = var1;
      if (!var1) {
         this.setPosition(0.0F);
      }
   }

   public void setHomeAsUpIndicator(int var1) {
      Drawable var2;
      if (var1 != 0) {
         var2 = this.mDrawerLayout.getResources().getDrawable(var1);
      } else {
         var2 = null;
      }

      this.setHomeAsUpIndicator(var2);
   }

   public void setHomeAsUpIndicator(Drawable var1) {
      if (var1 == null) {
         this.mHomeAsUpIndicator = this.getThemeUpIndicator();
         this.mHasCustomUpIndicator = false;
      } else {
         this.mHomeAsUpIndicator = var1;
         this.mHasCustomUpIndicator = true;
      }

      if (!this.mDrawerIndicatorEnabled) {
         this.setActionBarUpIndicator(this.mHomeAsUpIndicator, 0);
      }
   }

   public void setToolbarNavigationClickListener(OnClickListener var1) {
      this.mToolbarNavigationClickListener = var1;
   }

   public void syncState() {
      if (this.mDrawerLayout.isDrawerOpen(8388611)) {
         this.setPosition(1.0F);
      } else {
         this.setPosition(0.0F);
      }

      if (this.mDrawerIndicatorEnabled) {
         DrawerArrowDrawable var2 = this.mSlider;
         int var1;
         if (this.mDrawerLayout.isDrawerOpen(8388611)) {
            var1 = this.mCloseDrawerContentDescRes;
         } else {
            var1 = this.mOpenDrawerContentDescRes;
         }

         this.setActionBarUpIndicator(var2, var1);
      }
   }

   void toggle() {
      int var1 = this.mDrawerLayout.getDrawerLockMode(8388611);
      if (this.mDrawerLayout.isDrawerVisible(8388611) && var1 != 2) {
         this.mDrawerLayout.closeDrawer(8388611);
      } else if (var1 != 1) {
         this.mDrawerLayout.openDrawer(8388611);
      }
   }

   public interface Delegate {
      Context getActionBarThemedContext();

      Drawable getThemeUpIndicator();

      boolean isNavigationVisible();

      void setActionBarDescription(int var1);

      void setActionBarUpIndicator(Drawable var1, int var2);
   }

   public interface DelegateProvider {
      ActionBarDrawerToggle.Delegate getDrawerToggleDelegate();
   }

   private static class FrameworkActionBarDelegate implements ActionBarDrawerToggle.Delegate {
      private final Activity mActivity;
      private ActionBarDrawerToggleHoneycomb.SetIndicatorInfo mSetIndicatorInfo;

      FrameworkActionBarDelegate(Activity var1) {
         this.mActivity = var1;
      }

      @Override
      public Context getActionBarThemedContext() {
         android.app.ActionBar var1 = this.mActivity.getActionBar();
         return (Context)(var1 != null ? var1.getThemedContext() : this.mActivity);
      }

      @Override
      public Drawable getThemeUpIndicator() {
         if (VERSION.SDK_INT >= 18) {
            TypedArray var2 = this.getActionBarThemedContext().obtainStyledAttributes(null, new int[]{16843531}, 16843470, 0);
            Drawable var1 = var2.getDrawable(0);
            var2.recycle();
            return var1;
         } else {
            return ActionBarDrawerToggleHoneycomb.getThemeUpIndicator(this.mActivity);
         }
      }

      @Override
      public boolean isNavigationVisible() {
         android.app.ActionBar var2 = this.mActivity.getActionBar();
         boolean var1;
         if (var2 != null && (var2.getDisplayOptions() & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public void setActionBarDescription(int var1) {
         if (VERSION.SDK_INT >= 18) {
            android.app.ActionBar var2 = this.mActivity.getActionBar();
            if (var2 != null) {
               var2.setHomeActionContentDescription(var1);
            }
         } else {
            this.mSetIndicatorInfo = ActionBarDrawerToggleHoneycomb.setActionBarDescription(this.mSetIndicatorInfo, this.mActivity, var1);
         }
      }

      @Override
      public void setActionBarUpIndicator(Drawable var1, int var2) {
         android.app.ActionBar var3 = this.mActivity.getActionBar();
         if (var3 != null) {
            if (VERSION.SDK_INT >= 18) {
               var3.setHomeAsUpIndicator(var1);
               var3.setHomeActionContentDescription(var2);
            } else {
               var3.setDisplayShowHomeEnabled(true);
               this.mSetIndicatorInfo = ActionBarDrawerToggleHoneycomb.setActionBarUpIndicator(this.mActivity, var1, var2);
               var3.setDisplayShowHomeEnabled(false);
            }
         }
      }
   }

   static class ToolbarCompatDelegate implements ActionBarDrawerToggle.Delegate {
      final CharSequence mDefaultContentDescription;
      final Drawable mDefaultUpIndicator;
      final Toolbar mToolbar;

      ToolbarCompatDelegate(Toolbar var1) {
         this.mToolbar = var1;
         this.mDefaultUpIndicator = var1.getNavigationIcon();
         this.mDefaultContentDescription = var1.getNavigationContentDescription();
      }

      @Override
      public Context getActionBarThemedContext() {
         return this.mToolbar.getContext();
      }

      @Override
      public Drawable getThemeUpIndicator() {
         return this.mDefaultUpIndicator;
      }

      @Override
      public boolean isNavigationVisible() {
         return true;
      }

      @Override
      public void setActionBarDescription(int var1) {
         if (var1 == 0) {
            this.mToolbar.setNavigationContentDescription(this.mDefaultContentDescription);
         } else {
            this.mToolbar.setNavigationContentDescription(var1);
         }
      }

      @Override
      public void setActionBarUpIndicator(Drawable var1, int var2) {
         this.mToolbar.setNavigationIcon(var1);
         this.setActionBarDescription(var2);
      }
   }
}
