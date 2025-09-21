package com.bumptech.glide.load;

import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

public final class Option<T> {
   private static final Option.CacheKeyUpdater<Object> EMPTY_UPDATER = new Option.CacheKeyUpdater<Object>() {
      @Override
      public void update(byte[] var1, Object var2, MessageDigest var3) {
      }
   };
   private final Option.CacheKeyUpdater<T> cacheKeyUpdater;
   private final T defaultValue;
   private final String key;
   private volatile byte[] keyBytes;

   private Option(String var1, T var2, Option.CacheKeyUpdater<T> var3) {
      this.key = Preconditions.checkNotEmpty(var1);
      this.defaultValue = (T)var2;
      this.cacheKeyUpdater = Preconditions.checkNotNull(var3);
   }

   public static <T> Option<T> disk(String var0, Option.CacheKeyUpdater<T> var1) {
      return new Option<>(var0, null, var1);
   }

   public static <T> Option<T> disk(String var0, T var1, Option.CacheKeyUpdater<T> var2) {
      return new Option<>(var0, (T)var1, var2);
   }

   private static <T> Option.CacheKeyUpdater<T> emptyUpdater() {
      return (Option.CacheKeyUpdater<T>)EMPTY_UPDATER;
   }

   private byte[] getKeyBytes() {
      if (this.keyBytes == null) {
         this.keyBytes = this.key.getBytes(Key.CHARSET);
      }

      return this.keyBytes;
   }

   public static <T> Option<T> memory(String var0) {
      return new Option<>(var0, null, emptyUpdater());
   }

   public static <T> Option<T> memory(String var0, T var1) {
      return new Option<>(var0, (T)var1, emptyUpdater());
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof Option) {
         var1 = var1;
         return this.key.equals(var1.key);
      } else {
         return false;
      }
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }

   @Override
   public int hashCode() {
      return this.key.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Option{key='");
      var1.append(this.key);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   public void update(T var1, MessageDigest var2) {
      this.cacheKeyUpdater.update(this.getKeyBytes(), (T)var1, var2);
   }

   public interface CacheKeyUpdater<T> {
      void update(byte[] var1, T var2, MessageDigest var3);
   }
}
