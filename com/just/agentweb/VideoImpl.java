package com.just.agentweb;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.webkit.WebChromeClient.CustomViewCallback;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import java.util.HashSet;
import java.util.Set;

public class VideoImpl implements IVideo, EventInterceptor {
   private static final String TAG = "VideoImpl";
   private Activity mActivity;
   private CustomViewCallback mCallback;
   private Set<Pair<Integer, Integer>> mFlags = null;
   private ViewGroup mMoiveParentView;
   private View mMoiveView = null;
   private int mOriginalOrientation;
   private WebView mWebView;

   public VideoImpl(Activity var1, WebView var2) {
      this.mMoiveParentView = null;
      this.mActivity = var1;
      this.mWebView = var2;
      this.mFlags = new HashSet<>();
   }

   @Override
   public boolean event() {
      if (this.isVideoState()) {
         this.onHideCustomView();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean isVideoState() {
      boolean var1;
      if (this.mMoiveView != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void onHideCustomView() {
      if (this.mMoiveView != null) {
         Activity var1 = this.mActivity;
         if (var1 != null) {
            var1.setRequestedOrientation(this.mOriginalOrientation);
         }

         if (!this.mFlags.isEmpty()) {
            for (Pair var3 : this.mFlags) {
               this.mActivity.getWindow().setFlags((Integer)var3.second, (Integer)var3.first);
            }

            this.mFlags.clear();
         }

         this.mMoiveView.setVisibility(8);
         ViewGroup var8 = this.mMoiveParentView;
         if (var8 != null) {
            View var4 = this.mMoiveView;
            if (var4 != null) {
               var8.removeView(var4);
            }
         }

         ViewGroup var5 = this.mMoiveParentView;
         if (var5 != null) {
            var5.setVisibility(8);
         }

         CustomViewCallback var6 = this.mCallback;
         if (var6 != null) {
            var6.onCustomViewHidden();
         }

         this.mMoiveView = null;
         WebView var7 = this.mWebView;
         if (var7 != null) {
            var7.setVisibility(0);
         }
      }
   }

   @Override
   public void onShowCustomView(View var1, CustomViewCallback var2) {
      Activity var3 = this.mActivity;
      if (var3 != null && !var3.isFinishing()) {
         this.mOriginalOrientation = var3.getRequestedOrientation();
         var3.setRequestedOrientation(0);
         Window var4 = var3.getWindow();
         if ((var4.getAttributes().flags & 128) == 0) {
            Pair var5 = new Pair(128, 0);
            var4.setFlags(128, 128);
            this.mFlags.add(var5);
         }

         if (VERSION.SDK_INT >= 11 && (var4.getAttributes().flags & 16777216) == 0) {
            Pair var10 = new Pair(16777216, 0);
            var4.setFlags(16777216, 16777216);
            this.mFlags.add(var10);
         }

         if (this.mMoiveView != null) {
            var2.onCustomViewHidden();
            return;
         }

         WebView var8 = this.mWebView;
         if (var8 != null) {
            var8.setVisibility(8);
         }

         if (this.mMoiveParentView == null) {
            FrameLayout var9 = (FrameLayout)var3.findViewById(16908290);
            FrameLayout var7 = new FrameLayout(var3);
            this.mMoiveParentView = var7;
            var7.setBackgroundColor(-16777216);
            var9.addView(this.mMoiveParentView);
         }

         this.mCallback = var2;
         ViewGroup var6 = this.mMoiveParentView;
         this.mMoiveView = var1;
         var6.addView(var1);
         this.mMoiveParentView.setVisibility(0);
      }
   }
}
