package com.just.agentweb;

import android.view.View;
import android.webkit.WebChromeClient.CustomViewCallback;

public interface IVideo {
   boolean isVideoState();

   void onHideCustomView();

   void onShowCustomView(View var1, CustomViewCallback var2);
}
