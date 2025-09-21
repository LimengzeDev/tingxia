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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public class a implements at<com.umeng.commonsdk.statistics.proto.a, com.umeng.commonsdk.statistics.proto.a.e>, Serializable, Cloneable {
   public static final Map<com.umeng.commonsdk.statistics.proto.a.e, bf> e;
   private static final long f = 9132678615281394583L;
   private static final bx g = new bx("IdJournal");
   private static final bn h = new bn("domain", (byte)11, (short)1);
   private static final bn i = new bn("old_id", (byte)11, (short)2);
   private static final bn j = new bn("new_id", (byte)11, (short)3);
   private static final bn k = new bn("ts", (byte)10, (short)4);
   private static final Map<Class<? extends ca>, cb> l;
   private static final int m = 0;
   public String a;
   public String b;
   public String c;
   public long d;
   private byte n = 0;
   private com.umeng.commonsdk.statistics.proto.a.e[] o = new com.umeng.commonsdk.statistics.proto.a.e[]{com.umeng.commonsdk.statistics.proto.a.e.b};

   static {
      HashMap var0 = new HashMap();
      l = var0;
      var0.put(cc.class, new com.umeng.commonsdk.statistics.proto.a.b());
      var0.put(cd.class, new com.umeng.commonsdk.statistics.proto.a.d());
      EnumMap var1 = new EnumMap<>(com.umeng.commonsdk.statistics.proto.a.e.class);
      var1.put(com.umeng.commonsdk.statistics.proto.a.e.a, new bf("domain", (byte)1, new bg((byte)11)));
      var1.put(com.umeng.commonsdk.statistics.proto.a.e.b, new bf("old_id", (byte)2, new bg((byte)11)));
      var1.put(com.umeng.commonsdk.statistics.proto.a.e.c, new bf("new_id", (byte)1, new bg((byte)11)));
      var1.put(com.umeng.commonsdk.statistics.proto.a.e.d, new bf("ts", (byte)1, new bg((byte)10)));
      Map var2 = Collections.unmodifiableMap(var1);
      e = var2;
      bf.a(com.umeng.commonsdk.statistics.proto.a.class, var2);
   }

   public a() {
   }

   public a(com.umeng.commonsdk.statistics.proto.a var1) {
      this.n = var1.n;
      if (var1.d()) {
         this.a = var1.a;
      }

      if (var1.g()) {
         this.b = var1.b;
      }

      if (var1.j()) {
         this.c = var1.c;
      }

      this.d = var1.d;
   }

   public a(String var1, String var2, long var3) {
      this();
      this.a = var1;
      this.c = var2;
      this.d = var3;
      this.d(true);
   }

   private void a(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      try {
         this.n = 0;
         ce var3 = new ce(var1);
         bm var2 = new bm(var3);
         this.read(var2);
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

   public com.umeng.commonsdk.statistics.proto.a.e a(int var1) {
      return com.umeng.commonsdk.statistics.proto.a.e.a(var1);
   }

   public com.umeng.commonsdk.statistics.proto.a a() {
      return new com.umeng.commonsdk.statistics.proto.a(this);
   }

   public com.umeng.commonsdk.statistics.proto.a a(long var1) {
      this.d = var1;
      this.d(true);
      return this;
   }

   public com.umeng.commonsdk.statistics.proto.a a(String var1) {
      this.a = var1;
      return this;
   }

   public void a(boolean var1) {
      if (!var1) {
         this.a = null;
      }
   }

   public com.umeng.commonsdk.statistics.proto.a b(String var1) {
      this.b = var1;
      return this;
   }

   public String b() {
      return this.a;
   }

   public void b(boolean var1) {
      if (!var1) {
         this.b = null;
      }
   }

   public com.umeng.commonsdk.statistics.proto.a c(String var1) {
      this.c = var1;
      return this;
   }

   public void c() {
      this.a = null;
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
      this.d(false);
      this.d = 0L;
   }

   public void d(boolean var1) {
      this.n = aq.a(this.n, 0, var1);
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

   public String e() {
      return this.b;
   }

   public void f() {
      this.b = null;
   }

   public boolean g() {
      boolean var1;
      if (this.b != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String h() {
      return this.c;
   }

   public void i() {
      this.c = null;
   }

   public boolean j() {
      boolean var1;
      if (this.c != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public long k() {
      return this.d;
   }

   public void l() {
      this.n = aq.b(this.n, 0);
   }

   public boolean m() {
      return aq.a(this.n, 0);
   }

   public void n() throws az {
      if (this.a != null) {
         if (this.c == null) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Required field 'new_id' was not present! Struct: ");
            var2.append(this.toString());
            throw new bt(var2.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Required field 'domain' was not present! Struct: ");
         var1.append(this.toString());
         throw new bt(var1.toString());
      }
   }

   @Override
   public void read(bs var1) throws az {
      l.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.a>>b().b(var1, this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("IdJournal(");
      var1.append("domain:");
      String var2 = this.a;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      if (this.g()) {
         var1.append(", ");
         var1.append("old_id:");
         var2 = this.b;
         if (var2 == null) {
            var1.append("null");
         } else {
            var1.append(var2);
         }
      }

      var1.append(", ");
      var1.append("new_id:");
      var2 = this.c;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      var1.append(", ");
      var1.append("ts:");
      var1.append(this.d);
      var1.append(")");
      return var1.toString();
   }

   @Override
   public void write(bs var1) throws az {
      l.get(var1.D()).<ca<com.umeng.commonsdk.statistics.proto.a>>b().a(var1, this);
   }

   private static class a extends cc<com.umeng.commonsdk.statistics.proto.a> {
      private a() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.a var2) throws az {
         var1.j();

         while (true) {
            bn var4 = var1.l();
            if (var4.b == 0) {
               var1.k();
               if (var2.m()) {
                  var2.n();
                  return;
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
                     if (var3 != 4) {
                        bv.a(var1, var4.b);
                     } else if (var4.b == 10) {
                        var2.d = var1.x();
                        var2.d(true);
                     } else {
                        bv.a(var1, var4.b);
                     }
                  } else if (var4.b == 11) {
                     var2.c = var1.z();
                     var2.c(true);
                  } else {
                     bv.a(var1, var4.b);
                  }
               } else if (var4.b == 11) {
                  var2.b = var1.z();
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

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.a var2) throws az {
         var2.n();
         var1.a(com.umeng.commonsdk.statistics.proto.a.g);
         if (var2.a != null) {
            var1.a(com.umeng.commonsdk.statistics.proto.a.h);
            var1.a(var2.a);
            var1.c();
         }

         if (var2.b != null && var2.g()) {
            var1.a(com.umeng.commonsdk.statistics.proto.a.i);
            var1.a(var2.b);
            var1.c();
         }

         if (var2.c != null) {
            var1.a(com.umeng.commonsdk.statistics.proto.a.j);
            var1.a(var2.c);
            var1.c();
         }

         var1.a(com.umeng.commonsdk.statistics.proto.a.k);
         var1.a(var2.d);
         var1.c();
         var1.d();
         var1.b();
      }
   }

   private static class b implements cb {
      private b() {
      }

      public com.umeng.commonsdk.statistics.proto.a.a a() {
         return new com.umeng.commonsdk.statistics.proto.a.a();
      }
   }

   private static class c extends cd<com.umeng.commonsdk.statistics.proto.a> {
      private c() {
      }

      public void a(bs var1, com.umeng.commonsdk.statistics.proto.a var2) throws az {
         by var3 = (by)var1;
         var3.a(var2.a);
         var3.a(var2.c);
         var3.a(var2.d);
         BitSet var4 = new BitSet();
         if (var2.g()) {
            var4.set(0);
         }

         var3.a(var4, 1);
         if (var2.g()) {
            var3.a(var2.b);
         }
      }

      public void b(bs var1, com.umeng.commonsdk.statistics.proto.a var2) throws az {
         by var3 = (by)var1;
         var2.a = var3.z();
         var2.a(true);
         var2.c = var3.z();
         var2.c(true);
         var2.d = var3.x();
         var2.d(true);
         if (var3.b(1).get(0)) {
            var2.b = var3.z();
            var2.b(true);
         }
      }
   }

   private static class d implements cb {
      private d() {
      }

      public com.umeng.commonsdk.statistics.proto.a.c a() {
         return new com.umeng.commonsdk.statistics.proto.a.c();
      }
   }

   public static enum e implements ba {
      a,
      b,
      c,
      d;

      private static final Map<String, com.umeng.commonsdk.statistics.proto.a.e> e = new HashMap<>();
      private static final com.umeng.commonsdk.statistics.proto.a.e[] h;
      private final short f;
      private final String g;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         com.umeng.commonsdk.statistics.proto.a.e var3 = new com.umeng.commonsdk.statistics.proto.a.e((short)1, "domain");
         a = var3;
         com.umeng.commonsdk.statistics.proto.a.e var0 = new com.umeng.commonsdk.statistics.proto.a.e((short)2, "old_id");
         b = var0;
         com.umeng.commonsdk.statistics.proto.a.e var2 = new com.umeng.commonsdk.statistics.proto.a.e((short)3, "new_id");
         c = var2;
         com.umeng.commonsdk.statistics.proto.a.e var1 = new com.umeng.commonsdk.statistics.proto.a.e((short)4, "ts");
         d = var1;
         h = new com.umeng.commonsdk.statistics.proto.a.e[]{var3, var0, var2, var1};

         for (com.umeng.commonsdk.statistics.proto.a.e var4 : EnumSet.allOf(com.umeng.commonsdk.statistics.proto.a.e.class)) {
            e.put(var4.b(), var4);
         }
      }

      private e(short var3, String var4) {
         this.f = var3;
         this.g = var4;
      }

      public static com.umeng.commonsdk.statistics.proto.a.e a(int var0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  return var0 != 4 ? null : d;
               } else {
                  return c;
               }
            } else {
               return b;
            }
         } else {
            return a;
         }
      }

      public static com.umeng.commonsdk.statistics.proto.a.e a(String var0) {
         return e.get(var0);
      }

      public static com.umeng.commonsdk.statistics.proto.a.e b(int var0) {
         com.umeng.commonsdk.statistics.proto.a.e var1 = a(var0);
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
         return this.f;
      }

      @Override
      public String b() {
         return this.g;
      }
   }
}
