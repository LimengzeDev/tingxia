package com.efs.sdk.memoryinfo;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;

final class b {
   final EfsReporter a;
   boolean b;
   final Context mContext;

   public b(Context var1, EfsReporter var2) {
      this.mContext = var1.getApplicationContext();
      this.a = var2;
      this.b = false;
   }
}
