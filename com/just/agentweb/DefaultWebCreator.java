package com.just.agentweb;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewGroup.LayoutParams;
import android.webkit.WebView;
import android.widget.FrameLayout;

public class DefaultWebCreator implements WebCreator {
   private static final String TAG = "DefaultWebCreator";
   private Activity mActivity;
   private BaseIndicatorSpec mBaseIndicatorSpec;
   private int mColor;
   private FrameLayout mFrameLayout;
   private int mHeight;
   private IWebLayout mIWebLayout;
   private int mIndex;
   private boolean mIsCreated;
   private boolean mIsNeedDefaultProgress;
   private LayoutParams mLayoutParams = null;
   private BaseIndicatorView mProgressView;
   private View mTargetProgress;
   private ViewGroup mViewGroup;
   private WebView mWebView;
   private int mWebViewType;

   protected DefaultWebCreator(Activity var1, ViewGroup var2, LayoutParams var3, int var4, int var5, int var6, WebView var7, IWebLayout var8) {
      this.mColor = -1;
      this.mIsCreated = false;
      this.mWebView = null;
      this.mFrameLayout = null;
      this.mWebViewType = 1;
      this.mActivity = var1;
      this.mViewGroup = var2;
      this.mIsNeedDefaultProgress = true;
      this.mIndex = var4;
      this.mColor = var5;
      this.mLayoutParams = var3;
      this.mHeight = var6;
      this.mWebView = var7;
      this.mIWebLayout = var8;
   }

   protected DefaultWebCreator(Activity var1, ViewGroup var2, LayoutParams var3, int var4, WebView var5, IWebLayout var6) {
      this.mColor = -1;
      this.mIsCreated = false;
      this.mWebView = null;
      this.mFrameLayout = null;
      this.mWebViewType = 1;
      this.mActivity = var1;
      this.mViewGroup = var2;
      this.mIsNeedDefaultProgress = false;
      this.mIndex = var4;
      this.mLayoutParams = var3;
      this.mWebView = var5;
      this.mIWebLayout = var6;
   }

   protected DefaultWebCreator(Activity var1, ViewGroup var2, LayoutParams var3, int var4, BaseIndicatorView var5, WebView var6, IWebLayout var7) {
      this.mColor = -1;
      this.mIsCreated = false;
      this.mWebView = null;
      this.mFrameLayout = null;
      this.mWebViewType = 1;
      this.mActivity = var1;
      this.mViewGroup = var2;
      this.mIsNeedDefaultProgress = false;
      this.mIndex = var4;
      this.mLayoutParams = var3;
      this.mProgressView = var5;
      this.mWebView = var6;
      this.mIWebLayout = var7;
   }

   private ViewGroup createLayout() {
      Activity var5 = this.mActivity;
      WebParentLayout var4 = new WebParentLayout(var5);
      var4.setId(R.id.web_parent_layout_id);
      var4.setBackgroundColor(-1);
      Object var3;
      if (this.mIWebLayout == null) {
         var3 = this.createWebView();
         this.mWebView = var3;
      } else {
         var3 = this.webLayout();
      }

      var4.addView(var3, new android.widget.FrameLayout.LayoutParams(-1, -1));
      var4.bindWebView(this.mWebView);
      var3 = TAG;
      StringBuilder var6 = new StringBuilder();
      var6.append("  instanceof  AgentWebView:");
      var6.append(this.mWebView instanceof AgentWebView);
      LogUtils.i((String)var3, var6.toString());
      if (this.mWebView instanceof AgentWebView) {
         this.mWebViewType = 2;
      }

      var3 = new ViewStub(var5);
      var3.setId(R.id.mainframe_error_viewsub_id);
      var4.addView(var3, new android.widget.FrameLayout.LayoutParams(-1, -1));
      boolean var2 = this.mIsNeedDefaultProgress;
      if (var2) {
         WebIndicator var11 = new WebIndicator(var5);
         android.widget.FrameLayout.LayoutParams var9;
         if (this.mHeight > 0) {
            var9 = new android.widget.FrameLayout.LayoutParams(-2, AgentWebUtils.dp2px(var5, (float)this.mHeight));
         } else {
            var9 = var11.offerLayoutParams();
         }

         int var1 = this.mColor;
         if (var1 != -1) {
            var11.setColor(var1);
         }

         var9.gravity = 48;
         this.mBaseIndicatorSpec = var11;
         var4.addView(var11, var9);
         var11.setVisibility(8);
      } else if (!var2) {
         BaseIndicatorView var10 = this.mProgressView;
         if (var10 != null) {
            this.mBaseIndicatorSpec = var10;
            var4.addView(var10, var10.offerLayoutParams());
            this.mProgressView.setVisibility(8);
         }
      }

      return var4;
   }

   private WebView createWebView() {
      Object var2 = this.mWebView;
      byte var1;
      if (var2 != null) {
         var1 = 3;
      } else if (AgentWebConfig.IS_KITKAT_OR_BELOW_KITKAT) {
         var2 = new AgentWebView(this.mActivity);
         var1 = 2;
      } else {
         var2 = new LollipopFixedWebView(this.mActivity);
         var1 = 1;
      }

      this.mWebViewType = var1;
      return (WebView)var2;
   }

   private View webLayout() {
      WebView var1 = this.mIWebLayout.getWebView();
      if (var1 == null) {
         var1 = this.createWebView();
         this.mIWebLayout.getLayout().addView(var1, -1, -1);
         LogUtils.i(TAG, "add webview");
      } else {
         this.mWebViewType = 3;
      }

      this.mWebView = var1;
      return this.mIWebLayout.getLayout();
   }

   public DefaultWebCreator create() {
      if (this.mIsCreated) {
         return this;
      } else {
         this.mIsCreated = true;
         ViewGroup var1 = this.mViewGroup;
         if (var1 == null) {
            FrameLayout var3 = (FrameLayout)this.createLayout();
            this.mFrameLayout = var3;
            this.mActivity.setContentView(var3);
         } else if (this.mIndex == -1) {
            FrameLayout var2 = (FrameLayout)this.createLayout();
            this.mFrameLayout = var2;
            var1.addView(var2, this.mLayoutParams);
         } else {
            FrameLayout var4 = (FrameLayout)this.createLayout();
            this.mFrameLayout = var4;
            var1.addView(var4, this.mIndex, this.mLayoutParams);
         }

         return this;
      }
   }

   public FrameLayout getFrameLayout() {
      return this.mFrameLayout;
   }

   public View getTargetProgress() {
      return this.mTargetProgress;
   }

   @Override
   public FrameLayout getWebParentLayout() {
      return this.mFrameLayout;
   }

   @Override
   public WebView getWebView() {
      return this.mWebView;
   }

   @Override
   public int getWebViewType() {
      return this.mWebViewType;
   }

   @Override
   public BaseIndicatorSpec offer() {
      return this.mBaseIndicatorSpec;
   }

   public void setTargetProgress(View var1) {
      this.mTargetProgress = var1;
   }

   public void setWebView(WebView var1) {
      this.mWebView = var1;
   }
}
