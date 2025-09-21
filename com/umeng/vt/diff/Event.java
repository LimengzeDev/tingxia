package com.umeng.vt.diff;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.tunnel.UMChannelAgent;
import com.umeng.vt.diff.util.ClassLoadUtil;
import java.util.Map;

public class Event {
   private static final int MAX_PROPERTY_LENGTH = 128;

   public static void commit(Context var0, View var1, String var2, Map<String, Object> var3, Boolean var4) {
      boolean var5 = var4;
      Integer var15 = 1;
      if (var5) {
         if (UMChannelAgent.init()) {
            if (var1 != null) {
               String var6 = textPropertyFromView(var1);
               if (!TextUtils.isEmpty(var6)) {
                  var3.put("_$!text", var6);
               }

               var3.put("_$!pg", var1.getContext().getClass().getName());
            } else {
               var3.put("_$!pg", var0.getClass().getName());
            }

            var3.put("_$!style", var15);
            var3.put("_$!uapp_pg", getPageName());
            StringBuilder var7 = new StringBuilder();
            var7.append("config:事件名: ");
            var7.append(var2);
            UMRTLog.e("MobclickRT", var7.toString());
            if (var3.containsKey("_$!text")) {
               String var16 = (String)var3.get("_$!text");
               StringBuilder var8 = new StringBuilder();
               var8.append("config:事件名: ");
               var8.append(var2);
               var8.append("; 参数：");
               var8.append(var16);
               UMRTLog.e("MobclickRT", var8.toString());
            }

            if (var3.containsKey("_$!pg")) {
               String var9 = (String)var3.get("_$!pg");
               StringBuilder var17 = new StringBuilder();
               var17.append("config:事件名: ");
               var17.append(var2);
               var17.append("; 页面：");
               var17.append(var9);
               UMRTLog.e("MobclickRT", var17.toString());
            }

            if (var3.containsKey("_$!uapp_pg")) {
               String var10 = (String)var3.get("_$!uapp_pg");
               StringBuilder var18 = new StringBuilder();
               var18.append("config:事件名: ");
               var18.append(var2);
               var18.append("; UApp页面路径：");
               var18.append(var10);
               UMRTLog.e("MobclickRT", var18.toString());
            }

            UMChannelAgent.onDebugEvent(var0, var2, var3);
         }
      } else {
         if (var1 != null) {
            String var22 = textPropertyFromView(var1);
            if (!TextUtils.isEmpty(var22)) {
               var3.put("_$!text", var22);
            }

            var3.put("_$!pg", var1.getContext().getClass().getName());
         } else {
            var3.put("_$!pg", var0.getClass().getName());
         }

         var3.put("_$!style", var15);
         var3.put("_$!uapp_pg", getPageName());
         StringBuilder var11 = new StringBuilder();
         var11.append("release:事件名: ");
         var11.append(var2);
         UMRTLog.e("MobclickRT", var11.toString());
         if (var3.containsKey("_$!text")) {
            String var12 = (String)var3.get("_$!text");
            StringBuilder var19 = new StringBuilder();
            var19.append("release:事件名: ");
            var19.append(var2);
            var19.append("; 参数：");
            var19.append(var12);
            UMRTLog.e("MobclickRT", var19.toString());
         }

         if (var3.containsKey("_$!pg")) {
            String var13 = (String)var3.get("_$!pg");
            StringBuilder var20 = new StringBuilder();
            var20.append("release:事件名: ");
            var20.append(var2);
            var20.append("; 页面：");
            var20.append(var13);
            UMRTLog.e("MobclickRT", var20.toString());
         }

         if (var3.containsKey("_$!uapp_pg")) {
            String var21 = (String)var3.get("_$!uapp_pg");
            StringBuilder var14 = new StringBuilder();
            var14.append("release:事件名: ");
            var14.append(var2);
            var14.append("; UApp页面路径：");
            var14.append(var21);
            UMRTLog.e("MobclickRT", var14.toString());
         }

         MobclickAgent.onEventObject(var0, var2, var3);
      }
   }

   public static String getActivityName(View var0) {
      if (var0 != null) {
         Context var1 = var0.getContext();
         if (var1 != null) {
            Context var2 = var1;
            if (var1 instanceof ContextWrapper) {
               var2 = ((ContextWrapper)var1).getBaseContext();
            }

            if (var2 instanceof Activity) {
               return var2.getClass().getCanonicalName();
            }
         }
      }

      return null;
   }

   public static String getPageName() {
      String var1 = PageNameMonitor.getInstance().getCurrenPageName();
      String var0 = var1;
      if (TextUtils.isEmpty(var1)) {
         var0 = "";
      }

      return var0;
   }

   public static String getPageName(View var0) {
      String var2 = getPageName();
      if (var2 != null && !var2.equals("") && !var2.equals("VT")) {
         return var2;
      } else {
         String var1 = getActivityName(var0);
         if (var1 == null || var1.equals("")) {
            var1 = "VT";
         }

         return var1;
      }
   }

   public static void init(Context var0, String var1, String var2, int var3, String var4) {
   }

   public static void openDebug(String var0) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void reflectTrack(Context var0, String var1, Map<String, Object> var2) {
      Class var3;
      try {
         var3 = ClassLoadUtil.findClass("com.umeng.analytics.MobclickAgent");
      } catch (Exception var6) {
         boolean var10001 = false;
         return;
      }

      if (var3 != null) {
         try {
            var7 = var3.getMethod("onEvent", Context.class, String.class, Map.class);
         } catch (Exception var5) {
            boolean var8 = false;
            return;
         }

         if (var7 != null) {
            try {
               var7.invoke(null, var0, var1, var2);
            } catch (Exception var4) {
               boolean var9 = false;
            }
         }
      }
   }

   private static String textPropertyFromView(View var0) {
      boolean var5 = var0 instanceof TextView;
      Object var7 = null;
      String var6;
      if (var5) {
         CharSequence var9 = ((TextView)var0).getText();
         var6 = (String)var7;
         if (var9 != null) {
            var6 = var9.toString();
         }
      } else {
         var6 = (String)var7;
         if (var0 instanceof ViewGroup) {
            StringBuilder var8 = new StringBuilder();
            ViewGroup var11 = (ViewGroup)var0;
            int var4 = var11.getChildCount();
            int var1 = 0;
            boolean var2 = false;

            while (var1 < var4 && var8.length() < 128) {
               String var10 = textPropertyFromView(var11.getChildAt(var1));
               boolean var3 = var2;
               if (var10 != null) {
                  var3 = var2;
                  if (var10.length() > 0) {
                     if (var2) {
                        var8.append(", ");
                     }

                     var8.append(var10);
                     var3 = true;
                  }
               }

               var1++;
               var2 = var3;
            }

            if (var8.length() > 128) {
               var6 = var8.substring(0, 128);
            } else {
               var6 = (String)var7;
               if (var2) {
                  var6 = var8.toString();
               }
            }
         }
      }

      return var6;
   }
}
