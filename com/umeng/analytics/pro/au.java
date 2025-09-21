package com.umeng.analytics.pro;

import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;

public final class au {
   private static final Comparator a = new au.a();

   private au() {
   }

   public static int a(byte var0, byte var1) {
      if (var0 < var1) {
         return -1;
      } else {
         return var1 < var0 ? 1 : 0;
      }
   }

   public static int a(double var0, double var2) {
      if (var0 < var2) {
         return -1;
      } else {
         return var2 < var0 ? 1 : 0;
      }
   }

   public static int a(int var0, int var1) {
      if (var0 < var1) {
         return -1;
      } else {
         return var1 < var0 ? 1 : 0;
      }
   }

   public static int a(long var0, long var2) {
      if (var0 < var2) {
         return -1;
      } else {
         return var2 < var0 ? 1 : 0;
      }
   }

   public static int a(Comparable var0, Comparable var1) {
      return var0.compareTo(var1);
   }

   public static int a(Object var0, Object var1) {
      if (var0 instanceof Comparable) {
         return a((Comparable)var0, var1);
      } else if (var0 instanceof List) {
         return a((List)var0, (List)var1);
      } else if (var0 instanceof Set) {
         return a((Set)var0, (Set)var1);
      } else if (var0 instanceof Map) {
         return a((Map)var0, (Map)var1);
      } else if (var0 instanceof byte[]) {
         return a((byte[])var0, (byte[])var1);
      } else {
         var1 = new StringBuilder();
         var1.append("Cannot compare objects of type ");
         var1.append(var0.getClass());
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static int a(String var0, String var1) {
      return var0.compareTo(var1);
   }

   public static int a(ByteBuffer var0, byte[] var1, int var2) {
      int var3 = var0.remaining();
      System.arraycopy(var0.array(), var0.arrayOffset() + var0.position(), var1, var2, var3);
      return var3;
   }

   public static int a(List var0, List var1) {
      int var2 = a(var0.size(), var1.size());
      if (var2 != 0) {
         return var2;
      } else {
         for (int var4 = 0; var4 < var0.size(); var4++) {
            int var3 = a.compare(var0.get(var4), var1.get(var4));
            if (var3 != 0) {
               return var3;
            }
         }

         return 0;
      }
   }

   public static int a(Map var0, Map var1) {
      int var2 = a(var0.size(), var1.size());
      if (var2 != 0) {
         return var2;
      } else {
         Comparator var3 = a;
         TreeMap var4 = new TreeMap(var3);
         var4.putAll(var0);
         Iterator var6 = var4.entrySet().iterator();
         TreeMap var10 = new TreeMap(var3);
         var10.putAll(var1);
         Iterator var7 = var10.entrySet().iterator();

         while (var6.hasNext() && var7.hasNext()) {
            Entry var11 = (Entry)var6.next();
            Entry var12 = (Entry)var7.next();
            Comparator var5 = a;
            var2 = var5.compare(var11.getKey(), var12.getKey());
            if (var2 != 0) {
               return var2;
            }

            var2 = var5.compare(var11.getValue(), var12.getValue());
            if (var2 != 0) {
               return var2;
            }
         }

         return 0;
      }
   }

   public static int a(Set var0, Set var1) {
      int var2 = a(var0.size(), var1.size());
      if (var2 != 0) {
         return var2;
      } else {
         Comparator var4 = a;
         TreeSet var3 = new TreeSet(var4);
         var3.addAll(var0);
         TreeSet var5 = new TreeSet(var4);
         var5.addAll(var1);
         Iterator var7 = var3.iterator();
         Iterator var6 = var5.iterator();

         while (var7.hasNext() && var6.hasNext()) {
            var2 = a.compare(var7.next(), var6.next());
            if (var2 != 0) {
               return var2;
            }
         }

         return 0;
      }
   }

   public static int a(short var0, short var1) {
      if (var0 < var1) {
         return -1;
      } else {
         return var1 < var0 ? 1 : 0;
      }
   }

   public static int a(boolean var0, boolean var1) {
      return Boolean.valueOf(var0).compareTo(var1);
   }

   public static int a(byte[] var0, byte[] var1) {
      int var2 = a(var0.length, var1.length);
      if (var2 != 0) {
         return var2;
      } else {
         for (int var4 = 0; var4 < var0.length; var4++) {
            int var3 = a(var0[var4], var1[var4]);
            if (var3 != 0) {
               return var3;
            }
         }

         return 0;
      }
   }

   public static String a(byte var0) {
      return Integer.toHexString((var0 | 256) & 511).toUpperCase().substring(1);
   }

   public static void a(ByteBuffer var0, StringBuilder var1) {
      byte[] var6 = var0.array();
      int var2 = var0.arrayOffset();
      int var4 = var0.position() + var2;
      int var5 = var2 + var0.limit();
      if (var5 - var4 > 128) {
         var2 = var4 + 128;
      } else {
         var2 = var5;
      }

      for (int var3 = var4; var3 < var2; var3++) {
         if (var3 > var4) {
            var1.append(" ");
         }

         var1.append(a(var6[var3]));
      }

      if (var5 != var2) {
         var1.append("...");
      }
   }

   public static byte[] a(ByteBuffer var0) {
      if (b(var0)) {
         return var0.array();
      } else {
         byte[] var1 = new byte[var0.remaining()];
         a(var0, var1, 0);
         return var1;
      }
   }

   public static byte[] a(byte[] var0) {
      if (var0 == null) {
         return null;
      } else {
         byte[] var1 = new byte[var0.length];
         System.arraycopy(var0, 0, var1, 0, var0.length);
         return var1;
      }
   }

   public static boolean b(ByteBuffer var0) {
      boolean var1;
      if (var0.hasArray() && var0.position() == 0 && var0.arrayOffset() == 0 && var0.remaining() == var0.capacity()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static ByteBuffer c(ByteBuffer var0) {
      if (var0 == null) {
         return null;
      } else {
         return b(var0) ? var0 : ByteBuffer.wrap(a(var0));
      }
   }

   public static ByteBuffer d(ByteBuffer var0) {
      if (var0 == null) {
         return null;
      } else {
         ByteBuffer var1 = ByteBuffer.wrap(new byte[var0.remaining()]);
         if (var0.hasArray()) {
            System.arraycopy(var0.array(), var0.arrayOffset() + var0.position(), var1.array(), 0, var0.remaining());
         } else {
            var0.slice().get(var1.array());
         }

         return var1;
      }
   }

   private static class a implements Comparator {
      private a() {
      }

      @Override
      public int compare(Object var1, Object var2) {
         if (var1 == null && var2 == null) {
            return 0;
         } else if (var1 == null) {
            return -1;
         } else if (var2 == null) {
            return 1;
         } else if (var1 instanceof List) {
            return au.a((List)var1, (List)var2);
         } else if (var1 instanceof Set) {
            return au.a((Set)var1, (Set)var2);
         } else if (var1 instanceof Map) {
            return au.a((Map)var1, (Map)var2);
         } else {
            return var1 instanceof byte[] ? au.a((byte[])var1, (byte[])var2) : au.a((Comparable)var1, (Comparable)var2);
         }
      }
   }
}
