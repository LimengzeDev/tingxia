package com.efs.sdk.base.core.f;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.record.AbsRecordLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map.Entry;

public final class b extends AbsRecordLog {
   private String a;
   private String b;
   private String c;
   private String d;

   public b(String var1, String var2, String var3) {
      super("wa");
      this.a = var1;
      this.b = var2;
      this.d = var3;
      SimpleDateFormat var4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS", Locale.CHINA);
      com.efs.sdk.base.core.a.a.a();
      this.c = var4.format(new Date(com.efs.sdk.base.core.a.a.b()));
   }

   @Override
   public final byte[] generate() {
      String var1 = this.generateString();
      if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
         Log.i("efs.base", var1);
      }

      return var1.getBytes();
   }

   @Override
   public final String generateString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("lt=event`");
      var1.append("ev_ct=");
      var1.append(this.a);
      var1.append("`");
      var1.append("ev_ac=");
      var1.append(this.b);
      var1.append("`");
      var1.append("tm=");
      var1.append(this.c);
      var1.append("`");
      var1.append("dn=");
      var1.append(this.d);
      var1.append("`");

      for (Entry var2 : this.dataMap.entrySet()) {
         var1.append((String)var2.getKey());
         var1.append("=");
         var1.append(var2.getValue());
         var1.append("`");
      }

      return var1.subSequence(0, var1.length() - 1).toString();
   }

   @Override
   public final String getLinkId() {
      return "";
   }

   @Override
   public final String getLinkKey() {
      return "";
   }

   @Override
   public final void insertGlobal(com.efs.sdk.base.core.config.a var1) {
      this.dataMap.putAll(var1.a());
      this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
   }
}
