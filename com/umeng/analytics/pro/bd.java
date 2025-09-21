package com.umeng.analytics.pro;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public abstract class bd<T extends bd<?, ?>, F extends ba> implements at<T, F> {
   private static final Map<Class<? extends ca>, cb> c;
   protected Object a;
   protected F b;

   static {
      HashMap var0 = new HashMap();
      c = var0;
      var0.put(cc.class, new bd.b());
      var0.put(cd.class, new bd.d());
   }

   protected bd() {
      this.b = null;
      this.a = null;
   }

   protected bd(F var1, Object var2) {
      this.a((F)var1, var2);
   }

   protected bd(bd<T, F> var1) {
      if (var1.getClass().equals(this.getClass())) {
         this.b = var1.b;
         this.a = a(var1.a);
      } else {
         throw new ClassCastException();
      }
   }

   private static Object a(Object var0) {
      if (var0 instanceof at) {
         return ((at)var0).deepCopy();
      } else if (var0 instanceof ByteBuffer) {
         return au.d((ByteBuffer)var0);
      } else if (var0 instanceof List) {
         return a((List)var0);
      } else if (var0 instanceof Set) {
         return a((Set)var0);
      } else {
         Object var1 = var0;
         if (var0 instanceof Map) {
            var1 = a((Map<Object, Object>)var0);
         }

         return var1;
      }
   }

   private static List a(List var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(a(var2.next()));
      }

      return var1;
   }

   private static Map a(Map<Object, Object> var0) {
      HashMap var1 = new HashMap();

      for (Entry var3 : var0.entrySet()) {
         var1.put(a(var3.getKey()), a(var3.getValue()));
      }

      return var1;
   }

   private static Set a(Set var0) {
      HashSet var1 = new HashSet();
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(a(var2.next()));
      }

      return var1;
   }

   public F a() {
      return this.b;
   }

   protected abstract F a(short var1);

   public Object a(int var1) {
      return this.a(this.a((short)var1));
   }

   public Object a(F var1) {
      if (var1 == this.b) {
         return this.b();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot get the value of field ");
         var2.append(var1);
         var2.append(" because union's set field is ");
         var2.append(this.b);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   protected abstract Object a(bs var1, bn var2) throws az;

   protected abstract Object a(bs var1, short var2) throws az;

   public void a(int var1, Object var2) {
      this.a(this.a((short)var1), var2);
   }

   public void a(F var1, Object var2) {
      this.b((F)var1, var2);
      this.b = (F)var1;
      this.a = var2;
   }

   protected abstract void a(bs var1) throws az;

   public Object b() {
      return this.a;
   }

   protected abstract void b(F var1, Object var2) throws ClassCastException;

   protected abstract void b(bs var1) throws az;

   public boolean b(int var1) {
      return this.b(this.a((short)var1));
   }

   public boolean b(F var1) {
      boolean var2;
      if (this.b == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected abstract bn c(F var1);

   public boolean c() {
      boolean var1;
      if (this.b != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public final void clear() {
      this.b = null;
      this.a = null;
   }

   protected abstract bx d();

   @Override
   public void read(bs var1) throws az {
      c.get(var1.D()).<ca<bd<T, F>>>b().b(var1, this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("<");
      var1.append(this.getClass().getSimpleName());
      var1.append(" ");
      if (this.a() != null) {
         Object var2 = this.b();
         var1.append(this.c(this.a()).a);
         var1.append(":");
         if (var2 instanceof ByteBuffer) {
            au.a((ByteBuffer)var2, var1);
         } else {
            var1.append(var2.toString());
         }
      }

      var1.append(">");
      return var1.toString();
   }

   @Override
   public void write(bs var1) throws az {
      c.get(var1.D()).<ca<bd<T, F>>>b().a(var1, this);
   }

   private static class a extends cc<bd> {
      private a() {
      }

      public void a(bs var1, bd var2) throws az {
         var2.b = null;
         var2.a = null;
         var1.j();
         bn var3 = var1.l();
         var2.a = var2.a(var1, var3);
         if (var2.a != null) {
            var2.b = (F)var2.a(var3.c);
         }

         var1.m();
         var1.l();
         var1.k();
      }

      public void b(bs var1, bd var2) throws az {
         if (var2.a() != null && var2.b() != null) {
            var1.a(var2.d());
            var1.a(var2.c(var2.b));
            var2.a(var1);
            var1.c();
            var1.d();
            var1.b();
         } else {
            throw new bt("Cannot write a TUnion with no set value!");
         }
      }
   }

   private static class b implements cb {
      private b() {
      }

      public bd.a a() {
         return new bd.a();
      }
   }

   private static class c extends cd<bd> {
      private c() {
      }

      public void a(bs var1, bd var2) throws az {
         var2.b = null;
         var2.a = null;
         short var3 = var1.v();
         var2.a = var2.a(var1, var3);
         if (var2.a != null) {
            var2.b = (F)var2.a(var3);
         }
      }

      public void b(bs var1, bd var2) throws az {
         if (var2.a() != null && var2.b() != null) {
            var1.a(var2.b.a());
            var2.b(var1);
         } else {
            throw new bt("Cannot write a TUnion with no set value!");
         }
      }
   }

   private static class d implements cb {
      private d() {
      }

      public bd.c a() {
         return new bd.c();
      }
   }
}
