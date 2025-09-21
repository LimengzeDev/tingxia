package com.umeng.vt.diff;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.vt.diff.util.ClassLoadUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class Channel {
   private static final String UM_VISUAL_IMPRINT = "utm-visual";

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void download() {
      Exception var10000;
      label34: {
         Class var2;
         try {
            var2 = ClassLoadUtil.findClass("com.umeng.vt.vismode.config.ConfigTools");
         } catch (Exception var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label34;
         }

         if (var2 == null) {
            return;
         }

         Method var1;
         try {
            var1 = var2.getMethod("download");
         } catch (Exception var4) {
            var10000 = var4;
            boolean var7 = false;
            break label34;
         }

         if (var1 == null) {
            return;
         }

         try {
            var1.invoke(var2.getMethod("getInstance").invoke(null));
            return;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var8 = false;
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void storeConfig(Map<String, String> var1) {
      Exception var10000;
      label34: {
         Class var2;
         try {
            var2 = ClassLoadUtil.findClass("com.umeng.vt.vismode.config.ConfigTools");
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label34;
         }

         if (var2 == null) {
            return;
         }

         Method var3;
         try {
            var3 = var2.getMethod("storeConfig", Map.class);
         } catch (Exception var5) {
            var10000 = var5;
            boolean var8 = false;
            break label34;
         }

         if (var3 == null) {
            return;
         }

         try {
            var3.invoke(var2.getMethod("getInstance").invoke(null), var1);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var9 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
   }

   public void init(Context var1) {
      if (var1 != null) {
         var1 = var1.getApplicationContext();
         this.loadConfig(var1);
         this.registerListener(var1);
      }
   }

   public void loadConfig(Context var1) {
      String var3 = UMEnvelopeBuild.imprintProperty(var1, "utm-visual", null);
      if (!TextUtils.isEmpty(var3)) {
         String var4 = new String(Base64.decode(var3, 0));
         HashMap var2 = new HashMap();
         var2.put("data-track", var4);
         this.storeConfig(var2);
      }
   }

   public void registerListener(Context var1) {
      ImprintHandler.getImprintService(var1).registImprintCallback("utm-visual", new UMImprintChangeCallback(this, var1) {
         final Channel this$0;
         final Context val$context;

         {
            this.this$0 = var1;
            this.val$context = var2;
         }

         @Override
         public void onImprintValueChanged(String var1, String var2) {
            if ("utm-visual".equals(var1)) {
               this.this$0.loadConfig(this.val$context);
            }
         }
      });
   }
}
