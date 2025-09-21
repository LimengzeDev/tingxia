package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

public class bc {
   private final ByteArrayOutputStream a;
   private final ce b;
   private bs c;

   public bc() {
      this(new bm.a());
   }

   public bc(bu var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      this.a = var2;
      ce var3 = new ce(var2);
      this.b = var3;
      this.c = var1.a(var3);
   }

   public String a(at var1, String var2) throws az {
      try {
         return new String(this.a(var1), var2);
      } catch (UnsupportedEncodingException var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("JVM DOES NOT SUPPORT ENCODING: ");
         var4.append(var2);
         throw new az(var4.toString());
      }
   }

   public byte[] a(at var1) throws az {
      this.a.reset();
      var1.write(this.c);
      return this.a.toByteArray();
   }

   public String b(at var1) throws az {
      return new String(this.a(var1));
   }
}
