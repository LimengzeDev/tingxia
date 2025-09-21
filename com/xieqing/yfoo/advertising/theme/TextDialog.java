package com.xieqing.yfoo.advertising.theme;

import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.nmmedit.protect.NativeUtil;
import org.json.JSONException;
import org.json.JSONObject;

public class TextDialog {
   private Activity activity;
   private Builder builder;

   static {
      NativeUtil.classes2Init0(951);
   }

   public TextDialog(Activity var1, JSONObject var2) throws JSONException {
      this.activity = var1;
      int var3 = var2.getInt("ad_id");
      var2 = var2.getJSONObject("data");
      String var4 = var2.getString("onConfirmClick");
      this.builder = new Builder(var1).setTitle(var2.getString("title")).setPositiveButton(var2.getString("confirm"), new OnClickListener(this, var3, var4) {
         final TextDialog this$0;
         final int val$id;
         final String val$onConfirmClick;

         static {
            NativeUtil.classes2Init0(18);
         }

         {
            this.this$0 = var1;
            this.val$id = var2;
            this.val$onConfirmClick = var3;
         }

         public native void onClick(DialogInterface var1, int var2);
      }).setMessage(var2.getString("content"));
      if (var2.getString("showCancelBtn").equals("true")) {
         this.builder.setNegativeButton("取消", null);
      }

      if (var2.getString("allowBackCancel").equals("true")) {
         this.builder.setCancelable(true);
      } else {
         this.builder.setCancelable(false);
      }
   }

   public native void show();
}
