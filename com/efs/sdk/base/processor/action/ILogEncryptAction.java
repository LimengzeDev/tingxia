package com.efs.sdk.base.processor.action;

public interface ILogEncryptAction {
   byte[] decrypt(String var1, byte[] var2);

   byte[] encrypt(String var1, byte[] var2);

   int getDeVal();
}
