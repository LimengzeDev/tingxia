package com.google.firebase.database.logging;

import android.util.Log;
import java.util.List;

public class AndroidLogger extends DefaultLogger {
   public AndroidLogger(Logger.Level var1, List<String> var2) {
      super(var1, var2);
   }

   @Override
   protected String buildLogMessage(Logger.Level var1, String var2, String var3, long var4) {
      return var3;
   }

   @Override
   protected void debug(String var1, String var2) {
      Log.d(var1, var2);
   }

   @Override
   protected void error(String var1, String var2) {
      Log.e(var1, var2);
   }

   @Override
   protected void info(String var1, String var2) {
      Log.i(var1, var2);
   }

   @Override
   protected void warn(String var1, String var2) {
      Log.w(var1, var2);
   }
}
