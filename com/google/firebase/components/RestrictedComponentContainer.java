package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

final class RestrictedComponentContainer extends AbstractComponentContainer {
   private final Set<Class<?>> allowedDeferredInterfaces;
   private final Set<Class<?>> allowedDirectInterfaces;
   private final Set<Class<?>> allowedProviderInterfaces;
   private final Set<Class<?>> allowedPublishedEvents;
   private final Set<Class<?>> allowedSetDirectInterfaces;
   private final Set<Class<?>> allowedSetProviderInterfaces;
   private final ComponentContainer delegateContainer;

   RestrictedComponentContainer(Component<?> var1, ComponentContainer var2) {
      HashSet var5 = new HashSet();
      HashSet var3 = new HashSet();
      HashSet var6 = new HashSet();
      HashSet var8 = new HashSet();
      HashSet var7 = new HashSet();

      for (Dependency var9 : var1.getDependencies()) {
         if (var9.isDirectInjection()) {
            if (var9.isSet()) {
               var8.add(var9.getInterface());
            } else {
               var5.add(var9.getInterface());
            }
         } else if (var9.isDeferred()) {
            var6.add(var9.getInterface());
         } else if (var9.isSet()) {
            var7.add(var9.getInterface());
         } else {
            var3.add(var9.getInterface());
         }
      }

      if (!var1.getPublishedEvents().isEmpty()) {
         var5.add(Publisher.class);
      }

      this.allowedDirectInterfaces = Collections.unmodifiableSet(var5);
      this.allowedProviderInterfaces = Collections.unmodifiableSet(var3);
      this.allowedDeferredInterfaces = Collections.unmodifiableSet(var6);
      this.allowedSetDirectInterfaces = Collections.unmodifiableSet(var8);
      this.allowedSetProviderInterfaces = Collections.unmodifiableSet(var7);
      this.allowedPublishedEvents = var1.getPublishedEvents();
      this.delegateContainer = var2;
   }

   @Override
   public <T> T get(Class<T> var1) {
      if (this.allowedDirectInterfaces.contains(var1)) {
         Object var2 = this.delegateContainer.get(var1);
         return (T)(!var1.equals(Publisher.class) ? var2 : new RestrictedComponentContainer.RestrictedPublisher(this.allowedPublishedEvents, (Publisher)var2));
      } else {
         throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", var1));
      }
   }

   @Override
   public <T> Deferred<T> getDeferred(Class<T> var1) {
      if (this.allowedDeferredInterfaces.contains(var1)) {
         return this.delegateContainer.getDeferred(var1);
      } else {
         throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", var1));
      }
   }

   @Override
   public <T> Provider<T> getProvider(Class<T> var1) {
      if (this.allowedProviderInterfaces.contains(var1)) {
         return this.delegateContainer.getProvider(var1);
      } else {
         throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", var1));
      }
   }

   @Override
   public <T> Set<T> setOf(Class<T> var1) {
      if (this.allowedSetDirectInterfaces.contains(var1)) {
         return this.delegateContainer.setOf(var1);
      } else {
         throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", var1));
      }
   }

   @Override
   public <T> Provider<Set<T>> setOfProvider(Class<T> var1) {
      if (this.allowedSetProviderInterfaces.contains(var1)) {
         return this.delegateContainer.setOfProvider(var1);
      } else {
         throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", var1));
      }
   }

   private static class RestrictedPublisher implements Publisher {
      private final Set<Class<?>> allowedPublishedEvents;
      private final Publisher delegate;

      public RestrictedPublisher(Set<Class<?>> var1, Publisher var2) {
         this.allowedPublishedEvents = var1;
         this.delegate = var2;
      }

      @Override
      public void publish(Event<?> var1) {
         if (this.allowedPublishedEvents.contains(var1.getType())) {
            this.delegate.publish(var1);
         } else {
            throw new DependencyException(String.format("Attempting to publish an undeclared event %s.", var1));
         }
      }
   }
}
