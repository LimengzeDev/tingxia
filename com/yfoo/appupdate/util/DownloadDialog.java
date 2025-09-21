package com.yfoo.appupdate.util;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.yfoo.appupdate.R;

public class DownloadDialog {
   private static final String TAG = "DownloadDialog";
   public final DownloadDialog.DownloadPopup commentPopup;
   private final Context context;
   private View root;
   private BasePopupView xp;

   public DownloadDialog(Context var1) {
      this.context = var1;
      this.commentPopup = new DownloadDialog.DownloadPopup(var1);
   }

   public void dismiss() {
      BasePopupView var1 = this.xp;
      if (var1 != null) {
         var1.dismiss();
      }
   }

   public void show() {
      XPopup.Builder var2 = new XPopup.Builder(this.context);
      Boolean var1 = false;
      this.xp = var2.dismissOnTouchOutside(var1).dismissOnBackPressed(var1).asCustom(this.commentPopup).show();
   }

   public static class DownloadPopup extends CenterPopupView {
      private final Context context;
      private ProgressBar mProgressBar;
      private DownloadDialog.OnClickCallBack onClickCallBack;
      private TextView tv_button;
      private TextView tv_download_size;
      private TextView tv_progress;
      private TextView tv_title;

      public DownloadPopup(Context var1) {
         super(var1);
         this.context = var1;
      }

      protected int getImplLayoutId() {
         return R.layout.dialog_download;
      }

      protected void onCreate() {
         super.onCreate();
         TextView var1 = (TextView)this.findViewById(R.id.tv_button);
         this.tv_button = var1;
         var1.setOnClickListener(new OnClickListener(this) {
            final DownloadDialog.DownloadPopup this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               if (this.this$0.onClickCallBack != null) {
                  this.this$0.onClickCallBack.OnClick(this.this$0.tv_button.getText().toString(), var1);
               }
            }
         });
         this.tv_title = (TextView)this.findViewById(R.id.tv_title);
         this.tv_progress = (TextView)this.findViewById(R.id.tv_progress);
         this.tv_download_size = (TextView)this.findViewById(R.id.tv_download_size);
         ProgressBar var2 = (ProgressBar)this.findViewById(R.id.progress);
         this.mProgressBar = var2;
         var2.setMax(100);
      }

      public void setButtonEnabled(boolean var1) {
         TextView var2 = this.tv_button;
         if (var2 != null) {
            var2.setEnabled(var1);
            if (var1) {
               this.tv_button.setBackgroundResource(R.drawable.bg_blue4);
            } else {
               this.tv_button.setBackgroundResource(R.drawable.bg_gray4);
            }
         }
      }

      public void setButtonVisibility(int var1) {
         TextView var2 = this.tv_button;
         if (var2 != null) {
            var2.setVisibility(var1);
         }
      }

      public void setInfo(int var1, String var2, int var3, int var4, String var5) {
         ProgressBar var6 = this.mProgressBar;
         if (var6 != null) {
            if (this.tv_title != null) {
               if (this.tv_download_size != null) {
                  if (this.tv_button != null) {
                     if (this.tv_progress != null) {
                        var6.setProgress(var1);
                        StringBuilder var11 = new StringBuilder();
                        var11.append("getProgress: ");
                        var11.append(this.mProgressBar.getProgress());
                        var11.append("");
                        LogUtil.D("DownloadDialog", var11.toString());
                        this.tv_title.setText(var2);
                        StringBuilder var7 = new StringBuilder();
                        var7.append(TextUtil.covertSize(this.context, (long)var3));
                        var7.append("/");
                        var7.append(TextUtil.covertSize(this.context, (long)var4));
                        var2 = var7.toString();
                        this.tv_download_size.setText(var2);
                        this.tv_button.setText(var5);
                        StringBuilder var9 = new StringBuilder();
                        var9.append(var1);
                        var9.append("%");
                        var2 = var9.toString();
                        this.tv_progress.setText(var2);
                     }
                  }
               }
            }
         }
      }

      public void setOnClickCallBack(DownloadDialog.OnClickCallBack var1) {
         this.onClickCallBack = var1;
      }
   }

   public interface OnClickCallBack {
      void OnClick(String var1, View var2);
   }
}
