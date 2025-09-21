package com.google.firebase.database.logging;

public interface Logger {
   Logger.Level getLogLevel();

   void onLogMessage(Logger.Level var1, String var2, String var3, long var4);

   public static enum Level {
      DEBUG,
      ERROR,
      INFO,
      NONE,
      WARN;
      private static final Logger.Level[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Logger.Level var0 = new Logger.Level();
         DEBUG = var0;
         Logger.Level var2 = new Logger.Level();
         INFO = var2;
         Logger.Level var1 = new Logger.Level();
         WARN = var1;
         Logger.Level var3 = new Logger.Level();
         ERROR = var3;
         Logger.Level var4 = new Logger.Level();
         NONE = var4;
         $VALUES = new Logger.Level[]{var0, var2, var1, var3, var4};
      }
   }
}
