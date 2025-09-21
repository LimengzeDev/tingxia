package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

class EventBus implements Subscriber, Publisher {
   private final Executor defaultExecutor;
   private final Map<Class<?>, ConcurrentHashMap<EventHandler<Object>, Executor>> handlerMap = new HashMap<>();
   private Queue<Event<?>> pendingEvents = new ArrayDeque<>();

   EventBus(Executor var1) {
      this.defaultExecutor = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Set<Entry<EventHandler<Object>, Executor>> getHandlers(Event<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      label76: {
         Throwable var10000;
         label75: {
            try {
               var14 = this.handlerMap.get(var1.getType());
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label75;
            }

            if (var14 == null) {
               label69:
               try {
                  var15 = Collections.emptySet();
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var17 = false;
                  break label69;
               }
            } else {
               label71:
               try {
                  var15 = var14.entrySet();
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var18 = false;
                  break label71;
               }
            }
            break label76;
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
      return var15;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void enablePublishingAndFlushPending() {
      synchronized (this){} // $VF: monitorenter 

      Queue var1;
      label183: {
         Throwable var10000;
         label184: {
            try {
               var1 = this.pendingEvents;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label184;
            }

            if (var1 != null) {
               try {
                  this.pendingEvents = null;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var24 = false;
                  break label184;
               }
            } else {
               var1 = null;
            }

            label170:
            try {
               // $VF: monitorexit
               break label183;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var25 = false;
               break label170;
            }
         }

         while (true) {
            Throwable var22 = var10000;

            try {
               // $VF: monitorexit
               throw var22;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var26 = false;
               continue;
            }
         }
      }

      if (var1 != null) {
         Iterator var23 = var1.iterator();

         while (var23.hasNext()) {
            this.publish((Event<?>)var23.next());
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void publish(Event<?> var1) {
      Preconditions.checkNotNull(var1);
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label158: {
         Queue var2;
         try {
            var2 = this.pendingEvents;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label158;
         }

         if (var2 != null) {
            label151:
            try {
               var2.add(var1);
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label151;
            }
         } else {
            label162: {
               try {
                  // $VF: monitorexit
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var27 = false;
                  break label162;
               }

               for (Entry var3 : this.getHandlers(var1)) {
                  ((Executor)var3.getValue()).execute(new EventBus$$ExternalSyntheticLambda0(var3, var1));
               }

               return;
            }
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var28 = false;
            continue;
         }
      }
   }

   @Override
   public <T> void subscribe(Class<T> var1, EventHandler<? super T> var2) {
      this.subscribe(var1, this.defaultExecutor, var2);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> void subscribe(Class<T> var1, Executor var2, EventHandler<? super T> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var3);
         Preconditions.checkNotNull(var2);
         if (!this.handlerMap.containsKey(var1)) {
            Map var4 = this.handlerMap;
            ConcurrentHashMap var5 = new ConcurrentHashMap();
            var4.put(var1, var5);
         }

         this.handlerMap.get(var1).put(var3, var2);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> void unsubscribe(Class<T> var1, EventHandler<? super T> var2) {
      synchronized (this){} // $VF: monitorenter 

      label66: {
         Throwable var10000;
         label70: {
            boolean var3;
            try {
               Preconditions.checkNotNull(var1);
               Preconditions.checkNotNull(var2);
               var3 = this.handlerMap.containsKey(var1);
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label70;
            }

            if (!var3) {
               // $VF: monitorexit
               return;
            }

            label61:
            try {
               ConcurrentHashMap var4 = this.handlerMap.get(var1);
               var4.remove(var2);
               if (var4.isEmpty()) {
                  this.handlerMap.remove(var1);
               }
               break label66;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var12 = false;
               break label61;
            }
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
   }
}
