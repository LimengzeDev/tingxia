package com.efs.sdk.base.protocol;

public abstract class AbsLog implements ILogProtocol {
   private String cp = "none";
   private byte de = 1;
   private String logType;

   public AbsLog(String var1) {
      this.logType = var1;
   }

   @Override
   public String getLogType() {
      return this.logType;
   }

   public boolean isCp() {
      return !this.cp.equals("none");
   }

   public boolean isDe() {
      return this.de != 1;
   }

   public void setCp(String var1) {
      this.cp = var1;
   }

   public void setDe(byte var1) {
      this.de = var1;
   }
}
