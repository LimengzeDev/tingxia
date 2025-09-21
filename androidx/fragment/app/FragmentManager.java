package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.IntentSender.SendIntentException;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.LayoutInflater.Factory2;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class FragmentManager implements FragmentResultOwner {
   private static boolean DEBUG;
   private static final String EXTRA_CREATED_FILLIN_INTENT = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
   public static final int POP_BACK_STACK_INCLUSIVE = 1;
   static final String SAVED_STATE_TAG = "android:support:fragments";
   public static final String TAG = "FragmentManager";
   ArrayList<BackStackRecord> mBackStack;
   private ArrayList<FragmentManager.OnBackStackChangedListener> mBackStackChangeListeners;
   private final AtomicInteger mBackStackIndex;
   private final Map<String, BackStackState> mBackStackStates;
   private FragmentContainer mContainer;
   private ArrayList<Fragment> mCreatedMenus;
   int mCurState;
   private SpecialEffectsControllerFactory mDefaultSpecialEffectsControllerFactory;
   private boolean mDestroyed;
   private Runnable mExecCommit;
   private boolean mExecutingActions;
   private FragmentFactory mFragmentFactory;
   private final FragmentStore mFragmentStore;
   private boolean mHavePendingDeferredStart;
   private FragmentHostCallback<?> mHost;
   private FragmentFactory mHostFragmentFactory;
   ArrayDeque<FragmentManager.LaunchedFragmentInfo> mLaunchedFragments;
   private final FragmentLayoutInflaterFactory mLayoutInflaterFactory;
   private final FragmentLifecycleCallbacksDispatcher mLifecycleCallbacksDispatcher;
   private boolean mNeedMenuInvalidate;
   private FragmentManagerViewModel mNonConfig;
   private final CopyOnWriteArrayList<FragmentOnAttachListener> mOnAttachListeners;
   private final OnBackPressedCallback mOnBackPressedCallback;
   private OnBackPressedDispatcher mOnBackPressedDispatcher;
   private Fragment mParent;
   private final ArrayList<FragmentManager.OpGenerator> mPendingActions = new ArrayList<>();
   Fragment mPrimaryNav;
   private ActivityResultLauncher<String[]> mRequestPermissions;
   private final Map<String, FragmentManager.LifecycleAwareResultListener> mResultListeners;
   private final Map<String, Bundle> mResults;
   private SpecialEffectsControllerFactory mSpecialEffectsControllerFactory;
   private ActivityResultLauncher<Intent> mStartActivityForResult;
   private ActivityResultLauncher<IntentSenderRequest> mStartIntentSenderForResult;
   private boolean mStateSaved;
   private boolean mStopped;
   private FragmentStrictMode.Policy mStrictModePolicy;
   private ArrayList<Fragment> mTmpAddedFragments;
   private ArrayList<Boolean> mTmpIsPop;
   private ArrayList<BackStackRecord> mTmpRecords;

   public FragmentManager() {
      this.mFragmentStore = new FragmentStore();
      this.mLayoutInflaterFactory = new FragmentLayoutInflaterFactory(this);
      this.mOnBackPressedCallback = new OnBackPressedCallback(this, false) {
         final FragmentManager this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void handleOnBackPressed() {
            this.this$0.handleOnBackPressed();
         }
      };
      this.mBackStackIndex = new AtomicInteger();
      this.mBackStackStates = Collections.synchronizedMap(new HashMap<>());
      this.mResults = Collections.synchronizedMap(new HashMap<>());
      this.mResultListeners = Collections.synchronizedMap(new HashMap<>());
      this.mLifecycleCallbacksDispatcher = new FragmentLifecycleCallbacksDispatcher(this);
      this.mOnAttachListeners = new CopyOnWriteArrayList<>();
      this.mCurState = -1;
      this.mFragmentFactory = null;
      this.mHostFragmentFactory = new FragmentFactory(this) {
         final FragmentManager this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public Fragment instantiate(ClassLoader var1, String var2) {
            return this.this$0.getHost().instantiate(this.this$0.getHost().getContext(), var2, null);
         }
      };
      this.mSpecialEffectsControllerFactory = null;
      this.mDefaultSpecialEffectsControllerFactory = new SpecialEffectsControllerFactory(this) {
         final FragmentManager this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public SpecialEffectsController createController(ViewGroup var1) {
            return new DefaultSpecialEffectsController(var1);
         }
      };
      this.mLaunchedFragments = new ArrayDeque<>();
      this.mExecCommit = new Runnable(this) {
         final FragmentManager this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.execPendingActions(true);
         }
      };
   }

   private void checkStateLoss() {
      if (this.isStateSaved()) {
         throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
      }
   }

   private void cleanupExec() {
      this.mExecutingActions = false;
      this.mTmpIsPop.clear();
      this.mTmpRecords.clear();
   }

   private void clearBackStackStateViewModels() {
      FragmentHostCallback var3 = this.mHost;
      boolean var2 = var3 instanceof ViewModelStoreOwner;
      boolean var1 = true;
      if (var2) {
         var1 = this.mFragmentStore.getNonConfig().isCleared();
      } else if (var3.getContext() instanceof Activity) {
         var1 = true ^ ((Activity)this.mHost.getContext()).isChangingConfigurations();
      }

      if (var1) {
         Iterator var4 = this.mBackStackStates.values().iterator();

         while (var4.hasNext()) {
            for (String var5 : ((BackStackState)var4.next()).mFragments) {
               this.mFragmentStore.getNonConfig().clearNonConfigState(var5);
            }
         }
      }
   }

   private Set<SpecialEffectsController> collectAllSpecialEffectsController() {
      HashSet var1 = new HashSet();
      Iterator var3 = this.mFragmentStore.getActiveFragmentStateManagers().iterator();

      while (var3.hasNext()) {
         ViewGroup var2 = ((FragmentStateManager)var3.next()).getFragment().mContainer;
         if (var2 != null) {
            var1.add(SpecialEffectsController.getOrCreateController(var2, this.getSpecialEffectsControllerFactory()));
         }
      }

      return var1;
   }

   private Set<SpecialEffectsController> collectChangedControllers(ArrayList<BackStackRecord> var1, int var2, int var3) {
      HashSet var5 = new HashSet();

      while (var2 < var3) {
         Iterator var4 = ((BackStackRecord)var1.get(var2)).mOps.iterator();

         while (var4.hasNext()) {
            Fragment var6 = ((FragmentTransaction.Op)var4.next()).mFragment;
            if (var6 != null) {
               ViewGroup var7 = var6.mContainer;
               if (var7 != null) {
                  var5.add(SpecialEffectsController.getOrCreateController(var7, this));
               }
            }
         }

         var2++;
      }

      return var5;
   }

   private void dispatchParentPrimaryNavigationFragmentChanged(Fragment var1) {
      if (var1 != null && var1.equals(this.findActiveFragment(var1.mWho))) {
         var1.performPrimaryNavigationFragmentChanged();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void dispatchStateChange(int var1) {
      label55: {
         Throwable var10000;
         label54: {
            Iterator var2;
            try {
               this.mExecutingActions = true;
               this.mFragmentStore.dispatchStateChange(var1);
               this.moveToState(var1, false);
               var2 = this.collectAllSpecialEffectsController().iterator();
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label54;
            }

            while (true) {
               try {
                  if (!var2.hasNext()) {
                     break label55;
                  }

                  ((SpecialEffectsController)var2.next()).forceCompleteAllOperations();
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var10 = false;
                  break;
               }
            }
         }

         Throwable var9 = var10000;
         this.mExecutingActions = false;
         throw var9;
      }

      this.mExecutingActions = false;
      this.execPendingActions(true);
   }

   private void doPendingDeferredStart() {
      if (this.mHavePendingDeferredStart) {
         this.mHavePendingDeferredStart = false;
         this.startPendingDeferredFragments();
      }
   }

   @Deprecated
   public static void enableDebugLogging(boolean var0) {
      DEBUG = var0;
   }

   private void endAnimatingAwayFragments() {
      Iterator var1 = this.collectAllSpecialEffectsController().iterator();

      while (var1.hasNext()) {
         ((SpecialEffectsController)var1.next()).forceCompleteAllOperations();
      }
   }

   private void ensureExecReady(boolean var1) {
      if (!this.mExecutingActions) {
         if (this.mHost == null) {
            if (this.mDestroyed) {
               throw new IllegalStateException("FragmentManager has been destroyed");
            } else {
               throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
         } else if (Looper.myLooper() == this.mHost.getHandler().getLooper()) {
            if (!var1) {
               this.checkStateLoss();
            }

            if (this.mTmpRecords == null) {
               this.mTmpRecords = new ArrayList<>();
               this.mTmpIsPop = new ArrayList<>();
            }
         } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
         }
      } else {
         throw new IllegalStateException("FragmentManager is already executing transactions");
      }
   }

   private static void executeOps(ArrayList<BackStackRecord> var0, ArrayList<Boolean> var1, int var2, int var3) {
      while (var2 < var3) {
         BackStackRecord var4 = (BackStackRecord)var0.get(var2);
         if ((Boolean)var1.get(var2)) {
            var4.bumpBackStackNesting(-1);
            var4.executePopOps();
         } else {
            var4.bumpBackStackNesting(1);
            var4.executeOps();
         }

         var2++;
      }
   }

   private void executeOpsTogether(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2, int var3, int var4) {
      boolean var8 = ((BackStackRecord)var1.get(var3)).mReorderingAllowed;
      ArrayList var9 = this.mTmpAddedFragments;
      if (var9 == null) {
         this.mTmpAddedFragments = new ArrayList<>();
      } else {
         var9.clear();
      }

      this.mTmpAddedFragments.addAll(this.mFragmentStore.getFragments());
      Fragment var15 = this.getPrimaryNavigationFragment();
      int var6 = var3;

      boolean var5;
      for (var5 = false; var6 < var4; var6++) {
         BackStackRecord var10 = (BackStackRecord)var1.get(var6);
         if (!(Boolean)var2.get(var6)) {
            var15 = var10.expandOps(this.mTmpAddedFragments, var15);
         } else {
            var15 = var10.trackAddedFragmentsInPop(this.mTmpAddedFragments, var15);
         }

         if (!var5 && !var10.mAddToBackStack) {
            var5 = false;
         } else {
            var5 = true;
         }
      }

      this.mTmpAddedFragments.clear();
      if (!var8 && this.mCurState >= 1) {
         for (int var11 = var3; var11 < var4; var11++) {
            Iterator var16 = ((BackStackRecord)var1.get(var11)).mOps.iterator();

            while (var16.hasNext()) {
               Fragment var21 = ((FragmentTransaction.Op)var16.next()).mFragment;
               if (var21 != null && var21.mFragmentManager != null) {
                  FragmentStateManager var22 = this.createOrGetFragmentStateManager(var21);
                  this.mFragmentStore.makeActive(var22);
               }
            }
         }
      }

      executeOps(var1, var2, var3, var4);
      var8 = (Boolean)var2.get(var4 - 1);

      for (int var12 = var3; var12 < var4; var12++) {
         BackStackRecord var23 = (BackStackRecord)var1.get(var12);
         if (var8) {
            for (int var7 = var23.mOps.size() - 1; var7 >= 0; var7--) {
               Fragment var18 = var23.mOps.get(var7).mFragment;
               if (var18 != null) {
                  this.createOrGetFragmentStateManager(var18).moveToExpectedState();
               }
            }
         } else {
            Iterator var17 = var23.mOps.iterator();

            while (var17.hasNext()) {
               Fragment var24 = ((FragmentTransaction.Op)var17.next()).mFragment;
               if (var24 != null) {
                  this.createOrGetFragmentStateManager(var24).moveToExpectedState();
               }
            }
         }
      }

      this.moveToState(this.mCurState, true);
      Iterator var19 = this.collectChangedControllers(var1, var3, var4).iterator();

      while (true) {
         var6 = var3;
         if (!var19.hasNext()) {
            while (var6 < var4) {
               BackStackRecord var20 = (BackStackRecord)var1.get(var6);
               if ((Boolean)var2.get(var6) && var20.mIndex >= 0) {
                  var20.mIndex = -1;
               }

               var20.runOnCommitRunnables();
               var6++;
            }

            if (var5) {
               this.reportBackStackChanged();
            }

            return;
         }

         SpecialEffectsController var25 = (SpecialEffectsController)var19.next();
         var25.updateOperationDirection(var8);
         var25.markPostponedState();
         var25.executePendingOperations();
      }
   }

   private int findBackStackIndex(String var1, int var2, boolean var3) {
      ArrayList var6 = this.mBackStack;
      if (var6 == null || var6.isEmpty()) {
         return -1;
      } else if (var1 != null || var2 >= 0) {
         int var4;
         for (var4 = this.mBackStack.size() - 1; var4 >= 0; var4--) {
            BackStackRecord var7 = this.mBackStack.get(var4);
            if (var1 != null && var1.equals(var7.getName()) || var2 >= 0 && var2 == var7.mIndex) {
               break;
            }
         }

         if (var4 < 0) {
            return var4;
         } else {
            int var5;
            if (!var3) {
               if (var4 == this.mBackStack.size() - 1) {
                  return -1;
               }

               var5 = var4 + 1;
            } else {
               while (true) {
                  var5 = var4;
                  if (var4 <= 0) {
                     break;
                  }

                  BackStackRecord var8 = this.mBackStack.get(var4 - 1);
                  if (var1 == null || !var1.equals(var8.getName())) {
                     var5 = var4;
                     if (var2 < 0) {
                        break;
                     }

                     var5 = var4;
                     if (var2 != var8.mIndex) {
                        break;
                     }
                  }

                  var4--;
               }
            }

            return var5;
         }
      } else {
         return var3 ? 0 : this.mBackStack.size() - 1;
      }
   }

   public static <F extends Fragment> F findFragment(View var0) {
      Fragment var1 = findViewFragment(var0);
      if (var1 != null) {
         return (F)var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("View ");
         var2.append(var0);
         var2.append(" does not have a Fragment set");
         throw new IllegalStateException(var2.toString());
      }
   }

   static FragmentManager findFragmentManager(View var0) {
      Fragment var1 = findViewFragment(var0);
      FragmentManager var4;
      if (var1 != null) {
         if (!var1.isAdded()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("The Fragment ");
            var2.append(var1);
            var2.append(" that owns View ");
            var2.append(var0);
            var2.append(" has already been destroyed. Nested fragments should always use the child FragmentManager.");
            throw new IllegalStateException(var2.toString());
         }

         var4 = var1.getChildFragmentManager();
      } else {
         Context var5 = var0.getContext();
         Object var3 = null;

         FragmentActivity var7;
         while (true) {
            var7 = (FragmentActivity)var3;
            if (!(var5 instanceof ContextWrapper)) {
               break;
            }

            if (var5 instanceof FragmentActivity) {
               var7 = (FragmentActivity)var5;
               break;
            }

            var5 = ((ContextWrapper)var5).getBaseContext();
         }

         if (var7 == null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("View ");
            var6.append(var0);
            var6.append(" is not within a subclass of FragmentActivity.");
            throw new IllegalStateException(var6.toString());
         }

         var4 = var7.getSupportFragmentManager();
      }

      return var4;
   }

   private static Fragment findViewFragment(View var0) {
      while (var0 != null) {
         Fragment var1 = getViewFragment(var0);
         if (var1 != null) {
            return var1;
         }

         ViewParent var2 = var0.getParent();
         if (var2 instanceof View) {
            var0 = (View)var2;
         } else {
            var0 = null;
         }
      }

      return null;
   }

   private void forcePostponedTransactions() {
      Iterator var1 = this.collectAllSpecialEffectsController().iterator();

      while (var1.hasNext()) {
         ((SpecialEffectsController)var1.next()).forcePostponedExecutePendingOperations();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean generateOpsForPendingActions(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
      ArrayList var7 = this.mPendingActions;
      synchronized (var7){} // $VF: monitorenter 

      Throwable var10000;
      label346: {
         boolean var5;
         try {
            var5 = this.mPendingActions.isEmpty();
         } catch (Throwable var63) {
            var10000 = var63;
            boolean var10001 = false;
            break label346;
         }

         int var3 = 0;
         if (var5) {
            label326:
            try {
               // $VF: monitorexit
               return false;
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var68 = false;
               break label326;
            }
         } else {
            label354: {
               label351: {
                  int var4;
                  try {
                     var4 = this.mPendingActions.size();
                  } catch (Throwable var62) {
                     var10000 = var62;
                     boolean var69 = false;
                     break label351;
                  }

                  var5 = false;

                  while (true) {
                     if (var3 >= var4) {
                        try {
                           this.mPendingActions.clear();
                           this.mHost.getHandler().removeCallbacks(this.mExecCommit);
                           // $VF: monitorexit
                           return var5;
                        } catch (Throwable var60) {
                           var10000 = var60;
                           boolean var72 = false;
                           break label354;
                        }
                     }

                     boolean var6;
                     try {
                        var6 = this.mPendingActions.get(var3).generateOps(var1, var2);
                     } catch (Throwable var61) {
                        var10000 = var61;
                        boolean var70 = false;
                        break;
                     }

                     var5 |= var6;
                     var3++;
                  }
               }

               Throwable var64 = var10000;

               label323:
               try {
                  this.mPendingActions.clear();
                  this.mHost.getHandler().removeCallbacks(this.mExecCommit);
                  throw var64;
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var71 = false;
                  break label323;
               }
            }
         }
      }

      while (true) {
         Throwable var65 = var10000;

         try {
            // $VF: monitorexit
            throw var65;
         } catch (Throwable var57) {
            var10000 = var57;
            boolean var73 = false;
            continue;
         }
      }
   }

   private FragmentManagerViewModel getChildNonConfig(Fragment var1) {
      return this.mNonConfig.getChildNonConfig(var1);
   }

   private ViewGroup getFragmentContainer(Fragment var1) {
      if (var1.mContainer != null) {
         return var1.mContainer;
      } else if (var1.mContainerId <= 0) {
         return null;
      } else {
         if (this.mContainer.onHasView()) {
            View var2 = this.mContainer.onFindViewById(var1.mContainerId);
            if (var2 instanceof ViewGroup) {
               return (ViewGroup)var2;
            }
         }

         return null;
      }
   }

   static Fragment getViewFragment(View var0) {
      Object var1 = var0.getTag(R.id.fragment_container_view_tag);
      return var1 instanceof Fragment ? (Fragment)var1 : null;
   }

   public static boolean isLoggingEnabled(int var0) {
      boolean var1;
      if (!DEBUG && !Log.isLoggable("FragmentManager", var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isMenuAvailable(Fragment var1) {
      boolean var2;
      if ((!var1.mHasMenu || !var1.mMenuVisible) && !var1.mChildFragmentManager.checkForMenus()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean popBackStackImmediate(String var1, int var2, int var3) {
      this.execPendingActions(false);
      this.ensureExecReady(true);
      Fragment var5 = this.mPrimaryNav;
      if (var5 != null && var2 < 0 && var1 == null && var5.getChildFragmentManager().popBackStackImmediate()) {
         return true;
      } else {
         boolean var4 = this.popBackStackState(this.mTmpRecords, this.mTmpIsPop, var1, var2, var3);
         if (var4) {
            this.mExecutingActions = true;

            try {
               this.removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
               this.cleanupExec();
            }
         }

         this.updateOnBackPressedCallbackEnabled();
         this.doPendingDeferredStart();
         this.mFragmentStore.burpActive();
         return var4;
      }
   }

   private void removeRedundantOperationsAndExecute(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
      if (!var1.isEmpty()) {
         if (var1.size() != var2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
         } else {
            int var7 = var1.size();
            int var3 = 0;
            int var5 = 0;

            while (var3 < var7) {
               int var6 = var3;
               int var4 = var5;
               if (!((BackStackRecord)var1.get(var3)).mReorderingAllowed) {
                  if (var5 != var3) {
                     this.executeOpsTogether(var1, var2, var5, var3);
                  }

                  var5 = var3 + 1;
                  var4 = var5;
                  if ((Boolean)var2.get(var3)) {
                     while (true) {
                        var4 = var5;
                        if (var5 >= var7) {
                           break;
                        }

                        var4 = var5;
                        if (!(Boolean)var2.get(var5)) {
                           break;
                        }

                        var4 = var5;
                        if (((BackStackRecord)var1.get(var5)).mReorderingAllowed) {
                           break;
                        }

                        var5++;
                     }
                  }

                  this.executeOpsTogether(var1, var2, var3, var4);
                  var6 = var4 - 1;
               }

               var3 = var6 + 1;
               var5 = var4;
            }

            if (var5 != var7) {
               this.executeOpsTogether(var1, var2, var5, var7);
            }
         }
      }
   }

   private void reportBackStackChanged() {
      if (this.mBackStackChangeListeners != null) {
         for (int var1 = 0; var1 < this.mBackStackChangeListeners.size(); var1++) {
            this.mBackStackChangeListeners.get(var1).onBackStackChanged();
         }
      }
   }

   static int reverseTransit(int var0) {
      short var1 = 4100;
      if (var0 != 4097) {
         if (var0 != 8194) {
            if (var0 != 8197) {
               if (var0 != 4099) {
                  if (var0 != 4100) {
                     var1 = 0;
                  } else {
                     var1 = 8197;
                  }
               } else {
                  var1 = 4099;
               }
            }
         } else {
            var1 = 4097;
         }
      } else {
         var1 = 8194;
      }

      return var1;
   }

   private void setVisibleRemovingFragment(Fragment var1) {
      ViewGroup var2 = this.getFragmentContainer(var1);
      if (var2 != null && var1.getEnterAnim() + var1.getExitAnim() + var1.getPopEnterAnim() + var1.getPopExitAnim() > 0) {
         if (var2.getTag(R.id.visible_removing_fragment_view_tag) == null) {
            var2.setTag(R.id.visible_removing_fragment_view_tag, var1);
         }

         ((Fragment)var2.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(var1.getPopDirection());
      }
   }

   private void startPendingDeferredFragments() {
      Iterator var1 = this.mFragmentStore.getActiveFragmentStateManagers().iterator();

      while (var1.hasNext()) {
         this.performPendingDeferredStart((FragmentStateManager)var1.next());
      }
   }

   private void throwException(RuntimeException var1) {
      Log.e("FragmentManager", var1.getMessage());
      Log.e("FragmentManager", "Activity state:");
      PrintWriter var2 = new PrintWriter(new LogWriter("FragmentManager"));
      FragmentHostCallback var3 = this.mHost;
      if (var3 != null) {
         try {
            var3.onDump("  ", null, var2, new String[0]);
         } catch (Exception var5) {
            Log.e("FragmentManager", "Failed dumping state", var5);
         }
      } else {
         try {
            this.dump("  ", null, var2, new String[0]);
         } catch (Exception var4) {
            Log.e("FragmentManager", "Failed dumping state", var4);
         }
      }

      throw var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void updateOnBackPressedCallbackEnabled() {
      ArrayList var3 = this.mPendingActions;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label154: {
         boolean var2;
         try {
            var2 = this.mPendingActions.isEmpty();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label154;
         }

         boolean var1 = true;
         if (!var2) {
            label147:
            try {
               this.mOnBackPressedCallback.setEnabled(true);
               // $VF: monitorexit
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var26 = false;
               break label147;
            }
         } else {
            label159: {
               try {
                  // $VF: monitorexit
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var27 = false;
                  break label159;
               }

               OnBackPressedCallback var25 = this.mOnBackPressedCallback;
               if (this.getBackStackEntryCount() <= 0 || !this.isPrimaryNavigation(this.mParent)) {
                  var1 = false;
               }

               var25.setEnabled(var1);
               return;
            }
         }
      }

      while (true) {
         Throwable var4 = var10000;

         try {
            // $VF: monitorexit
            throw var4;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   void addBackStackState(BackStackRecord var1) {
      if (this.mBackStack == null) {
         this.mBackStack = new ArrayList<>();
      }

      this.mBackStack.add(var1);
   }

   FragmentStateManager addFragment(Fragment var1) {
      if (var1.mPreviousWho != null) {
         FragmentStrictMode.onFragmentReuse(var1, var1.mPreviousWho);
      }

      if (isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("add: ");
         var2.append(var1);
         Log.v("FragmentManager", var2.toString());
      }

      FragmentStateManager var3 = this.createOrGetFragmentStateManager(var1);
      var1.mFragmentManager = this;
      this.mFragmentStore.makeActive(var3);
      if (!var1.mDetached) {
         this.mFragmentStore.addFragment(var1);
         var1.mRemoving = false;
         if (var1.mView == null) {
            var1.mHiddenChanged = false;
         }

         if (this.isMenuAvailable(var1)) {
            this.mNeedMenuInvalidate = true;
         }
      }

      return var3;
   }

   public void addFragmentOnAttachListener(FragmentOnAttachListener var1) {
      this.mOnAttachListeners.add(var1);
   }

   public void addOnBackStackChangedListener(FragmentManager.OnBackStackChangedListener var1) {
      if (this.mBackStackChangeListeners == null) {
         this.mBackStackChangeListeners = new ArrayList<>();
      }

      this.mBackStackChangeListeners.add(var1);
   }

   void addRetainedFragment(Fragment var1) {
      this.mNonConfig.addRetainedFragment(var1);
   }

   int allocBackStackIndex() {
      return this.mBackStackIndex.getAndIncrement();
   }

   void attachController(FragmentHostCallback<?> var1, FragmentContainer var2, Fragment var3) {
      if (this.mHost == null) {
         this.mHost = var1;
         this.mContainer = var2;
         this.mParent = var3;
         if (var3 != null) {
            this.addFragmentOnAttachListener(new FragmentOnAttachListener(this, var3) {
               final FragmentManager this$0;
               final Fragment val$parent;

               {
                  this.this$0 = var1;
                  this.val$parent = var2;
               }

               @Override
               public void onAttachFragment(FragmentManager var1, Fragment var2) {
                  this.val$parent.onAttachFragment(var2);
               }
            });
         } else if (var1 instanceof FragmentOnAttachListener) {
            this.addFragmentOnAttachListener((FragmentOnAttachListener)var1);
         }

         if (this.mParent != null) {
            this.updateOnBackPressedCallbackEnabled();
         }

         if (var1 instanceof OnBackPressedDispatcherOwner) {
            Object var12 = (OnBackPressedDispatcherOwner)var1;
            OnBackPressedDispatcher var4 = ((OnBackPressedDispatcherOwner)var12).getOnBackPressedDispatcher();
            this.mOnBackPressedDispatcher = var4;
            if (var3 != null) {
               var12 = var3;
            }

            var4.addCallback((LifecycleOwner)var12, this.mOnBackPressedCallback);
         }

         if (var3 != null) {
            this.mNonConfig = var3.mFragmentManager.getChildNonConfig(var3);
         } else if (var1 instanceof ViewModelStoreOwner) {
            this.mNonConfig = FragmentManagerViewModel.getInstance(((ViewModelStoreOwner)var1).getViewModelStore());
         } else {
            this.mNonConfig = new FragmentManagerViewModel(false);
         }

         this.mNonConfig.setIsStateSaved(this.isStateSaved());
         this.mFragmentStore.setNonConfig(this.mNonConfig);
         var1 = this.mHost;
         if (var1 instanceof SavedStateRegistryOwner && var3 == null) {
            SavedStateRegistry var6 = ((SavedStateRegistryOwner)var1).getSavedStateRegistry();
            var6.registerSavedStateProvider("android:support:fragments", new FragmentManager$$ExternalSyntheticLambda0(this));
            Bundle var7 = var6.consumeRestoredStateForKey("android:support:fragments");
            if (var7 != null) {
               this.restoreSaveStateInternal(var7.getParcelable("android:support:fragments"));
            }
         }

         var1 = this.mHost;
         if (var1 instanceof ActivityResultRegistryOwner) {
            ActivityResultRegistry var13 = ((ActivityResultRegistryOwner)var1).getActivityResultRegistry();
            String var10;
            if (var3 != null) {
               StringBuilder var9 = new StringBuilder();
               var9.append(var3.mWho);
               var9.append(":");
               var10 = var9.toString();
            } else {
               var10 = "";
            }

            StringBuilder var14 = new StringBuilder();
            var14.append("FragmentManager:");
            var14.append(var10);
            String var11 = var14.toString();
            StringBuilder var15 = new StringBuilder();
            var15.append(var11);
            var15.append("StartActivityForResult");
            this.mStartActivityForResult = var13.register(
               var15.toString(), new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>(this) {
                  final FragmentManager this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onActivityResult(ActivityResult var1) {
                     FragmentManager.LaunchedFragmentInfo var4 = this.this$0.mLaunchedFragments.pollFirst();
                     if (var4 == null) {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("No Activities were started for result for ");
                        var6.append(this);
                        Log.w("FragmentManager", var6.toString());
                     } else {
                        String var3 = var4.mWho;
                        int var2 = var4.mRequestCode;
                        Fragment var7 = this.this$0.mFragmentStore.findFragmentByWho(var3);
                        if (var7 == null) {
                           StringBuilder var5 = new StringBuilder();
                           var5.append("Activity result delivered for unknown Fragment ");
                           var5.append(var3);
                           Log.w("FragmentManager", var5.toString());
                        } else {
                           var7.onActivityResult(var2, var1.getResultCode(), var1.getData());
                        }
                     }
                  }
               }
            );
            StringBuilder var16 = new StringBuilder();
            var16.append(var11);
            var16.append("StartIntentSenderForResult");
            this.mStartIntentSenderForResult = var13.register(
               var16.toString(), new FragmentManager.FragmentIntentSenderContract(), new ActivityResultCallback<ActivityResult>(this) {
                  final FragmentManager this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onActivityResult(ActivityResult var1) {
                     FragmentManager.LaunchedFragmentInfo var4 = this.this$0.mLaunchedFragments.pollFirst();
                     if (var4 == null) {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("No IntentSenders were started for ");
                        var6.append(this);
                        Log.w("FragmentManager", var6.toString());
                     } else {
                        String var3 = var4.mWho;
                        int var2 = var4.mRequestCode;
                        Fragment var7 = this.this$0.mFragmentStore.findFragmentByWho(var3);
                        if (var7 == null) {
                           StringBuilder var5 = new StringBuilder();
                           var5.append("Intent Sender result delivered for unknown Fragment ");
                           var5.append(var3);
                           Log.w("FragmentManager", var5.toString());
                        } else {
                           var7.onActivityResult(var2, var1.getResultCode(), var1.getData());
                        }
                     }
                  }
               }
            );
            StringBuilder var17 = new StringBuilder();
            var17.append(var11);
            var17.append("RequestPermissions");
            this.mRequestPermissions = var13.register(
               var17.toString(), new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback<Map<String, Boolean>>(this) {
                  final FragmentManager this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onActivityResult(Map<String, Boolean> var1) {
                     String[] var4 = var1.keySet().toArray(new String[0]);
                     ArrayList var5 = new ArrayList(var1.values());
                     int[] var7 = new int[var5.size()];

                     for (int var2 = 0; var2 < var5.size(); var2++) {
                        byte var3;
                        if ((Boolean)var5.get(var2)) {
                           var3 = 0;
                        } else {
                           var3 = -1;
                        }

                        var7[var2] = var3;
                     }

                     FragmentManager.LaunchedFragmentInfo var6 = this.this$0.mLaunchedFragments.pollFirst();
                     if (var6 == null) {
                        StringBuilder var9 = new StringBuilder();
                        var9.append("No permissions were requested for ");
                        var9.append(this);
                        Log.w("FragmentManager", var9.toString());
                     } else {
                        String var11 = var6.mWho;
                        int var10 = var6.mRequestCode;
                        Fragment var12 = this.this$0.mFragmentStore.findFragmentByWho(var11);
                        if (var12 == null) {
                           StringBuilder var8 = new StringBuilder();
                           var8.append("Permission request result delivered for unknown Fragment ");
                           var8.append(var11);
                           Log.w("FragmentManager", var8.toString());
                        } else {
                           var12.onRequestPermissionsResult(var10, var4, var7);
                        }
                     }
                  }
               }
            );
         }
      } else {
         throw new IllegalStateException("Already attached");
      }
   }

   void attachFragment(Fragment var1) {
      if (isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("attach: ");
         var2.append(var1);
         Log.v("FragmentManager", var2.toString());
      }

      if (var1.mDetached) {
         var1.mDetached = false;
         if (!var1.mAdded) {
            this.mFragmentStore.addFragment(var1);
            if (isLoggingEnabled(2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("add from attach: ");
               var3.append(var1);
               Log.v("FragmentManager", var3.toString());
            }

            if (this.isMenuAvailable(var1)) {
               this.mNeedMenuInvalidate = true;
            }
         }
      }
   }

   public FragmentTransaction beginTransaction() {
      return new BackStackRecord(this);
   }

   boolean checkForMenus() {
      Iterator var3 = this.mFragmentStore.getActiveFragments().iterator();
      boolean var1 = false;

      while (var3.hasNext()) {
         Fragment var4 = (Fragment)var3.next();
         boolean var2 = var1;
         if (var4 != null) {
            var2 = this.isMenuAvailable(var4);
         }

         var1 = var2;
         if (var2) {
            return true;
         }
      }

      return false;
   }

   public void clearBackStack(String var1) {
      this.enqueueAction(new FragmentManager.ClearBackStackState(this, var1), false);
   }

   boolean clearBackStackState(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2, String var3) {
      return !this.restoreBackStackState(var1, var2, var3) ? false : this.popBackStackState(var1, var2, var3, -1, 1);
   }

   @Override
   public final void clearFragmentResult(String var1) {
      this.mResults.remove(var1);
      if (isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Clearing fragment result with key ");
         var2.append(var1);
         Log.v("FragmentManager", var2.toString());
      }
   }

   @Override
   public final void clearFragmentResultListener(String var1) {
      FragmentManager.LifecycleAwareResultListener var2 = this.mResultListeners.remove(var1);
      if (var2 != null) {
         var2.removeObserver();
      }

      if (isLoggingEnabled(2)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Clearing FragmentResultListener for key ");
         var3.append(var1);
         Log.v("FragmentManager", var3.toString());
      }
   }

   FragmentStateManager createOrGetFragmentStateManager(Fragment var1) {
      FragmentStateManager var2 = this.mFragmentStore.getFragmentStateManager(var1.mWho);
      if (var2 != null) {
         return var2;
      } else {
         FragmentStateManager var3 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, var1);
         var3.restoreState(this.mHost.getContext().getClassLoader());
         var3.setFragmentManagerState(this.mCurState);
         return var3;
      }
   }

   void detachFragment(Fragment var1) {
      if (isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("detach: ");
         var2.append(var1);
         Log.v("FragmentManager", var2.toString());
      }

      if (!var1.mDetached) {
         var1.mDetached = true;
         if (var1.mAdded) {
            if (isLoggingEnabled(2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("remove from detach: ");
               var3.append(var1);
               Log.v("FragmentManager", var3.toString());
            }

            this.mFragmentStore.removeFragment(var1);
            if (this.isMenuAvailable(var1)) {
               this.mNeedMenuInvalidate = true;
            }

            this.setVisibleRemovingFragment(var1);
         }
      }
   }

   void dispatchActivityCreated() {
      this.mStateSaved = false;
      this.mStopped = false;
      this.mNonConfig.setIsStateSaved(false);
      this.dispatchStateChange(4);
   }

   void dispatchAttach() {
      this.mStateSaved = false;
      this.mStopped = false;
      this.mNonConfig.setIsStateSaved(false);
      this.dispatchStateChange(0);
   }

   void dispatchConfigurationChanged(Configuration var1) {
      for (Fragment var3 : this.mFragmentStore.getFragments()) {
         if (var3 != null) {
            var3.performConfigurationChanged(var1);
         }
      }
   }

   boolean dispatchContextItemSelected(MenuItem var1) {
      if (this.mCurState < 1) {
         return false;
      } else {
         for (Fragment var2 : this.mFragmentStore.getFragments()) {
            if (var2 != null && var2.performContextItemSelected(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   void dispatchCreate() {
      this.mStateSaved = false;
      this.mStopped = false;
      this.mNonConfig.setIsStateSaved(false);
      this.dispatchStateChange(1);
   }

   boolean dispatchCreateOptionsMenu(Menu var1, MenuInflater var2) {
      int var4 = this.mCurState;
      int var3 = 0;
      if (var4 < 1) {
         return false;
      } else {
         ArrayList var6 = null;
         Iterator var8 = this.mFragmentStore.getFragments().iterator();
         boolean var5 = false;

         while (var8.hasNext()) {
            Fragment var9 = (Fragment)var8.next();
            if (var9 != null && this.isParentMenuVisible(var9) && var9.performCreateOptionsMenu(var1, var2)) {
               ArrayList var7 = var6;
               if (var6 == null) {
                  var7 = new ArrayList();
               }

               var7.add(var9);
               var5 = true;
               var6 = var7;
            }
         }

         if (this.mCreatedMenus != null) {
            for (; var3 < this.mCreatedMenus.size(); var3++) {
               Fragment var10 = this.mCreatedMenus.get(var3);
               if (var6 == null || !var6.contains(var10)) {
                  var10.onDestroyOptionsMenu();
               }
            }
         }

         this.mCreatedMenus = var6;
         return var5;
      }
   }

   void dispatchDestroy() {
      this.mDestroyed = true;
      this.execPendingActions(true);
      this.endAnimatingAwayFragments();
      this.clearBackStackStateViewModels();
      this.dispatchStateChange(-1);
      this.mHost = null;
      this.mContainer = null;
      this.mParent = null;
      if (this.mOnBackPressedDispatcher != null) {
         this.mOnBackPressedCallback.remove();
         this.mOnBackPressedDispatcher = null;
      }

      ActivityResultLauncher var1 = this.mStartActivityForResult;
      if (var1 != null) {
         var1.unregister();
         this.mStartIntentSenderForResult.unregister();
         this.mRequestPermissions.unregister();
      }
   }

   void dispatchDestroyView() {
      this.dispatchStateChange(1);
   }

   void dispatchLowMemory() {
      for (Fragment var2 : this.mFragmentStore.getFragments()) {
         if (var2 != null) {
            var2.performLowMemory();
         }
      }
   }

   void dispatchMultiWindowModeChanged(boolean var1) {
      for (Fragment var3 : this.mFragmentStore.getFragments()) {
         if (var3 != null) {
            var3.performMultiWindowModeChanged(var1);
         }
      }
   }

   void dispatchOnAttachFragment(Fragment var1) {
      Iterator var2 = this.mOnAttachListeners.iterator();

      while (var2.hasNext()) {
         ((FragmentOnAttachListener)var2.next()).onAttachFragment(this, var1);
      }
   }

   void dispatchOnHiddenChanged() {
      for (Fragment var2 : this.mFragmentStore.getActiveFragments()) {
         if (var2 != null) {
            var2.onHiddenChanged(var2.isHidden());
            var2.mChildFragmentManager.dispatchOnHiddenChanged();
         }
      }
   }

   boolean dispatchOptionsItemSelected(MenuItem var1) {
      if (this.mCurState < 1) {
         return false;
      } else {
         for (Fragment var2 : this.mFragmentStore.getFragments()) {
            if (var2 != null && var2.performOptionsItemSelected(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   void dispatchOptionsMenuClosed(Menu var1) {
      if (this.mCurState >= 1) {
         for (Fragment var3 : this.mFragmentStore.getFragments()) {
            if (var3 != null) {
               var3.performOptionsMenuClosed(var1);
            }
         }
      }
   }

   void dispatchPause() {
      this.dispatchStateChange(5);
   }

   void dispatchPictureInPictureModeChanged(boolean var1) {
      for (Fragment var3 : this.mFragmentStore.getFragments()) {
         if (var3 != null) {
            var3.performPictureInPictureModeChanged(var1);
         }
      }
   }

   boolean dispatchPrepareOptionsMenu(Menu var1) {
      int var2 = this.mCurState;
      boolean var3 = false;
      if (var2 < 1) {
         return false;
      } else {
         for (Fragment var4 : this.mFragmentStore.getFragments()) {
            if (var4 != null && this.isParentMenuVisible(var4) && var4.performPrepareOptionsMenu(var1)) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   void dispatchPrimaryNavigationFragmentChanged() {
      this.updateOnBackPressedCallbackEnabled();
      this.dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
   }

   void dispatchResume() {
      this.mStateSaved = false;
      this.mStopped = false;
      this.mNonConfig.setIsStateSaved(false);
      this.dispatchStateChange(7);
   }

   void dispatchStart() {
      this.mStateSaved = false;
      this.mStopped = false;
      this.mNonConfig.setIsStateSaved(false);
      this.dispatchStateChange(5);
   }

   void dispatchStop() {
      this.mStopped = true;
      this.mNonConfig.setIsStateSaved(true);
      this.dispatchStateChange(4);
   }

   void dispatchViewCreated() {
      this.dispatchStateChange(2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      StringBuilder var8 = new StringBuilder();
      var8.append(var1);
      var8.append("    ");
      String var51 = var8.toString();
      this.mFragmentStore.dump(var1, var2, var3, var4);
      ArrayList var40 = this.mCreatedMenus;
      byte var6 = 0;
      if (var40 != null) {
         int var7 = var40.size();
         if (var7 > 0) {
            var3.print(var1);
            var3.println("Fragments Created Menus:");

            for (int var5 = 0; var5 < var7; var5++) {
               Fragment var41 = this.mCreatedMenus.get(var5);
               var3.print(var1);
               var3.print("  #");
               var3.print(var5);
               var3.print(": ");
               var3.println(var41.toString());
            }
         }
      }

      ArrayList var42 = this.mBackStack;
      if (var42 != null) {
         int var49 = var42.size();
         if (var49 > 0) {
            var3.print(var1);
            var3.println("Back Stack:");

            for (int var47 = 0; var47 < var49; var47++) {
               BackStackRecord var43 = this.mBackStack.get(var47);
               var3.print(var1);
               var3.print("  #");
               var3.print(var47);
               var3.print(": ");
               var3.println(var43.toString());
               var43.dump(var51, var3);
            }
         }
      }

      var3.print(var1);
      StringBuilder var44 = new StringBuilder();
      var44.append("Back Stack Index: ");
      var44.append(this.mBackStackIndex.get());
      var3.println(var44.toString());
      ArrayList var45 = this.mPendingActions;
      synchronized (var45){} // $VF: monitorenter 

      label359: {
         Throwable var10000;
         label360: {
            int var50;
            try {
               var50 = this.mPendingActions.size();
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var10001 = false;
               break label360;
            }

            if (var50 > 0) {
               try {
                  var3.print(var1);
                  var3.println("Pending Actions:");
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var52 = false;
                  break label360;
               }

               for (int var48 = var6; var48 < var50; var48++) {
                  try {
                     FragmentManager.OpGenerator var46 = this.mPendingActions.get(var48);
                     var3.print(var1);
                     var3.print("  #");
                     var3.print(var48);
                     var3.print(": ");
                     var3.println(var46);
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var53 = false;
                     break label360;
                  }
               }
            }

            label323:
            try {
               // $VF: monitorexit
               break label359;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var54 = false;
               break label323;
            }
         }

         while (true) {
            Throwable var39 = var10000;

            try {
               // $VF: monitorexit
               throw var39;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var55 = false;
               continue;
            }
         }
      }

      var3.print(var1);
      var3.println("FragmentManager misc state:");
      var3.print(var1);
      var3.print("  mHost=");
      var3.println(this.mHost);
      var3.print(var1);
      var3.print("  mContainer=");
      var3.println(this.mContainer);
      if (this.mParent != null) {
         var3.print(var1);
         var3.print("  mParent=");
         var3.println(this.mParent);
      }

      var3.print(var1);
      var3.print("  mCurState=");
      var3.print(this.mCurState);
      var3.print(" mStateSaved=");
      var3.print(this.mStateSaved);
      var3.print(" mStopped=");
      var3.print(this.mStopped);
      var3.print(" mDestroyed=");
      var3.println(this.mDestroyed);
      if (this.mNeedMenuInvalidate) {
         var3.print(var1);
         var3.print("  mNeedMenuInvalidate=");
         var3.println(this.mNeedMenuInvalidate);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void enqueueAction(FragmentManager.OpGenerator var1, boolean var2) {
      if (!var2) {
         if (this.mHost == null) {
            if (this.mDestroyed) {
               throw new IllegalStateException("FragmentManager has been destroyed");
            }

            throw new IllegalStateException("FragmentManager has not been attached to a host.");
         }

         this.checkStateLoss();
      }

      ArrayList var3 = this.mPendingActions;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label215: {
         label214: {
            try {
               if (this.mHost == null) {
                  break label214;
               }

               this.mPendingActions.add(var1);
               this.scheduleCommit();
               // $VF: monitorexit
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label215;
            }

            try {
               return;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var36 = false;
               break label215;
            }
         }

         if (var2) {
            label203:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var37 = false;
               break label203;
            }
         } else {
            label205:
            try {
               IllegalStateException var35 = new IllegalStateException("Activity has been destroyed");
               throw var35;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var38 = false;
               break label205;
            }
         }
      }

      while (true) {
         Throwable var34 = var10000;

         try {
            // $VF: monitorexit
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var39 = false;
            continue;
         }
      }
   }

   boolean execPendingActions(boolean var1) {
      this.ensureExecReady(var1);

      for (var1 = false; this.generateOpsForPendingActions(this.mTmpRecords, this.mTmpIsPop); var1 = true) {
         this.mExecutingActions = true;

         try {
            this.removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
         } finally {
            this.cleanupExec();
         }
      }

      this.updateOnBackPressedCallbackEnabled();
      this.doPendingDeferredStart();
      this.mFragmentStore.burpActive();
      return var1;
   }

   void execSingleAction(FragmentManager.OpGenerator var1, boolean var2) {
      if (!var2 || this.mHost != null && !this.mDestroyed) {
         this.ensureExecReady(var2);
         if (var1.generateOps(this.mTmpRecords, this.mTmpIsPop)) {
            this.mExecutingActions = true;

            try {
               this.removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
               this.cleanupExec();
            }
         }

         this.updateOnBackPressedCallbackEnabled();
         this.doPendingDeferredStart();
         this.mFragmentStore.burpActive();
      }
   }

   public boolean executePendingTransactions() {
      boolean var1 = this.execPendingActions(true);
      this.forcePostponedTransactions();
      return var1;
   }

   Fragment findActiveFragment(String var1) {
      return this.mFragmentStore.findActiveFragment(var1);
   }

   public Fragment findFragmentById(int var1) {
      return this.mFragmentStore.findFragmentById(var1);
   }

   public Fragment findFragmentByTag(String var1) {
      return this.mFragmentStore.findFragmentByTag(var1);
   }

   Fragment findFragmentByWho(String var1) {
      return this.mFragmentStore.findFragmentByWho(var1);
   }

   int getActiveFragmentCount() {
      return this.mFragmentStore.getActiveFragmentCount();
   }

   List<Fragment> getActiveFragments() {
      return this.mFragmentStore.getActiveFragments();
   }

   public FragmentManager.BackStackEntry getBackStackEntryAt(int var1) {
      return this.mBackStack.get(var1);
   }

   public int getBackStackEntryCount() {
      ArrayList var2 = this.mBackStack;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   FragmentContainer getContainer() {
      return this.mContainer;
   }

   public Fragment getFragment(Bundle var1, String var2) {
      String var3 = var1.getString(var2);
      if (var3 == null) {
         return null;
      } else {
         Fragment var4 = this.findActiveFragment(var3);
         if (var4 == null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Fragment no longer exists for key ");
            var5.append(var2);
            var5.append(": unique id ");
            var5.append(var3);
            this.throwException(new IllegalStateException(var5.toString()));
         }

         return var4;
      }
   }

   public FragmentFactory getFragmentFactory() {
      FragmentFactory var1 = this.mFragmentFactory;
      if (var1 != null) {
         return var1;
      } else {
         Fragment var2 = this.mParent;
         return var2 != null ? var2.mFragmentManager.getFragmentFactory() : this.mHostFragmentFactory;
      }
   }

   FragmentStore getFragmentStore() {
      return this.mFragmentStore;
   }

   public List<Fragment> getFragments() {
      return this.mFragmentStore.getFragments();
   }

   public FragmentHostCallback<?> getHost() {
      return this.mHost;
   }

   Factory2 getLayoutInflaterFactory() {
      return this.mLayoutInflaterFactory;
   }

   FragmentLifecycleCallbacksDispatcher getLifecycleCallbacksDispatcher() {
      return this.mLifecycleCallbacksDispatcher;
   }

   Fragment getParent() {
      return this.mParent;
   }

   public Fragment getPrimaryNavigationFragment() {
      return this.mPrimaryNav;
   }

   SpecialEffectsControllerFactory getSpecialEffectsControllerFactory() {
      SpecialEffectsControllerFactory var1 = this.mSpecialEffectsControllerFactory;
      if (var1 != null) {
         return var1;
      } else {
         Fragment var2 = this.mParent;
         return var2 != null ? var2.mFragmentManager.getSpecialEffectsControllerFactory() : this.mDefaultSpecialEffectsControllerFactory;
      }
   }

   public FragmentStrictMode.Policy getStrictModePolicy() {
      return this.mStrictModePolicy;
   }

   ViewModelStore getViewModelStore(Fragment var1) {
      return this.mNonConfig.getViewModelStore(var1);
   }

   void handleOnBackPressed() {
      this.execPendingActions(true);
      if (this.mOnBackPressedCallback.isEnabled()) {
         this.popBackStackImmediate();
      } else {
         this.mOnBackPressedDispatcher.onBackPressed();
      }
   }

   void hideFragment(Fragment var1) {
      if (isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("hide: ");
         var2.append(var1);
         Log.v("FragmentManager", var2.toString());
      }

      if (!var1.mHidden) {
         var1.mHidden = true;
         var1.mHiddenChanged ^= true;
         this.setVisibleRemovingFragment(var1);
      }
   }

   void invalidateMenuForFragment(Fragment var1) {
      if (var1.mAdded && this.isMenuAvailable(var1)) {
         this.mNeedMenuInvalidate = true;
      }
   }

   public boolean isDestroyed() {
      return this.mDestroyed;
   }

   boolean isParentHidden(Fragment var1) {
      return var1 == null ? false : var1.isHidden();
   }

   boolean isParentMenuVisible(Fragment var1) {
      return var1 == null ? true : var1.isMenuVisible();
   }

   boolean isPrimaryNavigation(Fragment var1) {
      boolean var2 = true;
      if (var1 == null) {
         return true;
      } else {
         FragmentManager var3 = var1.mFragmentManager;
         if (!var1.equals(var3.getPrimaryNavigationFragment()) || !this.isPrimaryNavigation(var3.mParent)) {
            var2 = false;
         }

         return var2;
      }
   }

   boolean isStateAtLeast(int var1) {
      boolean var2;
      if (this.mCurState >= var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isStateSaved() {
      boolean var1;
      if (!this.mStateSaved && !this.mStopped) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   void launchRequestPermissions(Fragment var1, String[] var2, int var3) {
      if (this.mRequestPermissions != null) {
         FragmentManager.LaunchedFragmentInfo var4 = new FragmentManager.LaunchedFragmentInfo(var1.mWho, var3);
         this.mLaunchedFragments.addLast(var4);
         this.mRequestPermissions.launch(var2);
      } else {
         this.mHost.onRequestPermissionsFromFragment(var1, var2, var3);
      }
   }

   void launchStartActivityForResult(Fragment var1, Intent var2, int var3, Bundle var4) {
      if (this.mStartActivityForResult != null) {
         FragmentManager.LaunchedFragmentInfo var5 = new FragmentManager.LaunchedFragmentInfo(var1.mWho, var3);
         this.mLaunchedFragments.addLast(var5);
         if (var2 != null && var4 != null) {
            var2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", var4);
         }

         this.mStartActivityForResult.launch(var2);
      } else {
         this.mHost.onStartActivityFromFragment(var1, var2, var3, var4);
      }
   }

   void launchStartIntentSenderForResult(Fragment var1, IntentSender var2, int var3, Intent var4, int var5, int var6, int var7, Bundle var8) throws SendIntentException {
      if (this.mStartIntentSenderForResult != null) {
         if (var8 != null) {
            if (var4 == null) {
               var4 = new Intent();
               var4.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }

            if (isLoggingEnabled(2)) {
               StringBuilder var9 = new StringBuilder();
               var9.append("ActivityOptions ");
               var9.append(var8);
               var9.append(" were added to fillInIntent ");
               var9.append(var4);
               var9.append(" for fragment ");
               var9.append(var1);
               Log.v("FragmentManager", var9.toString());
            }

            var4.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", var8);
         }

         IntentSenderRequest var10 = new IntentSenderRequest.Builder(var2).setFillInIntent(var4).setFlags(var6, var5).build();
         FragmentManager.LaunchedFragmentInfo var11 = new FragmentManager.LaunchedFragmentInfo(var1.mWho, var3);
         this.mLaunchedFragments.addLast(var11);
         if (isLoggingEnabled(2)) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Fragment ");
            var12.append(var1);
            var12.append("is launching an IntentSender for result ");
            Log.v("FragmentManager", var12.toString());
         }

         this.mStartIntentSenderForResult.launch(var10);
      } else {
         this.mHost.onStartIntentSenderFromFragment(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   void moveToState(int var1, boolean var2) {
      if (this.mHost == null && var1 != -1) {
         throw new IllegalStateException("No activity");
      } else if (var2 || var1 != this.mCurState) {
         this.mCurState = var1;
         this.mFragmentStore.moveToExpectedState();
         this.startPendingDeferredFragments();
         if (this.mNeedMenuInvalidate) {
            FragmentHostCallback var3 = this.mHost;
            if (var3 != null && this.mCurState == 7) {
               var3.onSupportInvalidateOptionsMenu();
               this.mNeedMenuInvalidate = false;
            }
         }
      }
   }

   void noteStateNotSaved() {
      if (this.mHost != null) {
         this.mStateSaved = false;
         this.mStopped = false;
         this.mNonConfig.setIsStateSaved(false);

         for (Fragment var2 : this.mFragmentStore.getFragments()) {
            if (var2 != null) {
               var2.noteStateNotSaved();
            }
         }
      }
   }

   void onContainerAvailable(FragmentContainerView var1) {
      for (FragmentStateManager var4 : this.mFragmentStore.getActiveFragmentStateManagers()) {
         Fragment var3 = var4.getFragment();
         if (var3.mContainerId == var1.getId() && var3.mView != null && var3.mView.getParent() == null) {
            var3.mContainer = var1;
            var4.addViewToContainer();
         }
      }
   }

   @Deprecated
   public FragmentTransaction openTransaction() {
      return this.beginTransaction();
   }

   void performPendingDeferredStart(FragmentStateManager var1) {
      Fragment var2 = var1.getFragment();
      if (var2.mDeferStart) {
         if (this.mExecutingActions) {
            this.mHavePendingDeferredStart = true;
            return;
         }

         var2.mDeferStart = false;
         var1.moveToExpectedState();
      }
   }

   public void popBackStack() {
      this.enqueueAction(new FragmentManager.PopBackStackState(this, null, -1, 0), false);
   }

   public void popBackStack(int var1, int var2) {
      this.popBackStack(var1, var2, false);
   }

   void popBackStack(int var1, int var2, boolean var3) {
      if (var1 >= 0) {
         this.enqueueAction(new FragmentManager.PopBackStackState(this, null, var1, var2), var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Bad id: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void popBackStack(String var1, int var2) {
      this.enqueueAction(new FragmentManager.PopBackStackState(this, var1, -1, var2), false);
   }

   public boolean popBackStackImmediate() {
      return this.popBackStackImmediate(null, -1, 0);
   }

   public boolean popBackStackImmediate(int var1, int var2) {
      if (var1 >= 0) {
         return this.popBackStackImmediate(null, var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Bad id: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public boolean popBackStackImmediate(String var1, int var2) {
      return this.popBackStackImmediate(var1, -1, var2);
   }

   boolean popBackStackState(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2, String var3, int var4, int var5) {
      boolean var6;
      if ((var5 & 1) != 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      var5 = this.findBackStackIndex(var3, var4, var6);
      if (var5 < 0) {
         return false;
      } else {
         for (int var7 = this.mBackStack.size() - 1; var7 >= var5; var7--) {
            var1.add(this.mBackStack.remove(var7));
            var2.add(true);
         }

         return true;
      }
   }

   public void putFragment(Bundle var1, String var2, Fragment var3) {
      if (var3.mFragmentManager != this) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Fragment ");
         var4.append(var3);
         var4.append(" is not currently in the FragmentManager");
         this.throwException(new IllegalStateException(var4.toString()));
      }

      var1.putString(var2, var3.mWho);
   }

   public void registerFragmentLifecycleCallbacks(FragmentManager.FragmentLifecycleCallbacks var1, boolean var2) {
      this.mLifecycleCallbacksDispatcher.registerFragmentLifecycleCallbacks(var1, var2);
   }

   void removeFragment(Fragment var1) {
      if (isLoggingEnabled(2)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("remove: ");
         var3.append(var1);
         var3.append(" nesting=");
         var3.append(var1.mBackStackNesting);
         Log.v("FragmentManager", var3.toString());
      }

      boolean var2 = var1.isInBackStack();
      if (!var1.mDetached || var2 ^ true) {
         this.mFragmentStore.removeFragment(var1);
         if (this.isMenuAvailable(var1)) {
            this.mNeedMenuInvalidate = true;
         }

         var1.mRemoving = true;
         this.setVisibleRemovingFragment(var1);
      }
   }

   public void removeFragmentOnAttachListener(FragmentOnAttachListener var1) {
      this.mOnAttachListeners.remove(var1);
   }

   public void removeOnBackStackChangedListener(FragmentManager.OnBackStackChangedListener var1) {
      ArrayList var2 = this.mBackStackChangeListeners;
      if (var2 != null) {
         var2.remove(var1);
      }
   }

   void removeRetainedFragment(Fragment var1) {
      this.mNonConfig.removeRetainedFragment(var1);
   }

   void restoreAllState(Parcelable var1, FragmentManagerNonConfig var2) {
      if (this.mHost instanceof ViewModelStoreOwner) {
         this.throwException(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
      }

      this.mNonConfig.restoreFromSnapshot(var2);
      this.restoreSaveStateInternal(var1);
   }

   public void restoreBackStack(String var1) {
      this.enqueueAction(new FragmentManager.RestoreBackStackState(this, var1), false);
   }

   boolean restoreBackStackState(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2, String var3) {
      BackStackState var6 = this.mBackStackStates.remove(var3);
      if (var6 == null) {
         return false;
      } else {
         HashMap var5 = new HashMap();

         for (BackStackRecord var7 : var1) {
            if (var7.mBeingSaved) {
               for (FragmentTransaction.Op var11 : var7.mOps) {
                  if (var11.mFragment != null) {
                     var5.put(var11.mFragment.mWho, var11.mFragment);
                  }
               }
            }
         }

         Iterator var10 = var6.instantiate(this, var5).iterator();

         label31:
         while (true) {
            boolean var4;
            for (var4 = false; var10.hasNext(); var4 = true) {
               if (!((BackStackRecord)var10.next()).generateOps(var1, var2) && !var4) {
                  continue label31;
               }
            }

            return var4;
         }
      }
   }

   void restoreSaveState(Parcelable var1) {
      if (this.mHost instanceof SavedStateRegistryOwner) {
         this.throwException(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
      }

      this.restoreSaveStateInternal(var1);
   }

   void restoreSaveStateInternal(Parcelable var1) {
      if (var1 != null) {
         FragmentManagerState var4 = (FragmentManagerState)var1;
         if (var4.mSavedState != null) {
            this.mFragmentStore.restoreSaveState(var4.mSavedState);
            this.mFragmentStore.resetActiveFragments();

            for (String var8 : var4.mActive) {
               FragmentState var7 = this.mFragmentStore.setSavedState(var8, null);
               if (var7 != null) {
                  Fragment var9 = this.mNonConfig.findRetainedFragmentByWho(var7.mWho);
                  FragmentStateManager var10;
                  if (var9 != null) {
                     if (isLoggingEnabled(2)) {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("restoreSaveState: re-attaching retained ");
                        var6.append(var9);
                        Log.v("FragmentManager", var6.toString());
                     }

                     var10 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, var9, var7);
                  } else {
                     var10 = new FragmentStateManager(
                        this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.getContext().getClassLoader(), this.getFragmentFactory(), var7
                     );
                  }

                  Fragment var23 = var10.getFragment();
                  var23.mFragmentManager = this;
                  if (isLoggingEnabled(2)) {
                     StringBuilder var26 = new StringBuilder();
                     var26.append("restoreSaveState: active (");
                     var26.append(var23.mWho);
                     var26.append("): ");
                     var26.append(var23);
                     Log.v("FragmentManager", var26.toString());
                  }

                  var10.restoreState(this.mHost.getContext().getClassLoader());
                  this.mFragmentStore.makeActive(var10);
                  var10.setFragmentManagerState(this.mCurState);
               }
            }

            for (Fragment var19 : this.mNonConfig.getRetainedFragments()) {
               if (!this.mFragmentStore.containsActiveFragment(var19.mWho)) {
                  if (isLoggingEnabled(2)) {
                     StringBuilder var24 = new StringBuilder();
                     var24.append("Discarding retained Fragment ");
                     var24.append(var19);
                     var24.append(" that was not found in the set of active Fragments ");
                     var24.append(var4.mActive);
                     Log.v("FragmentManager", var24.toString());
                  }

                  this.mNonConfig.removeRetainedFragment(var19);
                  var19.mFragmentManager = this;
                  FragmentStateManager var25 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, var19);
                  var25.setFragmentManagerState(1);
                  var25.moveToExpectedState();
                  var19.mRemoving = true;
                  var25.moveToExpectedState();
               }
            }

            this.mFragmentStore.restoreAddedFragments(var4.mAdded);
            BackStackRecordState[] var12 = var4.mBackStack;
            byte var3 = 0;
            if (var12 != null) {
               this.mBackStack = new ArrayList<>(var4.mBackStack.length);

               for (int var2 = 0; var2 < var4.mBackStack.length; var2++) {
                  BackStackRecord var13 = var4.mBackStack[var2].instantiate(this);
                  if (isLoggingEnabled(2)) {
                     StringBuilder var20 = new StringBuilder();
                     var20.append("restoreAllState: back stack #");
                     var20.append(var2);
                     var20.append(" (index ");
                     var20.append(var13.mIndex);
                     var20.append("): ");
                     var20.append(var13);
                     Log.v("FragmentManager", var20.toString());
                     PrintWriter var21 = new PrintWriter(new LogWriter("FragmentManager"));
                     var13.dump("  ", var21, false);
                     var21.close();
                  }

                  this.mBackStack.add(var13);
               }
            } else {
               this.mBackStack = null;
            }

            this.mBackStackIndex.set(var4.mBackStackIndex);
            if (var4.mPrimaryNavActiveWho != null) {
               Fragment var14 = this.findActiveFragment(var4.mPrimaryNavActiveWho);
               this.mPrimaryNav = var14;
               this.dispatchParentPrimaryNavigationFragmentChanged(var14);
            }

            ArrayList var15 = var4.mBackStackStateKeys;
            if (var15 != null) {
               for (int var17 = 0; var17 < var15.size(); var17++) {
                  this.mBackStackStates.put((String)var15.get(var17), var4.mBackStackStates.get(var17));
               }
            }

            ArrayList var16 = var4.mResultKeys;
            if (var16 != null) {
               for (int var18 = var3; var18 < var16.size(); var18++) {
                  Bundle var22 = var4.mResults.get(var18);
                  var22.setClassLoader(this.mHost.getContext().getClassLoader());
                  this.mResults.put((String)var16.get(var18), var22);
               }
            }

            this.mLaunchedFragments = new ArrayDeque<>(var4.mLaunchedFragments);
         }
      }
   }

   @Deprecated
   FragmentManagerNonConfig retainNonConfig() {
      if (this.mHost instanceof ViewModelStoreOwner) {
         this.throwException(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
      }

      return this.mNonConfig.getSnapshot();
   }

   Parcelable saveAllState() {
      if (this.mHost instanceof SavedStateRegistryOwner) {
         this.throwException(new IllegalStateException("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
      }

      return this.saveAllStateInternal();
   }

   Parcelable saveAllStateInternal() {
      this.forcePostponedTransactions();
      this.endAnimatingAwayFragments();
      this.execPendingActions(true);
      this.mStateSaved = true;
      this.mNonConfig.setIsStateSaved(true);
      ArrayList var8 = this.mFragmentStore.saveActiveFragments();
      ArrayList var7 = this.mFragmentStore.getAllSavedState();
      boolean var3 = var7.isEmpty();
      FragmentManagerState var5 = null;
      if (var3) {
         if (isLoggingEnabled(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
         }

         return null;
      } else {
         ArrayList var6 = this.mFragmentStore.saveAddedFragments();
         ArrayList var9 = this.mBackStack;
         BackStackRecordState[] var4 = var5;
         if (var9 != null) {
            int var2 = var9.size();
            var4 = var5;
            if (var2 > 0) {
               var5 = new BackStackRecordState[var2];
               int var1 = 0;

               while (true) {
                  var4 = (BackStackRecordState[])var5;
                  if (var1 >= var2) {
                     break;
                  }

                  ((Object[])var5)[var1] = new BackStackRecordState(this.mBackStack.get(var1));
                  if (isLoggingEnabled(2)) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("saveAllState: adding back stack #");
                     var10.append(var1);
                     var10.append(": ");
                     var10.append(this.mBackStack.get(var1));
                     Log.v("FragmentManager", var10.toString());
                  }

                  var1++;
               }
            }
         }

         var5 = new FragmentManagerState();
         var5.mSavedState = var7;
         var5.mActive = var8;
         var5.mAdded = var6;
         var5.mBackStack = var4;
         var5.mBackStackIndex = this.mBackStackIndex.get();
         Fragment var11 = this.mPrimaryNav;
         if (var11 != null) {
            var5.mPrimaryNavActiveWho = var11.mWho;
         }

         var5.mBackStackStateKeys.addAll(this.mBackStackStates.keySet());
         var5.mBackStackStates.addAll(this.mBackStackStates.values());
         var5.mResultKeys.addAll(this.mResults.keySet());
         var5.mResults.addAll(this.mResults.values());
         var5.mLaunchedFragments = new ArrayList<>(this.mLaunchedFragments);
         return var5;
      }
   }

   public void saveBackStack(String var1) {
      this.enqueueAction(new FragmentManager.SaveBackStackState(this, var1), false);
   }

   boolean saveBackStackState(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2, String var3) {
      int var4 = this.findBackStackIndex(var3, -1, true);
      if (var4 < 0) {
         return false;
      } else {
         for (int var5 = var4; var5 < this.mBackStack.size(); var5++) {
            BackStackRecord var6 = this.mBackStack.get(var5);
            if (!var6.mReorderingAllowed) {
               StringBuilder var7 = new StringBuilder();
               var7.append("saveBackStack(\"");
               var7.append(var3);
               var7.append(
                  "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found "
               );
               var7.append(var6);
               var7.append(" that did not use setReorderingAllowed(true).");
               this.throwException(new IllegalArgumentException(var7.toString()));
            }
         }

         HashSet var22 = new HashSet();

         for (int var13 = var4; var13 < this.mBackStack.size(); var13++) {
            BackStackRecord var8 = this.mBackStack.get(var13);
            HashSet var16 = new HashSet();
            HashSet var9 = new HashSet();

            for (FragmentTransaction.Op var12 : var8.mOps) {
               Fragment var11 = var12.mFragment;
               if (var11 != null) {
                  if (!var12.mFromExpandedOp || var12.mCmd == 1 || var12.mCmd == 2 || var12.mCmd == 8) {
                     var22.add(var11);
                     var16.add(var11);
                  }

                  if (var12.mCmd == 1 || var12.mCmd == 2) {
                     var9.add(var11);
                  }
               }
            }

            var16.removeAll(var9);
            if (!var16.isEmpty()) {
               StringBuilder var27 = new StringBuilder();
               var27.append("saveBackStack(\"");
               var27.append(var3);
               var27.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
               String var17;
               if (var16.size() == 1) {
                  StringBuilder var31 = new StringBuilder();
                  var31.append(" ");
                  var31.append(var16.iterator().next());
                  var17 = var31.toString();
               } else {
                  StringBuilder var32 = new StringBuilder();
                  var32.append("s ");
                  var32.append(var16);
                  var17 = var32.toString();
               }

               var27.append(var17);
               var27.append(" in ");
               var27.append(var8);
               var27.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
               this.throwException(new IllegalArgumentException(var27.toString()));
            }
         }

         ArrayDeque var24 = new ArrayDeque(var22);

         while (!var24.isEmpty()) {
            Fragment var28 = (Fragment)var24.removeFirst();
            if (var28.mRetainInstance) {
               StringBuilder var33 = new StringBuilder();
               var33.append("saveBackStack(\"");
               var33.append(var3);
               var33.append("\") must not contain retained fragments. Found ");
               String var18;
               if (var22.contains(var28)) {
                  var18 = "direct reference to retained ";
               } else {
                  var18 = "retained child ";
               }

               var33.append(var18);
               var33.append("fragment ");
               var33.append(var28);
               this.throwException(new IllegalArgumentException(var33.toString()));
            }

            for (var28 : var28.mChildFragmentManager.getActiveFragments()) {
               if (var28 != null) {
                  var24.addLast(var28);
               }
            }
         }

         ArrayList var25 = new ArrayList();
         Iterator var20 = var22.iterator();

         while (var20.hasNext()) {
            var25.add(((Fragment)var20.next()).mWho);
         }

         ArrayList var21 = new ArrayList(this.mBackStack.size() - var4);

         for (int var14 = var4; var14 < this.mBackStack.size(); var14++) {
            var21.add(null);
         }

         BackStackState var30 = new BackStackState(var25, var21);

         for (int var15 = this.mBackStack.size() - 1; var15 >= var4; var15--) {
            BackStackRecord var26 = this.mBackStack.remove(var15);
            BackStackRecord var23 = new BackStackRecord(var26);
            var23.collapseOps();
            var21.set(var15 - var4, new BackStackRecordState(var23));
            var26.mBeingSaved = true;
            var1.add(var26);
            var2.add(true);
         }

         this.mBackStackStates.put(var3, var30);
         return true;
      }
   }

   public Fragment.SavedState saveFragmentInstanceState(Fragment var1) {
      FragmentStateManager var2 = this.mFragmentStore.getFragmentStateManager(var1.mWho);
      if (var2 == null || !var2.getFragment().equals(var1)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Fragment ");
         var3.append(var1);
         var3.append(" is not currently in the FragmentManager");
         this.throwException(new IllegalStateException(var3.toString()));
      }

      return var2.saveInstanceState();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void scheduleCommit() {
      ArrayList var4 = this.mPendingActions;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label141: {
         int var2;
         try {
            var2 = this.mPendingActions.size();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label141;
         }

         boolean var1 = true;
         if (var2 != 1) {
            var1 = false;
         }

         if (var1) {
            try {
               this.mHost.getHandler().removeCallbacks(this.mExecCommit);
               this.mHost.getHandler().post(this.mExecCommit);
               this.updateOnBackPressedCallbackEnabled();
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var25 = false;
               break label141;
            }
         }

         label129:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var26 = false;
            break label129;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var27 = false;
            continue;
         }
      }
   }

   void setExitAnimationOrder(Fragment var1, boolean var2) {
      ViewGroup var3 = this.getFragmentContainer(var1);
      if (var3 != null && var3 instanceof FragmentContainerView) {
         ((FragmentContainerView)var3).setDrawDisappearingViewsLast(var2 ^ true);
      }
   }

   public void setFragmentFactory(FragmentFactory var1) {
      this.mFragmentFactory = var1;
   }

   @Override
   public final void setFragmentResult(String var1, Bundle var2) {
      FragmentManager.LifecycleAwareResultListener var3 = this.mResultListeners.get(var1);
      if (var3 != null && var3.isAtLeast(Lifecycle.State.STARTED)) {
         var3.onFragmentResult(var1, var2);
      } else {
         this.mResults.put(var1, var2);
      }

      if (isLoggingEnabled(2)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Setting fragment result with key ");
         var4.append(var1);
         var4.append(" and result ");
         var4.append(var2);
         Log.v("FragmentManager", var4.toString());
      }
   }

   @Override
   public final void setFragmentResultListener(String var1, LifecycleOwner var2, FragmentResultListener var3) {
      Lifecycle var5 = var2.getLifecycle();
      if (var5.getCurrentState() != Lifecycle.State.DESTROYED) {
         LifecycleEventObserver var4 = new LifecycleEventObserver(this, var1, var3, var5) {
            final FragmentManager this$0;
            final Lifecycle val$lifecycle;
            final FragmentResultListener val$listener;
            final String val$requestKey;

            {
               this.this$0 = var1;
               this.val$requestKey = var2;
               this.val$listener = var3;
               this.val$lifecycle = var4;
            }

            @Override
            public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
               if (var2 == Lifecycle.Event.ON_START) {
                  Bundle var3 = this.this$0.mResults.get(this.val$requestKey);
                  if (var3 != null) {
                     this.val$listener.onFragmentResult(this.val$requestKey, var3);
                     this.this$0.clearFragmentResult(this.val$requestKey);
                  }
               }

               if (var2 == Lifecycle.Event.ON_DESTROY) {
                  this.val$lifecycle.removeObserver(this);
                  this.this$0.mResultListeners.remove(this.val$requestKey);
               }
            }
         };
         var5.addObserver(var4);
         FragmentManager.LifecycleAwareResultListener var6 = this.mResultListeners
            .put(var1, new FragmentManager.LifecycleAwareResultListener(var5, var3, var4));
         if (var6 != null) {
            var6.removeObserver();
         }

         if (isLoggingEnabled(2)) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Setting FragmentResultListener with key ");
            var7.append(var1);
            var7.append(" lifecycleOwner ");
            var7.append(var5);
            var7.append(" and listener ");
            var7.append(var3);
            Log.v("FragmentManager", var7.toString());
         }
      }
   }

   void setMaxLifecycle(Fragment var1, Lifecycle.State var2) {
      if (!var1.equals(this.findActiveFragment(var1.mWho)) || var1.mHost != null && var1.mFragmentManager != this) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Fragment ");
         var3.append(var1);
         var3.append(" is not an active fragment of FragmentManager ");
         var3.append(this);
         throw new IllegalArgumentException(var3.toString());
      } else {
         var1.mMaxState = var2;
      }
   }

   void setPrimaryNavigationFragment(Fragment var1) {
      if (var1 == null || var1.equals(this.findActiveFragment(var1.mWho)) && (var1.mHost == null || var1.mFragmentManager == this)) {
         Fragment var3 = this.mPrimaryNav;
         this.mPrimaryNav = var1;
         this.dispatchParentPrimaryNavigationFragmentChanged(var3);
         this.dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Fragment ");
         var2.append(var1);
         var2.append(" is not an active fragment of FragmentManager ");
         var2.append(this);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   void setSpecialEffectsControllerFactory(SpecialEffectsControllerFactory var1) {
      this.mSpecialEffectsControllerFactory = var1;
   }

   public void setStrictModePolicy(FragmentStrictMode.Policy var1) {
      this.mStrictModePolicy = var1;
   }

   void showFragment(Fragment var1) {
      if (isLoggingEnabled(2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("show: ");
         var2.append(var1);
         Log.v("FragmentManager", var2.toString());
      }

      if (var1.mHidden) {
         var1.mHidden = false;
         var1.mHiddenChanged ^= true;
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(128);
      var1.append("FragmentManager{");
      var1.append(Integer.toHexString(System.identityHashCode(this)));
      var1.append(" in ");
      Fragment var2 = this.mParent;
      if (var2 != null) {
         var1.append(var2.getClass().getSimpleName());
         var1.append("{");
         var1.append(Integer.toHexString(System.identityHashCode(this.mParent)));
         var1.append("}");
      } else {
         FragmentHostCallback var3 = this.mHost;
         if (var3 != null) {
            var1.append(var3.getClass().getSimpleName());
            var1.append("{");
            var1.append(Integer.toHexString(System.identityHashCode(this.mHost)));
            var1.append("}");
         } else {
            var1.append("null");
         }
      }

      var1.append("}}");
      return var1.toString();
   }

   public void unregisterFragmentLifecycleCallbacks(FragmentManager.FragmentLifecycleCallbacks var1) {
      this.mLifecycleCallbacksDispatcher.unregisterFragmentLifecycleCallbacks(var1);
   }

   public interface BackStackEntry {
      @Deprecated
      CharSequence getBreadCrumbShortTitle();

      @Deprecated
      int getBreadCrumbShortTitleRes();

      @Deprecated
      CharSequence getBreadCrumbTitle();

      @Deprecated
      int getBreadCrumbTitleRes();

      int getId();

      String getName();
   }

   private class ClearBackStackState implements FragmentManager.OpGenerator {
      private final String mName;
      final FragmentManager this$0;

      ClearBackStackState(FragmentManager var1, String var2) {
         this.this$0 = var1;
         this.mName = var2;
      }

      @Override
      public boolean generateOps(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
         return this.this$0.clearBackStackState(var1, var2, this.mName);
      }
   }

   static class FragmentIntentSenderContract extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
      public Intent createIntent(Context var1, IntentSenderRequest var2) {
         Intent var3 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
         Intent var5 = var2.getFillInIntent();
         IntentSenderRequest var6 = var2;
         if (var5 != null) {
            Bundle var4 = var5.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            var6 = var2;
            if (var4 != null) {
               var3.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", var4);
               var5.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
               var6 = var2;
               if (var5.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                  var6 = new IntentSenderRequest.Builder(var2.getIntentSender())
                     .setFillInIntent(null)
                     .setFlags(var2.getFlagsValues(), var2.getFlagsMask())
                     .build();
               }
            }
         }

         var3.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", var6);
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var7 = new StringBuilder();
            var7.append("CreateIntent created the following intent: ");
            var7.append(var3);
            Log.v("FragmentManager", var7.toString());
         }

         return var3;
      }

      public ActivityResult parseResult(int var1, Intent var2) {
         return new ActivityResult(var1, var2);
      }
   }

   public abstract static class FragmentLifecycleCallbacks {
      @Deprecated
      public void onFragmentActivityCreated(FragmentManager var1, Fragment var2, Bundle var3) {
      }

      public void onFragmentAttached(FragmentManager var1, Fragment var2, Context var3) {
      }

      public void onFragmentCreated(FragmentManager var1, Fragment var2, Bundle var3) {
      }

      public void onFragmentDestroyed(FragmentManager var1, Fragment var2) {
      }

      public void onFragmentDetached(FragmentManager var1, Fragment var2) {
      }

      public void onFragmentPaused(FragmentManager var1, Fragment var2) {
      }

      public void onFragmentPreAttached(FragmentManager var1, Fragment var2, Context var3) {
      }

      public void onFragmentPreCreated(FragmentManager var1, Fragment var2, Bundle var3) {
      }

      public void onFragmentResumed(FragmentManager var1, Fragment var2) {
      }

      public void onFragmentSaveInstanceState(FragmentManager var1, Fragment var2, Bundle var3) {
      }

      public void onFragmentStarted(FragmentManager var1, Fragment var2) {
      }

      public void onFragmentStopped(FragmentManager var1, Fragment var2) {
      }

      public void onFragmentViewCreated(FragmentManager var1, Fragment var2, View var3, Bundle var4) {
      }

      public void onFragmentViewDestroyed(FragmentManager var1, Fragment var2) {
      }
   }

   static class LaunchedFragmentInfo implements Parcelable {
      public static final Creator<FragmentManager.LaunchedFragmentInfo> CREATOR = new Creator<FragmentManager.LaunchedFragmentInfo>() {
         public FragmentManager.LaunchedFragmentInfo createFromParcel(Parcel var1) {
            return new FragmentManager.LaunchedFragmentInfo(var1);
         }

         public FragmentManager.LaunchedFragmentInfo[] newArray(int var1) {
            return new FragmentManager.LaunchedFragmentInfo[var1];
         }
      };
      int mRequestCode;
      String mWho;

      LaunchedFragmentInfo(Parcel var1) {
         this.mWho = var1.readString();
         this.mRequestCode = var1.readInt();
      }

      LaunchedFragmentInfo(String var1, int var2) {
         this.mWho = var1;
         this.mRequestCode = var2;
      }

      public int describeContents() {
         return 0;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeString(this.mWho);
         var1.writeInt(this.mRequestCode);
      }
   }

   private static class LifecycleAwareResultListener implements FragmentResultListener {
      private final Lifecycle mLifecycle;
      private final FragmentResultListener mListener;
      private final LifecycleEventObserver mObserver;

      LifecycleAwareResultListener(Lifecycle var1, FragmentResultListener var2, LifecycleEventObserver var3) {
         this.mLifecycle = var1;
         this.mListener = var2;
         this.mObserver = var3;
      }

      public boolean isAtLeast(Lifecycle.State var1) {
         return this.mLifecycle.getCurrentState().isAtLeast(var1);
      }

      @Override
      public void onFragmentResult(String var1, Bundle var2) {
         this.mListener.onFragmentResult(var1, var2);
      }

      public void removeObserver() {
         this.mLifecycle.removeObserver(this.mObserver);
      }
   }

   public interface OnBackStackChangedListener {
      void onBackStackChanged();
   }

   interface OpGenerator {
      boolean generateOps(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2);
   }

   private class PopBackStackState implements FragmentManager.OpGenerator {
      final int mFlags;
      final int mId;
      final String mName;
      final FragmentManager this$0;

      PopBackStackState(FragmentManager var1, String var2, int var3, int var4) {
         this.this$0 = var1;
         this.mName = var2;
         this.mId = var3;
         this.mFlags = var4;
      }

      @Override
      public boolean generateOps(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
         return this.this$0.mPrimaryNav != null
               && this.mId < 0
               && this.mName == null
               && this.this$0.mPrimaryNav.getChildFragmentManager().popBackStackImmediate()
            ? false
            : this.this$0.popBackStackState(var1, var2, this.mName, this.mId, this.mFlags);
      }
   }

   private class RestoreBackStackState implements FragmentManager.OpGenerator {
      private final String mName;
      final FragmentManager this$0;

      RestoreBackStackState(FragmentManager var1, String var2) {
         this.this$0 = var1;
         this.mName = var2;
      }

      @Override
      public boolean generateOps(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
         return this.this$0.restoreBackStackState(var1, var2, this.mName);
      }
   }

   private class SaveBackStackState implements FragmentManager.OpGenerator {
      private final String mName;
      final FragmentManager this$0;

      SaveBackStackState(FragmentManager var1, String var2) {
         this.this$0 = var1;
         this.mName = var2;
      }

      @Override
      public boolean generateOps(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
         return this.this$0.saveBackStackState(var1, var2, this.mName);
      }
   }
}
