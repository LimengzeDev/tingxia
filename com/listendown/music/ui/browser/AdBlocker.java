package com.listendown.music.ui.browser;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.nmmedit.protect.NativeUtil;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.HashSet;
import java.util.Set;

public class AdBlocker {
   private static final Set<String> AD_HOSTS = new HashSet<>();
   private static final String AD_HOSTS_FILE = "hosts";
   private static boolean IS_INIT;

   static {
      NativeUtil.classes2Init0(944);
   }

   public static native void addHost(String var0);

   public static native WebResourceResponse createEmptyResource();

   public static native String getHost(String var0) throws MalformedURLException;

   public static native void init(Context var0);

   public static native boolean isAd(String var0);

   private static native boolean isAdHost(String var0);

   private static native void loadFromAssets(Context var0, String var1) throws IOException;
}
