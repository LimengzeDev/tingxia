package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

public class al implements at<al, al.e>, Serializable, Cloneable {
   private static final int A = 2;
   private static final int B = 3;
   public static final Map<al.e, bf> k;
   private static final long l = 420342210744516016L;
   private static final bx m = new bx("UMEnvelope");
   private static final bn n = new bn("version", (byte)11, (short)1);
   private static final bn o = new bn("address", (byte)11, (short)2);
   private static final bn p = new bn("signature", (byte)11, (short)3);
   private static final bn q = new bn("serial_num", (byte)8, (short)4);
   private static final bn r = new bn("ts_secs", (byte)8, (short)5);
   private static final bn s = new bn("length", (byte)8, (short)6);
   private static final bn t = new bn("entity", (byte)11, (short)7);
   private static final bn u = new bn("guid", (byte)11, (short)8);
   private static final bn v = new bn("checksum", (byte)11, (short)9);
   private static final bn w = new bn("codex", (byte)8, (short)10);
   private static final Map<Class<? extends ca>, cb> x;
   private static final int y = 0;
   private static final int z = 1;
   private byte C = 0;
   private al.e[] D = new al.e[]{al.e.j};
   public String a;
   public String b;
   public String c;
   public int d;
   public int e;
   public int f;
   public ByteBuffer g;
   public String h;
   public String i;
   public int j;

   static {
      HashMap var0 = new HashMap();
      x = var0;
      var0.put(cc.class, new al.b());
      var0.put(cd.class, new al.d());
      EnumMap var1 = new EnumMap<>(al.e.class);
      var1.put(al.e.a, new bf("version", (byte)1, new bg((byte)11)));
      var1.put(al.e.b, new bf("address", (byte)1, new bg((byte)11)));
      var1.put(al.e.c, new bf("signature", (byte)1, new bg((byte)11)));
      var1.put(al.e.d, new bf("serial_num", (byte)1, new bg((byte)8)));
      var1.put(al.e.e, new bf("ts_secs", (byte)1, new bg((byte)8)));
      var1.put(al.e.f, new bf("length", (byte)1, new bg((byte)8)));
      var1.put(al.e.g, new bf("entity", (byte)1, new bg((byte)11, true)));
      var1.put(al.e.h, new bf("guid", (byte)1, new bg((byte)11)));
      var1.put(al.e.i, new bf("checksum", (byte)1, new bg((byte)11)));
      var1.put(al.e.j, new bf("codex", (byte)2, new bg((byte)8)));
      Map var2 = Collections.unmodifiableMap(var1);
      k = var2;
      bf.a(al.class, var2);
   }

   public al() {
   }

   public al(al var1) {
      this.C = var1.C;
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
      this.e = var1.e;
      this.f = var1.f;
      if (var1.w()) {
         this.g = au.d(var1.g);
      }

      if (var1.z()) {
         this.h = var1.h;
      }

      if (var1.C()) {
         this.i = var1.i;
      }

      this.j = var1.j;
   }

   public al(String var1, String var2, String var3, int var4, int var5, int var6, ByteBuffer var7, String var8, String var9) {
      this();
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.d(true);
      this.e = var5;
      this.e(true);
      this.f = var6;
      this.f(true);
      this.g = var7;
      this.h = var8;
      this.i = var9;
   }

   private void a(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      try {
         this.C = 0;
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

   public String A() {
      return this.i;
   }

   public void B() {
      this.i = null;
   }

   public boolean C() {
      boolean var1;
      if (this.i != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int D() {
      return this.j;
   }

   public void E() {
      this.C = aq.b(this.C, 3);
   }

   public boolean F() {
      return aq.a(this.C, 3);
   }

   public void G() throws az {
      if (this.a != null) {
         if (this.b != null) {
            if (this.c != null) {
               if (this.g != null) {
                  if (this.h != null) {
                     if (this.i == null) {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("Required field 'checksum' was not present! Struct: ");
                        var6.append(this.toString());
                        throw new bt(var6.toString());
                     }
                  } else {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Required field 'guid' was not present! Struct: ");
                     var5.append(this.toString());
                     throw new bt(var5.toString());
                  }
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Required field 'entity' was not present! Struct: ");
                  var4.append(this.toString());
                  throw new bt(var4.toString());
               }
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Required field 'signature' was not present! Struct: ");
               var3.append(this.toString());
               throw new bt(var3.toString());
            }
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Required field 'address' was not present! Struct: ");
            var2.append(this.toString());
            throw new bt(var2.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Required field 'version' was not present! Struct: ");
         var1.append(this.toString());
         throw new bt(var1.toString());
      }
   }

   public al a() {
      return new al(this);
   }

   public al a(int var1) {
      this.d = var1;
      this.d(true);
      return this;
   }

   public al a(String var1) {
      this.a = var1;
      return this;
   }

   public al a(ByteBuffer var1) {
      this.g = var1;
      return this;
   }

   public al a(byte[] var1) {
      ByteBuffer var2;
      if (var1 == null) {
         var2 = (ByteBuffer)null;
      } else {
         var2 = ByteBuffer.wrap(var1);
      }

      this.a(var2);
      return this;
   }

   public void a(boolean var1) {
      if (!var1) {
         this.a = null;
      }
   }

   public al b(int var1) {
      this.e = var1;
      this.e(true);
      return this;
   }

   public al b(String var1) {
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

   public al c(int var1) {
      this.f = var1;
      this.f(true);
      return this;
   }

   public al c(String var1) {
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
      this.d = 0;
      this.e(false);
      this.e = 0;
      this.f(false);
      this.f = 0;
      this.g = null;
      this.h = null;
      this.i = null;
      this.j(false);
      this.j = 0;
   }

   public al d(int var1) {
      this.j = var1;
      this.j(true);
      return this;
   }

   public al d(String var1) {
      this.h = var1;
      return this;
   }

   public void d(boolean var1) {
      this.C = aq.a(this.C, 0, var1);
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

   public al.e e(int var1) {
      return al.e.a(var1);
   }

   public al e(String var1) {
      this.i = var1;
      return this;
   }

   public String e() {
      return this.b;
   }

   public void e(boolean var1) {
      this.C = aq.a(this.C, 1, var1);
   }

   public void f() {
      this.b = null;
   }

   public void f(boolean var1) {
      this.C = aq.a(this.C, 2, var1);
   }

   public void g(boolean var1) {
      if (!var1) {
         this.g = null;
      }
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

   public void h(boolean var1) {
      if (!var1) {
         this.h = null;
      }
   }

   public void i() {
      this.c = null;
   }

   public void i(boolean var1) {
      if (!var1) {
         this.i = null;
      }
   }

   public void j(boolean var1) {
      this.C = aq.a(this.C, 3, var1);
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

   public int k() {
      return this.d;
   }

   public void l() {
      this.C = aq.b(this.C, 0);
   }

   public boolean m() {
      return aq.a(this.C, 0);
   }

   public int n() {
      return this.e;
   }

   public void o() {
      this.C = aq.b(this.C, 1);
   }

   public boolean p() {
      return aq.a(this.C, 1);
   }

   public int q() {
      return this.f;
   }

   public void r() {
      this.C = aq.b(this.C, 2);
   }

   @Override
   public void read(bs var1) throws az {
      x.get(var1.D()).<ca<al>>b().b(var1, this);
   }

   public boolean s() {
      return aq.a(this.C, 2);
   }

   public byte[] t() {
      this.a(au.c(this.g));
      ByteBuffer var1 = this.g;
      byte[] var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.array();
      }

      return var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("UMEnvelope(");
      var1.append("version:");
      String var2 = this.a;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      var1.append(", ");
      var1.append("address:");
      var2 = this.b;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      var1.append(", ");
      var1.append("signature:");
      var2 = this.c;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      var1.append(", ");
      var1.append("serial_num:");
      var1.append(this.d);
      var1.append(", ");
      var1.append("ts_secs:");
      var1.append(this.e);
      var1.append(", ");
      var1.append("length:");
      var1.append(this.f);
      var1.append(", ");
      var1.append("entity:");
      ByteBuffer var5 = this.g;
      if (var5 == null) {
         var1.append("null");
      } else {
         au.a(var5, var1);
      }

      var1.append(", ");
      var1.append("guid:");
      var2 = this.h;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      var1.append(", ");
      var1.append("checksum:");
      var2 = this.i;
      if (var2 == null) {
         var1.append("null");
      } else {
         var1.append(var2);
      }

      if (this.F()) {
         var1.append(", ");
         var1.append("codex:");
         var1.append(this.j);
      }

      var1.append(")");
      return var1.toString();
   }

   public ByteBuffer u() {
      return this.g;
   }

   public void v() {
      this.g = null;
   }

   public boolean w() {
      boolean var1;
      if (this.g != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void write(bs var1) throws az {
      x.get(var1.D()).<ca<al>>b().a(var1, this);
   }

   public String x() {
      return this.h;
   }

   public void y() {
      this.h = null;
   }

   public boolean z() {
      boolean var1;
      if (this.h != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static class a extends cc<al> {
      private a() {
      }

      public void a(bs var1, al var2) throws az {
         var1.j();

         while (true) {
            bn var3 = var1.l();
            if (var3.b == 0) {
               var1.k();
               if (var2.m()) {
                  if (var2.p()) {
                     if (var2.s()) {
                        var2.G();
                        return;
                     }

                     StringBuilder var6 = new StringBuilder();
                     var6.append("Required field 'length' was not found in serialized data! Struct: ");
                     var6.append(this.toString());
                     throw new bt(var6.toString());
                  }

                  StringBuilder var5 = new StringBuilder();
                  var5.append("Required field 'ts_secs' was not found in serialized data! Struct: ");
                  var5.append(this.toString());
                  throw new bt(var5.toString());
               }

               StringBuilder var4 = new StringBuilder();
               var4.append("Required field 'serial_num' was not found in serialized data! Struct: ");
               var4.append(this.toString());
               throw new bt(var4.toString());
            }

            switch (var3.c) {
               case 1:
                  if (var3.b == 11) {
                     var2.a = var1.z();
                     var2.a(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 2:
                  if (var3.b == 11) {
                     var2.b = var1.z();
                     var2.b(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 3:
                  if (var3.b == 11) {
                     var2.c = var1.z();
                     var2.c(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 4:
                  if (var3.b == 8) {
                     var2.d = var1.w();
                     var2.d(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 5:
                  if (var3.b == 8) {
                     var2.e = var1.w();
                     var2.e(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 6:
                  if (var3.b == 8) {
                     var2.f = var1.w();
                     var2.f(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 7:
                  if (var3.b == 11) {
                     var2.g = var1.A();
                     var2.g(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 8:
                  if (var3.b == 11) {
                     var2.h = var1.z();
                     var2.h(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 9:
                  if (var3.b == 11) {
                     var2.i = var1.z();
                     var2.i(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               case 10:
                  if (var3.b == 8) {
                     var2.j = var1.w();
                     var2.j(true);
                  } else {
                     bv.a(var1, var3.b);
                  }
                  break;
               default:
                  bv.a(var1, var3.b);
            }

            var1.m();
         }
      }

      public void b(bs var1, al var2) throws az {
         var2.G();
         var1.a(al.m);
         if (var2.a != null) {
            var1.a(al.n);
            var1.a(var2.a);
            var1.c();
         }

         if (var2.b != null) {
            var1.a(al.o);
            var1.a(var2.b);
            var1.c();
         }

         if (var2.c != null) {
            var1.a(al.p);
            var1.a(var2.c);
            var1.c();
         }

         var1.a(al.q);
         var1.a(var2.d);
         var1.c();
         var1.a(al.r);
         var1.a(var2.e);
         var1.c();
         var1.a(al.s);
         var1.a(var2.f);
         var1.c();
         if (var2.g != null) {
            var1.a(al.t);
            var1.a(var2.g);
            var1.c();
         }

         if (var2.h != null) {
            var1.a(al.u);
            var1.a(var2.h);
            var1.c();
         }

         if (var2.i != null) {
            var1.a(al.v);
            var1.a(var2.i);
            var1.c();
         }

         if (var2.F()) {
            var1.a(al.w);
            var1.a(var2.j);
            var1.c();
         }

         var1.d();
         var1.b();
      }
   }

   private static class b implements cb {
      private b() {
      }

      public al.a a() {
         return new al.a();
      }
   }

   private static class c extends cd<al> {
      private c() {
      }

      public void a(bs var1, al var2) throws az {
         by var4 = (by)var1;
         var4.a(var2.a);
         var4.a(var2.b);
         var4.a(var2.c);
         var4.a(var2.d);
         var4.a(var2.e);
         var4.a(var2.f);
         var4.a(var2.g);
         var4.a(var2.h);
         var4.a(var2.i);
         BitSet var3 = new BitSet();
         if (var2.F()) {
            var3.set(0);
         }

         var4.a(var3, 1);
         if (var2.F()) {
            var4.a(var2.j);
         }
      }

      public void b(bs var1, al var2) throws az {
         by var3 = (by)var1;
         var2.a = var3.z();
         var2.a(true);
         var2.b = var3.z();
         var2.b(true);
         var2.c = var3.z();
         var2.c(true);
         var2.d = var3.w();
         var2.d(true);
         var2.e = var3.w();
         var2.e(true);
         var2.f = var3.w();
         var2.f(true);
         var2.g = var3.A();
         var2.g(true);
         var2.h = var3.z();
         var2.h(true);
         var2.i = var3.z();
         var2.i(true);
         if (var3.b(1).get(0)) {
            var2.j = var3.w();
            var2.j(true);
         }
      }
   }

   private static class d implements cb {
      private d() {
      }

      public al.c a() {
         return new al.c();
      }
   }

   public static enum e implements ba {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j;

      private static final Map<String, al.e> k = new HashMap<>();
      private static final al.e[] n;
      private final short l;
      private final String m;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         al.e var8 = new al.e((short)1, "version");
         a = var8;
         al.e var0 = new al.e((short)2, "address");
         b = var0;
         al.e var4 = new al.e((short)3, "signature");
         c = var4;
         al.e var9 = new al.e((short)4, "serial_num");
         d = var9;
         al.e var7 = new al.e((short)5, "ts_secs");
         e = var7;
         al.e var1 = new al.e((short)6, "length");
         f = var1;
         al.e var6 = new al.e((short)7, "entity");
         g = var6;
         al.e var5 = new al.e((short)8, "guid");
         h = var5;
         al.e var2 = new al.e((short)9, "checksum");
         i = var2;
         al.e var3 = new al.e((short)10, "codex");
         j = var3;
         n = new al.e[]{var8, var0, var4, var9, var7, var1, var6, var5, var2, var3};

         for (al.e var11 : EnumSet.allOf(al.e.class)) {
            k.put(var11.b(), var11);
         }
      }

      private e(short var3, String var4) {
         this.l = var3;
         this.m = var4;
      }

      public static al.e a(int var0) {
         switch (var0) {
            case 1:
               return a;
            case 2:
               return b;
            case 3:
               return c;
            case 4:
               return d;
            case 5:
               return e;
            case 6:
               return f;
            case 7:
               return g;
            case 8:
               return h;
            case 9:
               return i;
            case 10:
               return j;
            default:
               return null;
         }
      }

      public static al.e a(String var0) {
         return k.get(var0);
      }

      public static al.e b(int var0) {
         al.e var1 = a(var0);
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
         return this.l;
      }

      @Override
      public String b() {
         return this.m;
      }
   }
}
