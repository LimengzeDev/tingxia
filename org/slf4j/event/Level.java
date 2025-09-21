package org.slf4j.event;

public enum Level {
   DEBUG,
   ERROR,
   INFO,
   TRACE,
   WARN;

   private static final Level[] $VALUES;
   private int levelInt;
   private String levelStr;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Level var2 = new Level(40, "ERROR");
      ERROR = var2;
      Level var1 = new Level(30, "WARN");
      WARN = var1;
      Level var0 = new Level(20, "INFO");
      INFO = var0;
      Level var3 = new Level(10, "DEBUG");
      DEBUG = var3;
      Level var4 = new Level(0, "TRACE");
      TRACE = var4;
      $VALUES = new Level[]{var2, var1, var0, var3, var4};
   }

   private Level(int var3, String var4) {
      this.levelInt = var3;
      this.levelStr = var4;
   }

   public int toInt() {
      return this.levelInt;
   }

   @Override
   public String toString() {
      return this.levelStr;
   }
}
