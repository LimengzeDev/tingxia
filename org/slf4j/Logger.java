package org.slf4j;

public interface Logger {
   String ROOT_LOGGER_NAME = "ROOT";

   void debug(String var1);

   void debug(String var1, Object var2);

   void debug(String var1, Object var2, Object var3);

   void debug(String var1, Throwable var2);

   void debug(String var1, Object... var2);

   void debug(Marker var1, String var2);

   void debug(Marker var1, String var2, Object var3);

   void debug(Marker var1, String var2, Object var3, Object var4);

   void debug(Marker var1, String var2, Throwable var3);

   void debug(Marker var1, String var2, Object... var3);

   void error(String var1);

   void error(String var1, Object var2);

   void error(String var1, Object var2, Object var3);

   void error(String var1, Throwable var2);

   void error(String var1, Object... var2);

   void error(Marker var1, String var2);

   void error(Marker var1, String var2, Object var3);

   void error(Marker var1, String var2, Object var3, Object var4);

   void error(Marker var1, String var2, Throwable var3);

   void error(Marker var1, String var2, Object... var3);

   String getName();

   void info(String var1);

   void info(String var1, Object var2);

   void info(String var1, Object var2, Object var3);

   void info(String var1, Throwable var2);

   void info(String var1, Object... var2);

   void info(Marker var1, String var2);

   void info(Marker var1, String var2, Object var3);

   void info(Marker var1, String var2, Object var3, Object var4);

   void info(Marker var1, String var2, Throwable var3);

   void info(Marker var1, String var2, Object... var3);

   boolean isDebugEnabled();

   boolean isDebugEnabled(Marker var1);

   boolean isErrorEnabled();

   boolean isErrorEnabled(Marker var1);

   boolean isInfoEnabled();

   boolean isInfoEnabled(Marker var1);

   boolean isTraceEnabled();

   boolean isTraceEnabled(Marker var1);

   boolean isWarnEnabled();

   boolean isWarnEnabled(Marker var1);

   void trace(String var1);

   void trace(String var1, Object var2);

   void trace(String var1, Object var2, Object var3);

   void trace(String var1, Throwable var2);

   void trace(String var1, Object... var2);

   void trace(Marker var1, String var2);

   void trace(Marker var1, String var2, Object var3);

   void trace(Marker var1, String var2, Object var3, Object var4);

   void trace(Marker var1, String var2, Throwable var3);

   void trace(Marker var1, String var2, Object... var3);

   void warn(String var1);

   void warn(String var1, Object var2);

   void warn(String var1, Object var2, Object var3);

   void warn(String var1, Throwable var2);

   void warn(String var1, Object... var2);

   void warn(Marker var1, String var2);

   void warn(Marker var1, String var2, Object var3);

   void warn(Marker var1, String var2, Object var3, Object var4);

   void warn(Marker var1, String var2, Throwable var3);

   void warn(Marker var1, String var2, Object... var3);
}
