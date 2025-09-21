package com.google.firebase.database.logging;

import java.io.PrintWriter;
import java.io.StringWriter;

public class LogWrapper {
   private final String component;
   private final Logger logger;
   private final String prefix;

   public LogWrapper(Logger var1, String var2) {
      this(var1, var2, null);
   }

   public LogWrapper(Logger var1, String var2, String var3) {
      this.logger = var1;
      this.component = var2;
      this.prefix = var3;
   }

   private static String exceptionStacktrace(Throwable var0) {
      StringWriter var1 = new StringWriter();
      var0.printStackTrace(new PrintWriter(var1));
      return var1.toString();
   }

   private long now() {
      return System.currentTimeMillis();
   }

   private String toLog(String var1, Object... var2) {
      String var3 = var1;
      if (var2.length > 0) {
         var3 = String.format(var1, var2);
      }

      if (this.prefix != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.prefix);
         var4.append(" - ");
         var4.append(var3);
         var3 = var4.toString();
      }

      return var3;
   }

   public void debug(String var1, Throwable var2, Object... var3) {
      if (this.logsDebug()) {
         String var6 = this.toLog(var1, var3);
         var1 = var6;
         if (var2 != null) {
            StringBuilder var5 = new StringBuilder();
            var5.append(var6);
            var5.append("\n");
            var5.append(exceptionStacktrace(var2));
            var1 = var5.toString();
         }

         this.logger.onLogMessage(Logger.Level.DEBUG, this.component, var1, this.now());
      }
   }

   public void debug(String var1, Object... var2) {
      this.debug(var1, null, var2);
   }

   public void error(String var1, Throwable var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.toLog(var1));
      var3.append("\n");
      var3.append(exceptionStacktrace(var2));
      var1 = var3.toString();
      this.logger.onLogMessage(Logger.Level.ERROR, this.component, var1, this.now());
   }

   public void info(String var1) {
      this.logger.onLogMessage(Logger.Level.INFO, this.component, this.toLog(var1), this.now());
   }

   public boolean logsDebug() {
      boolean var1;
      if (this.logger.getLogLevel().ordinal() <= Logger.Level.DEBUG.ordinal()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void warn(String var1) {
      this.warn(var1, null);
   }

   public void warn(String var1, Throwable var2) {
      String var3 = this.toLog(var1);
      var1 = var3;
      if (var2 != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append("\n");
         var5.append(exceptionStacktrace(var2));
         var1 = var5.toString();
      }

      this.logger.onLogMessage(Logger.Level.WARN, this.component, var1, this.now());
   }
}
