package com.google.common.eventbus;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

@ElementTypesAreNonnullByDefault
public class EventBus {
   private static final Logger logger = Logger.getLogger(EventBus.class.getName());
   private final Dispatcher dispatcher;
   private final SubscriberExceptionHandler exceptionHandler;
   private final Executor executor;
   private final String identifier;
   private final SubscriberRegistry subscribers = new SubscriberRegistry(this);

   public EventBus() {
      this("default");
   }

   public EventBus(SubscriberExceptionHandler var1) {
      this("default", MoreExecutors.directExecutor(), Dispatcher.perThreadDispatchQueue(), var1);
   }

   public EventBus(String var1) {
      this(var1, MoreExecutors.directExecutor(), Dispatcher.perThreadDispatchQueue(), EventBus.LoggingHandler.INSTANCE);
   }

   EventBus(String var1, Executor var2, Dispatcher var3, SubscriberExceptionHandler var4) {
      this.identifier = Preconditions.checkNotNull(var1);
      this.executor = Preconditions.checkNotNull(var2);
      this.dispatcher = Preconditions.checkNotNull(var3);
      this.exceptionHandler = Preconditions.checkNotNull(var4);
   }

   final Executor executor() {
      return this.executor;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void handleSubscriberException(Throwable var1, SubscriberExceptionContext var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);

      try {
         this.exceptionHandler.handleException(var1, var2);
      } catch (Throwable var4) {
         logger.log(Level.SEVERE, String.format(Locale.ROOT, "Exception %s thrown while handling exception: %s", var4, var1), var4);
         return;
      }
   }

   public final String identifier() {
      return this.identifier;
   }

   public void post(Object var1) {
      Iterator var2 = this.subscribers.getSubscribers(var1);
      if (var2.hasNext()) {
         this.dispatcher.dispatch(var1, var2);
      } else if (!(var1 instanceof DeadEvent)) {
         this.post(new DeadEvent(this, var1));
      }
   }

   public void register(Object var1) {
      this.subscribers.register(var1);
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this).addValue(this.identifier).toString();
   }

   public void unregister(Object var1) {
      this.subscribers.unregister(var1);
   }

   static final class LoggingHandler implements SubscriberExceptionHandler {
      static final EventBus.LoggingHandler INSTANCE = new EventBus.LoggingHandler();

      private static Logger logger(SubscriberExceptionContext var0) {
         String var1 = EventBus.class.getName();
         String var3 = var0.getEventBus().identifier();
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var3).length());
         var2.append(var1);
         var2.append(".");
         var2.append(var3);
         return Logger.getLogger(var2.toString());
      }

      private static String message(SubscriberExceptionContext var0) {
         Method var2 = var0.getSubscriberMethod();
         String var1 = var2.getName();
         String var3 = var2.getParameterTypes()[0].getName();
         String var6 = String.valueOf(var0.getSubscriber());
         String var5 = String.valueOf(var0.getEvent());
         StringBuilder var4 = new StringBuilder(
            String.valueOf(var1).length() + 80 + String.valueOf(var3).length() + String.valueOf(var6).length() + String.valueOf(var5).length()
         );
         var4.append("Exception thrown by subscriber method ");
         var4.append(var1);
         var4.append('(');
         var4.append(var3);
         var4.append(')');
         var4.append(" on subscriber ");
         var4.append(var6);
         var4.append(" when dispatching event: ");
         var4.append(var5);
         return var4.toString();
      }

      @Override
      public void handleException(Throwable var1, SubscriberExceptionContext var2) {
         Logger var3 = logger(var2);
         if (var3.isLoggable(Level.SEVERE)) {
            var3.log(Level.SEVERE, message(var2), var1);
         }
      }
   }
}
