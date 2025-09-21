package com.yfoo.appupdate;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.liulishuo.filedownloader.connection.FileDownloadUrlConnection.Configuration;
import com.liulishuo.filedownloader.connection.FileDownloadUrlConnection.Creator;
import com.miyouquan.library.DVPermissionUtils;
import com.miyouquan.library.DVPermissionUtils.OnPermissionListener;
import com.yfoo.appupdate.util.DownloadDialog;
import com.yfoo.appupdate.util.FileUtils;
import com.yfoo.appupdate.util.LogUtil;
import com.yfoo.appupdate.util.ParseWebView;
import com.yfoo.appupdate.util.Utils;
import java.io.File;

public class UpDateActivity extends Activity {
   public static final String KEY_CONTENT = "content";
   public static final String KEY_IS_ForcedUpdating = "isForcedUpdating";
   public static final String KEY_IS_LinearChain = "isLinearChain";
   public static final String KEY_LAN_ZOU_DIR_URL = "lanZouDirUlr";
   public static final String KEY_LAN_ZOU_URL = "lanZouUlr";
   public static final String KEY_LIKE = "link";
   public static final String KEY_VERSIONS_NAME = "versionsName";
   private static final String TAG = "UpDateActivity";
   private static int bgType;
   private String apkPath;
   private ImageView img_close;
   private boolean isLinearChain = false;
   private String lanZouDirUlr;
   private String lanZouUrl;
   private TextView tv_content;
   private TextView tv_copy;
   private TextView tv_update;
   private TextView tv_version;
   private String url;

   public UpDateActivity() {
      this.apkPath = "";
      this.url = "";
   }

   private void download(String var1) {
      FileUtils.delFile(this.apkPath);
      StringBuilder var2 = new StringBuilder();
      var2.append("apkPath: ");
      var2.append(this.apkPath);
      var2.append("  url: ");
      var2.append(var1);
      LogUtil.D("UpDateActivity", var2.toString());
      DownloadDialog var3 = new DownloadDialog(this);
      var3.show();
      var3.commentPopup.setInfo(0, "正在下载", 0, 0, "安装");
      var3.commentPopup.setOnClickCallBack(new DownloadDialog.OnClickCallBack(this, 0) {
         final UpDateActivity this$0;
         final int val$finalDownloadId;

         {
            this.this$0 = var1;
            this.val$finalDownloadId = var2;
         }

         @Override
         public void OnClick(String var1, View var2) {
            if (var1.equals("取消")) {
               FileDownloader.getImpl().pause(this.val$finalDownloadId);
               FileUtils.delFile(this.this$0.apkPath);
            } else {
               this.this$0.installingAPK();
            }
         }
      });
      LogUtil.D("UpDateActivity", "开始下载......");
      FileDownloader.getImpl().create(var1).setPath(this.apkPath).setListener(new FileDownloadListener(this, var3) {
         final UpDateActivity this$0;
         final DownloadDialog val$dialog;

         {
            this.this$0 = var1;
            this.val$dialog = var2;
         }

         protected void blockComplete(BaseDownloadTask var1) {
         }

         protected void completed(BaseDownloadTask var1) {
            this.val$dialog.commentPopup.setInfo(100, "下载完成", var1.getSmallFileSoFarBytes(), var1.getSmallFileSoFarBytes(), "安装");
            this.this$0.installingAPK();
            this.val$dialog.commentPopup.setButtonEnabled(true);
         }

         protected void connected(BaseDownloadTask var1, String var2, boolean var3, int var4, int var5) {
            var1.getId();
         }

         protected void error(BaseDownloadTask var1, Throwable var2) {
            Toast.makeText(this.this$0, "下载错误,已复制链接请打开浏览器下载", 0).show();
            StringBuilder var3 = new StringBuilder();
            var3.append("error: ");
            var3.append(var2);
            var3.append("");
            Log.d("UpDateActivity", var3.toString());
            UpDateActivity var4 = this.this$0;
            Utils.putTextIntoClip(var4, var4.lanZouUrl);
            UpDateActivity var5 = this.this$0;
            Utils.openUrl(var5, var5.lanZouUrl);
         }

         protected void paused(BaseDownloadTask var1, int var2, int var3) {
         }

         protected void pending(BaseDownloadTask var1, int var2, int var3) {
         }

         protected void progress(BaseDownloadTask var1, int var2, int var3) {
            float var4 = (float)var2 / (float)var3;
            DownloadDialog.DownloadPopup var5 = this.val$dialog.commentPopup;
            var4 *= 100.0F;
            var5.setInfo((int)var4, "正在下载", var2, var3, "安装");
            StringBuilder var6 = new StringBuilder();
            var6.append(var4);
            var6.append("");
            LogUtil.D("progress: ", var6.toString());
         }

         protected void retry(BaseDownloadTask var1, Throwable var2, int var3, int var4) {
         }

         protected void warn(BaseDownloadTask var1) {
         }
      }).start();
      var3.show();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void initData() {
      Exception var10000;
      label28: {
         boolean var1;
         try {
            if (this.getIntent() == null) {
               return;
            }

            Intent var2 = this.getIntent();
            this.url = var2.getStringExtra("link");
            this.tv_content.setText(var2.getStringExtra("content"));
            this.tv_version.setText(var2.getStringExtra("versionsName"));
            var1 = var2.getBooleanExtra("isForcedUpdating", true);
            this.isLinearChain = var2.getBooleanExtra("isLinearChain", false);
            this.lanZouUrl = var2.getStringExtra("lanZouUlr");
            this.lanZouDirUlr = var2.getStringExtra("lanZouDirUlr");
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label28;
         }

         if (!var1) {
            return;
         }

         try {
            this.img_close.setVisibility(8);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var7 = false;
         }
      }

      Exception var6 = var10000;
      StringBuilder var3 = new StringBuilder();
      var3.append(var6);
      var3.append("");
      LogUtil.D("initData", var3.toString());
   }

   private void initDownloader() {
      FileDownloader.setupOnApplicationOnCreate(this.getApplication())
         .connectionCreator(new Creator(new Configuration().connectTimeout(15000).readTimeout(15000)))
         .commit();
   }

   private void initView() {
      LinearLayout var2 = (LinearLayout)this.findViewById(R.id.llBg);
      int var1 = bgType;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 == 4) {
                     var2.setBackground(ContextCompat.getDrawable(this, R.drawable.dialog_bg5));
                  }
               } else {
                  var2.setBackground(ContextCompat.getDrawable(this, R.drawable.dialog_bg4));
               }
            } else {
               var2.setBackground(ContextCompat.getDrawable(this, R.drawable.dialog_bg));
            }
         } else {
            var2.setBackground(ContextCompat.getDrawable(this, R.drawable.dialog_bg3));
         }
      } else {
         var2.setBackground(ContextCompat.getDrawable(this, R.drawable.dialog_bg2));
      }

      ImageView var3 = (ImageView)this.findViewById(R.id.img_close);
      this.img_close = var3;
      var3.setOnClickListener(new UpDateActivity$$ExternalSyntheticLambda0(this));
      TextView var4 = (TextView)this.findViewById(R.id.tv_copy);
      this.tv_copy = var4;
      var4.setOnClickListener(new OnClickListener(this) {
         final UpDateActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            UpDateActivity var2 = this.this$0;
            Utils.setClipboardText(var2, var2.url);
            Toast.makeText(this.this$0, "已复制链接", 0).show();
         }
      });
      this.tv_version = (TextView)this.findViewById(R.id.tv_version);
      TextView var5 = (TextView)this.findViewById(R.id.tv_content);
      this.tv_content = var5;
      var5.setMovementMethod(new ScrollingMovementMethod());
      TextView var6 = (TextView)this.findViewById(R.id.tv_update);
      this.tv_update = var6;
      var6.setOnClickListener(new OnClickListener(this) {
         final UpDateActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (this.this$0.isLinearChain) {
               UpDateActivity var2 = this.this$0;
               var2.download(var2.url);
            } else {
               UpDateActivity var3 = this.this$0;
               var3.paresLanzous(var3.lanZouUrl);
            }
         }
      });
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void installingAPK() {
      Exception var10000;
      label43: {
         int var1;
         Intent var2;
         try {
            var2 = new Intent("android.intent.action.VIEW");
            var1 = VERSION.SDK_INT;
         } catch (Exception var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label43;
         }

         if (var1 >= 24) {
            try {
               var2.setFlags(1);
               StringBuilder var3 = new StringBuilder();
               var3.append("getPackageName: com.yfoo.wkDownloader.fileProvider----");
               var3.append(this.getApplicationContext().getPackageName());
               LogUtil.E("UpDateActivity", var3.toString());
               String var11 = this.getApplicationContext().getPackageName();
               StringBuilder var4 = new StringBuilder();
               var4.append("fileProvider:");
               var4.append(var11);
               Log.d("UpDateActivity", var4.toString());
               File var14 = new File(this.apkPath);
               var2.setDataAndType(FileProvider.getUriForFile(this, var11, var14), "application/vnd.android.package-archive");
            } catch (Exception var8) {
               var10000 = var8;
               boolean var15 = false;
               break label43;
            }
         } else {
            try {
               File var12 = new File(this.apkPath);
               var2.setDataAndType(Uri.fromFile(var12), "application/vnd.android.package-archive");
               var2.setFlags(268435456);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var16 = false;
               break label43;
            }
         }

         try {
            this.startActivity(var2);
            return;
         } catch (Exception var6) {
            var10000 = var6;
            boolean var17 = false;
         }
      }

      Exception var10 = var10000;
      StringBuilder var13 = new StringBuilder();
      var13.append("运行时错误: ");
      var13.append(var10);
      LogUtil.E("UpDateActivity", var13.toString());

      try {
         FileUtils.openFile(this, this.apkPath);
      } catch (Exception var5) {
         var5.printStackTrace();
         Utils.openUrl(this, this.lanZouUrl);
      }
   }

   private void paresLanzous(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("paresLanzous: ");
      var2.append(var1);
      Log.d("UpDateActivity", var2.toString());
      ProgressDialog var4 = ProgressDialog.show(this, "", "正在获取...", true, true);
      ParseWebView var3 = new ParseWebView(this);
      var3.paresLink(var1.trim());
      var3.setOnCallBack(new ParseWebView.OnCallBack(this, var4) {
         final UpDateActivity this$0;
         final ProgressDialog val$dialog;

         {
            this.this$0 = var1;
            this.val$dialog = var2;
         }

         @Override
         public void onError(String var1) {
            this.val$dialog.dismiss();
            UpDateActivity var2 = this.this$0;
            var2.download(var2.url);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Override
         public void onSuccess(String var1) {
            this.val$dialog.dismiss();

            Exception var10000;
            label36: {
               boolean var2;
               try {
                  var2 = TextUtils.isEmpty(var1);
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var10001 = false;
                  break label36;
               }

               if (!var2) {
                  try {
                     if (var1.contains(".apk")) {
                        StringBuilder var3 = new StringBuilder();
                        var3.append("UpDateActivity.this.url:  ");
                        var3.append(var1);
                        Log.d("UpDateActivity", var3.toString());
                        this.this$0.download(var1);
                        return;
                     }
                  } catch (Exception var5) {
                     var10000 = var5;
                     boolean var11 = false;
                     break label36;
                  }
               }

               try {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("UpDateActivity.this.url: ");
                  var9.append(this.this$0.url);
                  Log.d("UpDateActivity", var9.toString());
                  UpDateActivity var10 = this.this$0;
                  var10.download(var10.url);
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var12 = false;
               }
            }

            Exception var7 = var10000;
            var7.printStackTrace();
            UpDateActivity var8 = this.this$0;
            var8.download(var8.url);
         }
      });
   }

   public static void setBgType(int var0) {
      bgType = var0;
   }

   public static void upDate(Context var0, String var1, String var2, String var3, String var4, String var5, boolean var6, boolean var7) {
      Intent var8 = new Intent(var0, UpDateActivity.class);
      var8.putExtra("link", var1);
      var8.putExtra("content", var2);
      var8.putExtra("versionsName", var3);
      var8.putExtra("isForcedUpdating", var6);
      var8.putExtra("isLinearChain", var7);
      var8.putExtra("lanZouUlr", var4);
      var8.putExtra("lanZouDirUlr", var5);
      var0.startActivity(var8);
   }

   public static void upDate(Context var0, String var1, String var2, String var3, boolean var4, boolean var5) {
      Intent var6 = new Intent(var0, UpDateActivity.class);
      var6.putExtra("link", var1);
      var6.putExtra("content", var2);
      var6.putExtra("versionsName", var3);
      var6.putExtra("isForcedUpdating", var4);
      var6.putExtra("isLinearChain", var5);
      var0.startActivity(var6);
   }

   public void getPermission() {
      String[] var1 = DVPermissionUtils.arrayConcatAll(DVPermissionUtils.PERMISSION_FILE_STORAGE);
      if (!DVPermissionUtils.verifyHasPermission(this.getApplicationContext(), var1)) {
         DVPermissionUtils.requestPermissions(this.getApplicationContext(), var1, new OnPermissionListener(this) {
            final UpDateActivity this$0;

            {
               this.this$0 = var1;
            }

            public void onPermissionDenied() {
               Toast.makeText(this.this$0.getApplicationContext(), "权限申请失败,请允许存储权限才能正常更新", 0).show();
            }

            public void onPermissionGranted() {
            }
         });
      }
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setContentView(R.layout.activity_up_datae);
      this.initDownloader();
      this.apkPath = FileUtils.getThisAppInstallDir(this).concat("/update.apk");
      this.initView();
      this.initData();
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      return var1 == 4 ? true : super.onKeyDown(var1, var2);
   }
}
