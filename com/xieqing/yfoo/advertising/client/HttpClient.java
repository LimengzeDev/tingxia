package com.xieqing.yfoo.advertising.client;

import android.app.Activity;
import android.widget.ImageView;
import com.nmmedit.protect.NativeUtil;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

public class HttpClient {
   public static String HOST;
   public static final String URL_LAUNCH = "appForLaunch";
   private static final String report = "/api/v1/report";
   private static final String takeAdverts = "/api/v1/takeAdverts";

   static {
      NativeUtil.classes2Init0(106);
   }

   private static native byte[] formatBody(ClientMap var0);

   public static native ClientMap getCommonHeader(String var0);

   private static native void handleResult(JSONObject var0, Activity var1) throws JSONException;

   public static native void loadImage(ImageView var0, String var1);

   private static native void setHeader(HttpURLConnection var0, ClientMap var1);

   public static native void takeAdverts(long var0, Activity var2);

   public static native boolean takePost(String var0, ClientMap var1);
}
