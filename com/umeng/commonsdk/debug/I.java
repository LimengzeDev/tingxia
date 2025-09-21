package com.umeng.commonsdk.debug;

import android.util.Log;

public class I implements UInterface {
   @Override
   public void log(String var1, String var2) {
      Log.i(var1, var2);
   }
}
