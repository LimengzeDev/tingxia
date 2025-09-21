package org.slf4j.impl;

import android.util.Log;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MarkerIgnoringBase;
import org.slf4j.helpers.MessageFormatter;

class AndroidLoggerAdapter extends MarkerIgnoringBase {
   private static final long serialVersionUID = -1227274521521287937L;

   AndroidLoggerAdapter(String var1) {
      this.name = var1;
   }

   private void formatAndLog(int var1, String var2, Object... var3) {
      if (this.isLoggable(var1)) {
         FormattingTuple var4 = MessageFormatter.arrayFormat(var2, var3);
         this.logInternal(var1, var4.getMessage(), var4.getThrowable());
      }
   }

   private boolean isLoggable(int var1) {
      return Log.isLoggable(this.name, var1);
   }

   private void log(int var1, String var2, Throwable var3) {
      if (this.isLoggable(var1)) {
         this.logInternal(var1, var2, var3);
      }
   }

   private void logInternal(int var1, String var2, Throwable var3) {
      String var4 = var2;
      if (var3 != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append('\n');
         var5.append(Log.getStackTraceString(var3));
         var4 = var5.toString();
      }

      Log.println(var1, this.name, var4);
   }

   @Override
   public void debug(String var1) {
      this.log(3, var1, null);
   }

   @Override
   public void debug(String var1, Object var2) {
      this.formatAndLog(3, var1, var2);
   }

   @Override
   public void debug(String var1, Object var2, Object var3) {
      this.formatAndLog(3, var1, var2, var3);
   }

   @Override
   public void debug(String var1, Throwable var2) {
      this.log(2, var1, var2);
   }

   @Override
   public void debug(String var1, Object... var2) {
      this.formatAndLog(3, var1, var2);
   }

   @Override
   public void error(String var1) {
      this.log(6, var1, null);
   }

   @Override
   public void error(String var1, Object var2) {
      this.formatAndLog(6, var1, var2);
   }

   @Override
   public void error(String var1, Object var2, Object var3) {
      this.formatAndLog(6, var1, var2, var3);
   }

   @Override
   public void error(String var1, Throwable var2) {
      this.log(6, var1, var2);
   }

   @Override
   public void error(String var1, Object... var2) {
      this.formatAndLog(6, var1, var2);
   }

   @Override
   public void info(String var1) {
      this.log(4, var1, null);
   }

   @Override
   public void info(String var1, Object var2) {
      this.formatAndLog(4, var1, var2);
   }

   @Override
   public void info(String var1, Object var2, Object var3) {
      this.formatAndLog(4, var1, var2, var3);
   }

   @Override
   public void info(String var1, Throwable var2) {
      this.log(4, var1, var2);
   }

   @Override
   public void info(String var1, Object... var2) {
      this.formatAndLog(4, var1, var2);
   }

   @Override
   public boolean isDebugEnabled() {
      return this.isLoggable(3);
   }

   @Override
   public boolean isErrorEnabled() {
      return this.isLoggable(6);
   }

   @Override
   public boolean isInfoEnabled() {
      return this.isLoggable(4);
   }

   @Override
   public boolean isTraceEnabled() {
      return this.isLoggable(2);
   }

   @Override
   public boolean isWarnEnabled() {
      return this.isLoggable(5);
   }

   @Override
   public void trace(String var1) {
      this.log(2, var1, null);
   }

   @Override
   public void trace(String var1, Object var2) {
      this.formatAndLog(2, var1, var2);
   }

   @Override
   public void trace(String var1, Object var2, Object var3) {
      this.formatAndLog(2, var1, var2, var3);
   }

   @Override
   public void trace(String var1, Throwable var2) {
      this.log(2, var1, var2);
   }

   @Override
   public void trace(String var1, Object... var2) {
      this.formatAndLog(2, var1, var2);
   }

   @Override
   public void warn(String var1) {
      this.log(5, var1, null);
   }

   @Override
   public void warn(String var1, Object var2) {
      this.formatAndLog(5, var1, var2);
   }

   @Override
   public void warn(String var1, Object var2, Object var3) {
      this.formatAndLog(5, var1, var2, var3);
   }

   @Override
   public void warn(String var1, Throwable var2) {
      this.log(5, var1, var2);
   }

   @Override
   public void warn(String var1, Object... var2) {
      this.formatAndLog(5, var1, var2);
   }
}
