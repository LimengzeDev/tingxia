package com.one.yfoo.host;

import android.app.AlertDialog;
import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.text.Html;
import android.util.Log;
import com.one.yfoo.host.HostHelper.TestCall;
import com.one.yfoo.host.utils.ClipboardUtils;
import com.one.yfoo.host.utils.HttpClient;
import com.one.yfoo.host.utils.ResourceUtils;
import com.one.yfoo.host.utils.ToastUtils;
import com.one.yfoo.host.utils.UiKit;
import com.one.yfoo.host.utils.UpdateManager;
import java.util.ArrayList;
import java.util.List;

public class HostHelper {
   private static String TAG;
   private static List<String> sHost;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean connect(String var0) {
      Exception var10000;
      label51: {
         long var2;
         String var14;
         try {
            var2 = System.currentTimeMillis();
            StringBuilder var4 = new StringBuilder();
            var4.append("http://");
            var4.append(var0);
            var4.append("/test.php");
            var14 = var4.toString();
         } catch (Exception var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label51;
         }

         var0 = var14;

         label43: {
            try {
               if (!var14.contains("gosjson")) {
                  break label43;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var20 = false;
               break label51;
            }

            var0 = "http://www.gosjson.com/test.php";
         }

         try {
            var14 = HttpClient.doGet(var0);
            String var6 = TAG;
            StringBuilder var5 = new StringBuilder();
            var5.append("url ");
            var5.append(var0);
            Log.d(var6, var5.toString());
            String var16 = TAG;
            StringBuilder var18 = new StringBuilder();
            var18.append("用时：");
            var18.append(System.currentTimeMillis() - var2);
            var18.append("毫秒");
            Log.d(var16, var18.toString());
            var6 = TAG;
            var5 = new StringBuilder();
            var5.append("body ");
            var5.append(var14);
            Log.d(var6, var5.toString());
         } catch (Exception var9) {
            var10000 = var9;
            boolean var21 = false;
            break label51;
         }

         if (var0 == null) {
            return false;
         }

         try {
            if (var0.equals("")) {
               return false;
            }
         } catch (Exception var8) {
            var10000 = var8;
            boolean var22 = false;
            break label51;
         }

         try {
            return var14.equals("ok");
         } catch (Exception var7) {
            var10000 = var7;
            boolean var23 = false;
         }
      }

      Exception var13 = var10000;
      var13.printStackTrace();
      return false;
   }

   private static void initHost() {
      if (sHost == null) {
         ArrayList var0 = new ArrayList();
         sHost = var0;
         var0.add("8yy.app");
         sHost.add("gosjson.com");
         sHost.add("indabai.com");
         sHost.add("aiapk.ai");
         sHost.add("53at.com");
      }
   }

   public static void showMsg(Context var0) {
      Builder var2 = new Builder(var0);
      ResourceUtils.init(var0);
      int var1 = ResourceUtils.getStringId("app_name");
      StringBuilder var3 = new StringBuilder();
      var3.append("服务器初始化失败，可能会导致软件无法正常使用。建议重启应用或者切换网络。<br/><br/>如频繁弹出此公告，请关注微信公众号：<font color = '#F44236'>");
      var3.append("大明青年");
      var3.append("</font> 回复：<font color = '#F44236'>");
      var3.append(var0.getString(var1));
      var3.append("</font>，获取最新版本。");
      String var4 = var3.toString();
      var2.setTitle("温馨提示").setMessage(Html.fromHtml(var4)).setPositiveButton("确定", null).setNegativeButton("复制公众号", new OnClickListener(var0, "大明青年") {
         final Context val$context;
         final String val$gzhName;

         {
            this.val$context = var1;
            this.val$gzhName = var2;
         }

         public void onClick(DialogInterface var1, int var2) {
            ClipboardUtils.copyText(this.val$context, this.val$gzhName);
            Context var4 = this.val$context;
            StringBuilder var3 = new StringBuilder();
            var3.append("复制成功,");
            var3.append(this.val$gzhName);
            ToastUtils.toast(var4, var3.toString());
         }
      }).show();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void start(Context var0, String var1, TestCall var2) {
      Exception var10000;
      label52: {
         try {
            if (!UpdateManager.isNetworkAvailable(var0)) {
               Builder var11 = new Builder(var0);
               Builder var12 = var11.setTitle("温馨提示").setMessage("无可用网络，请联网后使用软件");
               HostHelper$$ExternalSyntheticLambda0 var3 = new HostHelper$$ExternalSyntheticLambda0(var0);
               AlertDialog var10 = var12.setPositiveButton("退出", var3).create();
               var10.setCancelable(false);
               var10.setCanceledOnTouchOutside(false);
               var10.show();
               return;
            }
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label52;
         }

         try {
            initHost();
         } catch (Exception var7) {
            var10000 = var7;
            boolean var13 = false;
            break label52;
         }

         label42: {
            if (var1 != null) {
               try {
                  if (!var1.equals("")) {
                     break label42;
                  }
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var14 = false;
                  break label52;
               }
            }

            try {
               startTest(var2);
               return;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var15 = false;
               break label52;
            }
         }

         try {
            startTest(var1, var2);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var16 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
      var2.fialed(var9.toString());
   }

   private static void startTest(TestCall var0) {
      try {
         Runnable var1 = new Runnable(var0) {
            final TestCall val$call;

            {
               this.val$call = var1;
            }

            @Override
            public void run() {
               boolean var3 = false;
               int var1 = 0;

               boolean var2;
               while (true) {
                  var2 = var3;
                  if (var1 >= HostHelper.sHost.size()) {
                     break;
                  }

                  if (HostHelper.connect(HostHelper.sHost.get(var1))) {
                     UiKit.post(new HostHelper$2$$ExternalSyntheticLambda1(this.val$call, var1));
                     var2 = true;
                     break;
                  }

                  var1++;
               }

               if (!var2) {
                  UiKit.post(new HostHelper$2$$ExternalSyntheticLambda0(this.val$call));
               }
            }
         };
         Thread var2 = new Thread(var1);
         var2.start();
      } catch (Exception var3) {
         var3.printStackTrace();
         var0.fialed(var3.toString());
      }
   }

   private static void startTest(String var0, TestCall var1) {
      try {
         HostHelper$$ExternalSyntheticLambda3 var3 = new HostHelper$$ExternalSyntheticLambda3(var0, var1);
         Thread var2 = new Thread(var3);
         var2.start();
      } catch (Exception var4) {
         var4.printStackTrace();
         var1.fialed(var4.toString());
      }
   }
}
