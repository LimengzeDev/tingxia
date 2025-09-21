package com.google.firebase.database.logging;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DefaultLogger implements Logger {
   private final Set<String> enabledComponents;
   private final Logger.Level minLevel;

   public DefaultLogger(Logger.Level var1, List<String> var2) {
      if (var2 != null) {
         this.enabledComponents = new HashSet<>(var2);
      } else {
         this.enabledComponents = null;
      }

      this.minLevel = var1;
   }

   protected String buildLogMessage(Logger.Level var1, String var2, String var3, long var4) {
      Date var7 = new Date(var4);
      StringBuilder var6 = new StringBuilder();
      var6.append(var7.toString());
      var6.append(" [");
      var6.append(var1);
      var6.append("] ");
      var6.append(var2);
      var6.append(": ");
      var6.append(var3);
      return var6.toString();
   }

   protected void debug(String var1, String var2) {
      System.out.println(var2);
   }

   protected void error(String var1, String var2) {
      System.err.println(var2);
   }

   @Override
   public Logger.Level getLogLevel() {
      return this.minLevel;
   }

   protected void info(String var1, String var2) {
      System.out.println(var2);
   }

   @Override
   public void onLogMessage(Logger.Level var1, String var2, String var3, long var4) {
      if (this.shouldLog(var1, var2)) {
         var3 = this.buildLogMessage(var1, var2, var3, var4);
         int var6 = <unrepresentable>.$SwitchMap$com$google$firebase$database$logging$Logger$Level[var1.ordinal()];
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  if (var6 != 4) {
                     throw new RuntimeException("Should not reach here!");
                  }

                  this.debug(var2, var3);
               } else {
                  this.info(var2, var3);
               }
            } else {
               this.warn(var2, var3);
            }
         } else {
            this.error(var2, var3);
         }
      }
   }

   protected boolean shouldLog(Logger.Level var1, String var2) {
      boolean var3;
      if (var1.ordinal() < this.minLevel.ordinal()
         || this.enabledComponents != null && var1.ordinal() <= Logger.Level.DEBUG.ordinal() && !this.enabledComponents.contains(var2)) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   protected void warn(String var1, String var2) {
      System.out.println(var2);
   }
}
