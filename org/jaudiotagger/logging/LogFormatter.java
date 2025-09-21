package org.jaudiotagger.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.AccessController;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import sun.security.action.GetPropertyAction;

public final class LogFormatter extends Formatter {
   public static final String ACTION_PERFORMED = "actionPerformed";
   public static final String IDENT = "$Id$";
   private final Date date;
   private boolean isObsfucated = false;
   private final String lineSeparator = AccessController.doPrivileged(new GetPropertyAction("line.separator"));
   private final SimpleDateFormat sfDateOut = new SimpleDateFormat("dd/MM/yyyy HH.mm.ss:");

   public LogFormatter() {
      this.date = new Date();
   }

   @Override
   public final String format(LogRecord var1) {
      StringBuffer var3 = new StringBuffer();
      this.date.setTime(var1.getMillis());
      var3.append(this.sfDateOut.format(this.date));
      String var6;
      if (var1.getSourceClassName() != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.getSourceClassName());
         var2.append(":");
         var2.append(var1.getSourceMethodName());
         var6 = var2.toString();
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(var1.getLoggerName());
         var7.append(":");
         var6 = var7.toString();
      }

      if (var6 != null) {
         var3.append(var6);
         var3.append(":");
      }

      var6 = this.formatMessage(var1);
      var3.append(var1.getLevel().getLocalizedName());
      var3.append(": ");
      var3.append(var6);
      var3.append(this.lineSeparator);
      if (var1.getThrown() != null) {
         try {
            StringWriter var4 = new StringWriter();
            PrintWriter var9 = new PrintWriter(var4);
            var1.getThrown().printStackTrace(var9);
            var9.close();
            var3.append(var4.toString());
         } catch (Exception var5) {
         }
      }

      return var3.toString();
   }
}
