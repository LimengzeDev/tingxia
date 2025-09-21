package com.hp.hpl.sparta;

import java.util.Hashtable;

public class Sparta {
   private static Sparta.CacheFactory cacheFactory_ = new Sparta.CacheFactory() {
      @Override
      public Sparta.Cache create() {
         return new Sparta.HashtableCache();
      }
   };
   private static Sparta.Internment internment_ = new Sparta.Internment() {
      private final Hashtable strings_ = new Hashtable();

      @Override
      public String intern(String var1) {
         String var2 = (String)this.strings_.get(var1);
         if (var2 == null) {
            this.strings_.put(var1, var1);
            return var1;
         } else {
            return var2;
         }
      }
   };

   public static String intern(String var0) {
      return internment_.intern(var0);
   }

   static Sparta.Cache newCache() {
      return cacheFactory_.create();
   }

   public static void setCacheFactory(Sparta.CacheFactory var0) {
      cacheFactory_ = var0;
   }

   public static void setInternment(Sparta.Internment var0) {
      internment_ = var0;
   }

   public interface Cache {
      Object get(Object var1);

      Object put(Object var1, Object var2);

      int size();
   }

   public interface CacheFactory {
      Sparta.Cache create();
   }

   private static class HashtableCache extends Hashtable implements Sparta.Cache {
      private HashtableCache() {
      }
   }

   public interface Internment {
      String intern(String var1);
   }
}
