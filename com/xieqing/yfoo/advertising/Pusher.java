package com.xieqing.yfoo.advertising;

import android.app.Activity;
import com.nmmedit.protect.NativeUtil;

public class Pusher {
   private static Pusher instance = new Pusher();
   private long appId;
   private Activity context;

   static {
      NativeUtil.classes2Init0(941);
   }

   private native void checkDeviceFirst();

   public static native Pusher getInstance();

   private native void startApplicationForLaunch();

   private native void takeAppLaunch();

   public native void callbackToUi(Runnable var1);

   public native Activity getContext();

   public native void init(long var1, Activity var3);

   public native void setContext(Activity var1);

   public native void setHost(String var1);

   public native void takeAdverts();

   public native void takeConfirm(int var1);

   public native void takeEvent(String var1);
}
