package com.listendown.music.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.nmmedit.protect.NativeUtil;

public class DialogUtils extends Dialog {
   public static final int CANCEL = 1;
   public static final int NO_CLICK = 2;
   public static final int OK = 0;
   private static final String TAG = "DialogUtils";
   private TextView button_cancel;
   private TextView button_exit;
   private Context context;
   private TextView tv;

   static {
      NativeUtil.classes2Init0(417);
   }

   public DialogUtils(Context var1, String var2) {
      super(var1, 2131952692);
      this.context = var1;
      View var3 = LayoutInflater.from(this.getContext()).inflate(2131558511, null);
      this.tv = (TextView)var3.findViewById(2131362699);
      TextView var4 = (TextView)var3.findViewById(2131362765);
      this.button_cancel = (TextView)var3.findViewById(2131361939);
      this.button_exit = (TextView)var3.findViewById(2131361941);
      var4.setText(var2);
      this.setContentView(var3);
   }

   public static native void showDialog(String var0, Context var1, DialogUtils.OnClickCallBack var2);

   public static native void showDialog2(String var0, Context var1, DialogUtils.OnClickCallBack var2);

   public native void setOnCancelListener(OnClickListener var1);

   public native void setOnExitListener(OnClickListener var1);

   public native void setTv(String var1);

   public interface OnClickCallBack {
      void OnClick(int var1);
   }
}
