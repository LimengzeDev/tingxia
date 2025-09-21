package com.flyco.tablayout.utils;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.ArrayList;

public class FragmentChangeManager {
   private int mContainerViewId;
   private int mCurrentTab;
   private FragmentManager mFragmentManager;
   private ArrayList<Fragment> mFragments;

   public FragmentChangeManager(FragmentManager var1, int var2, ArrayList<Fragment> var3) {
      this.mFragmentManager = var1;
      this.mContainerViewId = var2;
      this.mFragments = var3;
      this.initFragments();
   }

   private void initFragments() {
      for (Fragment var2 : this.mFragments) {
         this.mFragmentManager.beginTransaction().add(this.mContainerViewId, var2).hide(var2).commit();
      }

      this.setFragments(0);
   }

   public Fragment getCurrentFragment() {
      return this.mFragments.get(this.mCurrentTab);
   }

   public int getCurrentTab() {
      return this.mCurrentTab;
   }

   public void setFragments(int var1) {
      for (int var2 = 0; var2 < this.mFragments.size(); var2++) {
         FragmentTransaction var3 = this.mFragmentManager.beginTransaction();
         Fragment var4 = this.mFragments.get(var2);
         if (var2 == var1) {
            var3.show(var4);
         } else {
            var3.hide(var4);
         }

         var3.commit();
      }

      this.mCurrentTab = var1;
   }
}
