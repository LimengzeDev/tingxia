package com.google.android.exoplayer2.decoder;

public class CryptoException extends Exception {
   public final int errorCode;

   public CryptoException(int var1, String var2) {
      super(var2);
      this.errorCode = var1;
   }
}
