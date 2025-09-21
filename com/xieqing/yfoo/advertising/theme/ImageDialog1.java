package com.xieqing.yfoo.advertising.theme;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.nmmedit.protect.NativeUtil;
import com.xieqing.yfoo.advertising.R;
import com.xieqing.yfoo.advertising.utils.TaskUtils;
import org.json.JSONException;
import org.json.JSONObject;

public class ImageDialog1 extends Dialog {
   static {
      NativeUtil.classes2Init0(495);
   }

   public ImageDialog1(Context var1, JSONObject var2) throws JSONException {
      super(var1, R.style.adverts_img_dialog_theme);
      int var3 = var2.getInt("ad_id");
      JSONObject var5 = var2.getJSONObject("data");
      String var8 = var5.getString("img_link");
      String var4 = var5.getString("onImageClick");
      View var7 = View.inflate(var1, R.layout.adverts_img_dialog_1, null);
      this.setContentView(var7);
      ImageView var6 = (ImageView)var7.findViewById(R.id.image);
      var7.findViewById(R.id.close).setOnClickListener(new OnClickListener(this) {
         final ImageDialog1 this$0;

         static {
            NativeUtil.classes2Init0(975);
         }

         {
            this.this$0 = var1;
         }

         public native void onClick(View var1);
      });
      var6.setOnClickListener(new OnClickListener(this, var3, var4) {
         final ImageDialog1 this$0;
         final int val$id;
         final String val$onImageClick;

         static {
            NativeUtil.classes2Init0(976);
         }

         {
            this.this$0 = var1;
            this.val$id = var2;
            this.val$onImageClick = var3;
         }

         public native void onClick(View var1);
      });
      if (var5.getString("allowBackCancel").equals("true")) {
         this.setCancelable(true);
         this.setCanceledOnTouchOutside(true);
      } else {
         this.setCancelable(false);
         this.setCanceledOnTouchOutside(false);
      }

      TaskUtils.pending(new Runnable(this, var6, var8) {
         final ImageDialog1 this$0;
         final String val$link;
         final ImageView val$round;

         static {
            NativeUtil.classes2Init0(959);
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
