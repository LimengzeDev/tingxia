package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class Component<T> {
   private final Set<Dependency> dependencies;
   private final ComponentFactory<T> factory;
   private final int instantiation;
   private final Set<Class<? super T>> providedInterfaces;
   private final Set<Class<?>> publishedEvents;
   private final int type;

   private Component(Set<Class<? super T>> var1, Set<Dependency> var2, int var3, int var4, ComponentFactory<T> var5, Set<Class<?>> var6) {
      this.providedInterfaces = Collections.unmodifiableSet(var1);
      this.dependencies = Collections.unmodifiableSet(var2);
      this.instantiation = var3;
      this.type = var4;
      this.factory = var5;
      this.publishedEvents = Collections.unmodifiableSet(var6);
   }

   public static <T> Component.Builder<T> builder(Class<T> var0) {
      return new Component.Builder<>(var0, new Class[0]);
   }

   @SafeVarargs
   public static <T> Component.Builder<T> builder(Class<T> var0, Class<? super T>... var1) {
      return new Component.Builder<>(var0, var1);
   }

   public static <T> Component<T> intoSet(T var0, Class<T> var1) {
      return intoSetBuilder(var1).factory(new Component$$ExternalSyntheticLambda0(var0)).build();
   }

   public static <T> Component.Builder<T> intoSetBuilder(Class<T> var0) {
      return builder(var0).intoSet();
   }

   @Deprecated
   public static <T> Component<T> of(Class<T> var0, T var1) {
      return builder(var0).factory(new Component$$ExternalSyntheticLambda1(var1)).build();
   }

   @SafeVarargs
   public static <T> Component<T> of(T var0, Class<T> var1, Class<? super T>... var2) {
      return builder(var1, var2).factory(new Component$$ExternalSyntheticLambda2(var0)).build();
   }

   public Set<Dependency> getDependencies() {
      return this.dependencies;
   }

   public ComponentFactory<T> getFactory() {
      return this.factory;
   }

   public Set<Class<? super T>> getProvidedInterfaces() {
      return this.providedInterfaces;
   }

   public Set<Class<?>> getPublishedEvents() {
      return this.publishedEvents;
   }

   public boolean isAlwaysEager() {
      int var1 = this.instantiation;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isEagerInDefaultApp() {
      boolean var1;
      if (this.instantiation == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isLazy() {
      boolean var1;
      if (this.instantiation == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isValue() {
      boolean var1;
      if (this.type == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("Component<");
      var1.append(Arrays.toString(this.providedInterfaces.toArray()));
      var1.append(">{");
      var1.append(this.instantiation);
      var1.append(", type=");
      var1.append(this.type);
      var1.append(", deps=");
      var1.append(Arrays.toString(this.dependencies.toArray()));
      var1.append("}");
      return var1.toString();
   }

   public static class Builder<T> {
      private final Set<Dependency> dependencies;
      private ComponentFactory<T> factory;
      private int instantiation;
      private final Set<Class<? super T>> providedInterfaces;
      private Set<Class<?>> publishedEvents;
      private int type;

      @SafeVarargs
      private Builder(Class<T> var1, Class<? super T>... var2) {
         HashSet var5 = new HashSet();
         this.providedInterfaces = var5;
         this.dependencies = new HashSet<>();
         int var3 = 0;
         this.instantiation = 0;
         this.type = 0;
         this.publishedEvents = new HashSet<>();
         Preconditions.checkNotNull(var1, "Null interface");
         var5.add(var1);

         for (int var4 = var2.length; var3 < var4; var3++) {
            Preconditions.checkNotNull(var2[var3], "Null interface");
         }

         Collections.addAll(this.providedInterfaces, var2);
      }

      private Component.Builder<T> intoSet() {
         this.type = 1;
         return this;
      }

      private Component.Builder<T> setInstantiation(int var1) {
         boolean var2;
         if (this.instantiation == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "Instantiation type has already been set.");
         this.instantiation = var1;
         return this;
      }

      private void validateInterface(Class<?> var1) {
         Preconditions.checkArgument(
            this.providedInterfaces.contains(var1) ^ true, "Components are not allowed to depend on interfaces they themselves provide."
         );
      }

      public Component.Builder<T> add(Dependency var1) {
         Preconditions.checkNotNull(var1, "Null dependency");
         this.validateInterface(var1.getInterface());
         this.dependencies.add(var1);
         return this;
      }

      public Component.Builder<T> alwaysEager() {
         return this.setInstantiation(1);
      }

      public Component<T> build() {
         boolean var1;
         if (this.factory != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkState(var1, "Missing required property: factory.");
         return new Component<>(
            new HashSet<>(this.providedInterfaces), new HashSet<>(this.dependencies), this.instantiation, this.type, this.factory, this.publishedEvents
         );
      }

      public Component.Builder<T> eagerInDefaultApp() {
         return this.setInstantiation(2);
      }

      public Component.Builder<T> factory(ComponentFactory<T> var1) {
         this.factory = Preconditions.checkNotNull(var1, "Null factory");
         return this;
      }

      public Component.Builder<T> publishes(Class<?> var1) {
         this.publishedEvents.add(var1);
         return this;
      }
   }
}
