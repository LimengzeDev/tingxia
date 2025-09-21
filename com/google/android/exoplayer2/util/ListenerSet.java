package com.google.android.exoplayer2.util;

import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.util.ListenerSet.Event;
import com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

public final class ListenerSet<T> {
   private static final int MSG_ITERATION_FINISHED = 0;
   private final Clock clock;
   private final ArrayDeque<Runnable> flushingEvents;
   private final HandlerWrapper handler;
   private final IterationFinishedEvent<T> iterationFinishedEvent;
   private final CopyOnWriteArraySet<ListenerSet.ListenerHolder<T>> listeners;
   private final ArrayDeque<Runnable> queuedEvents;
   private boolean released;

   public ListenerSet(Looper var1, Clock var2, IterationFinishedEvent<T> var3) {
      this(new CopyOnWriteArraySet<>(), var1, var2, var3);
   }

   private ListenerSet(CopyOnWriteArraySet<ListenerSet.ListenerHolder<T>> var1, Looper var2, Clock var3, IterationFinishedEvent<T> var4) {
      this.clock = var3;
      this.listeners = var1;
      this.iterationFinishedEvent = var4;
      this.flushingEvents = new ArrayDeque<>();
      this.queuedEvents = new ArrayDeque<>();
      this.handler = var3.createHandler(var2, new ListenerSet$$ExternalSyntheticLambda0(this));
   }

   private boolean handleMessage(Message var1) {
      Iterator var2 = this.listeners.iterator();

      while (var2.hasNext()) {
         ((ListenerSet.ListenerHolder)var2.next()).iterationFinished(this.iterationFinishedEvent);
         if (this.handler.hasMessages(0)) {
            break;
         }
      }

      return true;
   }

   public void add(T var1) {
      if (!this.released) {
         Assertions.checkNotNull(var1);
         this.listeners.add(new ListenerSet.ListenerHolder<>((T)var1));
      }
   }

   public void clear() {
      this.listeners.clear();
   }

   public ListenerSet<T> copy(Looper var1, Clock var2, IterationFinishedEvent<T> var3) {
      return new ListenerSet<>(this.listeners, var1, var2, var3);
   }

   public ListenerSet<T> copy(Looper var1, IterationFinishedEvent<T> var2) {
      return this.copy(var1, this.clock, var2);
   }

   public void flushEvents() {
      if (!this.queuedEvents.isEmpty()) {
         if (!this.handler.hasMessages(0)) {
            HandlerWrapper var2 = this.handler;
            var2.sendMessageAtFrontOfQueue(var2.obtainMessage(0));
         }

         boolean var1 = this.flushingEvents.isEmpty();
         this.flushingEvents.addAll(this.queuedEvents);
         this.queuedEvents.clear();
         if (!(var1 ^ true)) {
            while (!this.flushingEvents.isEmpty()) {
               this.flushingEvents.peekFirst().run();
               this.flushingEvents.removeFirst();
            }
         }
      }
   }

   public void queueEvent(int var1, Event<T> var2) {
      CopyOnWriteArraySet var3 = new CopyOnWriteArraySet<>(this.listeners);
      this.queuedEvents.add(new ListenerSet$$ExternalSyntheticLambda1(var3, var1, var2));
   }

   public void release() {
      Iterator var1 = this.listeners.iterator();

      while (var1.hasNext()) {
         ((ListenerSet.ListenerHolder)var1.next()).release(this.iterationFinishedEvent);
      }

      this.listeners.clear();
      this.released = true;
   }

   public void remove(T var1) {
      for (ListenerSet.ListenerHolder var3 : this.listeners) {
         if (var3.listener.equals(var1)) {
            var3.release(this.iterationFinishedEvent);
            this.listeners.remove(var3);
         }
      }
   }

   public void sendEvent(int var1, Event<T> var2) {
      this.queueEvent(var1, var2);
      this.flushEvents();
   }

   public int size() {
      return this.listeners.size();
   }

   private static final class ListenerHolder<T> {
      private FlagSet.Builder flagsBuilder;
      public final T listener;
      private boolean needsIterationFinishedEvent;
      private boolean released;

      public ListenerHolder(T var1) {
         this.listener = (T)var1;
         this.flagsBuilder = new FlagSet.Builder();
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return var1 != null && this.getClass() == var1.getClass() ? this.listener.equals(((ListenerSet.ListenerHolder)var1).listener) : false;
         }
      }

      @Override
      public int hashCode() {
         return this.listener.hashCode();
      }

      public void invoke(int var1, Event<T> var2) {
         if (!this.released) {
            if (var1 != -1) {
               this.flagsBuilder.add(var1);
            }

            this.needsIterationFinishedEvent = true;
            var2.invoke(this.listener);
         }
      }

      public void iterationFinished(IterationFinishedEvent<T> var1) {
         if (!this.released && this.needsIterationFinishedEvent) {
            FlagSet var2 = this.flagsBuilder.build();
            this.flagsBuilder = new FlagSet.Builder();
            this.needsIterationFinishedEvent = false;
            var1.invoke(this.listener, var2);
         }
      }

      public void release(IterationFinishedEvent<T> var1) {
         this.released = true;
         if (this.needsIterationFinishedEvent) {
            var1.invoke(this.listener, this.flagsBuilder.build());
         }
      }
   }
}
