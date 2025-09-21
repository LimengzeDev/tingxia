package com.chad.library.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.chad.library.R;

public final class BrvahQuickViewLoadMoreBinding implements ViewBinding {
   public final FrameLayout loadMoreLoadCompleteView;
   public final FrameLayout loadMoreLoadEndView;
   public final FrameLayout loadMoreLoadFailView;
   public final LinearLayout loadMoreLoadingView;
   public final ProgressBar loadingProgress;
   public final TextView loadingText;
   private final FrameLayout rootView;
   public final TextView tvPrompt;

   private BrvahQuickViewLoadMoreBinding(
      FrameLayout var1, FrameLayout var2, FrameLayout var3, FrameLayout var4, LinearLayout var5, ProgressBar var6, TextView var7, TextView var8
   ) {
      this.rootView = var1;
      this.loadMoreLoadCompleteView = var2;
      this.loadMoreLoadEndView = var3;
      this.loadMoreLoadFailView = var4;
      this.loadMoreLoadingView = var5;
      this.loadingProgress = var6;
      this.loadingText = var7;
      this.tvPrompt = var8;
   }

   public static BrvahQuickViewLoadMoreBinding bind(View var0) {
      int var1 = R.id.load_more_load_complete_view;
      FrameLayout var5 = (FrameLayout)var0.findViewById(var1);
      if (var5 != null) {
         var1 = R.id.load_more_load_end_view;
         FrameLayout var6 = (FrameLayout)var0.findViewById(var1);
         if (var6 != null) {
            var1 = R.id.load_more_load_fail_view;
            FrameLayout var7 = (FrameLayout)var0.findViewById(var1);
            if (var7 != null) {
               var1 = R.id.load_more_loading_view;
               LinearLayout var2 = (LinearLayout)var0.findViewById(var1);
               if (var2 != null) {
                  var1 = R.id.loading_progress;
                  ProgressBar var4 = (ProgressBar)var0.findViewById(var1);
                  if (var4 != null) {
                     var1 = R.id.loading_text;
                     TextView var3 = (TextView)var0.findViewById(var1);
                     if (var3 != null) {
                        var1 = R.id.tv_prompt;
                        TextView var8 = (TextView)var0.findViewById(var1);
                        if (var8 != null) {
                           return new BrvahQuickViewLoadMoreBinding((FrameLayout)var0, var5, var6, var7, var2, var4, var3, var8);
                        }
                     }
                  }
               }
            }
         }
      }

      throw new NullPointerException("Missing required view with ID: ".concat(var0.getResources().getResourceName(var1)));
   }

   public static BrvahQuickViewLoadMoreBinding inflate(LayoutInflater var0) {
      return inflate(var0, null, false);
   }

   public static BrvahQuickViewLoadMoreBinding inflate(LayoutInflater var0, ViewGroup var1, boolean var2) {
      View var3 = var0.inflate(R.layout.brvah_quick_view_load_more, var1, false);
      if (var2) {
         var1.addView(var3);
      }

      return bind(var3);
   }

   public FrameLayout getRoot() {
      return this.rootView;
   }
}
