package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.event.SubstituteLoggingEvent;

public class SubstituteLoggerFactory implements ILoggerFactory {
   final LinkedBlockingQueue<SubstituteLoggingEvent> eventQueue;
   final Map<String, SubstituteLogger> loggers;
   boolean postInitialization = false;

   public SubstituteLoggerFactory() {
      this.loggers = new HashMap<>();
      this.eventQueue = new LinkedBlockingQueue<>();
   }

   public void clear() {
      this.loggers.clear();
      this.eventQueue.clear();
   }

   public LinkedBlockingQueue<SubstituteLoggingEvent> getEventQueue() {
      return this.eventQueue;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Logger getLogger(String var1) {
      synchronized (this){} // $VF: monitorenter 

      SubstituteLogger var2;
      label55: {
         Throwable var10000;
         label59: {
            SubstituteLogger var3;
            try {
               var3 = this.loggers.get(var1);
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            var2 = var3;
            if (var3 != null) {
               break label55;
            }

            label50:
            try {
               var2 = new SubstituteLogger(var1, this.eventQueue, this.postInitialization);
               this.loggers.put(var1, var2);
               break label55;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label50;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
      return var2;
   }

   public List<String> getLoggerNames() {
      return new ArrayList<>(this.loggers.keySet());
   }

   public List<SubstituteLogger> getLoggers() {
      return new ArrayList<>(this.loggers.values());
   }

   public void postInitialization() {
      this.postInitialization = true;
   }
}
