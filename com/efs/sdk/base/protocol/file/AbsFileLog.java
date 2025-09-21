package com.efs.sdk.base.protocol.file;

import com.efs.sdk.base.protocol.AbsLog;

public abstract class AbsFileLog extends AbsLog {
   AbsFileLog(String var1) {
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
      return 2;
   }
}
