package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public class d extends c {
   protected HashMap<String, byte[]> e = null;
   k f;
   private HashMap<String, Object> g = new HashMap<>();

   public d() {
      this.f = new k();
   }

   private void c(String var1, Object var2) {
      this.g.put(var1, var2);
   }

   @Override
   public <T> void a(String var1, T var2) {
      if (this.e != null) {
         if (var1 != null) {
            if (var2 != null) {
               if (!(var2 instanceof Set)) {
                  l var3 = new l();
                  var3.a(this.c);
                  var3.a(var2, 0);
                  var2 = n.a(var3.a);
                  this.e.put(var1, var2);
               } else {
                  throw new IllegalArgumentException("can not support Set");
               }
            } else {
               throw new IllegalArgumentException("put value can not is null");
            }
         } else {
            throw new IllegalArgumentException("put key can not is null");
         }
      } else {
         super.a(var1, var2);
      }
   }

   @Override
   public void a(byte[] var1) {
      try {
         super.a(var1);
      } catch (Exception var3) {
         this.f.a(var1);
         this.f.a(this.c);
         HashMap var4 = new HashMap(1);
         var4.put("", new byte[0]);
         this.e = this.f.a(var4, 0, false);
      }
   }

   @Override
   public byte[] a() {
      if (this.e != null) {
         l var1 = new l(0);
         var1.a(this.c);
         var1.a(this.e, 0);
         return n.a(var1.a);
      } else {
         return super.a();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final <T> T b(String var1, T var2) throws b {
      HashMap var3 = this.e;
      if (var3 != null) {
         if (!var3.containsKey(var1)) {
            return null;
         } else if (this.g.containsKey(var1)) {
            return (T)this.g.get(var1);
         } else {
            byte[] var13 = this.e.get(var1);

            Exception var10000;
            label56: {
               try {
                  this.f.a(var13);
                  this.f.a(this.c);
                  var2 = this.f.a(var2, 0, true);
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var10001 = false;
                  break label56;
               }

               if (var2 == null) {
                  return (T)var2;
               }

               try {
                  this.c(var1, var2);
                  return (T)var2;
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var15 = false;
               }
            }

            Exception var8 = var10000;
            throw new b(var8);
         }
      } else if (!this.a.containsKey(var1)) {
         return null;
      } else if (this.g.containsKey(var1)) {
         return (T)this.g.get(var1);
      } else {
         HashMap var4 = this.a.get(var1);
         byte[] var11 = new byte[0];
         Iterator var14 = var4.entrySet().iterator();
         if (var14.hasNext()) {
            Entry var12 = (Entry)var14.next();
            var12.getKey();
            var11 = (byte[])var12.getValue();
         }

         try {
            this.f.a(var11);
            this.f.a(this.c);
            var2 = this.f.a(var2, 0, true);
            this.c(var1, var2);
            return (T)var2;
         } catch (Exception var5) {
            throw new b(var5);
         }
      }
   }

   public void b() {
      this.e = new HashMap<>();
   }
}
