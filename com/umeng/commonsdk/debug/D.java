package com.umeng.commonsdk.debug;

import android.util.Log;

public class D implements UInterface {
   @Override
   public void log(String var1, String var2) {
      Log.d(var1, var2);
   }
}
