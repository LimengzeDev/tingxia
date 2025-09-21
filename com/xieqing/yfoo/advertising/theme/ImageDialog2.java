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

public class ImageDialog2 extends Dialog {
   static {
      NativeUtil.classes2Init0(494);
   }

   public ImageDialog2(Context var1, JSONObject var2) throws JSONException {
      super(var1, R.style.adverts_img_dialog_theme);
      int var3 = var2.getInt("ad_id");
      JSONObject var6 = var2.getJSONObject("data");
      String var4 = var6.getString("img_link");
      String var7 = var6.getString("tip");
      String var5 = var6.getString("onImageClick");
      String var10 = var6.getString("btnOnClick");
      View var8 = View.inflate(var1, R.layout.adverts_img_dialog_2, null);
      this.setContentView(var8);
      if (var7.trim().length() == 0) {
         ((TextView)var8.findViewById(R.id.tip)).setVisibility(8);
      } else {
         ((TextView)var8.findViewById(R.id.tip)).setVisibility(0);
         ((TextView)var8.findViewById(R.id.tip)).setText(var7);
      }

      ImageView var9 = (ImageView)var8.findViewById(R.id.image);
      Button var11 = (Button)var8.findViewById(R.id.confirm);
      var11.setText(var6.getString("btn"));
      var11.setOnClickListener(new OnClickListener(this, var3, var10) {
         final ImageDialog2 this$0;
         final int val$id;
         final String val$onBtnClick;

         static {
            NativeUtil.classes2Init0(300);
         }

         {
            this.this$0 = var1;
            this.val$id = var2;
            this.val$onBtnClick = var3;
         }

         public native void onClick(View var1);
      });
      var9.setOnClickListener(new OnClickListener(this, var3, var5) {
         final ImageDialog2 this$0;
         final int val$id;
         final String val$onImageClick;

         static {
            NativeUtil.classes2Init0(294);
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

      TaskUtils.pending(new Runnable(this, var9, var4) {
         final ImageDialog2 this$0;
         final String val$link;
         final ImageView val$round;

         static {
            NativeUtil.classes2Init0(295);
         }

         {
            this.this$0 = var1;
            this.val$round = var2;
            this.val$link = var3;
         }

         @Override
         public native void run();
      });
   }

   public native void showOnUI();
}
