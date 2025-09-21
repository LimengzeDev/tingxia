package com.umeng.commonsdk.debug;

import android.util.Log;

public class E implements UInterface {
   @Override
   public void log(String var1, String var2) {
      Log.e(var1, var2);
   }
}
