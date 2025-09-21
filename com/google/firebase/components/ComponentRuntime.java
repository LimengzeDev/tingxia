package com.google.firebase.components;

import com.google.firebase.dynamicloading.ComponentLoader;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public class ComponentRuntime extends AbstractComponentContainer implements ComponentLoader {
   private static final Provider<Set<Object>> EMPTY_PROVIDER = ComponentRuntime$$ExternalSyntheticLambda2.INSTANCE;
   private final Map<Component<?>, Provider<?>> components = new HashMap<>();
   private final AtomicReference<Boolean> eagerComponentsInitializedWith;
   private final EventBus eventBus;
   private final Map<Class<?>, Provider<?>> lazyInstanceMap = new HashMap<>();
   private final Map<Class<?>, LazySet<?>> lazySetMap = new HashMap<>();
   private final List<Provider<ComponentRegistrar>> unprocessedRegistrarProviders;

   private ComponentRuntime(Executor var1, Iterable<Provider<ComponentRegistrar>> var2, Collection<Component<?>> var3) {
      this.eagerComponentsInitializedWith = new AtomicReference<>();
      EventBus var4 = new EventBus(var1);
      this.eventBus = var4;
      ArrayList var5 = new ArrayList();
      var5.add(Component.of(var4, EventBus.class, Subscriber.class, Publisher.class));
      var5.add(Component.of(this, ComponentLoader.class));

      for (Component var6 : var3) {
         if (var6 != null) {
            var5.add(var6);
         }
      }

      this.unprocessedRegistrarProviders = iterableToList(var2);
      this.discoverComponents(var5);
   }

   @Deprecated
   public ComponentRuntime(Executor var1, Iterable<ComponentRegistrar> var2, Component<?>... var3) {
      this(var1, toProviders(var2), Arrays.asList(var3));
   }

   public static ComponentRuntime.Builder builder(Executor var0) {
      return new ComponentRuntime.Builder(var0);
   }

   private void discoverComponents(List<Component<?>> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/ArrayList
      // 003: dup
      // 004: invokespecial java/util/ArrayList.<init> ()V
      // 007: astore 2
      // 008: aload 0
      // 009: monitorenter
      // 00a: aload 0
      // 00b: getfield com/google/firebase/components/ComponentRuntime.unprocessedRegistrarProviders Ljava/util/List;
      // 00e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 013: astore 3
      // 014: aload 3
      // 015: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 01a: ifeq 065
      // 01d: aload 3
      // 01e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 023: checkcast com/google/firebase/inject/Provider
      // 026: astore 4
      // 028: aload 4
      // 02a: invokeinterface com/google/firebase/inject/Provider.get ()Ljava/lang/Object; 1
      // 02f: checkcast com/google/firebase/components/ComponentRegistrar
      // 032: astore 4
      // 034: aload 4
      // 036: ifnull 014
      // 039: aload 1
      // 03a: aload 4
      // 03c: invokeinterface com/google/firebase/components/ComponentRegistrar.getComponents ()Ljava/util/List; 1
      // 041: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 046: pop
      // 047: aload 3
      // 048: invokeinterface java/util/Iterator.remove ()V 1
      // 04d: goto 014
      // 050: astore 4
      // 052: aload 3
      // 053: invokeinterface java/util/Iterator.remove ()V 1
      // 058: ldc "ComponentDiscovery"
      // 05a: ldc "Invalid component registrar."
      // 05c: aload 4
      // 05e: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 061: pop
      // 062: goto 014
      // 065: aload 0
      // 066: getfield com/google/firebase/components/ComponentRuntime.components Ljava/util/Map;
      // 069: invokeinterface java/util/Map.isEmpty ()Z 1
      // 06e: ifeq 078
      // 071: aload 1
      // 072: invokestatic com/google/firebase/components/CycleDetector.detect (Ljava/util/List;)V
      // 075: goto 093
      // 078: new java/util/ArrayList
      // 07b: astore 3
      // 07c: aload 3
      // 07d: aload 0
      // 07e: getfield com/google/firebase/components/ComponentRuntime.components Ljava/util/Map;
      // 081: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 086: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 089: aload 3
      // 08a: aload 1
      // 08b: invokevirtual java/util/ArrayList.addAll (Ljava/util/Collection;)Z
      // 08e: pop
      // 08f: aload 3
      // 090: invokestatic com/google/firebase/components/CycleDetector.detect (Ljava/util/List;)V
      // 093: aload 1
      // 094: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 099: astore 6
      // 09b: aload 6
      // 09d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a2: ifeq 0d8
      // 0a5: aload 6
      // 0a7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ac: checkcast com/google/firebase/components/Component
      // 0af: astore 5
      // 0b1: new com/google/firebase/components/Lazy
      // 0b4: astore 3
      // 0b5: new com/google/firebase/components/ComponentRuntime$$ExternalSyntheticLambda1
      // 0b8: astore 4
      // 0ba: aload 4
      // 0bc: aload 0
      // 0bd: aload 5
      // 0bf: invokespecial com/google/firebase/components/ComponentRuntime$$ExternalSyntheticLambda1.<init> (Lcom/google/firebase/components/ComponentRuntime;Lcom/google/firebase/components/Component;)V
      // 0c2: aload 3
      // 0c3: aload 4
      // 0c5: invokespecial com/google/firebase/components/Lazy.<init> (Lcom/google/firebase/inject/Provider;)V
      // 0c8: aload 0
      // 0c9: getfield com/google/firebase/components/ComponentRuntime.components Ljava/util/Map;
      // 0cc: aload 5
      // 0ce: aload 3
      // 0cf: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0d4: pop
      // 0d5: goto 09b
      // 0d8: aload 2
      // 0d9: aload 0
      // 0da: aload 1
      // 0db: invokespecial com/google/firebase/components/ComponentRuntime.processInstanceComponents (Ljava/util/List;)Ljava/util/List;
      // 0de: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 0e3: pop
      // 0e4: aload 2
      // 0e5: aload 0
      // 0e6: invokespecial com/google/firebase/components/ComponentRuntime.processSetComponents ()Ljava/util/List;
      // 0e9: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 0ee: pop
      // 0ef: aload 0
      // 0f0: invokespecial com/google/firebase/components/ComponentRuntime.processDependencies ()V
      // 0f3: aload 0
      // 0f4: monitorexit
      // 0f5: aload 2
      // 0f6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0fb: astore 1
      // 0fc: aload 1
      // 0fd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 102: ifeq 116
      // 105: aload 1
      // 106: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 10b: checkcast java/lang/Runnable
      // 10e: invokeinterface java/lang/Runnable.run ()V 1
      // 113: goto 0fc
      // 116: aload 0
      // 117: invokespecial com/google/firebase/components/ComponentRuntime.maybeInitializeEagerComponents ()V
      // 11a: return
      // 11b: astore 1
      // 11c: aload 0
      // 11d: monitorexit
      // 11e: aload 1
      // 11f: athrow
   }

   private void doInitializeEagerComponents(Map<Component<?>, Provider<?>> var1, boolean var2) {
      for (Entry var4 : var1.entrySet()) {
         Component var5 = (Component)var4.getKey();
         Provider var6 = (Provider)var4.getValue();
         if (var5.isAlwaysEager() || var5.isEagerInDefaultApp() && var2) {
            var6.get();
         }
      }

      this.eventBus.enablePublishingAndFlushPending();
   }

   private static <T> List<T> iterableToList(Iterable<T> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(var2.next());
      }

      return var1;
   }

   private void maybeInitializeEagerComponents() {
      Boolean var1 = this.eagerComponentsInitializedWith.get();
      if (var1 != null) {
         this.doInitializeEagerComponents(this.components, var1);
      }
   }

   private void processDependencies() {
      for (Component var3 : this.components.keySet()) {
         for (Dependency var2 : var3.getDependencies()) {
            if (var2.isSet() && !this.lazySetMap.containsKey(var2.getInterface())) {
               this.lazySetMap.put(var2.getInterface(), LazySet.fromCollection(Collections.emptySet()));
            } else if (!this.lazyInstanceMap.containsKey(var2.getInterface())) {
               if (var2.isRequired()) {
                  throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", var3, var2.getInterface()));
               }

               if (!var2.isSet()) {
                  this.lazyInstanceMap.put(var2.getInterface(), OptionalProvider.empty());
               }
            }
         }
      }
   }

   private List<Runnable> processInstanceComponents(List<Component<?>> var1) {
      ArrayList var2 = new ArrayList();

      for (Component var4 : var1) {
         if (var4.isValue()) {
            Provider var3 = this.components.get(var4);

            for (Class var5 : var4.getProvidedInterfaces()) {
               if (!this.lazyInstanceMap.containsKey(var5)) {
                  this.lazyInstanceMap.put(var5, var3);
               } else {
                  var2.add(new ComponentRuntime$$ExternalSyntheticLambda4((OptionalProvider)((Provider)this.lazyInstanceMap.get(var5)), var3));
               }
            }
         }
      }

      return var2;
   }

   private List<Runnable> processSetComponents() {
      ArrayList var1 = new ArrayList();
      HashMap var3 = new HashMap();

      for (Entry var4 : this.components.entrySet()) {
         Component var5 = (Component)var4.getKey();
         if (!var5.isValue()) {
            Provider var9 = (Provider)var4.getValue();

            for (Class var12 : var5.getProvidedInterfaces()) {
               if (!var3.containsKey(var12)) {
                  var3.put(var12, new HashSet());
               }

               ((Set)var3.get(var12)).add(var9);
            }
         }
      }

      for (Entry var10 : var3.entrySet()) {
         if (!this.lazySetMap.containsKey(var10.getKey())) {
            this.lazySetMap.put((Class<?>)var10.getKey(), LazySet.fromCollection((Collection<Provider<?>>)var10.getValue()));
         } else {
            LazySet var8 = this.lazySetMap.get(var10.getKey());
            Iterator var11 = ((Set)var10.getValue()).iterator();

            while (var11.hasNext()) {
               var1.add(new ComponentRuntime$$ExternalSyntheticLambda3(var8, (Provider)var11.next()));
            }
         }
      }

      return var1;
   }

   private static Iterable<Provider<ComponentRegistrar>> toProviders(Iterable<ComponentRegistrar> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(new ComponentRuntime$$ExternalSyntheticLambda0((ComponentRegistrar)var2.next()));
      }

      return var1;
   }

   @Override
   public void discoverComponents() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/firebase/components/ComponentRuntime.unprocessedRegistrarProviders Ljava/util/List;
      // 06: invokeinterface java/util/List.isEmpty ()Z 1
      // 0b: ifeq 11
      // 0e: aload 0
      // 0f: monitorexit
      // 10: return
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 0
      // 14: new java/util/ArrayList
      // 17: dup
      // 18: invokespecial java/util/ArrayList.<init> ()V
      // 1b: invokespecial com/google/firebase/components/ComponentRuntime.discoverComponents (Ljava/util/List;)V
      // 1e: return
      // 1f: astore 1
      // 20: aload 0
      // 21: monitorexit
      // 22: aload 1
      // 23: athrow
   }

   @Override
   public <T> Deferred<T> getDeferred(Class<T> var1) {
      Provider var2 = this.getProvider(var1);
      if (var2 == null) {
         return OptionalProvider.empty();
      } else {
         return var2 instanceof OptionalProvider ? (OptionalProvider)var2 : OptionalProvider.of(var2);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> Provider<T> getProvider(Class<T> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         Preconditions.checkNotNull(var1, "Null interface requested.");
         var4 = this.lazyInstanceMap.get(var1);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public void initializeAllComponentsForTests() {
      Iterator var1 = this.components.values().iterator();

      while (var1.hasNext()) {
         ((Provider)var1.next()).get();
      }
   }

   public void initializeEagerComponents(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/firebase/components/ComponentRuntime.eagerComponentsInitializedWith Ljava/util/concurrent/atomic/AtomicReference;
      // 04: aconst_null
      // 05: iload 1
      // 06: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09: invokevirtual java/util/concurrent/atomic/AtomicReference.compareAndSet (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0c: ifne 10
      // 0f: return
      // 10: aload 0
      // 11: monitorenter
      // 12: new java/util/HashMap
      // 15: astore 2
      // 16: aload 2
      // 17: aload 0
      // 18: getfield com/google/firebase/components/ComponentRuntime.components Ljava/util/Map;
      // 1b: invokespecial java/util/HashMap.<init> (Ljava/util/Map;)V
      // 1e: aload 0
      // 1f: monitorexit
      // 20: aload 0
      // 21: aload 2
      // 22: iload 1
      // 23: invokespecial com/google/firebase/components/ComponentRuntime.doInitializeEagerComponents (Ljava/util/Map;Z)V
      // 26: return
      // 27: astore 2
      // 28: aload 0
      // 29: monitorexit
      // 2a: aload 2
      // 2b: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> Provider<Set<T>> setOfProvider(Class<T> var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var8 = this.lazySetMap.get(var1);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label60;
         }

         if (var8 != null) {
            // $VF: monitorexit
            return var8;
         }

         try {
            var10 = EMPTY_PROVIDER;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var11 = false;
            break label60;
         }

         // $VF: monitorexit
         return var10;
      }

      Throwable var9 = var10000;
      // $VF: monitorexit
      throw var9;
   }

   public static final class Builder {
      private final List<Component<?>> additionalComponents;
      private final Executor defaultExecutor;
      private final List<Provider<ComponentRegistrar>> lazyRegistrars = new ArrayList<>();

      Builder(Executor var1) {
         this.additionalComponents = new ArrayList<>();
         this.defaultExecutor = var1;
      }

      public ComponentRuntime.Builder addComponent(Component<?> var1) {
         this.additionalComponents.add(var1);
         return this;
      }

      public ComponentRuntime.Builder addComponentRegistrar(ComponentRegistrar var1) {
         this.lazyRegistrars.add(new ComponentRuntime$Builder$$ExternalSyntheticLambda0(var1));
         return this;
      }

      public ComponentRuntime.Builder addLazyComponentRegistrars(Collection<Provider<ComponentRegistrar>> var1) {
         this.lazyRegistrars.addAll(var1);
         return this;
      }

      public ComponentRuntime build() {
         return new ComponentRuntime(this.defaultExecutor, this.lazyRegistrars, this.additionalComponents);
      }
   }
}
