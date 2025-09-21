package org.slf4j.event;

import org.slf4j.Marker;
import org.slf4j.helpers.SubstituteLogger;

public class SubstituteLoggingEvent implements LoggingEvent {
   Object[] argArray;
   Level level;
   SubstituteLogger logger;
   String loggerName;
   Marker marker;
   String message;
   String threadName;
   Throwable throwable;
   long timeStamp;

   @Override
   public Object[] getArgumentArray() {
      return this.argArray;
   }

   @Override
   public Level getLevel() {
      return this.level;
   }

   public SubstituteLogger getLogger() {
      return this.logger;
   }

   @Override
   public String getLoggerName() {
      return this.loggerName;
   }

   @Override
   public Marker getMarker() {
      return this.marker;
   }

   @Override
   public String getMessage() {
      return this.message;
   }

   @Override
   public String getThreadName() {
      return this.threadName;
   }

   @Override
   public Throwable getThrowable() {
      return this.throwable;
   }

   @Override
   public long getTimeStamp() {
      return this.timeStamp;
   }

   public void setArgumentArray(Object[] var1) {
      this.argArray = var1;
   }

   public void setLevel(Level var1) {
      this.level = var1;
   }

   public void setLogger(SubstituteLogger var1) {
      this.logger = var1;
   }

   public void setLoggerName(String var1) {
      this.loggerName = var1;
   }

   public void setMarker(Marker var1) {
      this.marker = var1;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public void setThreadName(String var1) {
      this.threadName = var1;
   }

   public void setThrowable(Throwable var1) {
      this.throwable = var1;
   }

   public void setTimeStamp(long var1) {
      this.timeStamp = var1;
   }
}
