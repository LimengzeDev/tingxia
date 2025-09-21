package androidx.databinding.adapters;

import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;

public class AbsListViewBindingAdapter {
   public static void setOnScroll(AbsListView var0, AbsListViewBindingAdapter.OnScroll var1, AbsListViewBindingAdapter.OnScrollStateChanged var2) {
      var0.setOnScrollListener(new OnScrollListener(var2, var1) {
         final AbsListViewBindingAdapter.OnScroll val$scrollListener;
         final AbsListViewBindingAdapter.OnScrollStateChanged val$scrollStateListener;

         {
            this.val$scrollStateListener = var1;
            this.val$scrollListener = var2;
         }

         public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            AbsListViewBindingAdapter.OnScroll var5 = this.val$scrollListener;
            if (var5 != null) {
               var5.onScroll(var1, var2, var3, var4);
            }
         }

         public void onScrollStateChanged(AbsListView var1, int var2) {
            AbsListViewBindingAdapter.OnScrollStateChanged var3 = this.val$scrollStateListener;
            if (var3 != null) {
               var3.onScrollStateChanged(var1, var2);
            }
         }
      });
   }

   public interface OnScroll {
      void onScroll(AbsListView var1, int var2, int var3, int var4);
   }

   public interface OnScrollStateChanged {
      void onScrollStateChanged(AbsListView var1, int var2);
   }
}
