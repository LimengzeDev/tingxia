package com.umeng.commonsdk.debug;

import android.util.Log;

public class W implements UInterface {
   @Override
   public void log(String var1, String var2) {
      Log.w(var1, var2);
   }
}
