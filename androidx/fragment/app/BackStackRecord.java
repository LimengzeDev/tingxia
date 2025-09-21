package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;

final class BackStackRecord extends FragmentTransaction implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {
   private static final String TAG = "FragmentManager";
   boolean mBeingSaved;
   boolean mCommitted;
   int mIndex;
   final FragmentManager mManager;

   BackStackRecord(BackStackRecord var1) {
      FragmentFactory var3 = var1.mManager.getFragmentFactory();
      ClassLoader var2;
      if (var1.mManager.getHost() != null) {
         var2 = var1.mManager.getHost().getContext().getClassLoader();
      } else {
         var2 = null;
      }

      super(var3, var2, var1);
      this.mIndex = -1;
      this.mBeingSaved = false;
      this.mManager = var1.mManager;
      this.mCommitted = var1.mCommitted;
      this.mIndex = var1.mIndex;
      this.mBeingSaved = var1.mBeingSaved;
   }

   BackStackRecord(FragmentManager var1) {
      FragmentFactory var3 = var1.getFragmentFactory();
      ClassLoader var2;
      if (var1.getHost() != null) {
         var2 = var1.getHost().getContext().getClassLoader();
      } else {
         var2 = null;
      }

      super(var3, var2);
      this.mIndex = -1;
      this.mBeingSaved = false;
      this.mManager = var1;
   }

   void bumpBackStackNesting(int var1) {
      if (this.mAddToBackStack) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Bump nesting in ");
            var4.append(this);
            var4.append(" by ");
            var4.append(var1);
            Log.v("FragmentManager", var4.toString());
         }

         int var3 = this.mOps.size();

         for (int var2 = 0; var2 < var3; var2++) {
            FragmentTransaction.Op var6 = this.mOps.get(var2);
            if (var6.mFragment != null) {
               Fragment var5 = var6.mFragment;
               var5.mBackStackNesting += var1;
               if (FragmentManager.isLoggingEnabled(2)) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Bump nesting of ");
                  var7.append(var6.mFragment);
                  var7.append(" to ");
                  var7.append(var6.mFragment.mBackStackNesting);
                  Log.v("FragmentManager", var7.toString());
               }
            }
         }
      }
   }

   void collapseOps() {
      int var1 = this.mOps.size() - 1;

      while (var1 >= 0) {
         FragmentTransaction.Op var5 = this.mOps.get(var1);
         int var2;
         if (!var5.mFromExpandedOp) {
            var2 = var1;
         } else if (var5.mCmd == 8) {
            var5.mFromExpandedOp = false;
            this.mOps.remove(var1 - 1);
            var2 = var1 - 1;
         } else {
            int var4 = var5.mFragment.mContainerId;
            var5.mCmd = 2;
            var5.mFromExpandedOp = false;
            int var3 = var1 - 1;

            while (true) {
               var2 = var1;
               if (var3 < 0) {
                  break;
               }

               var5 = this.mOps.get(var3);
               var2 = var1;
               if (var5.mFromExpandedOp) {
                  var2 = var1;
                  if (var5.mFragment.mContainerId == var4) {
                     this.mOps.remove(var3);
                     var2 = var1 - 1;
                  }
               }

               var3--;
               var1 = var2;
            }
         }

         var1 = var2 - 1;
      }
   }

   @Override
   public int commit() {
      return this.commitInternal(false);
   }

   @Override
   public int commitAllowingStateLoss() {
      return this.commitInternal(true);
   }

   int commitInternal(boolean var1) {
      if (!this.mCommitted) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Commit: ");
            var2.append(this);
            Log.v("FragmentManager", var2.toString());
            PrintWriter var3 = new PrintWriter(new LogWriter("FragmentManager"));
            this.dump("  ", var3);
            var3.close();
         }

         this.mCommitted = true;
         if (this.mAddToBackStack) {
            this.mIndex = this.mManager.allocBackStackIndex();
         } else {
            this.mIndex = -1;
         }

         this.mManager.enqueueAction(this, var1);
         return this.mIndex;
      } else {
         throw new IllegalStateException("commit already called");
      }
   }

   @Override
   public void commitNow() {
      this.disallowAddToBackStack();
      this.mManager.execSingleAction(this, false);
   }

   @Override
   public void commitNowAllowingStateLoss() {
      this.disallowAddToBackStack();
      this.mManager.execSingleAction(this, true);
   }

   @Override
   public FragmentTransaction detach(Fragment var1) {
      if (var1.mFragmentManager != null && var1.mFragmentManager != this.mManager) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot detach Fragment attached to a different FragmentManager. Fragment ");
         var2.append(var1.toString());
         var2.append(" is already attached to a FragmentManager.");
         throw new IllegalStateException(var2.toString());
      } else {
         return super.detach(var1);
      }
   }

   @Override
   void doAddOp(int var1, Fragment var2, String var3, int var4) {
      super.doAddOp(var1, var2, var3, var4);
      var2.mFragmentManager = this.mManager;
   }

   public void dump(String var1, PrintWriter var2) {
      this.dump(var1, var2, true);
   }

   public void dump(String var1, PrintWriter var2, boolean var3) {
      if (var3) {
         var2.print(var1);
         var2.print("mName=");
         var2.print(this.mName);
         var2.print(" mIndex=");
         var2.print(this.mIndex);
         var2.print(" mCommitted=");
         var2.println(this.mCommitted);
         if (this.mTransition != 0) {
            var2.print(var1);
            var2.print("mTransition=#");
            var2.print(Integer.toHexString(this.mTransition));
         }

         if (this.mEnterAnim != 0 || this.mExitAnim != 0) {
            var2.print(var1);
            var2.print("mEnterAnim=#");
            var2.print(Integer.toHexString(this.mEnterAnim));
            var2.print(" mExitAnim=#");
            var2.println(Integer.toHexString(this.mExitAnim));
         }

         if (this.mPopEnterAnim != 0 || this.mPopExitAnim != 0) {
            var2.print(var1);
            var2.print("mPopEnterAnim=#");
            var2.print(Integer.toHexString(this.mPopEnterAnim));
            var2.print(" mPopExitAnim=#");
            var2.println(Integer.toHexString(this.mPopExitAnim));
         }

         if (this.mBreadCrumbTitleRes != 0 || this.mBreadCrumbTitleText != null) {
            var2.print(var1);
            var2.print("mBreadCrumbTitleRes=#");
            var2.print(Integer.toHexString(this.mBreadCrumbTitleRes));
            var2.print(" mBreadCrumbTitleText=");
            var2.println(this.mBreadCrumbTitleText);
         }

         if (this.mBreadCrumbShortTitleRes != 0 || this.mBreadCrumbShortTitleText != null) {
            var2.print(var1);
            var2.print("mBreadCrumbShortTitleRes=#");
            var2.print(Integer.toHexString(this.mBreadCrumbShortTitleRes));
            var2.print(" mBreadCrumbShortTitleText=");
            var2.println(this.mBreadCrumbShortTitleText);
         }
      }

      if (!this.mOps.isEmpty()) {
         var2.print(var1);
         var2.println("Operations:");
         int var5 = this.mOps.size();

         for (int var4 = 0; var4 < var5; var4++) {
            FragmentTransaction.Op var7 = this.mOps.get(var4);
            String var8;
            switch (var7.mCmd) {
               case 0:
                  var8 = "NULL";
                  break;
               case 1:
                  var8 = "ADD";
                  break;
               case 2:
                  var8 = "REPLACE";
                  break;
               case 3:
                  var8 = "REMOVE";
                  break;
               case 4:
                  var8 = "HIDE";
                  break;
               case 5:
                  var8 = "SHOW";
                  break;
               case 6:
                  var8 = "DETACH";
                  break;
               case 7:
                  var8 = "ATTACH";
                  break;
               case 8:
                  var8 = "SET_PRIMARY_NAV";
                  break;
               case 9:
                  var8 = "UNSET_PRIMARY_NAV";
                  break;
               case 10:
                  var8 = "OP_SET_MAX_LIFECYCLE";
                  break;
               default:
                  StringBuilder var6 = new StringBuilder();
                  var6.append("cmd=");
                  var6.append(var7.mCmd);
                  var8 = var6.toString();
            }

            var2.print(var1);
            var2.print("  Op #");
            var2.print(var4);
            var2.print(": ");
            var2.print(var8);
            var2.print(" ");
            var2.println(var7.mFragment);
            if (var3) {
               if (var7.mEnterAnim != 0 || var7.mExitAnim != 0) {
                  var2.print(var1);
                  var2.print("enterAnim=#");
                  var2.print(Integer.toHexString(var7.mEnterAnim));
                  var2.print(" exitAnim=#");
                  var2.println(Integer.toHexString(var7.mExitAnim));
               }

               if (var7.mPopEnterAnim != 0 || var7.mPopExitAnim != 0) {
                  var2.print(var1);
                  var2.print("popEnterAnim=#");
                  var2.print(Integer.toHexString(var7.mPopEnterAnim));
                  var2.print(" popExitAnim=#");
                  var2.println(Integer.toHexString(var7.mPopExitAnim));
               }
            }
         }
      }
   }

   void executeOps() {
      int var2 = this.mOps.size();

      for (int var1 = 0; var1 < var2; var1++) {
         FragmentTransaction.Op var3 = this.mOps.get(var1);
         Fragment var4 = var3.mFragment;
         if (var4 != null) {
            var4.mBeingSaved = this.mBeingSaved;
            var4.setPopDirection(false);
            var4.setNextTransition(this.mTransition);
            var4.setSharedElementNames(this.mSharedElementSourceNames, this.mSharedElementTargetNames);
         }

         switch (var3.mCmd) {
            case 1:
               var4.setAnimations(var3.mEnterAnim, var3.mExitAnim, var3.mPopEnterAnim, var3.mPopExitAnim);
               this.mManager.setExitAnimationOrder(var4, false);
               this.mManager.addFragment(var4);
               break;
            case 2:
            default:
               StringBuilder var5 = new StringBuilder();
               var5.append("Unknown cmd: ");
               var5.append(var3.mCmd);
               throw new IllegalArgumentException(var5.toString());
            case 3:
               var4.setAnimations(var3.mEnterAnim, var3.mExitAnim, var3.mPopEnterAnim, var3.mPopExitAnim);
               this.mManager.removeFragment(var4);
               break;
            case 4:
               var4.setAnimations(var3.mEnterAnim, var3.mExitAnim, var3.mPopEnterAnim, var3.mPopExitAnim);
               this.mManager.hideFragment(var4);
               break;
            case 5:
               var4.setAnimations(var3.mEnterAnim, var3.mExitAnim, var3.mPopEnterAnim, var3.mPopExitAnim);
               this.mManager.setExitAnimationOrder(var4, false);
               this.mManager.showFragment(var4);
               break;
            case 6:
               var4.setAnimations(var3.mEnterAnim, var3.mExitAnim, var3.mPopEnterAnim, var3.mPopExitAnim);
               this.mManager.detachFragment(var4);
               break;
            case 7:
               var4.setAnimations(var3.mEnterAnim, var3.mExitAnim, var3.mPopEnterAnim, var3.mPopExitAnim);
               this.mManager.setExitAnimationOrder(var4, false);
               this.mManager.attachFragment(var4);
               break;
            case 8:
               this.mManager.setPrimaryNavigationFragment(var4);
               break;
            case 9:
               this.mManager.setPrimaryNavigationFragment(null);
               break;
            case 10:
               this.mManager.setMaxLifecycle(var4, var3.mCurrentMaxState);
         }
      }
   }

   void executePopOps() {
      for (int var1 = this.mOps.size() - 1; var1 >= 0; var1--) {
         FragmentTransaction.Op var2 = this.mOps.get(var1);
         Fragment var3 = var2.mFragment;
         if (var3 != null) {
            var3.mBeingSaved = this.mBeingSaved;
            var3.setPopDirection(true);
            var3.setNextTransition(FragmentManager.reverseTransit(this.mTransition));
            var3.setSharedElementNames(this.mSharedElementTargetNames, this.mSharedElementSourceNames);
         }

         switch (var2.mCmd) {
            case 1:
               var3.setAnimations(var2.mEnterAnim, var2.mExitAnim, var2.mPopEnterAnim, var2.mPopExitAnim);
               this.mManager.setExitAnimationOrder(var3, true);
               this.mManager.removeFragment(var3);
               break;
            case 2:
            default:
               StringBuilder var4 = new StringBuilder();
               var4.append("Unknown cmd: ");
               var4.append(var2.mCmd);
               throw new IllegalArgumentException(var4.toString());
            case 3:
               var3.setAnimations(var2.mEnterAnim, var2.mExitAnim, var2.mPopEnterAnim, var2.mPopExitAnim);
               this.mManager.addFragment(var3);
               break;
            case 4:
               var3.setAnimations(var2.mEnterAnim, var2.mExitAnim, var2.mPopEnterAnim, var2.mPopExitAnim);
               this.mManager.showFragment(var3);
               break;
            case 5:
               var3.setAnimations(var2.mEnterAnim, var2.mExitAnim, var2.mPopEnterAnim, var2.mPopExitAnim);
               this.mManager.setExitAnimationOrder(var3, true);
               this.mManager.hideFragment(var3);
               break;
            case 6:
               var3.setAnimations(var2.mEnterAnim, var2.mExitAnim, var2.mPopEnterAnim, var2.mPopExitAnim);
               this.mManager.attachFragment(var3);
               break;
            case 7:
               var3.setAnimations(var2.mEnterAnim, var2.mExitAnim, var2.mPopEnterAnim, var2.mPopExitAnim);
               this.mManager.setExitAnimationOrder(var3, true);
               this.mManager.detachFragment(var3);
               break;
            case 8:
               this.mManager.setPrimaryNavigationFragment(null);
               break;
            case 9:
               this.mManager.setPrimaryNavigationFragment(var3);
               break;
            case 10:
               this.mManager.setMaxLifecycle(var3, var2.mOldMaxState);
         }
      }
   }

   Fragment expandOps(ArrayList<Fragment> var1, Fragment var2) {
      int var4 = 0;
      Fragment var9 = var2;

      while (var4 < this.mOps.size()) {
         int var15;
         label67: {
            FragmentTransaction.Op var10 = this.mOps.get(var4);
            var15 = var10.mCmd;
            if (var15 != 1) {
               if (var15 == 2) {
                  Fragment var11 = var10.mFragment;
                  int var8 = var11.mContainerId;
                  int var5 = var1.size() - 1;
                  boolean var6 = false;
                  var15 = var4;
                  var2 = var9;

                  while (var5 >= 0) {
                     Fragment var12 = (Fragment)var1.get(var5);
                     var9 = var2;
                     int var7 = var15;
                     int var16 = var6;
                     if (var12.mContainerId == var8) {
                        if (var12 == var11) {
                           var16 = 1;
                           var9 = var2;
                           var7 = var15;
                        } else {
                           var9 = var2;
                           var16 = var15;
                           if (var12 == var2) {
                              this.mOps.add(var15, new FragmentTransaction.Op(9, var12, true));
                              var16 = var15 + 1;
                              var9 = null;
                           }

                           FragmentTransaction.Op var14 = new FragmentTransaction.Op(3, var12, true);
                           var14.mEnterAnim = var10.mEnterAnim;
                           var14.mPopEnterAnim = var10.mPopEnterAnim;
                           var14.mExitAnim = var10.mExitAnim;
                           var14.mPopExitAnim = var10.mPopExitAnim;
                           this.mOps.add(var16, var14);
                           var1.remove(var12);
                           var7 = var16 + 1;
                           var16 = var6;
                        }
                     }

                     var5--;
                     var2 = var9;
                     var15 = var7;
                     var6 = (boolean)var16;
                  }

                  if (var6) {
                     this.mOps.remove(var15);
                     var15--;
                  } else {
                     var10.mCmd = 1;
                     var10.mFromExpandedOp = true;
                     var1.add(var11);
                  }
                  break label67;
               }

               if (var15 == 3 || var15 == 6) {
                  var1.remove(var10.mFragment);
                  var2 = var9;
                  var15 = var4;
                  if (var10.mFragment == var9) {
                     this.mOps.add(var4, new FragmentTransaction.Op(9, var10.mFragment));
                     var15 = var4 + 1;
                     var2 = null;
                  }
                  break label67;
               }

               if (var15 != 7) {
                  if (var15 != 8) {
                     var2 = var9;
                     var15 = var4;
                  } else {
                     this.mOps.add(var4, new FragmentTransaction.Op(9, var9, true));
                     var10.mFromExpandedOp = true;
                     var15 = var4 + 1;
                     var2 = var10.mFragment;
                  }
                  break label67;
               }
            }

            var1.add(var10.mFragment);
            var15 = var4;
            var2 = var9;
         }

         var4 = var15 + 1;
         var9 = var2;
      }

      return var9;
   }

   @Override
   public boolean generateOps(ArrayList<BackStackRecord> var1, ArrayList<Boolean> var2) {
      if (FragmentManager.isLoggingEnabled(2)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Run: ");
         var3.append(this);
         Log.v("FragmentManager", var3.toString());
      }

      var1.add(this);
      var2.add(false);
      if (this.mAddToBackStack) {
         this.mManager.addBackStackState(this);
      }

      return true;
   }

   @Override
   public CharSequence getBreadCrumbShortTitle() {
      return this.mBreadCrumbShortTitleRes != 0 ? this.mManager.getHost().getContext().getText(this.mBreadCrumbShortTitleRes) : this.mBreadCrumbShortTitleText;
   }

   @Override
   public int getBreadCrumbShortTitleRes() {
      return this.mBreadCrumbShortTitleRes;
   }

   @Override
   public CharSequence getBreadCrumbTitle() {
      return this.mBreadCrumbTitleRes != 0 ? this.mManager.getHost().getContext().getText(this.mBreadCrumbTitleRes) : this.mBreadCrumbTitleText;
   }

   @Override
   public int getBreadCrumbTitleRes() {
      return this.mBreadCrumbTitleRes;
   }

   @Override
   public int getId() {
      return this.mIndex;
   }

   @Override
   public String getName() {
      return this.mName;
   }

   @Override
   public FragmentTransaction hide(Fragment var1) {
      if (var1.mFragmentManager != null && var1.mFragmentManager != this.mManager) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot hide Fragment attached to a different FragmentManager. Fragment ");
         var2.append(var1.toString());
         var2.append(" is already attached to a FragmentManager.");
         throw new IllegalStateException(var2.toString());
      } else {
         return super.hide(var1);
      }
   }

   @Override
   public boolean isEmpty() {
      return this.mOps.isEmpty();
   }

   @Override
   public FragmentTransaction remove(Fragment var1) {
      if (var1.mFragmentManager != null && var1.mFragmentManager != this.mManager) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
         var2.append(var1.toString());
         var2.append(" is already attached to a FragmentManager.");
         throw new IllegalStateException(var2.toString());
      } else {
         return super.remove(var1);
      }
   }

   public void runOnCommitRunnables() {
      if (this.mCommitRunnables != null) {
         for (int var1 = 0; var1 < this.mCommitRunnables.size(); var1++) {
            this.mCommitRunnables.get(var1).run();
         }

         this.mCommitRunnables = null;
      }
   }

   @Override
   public FragmentTransaction setMaxLifecycle(Fragment var1, Lifecycle.State var2) {
      if (var1.mFragmentManager == this.mManager) {
         if (var2 == Lifecycle.State.INITIALIZED && var1.mState > -1) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot set maximum Lifecycle to ");
            var5.append(var2);
            var5.append(" after the Fragment has been created");
            throw new IllegalArgumentException(var5.toString());
         } else if (var2 != Lifecycle.State.DESTROYED) {
            return super.setMaxLifecycle(var1, var2);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot set maximum Lifecycle to ");
            var4.append(var2);
            var4.append(". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
         var3.append(this.mManager);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @Override
   public FragmentTransaction setPrimaryNavigationFragment(Fragment var1) {
      if (var1 != null && var1.mFragmentManager != null && var1.mFragmentManager != this.mManager) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
         var2.append(var1.toString());
         var2.append(" is already attached to a FragmentManager.");
         throw new IllegalStateException(var2.toString());
      } else {
         return super.setPrimaryNavigationFragment(var1);
      }
   }

   @Override
   public FragmentTransaction show(Fragment var1) {
      if (var1.mFragmentManager != null && var1.mFragmentManager != this.mManager) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot show Fragment attached to a different FragmentManager. Fragment ");
         var2.append(var1.toString());
         var2.append(" is already attached to a FragmentManager.");
         throw new IllegalStateException(var2.toString());
      } else {
         return super.show(var1);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(128);
      var1.append("BackStackEntry{");
      var1.append(Integer.toHexString(System.identityHashCode(this)));
      if (this.mIndex >= 0) {
         var1.append(" #");
         var1.append(this.mIndex);
      }

      if (this.mName != null) {
         var1.append(" ");
         var1.append(this.mName);
      }

      var1.append("}");
      return var1.toString();
   }

   Fragment trackAddedFragmentsInPop(ArrayList<Fragment> var1, Fragment var2) {
      for (int var3 = this.mOps.size() - 1; var3 >= 0; var3--) {
         FragmentTransaction.Op var5;
         label34: {
            var5 = this.mOps.get(var3);
            int var4 = var5.mCmd;
            if (var4 != 1) {
               if (var4 == 3) {
                  break label34;
               }

               switch (var4) {
                  case 6:
                     break label34;
                  case 7:
                     break;
                  case 8:
                     var2 = null;
                     continue;
                  case 9:
                     var2 = var5.mFragment;
                     continue;
                  case 10:
                     var5.mCurrentMaxState = var5.mOldMaxState;
                  default:
                     continue;
               }
            }

            var1.remove(var5.mFragment);
            continue;
         }

         var1.add(var5.mFragment);
      }

      return var2;
   }
}
