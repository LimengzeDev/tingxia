package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class ce extends cg {
   protected InputStream a = null;
   protected OutputStream b = null;

   protected ce() {
   }

   public ce(InputStream var1) {
      this.a = var1;
   }

   public ce(InputStream var1, OutputStream var2) {
      this.a = var1;
      this.b = var2;
   }

   public ce(OutputStream var1) {
      this.b = var1;
   }

   @Override
   public int a(byte[] var1, int var2, int var3) throws ch {
      InputStream var4 = this.a;
      if (var4 != null) {
         try {
            var2 = var4.read(var1, var2, var3);
         } catch (IOException var5) {
            throw new ch(0, var5);
         }

         if (var2 >= 0) {
            return var2;
         } else {
            throw new ch(4);
         }
      } else {
         throw new ch(1, "Cannot read from null inputStream");
      }
   }

   @Override
   public boolean a() {
      return true;
   }

   @Override
   public void b() throws ch {
   }

   @Override
   public void b(byte[] var1, int var2, int var3) throws ch {
      OutputStream var4 = this.b;
      if (var4 != null) {
         try {
            var4.write(var1, var2, var3);
         } catch (IOException var5) {
            throw new ch(0, var5);
         }
      } else {
         throw new ch(1, "Cannot write to null outputStream");
      }
   }

   @Override
   public void c() {
      InputStream var1 = this.a;
      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var3) {
            var3.printStackTrace();
         }

         this.a = null;
      }

      OutputStream var4 = this.b;
      if (var4 != null) {
         try {
            var4.close();
         } catch (IOException var2) {
            var2.printStackTrace();
         }

         this.b = null;
      }
   }

   @Override
   public void d() throws ch {
      OutputStream var1 = this.b;
      if (var1 != null) {
         try {
            var1.flush();
         } catch (IOException var2) {
            throw new ch(0, var2);
         }
      } else {
         throw new ch(1, "Cannot flush null outputStream");
      }
   }
}
