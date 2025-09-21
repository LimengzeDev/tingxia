package com.xieqing.yfoo.advertising.theme;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.nmmedit.protect.NativeUtil;
import com.xieqing.yfoo.advertising.R;
import com.xieqing.yfoo.advertising.utils.TaskUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class ImageDialog3 extends Dialog {
   static {
      NativeUtil.classes2Init0(493);
   }

   public ImageDialog3(Context var1, JSONObject var2) throws JSONException {
      super(var1, R.style.adverts_img_dialog_theme);
      int var3 = var2.getInt("ad_id");
      JSONObject var6 = var2.getJSONObject("data");
      String var4 = var6.getString("img_link");
      String var13 = var6.getString("icon_link");
      String var8 = var6.getString("title");
      String var9 = var6.getString("content");
      String var5 = var6.getString("onImageClick");
      String var7 = var6.getString("btnOnClick");
      View var11 = View.inflate(var1, R.layout.adverts_img_dialog_3, null);
      this.setContentView(var11);
      ImageView var12 = (ImageView)var11.findViewById(R.id.image);
      ImageView var10 = (ImageView)var11.findViewById(R.id.icon);
      ((TextView)var11.findViewById(R.id.title)).setText(var8);
      ((TextView)var11.findViewById(R.id.content)).setText(var9);
      Button var14 = (Button)var11.findViewById(R.id.confirm);
      var14.setText(var6.getString("btn"));
      var14.setOnClickListener(new OnClickListener(this, var3, var7) {
         final ImageDialog3 this$0;
         final int val$id;
         final String val$onBtnClick;

         static {
            NativeUtil.classes2Init0(746);
         }

         {
            this.this$0 = var1;
            this.val$id = var2;
            this.val$onBtnClick = var3;
         }

         public native void onClick(View var1);
      });
      var12.setOnClickListener(new OnClickListener(this, var3, var5) {
         final ImageDialog3 this$0;
         final int val$id;
         final String val$onImageClick;

         static {
            NativeUtil.classes2Init0(747);
         }

         {
            this.this$0 = var1;
            this.val$id = var2;
            this.val$onImageClick = var3;
         }

         public native void onClick(View var1);
      });
      if (var6.getString("allowBackCancel").equals("true")) {
         this.setCancelable(true);
         this.setCanceledOnTouchOutside(true);
      } else {
         this.setCancelable(false);
         this.setCanceledOnTouchOutside(false);
      }

      TaskUtils.pending(new Runnable(this, var12, var4, var10, var13) {
         final ImageDialog3 this$0;
         final ImageView val$icon;
         final String val$icon_link;
         final String val$link;
         final ImageView val$round;

         static {
            NativeUtil.classes2Init0(744);
         }

         {
            this.this$0 = var1;
            this.val$round = var2;
            this.val$link = var3;
            this.val$icon = var4;
            this.val$icon_link = var5;
         }

         @Override
         public native void run();
      });
   }

   public native void showOnUI();
}
