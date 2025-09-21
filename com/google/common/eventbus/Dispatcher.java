package com.google.common.eventbus;

import com.google.common.base.Preconditions;
import com.google.common.collect.Queues;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@ElementTypesAreNonnullByDefault
abstract class Dispatcher {
   static Dispatcher immediate() {
      return Dispatcher.ImmediateDispatcher.INSTANCE;
   }

   static Dispatcher legacyAsync() {
      return new Dispatcher.LegacyAsyncDispatcher();
   }

   static Dispatcher perThreadDispatchQueue() {
      return new Dispatcher.PerThreadQueuedDispatcher();
   }

   abstract void dispatch(Object var1, Iterator<Subscriber> var2);

   private static final class ImmediateDispatcher extends Dispatcher {
      private static final Dispatcher.ImmediateDispatcher INSTANCE = new Dispatcher.ImmediateDispatcher();

      @Override
      void dispatch(Object var1, Iterator<Subscriber> var2) {
         Preconditions.checkNotNull(var1);

         while (var2.hasNext()) {
            ((Subscriber)var2.next()).dispatchEvent(var1);
         }
      }
   }

   private static final class LegacyAsyncDispatcher extends Dispatcher {
      private final ConcurrentLinkedQueue<Dispatcher.LegacyAsyncDispatcher.EventWithSubscriber> queue = Queues.newConcurrentLinkedQueue();

      private LegacyAsyncDispatcher() {
      }

      @Override
      void dispatch(Object var1, Iterator<Subscriber> var2) {
         Preconditions.checkNotNull(var1);

         while (var2.hasNext()) {
            this.queue.add(new Dispatcher.LegacyAsyncDispatcher.EventWithSubscriber(var1, (Subscriber)var2.next()));
         }

         while (true) {
            var1 = this.queue.poll();
            if (var1 == null) {
               return;
            }

            var1.subscriber.dispatchEvent(var1.event);
         }
      }

      private static final class EventWithSubscriber {
         private final Object event;
         private final Subscriber subscriber;

         private EventWithSubscriber(Object var1, Subscriber var2) {
            this.event = var1;
            this.subscriber = var2;
         }
      }
   }

   private static final class PerThreadQueuedDispatcher extends Dispatcher {
      private final ThreadLocal<Boolean> dispatching;
      private final ThreadLocal<Queue<Dispatcher.PerThreadQueuedDispatcher.Event>> queue = new ThreadLocal<Queue<Dispatcher.PerThreadQueuedDispatcher.Event>>(
         this
      ) {
         protected Queue<Dispatcher.PerThreadQueuedDispatcher.Event> initialValue() {
            return Queues.newArrayDeque();
         }
      };

      private PerThreadQueuedDispatcher() {
         this.dispatching = new ThreadLocal<Boolean>(this) {
            protected Boolean initialValue() {
               return false;
            }
         };
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      void dispatch(Object var1, Iterator<Subscriber> var2) {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var2);
         Queue var3 = this.queue.get();
         var3.offer(new Dispatcher.PerThreadQueuedDispatcher.Event(var1, var2));
         if (!this.dispatching.get()) {
            this.dispatching.set(true);

            Throwable var10000;
            label82:
            while (true) {
               try {
                  var1 = (Dispatcher.PerThreadQueuedDispatcher.Event)var3.poll();
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break;
               }

               if (var1 == null) {
                  this.dispatching.remove();
                  this.queue.remove();
                  return;
               }

               while (true) {
                  try {
                     if (!var1.subscribers.hasNext()) {
                        break;
                     }

                     var1.subscribers.next().dispatchEvent(var1.event);
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var12 = false;
                     break label82;
                  }
               }
            }

            Throwable var11 = var10000;
            this.dispatching.remove();
            this.queue.remove();
            throw var11;
         }
      }

      private static final class Event {
         private final Object event;
         private final Iterator<Subscriber> subscribers;

         private Event(Object var1, Iterator<Subscriber> var2) {
            this.event = var1;
            this.subscribers = var2;
         }
      }
   }
}
