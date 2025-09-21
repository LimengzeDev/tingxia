package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Context;
import com.google.firebase.database.core.EventTarget;
import com.google.firebase.database.logging.LogWrapper;
import java.util.ArrayList;
import java.util.List;

public class EventRaiser {
   private final EventTarget eventTarget;
   private final LogWrapper logger;

   public EventRaiser(Context var1) {
      this.eventTarget = var1.getEventTarget();
      this.logger = var1.getLogger("EventRaiser");
   }

   public void raiseEvents(List<? extends Event> var1) {
      if (this.logger.logsDebug()) {
         LogWrapper var3 = this.logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("Raising ");
         var2.append(var1.size());
         var2.append(" event(s)");
         var3.debug(var2.toString());
      }

      ArrayList var4 = new ArrayList(var1);
      this.eventTarget.postEvent(new Runnable(this, var4) {
         final EventRaiser this$0;
         final ArrayList val$eventsClone;

         {
            this.this$0 = var1;
            this.val$eventsClone = var2;
         }

         @Override
         public void run() {
            for (Event var1 : this.val$eventsClone) {
               if (this.this$0.logger.logsDebug()) {
                  LogWrapper var2 = this.this$0.logger;
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Raising ");
                  var4.append(var1.toString());
                  var2.debug(var4.toString());
               }

               var1.fire();
            }
         }
      });
   }
}
