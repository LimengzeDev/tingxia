package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class AbstractService implements Service {
   private static final ListenerCallQueue.Event<Service.Listener> RUNNING_EVENT = new ListenerCallQueue.Event<Service.Listener>() {
      public void call(Service.Listener var1) {
         var1.running();
      }

      @Override
      public String toString() {
         return "running()";
      }
   };
   private static final ListenerCallQueue.Event<Service.Listener> STARTING_EVENT = new ListenerCallQueue.Event<Service.Listener>() {
      public void call(Service.Listener var1) {
         var1.starting();
      }

      @Override
      public String toString() {
         return "starting()";
      }
   };
   private static final ListenerCallQueue.Event<Service.Listener> STOPPING_FROM_RUNNING_EVENT = stoppingEvent(Service.State.RUNNING);
   private static final ListenerCallQueue.Event<Service.Listener> STOPPING_FROM_STARTING_EVENT = stoppingEvent(Service.State.STARTING);
   private static final ListenerCallQueue.Event<Service.Listener> TERMINATED_FROM_NEW_EVENT = terminatedEvent(Service.State.NEW);
   private static final ListenerCallQueue.Event<Service.Listener> TERMINATED_FROM_RUNNING_EVENT = terminatedEvent(Service.State.RUNNING);
   private static final ListenerCallQueue.Event<Service.Listener> TERMINATED_FROM_STARTING_EVENT = terminatedEvent(Service.State.STARTING);
   private static final ListenerCallQueue.Event<Service.Listener> TERMINATED_FROM_STOPPING_EVENT = terminatedEvent(Service.State.STOPPING);
   private final Monitor.Guard hasReachedRunning;
   private final Monitor.Guard isStartable;
   private final Monitor.Guard isStoppable;
   private final Monitor.Guard isStopped;
   private final ListenerCallQueue<Service.Listener> listeners;
   private final Monitor monitor = new Monitor();
   private volatile AbstractService.StateSnapshot snapshot;

   protected AbstractService() {
      this.isStartable = new AbstractService.IsStartableGuard(this);
      this.isStoppable = new AbstractService.IsStoppableGuard(this);
      this.hasReachedRunning = new AbstractService.HasReachedRunningGuard(this);
      this.isStopped = new AbstractService.IsStoppedGuard(this);
      this.listeners = new ListenerCallQueue<>();
      this.snapshot = new AbstractService.StateSnapshot(Service.State.NEW);
   }

   private void checkCurrentState(Service.State var1) {
      Service.State var3 = this.state();
      if (var3 != var1) {
         if (var3 == Service.State.FAILED) {
            String var7 = String.valueOf(this);
            String var6 = String.valueOf(var1);
            StringBuilder var9 = new StringBuilder(String.valueOf(var7).length() + 56 + String.valueOf(var6).length());
            var9.append("Expected the service ");
            var9.append(var7);
            var9.append(" to be ");
            var9.append(var6);
            var9.append(", but the service has FAILED");
            throw new IllegalStateException(var9.toString(), this.failureCause());
         } else {
            String var2 = String.valueOf(this);
            String var5 = String.valueOf(var1);
            String var8 = String.valueOf(var3);
            StringBuilder var4 = new StringBuilder(String.valueOf(var2).length() + 38 + String.valueOf(var5).length() + String.valueOf(var8).length());
            var4.append("Expected the service ");
            var4.append(var2);
            var4.append(" to be ");
            var4.append(var5);
            var4.append(", but was ");
            var4.append(var8);
            throw new IllegalStateException(var4.toString());
         }
      }
   }

   private void dispatchListenerEvents() {
      if (!this.monitor.isOccupiedByCurrentThread()) {
         this.listeners.dispatch();
      }
   }

   private void enqueueFailedEvent(Service.State var1, Throwable var2) {
      this.listeners.enqueue(new ListenerCallQueue.Event<Service.Listener>(this, var1, var2) {
         final Throwable val$cause;
         final Service.State val$from;

         {
            this.val$from = var2;
            this.val$cause = var3;
         }

         public void call(Service.Listener var1) {
            var1.failed(this.val$from, this.val$cause);
         }

         @Override
         public String toString() {
            String var2 = String.valueOf(this.val$from);
            String var3 = String.valueOf(this.val$cause);
            StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 27 + String.valueOf(var3).length());
            var1.append("failed({from = ");
            var1.append(var2);
            var1.append(", cause = ");
            var1.append(var3);
            var1.append("})");
            return var1.toString();
         }
      });
   }

   private void enqueueRunningEvent() {
      this.listeners.enqueue(RUNNING_EVENT);
   }

   private void enqueueStartingEvent() {
      this.listeners.enqueue(STARTING_EVENT);
   }

   private void enqueueStoppingEvent(Service.State var1) {
      if (var1 == Service.State.STARTING) {
         this.listeners.enqueue(STOPPING_FROM_STARTING_EVENT);
      } else {
         if (var1 != Service.State.RUNNING) {
            throw new AssertionError();
         }

         this.listeners.enqueue(STOPPING_FROM_RUNNING_EVENT);
      }
   }

   private void enqueueTerminatedEvent(Service.State var1) {
      switch (<unrepresentable>.$SwitchMap$com$google$common$util$concurrent$Service$State[var1.ordinal()]) {
         case 1:
            this.listeners.enqueue(TERMINATED_FROM_NEW_EVENT);
            break;
         case 2:
            this.listeners.enqueue(TERMINATED_FROM_STARTING_EVENT);
            break;
         case 3:
            this.listeners.enqueue(TERMINATED_FROM_RUNNING_EVENT);
            break;
         case 4:
            this.listeners.enqueue(TERMINATED_FROM_STOPPING_EVENT);
            break;
         case 5:
         case 6:
            throw new AssertionError();
      }
   }

   private static ListenerCallQueue.Event<Service.Listener> stoppingEvent(Service.State var0) {
      return new ListenerCallQueue.Event<Service.Listener>(var0) {
         final Service.State val$from;

         {
            this.val$from = var1;
         }

         public void call(Service.Listener var1) {
            var1.stopping(this.val$from);
         }

         @Override
         public String toString() {
            String var2 = String.valueOf(this.val$from);
            StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 19);
            var1.append("stopping({from = ");
            var1.append(var2);
            var1.append("})");
            return var1.toString();
         }
      };
   }

   private static ListenerCallQueue.Event<Service.Listener> terminatedEvent(Service.State var0) {
      return new ListenerCallQueue.Event<Service.Listener>(var0) {
         final Service.State val$from;

         {
            this.val$from = var1;
         }

         public void call(Service.Listener var1) {
            var1.terminated(this.val$from);
         }

         @Override
         public String toString() {
            String var2 = String.valueOf(this.val$from);
            StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 21);
            var1.append("terminated({from = ");
            var1.append(var2);
            var1.append("})");
            return var1.toString();
         }
      };
   }

   @Override
   public final void addListener(Service.Listener var1, Executor var2) {
      this.listeners.addListener(var1, var2);
   }

   @Override
   public final void awaitRunning() {
      this.monitor.enterWhenUninterruptibly(this.hasReachedRunning);

      try {
         this.checkCurrentState(Service.State.RUNNING);
      } finally {
         this.monitor.leave();
      }
   }

   @Override
   public final void awaitRunning(long var1, TimeUnit var3) throws TimeoutException {
      if (this.monitor.enterWhenUninterruptibly(this.hasReachedRunning, var1, var3)) {
         try {
            this.checkCurrentState(Service.State.RUNNING);
         } finally {
            this.monitor.leave();
         }
      } else {
         String var7 = String.valueOf(this);
         StringBuilder var4 = new StringBuilder(String.valueOf(var7).length() + 50);
         var4.append("Timed out waiting for ");
         var4.append(var7);
         var4.append(" to reach the RUNNING state.");
         throw new TimeoutException(var4.toString());
      }
   }

   @Override
   public final void awaitTerminated() {
      this.monitor.enterWhenUninterruptibly(this.isStopped);

      try {
         this.checkCurrentState(Service.State.TERMINATED);
      } finally {
         this.monitor.leave();
      }
   }

   @Override
   public final void awaitTerminated(long var1, TimeUnit var3) throws TimeoutException {
      if (this.monitor.enterWhenUninterruptibly(this.isStopped, var1, var3)) {
         try {
            this.checkCurrentState(Service.State.TERMINATED);
         } finally {
            this.monitor.leave();
         }
      } else {
         String var5 = String.valueOf(this);
         String var4 = String.valueOf(this.state());
         StringBuilder var8 = new StringBuilder(String.valueOf(var5).length() + 65 + String.valueOf(var4).length());
         var8.append("Timed out waiting for ");
         var8.append(var5);
         var8.append(" to reach a terminal state. Current state: ");
         var8.append(var4);
         throw new TimeoutException(var8.toString());
      }
   }

   protected void doCancelStart() {
   }

   protected abstract void doStart();

   protected abstract void doStop();

   @Override
   public final Throwable failureCause() {
      return this.snapshot.failureCause();
   }

   @Override
   public final boolean isRunning() {
      boolean var1;
      if (this.state() == Service.State.RUNNING) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected final void notifyFailed(Throwable var1) {
      Preconditions.checkNotNull(var1);
      this.monitor.enter();

      label126: {
         Throwable var10000;
         label133: {
            int var2;
            Service.State var4;
            try {
               var4 = this.state();
               var2 = <unrepresentable>.$SwitchMap$com$google$common$util$concurrent$Service$State[var4.ordinal()];
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label133;
            }

            if (var2 != 1) {
               if (var2 == 2 || var2 == 3 || var2 == 4) {
                  try {
                     AbstractService.StateSnapshot var20 = new AbstractService.StateSnapshot(Service.State.FAILED, false, var1);
                     this.snapshot = var20;
                     this.enqueueFailedEvent(var4, var1);
                     break label126;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var23 = false;
                     break label133;
                  }
               }

               if (var2 != 5) {
                  break label126;
               }
            }

            label109:
            try {
               String var21 = String.valueOf(var4);
               var2 = String.valueOf(var21).length();
               StringBuilder var5 = new StringBuilder(var2 + 22);
               var5.append("Failed while in state:");
               var5.append(var21);
               IllegalStateException var3 = new IllegalStateException(var5.toString(), var1);
               throw var3;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var22 = false;
               break label109;
            }
         }

         var1 = var10000;
         this.monitor.leave();
         this.dispatchListenerEvents();
         throw var1;
      }

      this.monitor.leave();
      this.dispatchListenerEvents();
   }

   protected final void notifyStarted() {
      this.monitor.enter();

      try {
         if (this.snapshot.state != Service.State.STARTING) {
            String var8 = String.valueOf(this.snapshot.state);
            int var1 = String.valueOf(var8).length();
            StringBuilder var3 = new StringBuilder(var1 + 43);
            var3.append("Cannot notifyStarted() when the service is ");
            var3.append(var8);
            IllegalStateException var4 = new IllegalStateException(var3.toString());
            this.notifyFailed(var4);
            throw var4;
         }

         if (this.snapshot.shutdownWhenStartupFinishes) {
            AbstractService.StateSnapshot var2 = new AbstractService.StateSnapshot(Service.State.STOPPING);
            this.snapshot = var2;
            this.doStop();
         } else {
            AbstractService.StateSnapshot var7 = new AbstractService.StateSnapshot(Service.State.RUNNING);
            this.snapshot = var7;
            this.enqueueRunningEvent();
         }
      } finally {
         this.monitor.leave();
         this.dispatchListenerEvents();
      }
   }

   protected final void notifyStopped() {
      this.monitor.enter();

      try {
         Service.State var3 = this.state();
         switch (<unrepresentable>.$SwitchMap$com$google$common$util$concurrent$Service$State[var3.ordinal()]) {
            case 1:
            case 5:
            case 6:
               String var8 = String.valueOf(var3);
               int var1 = String.valueOf(var8).length();
               StringBuilder var4 = new StringBuilder(var1 + 43);
               var4.append("Cannot notifyStopped() when the service is ");
               var4.append(var8);
               IllegalStateException var7 = new IllegalStateException(var4.toString());
               throw var7;
            case 2:
            case 3:
            case 4:
               AbstractService.StateSnapshot var2 = new AbstractService.StateSnapshot(Service.State.TERMINATED);
               this.snapshot = var2;
               this.enqueueTerminatedEvent(var3);
         }
      } finally {
         this.monitor.leave();
         this.dispatchListenerEvents();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final Service startAsync() {
      if (this.monitor.enterIf(this.isStartable)) {
         try {
            AbstractService.StateSnapshot var10 = new AbstractService.StateSnapshot(Service.State.STARTING);
            this.snapshot = var10;
            this.enqueueStartingEvent();
            this.doStart();
         } catch (Throwable var8) {
            Throwable var9 = var8;

            try {
               this.notifyFailed(var9);
               return this;
            } finally {
               this.monitor.leave();
               this.dispatchListenerEvents();
            }
         }

         return this;
      } else {
         String var1 = String.valueOf(this);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 33);
         var2.append("Service ");
         var2.append(var1);
         var2.append(" has already been started");
         throw new IllegalStateException(var2.toString());
      }
   }

   @Override
   public final Service.State state() {
      return this.snapshot.externalState();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final Service stopAsync() {
      if (this.monitor.enterIf(this.isStoppable)) {
         try {
            Service.State var3 = this.state();
            switch (<unrepresentable>.$SwitchMap$com$google$common$util$concurrent$Service$State[var3.ordinal()]) {
               case 1:
                  AbstractService.StateSnapshot var14 = new AbstractService.StateSnapshot(Service.State.TERMINATED);
                  this.snapshot = var14;
                  this.enqueueTerminatedEvent(Service.State.NEW);
                  break;
               case 2:
                  AbstractService.StateSnapshot var13 = new AbstractService.StateSnapshot(Service.State.STARTING, true, null);
                  this.snapshot = var13;
                  this.enqueueStoppingEvent(Service.State.STARTING);
                  this.doCancelStart();
                  break;
               case 3:
                  AbstractService.StateSnapshot var12 = new AbstractService.StateSnapshot(Service.State.STOPPING);
                  this.snapshot = var12;
                  this.enqueueStoppingEvent(Service.State.RUNNING);
                  this.doStop();
                  break;
               case 4:
               case 5:
               case 6:
                  String var15 = String.valueOf(var3);
                  int var1 = String.valueOf(var15).length();
                  StringBuilder var4 = new StringBuilder(var1 + 45);
                  var4.append("isStoppable is incorrectly implemented, saw: ");
                  var4.append(var15);
                  AssertionError var11 = new AssertionError(var4.toString());
                  throw var11;
            }
         } catch (Throwable var10) {
            Throwable var2 = var10;

            try {
               this.notifyFailed(var2);
               return this;
            } finally {
               this.monitor.leave();
               this.dispatchListenerEvents();
            }
         }
      }

      return this;
   }

   @Override
   public String toString() {
      String var2 = this.getClass().getSimpleName();
      String var1 = String.valueOf(this.state());
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 3 + String.valueOf(var1).length());
      var3.append(var2);
      var3.append(" [");
      var3.append(var1);
      var3.append("]");
      return var3.toString();
   }

   private final class HasReachedRunningGuard extends Monitor.Guard {
      final AbstractService this$0;

      HasReachedRunningGuard(AbstractService var1) {
         super(var1.monitor);
         this.this$0 = var1;
      }

      @Override
      public boolean isSatisfied() {
         boolean var1;
         if (this.this$0.state().compareTo(Service.State.RUNNING) >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private final class IsStartableGuard extends Monitor.Guard {
      final AbstractService this$0;

      IsStartableGuard(AbstractService var1) {
         super(var1.monitor);
         this.this$0 = var1;
      }

      @Override
      public boolean isSatisfied() {
         boolean var1;
         if (this.this$0.state() == Service.State.NEW) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private final class IsStoppableGuard extends Monitor.Guard {
      final AbstractService this$0;

      IsStoppableGuard(AbstractService var1) {
         super(var1.monitor);
         this.this$0 = var1;
      }

      @Override
      public boolean isSatisfied() {
         boolean var1;
         if (this.this$0.state().compareTo(Service.State.RUNNING) <= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private final class IsStoppedGuard extends Monitor.Guard {
      final AbstractService this$0;

      IsStoppedGuard(AbstractService var1) {
         super(var1.monitor);
         this.this$0 = var1;
      }

      @Override
      public boolean isSatisfied() {
         boolean var1;
         if (this.this$0.state().compareTo(Service.State.TERMINATED) >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private static final class StateSnapshot {
      @CheckForNull
      final Throwable failure;
      final boolean shutdownWhenStartupFinishes;
      final Service.State state;

      StateSnapshot(Service.State var1) {
         this(var1, false, null);
      }

      StateSnapshot(Service.State var1, boolean var2, @CheckForNull Throwable var3) {
         boolean var7 = false;
         boolean var6;
         if (var2 && var1 != Service.State.STARTING) {
            var6 = false;
         } else {
            var6 = true;
         }

         Preconditions.checkArgument(var6, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", var1);
         boolean var4;
         if (var3 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         boolean var5;
         if (var1 == Service.State.FAILED) {
            var5 = true;
         } else {
            var5 = false;
         }

         var6 = var7;
         if (var4 == var5) {
            var6 = true;
         }

         Preconditions.checkArgument(var6, "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", var1, var3);
         this.state = var1;
         this.shutdownWhenStartupFinishes = var2;
         this.failure = var3;
      }

      Service.State externalState() {
         return this.shutdownWhenStartupFinishes && this.state == Service.State.STARTING ? Service.State.STOPPING : this.state;
      }

      Throwable failureCause() {
         boolean var1;
         if (this.state == Service.State.FAILED) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkState(var1, "failureCause() is only valid if the service has failed, service is %s", this.state);
         Throwable var2 = this.failure;
         Objects.requireNonNull(var2);
         return var2;
      }
   }
}
