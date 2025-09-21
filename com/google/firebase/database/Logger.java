package com.google.firebase.database;

public interface Logger {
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
         Logger.Level var1 = new Logger.Level();
         DEBUG = var1;
         Logger.Level var3 = new Logger.Level();
         INFO = var3;
         Logger.Level var4 = new Logger.Level();
         WARN = var4;
         Logger.Level var2 = new Logger.Level();
         ERROR = var2;
         Logger.Level var0 = new Logger.Level();
         NONE = var0;
         $VALUES = new Logger.Level[]{var1, var3, var4, var2, var0};
      }
   }
}
