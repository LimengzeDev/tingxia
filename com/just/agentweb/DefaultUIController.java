package com.just.agentweb;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.res.Resources;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AlertDialog.Builder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class DefaultUIController extends AbsAgentWebUIController {
   private Activity mActivity;
   private AlertDialog mAlertDialog;
   private AlertDialog mAskOpenOtherAppDialog;
   protected AlertDialog mConfirmDialog;
   private JsPromptResult mJsPromptResult = null;
   private JsResult mJsResult = null;
   private ProgressDialog mProgressDialog;
   private AlertDialog mPromptDialog = null;
   private Resources mResources;
   private WebParentLayout mWebParentLayout;

   public DefaultUIController() {
      this.mAskOpenOtherAppDialog = null;
      this.mResources = null;
   }

   private void onForceDownloadAlertInternal(Callback var1) {
      Activity var2 = this.mActivity;
      if (var2 != null && !var2.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var2.isDestroyed()) {
            return;
         }

         new Builder(var2)
            .setTitle(this.mResources.getString(R.string.agentweb_tips))
            .setMessage(this.mResources.getString(R.string.agentweb_honeycomblow))
            .setNegativeButton(this.mResources.getString(R.string.agentweb_download), new OnClickListener(this, var1) {
               final DefaultUIController this$0;
               final Callback val$callback;

               {
                  this.this$0 = var1;
                  this.val$callback = var2;
               }

               public void onClick(DialogInterface var1, int var2) {
                  if (var1 != null) {
                     var1.dismiss();
                  }

                  Callback var3 = this.val$callback;
                  if (var3 != null) {
                     var3.handleMessage(Message.obtain());
                  }
               }
            })
            .setPositiveButton(this.mResources.getString(R.string.agentweb_cancel), new OnClickListener(this) {
               final DefaultUIController this$0;

               {
                  this.this$0 = var1;
               }

               public void onClick(DialogInterface var1, int var2) {
                  if (var1 != null) {
                     var1.dismiss();
                  }
               }
            })
            .create()
            .show();
      }
   }

   private void onJsConfirmInternal(String var1, JsResult var2) {
      String var3 = super.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("activity:");
      var4.append(this.mActivity.hashCode());
      var4.append("  ");
      LogUtils.i(var3, var4.toString());
      Activity var5 = this.mActivity;
      if (var5 == null || var5.isFinishing()) {
         this.toCancelJsresult(var2);
      } else if (VERSION.SDK_INT >= 17 && var5.isDestroyed()) {
         this.toCancelJsresult(var2);
      } else {
         if (this.mConfirmDialog == null) {
            this.mConfirmDialog = new Builder(var5).setMessage(var1).setNegativeButton(17039360, new OnClickListener(this) {
               final DefaultUIController this$0;

               {
                  this.this$0 = var1;
               }

               public void onClick(DialogInterface var1, int var2) {
                  DefaultUIController var3 = this.this$0;
                  var3.toDismissDialog(var3.mConfirmDialog);
                  DefaultUIController var4 = this.this$0;
                  var4.toCancelJsresult(var4.mJsResult);
               }
            }).setPositiveButton(17039370, new OnClickListener(this) {
               final DefaultUIController this$0;

               {
                  this.this$0 = var1;
               }

               public void onClick(DialogInterface var1, int var2) {
                  DefaultUIController var3 = this.this$0;
                  var3.toDismissDialog(var3.mConfirmDialog);
                  if (this.this$0.mJsResult != null) {
                     this.this$0.mJsResult.confirm();
                  }
               }
            }).setOnCancelListener(new OnCancelListener(this) {
               final DefaultUIController this$0;

               {
                  this.this$0 = var1;
               }

               public void onCancel(DialogInterface var1) {
                  var1.dismiss();
                  DefaultUIController var2 = this.this$0;
                  var2.toCancelJsresult(var2.mJsResult);
               }
            }).create();
         }

         this.mConfirmDialog.setMessage(var1);
         this.mJsResult = var2;
         this.mConfirmDialog.show();
      }
   }

   private void onJsPromptInternal(String var1, String var2, JsPromptResult var3) {
      Activity var4 = this.mActivity;
      if (var4 == null || var4.isFinishing()) {
         var3.cancel();
      } else if (VERSION.SDK_INT >= 17 && var4.isDestroyed()) {
         var3.cancel();
      } else {
         if (this.mPromptDialog == null) {
            EditText var5 = new EditText(var4);
            var5.setText(var2);
            this.mPromptDialog = new Builder(var4).setView(var5).setTitle(var1).setNegativeButton(17039360, new OnClickListener(this) {
               final DefaultUIController this$0;

               {
                  this.this$0 = var1;
               }

               public void onClick(DialogInterface var1, int var2) {
                  DefaultUIController var3 = this.this$0;
                  var3.toDismissDialog(var3.mPromptDialog);
                  DefaultUIController var4 = this.this$0;
                  var4.toCancelJsresult(var4.mJsPromptResult);
               }
            }).setPositiveButton(17039370, new OnClickListener(this, var5) {
               final DefaultUIController this$0;
               final EditText val$et;

               {
                  this.this$0 = var1;
                  this.val$et = var2;
               }

               public void onClick(DialogInterface var1, int var2) {
                  DefaultUIController var3 = this.this$0;
                  var3.toDismissDialog(var3.mPromptDialog);
                  if (this.this$0.mJsPromptResult != null) {
                     this.this$0.mJsPromptResult.confirm(this.val$et.getText().toString());
                  }
               }
            }).setOnCancelListener(new OnCancelListener(this) {
               final DefaultUIController this$0;

               {
                  this.this$0 = var1;
               }

               public void onCancel(DialogInterface var1) {
                  var1.dismiss();
                  DefaultUIController var2 = this.this$0;
                  var2.toCancelJsresult(var2.mJsPromptResult);
               }
            }).create();
         }

         this.mJsPromptResult = var3;
         this.mPromptDialog.show();
      }
   }

   private void showChooserInternal(String[] var1, Callback var2) {
      Activity var3 = this.mActivity;
      if (var3 != null && !var3.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var3.isDestroyed()) {
            return;
         }

         AlertDialog var4 = new Builder(var3).setSingleChoiceItems(var1, -1, new OnClickListener(this, var2) {
            final DefaultUIController this$0;
            final Callback val$callback;

            {
               this.this$0 = var1;
               this.val$callback = var2;
            }

            public void onClick(DialogInterface var1, int var2) {
               var1.dismiss();
               String var4 = this.this$0.TAG;
               StringBuilder var3 = new StringBuilder();
               var3.append("which:");
               var3.append(var2);
               LogUtils.i(var4, var3.toString());
               if (this.val$callback != null) {
                  Message var5 = Message.obtain();
                  var5.what = var2;
                  this.val$callback.handleMessage(var5);
               }
            }
         }).setOnCancelListener(new OnCancelListener(this, var2) {
            final DefaultUIController this$0;
            final Callback val$callback;

            {
               this.this$0 = var1;
               this.val$callback = var2;
            }

            public void onCancel(DialogInterface var1) {
               var1.dismiss();
               Callback var2 = this.val$callback;
               if (var2 != null) {
                  var2.handleMessage(Message.obtain(null, -1));
               }
            }
         }).create();
         this.mAlertDialog = var4;
         var4.show();
      }
   }

   private void toCancelJsresult(JsResult var1) {
      if (var1 != null) {
         var1.cancel();
      }
   }

   @Override
   protected void bindSupportWebParent(WebParentLayout var1, Activity var2) {
      this.mActivity = var2;
      this.mWebParentLayout = var1;
      this.mResources = var2.getResources();
   }

   @Override
   public void onCancelLoading() {
      Activity var1 = this.mActivity;
      if (var1 != null && !var1.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var1.isDestroyed()) {
            return;
         }

         ProgressDialog var2 = this.mProgressDialog;
         if (var2 != null && var2.isShowing()) {
            this.mProgressDialog.dismiss();
         }

         this.mProgressDialog = null;
      }
   }

   @Override
   public void onForceDownloadAlert(String var1, Callback var2) {
      this.onForceDownloadAlertInternal(var2);
   }

   @Override
   public void onJsAlert(WebView var1, String var2, String var3) {
      AgentWebUtils.toastShowShort(var1.getContext().getApplicationContext(), var3);
   }

   @Override
   public void onJsConfirm(WebView var1, String var2, String var3, JsResult var4) {
      this.onJsConfirmInternal(var3, var4);
   }

   @Override
   public void onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5) {
      this.onJsPromptInternal(var3, var4, var5);
   }

   @Override
   public void onLoading(String var1) {
      Activity var2 = this.mActivity;
      if (var2 != null && !var2.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var2.isDestroyed()) {
            return;
         }

         if (this.mProgressDialog == null) {
            this.mProgressDialog = new ProgressDialog(var2);
         }

         this.mProgressDialog.setCancelable(false);
         this.mProgressDialog.setCanceledOnTouchOutside(false);
         this.mProgressDialog.setMessage(var1);
         this.mProgressDialog.show();
      }
   }

   @Override
   public void onMainFrameError(WebView var1, int var2, String var3, String var4) {
      var3 = super.TAG;
      StringBuilder var5 = new StringBuilder();
      var5.append("mWebParentLayout onMainFrameError:");
      var5.append(this.mWebParentLayout);
      LogUtils.i(var3, var5.toString());
      WebParentLayout var6 = this.mWebParentLayout;
      if (var6 != null) {
         var6.showPageMainFrameError();
      }
   }

   @Override
   public void onOpenPagePrompt(WebView var1, String var2, Callback var3) {
      LogUtils.i(super.TAG, "onOpenPagePrompt");
      Activity var4 = this.mActivity;
      if (var4 != null && !var4.isFinishing()) {
         if (VERSION.SDK_INT >= 17 && var4.isDestroyed()) {
            return;
         }

         if (this.mAskOpenOtherAppDialog == null) {
            this.mAskOpenOtherAppDialog = new Builder(var4)
               .setMessage(this.mResources.getString(R.string.agentweb_leave_app_and_go_other_page, new Object[]{AgentWebUtils.getApplicationName(var4)}))
               .setTitle(this.mResources.getString(R.string.agentweb_tips))
               .setNegativeButton(17039360, new OnClickListener(this, var3) {
                  final DefaultUIController this$0;
                  final Callback val$callback;

                  {
                     this.this$0 = var1;
                     this.val$callback = var2;
                  }

                  public void onClick(DialogInterface var1, int var2) {
                     Callback var3 = this.val$callback;
                     if (var3 != null) {
                        var3.handleMessage(Message.obtain(null, -1));
                     }
                  }
               })
               .setPositiveButton(this.mResources.getString(R.string.agentweb_leave), new OnClickListener(this, var3) {
                  final DefaultUIController this$0;
                  final Callback val$callback;

                  {
                     this.this$0 = var1;
                     this.val$callback = var2;
                  }

                  public void onClick(DialogInterface var1, int var2) {
                     Callback var3 = this.val$callback;
                     if (var3 != null) {
                        var3.handleMessage(Message.obtain(null, 1));
                     }
                  }
               })
               .create();
         }

         this.mAskOpenOtherAppDialog.show();
      }
   }

   @Override
   public void onPermissionRequest(PermissionRequest var1) {
      String[] var2 = var1.getResources();
      HashSet var4 = new HashSet<>(Arrays.asList(var2));
      ArrayList var3 = new ArrayList(var4.size());
      if (var4.contains("android.webkit.resource.VIDEO_CAPTURE")) {
         var3.add("android.permission.CAMERA");
      }

      if (var4.contains("android.webkit.resource.AUDIO_CAPTURE")) {
         var3.add("android.permission.RECORD_AUDIO");
      }

      if (var3.isEmpty()) {
         var1.grant(var2);
      } else {
         List var6 = AgentWebUtils.getDeniedPermissions(this.mActivity, var3.toArray(new String[0]));
         if (var6.isEmpty()) {
            var1.grant(var2);
         } else {
            Action var5 = Action.createPermissionsAction(var6.toArray(new String[0]));
            var5.setPermissionListener(new AgentActionFragment.PermissionListener(this, var6, var1, var2) {
               final DefaultUIController this$0;
               final List val$denyPermission;
               final PermissionRequest val$request;
               final String[] val$resources;

               {
                  this.this$0 = var1;
                  this.val$denyPermission = var2;
                  this.val$request = var3;
                  this.val$resources = var4;
               }

               @Override
               public void onRequestPermissionsResult(String[] var1, int[] var2, Bundle var3) {
                  if (AgentWebUtils.getDeniedPermissions(this.this$0.mActivity, this.val$denyPermission.toArray(new String[0])).isEmpty()) {
                     this.val$request.grant(this.val$resources);
                  } else {
                     this.val$request.deny();
                  }
               }
            });
            AgentActionFragment.start(this.mActivity, var5);
         }
      }
   }

   @Override
   public void onPermissionsDeny(String[] var1, String var2, String var3) {
   }

   @Override
   public void onSelectItemsPrompt(WebView var1, String var2, String[] var3, Callback var4) {
      this.showChooserInternal(var3, var4);
   }

   @Override
   public void onShowMainFrame() {
      WebParentLayout var1 = this.mWebParentLayout;
      if (var1 != null) {
         var1.hideErrorLayout();
      }
   }

   @Override
   public void onShowMessage(String var1, String var2) {
      if (TextUtils.isEmpty(var2) || !var2.contains("performDownload")) {
         AgentWebUtils.toastShowShort(this.mActivity.getApplicationContext(), var1);
      }
   }

   @Override
   public void onShowSslCertificateErrorDialog(WebView var1, SslErrorHandler var2, SslError var3) {
      Builder var5 = new Builder(this.mActivity);
      int var4 = var3.getPrimaryError();
      Activity var6;
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  var6 = this.mActivity;
                  var4 = R.string.agentweb_message_show_ssl_error;
               } else {
                  var6 = this.mActivity;
                  var4 = R.string.agentweb_message_show_ssl_untrusted;
               }
            } else {
               var6 = this.mActivity;
               var4 = R.string.agentweb_message_show_ssl_hostname_mismatch;
            }
         } else {
            var6 = this.mActivity;
            var4 = R.string.agentweb_message_show_ssl_expired;
         }
      } else {
         var6 = this.mActivity;
         var4 = R.string.agentweb_message_show_ssl_not_yet_valid;
      }

      String var7 = var6.getString(var4);
      StringBuilder var9 = new StringBuilder();
      var9.append(var7);
      var9.append(this.mActivity.getString(R.string.agentweb_message_show_continue));
      String var8 = var9.toString();
      var5.setTitle(this.mActivity.getString(R.string.agentweb_title_ssl_error));
      var5.setMessage(var8);
      var5.setPositiveButton(R.string.agentweb_continue, new OnClickListener(this, var2) {
         final DefaultUIController this$0;
         final SslErrorHandler val$handler;

         {
            this.this$0 = var1;
            this.val$handler = var2;
         }

         public void onClick(DialogInterface var1, int var2) {
            this.val$handler.proceed();
         }
      });
      var5.setNegativeButton(R.string.agentweb_cancel, new OnClickListener(this, var2) {
         final DefaultUIController this$0;
         final SslErrorHandler val$handler;

         {
            this.this$0 = var1;
            this.val$handler = var2;
         }

         public void onClick(DialogInterface var1, int var2) {
            this.val$handler.cancel();
         }
      });
      var5.show();
   }
}
