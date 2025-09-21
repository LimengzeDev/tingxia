package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import org.json.JSONObject;

public class UMSLEnvelopeBuild {
   private static final String TAG = "UMSLEnvelopeBuild";
   private static boolean isEncryptEnabled;
   public static Context mContext;
   public static String module;

   public static boolean isReadyBuildNew(Context var0, UMLogDataProtocol.UMBusinessType var1) {
      return false;
   }

   public static void setEncryptEnabled(boolean var0) {
      isEncryptEnabled = var0;
   }

   public JSONObject buildSLBaseHeader(Context var1) {
      (new Thread(this, var1) {
         final Context a;
         final UMSLEnvelopeBuild b;

         {
            this.b = var1;
            this.a = var2;
         }

         @Override
         public void run() {
            try {
               Looper.prepare();
               Toast.makeText(this.a.getApplicationContext(), "基础组件库9.3.x版本仅支持6.2.0及更高版本推送SDK、7.1.0及更高版本分享SDK。", 1).show();
               Looper.loop();
            } finally {
               return;
            }
         }
      }).start();
      Log.e("UMLog", "基础组件库9.3.x版本仅支持6.2.0及更高版本推送SDK、7.1.0及更高版本分享SDK。");
      return null;
   }

   public JSONObject buildSLEnvelope(Context var1, JSONObject var2, JSONObject var3, String var4) {
      return null;
   }
}
