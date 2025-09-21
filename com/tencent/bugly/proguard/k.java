package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class k {
   protected String a = "GBK";
   private ByteBuffer b;

   public k() {
   }

   public k(byte[] var1) {
      this.b = ByteBuffer.wrap(var1);
   }

   public k(byte[] var1, byte var2) {
      ByteBuffer var3 = ByteBuffer.wrap(var1);
      this.b = var3;
      ((Buffer)var3).position(4);
   }

   private double a(double var1, int var3, boolean var4) {
      if (this.b(var3)) {
         k.a var5 = new k.a();
         this.a(var5);
         byte var6 = var5.a;
         if (var6 != 4) {
            if (var6 != 5) {
               if (var6 != 12) {
                  throw new h("type mismatch.");
               }

               var1 = 0.0;
            } else {
               var1 = this.b.getDouble();
            }
         } else {
            var1 = (double)this.b.getFloat();
         }
      } else if (var4) {
         throw new h("require field not exist.");
      }

      return var1;
   }

   private float a(float var1, int var2, boolean var3) {
      if (this.b(var2)) {
         k.a var4 = new k.a();
         this.a(var4);
         byte var5 = var4.a;
         if (var5 != 4) {
            if (var5 != 12) {
               throw new h("type mismatch.");
            }

            var1 = 0.0F;
         } else {
            var1 = this.b.getFloat();
         }
      } else if (var3) {
         throw new h("require field not exist.");
      }

      return var1;
   }

   private static int a(k.a var0, ByteBuffer var1) {
      byte var2 = var1.get();
      var0.a = (byte)(var2 & 15);
      var0.b = (var2 & 240) >> 4;
      if (var0.b == 15) {
         var0.b = var1.get();
         return 2;
      } else {
         return 1;
      }
   }

   private <T> List<T> a(List<T> var1, int var2, boolean var3) {
      if (var1 != null && !var1.isEmpty()) {
         byte var4 = 0;
         Object[] var5 = this.b(var1.get(0), var2, var3);
         if (var5 == null) {
            return null;
         } else {
            ArrayList var6 = new ArrayList();

            for (int var7 = var4; var7 < var5.length; var7++) {
               var6.add(var5[var7]);
            }

            return var6;
         }
      } else {
         return new ArrayList<>();
      }
   }

   private <K, V> Map<K, V> a(Map<K, V> var1, Map<K, V> var2, int var3, boolean var4) {
      if (var2 != null && !var2.isEmpty()) {
         Entry var6 = (Entry)var2.entrySet().iterator().next();
         Object var8 = var6.getKey();
         Object var7 = var6.getValue();
         if (this.b(var3)) {
            k.a var10 = new k.a();
            this.a(var10);
            if (var10.a != 8) {
               throw new h("type mismatch.");
            }

            int var5 = this.a(0, 0, true);
            if (var5 < 0) {
               throw new h("size invalid: ".concat(String.valueOf(var5)));
            }

            for (int var9 = 0; var9 < var5; var9++) {
               var1.put(this.a(var8, 0, true), this.a(var7, 1, true));
            }
         } else if (var4) {
            throw new h("require field not exist.");
         }

         return var1;
      } else {
         return new HashMap<>();
      }
   }

   private void a() {
      k.a var1 = new k.a();

      do {
         this.a(var1);
         this.a(var1.a);
      } while (var1.a != 11);
   }

   private void a(byte var1) {
      int var2 = 0;
      int var3 = 0;
      switch (var1) {
         case 0:
            this.a(1);
            return;
         case 1:
            this.a(2);
            return;
         case 2:
            this.a(4);
            return;
         case 3:
            this.a(8);
            return;
         case 4:
            this.a(4);
            return;
         case 5:
            this.a(8);
            return;
         case 6:
            var2 = this.b.get();
            var1 = var2;
            if (var2 < 0) {
               var1 = var2 + 256;
            }

            this.a(var1);
            return;
         case 7:
            this.a(this.b.getInt());
            return;
         case 8:
            var3 = this.a(0, 0, true);

            for (int var7 = var2; var7 < var3 * 2; var7++) {
               this.b();
            }

            return;
         case 9:
            var2 = this.a(0, 0, true);

            for (int var6 = var3; var6 < var2; var6++) {
               this.b();
            }

            return;
         case 10:
            this.a();
            return;
         case 11:
         case 12:
            return;
         case 13:
            k.a var4 = new k.a();
            this.a(var4);
            if (var4.a == 0) {
               this.a(this.a(0, 0, true));
               return;
            }

            StringBuilder var5 = new StringBuilder("skipField with invalid type, type value: ");
            var5.append(var1);
            var5.append(", ");
            var5.append(var4.a);
            throw new h(var5.toString());
         default:
            throw new h("invalid type.");
      }
   }

   private void a(int var1) {
      ByteBuffer var2 = this.b;
      ((Buffer)var2).position(var2.position() + var1);
   }

   private void a(k.a var1) {
      a(var1, this.b);
   }

   private <T> T[] a(T[] var1, int var2, boolean var3) {
      if (var1 != null && var1.length != 0) {
         return (T[])this.b(var1[0], var2, var3);
      } else {
         throw new h("unable to get type of key and value.");
      }
   }

   private void b() {
      k.a var1 = new k.a();
      this.a(var1);
      this.a(var1.a);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean b(int var1) {
      k.a var3;
      try {
         var3 = new k.a();
      } catch (BufferUnderflowException | h var6) {
         boolean var10001 = false;
         return false;
      }

      while (true) {
         int var2;
         label39:
         try {
            var2 = a(var3, this.b.duplicate());
            if (var1 > var3.b && var3.a != 11) {
               break label39;
            }
            break;
         } catch (BufferUnderflowException | h var7) {
            boolean var9 = false;
            return false;
         }

         try {
            this.a(var2);
            this.a(var3.a);
         } catch (BufferUnderflowException | h var5) {
            boolean var11 = false;
            return false;
         }
      }

      int var8;
      try {
         var8 = var3.b;
      } catch (BufferUnderflowException | h var4) {
         boolean var10 = false;
         return false;
      }

      return var1 == var8;
   }

   private <T> T[] b(T var1, int var2, boolean var3) {
      if (!this.b(var2)) {
         if (!var3) {
            return null;
         } else {
            throw new h("require field not exist.");
         }
      } else {
         k.a var5 = new k.a();
         this.a(var5);
         if (var5.a != 9) {
            throw new h("type mismatch.");
         } else {
            int var4 = this.a(0, 0, true);
            if (var4 < 0) {
               throw new h("size invalid: ".concat(String.valueOf(var4)));
            } else {
               Object[] var7 = (Object[])Array.newInstance(var1.getClass(), var4);

               for (int var6 = 0; var6 < var4; var6++) {
                  var7[var6] = this.a(var1, 0, true);
               }

               return (T[])var7;
            }
         }
      }
   }

   private boolean[] d(int var1, boolean var2) {
      boolean[] var7;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 9) {
            throw new h("type mismatch.");
         }

         int var3 = this.a(0, 0, true);
         if (var3 < 0) {
            throw new h("size invalid: ".concat(String.valueOf(var3)));
         }

         boolean[] var5 = new boolean[var3];
         var1 = 0;

         while (true) {
            var7 = var5;
            if (var1 >= var3) {
               break;
            }

            var5[var1] = this.a(0, true);
            var1++;
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var7 = null;
      }

      return var7;
   }

   private short[] e(int var1, boolean var2) {
      short[] var7;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 9) {
            throw new h("type mismatch.");
         }

         int var3 = this.a(0, 0, true);
         if (var3 < 0) {
            throw new h("size invalid: ".concat(String.valueOf(var3)));
         }

         short[] var5 = new short[var3];
         var1 = 0;

         while (true) {
            var7 = var5;
            if (var1 >= var3) {
               break;
            }

            var5[var1] = this.a(var5[0], 0, true);
            var1++;
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var7 = null;
      }

      return var7;
   }

   private int[] f(int var1, boolean var2) {
      int[] var7;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 9) {
            throw new h("type mismatch.");
         }

         int var3 = this.a(0, 0, true);
         if (var3 < 0) {
            throw new h("size invalid: ".concat(String.valueOf(var3)));
         }

         int[] var5 = new int[var3];
         var1 = 0;

         while (true) {
            var7 = var5;
            if (var1 >= var3) {
               break;
            }

            var5[var1] = this.a(var5[0], 0, true);
            var1++;
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var7 = null;
      }

      return var7;
   }

   private long[] g(int var1, boolean var2) {
      long[] var7;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 9) {
            throw new h("type mismatch.");
         }

         int var3 = this.a(0, 0, true);
         if (var3 < 0) {
            throw new h("size invalid: ".concat(String.valueOf(var3)));
         }

         long[] var5 = new long[var3];
         var1 = 0;

         while (true) {
            var7 = var5;
            if (var1 >= var3) {
               break;
            }

            var5[var1] = this.a(var5[0], 0, true);
            var1++;
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var7 = null;
      }

      return var7;
   }

   private float[] h(int var1, boolean var2) {
      float[] var7;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 9) {
            throw new h("type mismatch.");
         }

         int var3 = this.a(0, 0, true);
         if (var3 < 0) {
            throw new h("size invalid: ".concat(String.valueOf(var3)));
         }

         float[] var5 = new float[var3];
         var1 = 0;

         while (true) {
            var7 = var5;
            if (var1 >= var3) {
               break;
            }

            var5[var1] = this.a(var5[0], 0, true);
            var1++;
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var7 = null;
      }

      return var7;
   }

   private double[] i(int var1, boolean var2) {
      double[] var7;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 9) {
            throw new h("type mismatch.");
         }

         int var3 = this.a(0, 0, true);
         if (var3 < 0) {
            throw new h("size invalid: ".concat(String.valueOf(var3)));
         }

         double[] var5 = new double[var3];
         var1 = 0;

         while (true) {
            var7 = var5;
            if (var1 >= var3) {
               break;
            }

            var5[var1] = this.a(var5[0], 0, true);
            var1++;
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var7 = null;
      }

      return var7;
   }

   public final byte a(byte var1, int var2, boolean var3) {
      if (this.b(var2)) {
         k.a var4 = new k.a();
         this.a(var4);
         byte var5 = var4.a;
         if (var5 != 0) {
            if (var5 != 12) {
               throw new h("type mismatch.");
            }

            var1 = 0;
         } else {
            var1 = this.b.get();
         }
      } else if (var3) {
         throw new h("require field not exist.");
      }

      return var1;
   }

   public final int a(int var1, int var2, boolean var3) {
      if (this.b(var2)) {
         k.a var4 = new k.a();
         this.a(var4);
         byte var5 = var4.a;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 != 12) {
                     throw new h("type mismatch.");
                  }

                  var1 = 0;
               } else {
                  var1 = this.b.getInt();
               }
            } else {
               var1 = this.b.getShort();
            }
         } else {
            var1 = this.b.get();
         }
      } else if (var3) {
         throw new h("require field not exist.");
      }

      return var1;
   }

   public final int a(String var1) {
      this.a = var1;
      return 0;
   }

   public final long a(long var1, int var3, boolean var4) {
      if (this.b(var3)) {
         k.a var5 = new k.a();
         this.a(var5);
         int var6 = var5.a;
         if (var6 != 0) {
            if (var6 != 1) {
               if (var6 != 2) {
                  if (var6 != 3) {
                     if (var6 != 12) {
                        throw new h("type mismatch.");
                     }

                     var1 = 0L;
                  } else {
                     var1 = this.b.getLong();
                  }

                  return var1;
               }

               var6 = this.b.getInt();
            } else {
               var6 = this.b.getShort();
            }
         } else {
            var6 = this.b.get();
         }

         var1 = (long)var6;
      } else if (var4) {
         throw new h("require field not exist.");
      }

      return var1;
   }

   public final m a(m var1, int var2, boolean var3) {
      if (this.b(var2)) {
         try {
            var1 = (m)var1.getClass().newInstance();
         } catch (Exception var5) {
            throw new h(var5.getMessage());
         }

         k.a var4 = new k.a();
         this.a(var4);
         if (var4.a != 10) {
            throw new h("type mismatch.");
         }

         var1.a(this);
         this.a();
      } else {
         if (var3) {
            throw new h("require field not exist.");
         }

         var1 = null;
      }

      return var1;
   }

   public final <T> Object a(T var1, int var2, boolean var3) {
      if (var1 instanceof Byte) {
         return this.a((byte)0, var2, var3);
      } else if (var1 instanceof Boolean) {
         return this.a(var2, var3);
      } else if (var1 instanceof Short) {
         return this.a((short)0, var2, var3);
      } else if (var1 instanceof Integer) {
         return this.a(0, var2, var3);
      } else if (var1 instanceof Long) {
         return this.a(0L, var2, var3);
      } else if (var1 instanceof Float) {
         return this.a(0.0F, var2, var3);
      } else if (var1 instanceof Double) {
         return this.a(0.0, var2, var3);
      } else if (var1 instanceof String) {
         return String.valueOf(this.b(var2, var3));
      } else if (var1 instanceof Map) {
         return this.a((Map)var1, var2, var3);
      } else if (var1 instanceof List) {
         return this.a((List<T>)var1, var2, var3);
      } else if (var1 instanceof m) {
         return this.a((m)var1, var2, var3);
      } else if (var1.getClass().isArray()) {
         if (var1 instanceof byte[] || var1 instanceof Byte[]) {
            return this.c(var2, var3);
         } else if (var1 instanceof boolean[]) {
            return this.d(var2, var3);
         } else if (var1 instanceof short[]) {
            return this.e(var2, var3);
         } else if (var1 instanceof int[]) {
            return this.f(var2, var3);
         } else if (var1 instanceof long[]) {
            return this.g(var2, var3);
         } else if (var1 instanceof float[]) {
            return this.h(var2, var3);
         } else {
            return var1 instanceof double[] ? this.i(var2, var3) : this.a((T[])((Object[])var1), var2, var3);
         }
      } else {
         throw new h("read object error: unsupport type.");
      }
   }

   public final <K, V> HashMap<K, V> a(Map<K, V> var1, int var2, boolean var3) {
      return (HashMap<K, V>)this.<K, V>a(new HashMap<>(), var1, var2, var3);
   }

   public final short a(short var1, int var2, boolean var3) {
      if (this.b(var2)) {
         k.a var4 = new k.a();
         this.a(var4);
         byte var5 = var4.a;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 != 12) {
                  throw new h("type mismatch.");
               }

               var1 = 0;
            } else {
               var1 = this.b.getShort();
            }
         } else {
            var1 = (short)this.b.get();
         }
      } else if (var3) {
         throw new h("require field not exist.");
      }

      return var1;
   }

   public final void a(byte[] var1) {
      ByteBuffer var2 = this.b;
      if (var2 != null) {
         ((Buffer)var2).clear();
      }

      this.b = ByteBuffer.wrap(var1);
   }

   public final boolean a(int var1, boolean var2) {
      return this.a((byte)0, var1, var2) != 0;
   }

   public final String b(int var1, boolean var2) {
      String var11;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         int var8 = var4.a;
         if (var8 != 6) {
            if (var8 != 7) {
               throw new h("type mismatch.");
            }

            var8 = this.b.getInt();
            if (var8 > 104857600 || var8 < 0) {
               throw new h("String too long: ".concat(String.valueOf(var8)));
            }

            byte[] var5 = new byte[var8];
            this.b.get(var5);

            try {
               var11 = new String(var5, this.a);
            } catch (UnsupportedEncodingException var7) {
               var11 = new String(var5);
            }
         } else {
            byte var3 = this.b.get();
            var8 = var3;
            if (var3 < 0) {
               var8 = var3 + 256;
            }

            byte[] var12 = new byte[var8];
            this.b.get(var12);

            try {
               var11 = new String(var12, this.a);
            } catch (UnsupportedEncodingException var6) {
               var11 = new String(var12);
            }
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var11 = null;
      }

      return var11;
   }

   public final byte[] c(int var1, boolean var2) {
      byte[] var10;
      if (this.b(var1)) {
         k.a var4 = new k.a();
         this.a(var4);
         int var3 = var4.a;
         if (var3 != 9) {
            if (var3 != 13) {
               throw new h("type mismatch.");
            }

            k.a var5 = new k.a();
            this.a(var5);
            if (var5.a != 0) {
               StringBuilder var11 = new StringBuilder("type mismatch, tag: ");
               var11.append(var1);
               var11.append(", type: ");
               var11.append(var4.a);
               var11.append(", ");
               var11.append(var5.a);
               throw new h(var11.toString());
            }

            var3 = this.a(0, 0, true);
            if (var3 < 0) {
               StringBuilder var6 = new StringBuilder("invalid size, tag: ");
               var6.append(var1);
               var6.append(", type: ");
               var6.append(var4.a);
               var6.append(", ");
               var6.append(var5.a);
               var6.append(", size: ");
               var6.append(var3);
               throw new h(var6.toString());
            }

            var10 = new byte[var3];
            this.b.get(var10);
         } else {
            var3 = this.a(0, 0, true);
            if (var3 < 0) {
               throw new h("size invalid: ".concat(String.valueOf(var3)));
            }

            var10 = new byte[var3];

            for (int var7 = 0; var7 < var3; var7++) {
               var10[var7] = this.a(var10[0], 0, true);
            }
         }
      } else {
         if (var2) {
            throw new h("require field not exist.");
         }

         var10 = null;
      }

      return var10;
   }

   public static final class a {
      public byte a;
      public int b;
   }
}
