package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class GlideExperiments {
   private final Map<Class<?>, GlideExperiments.Experiment> experiments;

   GlideExperiments(GlideExperiments.Builder var1) {
      this.experiments = Collections.unmodifiableMap(new HashMap<>(var1.experiments));
   }

   <T extends GlideExperiments.Experiment> T get(Class<T> var1) {
      return (T)this.experiments.get(var1);
   }

   public boolean isEnabled(Class<? extends GlideExperiments.Experiment> var1) {
      return this.experiments.containsKey(var1);
   }

   static final class Builder {
      private final Map<Class<?>, GlideExperiments.Experiment> experiments = new HashMap<>();

      GlideExperiments.Builder add(GlideExperiments.Experiment var1) {
         this.experiments.put(var1.getClass(), var1);
         return this;
      }

      GlideExperiments build() {
         return new GlideExperiments(this);
      }

      GlideExperiments.Builder update(GlideExperiments.Experiment var1, boolean var2) {
         if (var2) {
            this.add(var1);
         } else {
            this.experiments.remove(var1.getClass());
         }

         return this;
      }
   }

   interface Experiment {
   }
}
