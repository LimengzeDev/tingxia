package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.IntentSender.SendIntentException;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.View.OnCreateContextMenuListener;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.arch.core.util.Function;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.LayoutInflaterCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Fragment
   implements ComponentCallbacks,
   OnCreateContextMenuListener,
   LifecycleOwner,
   ViewModelStoreOwner,
   HasDefaultViewModelProviderFactory,
   SavedStateRegistryOwner,
   ActivityResultCaller {
   static final int ACTIVITY_CREATED = 4;
   static final int ATTACHED = 0;
   static final int AWAITING_ENTER_EFFECTS = 6;
   static final int AWAITING_EXIT_EFFECTS = 3;
   static final int CREATED = 1;
   static final int INITIALIZING = -1;
   static final int RESUMED = 7;
   static final int STARTED = 5;
   static final Object USE_DEFAULT_TRANSITION = new Object();
   static final int VIEW_CREATED = 2;
   boolean mAdded;
   Fragment.AnimationInfo mAnimationInfo;
   Bundle mArguments;
   int mBackStackNesting;
   boolean mBeingSaved;
   private boolean mCalled;
   FragmentManager mChildFragmentManager;
   ViewGroup mContainer;
   int mContainerId;
   private int mContentLayoutId;
   ViewModelProvider.Factory mDefaultFactory;
   boolean mDeferStart;
   boolean mDetached;
   int mFragmentId;
   FragmentManager mFragmentManager;
   boolean mFromLayout;
   boolean mHasMenu;
   boolean mHidden;
   boolean mHiddenChanged;
   FragmentHostCallback<?> mHost;
   boolean mInLayout;
   boolean mIsCreated;
   private Boolean mIsPrimaryNavigationFragment;
   LayoutInflater mLayoutInflater;
   LifecycleRegistry mLifecycleRegistry;
   Lifecycle.State mMaxState;
   boolean mMenuVisible;
   private final AtomicInteger mNextLocalRequestCode;
   private final ArrayList<Fragment.OnPreAttachedListener> mOnPreAttachedListeners;
   Fragment mParentFragment;
   boolean mPerformedCreateView;
   Runnable mPostponedDurationRunnable;
   public String mPreviousWho;
   boolean mRemoving;
   boolean mRestored;
   boolean mRetainInstance;
   boolean mRetainInstanceChangedWhileDetached;
   Bundle mSavedFragmentState;
   SavedStateRegistryController mSavedStateRegistryController;
   Boolean mSavedUserVisibleHint;
   Bundle mSavedViewRegistryState;
   SparseArray<Parcelable> mSavedViewState;
   int mState = -1;
   String mTag;
   Fragment mTarget;
   int mTargetRequestCode;
   String mTargetWho;
   boolean mUserVisibleHint;
   View mView;
   FragmentViewLifecycleOwner mViewLifecycleOwner;
   MutableLiveData<LifecycleOwner> mViewLifecycleOwnerLiveData;
   String mWho = UUID.randomUUID().toString();

   public Fragment() {
      this.mTargetWho = null;
      this.mIsPrimaryNavigationFragment = null;
      this.mChildFragmentManager = new FragmentManagerImpl();
      this.mMenuVisible = true;
      this.mUserVisibleHint = true;
      this.mPostponedDurationRunnable = new Runnable(this) {
         final Fragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.startPostponedEnterTransition();
         }
      };
      this.mMaxState = Lifecycle.State.RESUMED;
      this.mViewLifecycleOwnerLiveData = new MutableLiveData<>();
      this.mNextLocalRequestCode = new AtomicInteger();
      this.mOnPreAttachedListeners = new ArrayList<>();
      this.initLifecycle();
   }

   public Fragment(int var1) {
      this();
      this.mContentLayoutId = var1;
   }

   private Fragment.AnimationInfo ensureAnimationInfo() {
      if (this.mAnimationInfo == null) {
         this.mAnimationInfo = new Fragment.AnimationInfo();
      }

      return this.mAnimationInfo;
   }

   private int getMinimumMaxLifecycleState() {
      return this.mMaxState != Lifecycle.State.INITIALIZED && this.mParentFragment != null
         ? Math.min(this.mMaxState.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState())
         : this.mMaxState.ordinal();
   }

   private Fragment getTargetFragment(boolean var1) {
      if (var1) {
         FragmentStrictMode.onGetTargetFragmentUsage(this);
      }

      Fragment var2 = this.mTarget;
      if (var2 != null) {
         return var2;
      } else {
         FragmentManager var4 = this.mFragmentManager;
         if (var4 != null) {
            String var3 = this.mTargetWho;
            if (var3 != null) {
               return var4.findActiveFragment(var3);
            }
         }

         return null;
      }
   }

   private void initLifecycle() {
      this.mLifecycleRegistry = new LifecycleRegistry(this);
      this.mSavedStateRegistryController = SavedStateRegistryController.create(this);
      this.mDefaultFactory = null;
   }

   @Deprecated
   public static Fragment instantiate(Context var0, String var1) {
      return instantiate(var0, var1, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Deprecated
   public static Fragment instantiate(Context var0, String var1, Bundle var2) {
      java.lang.InstantiationException var22;
      label42: {
         label41: {
            label40: {
               label45: {
                  try {
                     var11 = FragmentFactory.loadFragmentClass(var0.getClassLoader(), var1).getConstructor().newInstance();
                  } catch (java.lang.InstantiationException var7) {
                     var22 = var7;
                     boolean var25 = false;
                     break label42;
                  } catch (IllegalAccessException var8) {
                     var21 = var8;
                     boolean var24 = false;
                     break label41;
                  } catch (NoSuchMethodException var9) {
                     var20 = var9;
                     boolean var23 = false;
                     break label40;
                  } catch (InvocationTargetException var10) {
                     var10000 = var10;
                     boolean var10001 = false;
                     break label45;
                  }

                  if (var2 == null) {
                     return var11;
                  }

                  try {
                     var2.setClassLoader(var11.getClass().getClassLoader());
                     var11.setArguments(var2);
                     return var11;
                  } catch (java.lang.InstantiationException var3) {
                     var22 = var3;
                     boolean var29 = false;
                     break label42;
                  } catch (IllegalAccessException var4) {
                     var21 = var4;
                     boolean var28 = false;
                     break label41;
                  } catch (NoSuchMethodException var5) {
                     var20 = var5;
                     boolean var27 = false;
                     break label40;
                  } catch (InvocationTargetException var6) {
                     var10000 = var6;
                     boolean var26 = false;
                  }
               }

               InvocationTargetException var12 = var10000;
               StringBuilder var16 = new StringBuilder();
               var16.append("Unable to instantiate fragment ");
               var16.append(var1);
               var16.append(": calling Fragment constructor caused an exception");
               throw new Fragment.InstantiationException(var16.toString(), var12);
            }

            NoSuchMethodException var13 = var20;
            StringBuilder var17 = new StringBuilder();
            var17.append("Unable to instantiate fragment ");
            var17.append(var1);
            var17.append(": could not find Fragment constructor");
            throw new Fragment.InstantiationException(var17.toString(), var13);
         }

         IllegalAccessException var18 = var21;
         StringBuilder var14 = new StringBuilder();
         var14.append("Unable to instantiate fragment ");
         var14.append(var1);
         var14.append(": make sure class name exists, is public, and has an empty constructor that is public");
         throw new Fragment.InstantiationException(var14.toString(), var18);
      }

      java.lang.InstantiationException var15 = var22;
      StringBuilder var19 = new StringBuilder();
      var19.append("Unable to instantiate fragment ");
      var19.append(var1);
      var19.append(": make sure class name exists, is public, and has an empty constructor that is public");
      throw new Fragment.InstantiationException(var19.toString(), var15);
   }

   private <I, O> ActivityResultLauncher<I> prepareCallInternal(
      ActivityResultContract<I, O> var1, Function<Void, ActivityResultRegistry> var2, ActivityResultCallback<O> var3
   ) {
      if (this.mState <= 1) {
         AtomicReference var4 = new AtomicReference();
         this.registerOnPreAttachListener(new Fragment.OnPreAttachedListener(this, var2, var4, var1, var3) {
            final Fragment this$0;
            final ActivityResultCallback val$callback;
            final ActivityResultContract val$contract;
            final AtomicReference val$ref;
            final Function val$registryProvider;

            {
               this.this$0 = var1;
               this.val$registryProvider = var2;
               this.val$ref = var3;
               this.val$contract = var4;
               this.val$callback = var5;
            }

            @Override
            void onPreAttached() {
               String var1 = this.this$0.generateActivityResultKey();
               ActivityResultRegistry var2 = (ActivityResultRegistry)this.val$registryProvider.apply(null);
               this.val$ref.set(var2.register(var1, this.this$0, this.val$contract, this.val$callback));
            }
         });
         return new ActivityResultLauncher<I>(this, var4, var1) {
            final Fragment this$0;
            final ActivityResultContract val$contract;
            final AtomicReference val$ref;

            {
               this.this$0 = var1;
               this.val$ref = var2;
               this.val$contract = var3;
            }

            @Override
            public ActivityResultContract<I, ?> getContract() {
               return this.val$contract;
            }

            @Override
            public void launch(I var1, ActivityOptionsCompat var2) {
               ActivityResultLauncher var3 = (ActivityResultLauncher)this.val$ref.get();
               if (var3 != null) {
                  var3.launch(var1, var2);
               } else {
                  throw new IllegalStateException("Operation cannot be started before fragment is in created state");
               }
            }

            @Override
            public void unregister() {
               ActivityResultLauncher var1 = (ActivityResultLauncher)this.val$ref.getAndSet(null);
               if (var1 != null) {
                  var1.unregister();
               }
            }
         };
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Fragment ");
         var5.append(this);
         var5.append(
            " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."
         );
         throw new IllegalStateException(var5.toString());
      }
   }

   private void registerOnPreAttachListener(Fragment.OnPreAttachedListener var1) {
      if (this.mState >= 0) {
         var1.onPreAttached();
      } else {
         this.mOnPreAttachedListeners.add(var1);
      }
   }

   private void restoreViewState() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("moveto RESTORE_VIEW_STATE: ");
         var1.append(this);
         Log.d("FragmentManager", var1.toString());
      }

      if (this.mView != null) {
         this.restoreViewState(this.mSavedFragmentState);
      }

      this.mSavedFragmentState = null;
   }

   void callStartTransitionListener(boolean var1) {
      Fragment.AnimationInfo var2 = this.mAnimationInfo;
      if (var2 != null) {
         var2.mEnterTransitionPostponed = false;
      }

      if (this.mView != null) {
         ViewGroup var3 = this.mContainer;
         if (var3 != null) {
            FragmentManager var4 = this.mFragmentManager;
            if (var4 != null) {
               SpecialEffectsController var5 = SpecialEffectsController.getOrCreateController(var3, var4);
               var5.markPostponedState();
               if (var1) {
                  this.mHost.getHandler().post(new Runnable(this, var5) {
                     final Fragment this$0;
                     final SpecialEffectsController val$controller;

                     {
                        this.this$0 = var1;
                        this.val$controller = var2;
                     }

                     @Override
                     public void run() {
                        this.val$controller.executePendingOperations();
                     }
                  });
               } else {
                  var5.executePendingOperations();
               }
            }
         }
      }
   }

   FragmentContainer createFragmentContainer() {
      return new FragmentContainer(this) {
         final Fragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public View onFindViewById(int var1) {
            if (this.this$0.mView != null) {
               return this.this$0.mView.findViewById(var1);
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Fragment ");
               var2.append(this.this$0);
               var2.append(" does not have a view");
               throw new IllegalStateException(var2.toString());
            }
         }

         @Override
         public boolean onHasView() {
            boolean var1;
            if (this.this$0.mView != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }
      };
   }

   public void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      var3.print(var1);
      var3.print("mFragmentId=#");
      var3.print(Integer.toHexString(this.mFragmentId));
      var3.print(" mContainerId=#");
      var3.print(Integer.toHexString(this.mContainerId));
      var3.print(" mTag=");
      var3.println(this.mTag);
      var3.print(var1);
      var3.print("mState=");
      var3.print(this.mState);
      var3.print(" mWho=");
      var3.print(this.mWho);
      var3.print(" mBackStackNesting=");
      var3.println(this.mBackStackNesting);
      var3.print(var1);
      var3.print("mAdded=");
      var3.print(this.mAdded);
      var3.print(" mRemoving=");
      var3.print(this.mRemoving);
      var3.print(" mFromLayout=");
      var3.print(this.mFromLayout);
      var3.print(" mInLayout=");
      var3.println(this.mInLayout);
      var3.print(var1);
      var3.print("mHidden=");
      var3.print(this.mHidden);
      var3.print(" mDetached=");
      var3.print(this.mDetached);
      var3.print(" mMenuVisible=");
      var3.print(this.mMenuVisible);
      var3.print(" mHasMenu=");
      var3.println(this.mHasMenu);
      var3.print(var1);
      var3.print("mRetainInstance=");
      var3.print(this.mRetainInstance);
      var3.print(" mUserVisibleHint=");
      var3.println(this.mUserVisibleHint);
      if (this.mFragmentManager != null) {
         var3.print(var1);
         var3.print("mFragmentManager=");
         var3.println(this.mFragmentManager);
      }

      if (this.mHost != null) {
         var3.print(var1);
         var3.print("mHost=");
         var3.println(this.mHost);
      }

      if (this.mParentFragment != null) {
         var3.print(var1);
         var3.print("mParentFragment=");
         var3.println(this.mParentFragment);
      }

      if (this.mArguments != null) {
         var3.print(var1);
         var3.print("mArguments=");
         var3.println(this.mArguments);
      }

      if (this.mSavedFragmentState != null) {
         var3.print(var1);
         var3.print("mSavedFragmentState=");
         var3.println(this.mSavedFragmentState);
      }

      if (this.mSavedViewState != null) {
         var3.print(var1);
         var3.print("mSavedViewState=");
         var3.println(this.mSavedViewState);
      }

      if (this.mSavedViewRegistryState != null) {
         var3.print(var1);
         var3.print("mSavedViewRegistryState=");
         var3.println(this.mSavedViewRegistryState);
      }

      Fragment var5 = this.getTargetFragment(false);
      if (var5 != null) {
         var3.print(var1);
         var3.print("mTarget=");
         var3.print(var5);
         var3.print(" mTargetRequestCode=");
         var3.println(this.mTargetRequestCode);
      }

      var3.print(var1);
      var3.print("mPopDirection=");
      var3.println(this.getPopDirection());
      if (this.getEnterAnim() != 0) {
         var3.print(var1);
         var3.print("getEnterAnim=");
         var3.println(this.getEnterAnim());
      }

      if (this.getExitAnim() != 0) {
         var3.print(var1);
         var3.print("getExitAnim=");
         var3.println(this.getExitAnim());
      }

      if (this.getPopEnterAnim() != 0) {
         var3.print(var1);
         var3.print("getPopEnterAnim=");
         var3.println(this.getPopEnterAnim());
      }

      if (this.getPopExitAnim() != 0) {
         var3.print(var1);
         var3.print("getPopExitAnim=");
         var3.println(this.getPopExitAnim());
      }

      if (this.mContainer != null) {
         var3.print(var1);
         var3.print("mContainer=");
         var3.println(this.mContainer);
      }

      if (this.mView != null) {
         var3.print(var1);
         var3.print("mView=");
         var3.println(this.mView);
      }

      if (this.getAnimatingAway() != null) {
         var3.print(var1);
         var3.print("mAnimatingAway=");
         var3.println(this.getAnimatingAway());
      }

      if (this.getContext() != null) {
         LoaderManager.getInstance(this).dump(var1, var2, var3, var4);
      }

      var3.print(var1);
      StringBuilder var7 = new StringBuilder();
      var7.append("Child ");
      var7.append(this.mChildFragmentManager);
      var7.append(":");
      var3.println(var7.toString());
      FragmentManager var8 = this.mChildFragmentManager;
      StringBuilder var6 = new StringBuilder();
      var6.append(var1);
      var6.append("  ");
      var8.dump(var6.toString(), var2, var3, var4);
   }

   @Override
   public final boolean equals(Object var1) {
      return super.equals(var1);
   }

   Fragment findFragmentByWho(String var1) {
      return var1.equals(this.mWho) ? this : this.mChildFragmentManager.findFragmentByWho(var1);
   }

   String generateActivityResultKey() {
      StringBuilder var1 = new StringBuilder();
      var1.append("fragment_");
      var1.append(this.mWho);
      var1.append("_rq#");
      var1.append(this.mNextLocalRequestCode.getAndIncrement());
      return var1.toString();
   }

   public final FragmentActivity getActivity() {
      FragmentHostCallback var1 = this.mHost;
      FragmentActivity var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = (FragmentActivity)var1.getActivity();
      }

      return var2;
   }

   public boolean getAllowEnterTransitionOverlap() {
      Fragment.AnimationInfo var2 = this.mAnimationInfo;
      boolean var1;
      if (var2 != null && var2.mAllowEnterTransitionOverlap != null) {
         var1 = this.mAnimationInfo.mAllowEnterTransitionOverlap;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean getAllowReturnTransitionOverlap() {
      Fragment.AnimationInfo var2 = this.mAnimationInfo;
      boolean var1;
      if (var2 != null && var2.mAllowReturnTransitionOverlap != null) {
         var1 = this.mAnimationInfo.mAllowReturnTransitionOverlap;
      } else {
         var1 = true;
      }

      return var1;
   }

   View getAnimatingAway() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mAnimatingAway;
   }

   public final Bundle getArguments() {
      return this.mArguments;
   }

   public final FragmentManager getChildFragmentManager() {
      if (this.mHost != null) {
         return this.mChildFragmentManager;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" has not been attached yet.");
         throw new IllegalStateException(var1.toString());
      }
   }

   public Context getContext() {
      FragmentHostCallback var1 = this.mHost;
      Context var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.getContext();
      }

      return var2;
   }

   @Override
   public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
      if (this.mFragmentManager == null) {
         throw new IllegalStateException("Can't access ViewModels from detached fragment");
      } else {
         if (this.mDefaultFactory == null) {
            Object var3 = null;
            Context var2 = this.requireContext().getApplicationContext();

            Application var1;
            while (true) {
               var1 = (Application)var3;
               if (!(var2 instanceof ContextWrapper)) {
                  break;
               }

               if (var2 instanceof Application) {
                  var1 = (Application)var2;
                  break;
               }

               var2 = ((ContextWrapper)var2).getBaseContext();
            }

            if (var1 == null && FragmentManager.isLoggingEnabled(3)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Could not find Application instance from Context ");
               var4.append(this.requireContext().getApplicationContext());
               var4.append(", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
               Log.d("FragmentManager", var4.toString());
            }

            this.mDefaultFactory = new SavedStateViewModelFactory(var1, this, this.getArguments());
         }

         return this.mDefaultFactory;
      }
   }

   int getEnterAnim() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? 0 : var1.mEnterAnim;
   }

   public Object getEnterTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mEnterTransition;
   }

   SharedElementCallback getEnterTransitionCallback() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mEnterTransitionCallback;
   }

   int getExitAnim() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? 0 : var1.mExitAnim;
   }

   public Object getExitTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mExitTransition;
   }

   SharedElementCallback getExitTransitionCallback() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mExitTransitionCallback;
   }

   View getFocusedView() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mFocusedView;
   }

   @Deprecated
   public final FragmentManager getFragmentManager() {
      return this.mFragmentManager;
   }

   public final Object getHost() {
      FragmentHostCallback var1 = this.mHost;
      Object var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.onGetHost();
      }

      return var2;
   }

   public final int getId() {
      return this.mFragmentId;
   }

   public final LayoutInflater getLayoutInflater() {
      LayoutInflater var2 = this.mLayoutInflater;
      LayoutInflater var1 = var2;
      if (var2 == null) {
         var1 = this.performGetLayoutInflater(null);
      }

      return var1;
   }

   @Deprecated
   public LayoutInflater getLayoutInflater(Bundle var1) {
      FragmentHostCallback var2 = this.mHost;
      if (var2 != null) {
         LayoutInflater var3 = var2.onGetLayoutInflater();
         LayoutInflaterCompat.setFactory2(var3, this.mChildFragmentManager.getLayoutInflaterFactory());
         return var3;
      } else {
         throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
      }
   }

   @Override
   public Lifecycle getLifecycle() {
      return this.mLifecycleRegistry;
   }

   @Deprecated
   public LoaderManager getLoaderManager() {
      return LoaderManager.getInstance(this);
   }

   int getNextTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? 0 : var1.mNextTransition;
   }

   public final Fragment getParentFragment() {
      return this.mParentFragment;
   }

   public final FragmentManager getParentFragmentManager() {
      FragmentManager var1 = this.mFragmentManager;
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" not associated with a fragment manager.");
         throw new IllegalStateException(var2.toString());
      }
   }

   boolean getPopDirection() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? false : var1.mIsPop;
   }

   int getPopEnterAnim() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? 0 : var1.mPopEnterAnim;
   }

   int getPopExitAnim() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? 0 : var1.mPopExitAnim;
   }

   float getPostOnViewCreatedAlpha() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? 1.0F : var1.mPostOnViewCreatedAlpha;
   }

   public Object getReenterTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      if (var1 == null) {
         return null;
      } else {
         if (var1.mReenterTransition == USE_DEFAULT_TRANSITION) {
            var1 = (Fragment.AnimationInfo)this.getExitTransition();
         } else {
            var1 = (Fragment.AnimationInfo)this.mAnimationInfo.mReenterTransition;
         }

         return var1;
      }
   }

   public final Resources getResources() {
      return this.requireContext().getResources();
   }

   @Deprecated
   public final boolean getRetainInstance() {
      FragmentStrictMode.onGetRetainInstanceUsage(this);
      return this.mRetainInstance;
   }

   public Object getReturnTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      if (var1 == null) {
         return null;
      } else {
         if (var1.mReturnTransition == USE_DEFAULT_TRANSITION) {
            var1 = (Fragment.AnimationInfo)this.getEnterTransition();
         } else {
            var1 = (Fragment.AnimationInfo)this.mAnimationInfo.mReturnTransition;
         }

         return var1;
      }
   }

   @Override
   public final SavedStateRegistry getSavedStateRegistry() {
      return this.mSavedStateRegistryController.getSavedStateRegistry();
   }

   public Object getSharedElementEnterTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? null : var1.mSharedElementEnterTransition;
   }

   public Object getSharedElementReturnTransition() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      if (var1 == null) {
         return null;
      } else {
         if (var1.mSharedElementReturnTransition == USE_DEFAULT_TRANSITION) {
            var1 = (Fragment.AnimationInfo)this.getSharedElementEnterTransition();
         } else {
            var1 = (Fragment.AnimationInfo)this.mAnimationInfo.mSharedElementReturnTransition;
         }

         return var1;
      }
   }

   ArrayList<String> getSharedElementSourceNames() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 != null && var1.mSharedElementSourceNames != null ? this.mAnimationInfo.mSharedElementSourceNames : new ArrayList<>();
   }

   ArrayList<String> getSharedElementTargetNames() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 != null && var1.mSharedElementTargetNames != null ? this.mAnimationInfo.mSharedElementTargetNames : new ArrayList<>();
   }

   public final String getString(int var1) {
      return this.getResources().getString(var1);
   }

   public final String getString(int var1, Object... var2) {
      return this.getResources().getString(var1, var2);
   }

   public final String getTag() {
      return this.mTag;
   }

   @Deprecated
   public final Fragment getTargetFragment() {
      return this.getTargetFragment(true);
   }

   @Deprecated
   public final int getTargetRequestCode() {
      FragmentStrictMode.onGetTargetFragmentRequestCodeUsage(this);
      return this.mTargetRequestCode;
   }

   public final CharSequence getText(int var1) {
      return this.getResources().getText(var1);
   }

   @Deprecated
   public boolean getUserVisibleHint() {
      return this.mUserVisibleHint;
   }

   public View getView() {
      return this.mView;
   }

   public LifecycleOwner getViewLifecycleOwner() {
      FragmentViewLifecycleOwner var1 = this.mViewLifecycleOwner;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException(
            "Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()"
         );
      }
   }

   public LiveData<LifecycleOwner> getViewLifecycleOwnerLiveData() {
      return this.mViewLifecycleOwnerLiveData;
   }

   @Override
   public ViewModelStore getViewModelStore() {
      if (this.mFragmentManager != null) {
         if (this.getMinimumMaxLifecycleState() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.mFragmentManager.getViewModelStore(this);
         } else {
            throw new IllegalStateException(
               "Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported"
            );
         }
      } else {
         throw new IllegalStateException("Can't access ViewModels from detached fragment");
      }
   }

   public final boolean hasOptionsMenu() {
      return this.mHasMenu;
   }

   @Override
   public final int hashCode() {
      return super.hashCode();
   }

   void initState() {
      this.initLifecycle();
      this.mPreviousWho = this.mWho;
      this.mWho = UUID.randomUUID().toString();
      this.mAdded = false;
      this.mRemoving = false;
      this.mFromLayout = false;
      this.mInLayout = false;
      this.mRestored = false;
      this.mBackStackNesting = 0;
      this.mFragmentManager = null;
      this.mChildFragmentManager = new FragmentManagerImpl();
      this.mHost = null;
      this.mFragmentId = 0;
      this.mContainerId = 0;
      this.mTag = null;
      this.mHidden = false;
      this.mDetached = false;
   }

   public final boolean isAdded() {
      boolean var1;
      if (this.mHost != null && this.mAdded) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isDetached() {
      return this.mDetached;
   }

   public final boolean isHidden() {
      if (!this.mHidden) {
         FragmentManager var2 = this.mFragmentManager;
         if (var2 == null || !var2.isParentHidden(this.mParentFragment)) {
            return false;
         }
      }

      return true;
   }

   final boolean isInBackStack() {
      boolean var1;
      if (this.mBackStackNesting > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isInLayout() {
      return this.mInLayout;
   }

   public final boolean isMenuVisible() {
      if (this.mMenuVisible) {
         FragmentManager var2 = this.mFragmentManager;
         if (var2 == null || var2.isParentMenuVisible(this.mParentFragment)) {
            return true;
         }
      }

      return false;
   }

   boolean isPostponed() {
      Fragment.AnimationInfo var1 = this.mAnimationInfo;
      return var1 == null ? false : var1.mEnterTransitionPostponed;
   }

   public final boolean isRemoving() {
      return this.mRemoving;
   }

   public final boolean isResumed() {
      boolean var1;
      if (this.mState >= 7) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isStateSaved() {
      FragmentManager var1 = this.mFragmentManager;
      return var1 == null ? false : var1.isStateSaved();
   }

   public final boolean isVisible() {
      if (this.isAdded() && !this.isHidden()) {
         View var2 = this.mView;
         if (var2 != null && var2.getWindowToken() != null && this.mView.getVisibility() == 0) {
            return true;
         }
      }

      return false;
   }

   void noteStateNotSaved() {
      this.mChildFragmentManager.noteStateNotSaved();
   }

   @Deprecated
   public void onActivityCreated(Bundle var1) {
      this.mCalled = true;
   }

   @Deprecated
   public void onActivityResult(int var1, int var2, Intent var3) {
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Fragment ");
         var4.append(this);
         var4.append(" received the following in onActivityResult(): requestCode: ");
         var4.append(var1);
         var4.append(" resultCode: ");
         var4.append(var2);
         var4.append(" data: ");
         var4.append(var3);
         Log.v("FragmentManager", var4.toString());
      }
   }

   @Deprecated
   public void onAttach(Activity var1) {
      this.mCalled = true;
   }

   public void onAttach(Context var1) {
      this.mCalled = true;
      FragmentHostCallback var2 = this.mHost;
      Activity var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.getActivity();
      }

      if (var3 != null) {
         this.mCalled = false;
         this.onAttach(var3);
      }
   }

   @Deprecated
   public void onAttachFragment(Fragment var1) {
   }

   public void onConfigurationChanged(Configuration var1) {
      this.mCalled = true;
   }

   public boolean onContextItemSelected(MenuItem var1) {
      return false;
   }

   public void onCreate(Bundle var1) {
      this.mCalled = true;
      this.restoreChildFragmentState(var1);
      if (!this.mChildFragmentManager.isStateAtLeast(1)) {
         this.mChildFragmentManager.dispatchCreate();
      }
   }

   public Animation onCreateAnimation(int var1, boolean var2, int var3) {
      return null;
   }

   public Animator onCreateAnimator(int var1, boolean var2, int var3) {
      return null;
   }

   public void onCreateContextMenu(ContextMenu var1, View var2, ContextMenuInfo var3) {
      this.requireActivity().onCreateContextMenu(var1, var2, var3);
   }

   public void onCreateOptionsMenu(Menu var1, MenuInflater var2) {
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      int var4 = this.mContentLayoutId;
      return var4 != 0 ? var1.inflate(var4, var2, false) : null;
   }

   public void onDestroy() {
      this.mCalled = true;
   }

   public void onDestroyOptionsMenu() {
   }

   public void onDestroyView() {
      this.mCalled = true;
   }

   public void onDetach() {
      this.mCalled = true;
   }

   public LayoutInflater onGetLayoutInflater(Bundle var1) {
      return this.getLayoutInflater(var1);
   }

   public void onHiddenChanged(boolean var1) {
   }

   @Deprecated
   public void onInflate(Activity var1, AttributeSet var2, Bundle var3) {
      this.mCalled = true;
   }

   public void onInflate(Context var1, AttributeSet var2, Bundle var3) {
      this.mCalled = true;
      FragmentHostCallback var4 = this.mHost;
      Activity var5;
      if (var4 == null) {
         var5 = null;
      } else {
         var5 = var4.getActivity();
      }

      if (var5 != null) {
         this.mCalled = false;
         this.onInflate(var5, var2, var3);
      }
   }

   public void onLowMemory() {
      this.mCalled = true;
   }

   public void onMultiWindowModeChanged(boolean var1) {
   }

   public boolean onOptionsItemSelected(MenuItem var1) {
      return false;
   }

   public void onOptionsMenuClosed(Menu var1) {
   }

   public void onPause() {
      this.mCalled = true;
   }

   public void onPictureInPictureModeChanged(boolean var1) {
   }

   public void onPrepareOptionsMenu(Menu var1) {
   }

   public void onPrimaryNavigationFragmentChanged(boolean var1) {
   }

   @Deprecated
   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
   }

   public void onResume() {
      this.mCalled = true;
   }

   public void onSaveInstanceState(Bundle var1) {
   }

   public void onStart() {
      this.mCalled = true;
   }

   public void onStop() {
      this.mCalled = true;
   }

   public void onViewCreated(View var1, Bundle var2) {
   }

   public void onViewStateRestored(Bundle var1) {
      this.mCalled = true;
   }

   void performActivityCreated(Bundle var1) {
      this.mChildFragmentManager.noteStateNotSaved();
      this.mState = 3;
      this.mCalled = false;
      this.onActivityCreated(var1);
      if (this.mCalled) {
         this.restoreViewState();
         this.mChildFragmentManager.dispatchActivityCreated();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" did not call through to super.onActivityCreated()");
         throw new SuperNotCalledException(var2.toString());
      }
   }

   void performAttach() {
      Iterator var1 = this.mOnPreAttachedListeners.iterator();

      while (var1.hasNext()) {
         ((Fragment.OnPreAttachedListener)var1.next()).onPreAttached();
      }

      this.mOnPreAttachedListeners.clear();
      this.mChildFragmentManager.attachController(this.mHost, this.createFragmentContainer(), this);
      this.mState = 0;
      this.mCalled = false;
      this.onAttach(this.mHost.getContext());
      if (this.mCalled) {
         this.mFragmentManager.dispatchOnAttachFragment(this);
         this.mChildFragmentManager.dispatchAttach();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" did not call through to super.onAttach()");
         throw new SuperNotCalledException(var2.toString());
      }
   }

   void performConfigurationChanged(Configuration var1) {
      this.onConfigurationChanged(var1);
      this.mChildFragmentManager.dispatchConfigurationChanged(var1);
   }

   boolean performContextItemSelected(MenuItem var1) {
      if (!this.mHidden) {
         return this.onContextItemSelected(var1) ? true : this.mChildFragmentManager.dispatchContextItemSelected(var1);
      } else {
         return false;
      }
   }

   void performCreate(Bundle var1) {
      this.mChildFragmentManager.noteStateNotSaved();
      this.mState = 1;
      this.mCalled = false;
      if (VERSION.SDK_INT >= 19) {
         this.mLifecycleRegistry.addObserver(new LifecycleEventObserver(this) {
            final Fragment this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
               if (var2 == Lifecycle.Event.ON_STOP && this.this$0.mView != null) {
                  Fragment.Api19Impl.cancelPendingInputEvents(this.this$0.mView);
               }
            }
         });
      }

      this.mSavedStateRegistryController.performRestore(var1);
      this.onCreate(var1);
      this.mIsCreated = true;
      if (this.mCalled) {
         this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" did not call through to super.onCreate()");
         throw new SuperNotCalledException(var2.toString());
      }
   }

   boolean performCreateOptionsMenu(Menu var1, MenuInflater var2) {
      boolean var6 = this.mHidden;
      boolean var5 = false;
      boolean var4 = false;
      if (!var6) {
         boolean var3 = var4;
         if (this.mHasMenu) {
            var3 = var4;
            if (this.mMenuVisible) {
               var3 = true;
               this.onCreateOptionsMenu(var1, var2);
            }
         }

         var5 = var3 | this.mChildFragmentManager.dispatchCreateOptionsMenu(var1, var2);
      }

      return var5;
   }

   void performCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      this.mChildFragmentManager.noteStateNotSaved();
      this.mPerformedCreateView = true;
      this.mViewLifecycleOwner = new FragmentViewLifecycleOwner(this, this.getViewModelStore());
      View var4 = this.onCreateView(var1, var2, var3);
      this.mView = var4;
      if (var4 != null) {
         this.mViewLifecycleOwner.initialize();
         ViewTreeLifecycleOwner.set(this.mView, this.mViewLifecycleOwner);
         ViewTreeViewModelStoreOwner.set(this.mView, this.mViewLifecycleOwner);
         ViewTreeSavedStateRegistryOwner.set(this.mView, this.mViewLifecycleOwner);
         this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
      } else {
         if (this.mViewLifecycleOwner.isInitialized()) {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
         }

         this.mViewLifecycleOwner = null;
      }
   }

   void performDestroy() {
      this.mChildFragmentManager.dispatchDestroy();
      this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
      this.mState = 0;
      this.mCalled = false;
      this.mIsCreated = false;
      this.onDestroy();
      if (!this.mCalled) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onDestroy()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   void performDestroyView() {
      this.mChildFragmentManager.dispatchDestroyView();
      if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
         this.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
      }

      this.mState = 1;
      this.mCalled = false;
      this.onDestroyView();
      if (this.mCalled) {
         LoaderManager.getInstance(this).markForRedelivery();
         this.mPerformedCreateView = false;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onDestroyView()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   void performDetach() {
      this.mState = -1;
      this.mCalled = false;
      this.onDetach();
      this.mLayoutInflater = null;
      if (this.mCalled) {
         if (!this.mChildFragmentManager.isDestroyed()) {
            this.mChildFragmentManager.dispatchDestroy();
            this.mChildFragmentManager = new FragmentManagerImpl();
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onDetach()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   LayoutInflater performGetLayoutInflater(Bundle var1) {
      LayoutInflater var2 = this.onGetLayoutInflater(var1);
      this.mLayoutInflater = var2;
      return var2;
   }

   void performLowMemory() {
      this.onLowMemory();
      this.mChildFragmentManager.dispatchLowMemory();
   }

   void performMultiWindowModeChanged(boolean var1) {
      this.onMultiWindowModeChanged(var1);
      this.mChildFragmentManager.dispatchMultiWindowModeChanged(var1);
   }

   boolean performOptionsItemSelected(MenuItem var1) {
      if (!this.mHidden) {
         return this.mHasMenu && this.mMenuVisible && this.onOptionsItemSelected(var1) ? true : this.mChildFragmentManager.dispatchOptionsItemSelected(var1);
      } else {
         return false;
      }
   }

   void performOptionsMenuClosed(Menu var1) {
      if (!this.mHidden) {
         if (this.mHasMenu && this.mMenuVisible) {
            this.onOptionsMenuClosed(var1);
         }

         this.mChildFragmentManager.dispatchOptionsMenuClosed(var1);
      }
   }

   void performPause() {
      this.mChildFragmentManager.dispatchPause();
      if (this.mView != null) {
         this.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
      }

      this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
      this.mState = 6;
      this.mCalled = false;
      this.onPause();
      if (!this.mCalled) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onPause()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   void performPictureInPictureModeChanged(boolean var1) {
      this.onPictureInPictureModeChanged(var1);
      this.mChildFragmentManager.dispatchPictureInPictureModeChanged(var1);
   }

   boolean performPrepareOptionsMenu(Menu var1) {
      boolean var5 = this.mHidden;
      boolean var4 = false;
      boolean var3 = false;
      if (!var5) {
         boolean var2 = var3;
         if (this.mHasMenu) {
            var2 = var3;
            if (this.mMenuVisible) {
               var2 = true;
               this.onPrepareOptionsMenu(var1);
            }
         }

         var4 = var2 | this.mChildFragmentManager.dispatchPrepareOptionsMenu(var1);
      }

      return var4;
   }

   void performPrimaryNavigationFragmentChanged() {
      boolean var1 = this.mFragmentManager.isPrimaryNavigation(this);
      Boolean var2 = this.mIsPrimaryNavigationFragment;
      if (var2 == null || var2 != var1) {
         this.mIsPrimaryNavigationFragment = var1;
         this.onPrimaryNavigationFragmentChanged(var1);
         this.mChildFragmentManager.dispatchPrimaryNavigationFragmentChanged();
      }
   }

   void performResume() {
      this.mChildFragmentManager.noteStateNotSaved();
      this.mChildFragmentManager.execPendingActions(true);
      this.mState = 7;
      this.mCalled = false;
      this.onResume();
      if (this.mCalled) {
         this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
         if (this.mView != null) {
            this.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
         }

         this.mChildFragmentManager.dispatchResume();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onResume()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   void performSaveInstanceState(Bundle var1) {
      this.onSaveInstanceState(var1);
      this.mSavedStateRegistryController.performSave(var1);
      Parcelable var2 = this.mChildFragmentManager.saveAllStateInternal();
      if (var2 != null) {
         var1.putParcelable("android:support:fragments", var2);
      }
   }

   void performStart() {
      this.mChildFragmentManager.noteStateNotSaved();
      this.mChildFragmentManager.execPendingActions(true);
      this.mState = 5;
      this.mCalled = false;
      this.onStart();
      if (this.mCalled) {
         this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
         if (this.mView != null) {
            this.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_START);
         }

         this.mChildFragmentManager.dispatchStart();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onStart()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   void performStop() {
      this.mChildFragmentManager.dispatchStop();
      if (this.mView != null) {
         this.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
      }

      this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
      this.mState = 4;
      this.mCalled = false;
      this.onStop();
      if (!this.mCalled) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" did not call through to super.onStop()");
         throw new SuperNotCalledException(var1.toString());
      }
   }

   void performViewCreated() {
      this.onViewCreated(this.mView, this.mSavedFragmentState);
      this.mChildFragmentManager.dispatchViewCreated();
   }

   public void postponeEnterTransition() {
      this.ensureAnimationInfo().mEnterTransitionPostponed = true;
   }

   public final void postponeEnterTransition(long var1, TimeUnit var3) {
      this.ensureAnimationInfo().mEnterTransitionPostponed = true;
      FragmentManager var4 = this.mFragmentManager;
      Handler var5;
      if (var4 != null) {
         var5 = var4.getHost().getHandler();
      } else {
         var5 = new Handler(Looper.getMainLooper());
      }

      var5.removeCallbacks(this.mPostponedDurationRunnable);
      var5.postDelayed(this.mPostponedDurationRunnable, var3.toMillis(var1));
   }

   @Override
   public final <I, O> ActivityResultLauncher<I> registerForActivityResult(ActivityResultContract<I, O> var1, ActivityResultCallback<O> var2) {
      return this.prepareCallInternal(
         var1,
         new Function<Void, ActivityResultRegistry>(this) {
            final Fragment this$0;

            {
               this.this$0 = var1;
            }

            public ActivityResultRegistry apply(Void var1) {
               return this.this$0.mHost instanceof ActivityResultRegistryOwner
                  ? ((ActivityResultRegistryOwner)this.this$0.mHost).getActivityResultRegistry()
                  : this.this$0.requireActivity().getActivityResultRegistry();
            }
         },
         var2
      );
   }

   @Override
   public final <I, O> ActivityResultLauncher<I> registerForActivityResult(
      ActivityResultContract<I, O> var1, ActivityResultRegistry var2, ActivityResultCallback<O> var3
   ) {
      return this.prepareCallInternal(var1, new Function<Void, ActivityResultRegistry>(this, var2) {
         final Fragment this$0;
         final ActivityResultRegistry val$registry;

         {
            this.this$0 = var1;
            this.val$registry = var2;
         }

         public ActivityResultRegistry apply(Void var1) {
            return this.val$registry;
         }
      }, var3);
   }

   public void registerForContextMenu(View var1) {
      var1.setOnCreateContextMenuListener(this);
   }

   @Deprecated
   public final void requestPermissions(String[] var1, int var2) {
      if (this.mHost != null) {
         this.getParentFragmentManager().launchRequestPermissions(this, var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Fragment ");
         var3.append(this);
         var3.append(" not attached to Activity");
         throw new IllegalStateException(var3.toString());
      }
   }

   public final FragmentActivity requireActivity() {
      FragmentActivity var1 = this.getActivity();
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" not attached to an activity.");
         throw new IllegalStateException(var2.toString());
      }
   }

   public final Bundle requireArguments() {
      Bundle var1 = this.getArguments();
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" does not have any arguments.");
         throw new IllegalStateException(var2.toString());
      }
   }

   public final Context requireContext() {
      Context var1 = this.getContext();
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" not attached to a context.");
         throw new IllegalStateException(var2.toString());
      }
   }

   @Deprecated
   public final FragmentManager requireFragmentManager() {
      return this.getParentFragmentManager();
   }

   public final Object requireHost() {
      StringBuilder var1 = (StringBuilder)this.getHost();
      if (var1 != null) {
         return var1;
      } else {
         var1 = new StringBuilder();
         var1.append("Fragment ");
         var1.append(this);
         var1.append(" not attached to a host.");
         throw new IllegalStateException(var1.toString());
      }
   }

   public final Fragment requireParentFragment() {
      Fragment var1 = this.getParentFragment();
      if (var1 == null) {
         if (this.getContext() == null) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Fragment ");
            var3.append(this);
            var3.append(" is not attached to any Fragment or host");
            throw new IllegalStateException(var3.toString());
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Fragment ");
            var2.append(this);
            var2.append(" is not a child Fragment, it is directly attached to ");
            var2.append(this.getContext());
            throw new IllegalStateException(var2.toString());
         }
      } else {
         return var1;
      }
   }

   public final View requireView() {
      View var1 = this.getView();
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(this);
         var2.append(" did not return a View from onCreateView() or this was called before onCreateView().");
         throw new IllegalStateException(var2.toString());
      }
   }

   void restoreChildFragmentState(Bundle var1) {
      if (var1 != null) {
         Parcelable var2 = var1.getParcelable("android:support:fragments");
         if (var2 != null) {
            this.mChildFragmentManager.restoreSaveStateInternal(var2);
            this.mChildFragmentManager.dispatchCreate();
         }
      }
   }

   final void restoreViewState(Bundle var1) {
      SparseArray var2 = this.mSavedViewState;
      if (var2 != null) {
         this.mView.restoreHierarchyState(var2);
         this.mSavedViewState = null;
      }

      if (this.mView != null) {
         this.mViewLifecycleOwner.performRestore(this.mSavedViewRegistryState);
         this.mSavedViewRegistryState = null;
      }

      this.mCalled = false;
      this.onViewStateRestored(var1);
      if (this.mCalled) {
         if (this.mView != null) {
            this.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Fragment ");
         var3.append(this);
         var3.append(" did not call through to super.onViewStateRestored()");
         throw new SuperNotCalledException(var3.toString());
      }
   }

   public void setAllowEnterTransitionOverlap(boolean var1) {
      this.ensureAnimationInfo().mAllowEnterTransitionOverlap = var1;
   }

   public void setAllowReturnTransitionOverlap(boolean var1) {
      this.ensureAnimationInfo().mAllowReturnTransitionOverlap = var1;
   }

   void setAnimations(int var1, int var2, int var3, int var4) {
      if (this.mAnimationInfo != null || var1 != 0 || var2 != 0 || var3 != 0 || var4 != 0) {
         this.ensureAnimationInfo().mEnterAnim = var1;
         this.ensureAnimationInfo().mExitAnim = var2;
         this.ensureAnimationInfo().mPopEnterAnim = var3;
         this.ensureAnimationInfo().mPopExitAnim = var4;
      }
   }

   public void setArguments(Bundle var1) {
      if (this.mFragmentManager != null && this.isStateSaved()) {
         throw new IllegalStateException("Fragment already added and state has been saved");
      } else {
         this.mArguments = var1;
      }
   }

   public void setEnterSharedElementCallback(SharedElementCallback var1) {
      this.ensureAnimationInfo().mEnterTransitionCallback = var1;
   }

   public void setEnterTransition(Object var1) {
      this.ensureAnimationInfo().mEnterTransition = var1;
   }

   public void setExitSharedElementCallback(SharedElementCallback var1) {
      this.ensureAnimationInfo().mExitTransitionCallback = var1;
   }

   public void setExitTransition(Object var1) {
      this.ensureAnimationInfo().mExitTransition = var1;
   }

   void setFocusedView(View var1) {
      this.ensureAnimationInfo().mFocusedView = var1;
   }

   public void setHasOptionsMenu(boolean var1) {
      if (this.mHasMenu != var1) {
         this.mHasMenu = var1;
         if (this.isAdded() && !this.isHidden()) {
            this.mHost.onSupportInvalidateOptionsMenu();
         }
      }
   }

   public void setInitialSavedState(Fragment.SavedState var1) {
      if (this.mFragmentManager != null) {
         throw new IllegalStateException("Fragment already added");
      } else {
         Bundle var2;
         if (var1 != null && var1.mState != null) {
            var2 = var1.mState;
         } else {
            var2 = null;
         }

         this.mSavedFragmentState = var2;
      }
   }

   public void setMenuVisibility(boolean var1) {
      if (this.mMenuVisible != var1) {
         this.mMenuVisible = var1;
         if (this.mHasMenu && this.isAdded() && !this.isHidden()) {
            this.mHost.onSupportInvalidateOptionsMenu();
         }
      }
   }

   void setNextTransition(int var1) {
      if (this.mAnimationInfo != null || var1 != 0) {
         this.ensureAnimationInfo();
         this.mAnimationInfo.mNextTransition = var1;
      }
   }

   void setPopDirection(boolean var1) {
      if (this.mAnimationInfo != null) {
         this.ensureAnimationInfo().mIsPop = var1;
      }
   }

   void setPostOnViewCreatedAlpha(float var1) {
      this.ensureAnimationInfo().mPostOnViewCreatedAlpha = var1;
   }

   public void setReenterTransition(Object var1) {
      this.ensureAnimationInfo().mReenterTransition = var1;
   }

   @Deprecated
   public void setRetainInstance(boolean var1) {
      FragmentStrictMode.onSetRetainInstanceUsage(this);
      this.mRetainInstance = var1;
      FragmentManager var2 = this.mFragmentManager;
      if (var2 != null) {
         if (var1) {
            var2.addRetainedFragment(this);
         } else {
            var2.removeRetainedFragment(this);
         }
      } else {
         this.mRetainInstanceChangedWhileDetached = true;
      }
   }

   public void setReturnTransition(Object var1) {
      this.ensureAnimationInfo().mReturnTransition = var1;
   }

   public void setSharedElementEnterTransition(Object var1) {
      this.ensureAnimationInfo().mSharedElementEnterTransition = var1;
   }

   void setSharedElementNames(ArrayList<String> var1, ArrayList<String> var2) {
      this.ensureAnimationInfo();
      this.mAnimationInfo.mSharedElementSourceNames = var1;
      this.mAnimationInfo.mSharedElementTargetNames = var2;
   }

   public void setSharedElementReturnTransition(Object var1) {
      this.ensureAnimationInfo().mSharedElementReturnTransition = var1;
   }

   @Deprecated
   public void setTargetFragment(Fragment var1, int var2) {
      if (var1 != null) {
         FragmentStrictMode.onSetTargetFragmentUsage(this, var1, var2);
      }

      FragmentManager var4 = this.mFragmentManager;
      FragmentManager var3;
      if (var1 != null) {
         var3 = var1.mFragmentManager;
      } else {
         var3 = null;
      }

      if (var4 != null && var3 != null && var4 != var3) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Fragment ");
         var7.append(var1);
         var7.append(" must share the same FragmentManager to be set as a target fragment");
         throw new IllegalArgumentException(var7.toString());
      } else {
         for (Fragment var5 = var1; var5 != null; var5 = var5.getTargetFragment(false)) {
            if (var5.equals(this)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Setting ");
               var6.append(var1);
               var6.append(" as the target of ");
               var6.append(this);
               var6.append(" would create a target cycle");
               throw new IllegalArgumentException(var6.toString());
            }
         }

         if (var1 == null) {
            this.mTargetWho = null;
            this.mTarget = null;
         } else if (this.mFragmentManager != null && var1.mFragmentManager != null) {
            this.mTargetWho = var1.mWho;
            this.mTarget = null;
         } else {
            this.mTargetWho = null;
            this.mTarget = var1;
         }

         this.mTargetRequestCode = var2;
      }
   }

   @Deprecated
   public void setUserVisibleHint(boolean var1) {
      FragmentStrictMode.onSetUserVisibleHint(this, var1);
      if (!this.mUserVisibleHint && var1 && this.mState < 5 && this.mFragmentManager != null && this.isAdded() && this.mIsCreated) {
         FragmentManager var3 = this.mFragmentManager;
         var3.performPendingDeferredStart(var3.createOrGetFragmentStateManager(this));
      }

      this.mUserVisibleHint = var1;
      boolean var2;
      if (this.mState < 5 && !var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mDeferStart = var2;
      if (this.mSavedFragmentState != null) {
         this.mSavedUserVisibleHint = var1;
      }
   }

   public boolean shouldShowRequestPermissionRationale(String var1) {
      FragmentHostCallback var2 = this.mHost;
      return var2 != null ? var2.onShouldShowRequestPermissionRationale(var1) : false;
   }

   public void startActivity(Intent var1) {
      this.startActivity(var1, null);
   }

   public void startActivity(Intent var1, Bundle var2) {
      FragmentHostCallback var3 = this.mHost;
      if (var3 != null) {
         var3.onStartActivityFromFragment(this, var1, -1, var2);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Fragment ");
         var4.append(this);
         var4.append(" not attached to Activity");
         throw new IllegalStateException(var4.toString());
      }
   }

   @Deprecated
   public void startActivityForResult(Intent var1, int var2) {
      this.startActivityForResult(var1, var2, null);
   }

   @Deprecated
   public void startActivityForResult(Intent var1, int var2, Bundle var3) {
      if (this.mHost != null) {
         this.getParentFragmentManager().launchStartActivityForResult(this, var1, var2, var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Fragment ");
         var4.append(this);
         var4.append(" not attached to Activity");
         throw new IllegalStateException(var4.toString());
      }
   }

   @Deprecated
   public void startIntentSenderForResult(IntentSender var1, int var2, Intent var3, int var4, int var5, int var6, Bundle var7) throws SendIntentException {
      if (this.mHost != null) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Fragment ");
            var8.append(this);
            var8.append(" received the following in startIntentSenderForResult() requestCode: ");
            var8.append(var2);
            var8.append(" IntentSender: ");
            var8.append(var1);
            var8.append(" fillInIntent: ");
            var8.append(var3);
            var8.append(" options: ");
            var8.append(var7);
            Log.v("FragmentManager", var8.toString());
         }

         this.getParentFragmentManager().launchStartIntentSenderForResult(this, var1, var2, var3, var4, var5, var6, var7);
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Fragment ");
         var9.append(this);
         var9.append(" not attached to Activity");
         throw new IllegalStateException(var9.toString());
      }
   }

   public void startPostponedEnterTransition() {
      if (this.mAnimationInfo != null && this.ensureAnimationInfo().mEnterTransitionPostponed) {
         if (this.mHost == null) {
            this.ensureAnimationInfo().mEnterTransitionPostponed = false;
         } else if (Looper.myLooper() != this.mHost.getHandler().getLooper()) {
            this.mHost.getHandler().postAtFrontOfQueue(new Runnable(this) {
               final Fragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  this.this$0.callStartTransitionListener(false);
               }
            });
         } else {
            this.callStartTransitionListener(true);
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(128);
      var1.append(this.getClass().getSimpleName());
      var1.append("{");
      var1.append(Integer.toHexString(System.identityHashCode(this)));
      var1.append("}");
      var1.append(" (");
      var1.append(this.mWho);
      if (this.mFragmentId != 0) {
         var1.append(" id=0x");
         var1.append(Integer.toHexString(this.mFragmentId));
      }

      if (this.mTag != null) {
         var1.append(" tag=");
         var1.append(this.mTag);
      }

      var1.append(")");
      return var1.toString();
   }

   public void unregisterForContextMenu(View var1) {
      var1.setOnCreateContextMenuListener(null);
   }

   static class AnimationInfo {
      Boolean mAllowEnterTransitionOverlap;
      Boolean mAllowReturnTransitionOverlap;
      View mAnimatingAway;
      int mEnterAnim;
      Object mEnterTransition = null;
      SharedElementCallback mEnterTransitionCallback;
      boolean mEnterTransitionPostponed;
      int mExitAnim;
      Object mExitTransition;
      SharedElementCallback mExitTransitionCallback;
      View mFocusedView;
      boolean mIsPop;
      int mNextTransition;
      int mPopEnterAnim;
      int mPopExitAnim;
      float mPostOnViewCreatedAlpha;
      Object mReenterTransition;
      Object mReturnTransition = Fragment.USE_DEFAULT_TRANSITION;
      Object mSharedElementEnterTransition;
      Object mSharedElementReturnTransition;
      ArrayList<String> mSharedElementSourceNames;
      ArrayList<String> mSharedElementTargetNames;

      AnimationInfo() {
         this.mExitTransition = null;
         this.mReenterTransition = Fragment.USE_DEFAULT_TRANSITION;
         this.mSharedElementEnterTransition = null;
         this.mSharedElementReturnTransition = Fragment.USE_DEFAULT_TRANSITION;
         this.mEnterTransitionCallback = null;
         this.mExitTransitionCallback = null;
         this.mPostOnViewCreatedAlpha = 1.0F;
         this.mFocusedView = null;
      }
   }

   static class Api19Impl {
      private Api19Impl() {
      }

      static void cancelPendingInputEvents(View var0) {
         var0.cancelPendingInputEvents();
      }
   }

   public static class InstantiationException extends RuntimeException {
      public InstantiationException(String var1, Exception var2) {
         super(var1, var2);
      }
   }

   private abstract static class OnPreAttachedListener {
      private OnPreAttachedListener() {
      }

      abstract void onPreAttached();
   }

   public static class SavedState implements Parcelable {
      public static final Creator<Fragment.SavedState> CREATOR = new ClassLoaderCreator<Fragment.SavedState>() {
         public Fragment.SavedState createFromParcel(Parcel var1) {
            return new Fragment.SavedState(var1, null);
         }

         public Fragment.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new Fragment.SavedState(var1, var2);
         }

         public Fragment.SavedState[] newArray(int var1) {
            return new Fragment.SavedState[var1];
         }
      };
      final Bundle mState;

      SavedState(Bundle var1) {
         this.mState = var1;
      }

      SavedState(Parcel var1, ClassLoader var2) {
         Bundle var3 = var1.readBundle();
         this.mState = var3;
         if (var2 != null && var3 != null) {
            var3.setClassLoader(var2);
         }
      }

      public int describeContents() {
         return 0;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeBundle(this.mState);
      }
   }
}
