package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import java.lang.ref.WeakReference;

public final class TabLayoutMediator {
   private Adapter<?> adapter;
   private boolean attached;
   private final boolean autoRefresh;
   private TabLayoutMediator.TabLayoutOnPageChangeCallback onPageChangeCallback;
   private TabLayout.OnTabSelectedListener onTabSelectedListener;
   private AdapterDataObserver pagerAdapterObserver;
   private final boolean smoothScroll;
   private final TabLayoutMediator.TabConfigurationStrategy tabConfigurationStrategy;
   private final TabLayout tabLayout;
   private final ViewPager2 viewPager;

   public TabLayoutMediator(TabLayout var1, ViewPager2 var2, TabLayoutMediator.TabConfigurationStrategy var3) {
      this(var1, var2, true, var3);
   }

   public TabLayoutMediator(TabLayout var1, ViewPager2 var2, boolean var3, TabLayoutMediator.TabConfigurationStrategy var4) {
      this(var1, var2, var3, true, var4);
   }

   public TabLayoutMediator(TabLayout var1, ViewPager2 var2, boolean var3, boolean var4, TabLayoutMediator.TabConfigurationStrategy var5) {
      this.tabLayout = var1;
      this.viewPager = var2;
      this.autoRefresh = var3;
      this.smoothScroll = var4;
      this.tabConfigurationStrategy = var5;
   }

   public void attach() {
      if (!this.attached) {
         Adapter var1 = this.viewPager.getAdapter();
         this.adapter = var1;
         if (var1 != null) {
            this.attached = true;
            TabLayoutMediator.TabLayoutOnPageChangeCallback var2 = new TabLayoutMediator.TabLayoutOnPageChangeCallback(this.tabLayout);
            this.onPageChangeCallback = var2;
            this.viewPager.registerOnPageChangeCallback(var2);
            TabLayoutMediator.ViewPagerOnTabSelectedListener var3 = new TabLayoutMediator.ViewPagerOnTabSelectedListener(this.viewPager, this.smoothScroll);
            this.onTabSelectedListener = var3;
            this.tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener)var3);
            if (this.autoRefresh) {
               TabLayoutMediator.PagerAdapterObserver var4 = new TabLayoutMediator.PagerAdapterObserver(this);
               this.pagerAdapterObserver = var4;
               this.adapter.registerAdapterDataObserver(var4);
            }

            this.populateTabsFromPagerAdapter();
            this.tabLayout.setScrollPosition(this.viewPager.getCurrentItem(), 0.0F, true);
         } else {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
         }
      } else {
         throw new IllegalStateException("TabLayoutMediator is already attached");
      }
   }

   public void detach() {
      if (this.autoRefresh) {
         Adapter var1 = this.adapter;
         if (var1 != null) {
            var1.unregisterAdapterDataObserver(this.pagerAdapterObserver);
            this.pagerAdapterObserver = null;
         }
      }

      this.tabLayout.removeOnTabSelectedListener(this.onTabSelectedListener);
      this.viewPager.unregisterOnPageChangeCallback(this.onPageChangeCallback);
      this.onTabSelectedListener = null;
      this.onPageChangeCallback = null;
      this.adapter = null;
      this.attached = false;
   }

   public boolean isAttached() {
      return this.attached;
   }

   void populateTabsFromPagerAdapter() {
      this.tabLayout.removeAllTabs();
      Adapter var3 = this.adapter;
      if (var3 != null) {
         int var2 = var3.getItemCount();

         for (int var1 = 0; var1 < var2; var1++) {
            TabLayout.Tab var6 = this.tabLayout.newTab();
            this.tabConfigurationStrategy.onConfigureTab(var6, var1);
            this.tabLayout.addTab(var6, false);
         }

         if (var2 > 0) {
            int var4 = this.tabLayout.getTabCount();
            var4 = Math.min(this.viewPager.getCurrentItem(), var4 - 1);
            if (var4 != this.tabLayout.getSelectedTabPosition()) {
               TabLayout var7 = this.tabLayout;
               var7.selectTab(var7.getTabAt(var4));
            }
         }
      }
   }

   private class PagerAdapterObserver extends AdapterDataObserver {
      final TabLayoutMediator this$0;

      PagerAdapterObserver(TabLayoutMediator var1) {
         this.this$0 = var1;
      }

      public void onChanged() {
         this.this$0.populateTabsFromPagerAdapter();
      }

      public void onItemRangeChanged(int var1, int var2) {
         this.this$0.populateTabsFromPagerAdapter();
      }

      public void onItemRangeChanged(int var1, int var2, Object var3) {
         this.this$0.populateTabsFromPagerAdapter();
      }

      public void onItemRangeInserted(int var1, int var2) {
         this.this$0.populateTabsFromPagerAdapter();
      }

      public void onItemRangeMoved(int var1, int var2, int var3) {
         this.this$0.populateTabsFromPagerAdapter();
      }

      public void onItemRangeRemoved(int var1, int var2) {
         this.this$0.populateTabsFromPagerAdapter();
      }
   }

   public interface TabConfigurationStrategy {
      void onConfigureTab(TabLayout.Tab var1, int var2);
   }

   private static class TabLayoutOnPageChangeCallback extends OnPageChangeCallback {
      private int previousScrollState;
      private int scrollState;
      private final WeakReference<TabLayout> tabLayoutRef;

      TabLayoutOnPageChangeCallback(TabLayout var1) {
         this.tabLayoutRef = new WeakReference<>(var1);
         this.reset();
      }

      public void onPageScrollStateChanged(int var1) {
         this.previousScrollState = this.scrollState;
         this.scrollState = var1;
      }

      public void onPageScrolled(int var1, float var2, int var3) {
         TabLayout var6 = this.tabLayoutRef.get();
         if (var6 != null) {
            var3 = this.scrollState;
            boolean var5 = false;
            boolean var4;
            if (var3 == 2 && this.previousScrollState != 1) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (var3 != 2 || this.previousScrollState != 0) {
               var5 = true;
            }

            var6.setScrollPosition(var1, var2, var4, var5);
         }
      }

      public void onPageSelected(int var1) {
         TabLayout var4 = this.tabLayoutRef.get();
         if (var4 != null && var4.getSelectedTabPosition() != var1 && var1 < var4.getTabCount()) {
            int var2 = this.scrollState;
            boolean var3;
            if (var2 == 0 || var2 == 2 && this.previousScrollState == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            var4.selectTab(var4.getTabAt(var1), var3);
         }
      }

      void reset() {
         this.scrollState = 0;
         this.previousScrollState = 0;
      }
   }

   private static class ViewPagerOnTabSelectedListener implements TabLayout.OnTabSelectedListener {
      private final boolean smoothScroll;
      private final ViewPager2 viewPager;

      ViewPagerOnTabSelectedListener(ViewPager2 var1, boolean var2) {
         this.viewPager = var1;
         this.smoothScroll = var2;
      }

      @Override
      public void onTabReselected(TabLayout.Tab var1) {
      }

      @Override
      public void onTabSelected(TabLayout.Tab var1) {
         this.viewPager.setCurrentItem(var1.getPosition(), this.smoothScroll);
      }

      @Override
      public void onTabUnselected(TabLayout.Tab var1) {
      }
   }
}
