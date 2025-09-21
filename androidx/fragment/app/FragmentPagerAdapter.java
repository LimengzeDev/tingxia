package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;

@Deprecated
public abstract class FragmentPagerAdapter extends PagerAdapter {
   public static final int BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT = 1;
   @Deprecated
   public static final int BEHAVIOR_SET_USER_VISIBLE_HINT = 0;
   private static final boolean DEBUG = false;
   private static final String TAG = "FragmentPagerAdapter";
   private final int mBehavior;
   private FragmentTransaction mCurTransaction = null;
   private Fragment mCurrentPrimaryItem = null;
   private boolean mExecutingFinishUpdate;
   private final FragmentManager mFragmentManager;

   @Deprecated
   public FragmentPagerAdapter(FragmentManager var1) {
      this(var1, 0);
   }

   public FragmentPagerAdapter(FragmentManager var1, int var2) {
      this.mFragmentManager = var1;
      this.mBehavior = var2;
   }

   private static String makeFragmentName(int var0, long var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append("android:switcher:");
      var3.append(var0);
      var3.append(":");
      var3.append(var1);
      return var3.toString();
   }

   @Override
   public void destroyItem(ViewGroup var1, int var2, Object var3) {
      Fragment var4 = (Fragment)var3;
      if (this.mCurTransaction == null) {
         this.mCurTransaction = this.mFragmentManager.beginTransaction();
      }

      this.mCurTransaction.detach(var4);
      if (var4.equals(this.mCurrentPrimaryItem)) {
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

   public long getItemId(int var1) {
      return (long)var1;
   }

   @Override
   public Object instantiateItem(ViewGroup var1, int var2) {
      if (this.mCurTransaction == null) {
         this.mCurTransaction = this.mFragmentManager.beginTransaction();
      }

      long var3 = this.getItemId(var2);
      String var5 = makeFragmentName(var1.getId(), var3);
      Fragment var7 = this.mFragmentManager.findFragmentByTag(var5);
      Fragment var6;
      if (var7 != null) {
         this.mCurTransaction.attach(var7);
         var6 = var7;
      } else {
         Fragment var8 = this.getItem(var2);
         this.mCurTransaction.add(var1.getId(), var8, makeFragmentName(var1.getId(), var3));
         var6 = var8;
      }

      if (var6 != this.mCurrentPrimaryItem) {
         var6.setMenuVisibility(false);
         if (this.mBehavior == 1) {
            this.mCurTransaction.setMaxLifecycle(var6, Lifecycle.State.STARTED);
         } else {
            var6.setUserVisibleHint(false);
         }
      }

      return var6;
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
   }

   @Override
   public Parcelable saveState() {
      return null;
   }

   @Override
   public void setPrimaryItem(ViewGroup var1, int var2, Object var3) {
      var3 = var3;
      Fragment var4 = this.mCurrentPrimaryItem;
      if (var3 != var4) {
         if (var4 != null) {
            var4.setMenuVisibility(false);
            if (this.mBehavior == 1) {
               if (this.mCurTransaction == null) {
                  this.mCurTransaction = this.mFragmentManager.beginTransaction();
               }

               this.mCurTransaction.setMaxLifecycle(this.mCurrentPrimaryItem, Lifecycle.State.STARTED);
            } else {
               this.mCurrentPrimaryItem.setUserVisibleHint(false);
            }
         }

         var3.setMenuVisibility(true);
         if (this.mBehavior == 1) {
            if (this.mCurTransaction == null) {
               this.mCurTransaction = this.mFragmentManager.beginTransaction();
            }

            this.mCurTransaction.setMaxLifecycle(var3, Lifecycle.State.RESUMED);
         } else {
            var3.setUserVisibleHint(true);
         }

         this.mCurrentPrimaryItem = var3;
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
