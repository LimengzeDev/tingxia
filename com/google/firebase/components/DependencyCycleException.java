package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

public class DependencyCycleException extends DependencyException {
   private final List<Component<?>> componentsInCycle;

   public DependencyCycleException(List<Component<?>> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Dependency cycle detected: ");
      var2.append(Arrays.toString(var1.toArray()));
      super(var2.toString());
      this.componentsInCycle = var1;
   }

   public List<Component<?>> getComponentsInCycle() {
      return this.componentsInCycle;
   }
}
