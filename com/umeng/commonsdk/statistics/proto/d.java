package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.aq;
import com.umeng.analytics.pro.at;
import com.umeng.analytics.pro.az;
import com.umeng.analytics.pro.ba;
import com.umeng.analytics.pro.bf;
import com.umeng.analytics.pro.bg;
import com.umeng.analytics.pro.bi;
import com.umeng.analytics.pro.bk;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bp;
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
import java.util.Map.Entry;

public class d implements at<com.umeng.commonsdk.statistics.proto.d, com.umeng.commonsdk.statistics.proto.d.e>, Serializable, Cloneable {
   public static final Map<com.umeng.commonsdk.statistics.proto.d.e, bf> d;
   private static final long e = 2846460275012375038L;
   private static final bx f = new bx("Imprint");
   private static final bn g = new bn("property", (byte)13, (short)1);
   private static final bn h = new bn("version", (byte)8, (short)2);
   private static final bn i = new bn("checksum", (byte)11, (short)3);
   private static final Map<Class<? extends ca>, cb> j;
   private static final int k = 0;
   public Map<String, com.umeng.commonsdk.statistics.proto.e> a;
   public int b;
   public String c;
   private byte l = 0;

   static {
      HashMap var0 = new HashMap();
      j = var0;
      var0.put(cc.class, new com.umeng.commonsdk.statistics.proto.d.b());
      var0.put(cd.class, new com.umeng.commonsdk.statistics.proto.d.d());
      EnumMap var1 = new EnumMap<>(com.umeng.commonsdk.statistics.proto.d.e.class);
      var1.put(
         com.umeng.commonsdk.statistics.proto.d.e.a,
         new bf("property", (byte)1, new bi((byte)13, new bg((byte)11), new bk((byte)12, com.umeng.commonsdk.statistics.proto.e.class)))
      );
      var1.put(com.umeng.commonsdk.statistics.proto.d.e.b, new bf("version", (byte)1, new bg((byte)8)));
      var1.put(com.umeng.commonsdk.statistics.proto.d.e.c, new bf("checksum", (byte)1, new bg((byte)11)));
      Map var2 = Collections.unmodifiableMap(var1);
      d = var2;
      bf.a(com.umeng.commonsdk.statistics.proto.d.class, var2);
   }

   public d() {
   }

   public d(com.umeng.commonsdk.statistics.proto.d var1) {
      this.l = var1.l;
      if (var1.e()) {
         HashMap var4 = new HashMap();

         for (Entry var2 : var1.a.entrySet()) {
            var4.put((String)var2.getKey(), new com.umeng.commonsdk.statistics.proto.e((com.umeng.commonsdk.statistics.proto.e)var2.getValue()));
         }

         this.a = var4;
      }

      this.b = var1.b;
      if (var1.k()) {
         this.c = var1.c;
      }
   }

   public d(Map<String, com.umeng.commonsdk.statistics.proto.e> var1, int var2, String var3) {
      this();
      this.a = var1;
      this.b = var2;
      this.b(true);
      this.c = var3;
   }

   private void a(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      try {
         this.l = 0;
         ce var2 = new ce(var1);
         bm var3 = new bm(var2);
         this.read(var3);
      } catch (az var4) {
         throw new IOException(var4.getMessage());
      }
   }

   private void a(ObjectOutputStream var1) throws IOException {
      try {
         ce var2 = new ce(var1);
         bm var3 = new bm(var2);
         this.write(var3);
      } catch (az var4) {
         throw new IOException(var4.getMessage());
      }
   }

   public com.umeng.commonsdk.statistics.proto.d a() {
      return new com.umeng.commonsdk.statistics.proto.d(this);
   }

   public com.umeng.commonsdk.statistics.proto.d a(int var1) {
      this.b = var1;
      this.b(true);
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.d a(String var1) {
      this.c = var1;
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.d a(Map<String, com.umeng.commonsdk.statistics.proto.e> var1) {
      this.a = var1;
      return this;
   }

   public void a(String var1, com.umeng.commonsdk.statistics.proto.e var2) {
      if (this.a == null) {
         this.a = new HashMap<>();
      }

      this.a.put(var1, var2);
   }

   public void a(boolean var1) {
      if (!var1) {
         this.a = null;
      }
   }

   public int b() {
      Map var2 = this.a;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.size();
      }

      return var1;
   }

   public com.umeng.commonsdk.statistics.proto.d.e b(int var1) {
      return com.umeng.commonsdk.statistics.proto.d.e.a(var1);
   }

   public void b(boolean var1) {
      this.l = aq.a(this.l, 0, var1);
   }

   public Map<String, com.umeng.commonsdk.statistics.proto.e> c() {
      return this.a;
   }

   public void c(boolean var1) {
      if (!var1) {
         this.c = null;
      }
   }

   @Override
   public void clear() {
      this.a = null;
      this.b(false);
      this.b = 0;
      this.c = null;
   }

   public void d() {
      this.a = null;
   }

   public boolean e() {
      boolean var1;
      if (this.a != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int f() {
      return this.b;
   }

   public void g() {
      this.l = aq.b(this.l, 0);
   }

   public boolean h() {
      return aq.a(this.l, 0);
   }

   public String i() {
      return this.c;
   }

   public void j() {
      this.c = null;
   }

   public boolean k() {
      boolean var1;
      if (this.c != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void l() throws az {
      if (this.a != null) {
         if (this.c == null) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Required field 'checksum' was not present! Struct: ");
            var2.append(this.toString());
            throw new bt(var2.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Required field 'property' was not present! Struct: ");
         var1.append(this.toString());
         throw new bt(var1.toString());
      }
   }

   @Override
   public void read(bs var1) throws az {
      j.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.d>>b().b(var1, this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("Imprint(");
      var1.append("property:");
      Map var2 = this.a;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      var1.append(", ");
      var1.append("version:");
      var1.append(this.b);
      var1.append(", ");
      var1.append("checksum:");
      String var3 = this.c;
      if (var3 == null) {
         var1.append("null");
      } else {
         var1.append(var3);
      }

      var1.append(")");
      return var1.toString();
   }

   @Override
   public void write(bs var1) throws az {
      j.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.d>>b().a(var1, this);
   }

   private static class a extends cc<com.umeng.commonsdk.statistics.proto.d> {
      private a() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.d var2) throws az {
         var1.j();

         while (true) {
            bn var4 = var1.l();
            if (var4.b == 0) {
               var1.k();
               if (var2.h()) {
                  var2.l();
                  return;
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("Required field 'version' was not found in serialized data! Struct: ");
               var7.append(this.toString());
               throw new bt(var7.toString());
            }

            short var3 = var4.c;
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     bv.a(var1, var4.b);
                  } else if (var4.b == 11) {
                     var2.c = var1.z();
                     var2.c(true);
                  } else {
                     bv.a(var1, var4.b);
                  }
               } else if (var4.b == 8) {
                  var2.b = var1.w();
                  var2.b(true);
               } else {
                  bv.a(var1, var4.b);
               }
            } else if (var4.b != 13) {
               bv.a(var1, var4.b);
            } else {
               bp var5 = var1.n();
               var2.a = new HashMap<>(var5.c * 2);

               for (int var8 = 0; var8 < var5.c; var8++) {
                  String var6 = var1.z();
                  com.umeng.commonsdk.statistics.proto.e var9 = new com.umeng.commonsdk.statistics.proto.e();
                  var9.read(var1);
                  var2.a.put(var6, var9);
               }

               var1.o();
               var2.a(true);
            }

            var1.m();
         }
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.d var2) throws az {
         var2.l();
         var1.a(com.umeng.commonsdk.statistics.proto.d.f);
         if (var2.a != null) {
            var1.a(com.umeng.commonsdk.statistics.proto.d.g);
            var1.a(new bp((byte)11, (byte)12, var2.a.size()));

            for (Entry var4 : var2.a.entrySet()) {
               var1.a((String)var4.getKey());
               ((com.umeng.commonsdk.statistics.proto.e)var4.getValue()).write(var1);
            }

            var1.e();
            var1.c();
         }

         var1.a(com.umeng.commonsdk.statistics.proto.d.h);
         var1.a(var2.b);
         var1.c();
         if (var2.c != null) {
            var1.a(com.umeng.commonsdk.statistics.proto.d.i);
            var1.a(var2.c);
            var1.c();
         }

         var1.d();
         var1.b();
      }
   }

   private static class b implements cb {
      private b() {
      }

      public com.umeng.commonsdk.statistics.proto.d.a a() {
         return new com.umeng.commonsdk.statistics.proto.d.a();
      }
   }

   private static class c extends cd<com.umeng.commonsdk.statistics.proto.d> {
      private c() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.d var2) throws az {
         by var5 = (by)var1;
         var5.a(var2.a.size());

         for (Entry var3 : var2.a.entrySet()) {
            var5.a((String)var3.getKey());
            ((com.umeng.commonsdk.statistics.proto.e)var3.getValue()).write(var5);
         }

         var5.a(var2.b);
         var5.a(var2.c);
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.d var2) throws az {
         by var5 = (by)var1;
         bp var7 = new bp((byte)11, (byte)12, var5.w());
         var2.a = new HashMap<>(var7.c * 2);

         for (int var3 = 0; var3 < var7.c; var3++) {
            String var6 = var5.z();
            com.umeng.commonsdk.statistics.proto.e var4 = new com.umeng.commonsdk.statistics.proto.e();
            var4.read(var5);
            var2.a.put(var6, var4);
         }

         var2.a(true);
         var2.b = var5.w();
         var2.b(true);
         var2.c = var5.z();
         var2.c(true);
      }
   }

   private static class d implements cb {
      private d() {
      }

      public com.umeng.commonsdk.statistics.proto.d.c a() {
         return new com.umeng.commonsdk.statistics.proto.d.c();
      }
   }

   public static enum e implements ba {
      a,
      b,
      c;

      private static final Map<String, com.umeng.commonsdk.statistics.proto.d.e> d = new HashMap<>();
      private static final com.umeng.commonsdk.statistics.proto.d.e[] g;
      private final short e;
      private final String f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.statistics.proto.d.e var1 = new com.umeng.commonsdk.statistics.proto.d.e((short)1, "property");
         a = var1;
         com.umeng.commonsdk.statistics.proto.d.e var0 = new com.umeng.commonsdk.statistics.proto.d.e((short)2, "version");
         b = var0;
         com.umeng.commonsdk.statistics.proto.d.e var2 = new com.umeng.commonsdk.statistics.proto.d.e((short)3, "checksum");
         c = var2;
         g = new com.umeng.commonsdk.statistics.proto.d.e[]{var1, var0, var2};

         for (com.umeng.commonsdk.statistics.proto.d.e var4 : EnumSet.allOf(com.umeng.commonsdk.statistics.proto.d.e.class)) {
            d.put(var4.b(), var4);
         }
      }

      private e(short var3, String var4) {
         this.e = var3;
         this.f = var4;
      }

      public static com.umeng.commonsdk.statistics.proto.d.e a(int var0) {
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

      public static com.umeng.commonsdk.statistics.proto.d.e a(String var0) {
         return d.get(var0);
      }

      public static com.umeng.commonsdk.statistics.proto.d.e b(int var0) {
         com.umeng.commonsdk.statistics.proto.d.e var1 = a(var0);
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
