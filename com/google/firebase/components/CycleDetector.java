package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

class CycleDetector {
   static void detect(List<Component<?>> var0) {
      Set var3 = toGraph(var0);
      Set var5 = getRoots(var3);
      int var1 = 0;

      while (!var5.isEmpty()) {
         CycleDetector.ComponentNode var7 = (CycleDetector.ComponentNode)var5.iterator().next();
         var5.remove(var7);
         int var2 = var1 + 1;
         Iterator var6 = var7.getDependencies().iterator();

         while (true) {
            var1 = var2;
            if (!var6.hasNext()) {
               break;
            }

            CycleDetector.ComponentNode var4 = (CycleDetector.ComponentNode)var6.next();
            var4.removeDependent(var7);
            if (var4.isRoot()) {
               var5.add(var4);
            }
         }
      }

      if (var1 != var0.size()) {
         ArrayList var8 = new ArrayList();

         for (CycleDetector.ComponentNode var10 : var3) {
            if (!var10.isRoot() && !var10.isLeaf()) {
               var8.add(var10.getComponent());
            }
         }

         throw new DependencyCycleException(var8);
      }
   }

   private static Set<CycleDetector.ComponentNode> getRoots(Set<CycleDetector.ComponentNode> var0) {
      HashSet var1 = new HashSet();

      for (CycleDetector.ComponentNode var3 : var0) {
         if (var3.isRoot()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static Set<CycleDetector.ComponentNode> toGraph(List<Component<?>> var0) {
      HashMap var1 = new HashMap(var0.size());

      for (Component var4 : var0) {
         CycleDetector.ComponentNode var8 = new CycleDetector.ComponentNode(var4);

         for (Class var3 : var4.getProvidedInterfaces()) {
            CycleDetector.Dep var5 = new CycleDetector.Dep(var3, var4.isValue() ^ true);
            if (!var1.containsKey(var5)) {
               var1.put(var5, new HashSet());
            }

            Set var7 = (Set)var1.get(var5);
            if (!var7.isEmpty() && !var5.set) {
               throw new IllegalArgumentException(String.format("Multiple components provide %s.", var3));
            }

            var7.add(var8);
         }
      }

      Iterator var12 = var1.values().iterator();

      while (var12.hasNext()) {
         for (CycleDetector.ComponentNode var9 : (Set)var12.next()) {
            for (Dependency var15 : var9.getComponent().getDependencies()) {
               if (var15.isDirectInjection()) {
                  Set var16 = (Set)var1.get(new CycleDetector.Dep(var15.getInterface(), var15.isSet()));
                  if (var16 != null) {
                     for (CycleDetector.ComponentNode var17 : var16) {
                        var9.addDependency(var17);
                        var17.addDependent(var9);
                     }
                  }
               }
            }
         }
      }

      HashSet var10 = new HashSet();
      Iterator var11 = var1.values().iterator();

      while (var11.hasNext()) {
         var10.addAll((Set)var11.next());
      }

      return var10;
   }

   private static class ComponentNode {
      private final Component<?> component;
      private final Set<CycleDetector.ComponentNode> dependencies = new HashSet<>();
      private final Set<CycleDetector.ComponentNode> dependents = new HashSet<>();

      ComponentNode(Component<?> var1) {
         this.component = var1;
      }

      void addDependency(CycleDetector.ComponentNode var1) {
         this.dependencies.add(var1);
      }

      void addDependent(CycleDetector.ComponentNode var1) {
         this.dependents.add(var1);
      }

      Component<?> getComponent() {
         return this.component;
      }

      Set<CycleDetector.ComponentNode> getDependencies() {
         return this.dependencies;
      }

      boolean isLeaf() {
         return this.dependencies.isEmpty();
      }

      boolean isRoot() {
         return this.dependents.isEmpty();
      }

      void removeDependent(CycleDetector.ComponentNode var1) {
         this.dependents.remove(var1);
      }
   }

   private static class Dep {
      private final Class<?> anInterface;
      private final boolean set;

      private Dep(Class<?> var1, boolean var2) {
         this.anInterface = var1;
         this.set = var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof CycleDetector.Dep;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (var1.anInterface.equals(this.anInterface)) {
               var2 = var3;
               if (var1.set == this.set) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return (this.anInterface.hashCode() ^ 1000003) * 1000003 ^ Boolean.valueOf(this.set).hashCode();
      }
   }
}
