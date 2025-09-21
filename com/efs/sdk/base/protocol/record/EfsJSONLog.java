package com.efs.sdk.base.protocol.record;

import com.efs.sdk.base.core.config.a;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import org.json.JSONObject;

public class EfsJSONLog extends AbsRecordLog {
   public EfsJSONLog(String var1) {
      super(var1);
      this.put("type", var1);
   }

   @Override
   public byte[] generate() {
      String var1 = this.generateString();
      if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
         Log.i("efs.base", var1);
      }

      return var1.getBytes();
   }

   @Override
   public String generateString() {
      return new JSONObject(this.dataMap).toString();
   }

   @Override
   public String getLinkId() {
      return this.dataMap.containsKey("w_frmid") ? String.valueOf(this.dataMap.get("w_frmid")) : null;
   }

   @Override
   public String getLinkKey() {
      return this.dataMap.containsKey("w_linkKey") ? String.valueOf(this.dataMap.get("w_linkKey")) : null;
   }

   @Override
   public void insertGlobal(a var1) {
      this.dataMap.putAll(var1.a());
      this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
   }
}
