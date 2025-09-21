package com.listendown.music.widget;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.nmmedit.protect.NativeUtil;

public class MMToast extends Toast {
   public MMToast(Context var1) {
      super(var1);
   }

   public static class Builder {
      private Activity activity;
      private Context context;
      private boolean isSuccess = true;
      private String message;

      static {
         NativeUtil.classes2Init0(71);
      }

      public Builder(Context var1) {
         this.context = var1;
         this.activity = (Activity)var1;
      }

      public native MMToast create();

      public native MMToast create(int var1);

      public native MMToast create2();

      public native MMToast.Builder setMessage(String var1);

      public native MMToast.Builder setSuccess(boolean var1);
   }
}
