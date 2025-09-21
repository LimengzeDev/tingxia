package com.listendown.music.utils.okhttpUtils;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.nmmedit.protect.NativeUtil;
import java.util.Map;
import okhttp3.Headers;

public class OkHttpUtil {
   static OkHttpUtil.CallBack callBack;
   static OkHttpUtil.GetFileCallBack getFileCallBack;
   private final OkHttpUtil.MainHandler mainHandler = new OkHttpUtil.MainHandler();
   private final OkHttpUtil.MainHandler2 mainHandler2 = new OkHttpUtil.MainHandler2();

   static {
      NativeUtil.classes2Init0(500);
   }

   public static native String URLDecoder(String var0, String var1);

   public static native String URLEncoder(String var0, String var1);

   public static native String URLEncoder2(String var0, String var1);

   public static native boolean getNetworkStatus(Context var0);

   public native Headers SetHeaders(Map<String, String> var1);

   public native void get(String var1, OkHttpUtil.CallBack var2);

   public native void get(String var1, String var2, String var3, OkHttpUtil.CallBack var4);

   public native void get(String var1, Map<String, String> var2, OkHttpUtil.CallBack var3);

   public native void getChildThread(String var1, OkHttpUtil.CallBack var2);

   public native void getFile(String var1, OkHttpUtil.GetFileCallBack var2);

   public native void post(String var1, String var2, OkHttpUtil.CallBack var3);

   public native void post(String var1, String var2, Map<String, String> var3, OkHttpUtil.CallBack var4);

   public native void post(String var1, Map<String, String> var2, Map<String, String> var3, OkHttpUtil.CallBack var4);

   public native void postFormatJson(String var1, String var2, OkHttpUtil.CallBack var3);

   public native void postFormatJson(String var1, String var2, Map<String, String> var3, OkHttpUtil.CallBack var4);

   public interface CallBack {
      void onCallBack(String var1, int var2);
   }

   public interface GetFileCallBack {
      void onGetFile(byte[] var1, int var2);
   }

   public static class Holder {
      private String body = "";
      private OkHttpUtil.CallBack callBack;
      int code = 0;
      byte[] data = null;
      private OkHttpUtil.GetFileCallBack getFileCallBack;
   }

   static class MainHandler extends Handler {
      static {
         NativeUtil.classes2Init0(150);
      }

      public native void handleMessage(Message var1);
   }

   static class MainHandler2 extends Handler {
      static {
         NativeUtil.classes2Init0(273);
      }

      public native void handleMessage(Message var1);
   }
}
