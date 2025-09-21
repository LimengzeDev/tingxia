package com.umeng.analytics.pro;

public class bt extends az {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   private static final long h = 1L;
   protected int g = 0;

   public bt() {
   }

   public bt(int var1) {
      this.g = var1;
   }

   public bt(int var1, String var2) {
      super(var2);
      this.g = var1;
   }

   public bt(int var1, String var2, Throwable var3) {
      super(var2, var3);
      this.g = var1;
   }

   public bt(int var1, Throwable var2) {
      super(var2);
      this.g = var1;
   }

   public bt(String var1) {
      super(var1);
   }

   public bt(String var1, Throwable var2) {
      super(var1, var2);
   }

   public bt(Throwable var1) {
      super(var1);
   }

   public int a() {
      return this.g;
   }
}
