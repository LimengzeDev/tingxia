package com.umeng.tunnel;

import android.content.Context;
import android.util.Log;
import java.util.Map;

public class UMChannelAgent {
   private static final String TAG = "UMChannelAgent";
   private static final String UMENG_VCHANNEL = "com.umeng.commonsdk.vchannel.Sender";
   private static boolean vChannelReady;

   static {
      label19:
      try {
         if (Class.forName("com.umeng.commonsdk.vchannel.Sender") != null) {
            vChannelReady = true;
         }
      } finally {
         break label19;
      }
   }

   public static boolean init() {
      if (!vChannelReady) {
         Log.e("UMChannelAgent", "--->>> Umeng tunnel module depends on common library, please integrate common first.");
      }

      return vChannelReady;
   }

   public static void onDebugEvent(Context var0, String var1, Map<String, Object> var2) {
      reflectOnEvent(var0, var1, var2);
   }

   private static void reflectOnEvent(Context var0, String var1, Map<String, Object> var2) {
      try {
         Class.forName("com.umeng.commonsdk.vchannel.Sender").getMethod("onEvent", Context.class, String.class, Map.class).invoke(null, var0, var1, var2);
      } catch (ClassNotFoundException var3) {
         Log.e("UMChannelAgent", "--->>> Can not find class com.umeng.commonsdk.vchannel.sender .");
      } catch (NoSuchMethodException var4) {
         Log.e("UMChannelAgent", "--->>> Can not find method onEvent .");
      } catch (SecurityException var5) {
         Log.e("UMChannelAgent", "--->>> Security exception is thrown when we find onEvent method !");
      } catch (Exception var6) {
         Log.e("UMChannelAgent", "--->>> Exception is thrown when onEvent method is called !");
      }
   }

   private static void reflectSetCustomHeader(Map<String, String> var0) {
      try {
         Class.forName("com.umeng.commonsdk.vchannel.Sender").getMethod("setCustomHeader", Map.class).invoke(null, var0);
      } catch (ClassNotFoundException var1) {
         Log.e("UMChannelAgent", "--->>> Can not find class com.umeng.commonsdk.vchannel.sender .");
      } catch (NoSuchMethodException var2) {
         Log.e("UMChannelAgent", "--->>> Can not find method setCustomHeader .");
      } catch (SecurityException var3) {
         Log.e("UMChannelAgent", "--->>> Security exception is thrown when we find setCustomHeader method !");
      } catch (Exception var4) {
         Log.e("UMChannelAgent", "--->>> Exception is thrown when setCustomHeader method is called !");
      }
   }

   public static void setCustomHeader(Map<String, String> var0) {
      reflectSetCustomHeader(var0);
   }
}
