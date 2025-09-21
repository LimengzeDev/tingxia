package com.just.agentweb;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.google.android.material.bottomsheet.BottomSheetDialog;

public class DefaultDesignUIController extends DefaultUIController {
   private static final int RECYCLERVIEW_ID = 4097;
   private Activity mActivity = null;
   private BottomSheetDialog mBottomSheetDialog;
   private LayoutInflater mLayoutInflater;
   private WebParentLayout mWebParentLayout;

   private Adapter getAdapter(String[] var1, Callback var2) {
      return new Adapter<DefaultDesignUIController.BottomSheetHolder>(this, var1, var2) {
         final DefaultDesignUIController this$0;
         final Callback val$callback;
         final String[] val$ways;

         {
            this.this$0 = var1;
            this.val$ways = var2;
            this.val$callback = var3;
         }

         public int getItemCount() {
            return this.val$ways.length;
         }

         public void onBindViewHolder(DefaultDesignUIController.BottomSheetHolder var1, int var2) {
            TypedValue var3 = new TypedValue();
            this.this$0.mActivity.getTheme().resolveAttribute(16843534, var3, true);
            var1.mTextView.setBackgroundResource(var3.resourceId);
            var1.mTextView.setText(this.val$ways[var2]);
            var1.mTextView.setOnClickListener(new OnClickListener(this, var2) {
               final <unrepresentable> this$1;
               final int val$i;

               {
                  this.this$1 = var1;
                  this.val$i = var2;
               }

               public void onClick(View var1) {
                  if (this.this$1.this$0.mBottomSheetDialog != null && this.this$1.this$0.mBottomSheetDialog.isShowing()) {
                     this.this$1.this$0.mBottomSheetDialog.dismiss();
                  }

                  Message var2 = Message.obtain();
                  var2.what = this.val$i;
                  this.this$1.val$callback.handleMessage(var2);
               }
            });
         }

         public DefaultDesignUIController.BottomSheetHolder onCreateViewHolder(ViewGroup var1, int var2) {
            return new DefaultDesignUIController.BottomSheetHolder(this.this$0.mLayoutInflater.inflate(17367043, var1, false));
         }
      };
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onJsAlertInternal(WebView var1, String var2) {
      Activity var3 = this.mActivity;
      if (var3 != null && !var3.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var3.isDestroyed()) {
            return;
         }

         label36:
         try {
            AgentWebUtils.show(var1, var2, -1, -1, var3.getResources().getColor(R.color.black), null, -1, null);
         } catch (Throwable var5) {
            if (LogUtils.isDebug()) {
               var5.printStackTrace();
            }
            break label36;
         }
      }
   }

   private void showChooserInternal(WebView var1, String var2, String[] var3, Callback var4) {
      Activity var7 = this.mActivity;
      if (var7 != null && !var7.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var7.isDestroyed()) {
            return;
         }

         String var6 = super.TAG;
         StringBuilder var5 = new StringBuilder();
         var5.append("url:");
         var5.append(var2);
         var5.append("  ways:");
         var5.append(var3[0]);
         LogUtils.i(var6, var5.toString());
         if (this.mBottomSheetDialog == null) {
            this.mBottomSheetDialog = new BottomSheetDialog(var7);
            RecyclerView var8 = new RecyclerView(var7);
            var8.setLayoutManager(new LinearLayoutManager(var7));
            var8.setId(4097);
            this.mBottomSheetDialog.setContentView(var8);
         }

         ((RecyclerView)this.mBottomSheetDialog.getDelegate().findViewById(4097)).setAdapter(this.getAdapter(var3, var4));
         this.mBottomSheetDialog.setOnCancelListener(new OnCancelListener(this, var4) {
            final DefaultDesignUIController this$0;
            final Callback val$callback;

            {
               this.this$0 = var1;
               this.val$callback = var2;
            }

            public void onCancel(DialogInterface var1) {
               Callback var2 = this.val$callback;
               if (var2 != null) {
                  var2.handleMessage(Message.obtain(null, -1));
               }
            }
         });
         this.mBottomSheetDialog.show();
      }
   }

   @Override
   protected void bindSupportWebParent(WebParentLayout var1, Activity var2) {
      super.bindSupportWebParent(var1, var2);
      this.mActivity = var2;
      this.mWebParentLayout = var1;
      this.mLayoutInflater = LayoutInflater.from(var2);
   }

   @Override
   public void onForceDownloadAlert(String var1, Callback var2) {
      super.onForceDownloadAlert(var1, var2);
   }

   @Override
   public void onJsAlert(WebView var1, String var2, String var3) {
      this.onJsAlertInternal(var1, var3);
   }

   @Override
   public void onJsConfirm(WebView var1, String var2, String var3, JsResult var4) {
      super.onJsConfirm(var1, var2, var3, var4);
   }

   @Override
   public void onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5) {
      super.onJsPrompt(var1, var2, var3, var4, var5);
   }

   @Override
   public void onSelectItemsPrompt(WebView var1, String var2, String[] var3, Callback var4) {
      this.showChooserInternal(var1, var2, var3, var4);
   }

   @Override
   public void onShowMessage(String var1, String var2) {
      Activity var3 = this.mActivity;
      if (var3 != null && !var3.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var3.isDestroyed()) {
            return;
         }

         if (!TextUtils.isEmpty(var2) && var2.contains("performDownload")) {
            return;
         }

         this.onJsAlertInternal(this.mWebParentLayout.getWebView(), var1);
      }
   }

   private static class BottomSheetHolder extends ViewHolder {
      TextView mTextView;

      public BottomSheetHolder(View var1) {
         super(var1);
         this.mTextView = (TextView)var1.findViewById(16908308);
      }
   }
}
