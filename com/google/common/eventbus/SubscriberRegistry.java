package com.google.common.eventbus;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.primitives.Primitives;
import com.google.common.reflect.TypeToken;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class SubscriberRegistry {
   private static final LoadingCache<Class<?>, ImmutableSet<Class<?>>> flattenHierarchyCache = CacheBuilder.newBuilder()
      .weakKeys()
      .build(new CacheLoader<Class<?>, ImmutableSet<Class<?>>>() {
         public ImmutableSet<Class<?>> load(Class<?> var1) {
            return ImmutableSet.copyOf(TypeToken.of(var1).getTypes().rawTypes());
         }
      });
   private static final LoadingCache<Class<?>, ImmutableList<Method>> subscriberMethodsCache = CacheBuilder.newBuilder()
      .weakKeys()
      .build(new CacheLoader<Class<?>, ImmutableList<Method>>() {
         public ImmutableList<Method> load(Class<?> var1) throws Exception {
            return SubscriberRegistry.getAnnotatedMethodsNotCached(var1);
         }
      });
   private final EventBus bus;
   private final ConcurrentMap<Class<?>, CopyOnWriteArraySet<Subscriber>> subscribers = Maps.newConcurrentMap();

   SubscriberRegistry(EventBus var1) {
      this.bus = Preconditions.checkNotNull(var1);
   }

   private Multimap<Class<?>, Subscriber> findAllSubscribers(Object var1) {
      HashMultimap var3 = HashMultimap.create();

      for (Method var4 : getAnnotatedMethods(var1.getClass())) {
         var3.put(var4.getParameterTypes()[0], Subscriber.create(this.bus, var1, var4));
      }

      return var3;
   }

   static ImmutableSet<Class<?>> flattenHierarchy(Class<?> var0) {
      try {
         return flattenHierarchyCache.getUnchecked(var0);
      } catch (UncheckedExecutionException var1) {
         throw Throwables.propagate(var1.getCause());
      }
   }

   private static ImmutableList<Method> getAnnotatedMethods(Class<?> var0) {
      try {
         return subscriberMethodsCache.getUnchecked(var0);
      } catch (UncheckedExecutionException var1) {
         Throwables.throwIfUnchecked(var1.getCause());
         throw var1;
      }
   }

   private static ImmutableList<Method> getAnnotatedMethodsNotCached(Class<?> var0) {
      Set var4 = TypeToken.of(var0).getTypes().rawTypes();
      HashMap var8 = Maps.newHashMap();
      Iterator var9 = var4.iterator();

      while (var9.hasNext()) {
         for (Method var5 : ((Class)var9.next()).getDeclaredMethods()) {
            if (var5.isAnnotationPresent(Subscribe.class) && !var5.isSynthetic()) {
               Class[] var7 = var5.getParameterTypes();
               boolean var3;
               if (var7.length == 1) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               Preconditions.checkArgument(
                  var3, "Method %s has @Subscribe annotation but has %s parameters. Subscriber methods must have exactly 1 parameter.", var5, var7.length
               );
               Preconditions.checkArgument(
                  var7[0].isPrimitive() ^ true,
                  "@Subscribe method %s's parameter is %s. Subscriber methods cannot accept primitives. Consider changing the parameter to %s.",
                  var5,
                  var7[0].getName(),
                  Primitives.wrap(var7[0]).getSimpleName()
               );
               SubscriberRegistry.MethodIdentifier var10 = new SubscriberRegistry.MethodIdentifier(var5);
               if (!var8.containsKey(var10)) {
                  var8.put(var10, var5);
               }
            }
         }
      }

      return ImmutableList.copyOf(var8.values());
   }

   Iterator<Subscriber> getSubscribers(Object var1) {
      ImmutableSet var2 = flattenHierarchy(var1.getClass());
      var1 = Lists.newArrayListWithCapacity(var2.size());

      for (Class var3 : var2) {
         CopyOnWriteArraySet var6 = this.subscribers.get(var3);
         if (var6 != null) {
            var1.add(var6.iterator());
         }
      }

      return Iterators.concat(var1.iterator());
   }

   Set<Subscriber> getSubscribersForTesting(Class<?> var1) {
      return MoreObjects.firstNonNull(this.subscribers.get(var1), ImmutableSet.<Subscriber>of());
   }

   void register(Object var1) {
      for (var1 : this.findAllSubscribers(var1).asMap().entrySet()) {
         Class var4 = (Class)var1.getKey();
         Collection var5 = (Collection)var1.getValue();
         CopyOnWriteArraySet var2 = this.subscribers.get(var4);
         CopyOnWriteArraySet var7 = var2;
         if (var2 == null) {
            CopyOnWriteArraySet var8 = new CopyOnWriteArraySet();
            var7 = MoreObjects.firstNonNull(this.subscribers.putIfAbsent(var4, var8), var8);
         }

         var7.addAll(var5);
      }
   }

   void unregister(Object var1) {
      for (Entry var4 : this.findAllSubscribers(var1).asMap().entrySet()) {
         Class var3 = (Class)var4.getKey();
         Collection var8 = (Collection)var4.getValue();
         CopyOnWriteArraySet var7 = this.subscribers.get(var3);
         if (var7 == null || !var7.removeAll(var8)) {
            var1 = String.valueOf(var1);
            StringBuilder var6 = new StringBuilder(String.valueOf(var1).length() + 65);
            var6.append("missing event subscriber for an annotated method. Is ");
            var6.append(var1);
            var6.append(" registered?");
            throw new IllegalArgumentException(var6.toString());
         }
      }
   }

   private static final class MethodIdentifier {
      private final String name;
      private final List<Class<?>> parameterTypes;

      MethodIdentifier(Method var1) {
         this.name = var1.getName();
         this.parameterTypes = Arrays.asList(var1.getParameterTypes());
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof SubscriberRegistry.MethodIdentifier;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.name.equals(var1.name)) {
               var2 = var3;
               if (this.parameterTypes.equals(var1.parameterTypes)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.name, this.parameterTypes);
      }
   }
}
