package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.base.Stopwatch;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Multiset;
import com.google.common.collect.Ordering;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

@ElementTypesAreNonnullByDefault
public final class ServiceManager implements ServiceManagerBridge {
   private static final ListenerCallQueue.Event<ServiceManager.Listener> HEALTHY_EVENT = new ListenerCallQueue.Event<ServiceManager.Listener>() {
      public void call(ServiceManager.Listener var1) {
         var1.healthy();
      }

      @Override
      public String toString() {
         return "healthy()";
      }
   };
   private static final ListenerCallQueue.Event<ServiceManager.Listener> STOPPED_EVENT = new ListenerCallQueue.Event<ServiceManager.Listener>() {
      public void call(ServiceManager.Listener var1) {
         var1.stopped();
      }

      @Override
      public String toString() {
         return "stopped()";
      }
   };
   private static final Logger logger = Logger.getLogger(ServiceManager.class.getName());
   private final ImmutableList<Service> services;
   private final ServiceManager.ServiceManagerState state;

   public ServiceManager(Iterable<? extends Service> var1) {
      ImmutableList var3 = ImmutableList.copyOf(var1);
      ImmutableList var5 = var3;
      if (var3.isEmpty()) {
         logger.log(
            Level.WARNING,
            "ServiceManager configured with no services.  Is your application configured properly?",
            (Throwable)(new ServiceManager.EmptyServiceManagerWarning())
         );
         var5 = ImmutableList.of(new ServiceManager.NoOpService());
      }

      ServiceManager.ServiceManagerState var7 = new ServiceManager.ServiceManagerState(var5);
      this.state = var7;
      this.services = var5;
      WeakReference var8 = new WeakReference<>(var7);

      for (Service var6 : var5) {
         var6.addListener(new ServiceManager.ServiceListener(var6, var8), MoreExecutors.directExecutor());
         boolean var2;
         if (var6.state() == Service.State.NEW) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "Can only manage NEW services, %s", var6);
      }

      this.state.markReady();
   }

   public void addListener(ServiceManager.Listener var1, Executor var2) {
      this.state.addListener(var1, var2);
   }

   public void awaitHealthy() {
      this.state.awaitHealthy();
   }

   public void awaitHealthy(long var1, TimeUnit var3) throws TimeoutException {
      this.state.awaitHealthy(var1, var3);
   }

   public void awaitStopped() {
      this.state.awaitStopped();
   }

   public void awaitStopped(long var1, TimeUnit var3) throws TimeoutException {
      this.state.awaitStopped(var1, var3);
   }

   public boolean isHealthy() {
      UnmodifiableIterator var1 = this.services.iterator();

      while (var1.hasNext()) {
         if (!((Service)var1.next()).isRunning()) {
            return false;
         }
      }

      return true;
   }

   public ImmutableSetMultimap<Service.State, Service> servicesByState() {
      return this.state.servicesByState();
   }

   public ServiceManager startAsync() {
      for (Service var2 : this.services) {
         Service.State var4 = var2.state();
         boolean var1;
         if (var4 == Service.State.NEW) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkState(var1, "Service %s is %s, cannot start it.", var2, var4);
      }

      for (Service var6 : this.services) {
         try {
            this.state.tryStartTiming(var6);
            var6.startAsync();
         } catch (IllegalStateException var8) {
            Logger var5 = logger;
            Level var9 = Level.WARNING;
            String var11 = String.valueOf(var6);
            StringBuilder var7 = new StringBuilder(String.valueOf(var11).length() + 24);
            var7.append("Unable to start Service ");
            var7.append(var11);
            var5.log(var9, var7.toString(), (Throwable)var8);
         }
      }

      return this;
   }

   public ImmutableMap<Service, Long> startupTimes() {
      return this.state.startupTimes();
   }

   public ServiceManager stopAsync() {
      UnmodifiableIterator var1 = this.services.iterator();

      while (var1.hasNext()) {
         ((Service)var1.next()).stopAsync();
      }

      return this;
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(ServiceManager.class)
         .add("services", Collections2.filter(this.services, Predicates.not(Predicates.instanceOf(ServiceManager.NoOpService.class))))
         .toString();
   }

   private static final class EmptyServiceManagerWarning extends Throwable {
      private EmptyServiceManagerWarning() {
      }
   }

   public abstract static class Listener {
      public void failure(Service var1) {
      }

      public void healthy() {
      }

      public void stopped() {
      }
   }

   private static final class NoOpService extends AbstractService {
      private NoOpService() {
      }

      @Override
      protected void doStart() {
         this.notifyStarted();
      }

      @Override
      protected void doStop() {
         this.notifyStopped();
      }
   }

   private static final class ServiceListener extends Service.Listener {
      final Service service;
      final WeakReference<ServiceManager.ServiceManagerState> state;

      ServiceListener(Service var1, WeakReference<ServiceManager.ServiceManagerState> var2) {
         this.service = var1;
         this.state = var2;
      }

      @Override
      public void failed(Service.State var1, Throwable var2) {
         ServiceManager.ServiceManagerState var7 = this.state.get();
         if (var7 != null) {
            if (this.service instanceof ServiceManager.NoOpService ^ true) {
               Logger var3 = ServiceManager.logger;
               Level var4 = Level.SEVERE;
               String var6 = String.valueOf(this.service);
               String var8 = String.valueOf(var1);
               StringBuilder var5 = new StringBuilder(String.valueOf(var6).length() + 34 + String.valueOf(var8).length());
               var5.append("Service ");
               var5.append(var6);
               var5.append(" has failed in the ");
               var5.append(var8);
               var5.append(" state.");
               var3.log(var4, var5.toString(), var2);
            }

            var7.transitionService(this.service, var1, Service.State.FAILED);
         }
      }

      @Override
      public void running() {
         ServiceManager.ServiceManagerState var1 = this.state.get();
         if (var1 != null) {
            var1.transitionService(this.service, Service.State.STARTING, Service.State.RUNNING);
         }
      }

      @Override
      public void starting() {
         ServiceManager.ServiceManagerState var1 = this.state.get();
         if (var1 != null) {
            var1.transitionService(this.service, Service.State.NEW, Service.State.STARTING);
            if (!(this.service instanceof ServiceManager.NoOpService)) {
               ServiceManager.logger.log(Level.FINE, "Starting {0}.", this.service);
            }
         }
      }

      @Override
      public void stopping(Service.State var1) {
         ServiceManager.ServiceManagerState var2 = this.state.get();
         if (var2 != null) {
            var2.transitionService(this.service, var1, Service.State.STOPPING);
         }
      }

      @Override
      public void terminated(Service.State var1) {
         ServiceManager.ServiceManagerState var2 = this.state.get();
         if (var2 != null) {
            if (!(this.service instanceof ServiceManager.NoOpService)) {
               ServiceManager.logger.log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.service, var1});
            }

            var2.transitionService(this.service, var1, Service.State.TERMINATED);
         }
      }
   }

   private static final class ServiceManagerState {
      final Monitor.Guard awaitHealthGuard;
      final ListenerCallQueue<ServiceManager.Listener> listeners;
      final Monitor monitor = new Monitor();
      final int numberOfServices;
      boolean ready;
      final SetMultimap<Service.State, Service> servicesByState;
      final Map<Service, Stopwatch> startupTimers;
      final Multiset<Service.State> states;
      final Monitor.Guard stoppedGuard;
      boolean transitioned;

      ServiceManagerState(ImmutableCollection<Service> var1) {
         SetMultimap var2 = MultimapBuilder.enumKeys(Service.State.class).linkedHashSetValues().build();
         this.servicesByState = var2;
         this.states = var2.keys();
         this.startupTimers = Maps.newIdentityHashMap();
         this.awaitHealthGuard = new ServiceManager.ServiceManagerState.AwaitHealthGuard(this);
         this.stoppedGuard = new ServiceManager.ServiceManagerState.StoppedGuard(this);
         this.listeners = new ListenerCallQueue<>();
         this.numberOfServices = var1.size();
         var2.putAll(Service.State.NEW, var1);
      }

      void addListener(ServiceManager.Listener var1, Executor var2) {
         this.listeners.addListener(var1, var2);
      }

      void awaitHealthy() {
         this.monitor.enterWhenUninterruptibly(this.awaitHealthGuard);

         try {
            this.checkHealthy();
         } finally {
            this.monitor.leave();
         }
      }

      void awaitHealthy(long var1, TimeUnit var3) throws TimeoutException {
         this.monitor.enter();

         try {
            if (!this.monitor.waitForUninterruptibly(this.awaitHealthGuard, var1, var3)) {
               String var6 = String.valueOf(
                  Multimaps.filterKeys(this.servicesByState, Predicates.in(ImmutableSet.of(Service.State.NEW, Service.State.STARTING)))
               );
               int var4 = String.valueOf(var6).length();
               StringBuilder var9 = new StringBuilder(var4 + 93);
               var9.append("Timeout waiting for the services to become healthy. The following services have not started: ");
               var9.append(var6);
               TimeoutException var5 = new TimeoutException(var9.toString());
               throw var5;
            }

            this.checkHealthy();
         } finally {
            this.monitor.leave();
         }
      }

      void awaitStopped() {
         this.monitor.enterWhenUninterruptibly(this.stoppedGuard);
         this.monitor.leave();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void awaitStopped(long var1, TimeUnit var3) throws TimeoutException {
         this.monitor.enter();

         Throwable var10000;
         label56: {
            boolean var5;
            try {
               var5 = this.monitor.waitForUninterruptibly(this.stoppedGuard, var1, var3);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label56;
            }

            if (var5) {
               this.monitor.leave();
               return;
            }

            label47:
            try {
               String var15 = String.valueOf(
                  Multimaps.filterKeys(this.servicesByState, Predicates.not(Predicates.in(EnumSet.of(Service.State.TERMINATED, Service.State.FAILED))))
               );
               int var4 = String.valueOf(var15).length();
               StringBuilder var7 = new StringBuilder(var4 + 83);
               var7.append("Timeout waiting for the services to stop. The following services have not stopped: ");
               var7.append(var15);
               TimeoutException var6 = new TimeoutException(var7.toString());
               throw var6;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               break label47;
            }
         }

         Throwable var14 = var10000;
         this.monitor.leave();
         throw var14;
      }

      void checkHealthy() {
         if (this.states.count(Service.State.RUNNING) != this.numberOfServices) {
            String var1 = String.valueOf(Multimaps.filterKeys(this.servicesByState, Predicates.not(Predicates.equalTo(Service.State.RUNNING))));
            StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 79);
            var2.append("Expected to be healthy after starting. The following services are not running: ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString());
         }
      }

      void dispatchListenerEvents() {
         Preconditions.checkState(this.monitor.isOccupiedByCurrentThread() ^ true, "It is incorrect to execute listeners with the monitor held.");
         this.listeners.dispatch();
      }

      void enqueueFailedEvent(Service var1) {
         this.listeners.enqueue(new ListenerCallQueue.Event<ServiceManager.Listener>(this, var1) {
            final Service val$service;

            {
               this.val$service = var2;
            }

            public void call(ServiceManager.Listener var1) {
               var1.failure(this.val$service);
            }

            @Override
            public String toString() {
               String var2 = String.valueOf(this.val$service);
               StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 18);
               var1.append("failed({service=");
               var1.append(var2);
               var1.append("})");
               return var1.toString();
            }
         });
      }

      void enqueueHealthyEvent() {
         this.listeners.enqueue(ServiceManager.HEALTHY_EVENT);
      }

      void enqueueStoppedEvent() {
         this.listeners.enqueue(ServiceManager.STOPPED_EVENT);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void markReady() {
         this.monitor.enter();

         label180: {
            Throwable var10000;
            label184: {
               try {
                  if (!this.transitioned) {
                     this.ready = true;
                     break label180;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var10001 = false;
                  break label184;
               }

               ArrayList var3;
               UnmodifiableIterator var4;
               try {
                  var3 = Lists.newArrayList();
                  var4 = this.servicesByState().values().iterator();
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var29 = false;
                  break label184;
               }

               while (true) {
                  try {
                     if (!var4.hasNext()) {
                        break;
                     }

                     Service var2 = (Service)var4.next();
                     if (var2.state() != Service.State.NEW) {
                        var3.add(var2);
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var30 = false;
                     break label184;
                  }
               }

               label158:
               try {
                  String var27 = String.valueOf(var3);
                  int var1 = String.valueOf(var27).length();
                  StringBuilder var28 = new StringBuilder(var1 + 89);
                  var28.append("Services started transitioning asynchronously before the ServiceManager was constructed: ");
                  var28.append(var27);
                  IllegalArgumentException var26 = new IllegalArgumentException(var28.toString());
                  throw var26;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var31 = false;
                  break label158;
               }
            }

            Throwable var25 = var10000;
            this.monitor.leave();
            throw var25;
         }

         this.monitor.leave();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      ImmutableSetMultimap<Service.State, Service> servicesByState() {
         ImmutableSetMultimap.Builder var1 = ImmutableSetMultimap.builder();
         this.monitor.enter();

         label73: {
            Throwable var10000;
            label72: {
               Iterator var3;
               try {
                  var3 = this.servicesByState.entries().iterator();
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var10001 = false;
                  break label72;
               }

               while (true) {
                  try {
                     if (!var3.hasNext()) {
                        break label73;
                     }

                     Entry var2 = (Entry)var3.next();
                     if (!(var2.getValue() instanceof ServiceManager.NoOpService)) {
                        var1.put(var2);
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var11 = false;
                     break;
                  }
               }
            }

            Throwable var10 = var10000;
            this.monitor.leave();
            throw var10;
         }

         this.monitor.leave();
         return var1.build();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      ImmutableMap<Service, Long> startupTimes() {
         this.monitor.enter();

         ArrayList var2;
         label86: {
            Throwable var10000;
            label85: {
               Iterator var1;
               try {
                  var2 = Lists.newArrayListWithCapacity(this.startupTimers.size());
                  var1 = this.startupTimers.entrySet().iterator();
               } catch (Throwable var10) {
                  var10000 = var10;
                  boolean var10001 = false;
                  break label85;
               }

               while (true) {
                  try {
                     if (!var1.hasNext()) {
                        break label86;
                     }

                     Entry var4 = (Entry)var1.next();
                     Service var3 = (Service)var4.getKey();
                     Stopwatch var12 = (Stopwatch)var4.getValue();
                     if (!var12.isRunning() && !(var3 instanceof ServiceManager.NoOpService)) {
                        var2.add(Maps.immutableEntry(var3, var12.elapsed(TimeUnit.MILLISECONDS)));
                     }
                  } catch (Throwable var9) {
                     var10000 = var9;
                     boolean var13 = false;
                     break;
                  }
               }
            }

            Throwable var11 = var10000;
            this.monitor.leave();
            throw var11;
         }

         this.monitor.leave();
         Collections.sort(var2, Ordering.<Long>natural().onResultOf(new Function<Entry<Service, Long>, Long>(this) {
            public Long apply(Entry<Service, Long> var1) {
               return (Long)var1.getValue();
            }
         }));
         return ImmutableMap.copyOf(var2);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void transitionService(Service var1, Service.State var2, Service.State var3) {
         Preconditions.checkNotNull(var1);
         boolean var4;
         if (var2 != var3) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4);
         this.monitor.enter();

         Throwable var10000;
         label390: {
            try {
               this.transitioned = true;
               var4 = this.ready;
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var10001 = false;
               break label390;
            }

            if (!var4) {
               this.monitor.leave();
               this.dispatchListenerEvents();
               return;
            }

            Stopwatch var5;
            try {
               Preconditions.checkState(this.servicesByState.remove(var2, var1), "Service %s not at the expected location in the state map %s", var1, var2);
               Preconditions.checkState(this.servicesByState.put(var3, var1), "Service %s in the state map unexpectedly at %s", var1, var3);
               var5 = this.startupTimers.get(var1);
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var65 = false;
               break label390;
            }

            Stopwatch var63 = var5;
            if (var5 == null) {
               try {
                  var63 = Stopwatch.createStarted();
                  this.startupTimers.put(var1, var63);
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var66 = false;
                  break label390;
               }
            }

            try {
               if (var3.compareTo(Service.State.RUNNING) >= 0 && var63.isRunning()) {
                  var63.stop();
                  if (!(var1 instanceof ServiceManager.NoOpService)) {
                     ServiceManager.logger.log(Level.FINE, "Started {0} in {1}.", new Object[]{var1, var63});
                  }
               }
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var67 = false;
               break label390;
            }

            try {
               if (var3 == Service.State.FAILED) {
                  this.enqueueFailedEvent(var1);
               }
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var68 = false;
               break label390;
            }

            label367: {
               try {
                  if (this.states.count(Service.State.RUNNING) == this.numberOfServices) {
                     this.enqueueHealthyEvent();
                     break label367;
                  }
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var69 = false;
                  break label390;
               }

               try {
                  if (this.states.count(Service.State.TERMINATED) + this.states.count(Service.State.FAILED) == this.numberOfServices) {
                     this.enqueueStoppedEvent();
                  }
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var70 = false;
                  break label390;
               }
            }

            this.monitor.leave();
            this.dispatchListenerEvents();
            return;
         }

         Throwable var62 = var10000;
         this.monitor.leave();
         this.dispatchListenerEvents();
         throw var62;
      }

      void tryStartTiming(Service var1) {
         this.monitor.enter();

         try {
            if (this.startupTimers.get(var1) == null) {
               this.startupTimers.put(var1, Stopwatch.createStarted());
            }
         } finally {
            this.monitor.leave();
         }
      }

      final class AwaitHealthGuard extends Monitor.Guard {
         final ServiceManager.ServiceManagerState this$0;

         AwaitHealthGuard(ServiceManager.ServiceManagerState var1) {
            super(var1.monitor);
            this.this$0 = var1;
         }

         @Override
         public boolean isSatisfied() {
            boolean var1;
            if (this.this$0.states.count(Service.State.RUNNING) != this.this$0.numberOfServices
               && !this.this$0.states.contains(Service.State.STOPPING)
               && !this.this$0.states.contains(Service.State.TERMINATED)
               && !this.this$0.states.contains(Service.State.FAILED)) {
               var1 = false;
            } else {
               var1 = true;
            }

            return var1;
         }
      }

      final class StoppedGuard extends Monitor.Guard {
         final ServiceManager.ServiceManagerState this$0;

         StoppedGuard(ServiceManager.ServiceManagerState var1) {
            super(var1.monitor);
            this.this$0 = var1;
         }

         @Override
         public boolean isSatisfied() {
            boolean var1;
            if (this.this$0.states.count(Service.State.TERMINATED) + this.this$0.states.count(Service.State.FAILED) == this.this$0.numberOfServices) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }
      }
   }
}
