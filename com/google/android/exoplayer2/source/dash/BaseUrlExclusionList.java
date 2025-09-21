package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public final class BaseUrlExclusionList {
   private final Map<Integer, Long> excludedPriorities;
   private final Map<String, Long> excludedServiceLocations;
   private final Random random;
   private final Map<List<Pair<String, Integer>>, BaseUrl> selectionsTaken = new HashMap<>();

   public BaseUrlExclusionList() {
      this(new Random());
   }

   BaseUrlExclusionList(Random var1) {
      this.random = var1;
      this.excludedServiceLocations = new HashMap<>();
      this.excludedPriorities = new HashMap<>();
   }

   private static <T> void addExclusion(T var0, long var1, Map<T, Long> var3) {
      long var4 = var1;
      if (var3.containsKey(var0)) {
         var4 = Math.max(var1, (Long)Util.castNonNull((Long)var3.get(var0)));
      }

      var3.put(var0, var4);
   }

   private List<BaseUrl> applyExclusions(List<BaseUrl> var1) {
      long var3 = SystemClock.elapsedRealtime();
      removeExpiredExclusions(var3, this.excludedServiceLocations);
      removeExpiredExclusions(var3, this.excludedPriorities);
      ArrayList var6 = new ArrayList();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         BaseUrl var5 = (BaseUrl)var1.get(var2);
         if (!this.excludedServiceLocations.containsKey(var5.serviceLocation) && !this.excludedPriorities.containsKey(var5.priority)) {
            var6.add(var5);
         }
      }

      return var6;
   }

   private static int compareBaseUrl(BaseUrl var0, BaseUrl var1) {
      int var2 = Integer.compare(var0.priority, var1.priority);
      if (var2 == 0) {
         var2 = var0.serviceLocation.compareTo(var1.serviceLocation);
      }

      return var2;
   }

   public static int getPriorityCount(List<BaseUrl> var0) {
      HashSet var2 = new HashSet();

      for (int var1 = 0; var1 < var0.size(); var1++) {
         var2.add(((BaseUrl)var0.get(var1)).priority);
      }

      return var2.size();
   }

   private static <T> void removeExpiredExclusions(long var0, Map<T, Long> var2) {
      ArrayList var6 = new ArrayList();

      for (Entry var4 : var2.entrySet()) {
         if ((Long)var4.getValue() <= var0) {
            var6.add(var4.getKey());
         }
      }

      for (int var3 = 0; var3 < var6.size(); var3++) {
         var2.remove(var6.get(var3));
      }
   }

   private BaseUrl selectWeighted(List<BaseUrl> var1) {
      byte var4 = 0;
      int var3 = 0;

      int var2;
      for (var2 = 0; var3 < var1.size(); var3++) {
         var2 += ((BaseUrl)var1.get(var3)).weight;
      }

      int var5 = this.random.nextInt(var2);
      var3 = 0;

      for (int var7 = var4; var7 < var1.size(); var7++) {
         BaseUrl var6 = (BaseUrl)var1.get(var7);
         var3 += var6.weight;
         if (var5 < var3) {
            return var6;
         }
      }

      return (BaseUrl)Iterables.getLast(var1);
   }

   public void exclude(BaseUrl var1, long var2) {
      var2 = SystemClock.elapsedRealtime() + var2;
      addExclusion(var1.serviceLocation, var2, this.excludedServiceLocations);
      if (var1.priority != Integer.MIN_VALUE) {
         addExclusion(var1.priority, var2, this.excludedPriorities);
      }
   }

   public int getPriorityCountAfterExclusion(List<BaseUrl> var1) {
      HashSet var3 = new HashSet();
      var1 = this.applyExclusions(var1);

      for (int var2 = 0; var2 < var1.size(); var2++) {
         var3.add(((BaseUrl)var1.get(var2)).priority);
      }

      return var3.size();
   }

   public void reset() {
      this.excludedServiceLocations.clear();
      this.excludedPriorities.clear();
      this.selectionsTaken.clear();
   }

   public BaseUrl selectBaseUrl(List<BaseUrl> var1) {
      List var6 = this.applyExclusions(var1);
      if (var6.size() < 2) {
         return (BaseUrl)Iterables.getFirst(var6, null);
      } else {
         Collections.sort(var6, BaseUrlExclusionList$$ExternalSyntheticLambda0.INSTANCE);
         ArrayList var5 = new ArrayList();
         int var3 = ((BaseUrl)var6.get(0)).priority;

         for (int var2 = 0; var2 < var6.size(); var2++) {
            BaseUrl var7 = (BaseUrl)var6.get(var2);
            if (var3 != var7.priority) {
               if (var5.size() == 1) {
                  return (BaseUrl)var6.get(0);
               }
               break;
            }

            var5.add(new Pair(var7.serviceLocation, var7.weight));
         }

         BaseUrl var4 = this.selectionsTaken.get(var5);
         BaseUrl var8 = var4;
         if (var4 == null) {
            var8 = this.selectWeighted(var6.subList(0, var5.size()));
            this.selectionsTaken.put(var5, var8);
         }

         return var8;
      }
   }
}
