package com.xieqing.yfoo.advertising.theme;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import com.nmmedit.protect.NativeUtil;

public class Broswer extends Activity {
   private Activity last;
   private int lastColor = -1;
   private WebView webView;

   static {
      NativeUtil.classes2Init0(358);
   }

   private native void doChangeWebColor();

   public native void letStatusBarDarkTheme();

   public native void letStatusBarLightTheme();

   protected native void onCreate(Bundle var1);

   protected native void onDestroy();

   public native void setStatusBarColor(int var1);
}
