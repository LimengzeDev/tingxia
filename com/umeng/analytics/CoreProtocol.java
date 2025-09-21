package com.umeng.analytics;

import android.content.Context;
import com.umeng.analytics.pro.o;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMSenderStateNotify;
import org.json.JSONObject;

public class CoreProtocol implements UMLogDataProtocol, UMSenderStateNotify {
   private static Context a;

   private CoreProtocol() {
   }

   public static CoreProtocol getInstance(Context var0) {
      if (a == null && var0 != null) {
         a = var0.getApplicationContext();
      }

      return CoreProtocol.a.a;
   }

   @Override
   public void onConnectionAvailable() {
      o.a(a).a();
   }

   @Override
   public void onSenderIdle() {
      o.a(a).b();
   }

   @Override
   public void removeCacheData(Object var1) {
      o.a(a).a(var1);
   }

   @Override
   public JSONObject setupReportData(long var1) {
      return o.a(a).a(var1);
   }

   @Override
   public void workEvent(Object var1, int var2) {
      o.a(a).a(var1, var2);
   }

   private static class a {
      private static final CoreProtocol a = new CoreProtocol();
   }
}
