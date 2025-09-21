package com.efs.sdk.base.core.e;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

public final class b implements ILogEncryptAction {
   @Override
   public final byte[] decrypt(String var1, byte[] var2) {
      try {
         return com.efs.sdk.base.core.util.c.a.a(var2, var1);
      } catch (Exception var3) {
         Log.e("efs.base", "aes decrypt error", var3);
         return null;
      }
   }

   @Override
   public final byte[] encrypt(String var1, byte[] var2) {
      try {
         return com.efs.sdk.base.core.util.c.a.b(var2, var1);
      } catch (Exception var3) {
         Log.e("efs.base", "aes encrypt error", var3);
         return null;
      }
   }

   @Override
   public final int getDeVal() {
      return 2;
   }
}
