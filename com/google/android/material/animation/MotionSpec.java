package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Property;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;
import java.util.List;

public class MotionSpec {
   private static final String TAG = "MotionSpec";
   private final SimpleArrayMap<String, PropertyValuesHolder[]> propertyValues;
   private final SimpleArrayMap<String, MotionTiming> timings = new SimpleArrayMap();

   public MotionSpec() {
      this.propertyValues = new SimpleArrayMap();
   }

   private static void addInfoFromAnimator(MotionSpec var0, Animator var1) {
      if (var1 instanceof ObjectAnimator) {
         ObjectAnimator var3 = (ObjectAnimator)var1;
         var0.setPropertyValues(var3.getPropertyName(), var3.getValues());
         var0.setTiming(var3.getPropertyName(), MotionTiming.createFromAnimator(var3));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Animator must be an ObjectAnimator: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private PropertyValuesHolder[] clonePropertyValuesHolder(PropertyValuesHolder[] var1) {
      PropertyValuesHolder[] var3 = new PropertyValuesHolder[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = var1[var2].clone();
      }

      return var3;
   }

   public static MotionSpec createFromAttribute(Context var0, TypedArray var1, int var2) {
      if (var1.hasValue(var2)) {
         var2 = var1.getResourceId(var2, 0);
         if (var2 != 0) {
            return createFromResource(var0, var2);
         }
      }

      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static MotionSpec createFromResource(Context var0, int var1) {
      Exception var10000;
      label25: {
         try {
            var5 = AnimatorInflater.loadAnimator(var0, var1);
            if (var5 instanceof AnimatorSet) {
               return createSpecFromAnimators(((AnimatorSet)var5).getChildAnimations());
            }
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label25;
         }

         if (var5 == null) {
            return null;
         }

         try {
            ArrayList var7 = new ArrayList();
            var7.add(var5);
            return createSpecFromAnimators(var7);
         } catch (Exception var3) {
            var10000 = var3;
            boolean var8 = false;
         }
      }

      Exception var6 = var10000;
      StringBuilder var2 = new StringBuilder();
      var2.append("Can't load animation resource ID #0x");
      var2.append(Integer.toHexString(var1));
      Log.w("MotionSpec", var2.toString(), var6);
      return null;
   }

   private static MotionSpec createSpecFromAnimators(List<Animator> var0) {
      MotionSpec var3 = new MotionSpec();
      int var2 = var0.size();

      for (int var1 = 0; var1 < var2; var1++) {
         addInfoFromAnimator(var3, (Animator)var0.get(var1));
      }

      return var3;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MotionSpec)) {
         return false;
      } else {
         var1 = var1;
         return this.timings.equals(var1.timings);
      }
   }

   public <T> ObjectAnimator getAnimator(String var1, T var2, Property<T, ?> var3) {
      var2 = ObjectAnimator.ofPropertyValuesHolder(var2, this.getPropertyValues(var1));
      var2.setProperty(var3);
      this.getTiming(var1).apply(var2);
      return var2;
   }

   public PropertyValuesHolder[] getPropertyValues(String var1) {
      if (this.hasPropertyValues(var1)) {
         return this.clonePropertyValuesHolder((PropertyValuesHolder[])this.propertyValues.get(var1));
      } else {
         throw new IllegalArgumentException();
      }
   }

   public MotionTiming getTiming(String var1) {
      if (this.hasTiming(var1)) {
         return (MotionTiming)this.timings.get(var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public long getTotalDuration() {
      int var2 = this.timings.size();
      long var3 = 0L;

      for (int var1 = 0; var1 < var2; var1++) {
         MotionTiming var5 = (MotionTiming)this.timings.valueAt(var1);
         var3 = Math.max(var3, var5.getDelay() + var5.getDuration());
      }

      return var3;
   }

   public boolean hasPropertyValues(String var1) {
      boolean var2;
      if (this.propertyValues.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean hasTiming(String var1) {
      boolean var2;
      if (this.timings.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return this.timings.hashCode();
   }

   public void setPropertyValues(String var1, PropertyValuesHolder[] var2) {
      this.propertyValues.put(var1, var2);
   }

   public void setTiming(String var1, MotionTiming var2) {
      this.timings.put(var1, var2);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('\n');
      var1.append(this.getClass().getName());
      var1.append('{');
      var1.append(Integer.toHexString(System.identityHashCode(this)));
      var1.append(" timings: ");
      var1.append(this.timings);
      var1.append("}\n");
      return var1.toString();
   }
}
