package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

@Deprecated
public abstract class FragmentStatePagerAdapter extends PagerAdapter {
   public static final int BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT = 1;
   @Deprecated
   public static final int BEHAVIOR_SET_USER_VISIBLE_HINT = 0;
   private static final boolean DEBUG = false;
   private static final String TAG = "FragmentStatePagerAdapt";
   private final int mBehavior;
   private FragmentTransaction mCurTransaction = null;
   private Fragment mCurrentPrimaryItem;
   private boolean mExecutingFinishUpdate;
   private final FragmentManager mFragmentManager;
   private ArrayList<Fragment> mFragments;
   private ArrayList<Fragment.SavedState> mSavedState = new ArrayList<>();

   @Deprecated
   public FragmentStatePagerAdapter(FragmentManager var1) {
      this(var1, 0);
   }

   public FragmentStatePagerAdapter(FragmentManager var1, int var2) {
      this.mFragments = new ArrayList<>();
      this.mCurrentPrimaryItem = null;
      this.mFragmentManager = var1;
      this.mBehavior = var2;
   }

   @Override
   public void destroyItem(ViewGroup var1, int var2, Object var3) {
      var3 = var3;
      if (this.mCurTransaction == null) {
         this.mCurTransaction = this.mFragmentManager.beginTransaction();
      }

      while (this.mSavedState.size() <= var2) {
         this.mSavedState.add(null);
      }

      ArrayList var4 = this.mSavedState;
      Fragment.SavedState var5;
      if (var3.isAdded()) {
         var5 = this.mFragmentManager.saveFragmentInstanceState(var3);
      } else {
         var5 = null;
      }

      var4.set(var2, var5);
      this.mFragments.set(var2, null);
      this.mCurTransaction.remove(var3);
      if (var3.equals(this.mCurrentPrimaryItem)) {
         this.mCurrentPrimaryItem = null;
      }
   }

   @Override
   public void finishUpdate(ViewGroup var1) {
      FragmentTransaction var4 = this.mCurTransaction;
      if (var4 != null) {
         if (!this.mExecutingFinishUpdate) {
            try {
               this.mExecutingFinishUpdate = true;
               var4.commitNowAllowingStateLoss();
            } finally {
               this.mExecutingFinishUpdate = false;
            }
         }

         this.mCurTransaction = null;
      }
   }

   public abstract Fragment getItem(int var1);

   @Override
   public Object instantiateItem(ViewGroup var1, int var2) {
      if (this.mFragments.size() > var2) {
         Fragment var3 = this.mFragments.get(var2);
         if (var3 != null) {
            return var3;
         }
      }

      if (this.mCurTransaction == null) {
         this.mCurTransaction = this.mFragmentManager.beginTransaction();
      }

      Fragment var5 = this.getItem(var2);
      if (this.mSavedState.size() > var2) {
         Fragment.SavedState var4 = this.mSavedState.get(var2);
         if (var4 != null) {
            var5.setInitialSavedState(var4);
         }
      }

      while (this.mFragments.size() <= var2) {
         this.mFragments.add(null);
      }

      var5.setMenuVisibility(false);
      if (this.mBehavior == 0) {
         var5.setUserVisibleHint(false);
      }

      this.mFragments.set(var2, var5);
      this.mCurTransaction.add(var1.getId(), var5);
      if (this.mBehavior == 1) {
         this.mCurTransaction.setMaxLifecycle(var5, Lifecycle.State.STARTED);
      }

      return var5;
   }

   @Override
   public boolean isViewFromObject(View var1, Object var2) {
      boolean var3;
      if (((Fragment)var2).getView() == var1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public void restoreState(Parcelable var1, ClassLoader var2) {
      if (var1 != null) {
         Bundle var6 = (Bundle)var1;
         var6.setClassLoader(var2);
         Parcelable[] var7 = var6.getParcelableArray("states");
         this.mSavedState.clear();
         this.mFragments.clear();
         if (var7 != null) {
            for (int var3 = 0; var3 < var7.length; var3++) {
               this.mSavedState.add((Fragment.SavedState)var7[var3]);
            }
         }

         for (String var4 : var6.keySet()) {
            if (var4.startsWith("f")) {
               int var9 = Integer.parseInt(var4.substring(1));
               Fragment var5 = this.mFragmentManager.getFragment(var6, var4);
               if (var5 != null) {
                  while (this.mFragments.size() <= var9) {
                     this.mFragments.add(null);
                  }

                  var5.setMenuVisibility(false);
                  this.mFragments.set(var9, var5);
               } else {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Bad fragment at key ");
                  var10.append(var4);
                  Log.w("FragmentStatePagerAdapt", var10.toString());
               }
            }
         }
      }
   }

   @Override
   public Parcelable saveState() {
      Bundle var3;
      if (this.mSavedState.size() > 0) {
         var3 = new Bundle();
         Fragment.SavedState[] var2 = new Fragment.SavedState[this.mSavedState.size()];
         this.mSavedState.toArray(var2);
         var3.putParcelableArray("states", var2);
      } else {
         var3 = null;
      }

      int var1 = 0;

      while (var1 < this.mFragments.size()) {
         Fragment var4 = this.mFragments.get(var1);
         Bundle var5 = var3;
         if (var4 != null) {
            var5 = var3;
            if (var4.isAdded()) {
               var5 = var3;
               if (var3 == null) {
                  var5 = new Bundle();
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("f");
               var6.append(var1);
               String var7 = var6.toString();
               this.mFragmentManager.putFragment(var5, var7, var4);
            }
         }

         var1++;
         var3 = var5;
      }

      return var3;
   }

   @Override
   public void setPrimaryItem(ViewGroup var1, int var2, Object var3) {
      Fragment var4 = var3;
      var3 = this.mCurrentPrimaryItem;
      if (var4 != var3) {
         if (var3 != null) {
            var3.setMenuVisibility(false);
            if (this.mBehavior == 1) {
               if (this.mCurTransaction == null) {
                  this.mCurTransaction = this.mFragmentManager.beginTransaction();
               }

               this.mCurTransaction.setMaxLifecycle(this.mCurrentPrimaryItem, Lifecycle.State.STARTED);
            } else {
               this.mCurrentPrimaryItem.setUserVisibleHint(false);
            }
         }

         var4.setMenuVisibility(true);
         if (this.mBehavior == 1) {
            if (this.mCurTransaction == null) {
               this.mCurTransaction = this.mFragmentManager.beginTransaction();
            }

            this.mCurTransaction.setMaxLifecycle(var4, Lifecycle.State.RESUMED);
         } else {
            var4.setUserVisibleHint(true);
         }

         this.mCurrentPrimaryItem = var4;
      }
   }

   @Override
   public void startUpdate(ViewGroup var1) {
      if (var1.getId() == -1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("ViewPager with adapter ");
         var2.append(this);
         var2.append(" requires a view id");
         throw new IllegalStateException(var2.toString());
      }
   }
}
