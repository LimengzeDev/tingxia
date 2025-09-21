package com.listendown.music.ui.browser;

import android.content.Context;
import android.view.View.OnClickListener;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.nmmedit.protect.NativeUtil;

public class WeChatDialog extends CenterPopupView {
   OnClickListener onClickListener;
   private String weChatQrCodeImageUrl = "";
   private BasePopupView xp;

   static {
      NativeUtil.classes2Init0(263);
   }

   public WeChatDialog(Context var1) {
      super(var1);
   }

   @Override
   protected native int getImplLayoutId();

   @Override
   protected native void onCreate();

   @Override
   protected native void onDismiss();

   public native void setOnClickListener(OnClickListener var1);

   public native void setWeChatQrCodeImageUrl(String var1);

   public native void showDialog();
}
