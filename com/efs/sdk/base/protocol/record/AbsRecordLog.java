package com.efs.sdk.base.protocol.record;

import com.efs.sdk.base.protocol.AbsLog;
import java.util.HashMap;
import java.util.Map;

public abstract class AbsRecordLog extends AbsLog {
   protected HashMap<String, Object> dataMap = new HashMap<>();

   public AbsRecordLog(String var1) {
      super(var1);
   }

   @Override
   public int getBodyType() {
      return 0;
   }

   @Override
   public String getFilePath() {
      return null;
   }

   @Override
   public byte getLogProtocol() {
      return 1;
   }

   public void put(String var1, Object var2) {
      this.dataMap.put(var1, var2);
   }

   public void putMap(Map<String, Object> var1) {
      this.dataMap.putAll(var1);
   }

   public void putNum(String var1, long var2) {
      this.dataMap.put("wl_".concat(String.valueOf(var1)), var2);
   }

   public void putString(String var1, String var2) {
      this.dataMap.put("wk_".concat(String.valueOf(var1)), var2);
   }

   public void putTimestamp(String var1, long var2) {
      this.dataMap.put("wd_".concat(String.valueOf(var1)), var2);
   }
}
