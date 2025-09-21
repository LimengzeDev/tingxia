package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.aq;
import com.umeng.analytics.pro.at;
import com.umeng.analytics.pro.az;
import com.umeng.analytics.pro.ba;
import com.umeng.analytics.pro.bf;
import com.umeng.analytics.pro.bg;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bs;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.by;
import com.umeng.analytics.pro.ca;
import com.umeng.analytics.pro.cb;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.ce;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public class b implements at<com.umeng.commonsdk.statistics.proto.b, com.umeng.commonsdk.statistics.proto.b.e>, Serializable, Cloneable {
   public static final Map<com.umeng.commonsdk.statistics.proto.b.e, bf> d;
   private static final long e = -6496538196005191531L;
   private static final bx f = new bx("IdSnapshot");
   private static final bn g = new bn("identity", (byte)11, (short)1);
   private static final bn h = new bn("ts", (byte)10, (short)2);
   private static final bn i = new bn("version", (byte)8, (short)3);
   private static final Map<Class<? extends ca>, cb> j;
   private static final int k = 0;
   private static final int l = 1;
   public String a;
   public long b;
   public int c;
   private byte m = 0;

   static {
      HashMap var0 = new HashMap();
      j = var0;
      var0.put(cc.class, new com.umeng.commonsdk.statistics.proto.b.b());
      var0.put(cd.class, new com.umeng.commonsdk.statistics.proto.b.d());
      EnumMap var1 = new EnumMap<>(com.umeng.commonsdk.statistics.proto.b.e.class);
      var1.put(com.umeng.commonsdk.statistics.proto.b.e.a, new bf("identity", (byte)1, new bg((byte)11)));
      var1.put(com.umeng.commonsdk.statistics.proto.b.e.b, new bf("ts", (byte)1, new bg((byte)10)));
      var1.put(com.umeng.commonsdk.statistics.proto.b.e.c, new bf("version", (byte)1, new bg((byte)8)));
      Map var2 = Collections.unmodifiableMap(var1);
      d = var2;
      bf.a(com.umeng.commonsdk.statistics.proto.b.class, var2);
   }

   public b() {
   }

   public b(com.umeng.commonsdk.statistics.proto.b var1) {
      this.m = var1.m;
      if (var1.d()) {
         this.a = var1.a;
      }

      this.b = var1.b;
      this.c = var1.c;
   }

   public b(String var1, long var2, int var4) {
      this();
      this.a = var1;
      this.b = var2;
      this.b(true);
      this.c = var4;
      this.c(true);
   }

   private void a(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      try {
         this.m = 0;
         ce var3 = new ce(var1);
         bm var2 = new bm(var3);
         this.read(var2);
      } catch (az var4) {
         throw new IOException(var4.getMessage());
      }
   }

   private void a(ObjectOutputStream var1) throws IOException {
      try {
         ce var3 = new ce(var1);
         bm var2 = new bm(var3);
         this.write(var2);
      } catch (az var4) {
         throw new IOException(var4.getMessage());
      }
   }

   public com.umeng.commonsdk.statistics.proto.b a() {
      return new com.umeng.commonsdk.statistics.proto.b(this);
   }

   public com.umeng.commonsdk.statistics.proto.b a(int var1) {
      this.c = var1;
      this.c(true);
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.b a(long var1) {
      this.b = var1;
      this.b(true);
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.b a(String var1) {
      this.a = var1;
      return this;
   }

   public void a(boolean var1) {
      if (!var1) {
         this.a = null;
      }
   }

   public com.umeng.commonsdk.statistics.proto.b.e b(int var1) {
      return com.umeng.commonsdk.statistics.proto.b.e.a(var1);
   }

   public String b() {
      return this.a;
   }

   public void b(boolean var1) {
      this.m = aq.a(this.m, 0, var1);
   }

   public void c() {
      this.a = null;
   }

   public void c(boolean var1) {
      this.m = aq.a(this.m, 1, var1);
   }

   @Override
   public void clear() {
      this.a = null;
      this.b(false);
      this.b = 0L;
      this.c(false);
      this.c = 0;
   }

   public boolean d() {
      boolean var1;
      if (this.a != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public long e() {
      return this.b;
   }

   public void f() {
      this.m = aq.b(this.m, 0);
   }

   public boolean g() {
      return aq.a(this.m, 0);
   }

   public int h() {
      return this.c;
   }

   public void i() {
      this.m = aq.b(this.m, 1);
   }

   public boolean j() {
      return aq.a(this.m, 1);
   }

   public void k() throws az {
      if (this.a == null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Required field 'identity' was not present! Struct: ");
         var1.append(this.toString());
         throw new bt(var1.toString());
      }
   }

   @Override
   public void read(bs var1) throws az {
      j.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.b>>b().b(var1, this);
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder("IdSnapshot(");
      var2.append("identity:");
      String var1 = this.a;
      if (var1 == null) {
         var2.append("null");
      } else {
         var2.append(var1);
      }

      var2.append(", ");
      var2.append("ts:");
      var2.append(this.b);
      var2.append(", ");
      var2.append("version:");
      var2.append(this.c);
      var2.append(")");
      return var2.toString();
   }

   @Override
   public void write(bs var1) throws az {
      j.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.b>>b().a(var1, this);
   }

   private static class a extends cc<com.umeng.commonsdk.statistics.proto.b> {
      private a() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.b var2) throws az {
         var1.j();

         while (true) {
            bn var4 = var1.l();
            if (var4.b == 0) {
               var1.k();
               if (var2.g()) {
                  if (var2.j()) {
                     var2.k();
                     return;
                  }

                  StringBuilder var6 = new StringBuilder();
                  var6.append("Required field 'version' was not found in serialized data! Struct: ");
                  var6.append(this.toString());
                  throw new bt(var6.toString());
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("Required field 'ts' was not found in serialized data! Struct: ");
               var5.append(this.toString());
               throw new bt(var5.toString());
            }

            short var3 = var4.c;
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     bv.a(var1, var4.b);
                  } else if (var4.b == 8) {
                     var2.c = var1.w();
                     var2.c(true);
                  } else {
                     bv.a(var1, var4.b);
                  }
               } else if (var4.b == 10) {
                  var2.b = var1.x();
                  var2.b(true);
               } else {
                  bv.a(var1, var4.b);
               }
            } else if (var4.b == 11) {
               var2.a = var1.z();
               var2.a(true);
            } else {
               bv.a(var1, var4.b);
            }

            var1.m();
         }
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.b var2) throws az {
         var2.k();
         var1.a(com.umeng.commonsdk.statistics.proto.b.f);
         if (var2.a != null) {
            var1.a(com.umeng.commonsdk.statistics.proto.b.g);
            var1.a(var2.a);
            var1.c();
         }

         var1.a(com.umeng.commonsdk.statistics.proto.b.h);
         var1.a(var2.b);
         var1.c();
         var1.a(com.umeng.commonsdk.statistics.proto.b.i);
         var1.a(var2.c);
         var1.c();
         var1.d();
         var1.b();
      }
   }

   private static class b implements cb {
      private b() {
      }

      public com.umeng.commonsdk.statistics.proto.b.a a() {
         return new com.umeng.commonsdk.statistics.proto.b.a();
      }
   }

   private static class c extends cd<com.umeng.commonsdk.statistics.proto.b> {
      private c() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.b var2) throws az {
         by var3 = (by)var1;
         var3.a(var2.a);
         var3.a(var2.b);
         var3.a(var2.c);
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.b var2) throws az {
         by var3 = (by)var1;
         var2.a = var3.z();
         var2.a(true);
         var2.b = var3.x();
         var2.b(true);
         var2.c = var3.w();
         var2.c(true);
      }
   }

   private static class d implements cb {
      private d() {
      }

      public com.umeng.commonsdk.statistics.proto.b.c a() {
         return new com.umeng.commonsdk.statistics.proto.b.c();
      }
   }

   public static enum e implements ba {
      a,
      b,
      c;

      private static final Map<String, com.umeng.commonsdk.statistics.proto.b.e> d = new HashMap<>();
      private static final com.umeng.commonsdk.statistics.proto.b.e[] g;
      private final short e;
      private final String f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.statistics.proto.b.e var2 = new com.umeng.commonsdk.statistics.proto.b.e((short)1, "identity");
         a = var2;
         com.umeng.commonsdk.statistics.proto.b.e var0 = new com.umeng.commonsdk.statistics.proto.b.e((short)2, "ts");
         b = var0;
         com.umeng.commonsdk.statistics.proto.b.e var1 = new com.umeng.commonsdk.statistics.proto.b.e((short)3, "version");
         c = var1;
         g = new com.umeng.commonsdk.statistics.proto.b.e[]{var2, var0, var1};

         for (com.umeng.commonsdk.statistics.proto.b.e var4 : EnumSet.allOf(com.umeng.commonsdk.statistics.proto.b.e.class)) {
            d.put(var4.b(), var4);
         }
      }

      private e(short var3, String var4) {
         this.e = var3;
         this.f = var4;
      }

      public static com.umeng.commonsdk.statistics.proto.b.e a(int var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               return var0 != 3 ? null : c;
            } else {
               return b;
            }
         } else {
            return a;
         }
      }

      public static com.umeng.commonsdk.statistics.proto.b.e a(String var0) {
         return d.get(var0);
      }

      public static com.umeng.commonsdk.statistics.proto.b.e b(int var0) {
         com.umeng.commonsdk.statistics.proto.b.e var1 = a(var0);
         if (var1 != null) {
            return var1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Field ");
            var2.append(var0);
            var2.append(" doesn't exist!");
            throw new IllegalArgumentException(var2.toString());
         }
      }

      @Override
      public short a() {
         return this.e;
      }

      @Override
      public String b() {
         return this.f;
      }
   }
}
