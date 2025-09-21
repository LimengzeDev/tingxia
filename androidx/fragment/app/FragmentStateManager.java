package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources.NotFoundException;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.OnAttachStateChangeListener;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.ViewModelStoreOwner;

class FragmentStateManager {
   private static final String TAG = "FragmentManager";
   private static final String TARGET_REQUEST_CODE_STATE_TAG = "android:target_req_state";
   private static final String TARGET_STATE_TAG = "android:target_state";
   private static final String USER_VISIBLE_HINT_TAG = "android:user_visible_hint";
   private static final String VIEW_REGISTRY_STATE_TAG = "android:view_registry_state";
   private static final String VIEW_STATE_TAG = "android:view_state";
   private final FragmentLifecycleCallbacksDispatcher mDispatcher;
   private final Fragment mFragment;
   private int mFragmentManagerState;
   private final FragmentStore mFragmentStore;
   private boolean mMovingToState = false;

   FragmentStateManager(FragmentLifecycleCallbacksDispatcher var1, FragmentStore var2, Fragment var3) {
      this.mFragmentManagerState = -1;
      this.mDispatcher = var1;
      this.mFragmentStore = var2;
      this.mFragment = var3;
   }

   FragmentStateManager(FragmentLifecycleCallbacksDispatcher var1, FragmentStore var2, Fragment var3, FragmentState var4) {
      this.mFragmentManagerState = -1;
      this.mDispatcher = var1;
      this.mFragmentStore = var2;
      this.mFragment = var3;
      var3.mSavedViewState = null;
      var3.mSavedViewRegistryState = null;
      var3.mBackStackNesting = 0;
      var3.mInLayout = false;
      var3.mAdded = false;
      String var5;
      if (var3.mTarget != null) {
         var5 = var3.mTarget.mWho;
      } else {
         var5 = null;
      }

      var3.mTargetWho = var5;
      var3.mTarget = null;
      if (var4.mSavedFragmentState != null) {
         var3.mSavedFragmentState = var4.mSavedFragmentState;
      } else {
         var3.mSavedFragmentState = new Bundle();
      }
   }

   FragmentStateManager(FragmentLifecycleCallbacksDispatcher var1, FragmentStore var2, ClassLoader var3, FragmentFactory var4, FragmentState var5) {
      this.mFragmentManagerState = -1;
      this.mDispatcher = var1;
      this.mFragmentStore = var2;
      Fragment var6 = var5.instantiate(var4, var3);
      this.mFragment = var6;
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Instantiated fragment ");
         var7.append(var6);
         Log.v("FragmentManager", var7.toString());
      }
   }

   private boolean isFragmentViewChild(View var1) {
      if (var1 == this.mFragment.mView) {
         return true;
      } else {
         for (ViewParent var2 = var1.getParent(); var2 != null; var2 = var2.getParent()) {
            if (var2 == this.mFragment.mView) {
               return true;
            }
         }

         return false;
      }
   }

   private Bundle saveBasicState() {
      Bundle var2 = new Bundle();
      this.mFragment.performSaveInstanceState(var2);
      this.mDispatcher.dispatchOnFragmentSaveInstanceState(this.mFragment, var2, false);
      Bundle var1 = var2;
      if (var2.isEmpty()) {
         var1 = null;
      }

      if (this.mFragment.mView != null) {
         this.saveViewState();
      }

      var2 = var1;
      if (this.mFragment.mSavedViewState != null) {
         var2 = var1;
         if (var1 == null) {
            var2 = new Bundle();
         }

         var2.putSparseParcelableArray("android:view_state", this.mFragment.mSavedViewState);
      }

      var1 = var2;
      if (this.mFragment.mSavedViewRegistryState != null) {
         var1 = var2;
         if (var2 == null) {
            var1 = new Bundle();
         }

         var1.putBundle("android:view_registry_state", this.mFragment.mSavedViewRegistryState);
      }

      var2 = var1;
      if (!this.mFragment.mUserVisibleHint) {
         var2 = var1;
         if (var1 == null) {
            var2 = new Bundle();
         }

         var2.putBoolean("android:user_visible_hint", this.mFragment.mUserVisibleHint);
      }

      return var2;
   }

   void activityCreated() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("moveto ACTIVITY_CREATED: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      Fragment var3 = this.mFragment;
      var3.performActivityCreated(var3.mSavedFragmentState);
      FragmentLifecycleCallbacksDispatcher var4 = this.mDispatcher;
      Fragment var2 = this.mFragment;
      var4.dispatchOnFragmentActivityCreated(var2, var2.mSavedFragmentState, false);
   }

   void addViewToContainer() {
      int var1 = this.mFragmentStore.findFragmentIndexInContainer(this.mFragment);
      this.mFragment.mContainer.addView(this.mFragment.mView, var1);
   }

   void attach() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("moveto ATTACHED: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      Fragment var2 = this.mFragment.mTarget;
      FragmentStateManager var3 = null;
      if (var2 != null) {
         var3 = this.mFragmentStore.getFragmentStateManager(this.mFragment.mTarget.mWho);
         if (var3 == null) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Fragment ");
            var4.append(this.mFragment);
            var4.append(" declared target fragment ");
            var4.append(this.mFragment.mTarget);
            var4.append(" that does not belong to this FragmentManager!");
            throw new IllegalStateException(var4.toString());
         }

         var2 = this.mFragment;
         var2.mTargetWho = var2.mTarget.mWho;
         this.mFragment.mTarget = null;
      } else if (this.mFragment.mTargetWho != null) {
         var3 = this.mFragmentStore.getFragmentStateManager(this.mFragment.mTargetWho);
         if (var3 == null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Fragment ");
            var7.append(this.mFragment);
            var7.append(" declared target fragment ");
            var7.append(this.mFragment.mTargetWho);
            var7.append(" that does not belong to this FragmentManager!");
            throw new IllegalStateException(var7.toString());
         }
      }

      if (var3 != null) {
         var3.moveToExpectedState();
      }

      Fragment var5 = this.mFragment;
      var5.mHost = var5.mFragmentManager.getHost();
      Fragment var6 = this.mFragment;
      var6.mParentFragment = var6.mFragmentManager.getParent();
      this.mDispatcher.dispatchOnFragmentPreAttached(this.mFragment, false);
      this.mFragment.performAttach();
      this.mDispatcher.dispatchOnFragmentAttached(this.mFragment, false);
   }

   int computeExpectedState() {
      if (this.mFragment.mFragmentManager == null) {
         return this.mFragment.mState;
      } else {
         int var1 = this.mFragmentManagerState;
         int var3 = <unrepresentable>.$SwitchMap$androidx$lifecycle$Lifecycle$State[this.mFragment.mMaxState.ordinal()];
         int var2 = var1;
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     var2 = Math.min(var1, -1);
                  } else {
                     var2 = Math.min(var1, 0);
                  }
               } else {
                  var2 = Math.min(var1, 1);
               }
            } else {
               var2 = Math.min(var1, 5);
            }
         }

         var1 = var2;
         if (this.mFragment.mFromLayout) {
            if (this.mFragment.mInLayout) {
               var2 = Math.max(this.mFragmentManagerState, 2);
               var1 = var2;
               if (this.mFragment.mView != null) {
                  var1 = var2;
                  if (this.mFragment.mView.getParent() == null) {
                     var1 = Math.min(var2, 2);
                  }
               }
            } else if (this.mFragmentManagerState < 4) {
               var1 = Math.min(var2, this.mFragment.mState);
            } else {
               var1 = Math.min(var2, 1);
            }
         }

         var2 = var1;
         if (!this.mFragment.mAdded) {
            var2 = Math.min(var1, 1);
         }

         SpecialEffectsController.Operation.LifecycleImpact var4 = null;
         if (this.mFragment.mContainer != null) {
            var4 = SpecialEffectsController.getOrCreateController(this.mFragment.mContainer, this.mFragment.getParentFragmentManager())
               .getAwaitingCompletionLifecycleImpact(this);
         }

         if (var4 == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            var1 = Math.min(var2, 6);
         } else if (var4 == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            var1 = Math.max(var2, 3);
         } else {
            var1 = var2;
            if (this.mFragment.mRemoving) {
               if (this.mFragment.isInBackStack()) {
                  var1 = Math.min(var2, 1);
               } else {
                  var1 = Math.min(var2, -1);
               }
            }
         }

         var2 = var1;
         if (this.mFragment.mDeferStart) {
            var2 = var1;
            if (this.mFragment.mState < 5) {
               var2 = Math.min(var1, 4);
            }
         }

         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var10 = new StringBuilder();
            var10.append("computeExpectedState() of ");
            var10.append(var2);
            var10.append(" for ");
            var10.append(this.mFragment);
            Log.v("FragmentManager", var10.toString());
         }

         return var2;
      }
   }

   void create() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("moveto CREATED: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      if (!this.mFragment.mIsCreated) {
         FragmentLifecycleCallbacksDispatcher var2 = this.mDispatcher;
         Fragment var3 = this.mFragment;
         var2.dispatchOnFragmentPreCreated(var3, var3.mSavedFragmentState, false);
         var3 = this.mFragment;
         var3.performCreate(var3.mSavedFragmentState);
         FragmentLifecycleCallbacksDispatcher var5 = this.mDispatcher;
         Fragment var7 = this.mFragment;
         var5.dispatchOnFragmentCreated(var7, var7.mSavedFragmentState, false);
      } else {
         Fragment var6 = this.mFragment;
         var6.restoreChildFragmentState(var6.mSavedFragmentState);
         this.mFragment.mState = 1;
      }
   }

   void createView() {
      if (!this.mFragment.mFromLayout) {
         if (FragmentManager.isLoggingEnabled(3)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("moveto CREATE_VIEW: ");
            var3.append(this.mFragment);
            Log.d("FragmentManager", var3.toString());
         }

         Fragment var7 = this.mFragment;
         LayoutInflater var5 = var7.performGetLayoutInflater(var7.mSavedFragmentState);
         ViewGroup var8 = null;
         if (this.mFragment.mContainer != null) {
            var8 = this.mFragment.mContainer;
         } else if (this.mFragment.mContainerId != 0) {
            if (this.mFragment.mContainerId == -1) {
               StringBuilder var13 = new StringBuilder();
               var13.append("Cannot create fragment ");
               var13.append(this.mFragment);
               var13.append(" for a container view with no id");
               throw new IllegalArgumentException(var13.toString());
            }

            ViewGroup var4 = (ViewGroup)this.mFragment.mFragmentManager.getContainer().onFindViewById(this.mFragment.mContainerId);
            if (var4 == null) {
               if (!this.mFragment.mRestored) {
                  try {
                     var9 = this.mFragment.getResources().getResourceName(this.mFragment.mContainerId);
                  } catch (NotFoundException var6) {
                     var9 = "unknown";
                  }

                  StringBuilder var14 = new StringBuilder();
                  var14.append("No view found for id 0x");
                  var14.append(Integer.toHexString(this.mFragment.mContainerId));
                  var14.append(" (");
                  var14.append(var9);
                  var14.append(") for fragment ");
                  var14.append(this.mFragment);
                  throw new IllegalArgumentException(var14.toString());
               }

               var8 = var4;
            } else {
               var8 = var4;
               if (!(var4 instanceof FragmentContainerView)) {
                  FragmentStrictMode.onWrongFragmentContainer(this.mFragment, var4);
                  var8 = var4;
               }
            }
         }

         this.mFragment.mContainer = var8;
         Fragment var15 = this.mFragment;
         var15.performCreateView(var5, var8, var15.mSavedFragmentState);
         if (this.mFragment.mView != null) {
            this.mFragment.mView.setSaveFromParentEnabled(false);
            this.mFragment.mView.setTag(R.id.fragment_container_view_tag, this.mFragment);
            if (var8 != null) {
               this.addViewToContainer();
            }

            if (this.mFragment.mHidden) {
               this.mFragment.mView.setVisibility(8);
            }

            if (ViewCompat.isAttachedToWindow(this.mFragment.mView)) {
               ViewCompat.requestApplyInsets(this.mFragment.mView);
            } else {
               View var10 = this.mFragment.mView;
               var10.addOnAttachStateChangeListener(new OnAttachStateChangeListener(this, var10) {
                  final FragmentStateManager this$0;
                  final View val$fragmentView;

                  {
                     this.this$0 = var1;
                     this.val$fragmentView = var2;
                  }

                  public void onViewAttachedToWindow(View var1) {
                     this.val$fragmentView.removeOnAttachStateChangeListener(this);
                     ViewCompat.requestApplyInsets(this.val$fragmentView);
                  }

                  public void onViewDetachedFromWindow(View var1) {
                  }
               });
            }

            this.mFragment.performViewCreated();
            FragmentLifecycleCallbacksDispatcher var16 = this.mDispatcher;
            var7 = this.mFragment;
            var16.dispatchOnFragmentViewCreated(var7, var7.mView, this.mFragment.mSavedFragmentState, false);
            int var2 = this.mFragment.mView.getVisibility();
            float var1 = this.mFragment.mView.getAlpha();
            this.mFragment.setPostOnViewCreatedAlpha(var1);
            if (this.mFragment.mContainer != null && var2 == 0) {
               View var12 = this.mFragment.mView.findFocus();
               if (var12 != null) {
                  this.mFragment.setFocusedView(var12);
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var17 = new StringBuilder();
                     var17.append("requestFocus: Saved focused view ");
                     var17.append(var12);
                     var17.append(" for Fragment ");
                     var17.append(this.mFragment);
                     Log.v("FragmentManager", var17.toString());
                  }
               }

               this.mFragment.mView.setAlpha(0.0F);
            }
         }

         this.mFragment.mState = 2;
      }
   }

   void destroy() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("movefrom CREATED: ");
         var5.append(this.mFragment);
         Log.d("FragmentManager", var5.toString());
      }

      boolean var4 = this.mFragment.mRemoving;
      boolean var3 = true;
      boolean var1;
      if (var4 && !this.mFragment.isInBackStack()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1 && !this.mFragment.mBeingSaved) {
         this.mFragmentStore.setSavedState(this.mFragment.mWho, null);
      }

      boolean var2;
      if (!var1 && !this.mFragmentStore.getNonConfig().shouldDestroy(this.mFragment)) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         FragmentHostCallback var7 = this.mFragment.mHost;
         if (var7 instanceof ViewModelStoreOwner) {
            var3 = this.mFragmentStore.getNonConfig().isCleared();
         } else if (var7.getContext() instanceof Activity) {
            var3 = true ^ ((Activity)var7.getContext()).isChangingConfigurations();
         }

         if (var1 && !this.mFragment.mBeingSaved || var3) {
            this.mFragmentStore.getNonConfig().clearNonConfigState(this.mFragment);
         }

         this.mFragment.performDestroy();
         this.mDispatcher.dispatchOnFragmentDestroyed(this.mFragment, false);

         for (FragmentStateManager var6 : this.mFragmentStore.getActiveFragmentStateManagers()) {
            if (var6 != null) {
               Fragment var11 = var6.getFragment();
               if (this.mFragment.mWho.equals(var11.mTargetWho)) {
                  var11.mTarget = this.mFragment;
                  var11.mTargetWho = null;
               }
            }
         }

         if (this.mFragment.mTargetWho != null) {
            Fragment var9 = this.mFragment;
            var9.mTarget = this.mFragmentStore.findActiveFragment(var9.mTargetWho);
         }

         this.mFragmentStore.makeInactive(this);
      } else {
         if (this.mFragment.mTargetWho != null) {
            Fragment var10 = this.mFragmentStore.findActiveFragment(this.mFragment.mTargetWho);
            if (var10 != null && var10.mRetainInstance) {
               this.mFragment.mTarget = var10;
            }
         }

         this.mFragment.mState = 0;
      }
   }

   void destroyFragmentView() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("movefrom CREATE_VIEW: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      if (this.mFragment.mContainer != null && this.mFragment.mView != null) {
         this.mFragment.mContainer.removeView(this.mFragment.mView);
      }

      this.mFragment.performDestroyView();
      this.mDispatcher.dispatchOnFragmentViewDestroyed(this.mFragment, false);
      this.mFragment.mContainer = null;
      this.mFragment.mView = null;
      this.mFragment.mViewLifecycleOwner = null;
      this.mFragment.mViewLifecycleOwnerLiveData.setValue(null);
      this.mFragment.mInLayout = false;
   }

   void detach() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("movefrom ATTACHED: ");
         var3.append(this.mFragment);
         Log.d("FragmentManager", var3.toString());
      }

      this.mFragment.performDetach();
      FragmentLifecycleCallbacksDispatcher var5 = this.mDispatcher;
      Fragment var4 = this.mFragment;
      boolean var2 = false;
      var5.dispatchOnFragmentDetached(var4, false);
      this.mFragment.mState = -1;
      this.mFragment.mHost = null;
      this.mFragment.mParentFragment = null;
      this.mFragment.mFragmentManager = null;
      boolean var1 = var2;
      if (this.mFragment.mRemoving) {
         var1 = var2;
         if (!this.mFragment.isInBackStack()) {
            var1 = true;
         }
      }

      if (var1 || this.mFragmentStore.getNonConfig().shouldDestroy(this.mFragment)) {
         if (FragmentManager.isLoggingEnabled(3)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("initState called for fragment: ");
            var6.append(this.mFragment);
            Log.d("FragmentManager", var6.toString());
         }

         this.mFragment.initState();
      }
   }

   void ensureInflatedView() {
      if (this.mFragment.mFromLayout && this.mFragment.mInLayout && !this.mFragment.mPerformedCreateView) {
         if (FragmentManager.isLoggingEnabled(3)) {
            StringBuilder var1 = new StringBuilder();
            var1.append("moveto CREATE_VIEW: ");
            var1.append(this.mFragment);
            Log.d("FragmentManager", var1.toString());
         }

         Fragment var3 = this.mFragment;
         var3.performCreateView(var3.performGetLayoutInflater(var3.mSavedFragmentState), null, this.mFragment.mSavedFragmentState);
         if (this.mFragment.mView != null) {
            this.mFragment.mView.setSaveFromParentEnabled(false);
            this.mFragment.mView.setTag(R.id.fragment_container_view_tag, this.mFragment);
            if (this.mFragment.mHidden) {
               this.mFragment.mView.setVisibility(8);
            }

            this.mFragment.performViewCreated();
            FragmentLifecycleCallbacksDispatcher var4 = this.mDispatcher;
            Fragment var2 = this.mFragment;
            var4.dispatchOnFragmentViewCreated(var2, var2.mView, this.mFragment.mSavedFragmentState, false);
            this.mFragment.mState = 2;
         }
      }
   }

   Fragment getFragment() {
      return this.mFragment;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void moveToExpectedState() {
      if (this.mMovingToState) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var1065 = new StringBuilder();
            var1065.append("Ignoring re-entrant call to moveToExpectedState() for ");
            var1065.append(this.getFragment());
            Log.v("FragmentManager", var1065.toString());
         }
      } else {
         label6273: {
            Throwable var10000;
            label6287: {
               try {
                  this.mMovingToState = true;
               } catch (Throwable var1059) {
                  var10000 = var1059;
                  boolean var10001 = false;
                  break label6287;
               }

               boolean var1 = false;

               while (true) {
                  label6265: {
                     label6264: {
                        label6263: {
                           label6262: {
                              label6261: {
                                 label6260: {
                                    label6259: {
                                       label6279: {
                                          label6280: {
                                             try {
                                                int var2 = this.computeExpectedState();
                                                if (var2 == this.mFragment.mState) {
                                                   break;
                                                }

                                                if (var2 > this.mFragment.mState) {
                                                   switch (this.mFragment.mState + 1) {
                                                      case 0:
                                                         break label6264;
                                                      case 1:
                                                         break label6263;
                                                      case 2:
                                                         break label6262;
                                                      case 3:
                                                         break label6261;
                                                      case 4:
                                                         break label6280;
                                                      case 5:
                                                         break label6260;
                                                      case 6:
                                                         break label6259;
                                                      case 7:
                                                         break label6279;
                                                      default:
                                                         break label6265;
                                                   }
                                                }
                                             } catch (Throwable var1058) {
                                                var10000 = var1058;
                                                boolean var1066 = false;
                                                break label6287;
                                             }

                                             label6231: {
                                                label6230: {
                                                   label6229: {
                                                      label6228: {
                                                         label6227: {
                                                            label6288: {
                                                               label6283: {
                                                                  try {
                                                                     switch (this.mFragment.mState - 1) {
                                                                        case -1:
                                                                           break label6231;
                                                                        case 0:
                                                                           break;
                                                                        case 1:
                                                                           break label6230;
                                                                        case 2:
                                                                           break label6229;
                                                                        case 3:
                                                                           break label6283;
                                                                        case 4:
                                                                           break label6228;
                                                                        case 5:
                                                                           break label6227;
                                                                        case 6:
                                                                           break label6288;
                                                                        default:
                                                                           break label6265;
                                                                     }
                                                                  } catch (Throwable var1057) {
                                                                     var10000 = var1057;
                                                                     boolean var1067 = false;
                                                                     break label6287;
                                                                  }

                                                                  try {
                                                                     if (this.mFragment.mBeingSaved
                                                                        && this.mFragmentStore.getSavedState(this.mFragment.mWho) == null) {
                                                                        this.saveState();
                                                                     }
                                                                  } catch (Throwable var1056) {
                                                                     var10000 = var1056;
                                                                     boolean var1078 = false;
                                                                     break label6287;
                                                                  }

                                                                  try {
                                                                     this.destroy();
                                                                     break label6265;
                                                                  } catch (Throwable var1036) {
                                                                     var10000 = var1036;
                                                                     boolean var1079 = false;
                                                                     break label6287;
                                                                  }
                                                               }

                                                               try {
                                                                  if (FragmentManager.isLoggingEnabled(3)) {
                                                                     StringBuilder var3 = new StringBuilder();
                                                                     var3.append("movefrom ACTIVITY_CREATED: ");
                                                                     var3.append(this.mFragment);
                                                                     Log.d("FragmentManager", var3.toString());
                                                                  }
                                                               } catch (Throwable var1041) {
                                                                  var10000 = var1041;
                                                                  boolean var1071 = false;
                                                                  break label6287;
                                                               }

                                                               label6196: {
                                                                  try {
                                                                     if (this.mFragment.mBeingSaved) {
                                                                        this.saveState();
                                                                        break label6196;
                                                                     }
                                                                  } catch (Throwable var1055) {
                                                                     var10000 = var1055;
                                                                     boolean var1072 = false;
                                                                     break label6287;
                                                                  }

                                                                  try {
                                                                     if (this.mFragment.mView != null && this.mFragment.mSavedViewState == null) {
                                                                        this.saveViewState();
                                                                     }
                                                                  } catch (Throwable var1040) {
                                                                     var10000 = var1040;
                                                                     boolean var1073 = false;
                                                                     break label6287;
                                                                  }
                                                               }

                                                               try {
                                                                  if (this.mFragment.mView != null && this.mFragment.mContainer != null) {
                                                                     SpecialEffectsController.getOrCreateController(
                                                                           this.mFragment.mContainer, this.mFragment.getParentFragmentManager()
                                                                        )
                                                                        .enqueueRemove(this);
                                                                  }
                                                               } catch (Throwable var1054) {
                                                                  var10000 = var1054;
                                                                  boolean var1074 = false;
                                                                  break label6287;
                                                               }

                                                               try {
                                                                  this.mFragment.mState = 3;
                                                                  break label6265;
                                                               } catch (Throwable var1039) {
                                                                  var10000 = var1039;
                                                                  boolean var1075 = false;
                                                                  break label6287;
                                                               }
                                                            }

                                                            try {
                                                               this.pause();
                                                               break label6265;
                                                            } catch (Throwable var1044) {
                                                               var10000 = var1044;
                                                               boolean var1068 = false;
                                                               break label6287;
                                                            }
                                                         }

                                                         try {
                                                            this.mFragment.mState = 5;
                                                            break label6265;
                                                         } catch (Throwable var1043) {
                                                            var10000 = var1043;
                                                            boolean var1069 = false;
                                                            break label6287;
                                                         }
                                                      }

                                                      try {
                                                         this.stop();
                                                         break label6265;
                                                      } catch (Throwable var1042) {
                                                         var10000 = var1042;
                                                         boolean var1070 = false;
                                                         break label6287;
                                                      }
                                                   }

                                                   try {
                                                      this.mFragment.mInLayout = false;
                                                      this.mFragment.mState = 2;
                                                      break label6265;
                                                   } catch (Throwable var1038) {
                                                      var10000 = var1038;
                                                      boolean var1076 = false;
                                                      break label6287;
                                                   }
                                                }

                                                try {
                                                   this.destroyFragmentView();
                                                   this.mFragment.mState = 1;
                                                   break label6265;
                                                } catch (Throwable var1037) {
                                                   var10000 = var1037;
                                                   boolean var1077 = false;
                                                   break label6287;
                                                }
                                             }

                                             try {
                                                this.detach();
                                                break label6265;
                                             } catch (Throwable var1035) {
                                                var10000 = var1035;
                                                boolean var1080 = false;
                                                break label6287;
                                             }
                                          }

                                          try {
                                             if (this.mFragment.mView != null && this.mFragment.mContainer != null) {
                                                SpecialEffectsController.getOrCreateController(
                                                      this.mFragment.mContainer, this.mFragment.getParentFragmentManager()
                                                   )
                                                   .enqueueAdd(SpecialEffectsController.Operation.State.from(this.mFragment.mView.getVisibility()), this);
                                             }
                                          } catch (Throwable var1053) {
                                             var10000 = var1053;
                                             boolean var1084 = false;
                                             break label6287;
                                          }

                                          try {
                                             this.mFragment.mState = 4;
                                             break label6265;
                                          } catch (Throwable var1049) {
                                             var10000 = var1049;
                                             boolean var1085 = false;
                                             break label6287;
                                          }
                                       }

                                       try {
                                          this.resume();
                                          break label6265;
                                       } catch (Throwable var1052) {
                                          var10000 = var1052;
                                          boolean var1081 = false;
                                          break label6287;
                                       }
                                    }

                                    try {
                                       this.mFragment.mState = 6;
                                       break label6265;
                                    } catch (Throwable var1051) {
                                       var10000 = var1051;
                                       boolean var1082 = false;
                                       break label6287;
                                    }
                                 }

                                 try {
                                    this.start();
                                    break label6265;
                                 } catch (Throwable var1050) {
                                    var10000 = var1050;
                                    boolean var1083 = false;
                                    break label6287;
                                 }
                              }

                              try {
                                 this.activityCreated();
                                 break label6265;
                              } catch (Throwable var1048) {
                                 var10000 = var1048;
                                 boolean var1086 = false;
                                 break label6287;
                              }
                           }

                           try {
                              this.ensureInflatedView();
                              this.createView();
                              break label6265;
                           } catch (Throwable var1047) {
                              var10000 = var1047;
                              boolean var1087 = false;
                              break label6287;
                           }
                        }

                        try {
                           this.create();
                           break label6265;
                        } catch (Throwable var1046) {
                           var10000 = var1046;
                           boolean var1088 = false;
                           break label6287;
                        }
                     }

                     try {
                        this.attach();
                     } catch (Throwable var1045) {
                        var10000 = var1045;
                        boolean var1089 = false;
                        break label6287;
                     }
                  }

                  var1 = true;
               }

               label6157:
               if (!var1) {
                  try {
                     if (this.mFragment.mState != -1 || !this.mFragment.mRemoving || this.mFragment.isInBackStack() || this.mFragment.mBeingSaved) {
                        break label6157;
                     }

                     if (FragmentManager.isLoggingEnabled(3)) {
                        StringBuilder var1060 = new StringBuilder();
                        var1060.append("Cleaning up state of never attached fragment: ");
                        var1060.append(this.mFragment);
                        Log.d("FragmentManager", var1060.toString());
                     }
                  } catch (Throwable var1034) {
                     var10000 = var1034;
                     boolean var1090 = false;
                     break label6287;
                  }

                  try {
                     this.mFragmentStore.getNonConfig().clearNonConfigState(this.mFragment);
                     this.mFragmentStore.makeInactive(this);
                     if (FragmentManager.isLoggingEnabled(3)) {
                        StringBuilder var1061 = new StringBuilder();
                        var1061.append("initState called for fragment: ");
                        var1061.append(this.mFragment);
                        Log.d("FragmentManager", var1061.toString());
                     }
                  } catch (Throwable var1033) {
                     var10000 = var1033;
                     boolean var1091 = false;
                     break label6287;
                  }

                  try {
                     this.mFragment.initState();
                  } catch (Throwable var1032) {
                     var10000 = var1032;
                     boolean var1092 = false;
                     break label6287;
                  }
               }

               label6136: {
                  SpecialEffectsController var1062;
                  try {
                     if (!this.mFragment.mHiddenChanged) {
                        break label6273;
                     }

                     if (this.mFragment.mView == null || this.mFragment.mContainer == null) {
                        break label6136;
                     }

                     var1062 = SpecialEffectsController.getOrCreateController(this.mFragment.mContainer, this.mFragment.getParentFragmentManager());
                     if (this.mFragment.mHidden) {
                        var1062.enqueueHide(this);
                        break label6136;
                     }
                  } catch (Throwable var1031) {
                     var10000 = var1031;
                     boolean var1093 = false;
                     break label6287;
                  }

                  try {
                     var1062.enqueueShow(this);
                  } catch (Throwable var1030) {
                     var10000 = var1030;
                     boolean var1094 = false;
                     break label6287;
                  }
               }

               try {
                  if (this.mFragment.mFragmentManager != null) {
                     this.mFragment.mFragmentManager.invalidateMenuForFragment(this.mFragment);
                  }
               } catch (Throwable var1029) {
                  var10000 = var1029;
                  boolean var1095 = false;
                  break label6287;
               }

               label6119:
               try {
                  this.mFragment.mHiddenChanged = false;
                  Fragment var1064 = this.mFragment;
                  var1064.onHiddenChanged(var1064.mHidden);
                  this.mFragment.mChildFragmentManager.dispatchOnHiddenChanged();
                  break label6273;
               } catch (Throwable var1028) {
                  var10000 = var1028;
                  boolean var1096 = false;
                  break label6119;
               }
            }

            Throwable var1063 = var10000;
            this.mMovingToState = false;
            throw var1063;
         }

         this.mMovingToState = false;
      }
   }

   void pause() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("movefrom RESUMED: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      this.mFragment.performPause();
      this.mDispatcher.dispatchOnFragmentPaused(this.mFragment, false);
   }

   void restoreState(ClassLoader var1) {
      if (this.mFragment.mSavedFragmentState != null) {
         this.mFragment.mSavedFragmentState.setClassLoader(var1);
         Fragment var2 = this.mFragment;
         var2.mSavedViewState = var2.mSavedFragmentState.getSparseParcelableArray("android:view_state");
         Fragment var3 = this.mFragment;
         var3.mSavedViewRegistryState = var3.mSavedFragmentState.getBundle("android:view_registry_state");
         Fragment var4 = this.mFragment;
         var4.mTargetWho = var4.mSavedFragmentState.getString("android:target_state");
         if (this.mFragment.mTargetWho != null) {
            Fragment var5 = this.mFragment;
            var5.mTargetRequestCode = var5.mSavedFragmentState.getInt("android:target_req_state", 0);
         }

         if (this.mFragment.mSavedUserVisibleHint != null) {
            Fragment var6 = this.mFragment;
            var6.mUserVisibleHint = var6.mSavedUserVisibleHint;
            this.mFragment.mSavedUserVisibleHint = null;
         } else {
            Fragment var7 = this.mFragment;
            var7.mUserVisibleHint = var7.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
         }

         if (!this.mFragment.mUserVisibleHint) {
            this.mFragment.mDeferStart = true;
         }
      }
   }

   void resume() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("moveto RESUMED: ");
         var2.append(this.mFragment);
         Log.d("FragmentManager", var2.toString());
      }

      View var4 = this.mFragment.getFocusedView();
      if (var4 != null && this.isFragmentViewChild(var4)) {
         boolean var1 = var4.requestFocus();
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("requestFocus: Restoring focused view ");
            var3.append(var4);
            var3.append(" ");
            String var5;
            if (var1) {
               var5 = "succeeded";
            } else {
               var5 = "failed";
            }

            var3.append(var5);
            var3.append(" on Fragment ");
            var3.append(this.mFragment);
            var3.append(" resulting in focused view ");
            var3.append(this.mFragment.mView.findFocus());
            Log.v("FragmentManager", var3.toString());
         }
      }

      this.mFragment.setFocusedView(null);
      this.mFragment.performResume();
      this.mDispatcher.dispatchOnFragmentResumed(this.mFragment, false);
      this.mFragment.mSavedFragmentState = null;
      this.mFragment.mSavedViewState = null;
      this.mFragment.mSavedViewRegistryState = null;
   }

   Fragment.SavedState saveInstanceState() {
      int var1 = this.mFragment.mState;
      Object var3 = null;
      Fragment.SavedState var2 = (Fragment.SavedState)var3;
      if (var1 > -1) {
         Bundle var4 = this.saveBasicState();
         var2 = (Fragment.SavedState)var3;
         if (var4 != null) {
            var2 = new Fragment.SavedState(var4);
         }
      }

      return var2;
   }

   void saveState() {
      FragmentState var1 = new FragmentState(this.mFragment);
      if (this.mFragment.mState > -1 && var1.mSavedFragmentState == null) {
         var1.mSavedFragmentState = this.saveBasicState();
         if (this.mFragment.mTargetWho != null) {
            if (var1.mSavedFragmentState == null) {
               var1.mSavedFragmentState = new Bundle();
            }

            var1.mSavedFragmentState.putString("android:target_state", this.mFragment.mTargetWho);
            if (this.mFragment.mTargetRequestCode != 0) {
               var1.mSavedFragmentState.putInt("android:target_req_state", this.mFragment.mTargetRequestCode);
            }
         }
      } else {
         var1.mSavedFragmentState = this.mFragment.mSavedFragmentState;
      }

      this.mFragmentStore.setSavedState(this.mFragment.mWho, var1);
   }

   void saveViewState() {
      if (this.mFragment.mView != null) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Saving view state for fragment ");
            var1.append(this.mFragment);
            var1.append(" with view ");
            var1.append(this.mFragment.mView);
            Log.v("FragmentManager", var1.toString());
         }

         SparseArray var2 = new SparseArray();
         this.mFragment.mView.saveHierarchyState(var2);
         if (var2.size() > 0) {
            this.mFragment.mSavedViewState = var2;
         }

         Bundle var3 = new Bundle();
         this.mFragment.mViewLifecycleOwner.performSave(var3);
         if (!var3.isEmpty()) {
            this.mFragment.mSavedViewRegistryState = var3;
         }
      }
   }

   void setFragmentManagerState(int var1) {
      this.mFragmentManagerState = var1;
   }

   void start() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("moveto STARTED: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      this.mFragment.performStart();
      this.mDispatcher.dispatchOnFragmentStarted(this.mFragment, false);
   }

   void stop() {
      if (FragmentManager.isLoggingEnabled(3)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("movefrom STARTED: ");
         var1.append(this.mFragment);
         Log.d("FragmentManager", var1.toString());
      }

      this.mFragment.performStop();
      this.mDispatcher.dispatchOnFragmentStopped(this.mFragment, false);
   }
}
