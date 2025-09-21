package com.just.agentweb;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.webkit.WebView;
import android.widget.FrameLayout;

public class WebParentLayout extends FrameLayout implements Provider<AbsAgentWebUIController> {
   private static final String TAG = "WebParentLayout";
   private AbsAgentWebUIController mAgentWebUIController = null;
   private int mClickId = -1;
   private FrameLayout mErrorLayout = null;
   private int mErrorLayoutRes;
   private View mErrorView;
   private WebView mWebView;

   WebParentLayout(Context var1) {
      this(var1, null);
      LogUtils.i(TAG, "WebParentLayout");
   }

   WebParentLayout(Context var1, AttributeSet var2) {
      this(var1, var2, -1);
   }

   WebParentLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      if (var1 instanceof Activity) {
         this.mErrorLayoutRes = R.layout.agentweb_error_page;
      } else {
         throw new IllegalArgumentException("WebParentLayout context must be activity or activity sub class .");
      }
   }

   private void createErrorLayout() {
      FrameLayout var2 = new FrameLayout(this.getContext());
      var2.setBackgroundColor(-1);
      var2.setId(R.id.mainframe_error_container_id);
      View var3 = this.mErrorView;
      if (var3 == null) {
         LayoutInflater var7 = LayoutInflater.from(this.getContext());
         String var4 = TAG;
         StringBuilder var5 = new StringBuilder();
         var5.append("mErrorLayoutRes:");
         var5.append(this.mErrorLayoutRes);
         LogUtils.i(var4, var5.toString());
         var7.inflate(this.mErrorLayoutRes, var2, true);
      } else {
         var2.addView(var3);
      }

      ViewStub var8 = (ViewStub)this.findViewById(R.id.mainframe_error_viewsub_id);
      int var1 = this.indexOfChild(var8);
      this.removeViewInLayout(var8);
      LayoutParams var9 = this.getLayoutParams();
      this.mErrorLayout = var2;
      if (var9 != null) {
         this.addView(var2, var1, var9);
      } else {
         this.addView(var2, var1);
      }

      var2.setVisibility(0);
      var1 = this.mClickId;
      if (var1 != -1) {
         var3 = var2.findViewById(var1);
         if (var3 != null) {
            var3.setOnClickListener(new OnClickListener(this, var3) {
               final WebParentLayout this$0;
               final View val$clickView;

               {
                  this.this$0 = var1;
                  this.val$clickView = var2;
               }

               public void onClick(View var1) {
                  if (this.this$0.getWebView() != null) {
                     this.val$clickView.setClickable(false);
                     this.this$0.getWebView().reload();
                  }
               }
            });
            return;
         }

         if (LogUtils.isDebug()) {
            LogUtils.e(TAG, "ClickView is null , cannot bind accurate view to refresh or reload .");
         }
      }

      var2.setOnClickListener(new OnClickListener(this, var2) {
         final WebParentLayout this$0;
         final FrameLayout val$mFrameLayout;

         {
            this.this$0 = var1;
            this.val$mFrameLayout = var2;
         }

         public void onClick(View var1) {
            if (this.this$0.getWebView() != null) {
               this.val$mFrameLayout.setClickable(false);
               this.this$0.getWebView().reload();
            }
         }
      });
   }

   void bindController(AbsAgentWebUIController var1) {
      this.mAgentWebUIController = var1;
      var1.bindWebParent(this, (Activity)this.getContext());
   }

   void bindWebView(WebView var1) {
      if (this.mWebView == null) {
         this.mWebView = var1;
      }
   }

   WebView getWebView() {
      return this.mWebView;
   }

   void hideErrorLayout() {
      View var1 = this.findViewById(R.id.mainframe_error_container_id);
      if (var1 != null) {
         var1.setVisibility(8);
      }
   }

   public AbsAgentWebUIController provide() {
      return this.mAgentWebUIController;
   }

   void setErrorLayoutRes(int var1, int var2) {
      this.mClickId = var2;
      if (var2 <= 0) {
         this.mClickId = -1;
      }

      this.mErrorLayoutRes = var1;
      if (var1 <= 0) {
         this.mErrorLayoutRes = R.layout.agentweb_error_page;
      }
   }

   void setErrorView(View var1) {
      this.mErrorView = var1;
   }

   void showPageMainFrameError() {
      FrameLayout var2 = this.mErrorLayout;
      if (var2 != null) {
         var2.setVisibility(0);
      } else {
         this.createErrorLayout();
         var2 = this.mErrorLayout;
      }

      int var1 = this.mClickId;
      if (var1 != -1) {
         View var3 = var2.findViewById(var1);
         if (var3 != null) {
            var3.setClickable(true);
            return;
         }
      }

      var2.setClickable(true);
   }
}
