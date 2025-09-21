package com.listendown.music.utils;

import android.content.Context;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.interfaces.OnConfirmListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.interfaces.SimpleCallback;
import com.nmmedit.protect.NativeUtil;

public class XpDialogUtils {
   static {
      NativeUtil.classes2Init0(13);
   }

   public static native void showHintDialog(Context var0, String var1, String var2, OnConfirmListener var3);

   public static native void showNumBerInputDialog(Context var0, String var1, String var2, String var3, OnInputConfirmListener var4);

   public static native void showTextInputDialog(Context var0, String var1, String var2, OnInputConfirmListener var3);

   public static native void showTextInputDialog(Context var0, String var1, String var2, String var3, OnInputConfirmListener var4);

   static class DemoXPopupListener extends SimpleCallback {
      static {
         NativeUtil.classes2Init0(991);
      }

      @Override
      public native void beforeDismiss(BasePopupView var1);

      @Override
      public native boolean onBackPressed(BasePopupView var1);

      @Override
      public native void onCreated(BasePopupView var1);

      @Override
      public native void onDismiss(BasePopupView var1);

      @Override
      public native void onKeyBoardStateChanged(BasePopupView var1, int var2);

      @Override
      public native void onShow(BasePopupView var1);
   }
}
