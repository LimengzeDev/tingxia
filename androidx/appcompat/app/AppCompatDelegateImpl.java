package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.LayoutInflater.Factory2;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.Window.Callback;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.StandaloneActionMode;
import androidx.appcompat.view.SupportActionModeWrapper;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.TintTypedArray;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.ViewUtils;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.LayoutInflaterCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.PopupWindowCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

class AppCompatDelegateImpl extends AppCompatDelegate implements MenuBuilder.Callback, Factory2 {
   static final String EXCEPTION_HANDLER_MESSAGE_SUFFIX = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";
   private static final boolean IS_PRE_LOLLIPOP;
   private static final boolean sCanApplyOverrideConfiguration;
   private static final boolean sCanReturnDifferentContext;
   private static boolean sInstalledExceptionHandler;
   private static final SimpleArrayMap<String, Integer> sLocalNightModes = new SimpleArrayMap<>();
   private static final int[] sWindowBackgroundStyleable;
   ActionBar mActionBar;
   private AppCompatDelegateImpl.ActionMenuPresenterCallback mActionMenuPresenterCallback;
   ActionMode mActionMode;
   PopupWindow mActionModePopup;
   ActionBarContextView mActionModeView;
   private boolean mActivityHandlesUiMode;
   private boolean mActivityHandlesUiModeChecked;
   final AppCompatCallback mAppCompatCallback;
   private AppCompatViewInflater mAppCompatViewInflater;
   private AppCompatDelegateImpl.AppCompatWindowCallback mAppCompatWindowCallback;
   private AppCompatDelegateImpl.AutoNightModeManager mAutoBatteryNightModeManager;
   private AppCompatDelegateImpl.AutoNightModeManager mAutoTimeNightModeManager;
   private boolean mBaseContextAttached;
   private boolean mClosingActionMenu;
   final Context mContext;
   private boolean mCreated;
   private DecorContentParent mDecorContentParent;
   boolean mDestroyed;
   private Configuration mEffectiveConfiguration;
   private boolean mEnableDefaultActionBarUp;
   ViewPropertyAnimatorCompat mFadeAnim = null;
   private boolean mFeatureIndeterminateProgress;
   private boolean mFeatureProgress;
   private boolean mHandleNativeActionModes = true;
   boolean mHasActionBar;
   final Object mHost;
   int mInvalidatePanelMenuFeatures;
   boolean mInvalidatePanelMenuPosted;
   private final Runnable mInvalidatePanelMenuRunnable;
   boolean mIsFloating;
   private LayoutIncludeDetector mLayoutIncludeDetector;
   private int mLocalNightMode = -100;
   private boolean mLongPressBackDown;
   MenuInflater mMenuInflater;
   boolean mOverlayActionBar;
   boolean mOverlayActionMode;
   private AppCompatDelegateImpl.PanelMenuPresenterCallback mPanelMenuPresenterCallback;
   private AppCompatDelegateImpl.PanelFeatureState[] mPanels;
   private AppCompatDelegateImpl.PanelFeatureState mPreparedPanel;
   Runnable mShowActionModePopup;
   private View mStatusGuard;
   ViewGroup mSubDecor;
   private boolean mSubDecorInstalled;
   private Rect mTempRect1;
   private Rect mTempRect2;
   private int mThemeResId;
   private CharSequence mTitle;
   private TextView mTitleView;
   Window mWindow;
   boolean mWindowNoTitle;

   static {
      int var0 = VERSION.SDK_INT;
      boolean var2 = false;
      boolean var1;
      if (var0 < 21) {
         var1 = true;
      } else {
         var1 = false;
      }

      IS_PRE_LOLLIPOP = var1;
      sWindowBackgroundStyleable = new int[]{16842836};
      sCanReturnDifferentContext = "robolectric".equals(Build.FINGERPRINT) ^ true;
      if (VERSION.SDK_INT >= 17) {
         var2 = true;
      }

      sCanApplyOverrideConfiguration = var2;
      if (var1 && !sInstalledExceptionHandler) {
         Thread.setDefaultUncaughtExceptionHandler(
            new UncaughtExceptionHandler(Thread.getDefaultUncaughtExceptionHandler()) {
               final UncaughtExceptionHandler val$defHandler;

               {
                  this.val$defHandler = var1;
               }

               private boolean shouldWrapException(Throwable var1) {
                  boolean var4 = var1 instanceof NotFoundException;
                  boolean var3 = false;
                  boolean var2 = var3;
                  if (var4) {
                     String var5 = var1.getMessage();
                     var2 = var3;
                     if (var5 != null) {
                        if (!var5.contains("drawable") && !var5.contains("Drawable")) {
                           return var3;
                        }

                        var2 = true;
                     }
                  }

                  return var2;
               }

               @Override
               public void uncaughtException(Thread var1, Throwable var2) {
                  if (this.shouldWrapException(var2)) {
                     StringBuilder var3 = new StringBuilder();
                     var3.append(var2.getMessage());
                     var3.append(
                        ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info."
                     );
                     NotFoundException var4 = new NotFoundException(var3.toString());
                     var4.initCause(var2.getCause());
                     var4.setStackTrace(var2.getStackTrace());
                     this.val$defHandler.uncaughtException(var1, var4);
                  } else {
                     this.val$defHandler.uncaughtException(var1, var2);
                  }
               }
            }
         );
         sInstalledExceptionHandler = true;
      }
   }

   AppCompatDelegateImpl(Activity var1, AppCompatCallback var2) {
      this(var1, null, var2, var1);
   }

   AppCompatDelegateImpl(Dialog var1, AppCompatCallback var2) {
      this(var1.getContext(), var1.getWindow(), var2, var1);
   }

   AppCompatDelegateImpl(Context var1, Activity var2, AppCompatCallback var3) {
      this(var1, null, var3, var2);
   }

   AppCompatDelegateImpl(Context var1, Window var2, AppCompatCallback var3) {
      this(var1, var2, var3, var1);
   }

   private AppCompatDelegateImpl(Context var1, Window var2, AppCompatCallback var3, Object var4) {
      this.mInvalidatePanelMenuRunnable = new Runnable(this) {
         final AppCompatDelegateImpl this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            if ((this.this$0.mInvalidatePanelMenuFeatures & 1) != 0) {
               this.this$0.doInvalidatePanelMenu(0);
            }

            if ((this.this$0.mInvalidatePanelMenuFeatures & 4096) != 0) {
               this.this$0.doInvalidatePanelMenu(108);
            }

            this.this$0.mInvalidatePanelMenuPosted = false;
            this.this$0.mInvalidatePanelMenuFeatures = 0;
         }
      };
      this.mContext = var1;
      this.mAppCompatCallback = var3;
      this.mHost = var4;
      if (this.mLocalNightMode == -100 && var4 instanceof Dialog) {
         AppCompatActivity var5 = this.tryUnwrapContext();
         if (var5 != null) {
            this.mLocalNightMode = var5.getDelegate().getLocalNightMode();
         }
      }

      if (this.mLocalNightMode == -100) {
         SimpleArrayMap var6 = sLocalNightModes;
         Integer var7 = (Integer)var6.get(var4.getClass().getName());
         if (var7 != null) {
            this.mLocalNightMode = var7;
            var6.remove(var4.getClass().getName());
         }
      }

      if (var2 != null) {
         this.attachToWindow(var2);
      }

      AppCompatDrawableManager.preload();
   }

   private boolean applyDayNight(boolean var1) {
      if (this.mDestroyed) {
         return false;
      } else {
         int var2 = this.calculateNightMode();
         var1 = this.updateForNightMode(this.mapNightMode(this.mContext, var2), var1);
         if (var2 == 0) {
            this.getAutoTimeNightModeManager(this.mContext).setup();
         } else {
            AppCompatDelegateImpl.AutoNightModeManager var3 = this.mAutoTimeNightModeManager;
            if (var3 != null) {
               var3.cleanup();
            }
         }

         if (var2 == 3) {
            this.getAutoBatteryNightModeManager(this.mContext).setup();
         } else {
            AppCompatDelegateImpl.AutoNightModeManager var5 = this.mAutoBatteryNightModeManager;
            if (var5 != null) {
               var5.cleanup();
            }
         }

         return var1;
      }
   }

   private void applyFixedSizeWindow() {
      ContentFrameLayout var1 = (ContentFrameLayout)this.mSubDecor.findViewById(16908290);
      View var2 = this.mWindow.getDecorView();
      var1.setDecorPadding(var2.getPaddingLeft(), var2.getPaddingTop(), var2.getPaddingRight(), var2.getPaddingBottom());
      TypedArray var3 = this.mContext.obtainStyledAttributes(R.styleable.AppCompatTheme);
      var3.getValue(R.styleable.AppCompatTheme_windowMinWidthMajor, var1.getMinWidthMajor());
      var3.getValue(R.styleable.AppCompatTheme_windowMinWidthMinor, var1.getMinWidthMinor());
      if (var3.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
         var3.getValue(R.styleable.AppCompatTheme_windowFixedWidthMajor, var1.getFixedWidthMajor());
      }

      if (var3.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
         var3.getValue(R.styleable.AppCompatTheme_windowFixedWidthMinor, var1.getFixedWidthMinor());
      }

      if (var3.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
         var3.getValue(R.styleable.AppCompatTheme_windowFixedHeightMajor, var1.getFixedHeightMajor());
      }

      if (var3.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
         var3.getValue(R.styleable.AppCompatTheme_windowFixedHeightMinor, var1.getFixedHeightMinor());
      }

      var3.recycle();
      var1.requestLayout();
   }

   private void attachToWindow(Window var1) {
      if (this.mWindow == null) {
         Callback var2 = var1.getCallback();
         if (!(var2 instanceof AppCompatDelegateImpl.AppCompatWindowCallback)) {
            AppCompatDelegateImpl.AppCompatWindowCallback var4 = new AppCompatDelegateImpl.AppCompatWindowCallback(this, var2);
            this.mAppCompatWindowCallback = var4;
            var1.setCallback(var4);
            TintTypedArray var3 = TintTypedArray.obtainStyledAttributes(this.mContext, null, sWindowBackgroundStyleable);
            Drawable var5 = var3.getDrawableIfKnown(0);
            if (var5 != null) {
               var1.setBackgroundDrawable(var5);
            }

            var3.recycle();
            this.mWindow = var1;
         } else {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
         }
      } else {
         throw new IllegalStateException("AppCompat has already installed itself into the Window");
      }
   }

   private int calculateNightMode() {
      int var1 = this.mLocalNightMode;
      if (var1 == -100) {
         var1 = getDefaultNightMode();
      }

      return var1;
   }

   private void cleanupAutoManagers() {
      AppCompatDelegateImpl.AutoNightModeManager var1 = this.mAutoTimeNightModeManager;
      if (var1 != null) {
         var1.cleanup();
      }

      var1 = this.mAutoBatteryNightModeManager;
      if (var1 != null) {
         var1.cleanup();
      }
   }

   private Configuration createOverrideConfigurationForDayNight(Context var1, int var2, Configuration var3) {
      if (var2 != 1) {
         if (var2 != 2) {
            var2 = var1.getApplicationContext().getResources().getConfiguration().uiMode & 48;
         } else {
            var2 = 32;
         }
      } else {
         var2 = 16;
      }

      Configuration var4 = new Configuration();
      var4.fontScale = 0.0F;
      if (var3 != null) {
         var4.setTo(var3);
      }

      var4.uiMode = var2 | var4.uiMode & -49;
      return var4;
   }

   private ViewGroup createSubDecor() {
      TypedArray var1 = this.mContext.obtainStyledAttributes(R.styleable.AppCompatTheme);
      if (var1.hasValue(R.styleable.AppCompatTheme_windowActionBar)) {
         if (var1.getBoolean(R.styleable.AppCompatTheme_windowNoTitle, false)) {
            this.requestWindowFeature(1);
         } else if (var1.getBoolean(R.styleable.AppCompatTheme_windowActionBar, false)) {
            this.requestWindowFeature(108);
         }

         if (var1.getBoolean(R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            this.requestWindowFeature(109);
         }

         if (var1.getBoolean(R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            this.requestWindowFeature(10);
         }

         this.mIsFloating = var1.getBoolean(R.styleable.AppCompatTheme_android_windowIsFloating, false);
         var1.recycle();
         this.ensureWindow();
         this.mWindow.getDecorView();
         LayoutInflater var5 = LayoutInflater.from(this.mContext);
         ViewGroup var6;
         if (!this.mWindowNoTitle) {
            if (this.mIsFloating) {
               var6 = (ViewGroup)var5.inflate(R.layout.abc_dialog_title_material, null);
               this.mOverlayActionBar = false;
               this.mHasActionBar = false;
            } else if (this.mHasActionBar) {
               TypedValue var7 = new TypedValue();
               this.mContext.getTheme().resolveAttribute(R.attr.actionBarTheme, var7, true);
               Object var8;
               if (var7.resourceId != 0) {
                  var8 = new ContextThemeWrapper(this.mContext, var7.resourceId);
               } else {
                  var8 = this.mContext;
               }

               ViewGroup var2 = (ViewGroup)LayoutInflater.from(var8).inflate(R.layout.abc_screen_toolbar, null);
               var8 = (DecorContentParent)var2.findViewById(R.id.decor_content_parent);
               this.mDecorContentParent = var8;
               var8.setWindowCallback(this.getWindowCallback());
               if (this.mOverlayActionBar) {
                  this.mDecorContentParent.initFeature(109);
               }

               if (this.mFeatureProgress) {
                  this.mDecorContentParent.initFeature(2);
               }

               var6 = var2;
               if (this.mFeatureIndeterminateProgress) {
                  this.mDecorContentParent.initFeature(5);
                  var6 = var2;
               }
            } else {
               var6 = null;
            }
         } else if (this.mOverlayActionMode) {
            var6 = (ViewGroup)var5.inflate(R.layout.abc_screen_simple_overlay_action_mode, null);
         } else {
            var6 = (ViewGroup)var5.inflate(R.layout.abc_screen_simple, null);
         }

         if (var6 != null) {
            if (VERSION.SDK_INT >= 21) {
               ViewCompat.setOnApplyWindowInsetsListener(
                  var6,
                  new OnApplyWindowInsetsListener(this) {
                     final AppCompatDelegateImpl this$0;

                     {
                        this.this$0 = var1;
                     }

                     @Override
                     public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2) {
                        int var4 = var2.getSystemWindowInsetTop();
                        int var3 = this.this$0.updateStatusGuard(var2, null);
                        WindowInsetsCompat var5 = var2;
                        if (var4 != var3) {
                           var5 = var2.replaceSystemWindowInsets(
                              var2.getSystemWindowInsetLeft(), var3, var2.getSystemWindowInsetRight(), var2.getSystemWindowInsetBottom()
                           );
                        }

                        return ViewCompat.onApplyWindowInsets(var1, var5);
                     }
                  }
               );
            } else if (var6 instanceof FitWindowsViewGroup) {
               ((FitWindowsViewGroup)var6).setOnFitSystemWindowsListener(new FitWindowsViewGroup.OnFitSystemWindowsListener(this) {
                  final AppCompatDelegateImpl this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void onFitSystemWindows(Rect var1) {
                     var1.top = this.this$0.updateStatusGuard(null, var1);
                  }
               });
            }

            if (this.mDecorContentParent == null) {
               this.mTitleView = (TextView)var6.findViewById(R.id.title);
            }

            ViewUtils.makeOptionalFitsSystemWindows(var6);
            ContentFrameLayout var4 = (ContentFrameLayout)var6.findViewById(R.id.action_bar_activity_content);
            ViewGroup var3 = (ViewGroup)this.mWindow.findViewById(16908290);
            if (var3 != null) {
               while (var3.getChildCount() > 0) {
                  View var11 = var3.getChildAt(0);
                  var3.removeViewAt(0);
                  var4.addView(var11);
               }

               var3.setId(-1);
               var4.setId(16908290);
               if (var3 instanceof FrameLayout) {
                  ((FrameLayout)var3).setForeground(null);
               }
            }

            this.mWindow.setContentView(var6);
            var4.setAttachListener(new ContentFrameLayout.OnAttachListener(this) {
               final AppCompatDelegateImpl this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onAttachedFromWindow() {
               }

               @Override
               public void onDetachedFromWindow() {
                  this.this$0.dismissPopups();
               }
            });
            return var6;
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append("AppCompat does not support the current theme features: { windowActionBar: ");
            var10.append(this.mHasActionBar);
            var10.append(", windowActionBarOverlay: ");
            var10.append(this.mOverlayActionBar);
            var10.append(", android:windowIsFloating: ");
            var10.append(this.mIsFloating);
            var10.append(", windowActionModeOverlay: ");
            var10.append(this.mOverlayActionMode);
            var10.append(", windowNoTitle: ");
            var10.append(this.mWindowNoTitle);
            var10.append(" }");
            throw new IllegalArgumentException(var10.toString());
         }
      } else {
         var1.recycle();
         throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
      }
   }

   private void ensureSubDecor() {
      if (!this.mSubDecorInstalled) {
         this.mSubDecor = this.createSubDecor();
         CharSequence var1 = this.getTitle();
         if (!TextUtils.isEmpty(var1)) {
            DecorContentParent var2 = this.mDecorContentParent;
            if (var2 != null) {
               var2.setWindowTitle(var1);
            } else if (this.peekSupportActionBar() != null) {
               this.peekSupportActionBar().setWindowTitle(var1);
            } else {
               TextView var4 = this.mTitleView;
               if (var4 != null) {
                  var4.setText(var1);
               }
            }
         }

         this.applyFixedSizeWindow();
         this.onSubDecorInstalled(this.mSubDecor);
         this.mSubDecorInstalled = true;
         AppCompatDelegateImpl.PanelFeatureState var3 = this.getPanelState(0, false);
         if (!this.mDestroyed && (var3 == null || var3.menu == null)) {
            this.invalidatePanelMenu(108);
         }
      }
   }

   private void ensureWindow() {
      if (this.mWindow == null) {
         Object var1 = this.mHost;
         if (var1 instanceof Activity) {
            this.attachToWindow(((Activity)var1).getWindow());
         }
      }

      if (this.mWindow == null) {
         throw new IllegalStateException("We have not been given a Window");
      }
   }

   private static Configuration generateConfigDelta(Configuration var0, Configuration var1) {
      Configuration var2 = new Configuration();
      var2.fontScale = 0.0F;
      if (var1 != null && var0.diff(var1) != 0) {
         if (var0.fontScale != var1.fontScale) {
            var2.fontScale = var1.fontScale;
         }

         if (var0.mcc != var1.mcc) {
            var2.mcc = var1.mcc;
         }

         if (var0.mnc != var1.mnc) {
            var2.mnc = var1.mnc;
         }

         if (VERSION.SDK_INT >= 24) {
            AppCompatDelegateImpl.Api24Impl.generateConfigDelta_locale(var0, var1, var2);
         } else if (!ObjectsCompat.equals(var0.locale, var1.locale)) {
            var2.locale = var1.locale;
         }

         if (var0.touchscreen != var1.touchscreen) {
            var2.touchscreen = var1.touchscreen;
         }

         if (var0.keyboard != var1.keyboard) {
            var2.keyboard = var1.keyboard;
         }

         if (var0.keyboardHidden != var1.keyboardHidden) {
            var2.keyboardHidden = var1.keyboardHidden;
         }

         if (var0.navigation != var1.navigation) {
            var2.navigation = var1.navigation;
         }

         if (var0.navigationHidden != var1.navigationHidden) {
            var2.navigationHidden = var1.navigationHidden;
         }

         if (var0.orientation != var1.orientation) {
            var2.orientation = var1.orientation;
         }

         if ((var0.screenLayout & 15) != (var1.screenLayout & 15)) {
            var2.screenLayout = var2.screenLayout | var1.screenLayout & 15;
         }

         if ((var0.screenLayout & 192) != (var1.screenLayout & 192)) {
            var2.screenLayout = var2.screenLayout | var1.screenLayout & 192;
         }

         if ((var0.screenLayout & 48) != (var1.screenLayout & 48)) {
            var2.screenLayout = var2.screenLayout | var1.screenLayout & 48;
         }

         if ((var0.screenLayout & 768) != (var1.screenLayout & 768)) {
            var2.screenLayout = var2.screenLayout | var1.screenLayout & 768;
         }

         if (VERSION.SDK_INT >= 26) {
            AppCompatDelegateImpl.Api26Impl.generateConfigDelta_colorMode(var0, var1, var2);
         }

         if ((var0.uiMode & 15) != (var1.uiMode & 15)) {
            var2.uiMode = var2.uiMode | var1.uiMode & 15;
         }

         if ((var0.uiMode & 48) != (var1.uiMode & 48)) {
            var2.uiMode = var2.uiMode | var1.uiMode & 48;
         }

         if (var0.screenWidthDp != var1.screenWidthDp) {
            var2.screenWidthDp = var1.screenWidthDp;
         }

         if (var0.screenHeightDp != var1.screenHeightDp) {
            var2.screenHeightDp = var1.screenHeightDp;
         }

         if (var0.smallestScreenWidthDp != var1.smallestScreenWidthDp) {
            var2.smallestScreenWidthDp = var1.smallestScreenWidthDp;
         }

         if (VERSION.SDK_INT >= 17) {
            AppCompatDelegateImpl.Api17Impl.generateConfigDelta_densityDpi(var0, var1, var2);
         }
      }

      return var2;
   }

   private AppCompatDelegateImpl.AutoNightModeManager getAutoBatteryNightModeManager(Context var1) {
      if (this.mAutoBatteryNightModeManager == null) {
         this.mAutoBatteryNightModeManager = new AppCompatDelegateImpl.AutoBatteryNightModeManager(this, var1);
      }

      return this.mAutoBatteryNightModeManager;
   }

   private AppCompatDelegateImpl.AutoNightModeManager getAutoTimeNightModeManager(Context var1) {
      if (this.mAutoTimeNightModeManager == null) {
         this.mAutoTimeNightModeManager = new AppCompatDelegateImpl.AutoTimeNightModeManager(this, TwilightManager.getInstance(var1));
      }

      return this.mAutoTimeNightModeManager;
   }

   private void initWindowDecorActionBar() {
      this.ensureSubDecor();
      if (this.mHasActionBar && this.mActionBar == null) {
         ActionBar var1 = (ActionBar)this.mHost;
         if (var1 instanceof Activity) {
            this.mActionBar = new WindowDecorActionBar((Activity)this.mHost, this.mOverlayActionBar);
         } else if (var1 instanceof Dialog) {
            this.mActionBar = new WindowDecorActionBar((Dialog)this.mHost);
         }

         var1 = this.mActionBar;
         if (var1 != null) {
            var1.setDefaultDisplayHomeAsUpEnabled(this.mEnableDefaultActionBarUp);
         }
      }
   }

   private boolean initializePanelContent(AppCompatDelegateImpl.PanelFeatureState var1) {
      View var3 = var1.createdPanelView;
      boolean var2 = true;
      if (var3 != null) {
         var1.shownPanelView = var1.createdPanelView;
         return true;
      } else if (var1.menu == null) {
         return false;
      } else {
         if (this.mPanelMenuPresenterCallback == null) {
            this.mPanelMenuPresenterCallback = new AppCompatDelegateImpl.PanelMenuPresenterCallback(this);
         }

         var1.shownPanelView = (View)var1.getListMenuView(this.mPanelMenuPresenterCallback);
         if (var1.shownPanelView == null) {
            var2 = false;
         }

         return var2;
      }
   }

   private boolean initializePanelDecor(AppCompatDelegateImpl.PanelFeatureState var1) {
      var1.setStyle(this.getActionBarThemedContext());
      var1.decorView = new AppCompatDelegateImpl.ListMenuDecorView(this, var1.listPresenterContext);
      var1.gravity = 81;
      return true;
   }

   private boolean initializePanelMenu(AppCompatDelegateImpl.PanelFeatureState var1) {
      Theme var2;
      label28: {
         Context var4 = this.mContext;
         if (var1.featureId != 0) {
            var2 = var4;
            if (var1.featureId != 108) {
               break label28;
            }
         }

         var2 = var4;
         if (this.mDecorContentParent != null) {
            TypedValue var6 = new TypedValue();
            Theme var5 = var4.getTheme();
            var5.resolveAttribute(R.attr.actionBarTheme, var6, true);
            var2 = null;
            if (var6.resourceId != 0) {
               var2 = var4.getResources().newTheme();
               var2.setTo(var5);
               var2.applyStyle(var6.resourceId, true);
               var2.resolveAttribute(R.attr.actionBarWidgetTheme, var6, true);
            } else {
               var5.resolveAttribute(R.attr.actionBarWidgetTheme, var6, true);
            }

            Theme var3 = var2;
            if (var6.resourceId != 0) {
               var3 = var2;
               if (var2 == null) {
                  var3 = var4.getResources().newTheme();
                  var3.setTo(var5);
               }

               var3.applyStyle(var6.resourceId, true);
            }

            var2 = var4;
            if (var3 != null) {
               var2 = new ContextThemeWrapper(var4, 0);
               var2.getTheme().setTo(var3);
            }
         }
      }

      MenuBuilder var8 = new MenuBuilder(var2);
      var8.setCallback(this);
      var1.setMenu(var8);
      return true;
   }

   private void invalidatePanelMenu(int var1) {
      this.mInvalidatePanelMenuFeatures |= 1 << var1;
      if (!this.mInvalidatePanelMenuPosted) {
         ViewCompat.postOnAnimation(this.mWindow.getDecorView(), this.mInvalidatePanelMenuRunnable);
         this.mInvalidatePanelMenuPosted = true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean isActivityManifestHandlingUiMode() {
      label66:
      if (!this.mActivityHandlesUiModeChecked && this.mHost instanceof Activity) {
         PackageManager var3 = this.mContext.getPackageManager();
         if (var3 == null) {
            return false;
         }

         NameNotFoundException var10000;
         label69: {
            int var1;
            label61: {
               label70: {
                  try {
                     if (VERSION.SDK_INT >= 29) {
                        break label70;
                     }
                  } catch (NameNotFoundException var9) {
                     var10000 = var9;
                     boolean var10001 = false;
                     break label69;
                  }

                  label55: {
                     try {
                        if (VERSION.SDK_INT >= 24) {
                           break label55;
                        }
                     } catch (NameNotFoundException var8) {
                        var10000 = var8;
                        boolean var12 = false;
                        break label69;
                     }

                     var1 = 0;
                     break label61;
                  }

                  var1 = 786432;
                  break label61;
               }

               var1 = 269221888;
            }

            try {
               ComponentName var4 = new ComponentName(this.mContext, this.mHost.getClass());
               var10 = var3.getActivityInfo(var4, var1);
            } catch (NameNotFoundException var7) {
               var10000 = var7;
               boolean var13 = false;
               break label69;
            }

            boolean var2;
            label44: {
               label43: {
                  if (var10 != null) {
                     try {
                        if ((var10.configChanges & 512) != 0) {
                           break label43;
                        }
                     } catch (NameNotFoundException var6) {
                        var10000 = var6;
                        boolean var14 = false;
                        break label69;
                     }
                  }

                  var2 = false;
                  break label44;
               }

               var2 = true;
            }

            try {
               this.mActivityHandlesUiMode = var2;
               break label66;
            } catch (NameNotFoundException var5) {
               var10000 = var5;
               boolean var15 = false;
            }
         }

         NameNotFoundException var11 = var10000;
         Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", var11);
         this.mActivityHandlesUiMode = false;
      }

      this.mActivityHandlesUiModeChecked = true;
      return this.mActivityHandlesUiMode;
   }

   private boolean onKeyDownPanel(int var1, KeyEvent var2) {
      if (var2.getRepeatCount() == 0) {
         AppCompatDelegateImpl.PanelFeatureState var3 = this.getPanelState(var1, true);
         if (!var3.isOpen) {
            return this.preparePanel(var3, var2);
         }
      }

      return false;
   }

   private boolean onKeyUpPanel(int var1, KeyEvent var2) {
      if (this.mActionMode != null) {
         return false;
      } else {
         boolean var8;
         label53: {
            label57: {
               boolean var4 = true;
               AppCompatDelegateImpl.PanelFeatureState var5 = this.getPanelState(var1, true);
               if (var1 == 0) {
                  DecorContentParent var6 = this.mDecorContentParent;
                  if (var6 != null && var6.canShowOverflowMenu() && !ViewConfiguration.get(this.mContext).hasPermanentMenuKey()) {
                     if (this.mDecorContentParent.isOverflowMenuShowing()) {
                        var8 = this.mDecorContentParent.hideOverflowMenu();
                        break label53;
                     }

                     if (!this.mDestroyed && this.preparePanel(var5, var2)) {
                        var8 = this.mDecorContentParent.showOverflowMenu();
                        break label53;
                     }
                     break label57;
                  }
               }

               if (var5.isOpen || var5.isHandled) {
                  var8 = var5.isOpen;
                  this.closePanel(var5, true);
                  break label53;
               }

               if (var5.isPrepared) {
                  if (var5.refreshMenuContent) {
                     var5.isPrepared = false;
                     var8 = this.preparePanel(var5, var2);
                  } else {
                     var8 = true;
                  }

                  if (var8) {
                     this.openPanel(var5, var2);
                     var8 = var4;
                     break label53;
                  }
               }
            }

            var8 = false;
         }

         if (var8) {
            AudioManager var7 = (AudioManager)this.mContext.getApplicationContext().getSystemService("audio");
            if (var7 != null) {
               var7.playSoundEffect(0);
            } else {
               Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
         }

         return var8;
      }
   }

   private void openPanel(AppCompatDelegateImpl.PanelFeatureState var1, KeyEvent var2) {
      if (!var1.isOpen && !this.mDestroyed) {
         WindowManager var5;
         int var10;
         label102: {
            if (var1.featureId == 0) {
               boolean var3;
               if ((this.mContext.getResources().getConfiguration().screenLayout & 15) == 4) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  return;
               }
            }

            Callback var4 = this.getWindowCallback();
            if (var4 != null && !var4.onMenuOpened(var1.featureId, var1.menu)) {
               this.closePanel(var1, true);
               return;
            }

            var5 = (WindowManager)this.mContext.getSystemService("window");
            if (var5 == null) {
               return;
            }

            if (!this.preparePanel(var1, var2)) {
               return;
            }

            if (var1.decorView != null && !var1.refreshDecorView) {
               if (var1.createdPanelView != null) {
                  LayoutParams var7 = var1.createdPanelView.getLayoutParams();
                  if (var7 != null && var7.width == -1) {
                     var10 = -1;
                     break label102;
                  }
               }
            } else {
               if (var1.decorView == null) {
                  if (!this.initializePanelDecor(var1) || var1.decorView == null) {
                     return;
                  }
               } else if (var1.refreshDecorView && var1.decorView.getChildCount() > 0) {
                  var1.decorView.removeAllViews();
               }

               if (!this.initializePanelContent(var1) || !var1.hasPanelItems()) {
                  var1.refreshDecorView = true;
                  return;
               }

               LayoutParams var11 = var1.shownPanelView.getLayoutParams();
               LayoutParams var6 = var11;
               if (var11 == null) {
                  var6 = new LayoutParams(-2, -2);
               }

               var10 = var1.background;
               var1.decorView.setBackgroundResource(var10);
               ViewParent var12 = var1.shownPanelView.getParent();
               if (var12 instanceof ViewGroup) {
                  ((ViewGroup)var12).removeView(var1.shownPanelView);
               }

               var1.decorView.addView(var1.shownPanelView, var6);
               if (!var1.shownPanelView.hasFocus()) {
                  var1.shownPanelView.requestFocus();
               }
            }

            var10 = -2;
         }

         var1.isHandled = false;
         android.view.WindowManager.LayoutParams var8 = new android.view.WindowManager.LayoutParams(var10, -2, var1.x, var1.y, 1002, 8519680, -3);
         var8.gravity = var1.gravity;
         var8.windowAnimations = var1.windowAnimations;
         var5.addView(var1.decorView, var8);
         var1.isOpen = true;
      }
   }

   private boolean performPanelShortcut(AppCompatDelegateImpl.PanelFeatureState var1, int var2, KeyEvent var3, int var4) {
      boolean var5 = var3.isSystem();
      boolean var6 = false;
      if (var5) {
         return false;
      } else {
         label24: {
            if (!var1.isPrepared) {
               var5 = var6;
               if (!this.preparePanel(var1, var3)) {
                  break label24;
               }
            }

            var5 = var6;
            if (var1.menu != null) {
               var5 = var1.menu.performShortcut(var2, var3, var4);
            }
         }

         if (var5 && (var4 & 1) == 0 && this.mDecorContentParent == null) {
            this.closePanel(var1, true);
         }

         return var5;
      }
   }

   private boolean preparePanel(AppCompatDelegateImpl.PanelFeatureState var1, KeyEvent var2) {
      if (this.mDestroyed) {
         return false;
      } else if (var1.isPrepared) {
         return true;
      } else {
         AppCompatDelegateImpl.PanelFeatureState var5 = this.mPreparedPanel;
         if (var5 != null && var5 != var1) {
            this.closePanel(var5, false);
         }

         Callback var6 = this.getWindowCallback();
         if (var6 != null) {
            var1.createdPanelView = var6.onCreatePanelView(var1.featureId);
         }

         boolean var3;
         if (var1.featureId != 0 && var1.featureId != 108) {
            var3 = 0;
         } else {
            var3 = 1;
         }

         if (var3) {
            DecorContentParent var10 = this.mDecorContentParent;
            if (var10 != null) {
               var10.setMenuPrepared();
            }
         }

         if (var1.createdPanelView == null && (!var3 || !(this.peekSupportActionBar() instanceof ToolbarActionBar))) {
            if (var1.menu == null || var1.refreshMenuContent) {
               if (var1.menu == null && (!this.initializePanelMenu(var1) || var1.menu == null)) {
                  return false;
               }

               if (var3 && this.mDecorContentParent != null) {
                  if (this.mActionMenuPresenterCallback == null) {
                     this.mActionMenuPresenterCallback = new AppCompatDelegateImpl.ActionMenuPresenterCallback(this);
                  }

                  this.mDecorContentParent.setMenu(var1.menu, this.mActionMenuPresenterCallback);
               }

               var1.menu.stopDispatchingItemsChanged();
               if (!var6.onCreatePanelMenu(var1.featureId, var1.menu)) {
                  var1.setMenu(null);
                  if (var3) {
                     DecorContentParent var7 = this.mDecorContentParent;
                     if (var7 != null) {
                        var7.setMenu(null, this.mActionMenuPresenterCallback);
                     }
                  }

                  return false;
               }

               var1.refreshMenuContent = false;
            }

            var1.menu.stopDispatchingItemsChanged();
            if (var1.frozenActionViewState != null) {
               var1.menu.restoreActionViewStates(var1.frozenActionViewState);
               var1.frozenActionViewState = null;
            }

            if (!var6.onPreparePanel(0, var1.createdPanelView, var1.menu)) {
               if (var3) {
                  DecorContentParent var8 = this.mDecorContentParent;
                  if (var8 != null) {
                     var8.setMenu(null, this.mActionMenuPresenterCallback);
                  }
               }

               var1.menu.startDispatchingItemsChanged();
               return false;
            }

            if (var2 != null) {
               var3 = var2.getDeviceId();
            } else {
               var3 = -1;
            }

            boolean var4;
            if (KeyCharacterMap.load(var3).getKeyboardType() != 1) {
               var4 = true;
            } else {
               var4 = false;
            }

            var1.qwertyMode = var4;
            var1.menu.setQwertyMode(var1.qwertyMode);
            var1.menu.startDispatchingItemsChanged();
         }

         var1.isPrepared = true;
         var1.isHandled = false;
         this.mPreparedPanel = var1;
         return true;
      }
   }

   private void reopenMenu(boolean var1) {
      DecorContentParent var2 = this.mDecorContentParent;
      if (var2 != null
         && var2.canShowOverflowMenu()
         && (!ViewConfiguration.get(this.mContext).hasPermanentMenuKey() || this.mDecorContentParent.isOverflowMenuShowPending())) {
         Callback var5 = this.getWindowCallback();
         if (this.mDecorContentParent.isOverflowMenuShowing() && var1) {
            this.mDecorContentParent.hideOverflowMenu();
            if (!this.mDestroyed) {
               var5.onPanelClosed(108, this.getPanelState(0, true).menu);
            }
         } else if (var5 != null && !this.mDestroyed) {
            if (this.mInvalidatePanelMenuPosted && (this.mInvalidatePanelMenuFeatures & 1) != 0) {
               this.mWindow.getDecorView().removeCallbacks(this.mInvalidatePanelMenuRunnable);
               this.mInvalidatePanelMenuRunnable.run();
            }

            AppCompatDelegateImpl.PanelFeatureState var3 = this.getPanelState(0, true);
            if (var3.menu != null && !var3.refreshMenuContent && var5.onPreparePanel(0, var3.createdPanelView, var3.menu)) {
               var5.onMenuOpened(108, var3.menu);
               this.mDecorContentParent.showOverflowMenu();
            }
         }
      } else {
         AppCompatDelegateImpl.PanelFeatureState var4 = this.getPanelState(0, true);
         var4.refreshDecorView = true;
         this.closePanel(var4, false);
         this.openPanel(var4, null);
      }
   }

   private int sanitizeWindowFeatureId(int var1) {
      if (var1 == 8) {
         Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
         return 108;
      } else {
         int var2 = var1;
         if (var1 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            var2 = 109;
         }

         return var2;
      }
   }

   private boolean shouldInheritContext(ViewParent var1) {
      if (var1 == null) {
         return false;
      } else {
         for (View var2 = this.mWindow.getDecorView(); var1 != null; var1 = var1.getParent()) {
            if (var1 == var2 || !(var1 instanceof View) || ViewCompat.isAttachedToWindow((View)var1)) {
               return false;
            }
         }

         return true;
      }
   }

   private void throwFeatureRequestIfSubDecorInstalled() {
      if (this.mSubDecorInstalled) {
         throw new AndroidRuntimeException("Window feature must be requested before adding content");
      }
   }

   private AppCompatActivity tryUnwrapContext() {
      for (Context var1 = this.mContext; var1 != null; var1 = ((ContextWrapper)var1).getBaseContext()) {
         if (var1 instanceof AppCompatActivity) {
            return (AppCompatActivity)var1;
         }

         if (!(var1 instanceof ContextWrapper)) {
            break;
         }
      }

      return null;
   }

   private boolean updateForNightMode(int var1, boolean var2) {
      Configuration var9 = this.createOverrideConfigurationForDayNight(this.mContext, var1, null);
      boolean var6 = this.isActivityManifestHandlingUiMode();
      Configuration var8 = this.mEffectiveConfiguration;
      Configuration var7 = var8;
      if (var8 == null) {
         var7 = this.mContext.getResources().getConfiguration();
      }

      int var3;
      int var4;
      boolean var5;
      label41: {
         var4 = var7.uiMode & 48;
         var3 = var9.uiMode & 48;
         var5 = true;
         if (var4 != var3 && var2 && !var6 && this.mBaseContextAttached && (sCanReturnDifferentContext || this.mCreated)) {
            Object var11 = this.mHost;
            if (var11 instanceof Activity && !((Activity)var11).isChild()) {
               ActivityCompat.recreate((Activity)this.mHost);
               var2 = true;
               break label41;
            }
         }

         var2 = false;
      }

      if (!var2 && var4 != var3) {
         this.updateResourcesConfigurationForNightMode(var3, var6, null);
         var2 = var5;
      }

      if (var2) {
         Object var12 = this.mHost;
         if (var12 instanceof AppCompatActivity) {
            ((AppCompatActivity)var12).onNightModeChanged(var1);
         }
      }

      return var2;
   }

   private void updateResourcesConfigurationForNightMode(int var1, boolean var2, Configuration var3) {
      Resources var5 = this.mContext.getResources();
      Configuration var4 = new Configuration(var5.getConfiguration());
      if (var3 != null) {
         var4.updateFrom(var3);
      }

      var4.uiMode = var1 | var5.getConfiguration().uiMode & -49;
      var5.updateConfiguration(var4, null);
      if (VERSION.SDK_INT < 26) {
         ResourcesFlusher.flush(var5);
      }

      var1 = this.mThemeResId;
      if (var1 != 0) {
         this.mContext.setTheme(var1);
         if (VERSION.SDK_INT >= 23) {
            this.mContext.getTheme().applyStyle(this.mThemeResId, true);
         }
      }

      if (var2) {
         Activity var7 = (Activity)this.mHost;
         if (var7 instanceof Activity) {
            var7 = var7;
            if (var7 instanceof LifecycleOwner) {
               if (((LifecycleOwner)var7).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                  var7.onConfigurationChanged(var4);
               }
            } else if (this.mCreated && !this.mDestroyed) {
               var7.onConfigurationChanged(var4);
            }
         }
      }
   }

   private void updateStatusGuardColor(View var1) {
      boolean var2;
      if ((ViewCompat.getWindowSystemUiVisibility(var1) & 8192) != 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      if (var2) {
         var2 = ContextCompat.getColor(this.mContext, R.color.abc_decor_view_status_guard_light);
      } else {
         var2 = ContextCompat.getColor(this.mContext, R.color.abc_decor_view_status_guard);
      }

      var1.setBackgroundColor(var2);
   }

   @Override
   public void addContentView(View var1, LayoutParams var2) {
      this.ensureSubDecor();
      ((ViewGroup)this.mSubDecor.findViewById(16908290)).addView(var1, var2);
      this.mAppCompatWindowCallback.getWrapped().onContentChanged();
   }

   @Override
   public boolean applyDayNight() {
      return this.applyDayNight(true);
   }

   @Override
   public Context attachBaseContext2(Context var1) {
      boolean var2 = true;
      this.mBaseContextAttached = true;
      int var3 = this.mapNightMode(var1, this.calculateNightMode());
      boolean var4 = sCanApplyOverrideConfiguration;
      Object var6 = null;
      if (var4 && var1 instanceof android.view.ContextThemeWrapper) {
         Configuration var5 = this.createOverrideConfigurationForDayNight(var1, var3, null);

         try {
            AppCompatDelegateImpl.ContextThemeWrapperCompatApi17Impl.applyOverrideConfiguration((android.view.ContextThemeWrapper)var1, var5);
            return var1;
         } catch (IllegalStateException var11) {
         }
      }

      if (var1 instanceof ContextThemeWrapper) {
         Configuration var14 = this.createOverrideConfigurationForDayNight(var1, var3, null);

         try {
            ((ContextThemeWrapper)var1).applyOverrideConfiguration(var14);
            return var1;
         } catch (IllegalStateException var10) {
         }
      }

      if (!sCanReturnDifferentContext) {
         return super.attachBaseContext2(var1);
      } else {
         Configuration var15 = (Configuration)var6;
         if (VERSION.SDK_INT >= 17) {
            var15 = new Configuration();
            var15.uiMode = -1;
            var15.fontScale = 0.0F;
            Configuration var7 = AppCompatDelegateImpl.Api17Impl.createConfigurationContext(var1, var15).getResources().getConfiguration();
            Configuration var8 = var1.getResources().getConfiguration();
            var7.uiMode = var8.uiMode;
            var15 = (Configuration)var6;
            if (!var7.equals(var8)) {
               var15 = generateConfigDelta(var7, var8);
            }
         }

         var6 = this.createOverrideConfigurationForDayNight(var1, var3, var15);
         ContextThemeWrapper var17 = new ContextThemeWrapper(var1, R.style.Theme_AppCompat_Empty);
         var17.applyOverrideConfiguration((Configuration)var6);
         boolean var13 = false;

         label41: {
            try {
               var12 = var1.getTheme();
            } catch (NullPointerException var9) {
               var2 = var13;
               break label41;
            }

            if (var12 == null) {
               var2 = false;
            }
         }

         if (var2) {
            ResourcesCompat.ThemeCompat.rebase(var17.getTheme());
         }

         return super.attachBaseContext2(var17);
      }
   }

   void callOnPanelClosed(int var1, AppCompatDelegateImpl.PanelFeatureState var2, Menu var3) {
      AppCompatDelegateImpl.PanelFeatureState var5 = var2;
      Object var6 = var3;
      if (var3 == null) {
         AppCompatDelegateImpl.PanelFeatureState var4 = var2;
         if (var2 == null) {
            var4 = var2;
            if (var1 >= 0) {
               AppCompatDelegateImpl.PanelFeatureState[] var7 = this.mPanels;
               var4 = var2;
               if (var1 < var7.length) {
                  var4 = var7[var1];
               }
            }
         }

         var5 = var4;
         var6 = var3;
         if (var4 != null) {
            var6 = var4.menu;
            var5 = var4;
         }
      }

      if (var5 == null || var5.isOpen) {
         if (!this.mDestroyed) {
            this.mAppCompatWindowCallback.getWrapped().onPanelClosed(var1, (Menu)var6);
         }
      }
   }

   void checkCloseActionMenu(MenuBuilder var1) {
      if (!this.mClosingActionMenu) {
         this.mClosingActionMenu = true;
         this.mDecorContentParent.dismissPopups();
         Callback var2 = this.getWindowCallback();
         if (var2 != null && !this.mDestroyed) {
            var2.onPanelClosed(108, var1);
         }

         this.mClosingActionMenu = false;
      }
   }

   void closePanel(int var1) {
      this.closePanel(this.getPanelState(var1, true), true);
   }

   void closePanel(AppCompatDelegateImpl.PanelFeatureState var1, boolean var2) {
      if (var2 && var1.featureId == 0) {
         DecorContentParent var3 = this.mDecorContentParent;
         if (var3 != null && var3.isOverflowMenuShowing()) {
            this.checkCloseActionMenu(var1.menu);
            return;
         }
      }

      WindowManager var4 = (WindowManager)this.mContext.getSystemService("window");
      if (var4 != null && var1.isOpen && var1.decorView != null) {
         var4.removeView(var1.decorView);
         if (var2) {
            this.callOnPanelClosed(var1.featureId, var1, null);
         }
      }

      var1.isPrepared = false;
      var1.isHandled = false;
      var1.isOpen = false;
      var1.shownPanelView = null;
      var1.refreshDecorView = true;
      if (this.mPreparedPanel == var1) {
         this.mPreparedPanel = null;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public View createView(View var1, String var2, Context var3, AttributeSet var4) {
      AppCompatViewInflater var7 = this.mAppCompatViewInflater;
      boolean var5 = false;
      if (var7 == null) {
         String var12 = this.mContext.obtainStyledAttributes(R.styleable.AppCompatTheme).getString(R.styleable.AppCompatTheme_viewInflaterClass);
         if (var12 == null) {
            this.mAppCompatViewInflater = new AppCompatViewInflater();
         } else {
            label48:
            try {
               this.mAppCompatViewInflater = (AppCompatViewInflater)this.mContext.getClassLoader().loadClass(var12).getDeclaredConstructor().newInstance();
            } catch (Throwable var11) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Failed to instantiate custom view inflater ");
               var8.append(var12);
               var8.append(". Falling back to default.");
               Log.i("AppCompatDelegate", var8.toString(), var11);
               this.mAppCompatViewInflater = new AppCompatViewInflater();
               break label48;
            }
         }
      }

      boolean var6 = IS_PRE_LOLLIPOP;
      if (var6) {
         if (this.mLayoutIncludeDetector == null) {
            this.mLayoutIncludeDetector = new LayoutIncludeDetector();
         }

         if (this.mLayoutIncludeDetector.detect(var4)) {
            var5 = true;
         } else if (var4 instanceof XmlPullParser) {
            if (((XmlPullParser)var4).getDepth() > 1) {
               var5 = true;
            }
         } else {
            var5 = this.shouldInheritContext((ViewParent)var1);
         }
      } else {
         var5 = false;
      }

      return this.mAppCompatViewInflater.createView(var1, var2, var3, var4, var5, var6, true, VectorEnabledTintResources.shouldBeUsed());
   }

   void dismissPopups() {
      DecorContentParent var1 = this.mDecorContentParent;
      if (var1 != null) {
         var1.dismissPopups();
      }

      if (this.mActionModePopup != null) {
         this.mWindow.getDecorView().removeCallbacks(this.mShowActionModePopup);
         if (this.mActionModePopup.isShowing()) {
            try {
               this.mActionModePopup.dismiss();
            } catch (IllegalArgumentException var2) {
            }
         }

         this.mActionModePopup = null;
      }

      this.endOnGoingFadeAnimation();
      AppCompatDelegateImpl.PanelFeatureState var3 = this.getPanelState(0, false);
      if (var3 != null && var3.menu != null) {
         var3.menu.close();
      }
   }

   boolean dispatchKeyEvent(KeyEvent var1) {
      Object var5 = this.mHost;
      boolean var4 = var5 instanceof KeyEventDispatcher.Component;
      boolean var2 = true;
      if (var4 || var5 instanceof AppCompatDialog) {
         var5 = this.mWindow.getDecorView();
         if (var5 != null && KeyEventDispatcher.dispatchBeforeHierarchy((View)var5, var1)) {
            return true;
         }
      }

      if (var1.getKeyCode() == 82 && this.mAppCompatWindowCallback.getWrapped().dispatchKeyEvent(var1)) {
         return true;
      } else {
         int var3 = var1.getKeyCode();
         if (var1.getAction() != 0) {
            var2 = false;
         }

         if (var2) {
            var4 = this.onKeyDown(var3, var1);
         } else {
            var4 = this.onKeyUp(var3, var1);
         }

         return var4;
      }
   }

   void doInvalidatePanelMenu(int var1) {
      AppCompatDelegateImpl.PanelFeatureState var3 = this.getPanelState(var1, true);
      if (var3.menu != null) {
         Bundle var2 = new Bundle();
         var3.menu.saveActionViewStates(var2);
         if (var2.size() > 0) {
            var3.frozenActionViewState = var2;
         }

         var3.menu.stopDispatchingItemsChanged();
         var3.menu.clear();
      }

      var3.refreshMenuContent = true;
      var3.refreshDecorView = true;
      if ((var1 == 108 || var1 == 0) && this.mDecorContentParent != null) {
         AppCompatDelegateImpl.PanelFeatureState var4 = this.getPanelState(0, false);
         if (var4 != null) {
            var4.isPrepared = false;
            this.preparePanel(var4, null);
         }
      }
   }

   void endOnGoingFadeAnimation() {
      ViewPropertyAnimatorCompat var1 = this.mFadeAnim;
      if (var1 != null) {
         var1.cancel();
      }
   }

   AppCompatDelegateImpl.PanelFeatureState findMenuPanel(Menu var1) {
      AppCompatDelegateImpl.PanelFeatureState[] var4 = this.mPanels;
      int var3 = 0;
      int var2;
      if (var4 != null) {
         var2 = var4.length;
      } else {
         var2 = 0;
      }

      while (var3 < var2) {
         AppCompatDelegateImpl.PanelFeatureState var5 = var4[var3];
         if (var5 != null && var5.menu == var1) {
            return var5;
         }

         var3++;
      }

      return null;
   }

   @Override
   public <T extends View> T findViewById(int var1) {
      this.ensureSubDecor();
      return (T)this.mWindow.findViewById(var1);
   }

   final Context getActionBarThemedContext() {
      ActionBar var1 = this.getSupportActionBar();
      Context var3;
      if (var1 != null) {
         var3 = var1.getThemedContext();
      } else {
         var3 = null;
      }

      Context var2 = var3;
      if (var3 == null) {
         var2 = this.mContext;
      }

      return var2;
   }

   final AppCompatDelegateImpl.AutoNightModeManager getAutoTimeNightModeManager() {
      return this.getAutoTimeNightModeManager(this.mContext);
   }

   @Override
   public final ActionBarDrawerToggle.Delegate getDrawerToggleDelegate() {
      return new AppCompatDelegateImpl.ActionBarDrawableToggleImpl(this);
   }

   @Override
   public int getLocalNightMode() {
      return this.mLocalNightMode;
   }

   @Override
   public MenuInflater getMenuInflater() {
      if (this.mMenuInflater == null) {
         this.initWindowDecorActionBar();
         ActionBar var1 = this.mActionBar;
         Context var2;
         if (var1 != null) {
            var2 = var1.getThemedContext();
         } else {
            var2 = this.mContext;
         }

         this.mMenuInflater = new SupportMenuInflater(var2);
      }

      return this.mMenuInflater;
   }

   protected AppCompatDelegateImpl.PanelFeatureState getPanelState(int var1, boolean var2) {
      AppCompatDelegateImpl.PanelFeatureState[] var3;
      label22: {
         AppCompatDelegateImpl.PanelFeatureState[] var4 = this.mPanels;
         if (var4 != null) {
            var3 = var4;
            if (var4.length > var1) {
               break label22;
            }
         }

         var3 = new AppCompatDelegateImpl.PanelFeatureState[var1 + 1];
         if (var4 != null) {
            System.arraycopy(var4, 0, var3, 0, var4.length);
         }

         this.mPanels = var3;
      }

      AppCompatDelegateImpl.PanelFeatureState var5 = var3[var1];
      AppCompatDelegateImpl.PanelFeatureState var6 = var5;
      if (var5 == null) {
         var6 = new AppCompatDelegateImpl.PanelFeatureState(var1);
         var3[var1] = var6;
      }

      return var6;
   }

   ViewGroup getSubDecor() {
      return this.mSubDecor;
   }

   @Override
   public ActionBar getSupportActionBar() {
      this.initWindowDecorActionBar();
      return this.mActionBar;
   }

   final CharSequence getTitle() {
      Object var1 = this.mHost;
      return var1 instanceof Activity ? ((Activity)var1).getTitle() : this.mTitle;
   }

   final Callback getWindowCallback() {
      return this.mWindow.getCallback();
   }

   @Override
   public boolean hasWindowFeature(int var1) {
      int var2 = this.sanitizeWindowFeatureId(var1);
      boolean var5 = true;
      boolean var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 5) {
               if (var2 != 10) {
                  if (var2 != 108) {
                     if (var2 != 109) {
                        var3 = false;
                     } else {
                        var3 = this.mOverlayActionBar;
                     }
                  } else {
                     var3 = this.mHasActionBar;
                  }
               } else {
                  var3 = this.mOverlayActionMode;
               }
            } else {
               var3 = this.mFeatureIndeterminateProgress;
            }
         } else {
            var3 = this.mFeatureProgress;
         }
      } else {
         var3 = this.mWindowNoTitle;
      }

      boolean var4 = var5;
      if (!var3) {
         if (this.mWindow.hasFeature(var1)) {
            var4 = var5;
         } else {
            var4 = false;
         }
      }

      return var4;
   }

   @Override
   public void installViewFactory() {
      LayoutInflater var1 = LayoutInflater.from(this.mContext);
      if (var1.getFactory() == null) {
         LayoutInflaterCompat.setFactory2(var1, this);
      } else if (!(var1.getFactory2() instanceof AppCompatDelegateImpl)) {
         Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
      }
   }

   @Override
   public void invalidateOptionsMenu() {
      ActionBar var1 = this.getSupportActionBar();
      if (var1 == null || !var1.invalidateOptionsMenu()) {
         this.invalidatePanelMenu(0);
      }
   }

   @Override
   public boolean isHandleNativeActionModesEnabled() {
      return this.mHandleNativeActionModes;
   }

   int mapNightMode(Context var1, int var2) {
      if (var2 != -100) {
         if (var2 != -1) {
            if (var2 == 0) {
               if (VERSION.SDK_INT >= 23 && ((UiModeManager)var1.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                  return -1;
               }

               return this.getAutoTimeNightModeManager(var1).getApplyableNightMode();
            }

            if (var2 != 1 && var2 != 2) {
               if (var2 == 3) {
                  return this.getAutoBatteryNightModeManager(var1).getApplyableNightMode();
               }

               throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
         }

         return var2;
      } else {
         return -1;
      }
   }

   boolean onBackPressed() {
      ActionMode var1 = this.mActionMode;
      if (var1 != null) {
         var1.finish();
         return true;
      } else {
         ActionBar var2 = this.getSupportActionBar();
         return var2 != null && var2.collapseActionView();
      }
   }

   @Override
   public void onConfigurationChanged(Configuration var1) {
      if (this.mHasActionBar && this.mSubDecorInstalled) {
         ActionBar var2 = this.getSupportActionBar();
         if (var2 != null) {
            var2.onConfigurationChanged(var1);
         }
      }

      AppCompatDrawableManager.get().onConfigurationChanged(this.mContext);
      this.mEffectiveConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
      this.applyDayNight(false);
   }

   @Override
   public void onCreate(Bundle var1) {
      this.mBaseContextAttached = true;
      this.applyDayNight(false);
      this.ensureWindow();
      Object var2 = this.mHost;
      if (var2 instanceof Activity) {
         String var4 = null;

         label22: {
            try {
               var2 = NavUtils.getParentActivityName((Activity)var2);
            } catch (IllegalArgumentException var3) {
               break label22;
            }

            var4 = (String)var2;
         }

         if (var4 != null) {
            ActionBar var5 = this.peekSupportActionBar();
            if (var5 == null) {
               this.mEnableDefaultActionBarUp = true;
            } else {
               var5.setDefaultDisplayHomeAsUpEnabled(true);
            }
         }

         addActiveDelegate(this);
      }

      this.mEffectiveConfiguration = new Configuration(this.mContext.getResources().getConfiguration());
      this.mCreated = true;
   }

   public final View onCreateView(View var1, String var2, Context var3, AttributeSet var4) {
      return this.createView(var1, var2, var3, var4);
   }

   public View onCreateView(String var1, Context var2, AttributeSet var3) {
      return this.onCreateView(null, var1, var2, var3);
   }

   @Override
   public void onDestroy() {
      if (this.mHost instanceof Activity) {
         removeActivityDelegate(this);
      }

      if (this.mInvalidatePanelMenuPosted) {
         this.mWindow.getDecorView().removeCallbacks(this.mInvalidatePanelMenuRunnable);
      }

      label23: {
         this.mDestroyed = true;
         if (this.mLocalNightMode != -100) {
            Object var1 = this.mHost;
            if (var1 instanceof Activity && ((Activity)var1).isChangingConfigurations()) {
               sLocalNightModes.put(this.mHost.getClass().getName(), this.mLocalNightMode);
               break label23;
            }
         }

         sLocalNightModes.remove(this.mHost.getClass().getName());
      }

      ActionBar var2 = this.mActionBar;
      if (var2 != null) {
         var2.onDestroy();
      }

      this.cleanupAutoManagers();
   }

   boolean onKeyDown(int var1, KeyEvent var2) {
      boolean var3 = true;
      if (var1 != 4) {
         if (var1 == 82) {
            this.onKeyDownPanel(0, var2);
            return true;
         }
      } else {
         if ((var2.getFlags() & 128) == 0) {
            var3 = false;
         }

         this.mLongPressBackDown = var3;
      }

      return false;
   }

   boolean onKeyShortcut(int var1, KeyEvent var2) {
      ActionBar var4 = this.getSupportActionBar();
      if (var4 != null && var4.onKeyShortcut(var1, var2)) {
         return true;
      } else {
         AppCompatDelegateImpl.PanelFeatureState var6 = this.mPreparedPanel;
         if (var6 != null && this.performPanelShortcut(var6, var2.getKeyCode(), var2, 1)) {
            AppCompatDelegateImpl.PanelFeatureState var5 = this.mPreparedPanel;
            if (var5 != null) {
               var5.isHandled = true;
            }

            return true;
         } else {
            if (this.mPreparedPanel == null) {
               AppCompatDelegateImpl.PanelFeatureState var7 = this.getPanelState(0, true);
               this.preparePanel(var7, var2);
               boolean var3 = this.performPanelShortcut(var7, var2.getKeyCode(), var2, 1);
               var7.isPrepared = false;
               if (var3) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   boolean onKeyUp(int var1, KeyEvent var2) {
      if (var1 != 4) {
         if (var1 == 82) {
            this.onKeyUpPanel(0, var2);
            return true;
         }
      } else {
         boolean var3 = this.mLongPressBackDown;
         this.mLongPressBackDown = false;
         AppCompatDelegateImpl.PanelFeatureState var4 = this.getPanelState(0, false);
         if (var4 != null && var4.isOpen) {
            if (!var3) {
               this.closePanel(var4, true);
            }

            return true;
         }

         if (this.onBackPressed()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean onMenuItemSelected(MenuBuilder var1, MenuItem var2) {
      Callback var3 = this.getWindowCallback();
      if (var3 != null && !this.mDestroyed) {
         AppCompatDelegateImpl.PanelFeatureState var4 = this.findMenuPanel(var1.getRootMenu());
         if (var4 != null) {
            return var3.onMenuItemSelected(var4.featureId, var2);
         }
      }

      return false;
   }

   @Override
   public void onMenuModeChange(MenuBuilder var1) {
      this.reopenMenu(true);
   }

   void onMenuOpened(int var1) {
      if (var1 == 108) {
         ActionBar var2 = this.getSupportActionBar();
         if (var2 != null) {
            var2.dispatchMenuVisibilityChanged(true);
         }
      }
   }

   void onPanelClosed(int var1) {
      if (var1 == 108) {
         ActionBar var2 = this.getSupportActionBar();
         if (var2 != null) {
            var2.dispatchMenuVisibilityChanged(false);
         }
      } else if (var1 == 0) {
         AppCompatDelegateImpl.PanelFeatureState var3 = this.getPanelState(var1, true);
         if (var3.isOpen) {
            this.closePanel(var3, false);
         }
      }
   }

   @Override
   public void onPostCreate(Bundle var1) {
      this.ensureSubDecor();
   }

   @Override
   public void onPostResume() {
      ActionBar var1 = this.getSupportActionBar();
      if (var1 != null) {
         var1.setShowHideAnimationEnabled(true);
      }
   }

   @Override
   public void onSaveInstanceState(Bundle var1) {
   }

   @Override
   public void onStart() {
      this.applyDayNight();
   }

   @Override
   public void onStop() {
      ActionBar var1 = this.getSupportActionBar();
      if (var1 != null) {
         var1.setShowHideAnimationEnabled(false);
      }
   }

   void onSubDecorInstalled(ViewGroup var1) {
   }

   final ActionBar peekSupportActionBar() {
      return this.mActionBar;
   }

   @Override
   public boolean requestWindowFeature(int var1) {
      var1 = this.sanitizeWindowFeatureId(var1);
      if (this.mWindowNoTitle && var1 == 108) {
         return false;
      } else {
         if (this.mHasActionBar && var1 == 1) {
            this.mHasActionBar = false;
         }

         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 5) {
                  if (var1 != 10) {
                     if (var1 != 108) {
                        if (var1 != 109) {
                           return this.mWindow.requestFeature(var1);
                        } else {
                           this.throwFeatureRequestIfSubDecorInstalled();
                           this.mOverlayActionBar = true;
                           return true;
                        }
                     } else {
                        this.throwFeatureRequestIfSubDecorInstalled();
                        this.mHasActionBar = true;
                        return true;
                     }
                  } else {
                     this.throwFeatureRequestIfSubDecorInstalled();
                     this.mOverlayActionMode = true;
                     return true;
                  }
               } else {
                  this.throwFeatureRequestIfSubDecorInstalled();
                  this.mFeatureIndeterminateProgress = true;
                  return true;
               }
            } else {
               this.throwFeatureRequestIfSubDecorInstalled();
               this.mFeatureProgress = true;
               return true;
            }
         } else {
            this.throwFeatureRequestIfSubDecorInstalled();
            this.mWindowNoTitle = true;
            return true;
         }
      }
   }

   @Override
   public void setContentView(int var1) {
      this.ensureSubDecor();
      ViewGroup var2 = (ViewGroup)this.mSubDecor.findViewById(16908290);
      var2.removeAllViews();
      LayoutInflater.from(this.mContext).inflate(var1, var2);
      this.mAppCompatWindowCallback.getWrapped().onContentChanged();
   }

   @Override
   public void setContentView(View var1) {
      this.ensureSubDecor();
      ViewGroup var2 = (ViewGroup)this.mSubDecor.findViewById(16908290);
      var2.removeAllViews();
      var2.addView(var1);
      this.mAppCompatWindowCallback.getWrapped().onContentChanged();
   }

   @Override
   public void setContentView(View var1, LayoutParams var2) {
      this.ensureSubDecor();
      ViewGroup var3 = (ViewGroup)this.mSubDecor.findViewById(16908290);
      var3.removeAllViews();
      var3.addView(var1, var2);
      this.mAppCompatWindowCallback.getWrapped().onContentChanged();
   }

   @Override
   public void setHandleNativeActionModesEnabled(boolean var1) {
      this.mHandleNativeActionModes = var1;
   }

   @Override
   public void setLocalNightMode(int var1) {
      if (this.mLocalNightMode != var1) {
         this.mLocalNightMode = var1;
         if (this.mBaseContextAttached) {
            this.applyDayNight();
         }
      }
   }

   @Override
   public void setSupportActionBar(Toolbar var1) {
      if (this.mHost instanceof Activity) {
         ActionBar var2 = this.getSupportActionBar();
         if (!(var2 instanceof WindowDecorActionBar)) {
            this.mMenuInflater = null;
            if (var2 != null) {
               var2.onDestroy();
            }

            this.mActionBar = null;
            if (var1 != null) {
               ToolbarActionBar var3 = new ToolbarActionBar(var1, this.getTitle(), this.mAppCompatWindowCallback);
               this.mActionBar = var3;
               this.mAppCompatWindowCallback.setActionBarCallback(var3.mMenuCallback);
            } else {
               this.mAppCompatWindowCallback.setActionBarCallback(null);
            }

            this.invalidateOptionsMenu();
         } else {
            throw new IllegalStateException(
               "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."
            );
         }
      }
   }

   @Override
   public void setTheme(int var1) {
      this.mThemeResId = var1;
   }

   @Override
   public final void setTitle(CharSequence var1) {
      this.mTitle = var1;
      DecorContentParent var2 = this.mDecorContentParent;
      if (var2 != null) {
         var2.setWindowTitle(var1);
      } else if (this.peekSupportActionBar() != null) {
         this.peekSupportActionBar().setWindowTitle(var1);
      } else {
         TextView var3 = this.mTitleView;
         if (var3 != null) {
            var3.setText(var1);
         }
      }
   }

   final boolean shouldAnimateActionModeView() {
      if (this.mSubDecorInstalled) {
         ViewGroup var2 = this.mSubDecor;
         if (var2 != null && ViewCompat.isLaidOut(var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public ActionMode startSupportActionMode(ActionMode.Callback var1) {
      if (var1 != null) {
         ActionMode var2 = this.mActionMode;
         if (var2 != null) {
            var2.finish();
         }

         AppCompatDelegateImpl.ActionModeCallbackWrapperV9 var4 = new AppCompatDelegateImpl.ActionModeCallbackWrapperV9(this, var1);
         ActionBar var5 = this.getSupportActionBar();
         if (var5 != null) {
            var2 = var5.startActionMode(var4);
            this.mActionMode = var2;
            if (var2 != null) {
               AppCompatCallback var3 = this.mAppCompatCallback;
               if (var3 != null) {
                  var3.onSupportActionModeStarted(var2);
               }
            }
         }

         if (this.mActionMode == null) {
            this.mActionMode = this.startSupportActionModeFromWindow(var4);
         }

         return this.mActionMode;
      } else {
         throw new IllegalArgumentException("ActionMode callback can not be null.");
      }
   }

   ActionMode startSupportActionModeFromWindow(ActionMode.Callback var1) {
      this.endOnGoingFadeAnimation();
      ActionMode var4 = this.mActionMode;
      if (var4 != null) {
         var4.finish();
      }

      Object var18 = var1;
      if (!(var1 instanceof AppCompatDelegateImpl.ActionModeCallbackWrapperV9)) {
         var18 = new AppCompatDelegateImpl.ActionModeCallbackWrapperV9(this, var1);
      }

      label67: {
         AppCompatCallback var8 = this.mAppCompatCallback;
         if (var8 != null && !this.mDestroyed) {
            try {
               var9 = var8.onWindowStartingSupportActionMode((ActionMode.Callback)var18);
               break label67;
            } catch (AbstractMethodError var7) {
            }
         }

         var9 = null;
      }

      if (var9 != null) {
         this.mActionMode = var9;
      } else {
         ActionBarContextView var10 = this.mActionModeView;
         boolean var3 = true;
         if (var10 == null) {
            if (this.mIsFloating) {
               TypedValue var5 = new TypedValue();
               Theme var11 = this.mContext.getTheme();
               var11.resolveAttribute(R.attr.actionBarTheme, var5, true);
               Object var12;
               if (var5.resourceId != 0) {
                  Theme var6 = this.mContext.getResources().newTheme();
                  var6.setTo(var11);
                  var6.applyStyle(var5.resourceId, true);
                  var12 = new ContextThemeWrapper(this.mContext, 0);
                  var12.getTheme().setTo(var6);
               } else {
                  var12 = this.mContext;
               }

               this.mActionModeView = new ActionBarContextView((Context)var12);
               PopupWindow var21 = new PopupWindow((Context)var12, null, R.attr.actionModePopupWindowStyle);
               this.mActionModePopup = var21;
               PopupWindowCompat.setWindowLayoutType(var21, 2);
               this.mActionModePopup.setContentView(this.mActionModeView);
               this.mActionModePopup.setWidth(-1);
               var12.getTheme().resolveAttribute(R.attr.actionBarSize, var5, true);
               int var2 = TypedValue.complexToDimensionPixelSize(var5.data, var12.getResources().getDisplayMetrics());
               this.mActionModeView.setContentHeight(var2);
               this.mActionModePopup.setHeight(-2);
               this.mShowActionModePopup = new Runnable(this) {
                  final AppCompatDelegateImpl this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void run() {
                     this.this$0.mActionModePopup.showAtLocation(this.this$0.mActionModeView, 55, 0, 0);
                     this.this$0.endOnGoingFadeAnimation();
                     if (this.this$0.shouldAnimateActionModeView()) {
                        this.this$0.mActionModeView.setAlpha(0.0F);
                        AppCompatDelegateImpl var1 = this.this$0;
                        var1.mFadeAnim = ViewCompat.animate(var1.mActionModeView).alpha(1.0F);
                        this.this$0.mFadeAnim.setListener(new ViewPropertyAnimatorListenerAdapter(this) {
                           final <unrepresentable> this$1;

                           {
                              this.this$1 = var1;
                           }

                           @Override
                           public void onAnimationEnd(View var1) {
                              this.this$1.this$0.mActionModeView.setAlpha(1.0F);
                              this.this$1.this$0.mFadeAnim.setListener(null);
                              this.this$1.this$0.mFadeAnim = null;
                           }

                           @Override
                           public void onAnimationStart(View var1) {
                              this.this$1.this$0.mActionModeView.setVisibility(0);
                           }
                        });
                     } else {
                        this.this$0.mActionModeView.setAlpha(1.0F);
                        this.this$0.mActionModeView.setVisibility(0);
                     }
                  }
               };
            } else {
               ViewStubCompat var13 = (ViewStubCompat)this.mSubDecor.findViewById(R.id.action_mode_bar_stub);
               if (var13 != null) {
                  var13.setLayoutInflater(LayoutInflater.from(this.getActionBarThemedContext()));
                  this.mActionModeView = (ActionBarContextView)var13.inflate();
               }
            }
         }

         if (this.mActionModeView != null) {
            this.endOnGoingFadeAnimation();
            this.mActionModeView.killMode();
            Context var14 = this.mActionModeView.getContext();
            ActionBarContextView var20 = this.mActionModeView;
            if (this.mActionModePopup != null) {
               var3 = false;
            }

            StandaloneActionMode var15 = new StandaloneActionMode(var14, var20, (ActionMode.Callback)var18, var3);
            if (((ActionMode.Callback)var18).onCreateActionMode(var15, var15.getMenu())) {
               var15.invalidate();
               this.mActionModeView.initForMode(var15);
               this.mActionMode = var15;
               if (this.shouldAnimateActionModeView()) {
                  this.mActionModeView.setAlpha(0.0F);
                  ViewPropertyAnimatorCompat var16 = ViewCompat.animate(this.mActionModeView).alpha(1.0F);
                  this.mFadeAnim = var16;
                  var16.setListener(new ViewPropertyAnimatorListenerAdapter(this) {
                     final AppCompatDelegateImpl this$0;

                     {
                        this.this$0 = var1;
                     }

                     @Override
                     public void onAnimationEnd(View var1) {
                        this.this$0.mActionModeView.setAlpha(1.0F);
                        this.this$0.mFadeAnim.setListener(null);
                        this.this$0.mFadeAnim = null;
                     }

                     @Override
                     public void onAnimationStart(View var1) {
                        this.this$0.mActionModeView.setVisibility(0);
                        if (this.this$0.mActionModeView.getParent() instanceof View) {
                           ViewCompat.requestApplyInsets((View)this.this$0.mActionModeView.getParent());
                        }
                     }
                  });
               } else {
                  this.mActionModeView.setAlpha(1.0F);
                  this.mActionModeView.setVisibility(0);
                  if (this.mActionModeView.getParent() instanceof View) {
                     ViewCompat.requestApplyInsets((View)this.mActionModeView.getParent());
                  }
               }

               if (this.mActionModePopup != null) {
                  this.mWindow.getDecorView().post(this.mShowActionModePopup);
               }
            } else {
               this.mActionMode = null;
            }
         }
      }

      var18 = this.mActionMode;
      if (var18 != null) {
         AppCompatCallback var17 = this.mAppCompatCallback;
         if (var17 != null) {
            var17.onSupportActionModeStarted((ActionMode)var18);
         }
      }

      return this.mActionMode;
   }

   final int updateStatusGuard(WindowInsetsCompat var1, Rect var2) {
      byte var8 = 0;
      int var3;
      if (var1 != null) {
         var3 = var1.getSystemWindowInsetTop();
      } else if (var2 != null) {
         var3 = var2.top;
      } else {
         var3 = 0;
      }

      ActionBarContextView var12 = this.mActionModeView;
      int var6;
      boolean var7;
      if (var12 != null && var12.getLayoutParams() instanceof MarginLayoutParams) {
         MarginLayoutParams var30 = (MarginLayoutParams)this.mActionModeView.getLayoutParams();
         boolean var11 = this.mActionModeView.isShown();
         int var5 = 1;
         var7 = true;
         boolean var24;
         if (!var11) {
            if (var30.topMargin != 0) {
               var30.topMargin = 0;
               var24 = 0;
            } else {
               var24 = 0;
               var5 = 0;
            }
         } else {
            if (this.mTempRect1 == null) {
               this.mTempRect1 = new Rect();
               this.mTempRect2 = new Rect();
            }

            Rect var13 = this.mTempRect1;
            Rect var14 = this.mTempRect2;
            if (var1 == null) {
               var13.set(var2);
            } else {
               var13.set(var1.getSystemWindowInsetLeft(), var1.getSystemWindowInsetTop(), var1.getSystemWindowInsetRight(), var1.getSystemWindowInsetBottom());
            }

            ViewUtils.computeFitSystemWindows(this.mSubDecor, var13, var14);
            int var9 = var13.top;
            int var10 = var13.left;
            var24 = var13.right;
            var1 = ViewCompat.getRootWindowInsets(this.mSubDecor);
            if (var1 == null) {
               var5 = 0;
            } else {
               var5 = var1.getSystemWindowInsetLeft();
            }

            if (var1 == null) {
               var6 = 0;
            } else {
               var6 = var1.getSystemWindowInsetRight();
            }

            boolean var23;
            if (var30.topMargin == var9 && var30.leftMargin == var10 && var30.rightMargin == var24) {
               var23 = false;
            } else {
               var30.topMargin = var9;
               var30.leftMargin = var10;
               var30.rightMargin = var24;
               var23 = true;
            }

            if (var9 > 0 && this.mStatusGuard == null) {
               View var18 = new View(this.mContext);
               this.mStatusGuard = var18;
               var18.setVisibility(8);
               android.widget.FrameLayout.LayoutParams var19 = new android.widget.FrameLayout.LayoutParams(-1, var30.topMargin, 51);
               var19.leftMargin = var5;
               var19.rightMargin = var6;
               this.mSubDecor.addView(this.mStatusGuard, -1, var19);
            } else {
               View var16 = this.mStatusGuard;
               if (var16 != null) {
                  MarginLayoutParams var17 = (MarginLayoutParams)var16.getLayoutParams();
                  if (var17.height != var30.topMargin || var17.leftMargin != var5 || var17.rightMargin != var6) {
                     var17.height = var30.topMargin;
                     var17.leftMargin = var5;
                     var17.rightMargin = var6;
                     this.mStatusGuard.setLayoutParams(var17);
                  }
               }
            }

            View var20 = this.mStatusGuard;
            boolean var28;
            if (var20 != null) {
               var28 = var7;
            } else {
               var28 = false;
            }

            if (var28 && var20.getVisibility() != 0) {
               this.updateStatusGuardColor(this.mStatusGuard);
            }

            var5 = var3;
            if (!this.mOverlayActionMode) {
               var5 = var3;
               if (var28) {
                  var5 = 0;
               }
            }

            var3 = var5;
            var5 = var23;
            var24 = var28;
         }

         var6 = var3;
         var7 = (boolean)var24;
         if (var5) {
            this.mActionModeView.setLayoutParams(var30);
            var6 = var3;
            var7 = (boolean)var24;
         }
      } else {
         var7 = false;
         var6 = var3;
      }

      View var21 = this.mStatusGuard;
      if (var21 != null) {
         byte var22;
         if (var7) {
            var22 = var8;
         } else {
            var22 = 8;
         }

         var21.setVisibility(var22);
      }

      return var6;
   }

   private class ActionBarDrawableToggleImpl implements ActionBarDrawerToggle.Delegate {
      final AppCompatDelegateImpl this$0;

      ActionBarDrawableToggleImpl(AppCompatDelegateImpl var1) {
         this.this$0 = var1;
      }

      @Override
      public Context getActionBarThemedContext() {
         return this.this$0.getActionBarThemedContext();
      }

      @Override
      public Drawable getThemeUpIndicator() {
         TintTypedArray var1 = TintTypedArray.obtainStyledAttributes(this.getActionBarThemedContext(), null, new int[]{R.attr.homeAsUpIndicator});
         Drawable var2 = var1.getDrawable(0);
         var1.recycle();
         return var2;
      }

      @Override
      public boolean isNavigationVisible() {
         ActionBar var2 = this.this$0.getSupportActionBar();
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
         ActionBar var2 = this.this$0.getSupportActionBar();
         if (var2 != null) {
            var2.setHomeActionContentDescription(var1);
         }
      }

      @Override
      public void setActionBarUpIndicator(Drawable var1, int var2) {
         ActionBar var3 = this.this$0.getSupportActionBar();
         if (var3 != null) {
            var3.setHomeAsUpIndicator(var1);
            var3.setHomeActionContentDescription(var2);
         }
      }
   }

   interface ActionBarMenuCallback {
      View onCreatePanelView(int var1);

      boolean onPreparePanel(int var1);
   }

   private final class ActionMenuPresenterCallback implements MenuPresenter.Callback {
      final AppCompatDelegateImpl this$0;

      ActionMenuPresenterCallback(AppCompatDelegateImpl var1) {
         this.this$0 = var1;
      }

      @Override
      public void onCloseMenu(MenuBuilder var1, boolean var2) {
         this.this$0.checkCloseActionMenu(var1);
      }

      @Override
      public boolean onOpenSubMenu(MenuBuilder var1) {
         Callback var2 = this.this$0.getWindowCallback();
         if (var2 != null) {
            var2.onMenuOpened(108, var1);
         }

         return true;
      }
   }

   class ActionModeCallbackWrapperV9 implements ActionMode.Callback {
      private ActionMode.Callback mWrapped;
      final AppCompatDelegateImpl this$0;

      public ActionModeCallbackWrapperV9(AppCompatDelegateImpl var1, ActionMode.Callback var2) {
         this.this$0 = var1;
         this.mWrapped = var2;
      }

      @Override
      public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
         return this.mWrapped.onActionItemClicked(var1, var2);
      }

      @Override
      public boolean onCreateActionMode(ActionMode var1, Menu var2) {
         return this.mWrapped.onCreateActionMode(var1, var2);
      }

      @Override
      public void onDestroyActionMode(ActionMode var1) {
         this.mWrapped.onDestroyActionMode(var1);
         if (this.this$0.mActionModePopup != null) {
            this.this$0.mWindow.getDecorView().removeCallbacks(this.this$0.mShowActionModePopup);
         }

         if (this.this$0.mActionModeView != null) {
            this.this$0.endOnGoingFadeAnimation();
            AppCompatDelegateImpl var2 = this.this$0;
            var2.mFadeAnim = ViewCompat.animate(var2.mActionModeView).alpha(0.0F);
            this.this$0.mFadeAnim.setListener(new ViewPropertyAnimatorListenerAdapter(this) {
               final AppCompatDelegateImpl.ActionModeCallbackWrapperV9 this$1;

               {
                  this.this$1 = var1;
               }

               @Override
               public void onAnimationEnd(View var1) {
                  this.this$1.this$0.mActionModeView.setVisibility(8);
                  if (this.this$1.this$0.mActionModePopup != null) {
                     this.this$1.this$0.mActionModePopup.dismiss();
                  } else if (this.this$1.this$0.mActionModeView.getParent() instanceof View) {
                     ViewCompat.requestApplyInsets((View)this.this$1.this$0.mActionModeView.getParent());
                  }

                  this.this$1.this$0.mActionModeView.killMode();
                  this.this$1.this$0.mFadeAnim.setListener(null);
                  this.this$1.this$0.mFadeAnim = null;
                  ViewCompat.requestApplyInsets(this.this$1.this$0.mSubDecor);
               }
            });
         }

         if (this.this$0.mAppCompatCallback != null) {
            this.this$0.mAppCompatCallback.onSupportActionModeFinished(this.this$0.mActionMode);
         }

         this.this$0.mActionMode = null;
         ViewCompat.requestApplyInsets(this.this$0.mSubDecor);
      }

      @Override
      public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
         ViewCompat.requestApplyInsets(this.this$0.mSubDecor);
         return this.mWrapped.onPrepareActionMode(var1, var2);
      }
   }

   static class Api17Impl {
      private Api17Impl() {
      }

      static Context createConfigurationContext(Context var0, Configuration var1) {
         return var0.createConfigurationContext(var1);
      }

      static void generateConfigDelta_densityDpi(Configuration var0, Configuration var1, Configuration var2) {
         if (var0.densityDpi != var1.densityDpi) {
            var2.densityDpi = var1.densityDpi;
         }
      }
   }

   static class Api21Impl {
      private Api21Impl() {
      }

      static boolean isPowerSaveMode(PowerManager var0) {
         return var0.isPowerSaveMode();
      }
   }

   static class Api24Impl {
      private Api24Impl() {
      }

      static void generateConfigDelta_locale(Configuration var0, Configuration var1, Configuration var2) {
         LocaleList var4 = var0.getLocales();
         LocaleList var3 = var1.getLocales();
         if (!var4.equals(var3)) {
            var2.setLocales(var3);
            var2.locale = var1.locale;
         }
      }
   }

   static class Api26Impl {
      private Api26Impl() {
      }

      static void generateConfigDelta_colorMode(Configuration var0, Configuration var1, Configuration var2) {
         if ((var0.colorMode & 3) != (var1.colorMode & 3)) {
            var2.colorMode = var2.colorMode | var1.colorMode & 3;
         }

         if ((var0.colorMode & 12) != (var1.colorMode & 12)) {
            var2.colorMode = var2.colorMode | var1.colorMode & 12;
         }
      }
   }

   class AppCompatWindowCallback extends WindowCallbackWrapper {
      private AppCompatDelegateImpl.ActionBarMenuCallback mActionBarCallback;
      final AppCompatDelegateImpl this$0;

      AppCompatWindowCallback(AppCompatDelegateImpl var1, Callback var2) {
         super(var2);
         this.this$0 = var1;
      }

      @Override
      public boolean dispatchKeyEvent(KeyEvent var1) {
         boolean var2;
         if (!this.this$0.dispatchKeyEvent(var1) && !super.dispatchKeyEvent(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      @Override
      public boolean dispatchKeyShortcutEvent(KeyEvent var1) {
         boolean var2;
         if (!super.dispatchKeyShortcutEvent(var1) && !this.this$0.onKeyShortcut(var1.getKeyCode(), var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      @Override
      public void onContentChanged() {
      }

      @Override
      public boolean onCreatePanelMenu(int var1, Menu var2) {
         return var1 == 0 && !(var2 instanceof MenuBuilder) ? false : super.onCreatePanelMenu(var1, var2);
      }

      @Override
      public View onCreatePanelView(int var1) {
         AppCompatDelegateImpl.ActionBarMenuCallback var2 = this.mActionBarCallback;
         if (var2 != null) {
            View var3 = var2.onCreatePanelView(var1);
            if (var3 != null) {
               return var3;
            }
         }

         return super.onCreatePanelView(var1);
      }

      @Override
      public boolean onMenuOpened(int var1, Menu var2) {
         super.onMenuOpened(var1, var2);
         this.this$0.onMenuOpened(var1);
         return true;
      }

      @Override
      public void onPanelClosed(int var1, Menu var2) {
         super.onPanelClosed(var1, var2);
         this.this$0.onPanelClosed(var1);
      }

      @Override
      public boolean onPreparePanel(int var1, View var2, Menu var3) {
         MenuBuilder var6;
         if (var3 instanceof MenuBuilder) {
            var6 = (MenuBuilder)var3;
         } else {
            var6 = null;
         }

         if (var1 == 0 && var6 == null) {
            return false;
         } else {
            boolean var4 = true;
            if (var6 != null) {
               var6.setOverrideVisibleItems(true);
            }

            AppCompatDelegateImpl.ActionBarMenuCallback var7 = this.mActionBarCallback;
            if (var7 == null || !var7.onPreparePanel(var1)) {
               var4 = false;
            }

            boolean var5 = var4;
            if (!var4) {
               var5 = super.onPreparePanel(var1, var2, var3);
            }

            if (var6 != null) {
               var6.setOverrideVisibleItems(false);
            }

            return var5;
         }
      }

      @Override
      public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> var1, Menu var2, int var3) {
         AppCompatDelegateImpl.PanelFeatureState var4 = this.this$0.getPanelState(0, true);
         if (var4 != null && var4.menu != null) {
            super.onProvideKeyboardShortcuts(var1, var4.menu, var3);
         } else {
            super.onProvideKeyboardShortcuts(var1, var2, var3);
         }
      }

      @Override
      public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback var1) {
         if (VERSION.SDK_INT >= 23) {
            return null;
         } else {
            return this.this$0.isHandleNativeActionModesEnabled() ? this.startAsSupportActionMode(var1) : super.onWindowStartingActionMode(var1);
         }
      }

      @Override
      public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback var1, int var2) {
         return this.this$0.isHandleNativeActionModesEnabled() && var2 == 0
            ? this.startAsSupportActionMode(var1)
            : super.onWindowStartingActionMode(var1, var2);
      }

      void setActionBarCallback(AppCompatDelegateImpl.ActionBarMenuCallback var1) {
         this.mActionBarCallback = var1;
      }

      final android.view.ActionMode startAsSupportActionMode(android.view.ActionMode.Callback var1) {
         SupportActionModeWrapper.CallbackWrapper var3 = new SupportActionModeWrapper.CallbackWrapper(this.this$0.mContext, var1);
         ActionMode var2 = this.this$0.startSupportActionMode(var3);
         return var2 != null ? var3.getActionModeWrapper(var2) : null;
      }
   }

   private class AutoBatteryNightModeManager extends AppCompatDelegateImpl.AutoNightModeManager {
      private final PowerManager mPowerManager;
      final AppCompatDelegateImpl this$0;

      AutoBatteryNightModeManager(AppCompatDelegateImpl var1, Context var2) {
         super(var1);
         this.this$0 = var1;
         this.mPowerManager = (PowerManager)var2.getApplicationContext().getSystemService("power");
      }

      @Override
      IntentFilter createIntentFilterForBroadcastReceiver() {
         if (VERSION.SDK_INT >= 21) {
            IntentFilter var1 = new IntentFilter();
            var1.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return var1;
         } else {
            return null;
         }
      }

      @Override
      public int getApplyableNightMode() {
         int var3 = VERSION.SDK_INT;
         byte var2 = 1;
         byte var1 = var2;
         if (var3 >= 21) {
            var1 = var2;
            if (AppCompatDelegateImpl.Api21Impl.isPowerSaveMode(this.mPowerManager)) {
               var1 = 2;
            }
         }

         return var1;
      }

      @Override
      public void onChange() {
         this.this$0.applyDayNight();
      }
   }

   abstract class AutoNightModeManager {
      private BroadcastReceiver mReceiver;
      final AppCompatDelegateImpl this$0;

      AutoNightModeManager(AppCompatDelegateImpl var1) {
         this.this$0 = var1;
      }

      void cleanup() {
         if (this.mReceiver != null) {
            try {
               this.this$0.mContext.unregisterReceiver(this.mReceiver);
            } catch (IllegalArgumentException var2) {
            }

            this.mReceiver = null;
         }
      }

      abstract IntentFilter createIntentFilterForBroadcastReceiver();

      abstract int getApplyableNightMode();

      boolean isListening() {
         boolean var1;
         if (this.mReceiver != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      abstract void onChange();

      void setup() {
         this.cleanup();
         IntentFilter var1 = this.createIntentFilterForBroadcastReceiver();
         if (var1 != null && var1.countActions() != 0) {
            if (this.mReceiver == null) {
               this.mReceiver = new BroadcastReceiver(this) {
                  final AppCompatDelegateImpl.AutoNightModeManager this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onReceive(Context var1, Intent var2) {
                     this.this$1.onChange();
                  }
               };
            }

            this.this$0.mContext.registerReceiver(this.mReceiver, var1);
         }
      }
   }

   private class AutoTimeNightModeManager extends AppCompatDelegateImpl.AutoNightModeManager {
      private final TwilightManager mTwilightManager;
      final AppCompatDelegateImpl this$0;

      AutoTimeNightModeManager(AppCompatDelegateImpl var1, TwilightManager var2) {
         super(var1);
         this.this$0 = var1;
         this.mTwilightManager = var2;
      }

      @Override
      IntentFilter createIntentFilterForBroadcastReceiver() {
         IntentFilter var1 = new IntentFilter();
         var1.addAction("android.intent.action.TIME_SET");
         var1.addAction("android.intent.action.TIMEZONE_CHANGED");
         var1.addAction("android.intent.action.TIME_TICK");
         return var1;
      }

      @Override
      public int getApplyableNightMode() {
         byte var1;
         if (this.mTwilightManager.isNight()) {
            var1 = 2;
         } else {
            var1 = 1;
         }

         return var1;
      }

      @Override
      public void onChange() {
         this.this$0.applyDayNight();
      }
   }

   private static class ContextThemeWrapperCompatApi17Impl {
      static void applyOverrideConfiguration(android.view.ContextThemeWrapper var0, Configuration var1) {
         var0.applyOverrideConfiguration(var1);
      }
   }

   private class ListMenuDecorView extends ContentFrameLayout {
      final AppCompatDelegateImpl this$0;

      public ListMenuDecorView(AppCompatDelegateImpl var1, Context var2) {
         super(var2);
         this.this$0 = var1;
      }

      private boolean isOutOfBounds(int var1, int var2) {
         boolean var3;
         if (var1 >= -5 && var2 >= -5 && var1 <= this.getWidth() + 5 && var2 <= this.getHeight() + 5) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      }

      public boolean dispatchKeyEvent(KeyEvent var1) {
         boolean var2;
         if (!this.this$0.dispatchKeyEvent(var1) && !super.dispatchKeyEvent(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean onInterceptTouchEvent(MotionEvent var1) {
         if (var1.getAction() == 0 && this.isOutOfBounds((int)var1.getX(), (int)var1.getY())) {
            this.this$0.closePanel(0);
            return true;
         } else {
            return super.onInterceptTouchEvent(var1);
         }
      }

      public void setBackgroundResource(int var1) {
         this.setBackgroundDrawable(AppCompatResources.getDrawable(this.getContext(), var1));
      }
   }

   protected static final class PanelFeatureState {
      int background;
      View createdPanelView;
      ViewGroup decorView;
      int featureId;
      Bundle frozenActionViewState;
      Bundle frozenMenuState;
      int gravity;
      boolean isHandled;
      boolean isOpen;
      boolean isPrepared;
      ListMenuPresenter listMenuPresenter;
      Context listPresenterContext;
      MenuBuilder menu;
      public boolean qwertyMode;
      boolean refreshDecorView;
      boolean refreshMenuContent;
      View shownPanelView;
      boolean wasLastOpen;
      int windowAnimations;
      int x;
      int y;

      PanelFeatureState(int var1) {
         this.featureId = var1;
         this.refreshDecorView = false;
      }

      void applyFrozenState() {
         MenuBuilder var1 = this.menu;
         if (var1 != null) {
            Bundle var2 = this.frozenMenuState;
            if (var2 != null) {
               var1.restorePresenterStates(var2);
               this.frozenMenuState = null;
            }
         }
      }

      public void clearMenuPresenters() {
         MenuBuilder var1 = this.menu;
         if (var1 != null) {
            var1.removeMenuPresenter(this.listMenuPresenter);
         }

         this.listMenuPresenter = null;
      }

      MenuView getListMenuView(MenuPresenter.Callback var1) {
         if (this.menu == null) {
            return null;
         } else {
            if (this.listMenuPresenter == null) {
               ListMenuPresenter var2 = new ListMenuPresenter(this.listPresenterContext, R.layout.abc_list_menu_item_layout);
               this.listMenuPresenter = var2;
               var2.setCallback(var1);
               this.menu.addMenuPresenter(this.listMenuPresenter);
            }

            return this.listMenuPresenter.getMenuView(this.decorView);
         }
      }

      public boolean hasPanelItems() {
         View var2 = this.shownPanelView;
         boolean var1 = false;
         if (var2 == null) {
            return false;
         } else if (this.createdPanelView != null) {
            return true;
         } else {
            if (this.listMenuPresenter.getAdapter().getCount() > 0) {
               var1 = true;
            }

            return var1;
         }
      }

      void onRestoreInstanceState(Parcelable var1) {
         AppCompatDelegateImpl.PanelFeatureState.SavedState var2 = (AppCompatDelegateImpl.PanelFeatureState.SavedState)var1;
         this.featureId = var2.featureId;
         this.wasLastOpen = var2.isOpen;
         this.frozenMenuState = var2.menuState;
         this.shownPanelView = null;
         this.decorView = null;
      }

      Parcelable onSaveInstanceState() {
         AppCompatDelegateImpl.PanelFeatureState.SavedState var1 = new AppCompatDelegateImpl.PanelFeatureState.SavedState();
         var1.featureId = this.featureId;
         var1.isOpen = this.isOpen;
         if (this.menu != null) {
            var1.menuState = new Bundle();
            this.menu.savePresenterStates(var1.menuState);
         }

         return var1;
      }

      void setMenu(MenuBuilder var1) {
         MenuBuilder var2 = this.menu;
         if (var1 != var2) {
            if (var2 != null) {
               var2.removeMenuPresenter(this.listMenuPresenter);
            }

            this.menu = var1;
            if (var1 != null) {
               ListMenuPresenter var3 = this.listMenuPresenter;
               if (var3 != null) {
                  var1.addMenuPresenter(var3);
               }
            }
         }
      }

      void setStyle(Context var1) {
         TypedValue var3 = new TypedValue();
         Theme var2 = var1.getResources().newTheme();
         var2.setTo(var1.getTheme());
         var2.resolveAttribute(R.attr.actionBarPopupTheme, var3, true);
         if (var3.resourceId != 0) {
            var2.applyStyle(var3.resourceId, true);
         }

         var2.resolveAttribute(R.attr.panelMenuListTheme, var3, true);
         if (var3.resourceId != 0) {
            var2.applyStyle(var3.resourceId, true);
         } else {
            var2.applyStyle(R.style.Theme_AppCompat_CompactMenu, true);
         }

         ContextThemeWrapper var4 = new ContextThemeWrapper(var1, 0);
         var4.getTheme().setTo(var2);
         this.listPresenterContext = var4;
         TypedArray var5 = var4.obtainStyledAttributes(R.styleable.AppCompatTheme);
         this.background = var5.getResourceId(R.styleable.AppCompatTheme_panelBackground, 0);
         this.windowAnimations = var5.getResourceId(R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
         var5.recycle();
      }

      private static class SavedState implements Parcelable {
         public static final Creator<AppCompatDelegateImpl.PanelFeatureState.SavedState> CREATOR = new ClassLoaderCreator<AppCompatDelegateImpl.PanelFeatureState.SavedState>() {
            public AppCompatDelegateImpl.PanelFeatureState.SavedState createFromParcel(Parcel var1) {
               return AppCompatDelegateImpl.PanelFeatureState.SavedState.readFromParcel(var1, null);
            }

            public AppCompatDelegateImpl.PanelFeatureState.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
               return AppCompatDelegateImpl.PanelFeatureState.SavedState.readFromParcel(var1, var2);
            }

            public AppCompatDelegateImpl.PanelFeatureState.SavedState[] newArray(int var1) {
               return new AppCompatDelegateImpl.PanelFeatureState.SavedState[var1];
            }
         };
         int featureId;
         boolean isOpen;
         Bundle menuState;

         SavedState() {
         }

         static AppCompatDelegateImpl.PanelFeatureState.SavedState readFromParcel(Parcel var0, ClassLoader var1) {
            AppCompatDelegateImpl.PanelFeatureState.SavedState var4 = new AppCompatDelegateImpl.PanelFeatureState.SavedState();
            var4.featureId = var0.readInt();
            int var2 = var0.readInt();
            boolean var3 = true;
            if (var2 != 1) {
               var3 = false;
            }

            var4.isOpen = var3;
            if (var3) {
               var4.menuState = var0.readBundle(var1);
            }

            return var4;
         }

         public int describeContents() {
            return 0;
         }

         public void writeToParcel(Parcel var1, int var2) {
            var1.writeInt(this.featureId);
            var1.writeInt(this.isOpen);
            if (this.isOpen) {
               var1.writeBundle(this.menuState);
            }
         }
      }
   }

   private final class PanelMenuPresenterCallback implements MenuPresenter.Callback {
      final AppCompatDelegateImpl this$0;

      PanelMenuPresenterCallback(AppCompatDelegateImpl var1) {
         this.this$0 = var1;
      }

      @Override
      public void onCloseMenu(MenuBuilder var1, boolean var2) {
         MenuBuilder var4 = var1.getRootMenu();
         boolean var3;
         if (var4 != var1) {
            var3 = true;
         } else {
            var3 = false;
         }

         AppCompatDelegateImpl var5 = this.this$0;
         if (var3) {
            var1 = var4;
         }

         AppCompatDelegateImpl.PanelFeatureState var6 = var5.findMenuPanel(var1);
         if (var6 != null) {
            if (var3) {
               this.this$0.callOnPanelClosed(var6.featureId, var6, var4);
               this.this$0.closePanel(var6, true);
            } else {
               this.this$0.closePanel(var6, var2);
            }
         }
      }

      @Override
      public boolean onOpenSubMenu(MenuBuilder var1) {
         if (var1 == var1.getRootMenu() && this.this$0.mHasActionBar) {
            Callback var2 = this.this$0.getWindowCallback();
            if (var2 != null && !this.this$0.mDestroyed) {
               var2.onMenuOpened(108, var1);
            }
         }

         return true;
      }
   }
}
