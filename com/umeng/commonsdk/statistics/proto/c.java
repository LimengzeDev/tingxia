package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.at;
import com.umeng.analytics.pro.az;
import com.umeng.analytics.pro.ba;
import com.umeng.analytics.pro.bf;
import com.umeng.analytics.pro.bg;
import com.umeng.analytics.pro.bh;
import com.umeng.analytics.pro.bi;
import com.umeng.analytics.pro.bk;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.bn;
import com.umeng.analytics.pro.bo;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class c implements at<com.umeng.commonsdk.statistics.proto.c, com.umeng.commonsdk.statistics.proto.c.e>, Serializable, Cloneable {
   public static final Map<com.umeng.commonsdk.statistics.proto.c.e, bf> d;
   private static final long e = -5764118265293965743L;
   private static final bx f = new bx("IdTracking");
   private static final bn g = new bn("snapshots", (byte)13, (short)1);
   private static final bn h = new bn("journals", (byte)15, (short)2);
   private static final bn i = new bn("checksum", (byte)11, (short)3);
   private static final Map<Class<? extends ca>, cb> j;
   public Map<String, com.umeng.commonsdk.statistics.proto.b> a;
   public List<com.umeng.commonsdk.statistics.proto.a> b;
   public String c;
   private com.umeng.commonsdk.statistics.proto.c.e[] k = new com.umeng.commonsdk.statistics.proto.c.e[]{
      com.umeng.commonsdk.statistics.proto.c.e.b, com.umeng.commonsdk.statistics.proto.c.e.c
   };

   static {
      HashMap var0 = new HashMap();
      j = var0;
      var0.put(cc.class, new com.umeng.commonsdk.statistics.proto.c.b());
      var0.put(cd.class, new com.umeng.commonsdk.statistics.proto.c.d());
      EnumMap var1 = new EnumMap<>(com.umeng.commonsdk.statistics.proto.c.e.class);
      var1.put(
         com.umeng.commonsdk.statistics.proto.c.e.a,
         new bf("snapshots", (byte)1, new bi((byte)13, new bg((byte)11), new bk((byte)12, com.umeng.commonsdk.statistics.proto.b.class)))
      );
      var1.put(
         com.umeng.commonsdk.statistics.proto.c.e.b,
         new bf("journals", (byte)2, new bh((byte)15, new bk((byte)12, com.umeng.commonsdk.statistics.proto.a.class)))
      );
      var1.put(com.umeng.commonsdk.statistics.proto.c.e.c, new bf("checksum", (byte)2, new bg((byte)11)));
      Map var2 = Collections.unmodifiableMap(var1);
      d = var2;
      bf.a(com.umeng.commonsdk.statistics.proto.c.class, var2);
   }

   public c() {
   }

   public c(com.umeng.commonsdk.statistics.proto.c var1) {
      if (var1.e()) {
         HashMap var2 = new HashMap();

         for (Entry var4 : var1.a.entrySet()) {
            var2.put((String)var4.getKey(), new com.umeng.commonsdk.statistics.proto.b((com.umeng.commonsdk.statistics.proto.b)var4.getValue()));
         }

         this.a = var2;
      }

      if (var1.j()) {
         ArrayList var6 = new ArrayList();
         Iterator var5 = var1.b.iterator();

         while (var5.hasNext()) {
            var6.add(new com.umeng.commonsdk.statistics.proto.a((com.umeng.commonsdk.statistics.proto.a)var5.next()));
         }

         this.b = var6;
      }

      if (var1.m()) {
         this.c = var1.c;
      }
   }

   public c(Map<String, com.umeng.commonsdk.statistics.proto.b> var1) {
      this();
      this.a = var1;
   }

   private void a(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      try {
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

   public com.umeng.commonsdk.statistics.proto.c.e a(int var1) {
      return com.umeng.commonsdk.statistics.proto.c.e.a(var1);
   }

   public com.umeng.commonsdk.statistics.proto.c a() {
      return new com.umeng.commonsdk.statistics.proto.c(this);
   }

   public com.umeng.commonsdk.statistics.proto.c a(String var1) {
      this.c = var1;
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.c a(List<com.umeng.commonsdk.statistics.proto.a> var1) {
      this.b = var1;
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.c a(Map<String, com.umeng.commonsdk.statistics.proto.b> var1) {
      this.a = var1;
      return this;
   }

   public void a(com.umeng.commonsdk.statistics.proto.a var1) {
      if (this.b == null) {
         this.b = new ArrayList<>();
      }

      this.b.add(var1);
   }

   public void a(String var1, com.umeng.commonsdk.statistics.proto.b var2) {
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

   public void b(boolean var1) {
      if (!var1) {
         this.b = null;
      }
   }

   public Map<String, com.umeng.commonsdk.statistics.proto.b> c() {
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
      this.b = null;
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
      List var2 = this.b;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.size();
      }

      return var1;
   }

   public Iterator<com.umeng.commonsdk.statistics.proto.a> g() {
      List var1 = this.b;
      Iterator var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.iterator();
      }

      return var2;
   }

   public List<com.umeng.commonsdk.statistics.proto.a> h() {
      return this.b;
   }

   public void i() {
      this.b = null;
   }

   public boolean j() {
      boolean var1;
      if (this.b != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String k() {
      return this.c;
   }

   public void l() {
      this.c = null;
   }

   public boolean m() {
      boolean var1;
      if (this.c != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void n() throws az {
      if (this.a == null) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Required field 'snapshots' was not present! Struct: ");
         var1.append(this.toString());
         throw new bt(var1.toString());
      }
   }

   @Override
   public void read(bs var1) throws az {
      j.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.c>>b().b(var1, this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("IdTracking(");
      var1.append("snapshots:");
      Map var2 = this.a;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      if (this.j()) {
         var1.append(", ");
         var1.append("journals:");
         List var3 = this.b;
         if (var3 == null) {
            var1.append("null");
         } else {
            var1.append(var3);
         }
      }

      if (this.m()) {
         var1.append(", ");
         var1.append("checksum:");
         String var4 = this.c;
         if (var4 == null) {
            var1.append("null");
         } else {
            var1.append(var4);
         }
      }

      var1.append(")");
      return var1.toString();
   }

   @Override
   public void write(bs var1) throws az {
      j.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.c>>b().a(var1, this);
   }

   private static class a extends cc<com.umeng.commonsdk.statistics.proto.c> {
      private a() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.c var2) throws az {
         var1.j();

         while (true) {
            bn var6 = var1.l();
            if (var6.b == 0) {
               var1.k();
               var2.n();
               return;
            }

            short var5 = var6.c;
            int var3 = 0;
            byte var4 = 0;
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 != 3) {
                     bv.a(var1, var6.b);
                  } else if (var6.b == 11) {
                     var2.c = var1.z();
                     var2.c(true);
                  } else {
                     bv.a(var1, var6.b);
                  }
               } else if (var6.b != 15) {
                  bv.a(var1, var6.b);
               } else {
                  bo var12 = var1.p();
                  var2.b = new ArrayList<>(var12.b);

                  for (int var9 = var4; var9 < var12.b; var9++) {
                     com.umeng.commonsdk.statistics.proto.a var11 = new com.umeng.commonsdk.statistics.proto.a();
                     var11.read(var1);
                     var2.b.add(var11);
                  }

                  var1.q();
                  var2.b(true);
               }
            } else if (var6.b != 13) {
               bv.a(var1, var6.b);
            } else {
               bp var10 = var1.n();

               for (var2.a = new HashMap<>(var10.c * 2); var3 < var10.c; var3++) {
                  String var7 = var1.z();
                  com.umeng.commonsdk.statistics.proto.b var8 = new com.umeng.commonsdk.statistics.proto.b();
                  var8.read(var1);
                  var2.a.put(var7, var8);
               }

               var1.o();
               var2.a(true);
            }

            var1.m();
         }
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.c var2) throws az {
         var2.n();
         var1.a(com.umeng.commonsdk.statistics.proto.c.f);
         if (var2.a != null) {
            var1.a(com.umeng.commonsdk.statistics.proto.c.g);
            var1.a(new bp((byte)11, (byte)12, var2.a.size()));

            for (Entry var4 : var2.a.entrySet()) {
               var1.a((String)var4.getKey());
               ((com.umeng.commonsdk.statistics.proto.b)var4.getValue()).write(var1);
            }

            var1.e();
            var1.c();
         }

         if (var2.b != null && var2.j()) {
            var1.a(com.umeng.commonsdk.statistics.proto.c.h);
            var1.a(new bo((byte)12, var2.b.size()));
            Iterator var5 = var2.b.iterator();

            while (var5.hasNext()) {
               ((com.umeng.commonsdk.statistics.proto.a)var5.next()).write(var1);
            }

            var1.f();
            var1.c();
         }

         if (var2.c != null && var2.m()) {
            var1.a(com.umeng.commonsdk.statistics.proto.c.i);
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

      public com.umeng.commonsdk.statistics.proto.c.a a() {
         return new com.umeng.commonsdk.statistics.proto.c.a();
      }
   }

   private static class c extends cd<com.umeng.commonsdk.statistics.proto.c> {
      private c() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.c var2) throws az {
         by var5 = (by)var1;
         var5.a(var2.a.size());

         for (Entry var4 : var2.a.entrySet()) {
            var5.a((String)var4.getKey());
            ((com.umeng.commonsdk.statistics.proto.b)var4.getValue()).write(var5);
         }

         BitSet var6 = new BitSet();
         if (var2.j()) {
            var6.set(0);
         }

         if (var2.m()) {
            var6.set(1);
         }

         var5.a(var6, 2);
         if (var2.j()) {
            var5.a(var2.b.size());
            Iterator var7 = var2.b.iterator();

            while (var7.hasNext()) {
               ((com.umeng.commonsdk.statistics.proto.a)var7.next()).write(var5);
            }
         }

         if (var2.m()) {
            var5.a(var2.c);
         }
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.c var2) throws az {
         by var8 = (by)var1;
         bp var7 = new bp((byte)11, (byte)12, var8.w());
         var2.a = new HashMap<>(var7.c * 2);
         byte var4 = 0;

         for (int var3 = 0; var3 < var7.c; var3++) {
            String var5 = var8.z();
            com.umeng.commonsdk.statistics.proto.b var6 = new com.umeng.commonsdk.statistics.proto.b();
            var6.read(var8);
            var2.a.put(var5, var6);
         }

         var2.a(true);
         BitSet var12 = var8.b(2);
         if (var12.get(0)) {
            bo var10 = new bo((byte)12, var8.w());
            var2.b = new ArrayList<>(var10.b);

            for (int var9 = var4; var9 < var10.b; var9++) {
               com.umeng.commonsdk.statistics.proto.a var11 = new com.umeng.commonsdk.statistics.proto.a();
               var11.read(var8);
               var2.b.add(var11);
            }

            var2.b(true);
         }

         if (var12.get(1)) {
            var2.c = var8.z();
            var2.c(true);
         }
      }
   }

   private static class d implements cb {
      private d() {
      }

      public com.umeng.commonsdk.statistics.proto.c.c a() {
         return new com.umeng.commonsdk.statistics.proto.c.c();
      }
   }

   public static enum e implements ba {
      a,
      b,
      c;

      private static final Map<String, com.umeng.commonsdk.statistics.proto.c.e> d = new HashMap<>();
      private static final com.umeng.commonsdk.statistics.proto.c.e[] g;
      private final short e;
      private final String f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.statistics.proto.c.e var1 = new com.umeng.commonsdk.statistics.proto.c.e((short)1, "snapshots");
         a = var1;
         com.umeng.commonsdk.statistics.proto.c.e var2 = new com.umeng.commonsdk.statistics.proto.c.e((short)2, "journals");
         b = var2;
         com.umeng.commonsdk.statistics.proto.c.e var0 = new com.umeng.commonsdk.statistics.proto.c.e((short)3, "checksum");
         c = var0;
         g = new com.umeng.commonsdk.statistics.proto.c.e[]{var1, var2, var0};

         for (com.umeng.commonsdk.statistics.proto.c.e var4 : EnumSet.allOf(com.umeng.commonsdk.statistics.proto.c.e.class)) {
            d.put(var4.b(), var4);
         }
      }

      private e(short var3, String var4) {
         this.e = var3;
         this.f = var4;
      }

      public static com.umeng.commonsdk.statistics.proto.c.e a(int var0) {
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

      public static com.umeng.commonsdk.statistics.proto.c.e a(String var0) {
         return d.get(var0);
      }

      public static com.umeng.commonsdk.statistics.proto.c.e b(int var0) {
         com.umeng.commonsdk.statistics.proto.c.e var1 = a(var0);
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
